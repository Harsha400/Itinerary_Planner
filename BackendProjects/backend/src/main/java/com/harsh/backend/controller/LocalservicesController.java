package com.harsh.backend.controller;
import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import com.harsh.backend.model.Localservices;

import com.harsh.backend.repository.LocalservicesRepository;

@RestController
@RequestMapping("/api/local-services")
@CrossOrigin(origins = "*")

public class LocalservicesController {
    @Autowired
    private LocalservicesRepository localservicesRepository;

    @GetMapping("/city/{cityName}")
    public List<Localservices> getLocalservicesByCity(@PathVariable String cityName) {
        return localservicesRepository.findByCity_CityName(cityName);
    }
    
}
