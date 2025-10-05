package com.society.management.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.society.management.dto.LoginRequest;
import com.society.management.dto.SignupRequest;
import com.society.management.entity.ERole;
import com.society.management.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testSignin_Success() throws Exception {
        LoginRequest loginRequest = new LoginRequest("testuser", "password123");
        String jwt = "test-jwt-token";

        when(authService.authenticateUser(any(LoginRequest.class))).thenReturn(jwt);

        mockMvc.perform(post("/api/auth/signin")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accessToken").value(jwt));
    }

    @Test
    public void testSignup_Success() throws Exception {
        SignupRequest signupRequest = new SignupRequest("testuser", "test@example.com", "password123", "John", "Doe");
        signupRequest.setRole(ERole.ROLE_RESIDENT);

        when(authService.registerUser(any(SignupRequest.class))).thenReturn(null);

        mockMvc.perform(post("/auth/signup")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(signupRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("User registered successfully!"));
    }
}
