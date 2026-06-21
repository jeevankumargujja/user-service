package com.hashclick.userservice.controller;

import com.hashclick.userservice.dto.UserResponse;
import com.hashclick.userservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Users", description = "User management and internal lookup endpoints")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ── Internal endpoints called by task-service ──────────────────────────

    @GetMapping("/api/users/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary = "Get user by ID (also used internally by task-service)")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @GetMapping("/api/users/email/{email}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary = "Get user by email (used internally by task-service)")
    public ResponseEntity<UserResponse> getUserByEmail(@PathVariable String email) {
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    // ── Admin endpoints ────────────────────────────────────────────────────

    @GetMapping("/api/admin/users")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @Operation(summary = "List all users (admin only)")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PatchMapping("/api/admin/users/{id}/role")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @Operation(summary = "Change user role (admin only)")
    public ResponseEntity<UserResponse> changeRole(@PathVariable Long id,
                                                   @RequestParam String role) {
        return ResponseEntity.ok(userService.changeRole(id, role));
    }

    @DeleteMapping("/api/admin/users/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @Operation(summary = "Delete a user (admin only)")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/api/admin/stats")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @Operation(summary = "User statistics (admin only)")
    public ResponseEntity<Map<String, Long>> stats() {
        return ResponseEntity.ok(Map.of("totalUsers", userService.getTotalUsers()));
    }
}
