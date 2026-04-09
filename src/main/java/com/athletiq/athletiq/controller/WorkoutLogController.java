package com.athletiq.athletiq.controller;

import com.athletiq.athletiq.dto.WorkoutLogRequest;
import com.athletiq.athletiq.entity.WorkoutLog;
import com.athletiq.athletiq.service.WorkoutLogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/athletes/{athleteId}/logs")
public class WorkoutLogController {

    private final WorkoutLogService workoutLogService;

    public WorkoutLogController(WorkoutLogService workoutLogService) {
        this.workoutLogService = workoutLogService;
    }

    @PostMapping
    public ResponseEntity<WorkoutLog> logWorkout(@PathVariable Long athleteId,
                                                 @RequestBody WorkoutLogRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workoutLogService.logWorkout(athleteId, request));
    }

    @GetMapping
    public ResponseEntity<List<WorkoutLog>> getLogs(@PathVariable Long athleteId) {
        return ResponseEntity.ok(workoutLogService.getLogsForAthlete(athleteId));
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getProgressSummary(@PathVariable Long athleteId) {
        return ResponseEntity.ok(workoutLogService.getProgressSummary(athleteId));
    }
}
