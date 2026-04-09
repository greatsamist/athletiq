package com.athletiq.athletiq.service;

import com.athletiq.athletiq.dto.WorkoutLogRequest;
import com.athletiq.athletiq.entity.WorkoutLog;
import com.athletiq.athletiq.exception.ResourceNotFoundException;
import com.athletiq.athletiq.repository.AthleteRepository;
import com.athletiq.athletiq.repository.PlanDayRepository;
import com.athletiq.athletiq.repository.WorkoutLogRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class WorkoutLogService {

    private final WorkoutLogRepository workoutLogRepository;
    private final AthleteRepository athleteRepository;
    private final PlanDayRepository planDayRepository;

    public WorkoutLogService(WorkoutLogRepository workoutLogRepository,
                             AthleteRepository athleteRepository,
                             PlanDayRepository planDayRepository) {
        this.workoutLogRepository = workoutLogRepository;
        this.athleteRepository = athleteRepository;
        this.planDayRepository = planDayRepository;
    }

    public WorkoutLog logWorkout(Long athleteId, WorkoutLogRequest request) {
        if (!athleteRepository.existsById(athleteId)) {
            throw new ResourceNotFoundException("Athlete not found with id: " + athleteId);
        }
        if (!planDayRepository.existsById(request.getPlanDayId())) {
            throw new ResourceNotFoundException("Plan day not found with id: " + request.getPlanDayId());
        }

        WorkoutLog log = new WorkoutLog();
        log.setAthleteId(athleteId);
        log.setPlanDayId(request.getPlanDayId());
        log.setNotes(request.getNotes());

        return workoutLogRepository.save(log);
    }

    public List<WorkoutLog> getLogsForAthlete(Long athleteId) {
        return workoutLogRepository.findByAthleteIdOrderByLoggedAtDesc(athleteId);
    }

    public Map<String, Object> getProgressSummary(Long athleteId) {
        long total = workoutLogRepository.countByAthleteId(athleteId);
        long strength = workoutLogRepository.countStrengthByAthlete(athleteId);
        long cardio = workoutLogRepository.countCardioByAthlete(athleteId);

        Map<String, Object> summary = new HashMap<>();
        summary.put("athleteId", athleteId);
        summary.put("totalWorkoutsLogged", total);
        summary.put("strengthSessions", strength);
        summary.put("cardioSessions", cardio);
        summary.put("otherSessions", total - strength - cardio);
        return summary;
    }
}
