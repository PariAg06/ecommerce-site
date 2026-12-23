package com.ashwani.ecommerce_api.controller;

import com.ashwani.ecommerce_api.dto.UserResponseDto;
import com.ashwani.ecommerce_api.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    public AuthController(UserService userService) { this.userService = userService; }

    public record LoginRequest(String email, String password) {}

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(userService.authenticate(request.email(), request.password()));
    }
}
