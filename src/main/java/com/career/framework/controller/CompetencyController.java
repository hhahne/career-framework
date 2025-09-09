package com.career.framework.controller;

import com.career.framework.model.Competency;
import com.career.framework.repository.CompetencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/competencies")
@CrossOrigin(origins = "*")
public class CompetencyController {

    @Autowired
    private CompetencyRepository competencyRepository;

    @GetMapping
    public List<Competency> getAllCompetencies() {
        return competencyRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Competency> getCompetencyById(@PathVariable String id) {
        Optional<Competency> competency = competencyRepository.findById(id);
        return competency.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/by-name/{name}")
    public ResponseEntity<Competency> getCompetencyByName(@PathVariable String name) {
        Optional<Competency> competency = competencyRepository.findByName(name);
        return competency.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/by-category/{category}")
    public List<Competency> getCompetenciesByCategory(@PathVariable String category) {
        return competencyRepository.findByCategory(category);
    }

    @PostMapping
    public Competency createCompetency(@RequestBody Competency competency) {
        return competencyRepository.save(competency);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Competency> updateCompetency(@PathVariable String id, @RequestBody Competency competencyDetails) {
        Optional<Competency> optionalCompetency = competencyRepository.findById(id);
        if (optionalCompetency.isPresent()) {
            Competency competency = optionalCompetency.get();
            competency.setName(competencyDetails.getName());
            competency.setDescription(competencyDetails.getDescription());
            competency.setCategory(competencyDetails.getCategory());
            return ResponseEntity.ok(competencyRepository.save(competency));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCompetency(@PathVariable String id) {
        if (competencyRepository.existsById(id)) {
            competencyRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
