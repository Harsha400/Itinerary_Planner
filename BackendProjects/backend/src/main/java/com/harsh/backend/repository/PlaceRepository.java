package com.harsh.backend.repository;

import com.harsh.backend.model.City;
import org.springframework.data.jpa.repository.JpaRepository;
import com.harsh.backend.model.Place;

import java.util.List;

public interface PlaceRepository extends JpaRepository<Place, Integer> {
    List<Place> findByCity(City city);
}

