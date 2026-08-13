package com.bookstore.authservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bookstore.authservice.client.UserClient;
import com.bookstore.authservice.dto.AuthRequestDTO;
import com.bookstore.authservice.dto.AuthResponseDTO;
import com.bookstore.authservice.dto.RegisterRequestDTO;
import com.bookstore.authservice.entity.UserCredential;
import com.bookstore.authservice.repository.UserCredentialRepository;

@Service
public class AuthService {

    @Autowired private UserCredentialRepository repository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private UserClient userClient;

    public String registerUser(RegisterRequestDTO requestDTO) {
        if (repository.existsByEmail(requestDTO.getEmail())) {
            throw new RuntimeException("Email already registered: " + requestDTO.getEmail());
        }

        String role = (requestDTO.getRole() != null && !requestDTO.getRole().isEmpty())
                ? requestDTO.getRole()
                : "ROLE_USER";

        UserCredential credential = new UserCredential();
        credential.setName(requestDTO.getName());
        credential.setEmail(requestDTO.getEmail());
        credential.setPassword(passwordEncoder.encode(requestDTO.getPassword())); // BCrypt Hash!
        credential.setRole(role);
        repository.save(credential);

        // Call USER-SERVICE via Feign to create user profile in user_db
        userClient.createUserProfile(requestDTO);

        return "User registered & profile created successfully!";
    }

    public AuthResponseDTO login(AuthRequestDTO requestDTO) {
        UserCredential credential = repository.findByEmail(requestDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid Email or Password"));

        // Compare raw password with BCrypt hash in Database
        if (!passwordEncoder.matches(requestDTO.getPassword(), credential.getPassword())) {
            throw new RuntimeException("Invalid Email or Password");
        }

        // Generate JWT Token
        String token = jwtUtil.generateToken(credential.getId(), credential.getEmail(), credential.getRole());
        return new AuthResponseDTO(token, credential.getEmail(), credential.getRole(), credential.getId());
    }

    public void validateToken(String token) {
        jwtUtil.validateToken(token);
    }
}
