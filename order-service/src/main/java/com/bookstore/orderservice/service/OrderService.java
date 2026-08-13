package com.bookstore.orderservice.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.orderservice.client.BookClient;
import com.bookstore.orderservice.client.PaymentClient;
import com.bookstore.orderservice.client.UserClient;
import com.bookstore.orderservice.dto.BookDTO;
import com.bookstore.orderservice.dto.OrderRequestDTO;
import com.bookstore.orderservice.dto.OrderResponseDTO;
import com.bookstore.orderservice.dto.PaymentRequestDTO;
import com.bookstore.orderservice.dto.PaymentResponseDTO;
import com.bookstore.orderservice.dto.UserDTO;
import com.bookstore.orderservice.model.Order;
import com.bookstore.orderservice.repository.OrderRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
	@Autowired private UserClient userClient;
    @Autowired private BookClient bookClient;
    @Autowired private PaymentClient paymentClient;
    @Autowired private OrderRepository orderRepository;

    @Transactional
    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    public OrderResponseDTO createOrder(OrderRequestDTO requestDTO) {
        // 1. Check if User exists via Feign Call
        UserDTO user = userClient.getUserById(requestDTO.getUserId());
        // 2. Check if Book exists & calculate price via Feign Call
        BookDTO book = bookClient.getBookById(requestDTO.getBookId());
        if (book.getQuantity() < requestDTO.getQuantity()) {
            throw new RuntimeException("Insufficient stock for book: " + book.getTitle());
        }
        // 3. Calculate Total Price
        double totalAmount = book.getPrice() * requestDTO.getQuantity();
        // 4. Reduce Book Stock via Feign Call
        bookClient.reduceStock(book.getId(), requestDTO.getQuantity());
        // 5. Save Order with PENDING status
        Order order = new Order();
        order.setUserId(user.getId());
        order.setBookId(book.getId());
        order.setQuantity(requestDTO.getQuantity());
        order.setTotalAmount(totalAmount);
        order.setStatus("PENDING");
        order.setOrderDate(LocalDateTime.now());
        Order savedOrder = orderRepository.save(order);
        // 6. Process Payment via Feign Call
        PaymentRequestDTO paymentRequest = new PaymentRequestDTO(savedOrder.getId(), totalAmount);
        PaymentResponseDTO payment = paymentClient.processPayment(paymentRequest);
        // 7. Update Order status based on Payment
        if ("SUCCESS".equalsIgnoreCase(payment.getStatus())) {
            savedOrder.setStatus("CONFIRMED");
        } else {
            savedOrder.setStatus("FAILED");
        }
        orderRepository.save(savedOrder);
        // 8. Return composite response
        return new OrderResponseDTO(
                savedOrder.getId(),
                savedOrder.getQuantity(),
                savedOrder.getTotalAmount(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                user,
                book,
                payment
        );
    }

    // Fallback method executed when PAYMENT-SERVICE or downstream services are down/failing
    public OrderResponseDTO paymentFallback(OrderRequestDTO requestDTO, Exception ex) {
        UserDTO user = new UserDTO(requestDTO.getUserId(), "User Service Info", "N/A", "N/A");
        BookDTO book = new BookDTO(requestDTO.getBookId(), "Book Service Info", "N/A", 0.0, 0);
        PaymentResponseDTO fallbackPayment = new PaymentResponseDTO(0L, 0L, 0.0, "FALLBACK_SERVICE_DOWN", "N/A");

        return new OrderResponseDTO(
                0L,
                requestDTO.getQuantity(),
                0.0,
                "PENDING (PAYMENT_SERVICE_DOWN)",
                LocalDateTime.now(),
                user,
                book,
                fallbackPayment
        );
    }

    // Role-based retrieval: Used for Admin (ALL orders) or User (Own orders)
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

}
