package com.bookstore.orderservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import com.bookstore.orderservice.dto.OrderRequestDTO;
import com.bookstore.orderservice.dto.OrderResponseDTO;
import com.bookstore.orderservice.model.Order;
import com.bookstore.orderservice.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	@Autowired
    private OrderService orderService;
    // Place an order
    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(@RequestBody OrderRequestDTO requestDTO) {
        OrderResponseDTO response = orderService.createOrder(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    // Get orders with Role Filtering (Headers passed from Gateway later)
    @GetMapping
    public ResponseEntity<List<Order>> getOrders(
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @RequestHeader(value = "X-User-Role", required = false) String role) {
        if ("ROLE_ADMIN".equalsIgnoreCase(role)) {
            return ResponseEntity.ok(orderService.getAllOrders());
        } else if (userId != null) {
            return ResponseEntity.ok(orderService.getOrdersByUserId(userId));
        } else {
            return ResponseEntity.ok(orderService.getAllOrders());
        }
    }

}
