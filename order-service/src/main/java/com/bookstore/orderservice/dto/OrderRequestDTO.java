package com.bookstore.orderservice.dto;

public class OrderRequestDTO {

	 private Long userId;
	    private Long bookId;
	    private Integer quantity;
	    public OrderRequestDTO() {}
	    public OrderRequestDTO(Long userId, Long bookId, Integer quantity) {
	        this.userId = userId;
	        this.bookId = bookId;
	        this.quantity = quantity;
	    }
	    public Long getUserId() { return userId; }
	    public void setUserId(Long userId) { this.userId = userId; }
	    public Long getBookId() { return bookId; }
	    public void setBookId(Long bookId) { this.bookId = bookId; }
	    public Integer getQuantity() { return quantity; }
	    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
