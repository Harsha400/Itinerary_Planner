package com.harsh.backend.controller;

import com.harsh.backend.model.Placesplan;
import com.harsh.backend.repository.PlacesplanRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/placesplans")
@CrossOrigin(origins = "*")
public class PlacesplanController {

    private final PlacesplanRepository placesplanRepository;

    public PlacesplanController(PlacesplanRepository placesplanRepository) {
        this.placesplanRepository = placesplanRepository;
    }

    @GetMapping("/day/{daysPlanId}")
    public List<Placesplan> getPlacesByDay(@PathVariable Integer daysPlanId) {
        return placesplanRepository.findByDaysPlanId(daysPlanId);
    }
}

