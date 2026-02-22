package com.harsh.backend.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.harsh.backend.model.Guides;

public interface GuidesRepository extends JpaRepository<Guides, Integer> {
    List <Guides> findByCity_CityName(String cityName);
}
