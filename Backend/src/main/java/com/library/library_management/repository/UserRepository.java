package com.library.library_management.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.library.library_management.model.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email (for login / duplicate check)
    Optional<User> findByEmail(String email);

    // Find users by name (partial, case-insensitive)
    List<User> findByNameContainingIgnoreCase(String name);

    // Find users by role (ADMIN or MEMBER)
    List<User> findByRole(User.Role role);

    // Check if email already exists
    boolean existsByEmail(String email);
}