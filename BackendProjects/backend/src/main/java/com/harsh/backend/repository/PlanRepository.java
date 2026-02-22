package com.harsh.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.harsh.backend.model.Plan;
import java.util.List;

public interface PlanRepository extends JpaRepository<Plan, Integer> {

    @Query("SELECT p FROM Plan p WHERE p.customer.customerid = :customerId")
    List<Plan> findByCustomerId(@Param("customerId") Integer customerId);
}


/*public interface PlanRepository extends JpaRepository<Plan, Integer> {

    @Query("SELECT DISTINCT p FROM Plan p " +
            "LEFT JOIN FETCH p.daysplans d " +
            "LEFT JOIN FETCH d.placesplans pp " +
            "LEFT JOIN FETCH pp.place pl " +
            "LEFT JOIN FETCH pl.placetags " +
            "WHERE p.customer.customerid = :customerId")
    List<Plan> findFullPlanByCustomerId(@Param("customerId") Integer customerId);
}*/


/*package com.harsh.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harsh.backend.model.Plan;

public interface PlanRepository extends JpaRepository<Plan, Integer> {
}*/
