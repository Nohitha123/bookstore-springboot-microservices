package com.bookstore.paymentservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookstore.paymentservice.dto.PaymentRequestDTO;
import com.bookstore.paymentservice.dto.PaymentResponseDTO;
import com.bookstore.paymentservice.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

	 @Autowired
	    private PaymentService paymentService;
	    @PostMapping
	    public ResponseEntity<PaymentResponseDTO> processPayment(@RequestBody PaymentRequestDTO requestDTO) {
	        PaymentResponseDTO response = paymentService.processPayment(requestDTO);
	        return new ResponseEntity<>(response, HttpStatus.CREATED);
	    }
	    @GetMapping("/order/{orderId}")
	    public ResponseEntity<PaymentResponseDTO> getPaymentByOrderId(@PathVariable("orderId") Long orderId) {
	        PaymentResponseDTO response = paymentService.getPaymentByOrderId(orderId);
	        return ResponseEntity.ok(response);
	    }
}
