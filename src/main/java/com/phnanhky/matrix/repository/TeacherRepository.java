package com.phnanhky.matrix.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.phnanhky.matrix.entity.Teacher;

@Repository
public interface TeacherRepository extends MongoRepository<Teacher, String> {
    Optional<Teacher> findByEmail(String email);
    List<Teacher> findByStatus(Teacher.TeacherStatus status);
}
