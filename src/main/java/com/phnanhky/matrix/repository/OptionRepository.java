package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Options;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OptionRepository extends MongoRepository<Options, String> {
    List<Options> findByIsCorrect(Boolean isCorrect);
    List<Options> findAllByOrderByOptionOrder();
    List<Options> findByQuestionIdOrderByOptionOrder(String questionId);
}
