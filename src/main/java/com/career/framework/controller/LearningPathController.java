package com.career.framework.controller;

import com.career.framework.model.LearningPath;
import com.career.framework.repository.LearningPathRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/learning-paths")
@CrossOrigin(origins = "*")
public class LearningPathController {

    @Autowired
    private LearningPathRepository learningPathRepository;

    @GetMapping
    public List<LearningPath> getAllLearningPaths() {
        return learningPathRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LearningPath> getLearningPathById(@PathVariable String id) {
        Optional<LearningPath> learningPath = learningPathRepository.findById(id);
        return learningPath.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/active")
    public List<LearningPath> getActiveLearningPaths() {
        return learningPathRepository.findByIsActive(true);
    }

    @GetMapping("/by-title/{title}")
    public List<LearningPath> getLearningPathsByTitle(@PathVariable String title) {
        return learningPathRepository.findByTitle(title);
    }

    @PostMapping
    public LearningPath createLearningPath(@RequestBody LearningPath learningPath) {
        return learningPathRepository.save(learningPath);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LearningPath> updateLearningPath(@PathVariable String id, @RequestBody LearningPath learningPathDetails) {
        Optional<LearningPath> optionalLearningPath = learningPathRepository.findById(id);
        if (optionalLearningPath.isPresent()) {
            LearningPath learningPath = optionalLearningPath.get();
            learningPath.setTitle(learningPathDetails.getTitle());
            learningPath.setPeriodStart(learningPathDetails.getPeriodStart());
            learningPath.setPeriodEnd(learningPathDetails.getPeriodEnd());
            learningPath.setIsActive(learningPathDetails.getIsActive());
            return ResponseEntity.ok(learningPathRepository.save(learningPath));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLearningPath(@PathVariable String id) {
        if (learningPathRepository.existsById(id)) {
            learningPathRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
