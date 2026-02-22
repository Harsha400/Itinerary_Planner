package com.harsh.backend.controller;

import com.harsh.backend.model.Daysplan;
import com.harsh.backend.repository.DaysplanRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/daysplans")
@CrossOrigin(origins = "*")
public class DaysplanController {

    private final DaysplanRepository daysplanRepository;

    public DaysplanController(DaysplanRepository daysplanRepository) {
        this.daysplanRepository = daysplanRepository;
    }

    @GetMapping
    public List<Daysplan> getAllDaysplans() {
        return daysplanRepository.findAll();
    }
    @GetMapping("/plan/{planId}")
    public List<Daysplan> getDaysByPlan(@PathVariable Integer planId) {
        return daysplanRepository.findByPlanId(planId);
    }
}

