package com.example.zingmp3.service;

import com.example.zingmp3.dto.SongResponseDTO;
import com.example.zingmp3.entity.Song;
import com.example.zingmp3.entity.User;
import com.example.zingmp3.repository.SongRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SongService {
    private final SongRepository songRepository;
    private final UserService userService;

    public List<SongResponseDTO> getAllSongs() {
        List<Song> songs = songRepository.findAll();

        return songs.stream().map(song -> SongResponseDTO.builder()
                .id(song.getId())
                .title(song.getTitle())
                .duration(song.getDuration())
                .filePath(song.getFilePath())
                .artistName(song.getUploader().getDisplayName())
                .build()
        ).collect(Collectors.toList());
    }

    public Song addSong(Song song) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        song.setUploader(user);

        return songRepository.save(song);
    }
}
