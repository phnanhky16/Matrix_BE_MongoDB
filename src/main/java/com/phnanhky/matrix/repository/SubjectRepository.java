package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Subject;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubjectRepository extends MongoRepository<Subject, String> {
    Optional<Subject> findBySubjectCode(String subjectCode);
    Optional<Subject> findBySubjectName(String subjectName);
}
