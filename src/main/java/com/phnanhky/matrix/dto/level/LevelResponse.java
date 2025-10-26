package com.phnanhky.matrix.dto.level;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LevelResponse {
    private Integer levelId;
    private String levelName;
    private Integer difficultyScore;
    private String description;
    private LocalDateTime createdAt;
}
