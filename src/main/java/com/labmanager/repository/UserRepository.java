package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.labmanager.model.auth.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
