package com.career.framework.model;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import org.springframework.data.neo4j.core.support.UUIDStringGenerator;

import java.time.LocalDate;

@Node
public class LearningItem {
    @Id @GeneratedValue(UUIDStringGenerator.class)
    private String id;
    private String title;
    private String targetType; // "Competency" or "Skill"
    private String status; // "Planned", "InProgress", "Done", "Blocked"
    private Integer priority;
    private Integer plannedHours;
    private LocalDate createdAt;
    private LocalDate dueDate;
    private LocalDate completedAt;
    private String evidenceUrl;

    @Relationship(type = "TARGETS", direction = Relationship.Direction.OUTGOING)
    private Object target; // Can be Competency or Skill

    // Constructors
    public LearningItem() {
        this.createdAt = LocalDate.now();
        this.status = "Planned";
    }

    public LearningItem(String title, String targetType) {
        this();
        this.title = title;
        this.targetType = targetType;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTargetType() { return targetType; }
    public void setTargetType(String targetType) { this.targetType = targetType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getPriority() { return priority; }
    public void setPriority(Integer priority) { this.priority = priority; }

    public Integer getPlannedHours() { return plannedHours; }
    public void setPlannedHours(Integer plannedHours) { this.plannedHours = plannedHours; }

    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDate getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDate completedAt) { this.completedAt = completedAt; }

    public String getEvidenceUrl() { return evidenceUrl; }
    public void setEvidenceUrl(String evidenceUrl) { this.evidenceUrl = evidenceUrl; }

    public Object getTarget() { return target; }
    public void setTarget(Object target) { this.target = target; }
}
