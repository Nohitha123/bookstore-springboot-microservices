package com.bookstore.authservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookstore.authservice.entity.UserCredential;

public interface UserCredentialRepository extends JpaRepository<UserCredential, Long> {

	Optional<UserCredential> findByEmail(String email);
    boolean existsByEmail(String email);

}
