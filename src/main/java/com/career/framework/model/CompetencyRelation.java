package com.career.framework.model;

import org.springframework.data.neo4j.core.schema.RelationshipId;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;

import java.time.LocalDate;

@RelationshipProperties
public class CompetencyRelation {
    @RelationshipId
    private Long id;
    
    private LocalDate dateAcquired;
    
    @TargetNode
    private Competency competency;

    public CompetencyRelation() {}

    public CompetencyRelation(Competency competency, LocalDate dateAcquired) {
        this.competency = competency;
        this.dateAcquired = dateAcquired;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateAcquired() { return dateAcquired; }
    public void setDateAcquired(LocalDate dateAcquired) { this.dateAcquired = dateAcquired; }

    public Competency getCompetency() { return competency; }
    public void setCompetency(Competency competency) { this.competency = competency; }
}
