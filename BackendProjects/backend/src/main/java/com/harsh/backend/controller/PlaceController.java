package com.harsh.backend.controller;

import com.harsh.backend.dto.PlaceDTO;
import com.harsh.backend.mapper.PlaceMapper;
import com.harsh.backend.model.City;
import com.harsh.backend.model.Place;
import com.harsh.backend.repository.CityRepository;
import com.harsh.backend.repository.PlaceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/places")
@CrossOrigin(origins = "*")  // allows React to call backend
public class PlaceController {

    private final PlaceRepository placeRepository;
    private final CityRepository cityRepository;

    public PlaceController(PlaceRepository placeRepository, CityRepository cityRepository) {
        this.placeRepository = placeRepository;
        this.cityRepository = cityRepository;
    }

    @GetMapping
    public List<Place> getAllPlaces() {
        return placeRepository.findAll();
    }

    @GetMapping("/city/{cityName}")
    public List<PlaceDTO> getPlacesByCity(@PathVariable String cityName) {

        City city = cityRepository.findByCityName(cityName);

        if (city == null) {
            throw new RuntimeException("City not found");
        }

        return placeRepository.findByCity(city)
                .stream()
                .map(PlaceMapper::toDTO)
                .toList();
    }
}
