package com.career.framework.controller;

import com.career.framework.repository.EmployeeRepository;
import com.career.framework.repository.OccupationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin(origins = "*")
public class AnalyticsController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private OccupationRepository occupationRepository;

    @GetMapping("/employees/{name}/missing-competencies")
    public List<EmployeeRepository.MissingCompetency> getEmployeeMissingCompetencies(@PathVariable String name) {
        return employeeRepository.findMissingCompetenciesForEmployee(name);
    }

    @GetMapping("/occupations/{name}/competency-coverage")
    public List<OccupationRepository.CompetencyCoverage> getOccupationCompetencyCoverage(@PathVariable String name) {
        return occupationRepository.getCompetencyCoverageHeatMap(name);
    }
}
