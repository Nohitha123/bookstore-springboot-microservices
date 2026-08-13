package com.bookstore.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.bookstore.orderservice.dto.UserDTO;

@FeignClient(name = "USER-SERVICE", url = "${user.service.url:}")
public interface UserClient {
	@GetMapping("/users/{id}")
    UserDTO getUserById(@PathVariable("id") Long id);

}
