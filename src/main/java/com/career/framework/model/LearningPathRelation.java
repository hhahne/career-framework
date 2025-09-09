package com.career.framework.model;

import org.springframework.data.neo4j.core.schema.RelationshipId;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;

import java.time.LocalDate;

@RelationshipProperties
public class LearningPathRelation {
    @RelationshipId
    private Long id;
    
    private LocalDate assignedAt;
    
    @TargetNode
    private LearningPath learningPath;

    public LearningPathRelation() {}

    public LearningPathRelation(LearningPath learningPath, LocalDate assignedAt) {
        this.learningPath = learningPath;
        this.assignedAt = assignedAt;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getAssignedAt() { return assignedAt; }
    public void setAssignedAt(LocalDate assignedAt) { this.assignedAt = assignedAt; }

    public LearningPath getLearningPath() { return learningPath; }
    public void setLearningPath(LearningPath learningPath) { this.learningPath = learningPath; }
}
