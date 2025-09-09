package com.career.framework.repository;

import com.career.framework.model.Occupation;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OccupationRepository extends Neo4jRepository<Occupation, String> {
    Optional<Occupation> findByName(String name);
    List<Occupation> findByLevel(String level);
    
    @Query("MATCH (o:Occupation {name: $occupationName})-[:REQUIRES_COMPETENCY]->(c:Competency) " +
           "OPTIONAL MATCH (e:Employee)-[:OCCUPIED_AS]->(o), (e)-[:HAS_COMPETENCY]->(c) " +
           "WITH c, COUNT(e) AS employeeCount " +
           "RETURN c.name AS competencyName, " +
           "CASE " +
           "  WHEN employeeCount = 0 THEN 'Missing' " +
           "  WHEN employeeCount > 3 THEN 'Well Covered' " +
           "  ELSE 'Partially Covered' " +
           "END AS coverageStatus, " +
           "employeeCount AS numberOfEmployees " +
           "ORDER BY coverageStatus, c.name")
    List<CompetencyCoverage> getCompetencyCoverageHeatMap(String occupationName);
    
    interface CompetencyCoverage {
        String getCompetencyName();
        String getCoverageStatus();
        Integer getNumberOfEmployees();
    }
}
