package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.QuestionType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QuestionTypeRepository extends MongoRepository<QuestionType, String> {
    Optional<QuestionType> findByTypeName(String typeName);
}
