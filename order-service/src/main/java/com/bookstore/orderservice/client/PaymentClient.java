package com.bookstore.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.bookstore.orderservice.dto.PaymentRequestDTO;
import com.bookstore.orderservice.dto.PaymentResponseDTO;

@FeignClient(name = "PAYMENT-SERVICE", url = "${payment.service.url:}")
public interface PaymentClient {
	@PostMapping("/payments")
    PaymentResponseDTO processPayment(@RequestBody PaymentRequestDTO paymentRequest);

}
