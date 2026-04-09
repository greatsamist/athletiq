package com.athletiq.athletiq.service;

import com.athletiq.athletiq.dto.ManualPlanRequest;
import com.athletiq.athletiq.entity.PlanDay;
import com.athletiq.athletiq.entity.PlanExercise;
import com.athletiq.athletiq.entity.WorkoutPlan;
import com.athletiq.athletiq.enums.PlanSource;
import com.athletiq.athletiq.enums.WorkoutType;
import com.athletiq.athletiq.exception.ResourceNotFoundException;
import com.athletiq.athletiq.repository.AthleteRepository;
import com.athletiq.athletiq.repository.PlanDayRepository;
import com.athletiq.athletiq.repository.PlanExerciseRepository;
import com.athletiq.athletiq.repository.WorkoutPlanRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WorkoutPlanService {

    private final WorkoutPlanRepository workoutPlanRepository;
    private final AthleteRepository athleteRepository;
    private final PlanDayRepository planDayRepository;
    private final PlanExerciseRepository planExerciseRepository;

    public WorkoutPlanService(WorkoutPlanRepository workoutPlanRepository,
                              AthleteRepository athleteRepository,
                              PlanDayRepository planDayRepository,
                              PlanExerciseRepository planExerciseRepository) {
        this.workoutPlanRepository = workoutPlanRepository;
        this.athleteRepository = athleteRepository;
        this.planDayRepository = planDayRepository;
        this.planExerciseRepository = planExerciseRepository;
    }

    public WorkoutPlan createManualPlan(Long athleteId, ManualPlanRequest request) {
        if (!athleteRepository.existsById(athleteId)) {
            throw new ResourceNotFoundException("Athlete not found with id: " + athleteId);
        }

        WorkoutPlan plan = new WorkoutPlan();
        plan.setAthleteId(athleteId);
        plan.setName(request.getName());
        plan.setGoal(request.getGoal());
        plan.setSource(PlanSource.USER);
        plan = workoutPlanRepository.save(plan);

        List<PlanDay> savedDays = new ArrayList<>();
        if (request.getDays() != null) {
            for (ManualPlanRequest.DayRequest dayReq : request.getDays()) {
                PlanDay day = new PlanDay();
                day.setPlanId(plan.getId());
                day.setDayName(dayReq.getDayName());
                day.setFocus(dayReq.getFocus());
                day.setWorkoutType(WorkoutType.valueOf(dayReq.getWorkoutType().toUpperCase()));
                day = planDayRepository.save(day);

                List<PlanExercise> savedExercises = new ArrayList<>();
                if (dayReq.getExercises() != null) {
                    for (ManualPlanRequest.ExerciseRequest exReq : dayReq.getExercises()) {
                        PlanExercise ex = new PlanExercise();
                        ex.setDayId(day.getId());
                        ex.setName(exReq.getName());
                        ex.setSets(exReq.getSets());
                        ex.setReps(exReq.getReps());
                        ex.setWeight(exReq.getWeight());
                        savedExercises.add(planExerciseRepository.save(ex));
                    }
                }
                day.setExercises(savedExercises);
                savedDays.add(day);
            }
        }
        plan.setDays(savedDays);
        return plan;
    }

    public List<WorkoutPlan> getPlansForAthlete(Long athleteId) {
        List<WorkoutPlan> plans = workoutPlanRepository.findByAthleteIdOrderByCreatedAtDesc(athleteId);
        for (WorkoutPlan plan : plans) {
            plan.setDays(loadDays(plan.getId()));
        }
        return plans;
    }

    public WorkoutPlan getPlan(Long planId) {
        WorkoutPlan plan = workoutPlanRepository.findById(planId)
                .orElseThrow(() -> new ResourceNotFoundException("Workout plan not found with id: " + planId));
        plan.setDays(loadDays(planId));
        return plan;
    }

    private List<PlanDay> loadDays(Long planId) {
        List<PlanDay> days = planDayRepository.findByPlanId(planId);
        for (PlanDay day : days) {
            day.setExercises(planExerciseRepository.findByDayId(day.getId()));
        }
        return days;
    }
}
