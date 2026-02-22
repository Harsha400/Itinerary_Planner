/*package com.harsh.backend.controller;

import com.harsh.backend.model.Plan;
import com.harsh.backend.repository.PlanRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/itinerary")
@CrossOrigin(origins = "*")
public class ItineraryController {

    private final PlanRepository planRepository;

    public ItineraryController(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    @GetMapping("/customer/{customerId}")
    public List<Plan> getFullItinerary(@PathVariable Integer customerId) {
        return planRepository.findFullPlanByCustomerId(customerId);
    }

}*/

