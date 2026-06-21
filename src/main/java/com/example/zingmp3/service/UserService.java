package com.example.zingmp3.service;

import com.example.zingmp3.entity.User;
import com.example.zingmp3.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User registerUser(User user) {
        String emailUser = user.getEmail().trim().toLowerCase();
        user.setEmail(emailUser);

        if(userRepository.existsByEmail(emailUser)) {
            throw new RuntimeException("Email already exists");
        }

        return userRepository.save(user);
    }
}
