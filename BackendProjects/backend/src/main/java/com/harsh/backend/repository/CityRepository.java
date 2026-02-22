package com.harsh.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harsh.backend.model.City;

public interface CityRepository extends JpaRepository<City, Integer> {
    City findByCityName(String cityName);
}

