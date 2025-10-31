package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Level;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LevelRepository extends MongoRepository<Level, String> {
    Optional<Level> findByLevelName(String levelName);
}
