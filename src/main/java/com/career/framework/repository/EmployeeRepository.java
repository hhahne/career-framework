package com.career.framework.repository;

import com.career.framework.model.Employee;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends Neo4jRepository<Employee, String> {
    Optional<Employee> findByName(String name);
    List<Employee> findByDepartment(String department);
    
    @Query("MATCH (e:Employee {name: $name})-[:OCCUPIED_AS]->(o:Occupation)-[:REQUIRES_COMPETENCY]->(c:Competency) " +
           "WHERE NOT (e)-[:HAS_COMPETENCY]->(c) " +
           "RETURN c.name AS competencyName, c.description AS competencyDescription")
    List<MissingCompetency> findMissingCompetenciesForEmployee(String name);
    
    interface MissingCompetency {
        String getCompetencyName();
        String getCompetencyDescription();
    }
}
