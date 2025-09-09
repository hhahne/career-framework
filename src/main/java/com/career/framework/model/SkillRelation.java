package com.career.framework.model;

import org.springframework.data.neo4j.core.schema.RelationshipId;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;

import java.time.LocalDate;

@RelationshipProperties
public class SkillRelation {
    @RelationshipId
    private Long id;
    
    private LocalDate dateAcquired;
    
    @TargetNode
    private Skill skill;

    public SkillRelation() {}

    public SkillRelation(Skill skill, LocalDate dateAcquired) {
        this.skill = skill;
        this.dateAcquired = dateAcquired;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateAcquired() { return dateAcquired; }
    public void setDateAcquired(LocalDate dateAcquired) { this.dateAcquired = dateAcquired; }

    public Skill getSkill() { return skill; }
    public void setSkill(Skill skill) { this.skill = skill; }
}
