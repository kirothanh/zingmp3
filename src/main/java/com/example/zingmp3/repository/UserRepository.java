package com.example.zingmp3.repository;

import com.example.zingmp3.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Boolean existsByEmail(String email);

    Optional<User> findByUsername(String userName);

    Optional<User> findByEmail(String email);
}
