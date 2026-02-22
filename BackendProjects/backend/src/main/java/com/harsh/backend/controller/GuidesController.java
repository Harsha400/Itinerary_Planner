package com.harsh.backend.controller;
import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import com.harsh.backend.model.Guides;
import com.harsh.backend.repository.GuidesRepository;

@RestController
@RequestMapping("/api/guides")
@CrossOrigin(origins = "*")

public class GuidesController {
    @Autowired
    private GuidesRepository guidesRepository;

    @GetMapping("/city/{cityName}")
    public List<Guides> getGuidesByCity(@PathVariable String cityName) {
        return guidesRepository.findByCity_CityName(cityName);
    }

}
