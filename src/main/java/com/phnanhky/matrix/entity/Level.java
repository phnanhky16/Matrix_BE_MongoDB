package com.phnanhky.matrix.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Level {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer levelId;

    @Column(unique = true)
    private String levelName;

    private Integer difficultyScore;
    private String description;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
