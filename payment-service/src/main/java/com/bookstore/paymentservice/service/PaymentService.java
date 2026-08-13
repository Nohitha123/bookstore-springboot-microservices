package com.bookstore.paymentservice.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.paymentservice.dto.PaymentRequestDTO;
import com.bookstore.paymentservice.dto.PaymentResponseDTO;
import com.bookstore.paymentservice.model.Payment;
import com.bookstore.paymentservice.repository.PaymentRepository;

@Service
public class PaymentService {
	@Autowired
    private PaymentRepository paymentRepository;
    public PaymentResponseDTO processPayment(PaymentRequestDTO requestDTO) {
        Payment payment = new Payment();
        payment.setOrderId(requestDTO.getOrderId());
        payment.setAmount(requestDTO.getAmount());
        // Simple Payment Gate Simulator: If amount > 0, status is SUCCESS
        if (requestDTO.getAmount() != null && requestDTO.getAmount() > 0) {
            payment.setStatus("SUCCESS");
        } else {
            payment.setStatus("FAILED");
        }
        payment.setPaymentDate(LocalDateTime.now());
        Payment savedPayment = paymentRepository.save(payment);
        return new PaymentResponseDTO(
                savedPayment.getId(),
                savedPayment.getOrderId(),
                savedPayment.getAmount(),
                savedPayment.getStatus()
        );
    }
    public PaymentResponseDTO getPaymentByOrderId(Long orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment record not found for order id: " + orderId));
        return new PaymentResponseDTO(
                payment.getId(),
                payment.getOrderId(),
                payment.getAmount(),
                payment.getStatus()
        );
    }

}
