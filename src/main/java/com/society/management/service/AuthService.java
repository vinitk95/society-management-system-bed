package com.society.management.service;

import com.society.management.dto.LoginRequest;
import com.society.management.dto.SignupRequest;
import com.society.management.entity.ERole;
import com.society.management.entity.User;
import com.society.management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthService {
    
    @Autowired
    UserRepository userRepository;
    
    @Autowired
    PasswordEncoder encoder;
    
    @Autowired
    JwtService jwtService;
    
    public String authenticateUser(LoginRequest loginRequest) {
        // Find user by username or email
        User user = userRepository.findByUsername(loginRequest.getUsernameOrEmail())
                .orElse(userRepository.findByEmail(loginRequest.getUsernameOrEmail())
                        .orElse(null));
        
        if (user == null) {
            throw new RuntimeException("Error: User not found!");
        }
        
        // Check if user is active
        if (!user.getIsActive()) {
            throw new RuntimeException("Error: User account is deactivated!");
        }
        
        // Verify password
        if (!loginRequest.getPassword().equalsIgnoreCase(user.getPassword())) {
            throw new RuntimeException("Error: Invalid password!");
        }
        
        // Generate JWT token
        return jwtService.generateJwtToken(user);
    }
    
    public User registerUser(SignupRequest signUpRequest) {
        if (userRepository.existsByUsername(signUpRequest.getUsername())) {
            throw new RuntimeException("Error: Username is already taken!");
        }
        
        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            throw new RuntimeException("Error: Email is already in use!");
        }
        
        // Create new user's account
        User user = new User(signUpRequest.getUsername(),
                signUpRequest.getEmail(),
                signUpRequest.getPassword(),
                signUpRequest.getFirstName(),
                signUpRequest.getLastName());
        
        user.setPhone(signUpRequest.getPhone());
        user.setAddress(signUpRequest.getAddress());
        user.setRole(signUpRequest.getRole());
        
        return userRepository.save(user);
    }
}
