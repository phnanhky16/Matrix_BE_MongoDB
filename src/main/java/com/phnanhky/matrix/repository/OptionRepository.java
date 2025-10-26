package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Options;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OptionRepository extends JpaRepository<Options, Integer> {
    List<Options> findByIsCorrect(Boolean isCorrect);
    List<Options> findAllByOrderByOptionOrder();
    List<Options> findByQuestionQuestionIdOrderByOptionOrder(Integer questionId);
}
