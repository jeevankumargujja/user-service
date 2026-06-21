package com.hashclick.userservice.service;

import com.hashclick.userservice.dto.UserResponse;
import com.hashclick.userservice.enums.Role;
import com.hashclick.userservice.exception.ResourceNotFoundException;
import com.hashclick.userservice.model.User;
import com.hashclick.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(UserResponse::from).toList();
    }

    public UserResponse getUserById(Long id) {
        return UserResponse.from(findById(id));
    }

    public UserResponse getUserByEmail(String email) {
        return UserResponse.from(userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email)));
    }

    public UserResponse changeRole(Long id, String roleName) {
        User user = findById(id);
        try {
            user.setRole(Role.valueOf(roleName));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid role: " + roleName + ". Use ROLE_USER or ROLE_ADMIN");
        }
        return UserResponse.from(userRepository.save(user));
    }

    public void deleteUser(Long id) {
        userRepository.delete(findById(id));
    }

    public long getTotalUsers() {
        return userRepository.count();
    }

    private User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }
}
