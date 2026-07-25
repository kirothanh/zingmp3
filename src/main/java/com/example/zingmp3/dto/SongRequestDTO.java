package com.example.zingmp3.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SongRequestDTO {
    @NotBlank(message = "Title cannot be empty")
    private String title;

    @NotNull(message = "Duration cannot be empty")
    @Min(value = 5, message = "Duration must greater than 5s")
    private Integer duration;

    @NotBlank(message = "File path cannot be empty")
    private String filePath;
}
