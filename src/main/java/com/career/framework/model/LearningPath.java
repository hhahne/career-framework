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
public class LearningPath {
    @Id @GeneratedValue(UUIDStringGenerator.class)
    private String id;
    private String title;
    private LocalDate periodStart;
    private LocalDate periodEnd;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private Boolean isActive;
    private Integer version;

    @Relationship(type = "INCLUDES", direction = Relationship.Direction.OUTGOING)
    private Set<LearningItem> items = new HashSet<>();

    // Constructors
    public LearningPath() {
        this.createdAt = LocalDate.now();
        this.updatedAt = LocalDate.now();
        this.isActive = true;
        this.version = 1;
    }

    public LearningPath(String title, LocalDate periodStart, LocalDate periodEnd) {
        this();
        this.title = title;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDate getPeriodStart() { return periodStart; }
    public void setPeriodStart(LocalDate periodStart) { this.periodStart = periodStart; }

    public LocalDate getPeriodEnd() { return periodEnd; }
    public void setPeriodEnd(LocalDate periodEnd) { this.periodEnd = periodEnd; }

    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }

    public LocalDate getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDate updatedAt) { this.updatedAt = updatedAt; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public Integer getVersion() { return version; }
    public void setVersion(Integer version) { this.version = version; }

    public Set<LearningItem> getItems() { return items; }
    public void setItems(Set<LearningItem> items) { this.items = items; }
}
