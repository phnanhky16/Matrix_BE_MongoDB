package com.phnanhky.matrix.dto.level;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LevelRequest {
    private String levelName;
    private Integer difficultyScore;
    private String description;
}
