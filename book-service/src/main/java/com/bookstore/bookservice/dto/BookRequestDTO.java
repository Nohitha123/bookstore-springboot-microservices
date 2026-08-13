package com.bookstore.bookservice.dto;

public class BookRequestDTO {
	    private String title;
	    private String authorName;
	    private Double price;
	    private Integer quantity;
	    public BookRequestDTO() {
	    }
	    public BookRequestDTO(String title, String authorName, Double price, Integer quantity) {
	        this.title = title;
	        this.authorName = authorName;
	        this.price = price;
	        this.quantity = quantity;
	    }
	    public String getTitle() {
	        return title;
	    }
	    public void setTitle(String title) {
	        this.title = title;
	    }
	    public String getAuthorName() {
	        return authorName;
	    }
	    public void setAuthorName(String authorName) {
	        this.authorName = authorName;
	    }
	    public Double getPrice() {
	        return price;
	    }
	    public void setPrice(Double price) {
	        this.price = price;
	    }
	    public Integer getQuantity() {
	        return quantity;
	    }
	    public void setQuantity(Integer quantity) {
	        this.quantity = quantity;
	    }

}
