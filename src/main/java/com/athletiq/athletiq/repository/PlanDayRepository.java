package com.athletiq.athletiq.repository;

import com.athletiq.athletiq.entity.PlanDay;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanDayRepository extends JpaRepository<PlanDay, Long> {
    List<PlanDay> findByPlanId(Long planId);
}
