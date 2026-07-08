package com.example.zingmp3.service;

import com.example.zingmp3.entity.User;
import com.example.zingmp3.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public User registerUser(User user) {
        String emailUser = user.getEmail().trim().toLowerCase();
        user.setEmail(emailUser);

        if(userRepository.existsByEmail(emailUser)) {
            throw new RuntimeException("Email already exists");
        }

        String rawPassword = user.getPassword();
        String encodedPassword = passwordEncoder.encode(rawPassword);
        user.setPassword(encodedPassword);

        return userRepository.save(user);
    }

    public User loginUser(String email, String password) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        boolean isMatch = passwordEncoder.matches(password, user.getPassword());

        if(!isMatch) {
            throw new RuntimeException("Wrong password");
        }

        return user;
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }
}
