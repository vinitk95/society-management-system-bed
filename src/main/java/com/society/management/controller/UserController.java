package com.society.management.controller;

import com.society.management.dto.MessageResponse;
import com.society.management.dto.SignupRequest;
import com.society.management.entity.ERole;
import com.society.management.entity.User;
import com.society.management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/users")
public class UserController {

  @Autowired
  private UserService userService;

  // Get all users
  @GetMapping
  public ResponseEntity<Map<String, Object>> getAllUsers() {
    try {
      List<User> users = userService.getAllUsers();
      Map<String, Object> response = new HashMap<>();
      response.put("success", true);
      response.put("data", users);
      response.put("message", "Users retrieved successfully");
      return ResponseEntity.ok(response);
    } catch (Exception e) {
      Map<String, Object> response = new HashMap<>();
      response.put("success", false);
      response.put("error", e.getMessage());
      return ResponseEntity.badRequest().body(response);
    }
  }

  // Get user by ID
  @GetMapping("/{id}")
  public ResponseEntity<Map<String, Object>> getUserById(@PathVariable Long id) {
    try {
      Optional<User> user = userService.getUserById(id);
      Map<String, Object> response = new HashMap<>();
      if (user.isPresent()) {
        response.put("success", true);
        response.put("data", user.get());
        response.put("message", "User retrieved successfully");
        return ResponseEntity.ok(response);
      } else {
        response.put("success", false);
        response.put("error", "User not found");
        return ResponseEntity.notFound().build();
      }
    } catch (Exception e) {
      Map<String, Object> response = new HashMap<>();
      response.put("success", false);
      response.put("error", e.getMessage());
      return ResponseEntity.badRequest().body(response);
    }
  }

  // Get users by role
  @GetMapping("/role/{role}")
  public ResponseEntity<Map<String, Object>> getUsersByRole(@PathVariable ERole role) {
    try {
      List<User> users = userService.getUsersByRole(role);
      Map<String, Object> response = new HashMap<>();
      response.put("success", true);
      response.put("data", users);
      response.put("message", "Users by role retrieved successfully");
      return ResponseEntity.ok(response);
    } catch (Exception e) {
      Map<String, Object> response = new HashMap<>();
      response.put("success", false);
      response.put("error", e.getMessage());
      return ResponseEntity.badRequest().body(response);
    }
  }

  // Create user
  @PostMapping
  public ResponseEntity<Map<String, Object>> createUser(@Valid @RequestBody SignupRequest signupRequest) {
    try {
      User user = userService.createUser(signupRequest);
      Map<String, Object> response = new HashMap<>();
      response.put("success", true);
      response.put("data", user);
      response.put("message", "User created successfully");
      return ResponseEntity.ok(response);
    } catch (Exception e) {
      Map<String, Object> response = new HashMap<>();
      response.put("success", false);
      response.put("error", e.getMessage());
      return ResponseEntity.badRequest().body(response);
    }
  }

  // Update user
  @PutMapping("/{id}")
  public ResponseEntity<Map<String, Object>> updateUser(@PathVariable Long id, @Valid @RequestBody SignupRequest signupRequest) {
    try {
      User user = userService.updateUser(id, signupRequest);
      Map<String, Object> response = new HashMap<>();
      response.put("success", true);
      response.put("data", user);
      response.put("message", "User updated successfully");
      return ResponseEntity.ok(response);
    } catch (Exception e) {
      Map<String, Object> response = new HashMap<>();
      response.put("success", false);
      response.put("error", e.getMessage());
      return ResponseEntity.badRequest().body(response);
    }
  }

  // Delete user
  @DeleteMapping("/{id}")
  public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id) {
    try {
      userService.deleteUser(id);
      Map<String, Object> response = new HashMap<>();
      response.put("success", true);
      response.put("message", "User deleted successfully");
      return ResponseEntity.ok(response);
    } catch (Exception e) {
      Map<String, Object> response = new HashMap<>();
      response.put("success", false);
      response.put("error", e.getMessage());
      return ResponseEntity.badRequest().body(response);
    }
  }

  // Check if username exists
  @GetMapping("/check-username/{username}")
  public ResponseEntity<Map<String, Object>> checkUsername(@PathVariable String username) {
    try {
      boolean exists = userService.existsByUsername(username);
      Map<String, Object> response = new HashMap<>();
      response.put("success", true);
      response.put("exists", exists);
      response.put("message", "Username check completed");
      return ResponseEntity.ok(response);
    } catch (Exception e) {
      Map<String, Object> response = new HashMap<>();
      response.put("success", false);
      response.put("error", e.getMessage());
      return ResponseEntity.badRequest().body(response);
    }
  }

  // Check if email exists
  @GetMapping("/check-email/{email}")
  public ResponseEntity<Map<String, Object>> checkEmail(@PathVariable String email) {
    try {
      boolean exists = userService.existsByEmail(email);
      Map<String, Object> response = new HashMap<>();
      response.put("success", true);
      response.put("exists", exists);
      response.put("message", "Email check completed");
      return ResponseEntity.ok(response);
    } catch (Exception e) {
      Map<String, Object> response = new HashMap<>();
      response.put("success", false);
      response.put("error", e.getMessage());
      return ResponseEntity.badRequest().body(response);
    }
  }
}
