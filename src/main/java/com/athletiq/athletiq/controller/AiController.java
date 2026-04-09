package com.athletiq.athletiq.controller;

import com.athletiq.athletiq.entity.WorkoutPlan;
import com.athletiq.athletiq.service.AiService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/athletes/{athleteId}/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/generate-plan")
    public ResponseEntity<WorkoutPlan> generatePlan(@PathVariable Long athleteId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(aiService.generatePlan(athleteId));
    }
}
