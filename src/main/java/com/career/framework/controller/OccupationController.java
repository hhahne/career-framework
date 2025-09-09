package com.career.framework.controller;

import com.career.framework.model.Occupation;
import com.career.framework.repository.OccupationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/occupations")
@CrossOrigin(origins = "*")
public class OccupationController {

    @Autowired
    private OccupationRepository occupationRepository;

    @GetMapping
    public List<Occupation> getAllOccupations() {
        return occupationRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Occupation> getOccupationById(@PathVariable String id) {
        Optional<Occupation> occupation = occupationRepository.findById(id);
        return occupation.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/by-name/{name}")
    public ResponseEntity<Occupation> getOccupationByName(@PathVariable String name) {
        Optional<Occupation> occupation = occupationRepository.findByName(name);
        return occupation.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/by-level/{level}")
    public List<Occupation> getOccupationsByLevel(@PathVariable String level) {
        return occupationRepository.findByLevel(level);
    }

    @PostMapping
    public Occupation createOccupation(@RequestBody Occupation occupation) {
        return occupationRepository.save(occupation);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Occupation> updateOccupation(@PathVariable String id, @RequestBody Occupation occupationDetails) {
        Optional<Occupation> optionalOccupation = occupationRepository.findById(id);
        if (optionalOccupation.isPresent()) {
            Occupation occupation = optionalOccupation.get();
            occupation.setName(occupationDetails.getName());
            occupation.setDescription(occupationDetails.getDescription());
            occupation.setLevel(occupationDetails.getLevel());
            return ResponseEntity.ok(occupationRepository.save(occupation));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOccupation(@PathVariable String id) {
        if (occupationRepository.existsById(id)) {
            occupationRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{name}/competency-coverage")
    public List<OccupationRepository.CompetencyCoverage> getCompetencyCoverage(@PathVariable String name) {
        return occupationRepository.getCompetencyCoverageHeatMap(name);
    }
}
