package com.colegio.auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.colegio.auth.domain.User;

public interface UserRepository extends JpaRepository<User, String> {

	Optional<User> findByEmailAndActiveTrue(String email);
}
