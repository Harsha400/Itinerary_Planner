package com.harsh.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harsh.backend.model.Placesplan;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
public interface PlacesplanRepository extends JpaRepository<Placesplan, Integer> {
    @Query("SELECT p FROM Placesplan p WHERE p.daysplan.daysplanid = :daysPlanId")
    List<Placesplan> findByDaysPlanId(@Param("daysPlanId") Integer daysPlanId);
}
