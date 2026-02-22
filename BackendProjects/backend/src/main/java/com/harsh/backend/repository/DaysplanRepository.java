package com.harsh.backend.repository;
import com.harsh.backend.model.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import com.harsh.backend.model.Daysplan;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DaysplanRepository extends JpaRepository<Daysplan, Integer> {
    @Query("SELECT d FROM Daysplan d WHERE d.plan.planid = :planId")
    List<Daysplan> findByPlanId(@Param("planId") Integer planId);

    Daysplan findByPlanAndDay(Plan plan, Integer day);
}
