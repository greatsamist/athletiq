package com.athletiq.athletiq.controller;

import com.athletiq.athletiq.dto.ManualPlanRequest;
import com.athletiq.athletiq.entity.WorkoutPlan;
import com.athletiq.athletiq.service.WorkoutPlanService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/athletes/{athleteId}/plans")
public class WorkoutPlanController {

    private final WorkoutPlanService workoutPlanService;

    public WorkoutPlanController(WorkoutPlanService workoutPlanService) {
        this.workoutPlanService = workoutPlanService;
    }

    @PostMapping
    public ResponseEntity<WorkoutPlan> createPlan(@PathVariable Long athleteId,
                                                  @RequestBody ManualPlanRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workoutPlanService.createManualPlan(athleteId, request));
    }

    @GetMapping
    public ResponseEntity<List<WorkoutPlan>> getPlans(@PathVariable Long athleteId) {
        return ResponseEntity.ok(workoutPlanService.getPlansForAthlete(athleteId));
    }

    @GetMapping("/{planId}")
    public ResponseEntity<WorkoutPlan> getPlan(@PathVariable Long athleteId,
                                               @PathVariable Long planId) {
        return ResponseEntity.ok(workoutPlanService.getPlan(planId));
    }
}
