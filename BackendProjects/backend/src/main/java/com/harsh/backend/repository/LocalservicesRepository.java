package com.harsh.backend.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.harsh.backend.model.Localservices;

public interface LocalservicesRepository extends JpaRepository<Localservices, Integer> {
    List <Localservices> findByCity_CityName(String cityName);
}

    

