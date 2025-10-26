package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Integer> {
    Optional<Subject> findBySubjectCode(String subjectCode);
    Optional<Subject> findBySubjectName(String subjectName);
}
