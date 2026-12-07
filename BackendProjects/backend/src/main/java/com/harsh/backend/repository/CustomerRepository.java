package com.harsh.backend.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.harsh.backend.model.Customer;


public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    Customer findByEmail(String email);
}

