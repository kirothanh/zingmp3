package com.example.zingmp3.controller;

import com.example.zingmp3.dto.RegisterRequestDTO;
import com.example.zingmp3.entity.User;
import com.example.zingmp3.service.UserService;
import jakarta.validation.Valid;
import lombok.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequestDTO request) {
        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setDisplayName(request.getDisplayName());

        User savedUser = userService.registerUser(user);

        return ResponseEntity.ok("Register successful: "  + savedUser.getUsername());
    }
}
