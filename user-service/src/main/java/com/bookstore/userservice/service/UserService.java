package com.bookstore.userservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.userservice.dto.UserRequestDTO;
import com.bookstore.userservice.dto.UserResponseDTO;
import com.bookstore.userservice.entity.User;
import com.bookstore.userservice.repository.UserRepository;

@Service
public class UserService {
	@Autowired
    private UserRepository userRepository;
    public UserResponseDTO createUser(UserRequestDTO requestDTO) {
        if (userRepository.existsByEmail(requestDTO.getEmail())) {
            throw new RuntimeException("Email already registered: " + requestDTO.getEmail());
        }
        String role = (requestDTO.getRole() != null && !requestDTO.getRole().isEmpty())
                ? requestDTO.getRole()
                : "ROLE_USER";
        User user = new User();
        user.setName(requestDTO.getName());
        user.setEmail(requestDTO.getEmail());
        user.setPassword(requestDTO.getPassword());
        user.setRole(role);
        User savedUser = userRepository.save(user);
        return mapToResponseDTO(savedUser);
    }
    public UserResponseDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return mapToResponseDTO(user);
    }
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }
    private UserResponseDTO mapToResponseDTO(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }

}
