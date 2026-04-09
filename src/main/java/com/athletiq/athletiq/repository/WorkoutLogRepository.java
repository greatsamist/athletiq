package com.athletiq.athletiq.repository;

import com.athletiq.athletiq.entity.WorkoutLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WorkoutLogRepository extends JpaRepository<WorkoutLog, Long> {
    List<WorkoutLog> findByAthleteIdOrderByLoggedAtDesc(Long athleteId);

    long countByAthleteId(Long athleteId);

    @Query(value = "SELECT COUNT(*) FROM workout_log wl JOIN plan_day pd ON pd.id = wl.plan_day_id WHERE wl.athlete_id = :athleteId AND pd.workout_type = 'STRENGTH'", nativeQuery = true)
    long countStrengthByAthlete(@Param("athleteId") Long athleteId);

    @Query(value = "SELECT COUNT(*) FROM workout_log wl JOIN plan_day pd ON pd.id = wl.plan_day_id WHERE wl.athlete_id = :athleteId AND pd.workout_type = 'CARDIO'", nativeQuery = true)
    long countCardioByAthlete(@Param("athleteId") Long athleteId);
}
