package com.career.framework.repository;

import com.career.framework.model.LearningPath;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LearningPathRepository extends Neo4jRepository<LearningPath, String> {
    List<LearningPath> findByIsActive(Boolean isActive);
    List<LearningPath> findByTitle(String title);
}
