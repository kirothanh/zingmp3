package com.example.zingmp3.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SongResponseDTO {
    private Long id;
    private String title;
    private Integer duration;
    private String filePath;
    private Long listenCount;
    private String artistName;
}
