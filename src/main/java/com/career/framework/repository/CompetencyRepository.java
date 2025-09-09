package com.career.framework.repository;

import com.career.framework.model.Competency;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompetencyRepository extends Neo4jRepository<Competency, String> {
    Optional<Competency> findByName(String name);
    List<Competency> findByCategory(String category);
}
