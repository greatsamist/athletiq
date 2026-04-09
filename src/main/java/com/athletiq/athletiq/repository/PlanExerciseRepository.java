package com.athletiq.athletiq.repository;

import com.athletiq.athletiq.entity.PlanExercise;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanExerciseRepository extends JpaRepository<PlanExercise, Long> {
    List<PlanExercise> findByDayId(Long dayId);
}
