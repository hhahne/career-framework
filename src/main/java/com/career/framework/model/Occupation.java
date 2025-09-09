package com.career.framework.model;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import org.springframework.data.neo4j.core.support.UUIDStringGenerator;

import java.util.HashSet;
import java.util.Set;

@Node
public class Occupation {
    @Id @GeneratedValue(UUIDStringGenerator.class)
    private String id;
    private String name;
    private String description;
    private String level; // Junior, Mid, Senior, Lead, etc.

    @Relationship(type = "REQUIRES_COMPETENCY", direction = Relationship.Direction.OUTGOING)
    private Set<Competency> requiredCompetencies = new HashSet<>();

    @Relationship(type = "REQUIRES_SKILL", direction = Relationship.Direction.OUTGOING)
    private Set<Skill> requiredSkills = new HashSet<>();

    // Constructors
    public Occupation() {}

    public Occupation(String name, String description, String level) {
        this.name = name;
        this.description = description;
        this.level = level;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public Set<Competency> getRequiredCompetencies() { return requiredCompetencies; }
    public void setRequiredCompetencies(Set<Competency> requiredCompetencies) { this.requiredCompetencies = requiredCompetencies; }

    public Set<Skill> getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(Set<Skill> requiredSkills) { this.requiredSkills = requiredSkills; }
}
