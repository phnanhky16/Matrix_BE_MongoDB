package com.phnanhky.matrix.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentAnswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer answerId;

    @ManyToOne
    @JoinColumn(name = "session_id", nullable = false)
    private ExamSession examSession;

    @ManyToOne
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    @ManyToOne
    @JoinColumn(name = "selected_option_id")
    private Options selectedOption;

    @Column(columnDefinition = "TEXT")
    private String textAnswer; // For essay, fill-in-blank questions

    private Boolean isCorrect;

    @CreationTimestamp
    private LocalDateTime answeredAt;
}
