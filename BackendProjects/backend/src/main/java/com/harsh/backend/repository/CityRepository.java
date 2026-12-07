package com.harsh.backend.repository;
import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import com.harsh.backend.model.City;

public interface CityRepository extends JpaRepository<City, Integer> {
    City findByCityName(String cityName);
}

