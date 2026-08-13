package com.bookstore.authservice.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.bookstore.authservice.dto.RegisterRequestDTO;
// Talks to USER-SERVICE dynamically via Eureka!
@FeignClient(name = "USER-SERVICE")
public interface UserClient {
	@PostMapping("/users")
    void createUserProfile(@RequestBody RegisterRequestDTO requestDTO);

}
