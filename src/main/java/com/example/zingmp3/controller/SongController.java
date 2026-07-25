package com.example.zingmp3.controller;

import com.example.zingmp3.dto.SongRequestDTO;
import com.example.zingmp3.entity.Song;
import com.example.zingmp3.service.SongService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/songs")
@RequiredArgsConstructor
public class SongController {
    private final SongService songService;

    @GetMapping
    public ResponseEntity<?> getAllSongs() {
        return ResponseEntity.ok(songService.getAllSongs());
    }

    @PreAuthorize("hasRole('ARTIST')")
    @PostMapping
    public ResponseEntity<?> uploadSong(@Valid @RequestBody SongRequestDTO songInfo) {
        Song newSong = new Song();

        newSong.setTitle(songInfo.getTitle());
        newSong.setDuration(songInfo.getDuration());
        newSong.setFilePath(songInfo.getFilePath());

        songService.addSong(newSong);

        return ResponseEntity.ok("Added song successfully! " +  songInfo.getTitle());
    }
}
