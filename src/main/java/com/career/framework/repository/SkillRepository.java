package com.career.framework.repository;

import com.career.framework.model.Skill;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SkillRepository extends Neo4jRepository<Skill, String> {
    Optional<Skill> findByName(String name);
    List<Skill> findByCategory(String category);
}
