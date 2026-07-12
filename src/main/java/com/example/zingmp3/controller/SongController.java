package com.example.zingmp3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/songs")
public class SongController {

    @PreAuthorize("hasRole('ARTIST')")
    @PostMapping
    public ResponseEntity<?> uploadSong() {
        return ResponseEntity.ok("Great! You're a artist and upload song successfully!");
    }
}
