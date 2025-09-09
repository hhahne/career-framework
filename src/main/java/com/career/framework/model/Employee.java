package com.career.framework.model;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import org.springframework.data.neo4j.core.support.UUIDStringGenerator;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Node
public class Employee {
    @Id @GeneratedValue(UUIDStringGenerator.class)
    private String id;
    private String name;
    private String email;
    private String department;
    private LocalDate joinDate;

    @Relationship(type = "OCCUPIED_AS", direction = Relationship.Direction.OUTGOING)
    private Set<Occupation> occupations = new HashSet<>();

    @Relationship(type = "HAS_COMPETENCY", direction = Relationship.Direction.OUTGOING)
    private Set<CompetencyRelation> competencies = new HashSet<>();

    @Relationship(type = "HAS_SKILL", direction = Relationship.Direction.OUTGOING)
    private Set<SkillRelation> skills = new HashSet<>();

    @Relationship(type = "HAS_LEARNING_PATH", direction = Relationship.Direction.OUTGOING)
    private Set<LearningPathRelation> learningPaths = new HashSet<>();

    // Constructors
    public Employee() {}

    public Employee(String name, String email, String department) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.joinDate = LocalDate.now();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }

    public Set<Occupation> getOccupations() { return occupations; }
    public void setOccupations(Set<Occupation> occupations) { this.occupations = occupations; }

    public Set<CompetencyRelation> getCompetencies() { return competencies; }
    public void setCompetencies(Set<CompetencyRelation> competencies) { this.competencies = competencies; }

    public Set<SkillRelation> getSkills() { return skills; }
    public void setSkills(Set<SkillRelation> skills) { this.skills = skills; }

    public Set<LearningPathRelation> getLearningPaths() { return learningPaths; }
    public void setLearningPaths(Set<LearningPathRelation> learningPaths) { this.learningPaths = learningPaths; }
}
