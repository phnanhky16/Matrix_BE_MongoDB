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
public class MatrixQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "matrix_id")
    private Matrix matrix;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;

    private Integer questionOrder;
    private Double marksAllocated;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
