package com.harsh.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harsh.backend.model.Placetag;

public interface PlacetagRepository extends JpaRepository<Placetag, Integer> {
}

