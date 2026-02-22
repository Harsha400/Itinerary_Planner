package com.harsh.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harsh.backend.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}

