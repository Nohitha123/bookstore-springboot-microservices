package com.bookstore.orderservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookstore.orderservice.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
	  List<Order> findByUserId(Long userId);
}
