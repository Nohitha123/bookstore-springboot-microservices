package com.bookstore.orderservice.dto;

import java.time.LocalDateTime;

public class OrderResponseDTO {

	private Long orderId;
    private Integer quantity;
    private Double totalAmount;
    private String orderStatus;
    private LocalDateTime orderDate;
    private UserDTO user;
    private BookDTO book;
    private PaymentResponseDTO payment;
    public OrderResponseDTO() {}
    public OrderResponseDTO(Long orderId, Integer quantity, Double totalAmount, String orderStatus, LocalDateTime orderDate, UserDTO user, BookDTO book, PaymentResponseDTO payment) {
        this.orderId = orderId;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.orderDate = orderDate;
        this.user = user;
        this.book = book;
        this.payment = payment;
    }
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
    public UserDTO getUser() { return user; }
    public void setUser(UserDTO user) { this.user = user; }
    public BookDTO getBook() { return book; }
    public void setBook(BookDTO book) { this.book = book; }
    public PaymentResponseDTO getPayment() { return payment; }
    public void setPayment(PaymentResponseDTO payment) { this.payment = payment; }
}
