package com.library.library_management.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.library_management.model.User;
import com.library.library_management.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ─── GET ALL USERS ───────────────────────────────────────────
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ─── GET USER BY ID ──────────────────────────────────────────
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
    }

    // ─── ADD NEW USER ────────────────────────────────────────────
    public User addUser(User user) {
        // Check if email already registered
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered: " + user.getEmail());
        }
        return userRepository.save(user);
    }

    // ─── UPDATE USER ─────────────────────────────────────────────
    public User updateUser(Long id, User updatedUser) {
        User existingUser = getUserById(id);

        existingUser.setName(updatedUser.getName());
        existingUser.setPhone(updatedUser.getPhone());
        existingUser.setRole(updatedUser.getRole());

        // Update email only if changed and not duplicate
        if (!existingUser.getEmail().equals(updatedUser.getEmail())) {
            if (userRepository.existsByEmail(updatedUser.getEmail())) {
                throw new RuntimeException("Email already in use: " + updatedUser.getEmail());
            }
            existingUser.setEmail(updatedUser.getEmail());
        }

        return userRepository.save(existingUser);
    }

    // ─── DELETE USER ─────────────────────────────────────────────
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }

    // ─── SEARCH BY NAME ──────────────────────────────────────────
    public List<User> searchByName(String name) {
        return userRepository.findByNameContainingIgnoreCase(name);
    }

    // ─── GET USERS BY ROLE ───────────────────────────────────────
    public List<User> getUsersByRole(User.Role role) {
        return userRepository.findByRole(role);
    }
}