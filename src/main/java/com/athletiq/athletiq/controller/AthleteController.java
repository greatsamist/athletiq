package com.athletiq.athletiq.controller;

import com.athletiq.athletiq.dto.AthleteRequest;
import com.athletiq.athletiq.entity.Athlete;
import com.athletiq.athletiq.service.AthleteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/athletes")
public class AthleteController {

    private final AthleteService athleteService;

    public AthleteController(AthleteService athleteService) {
        this.athleteService = athleteService;
    }

    @PostMapping
    public ResponseEntity<Athlete> createAthlete(@RequestBody AthleteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(athleteService.createAthlete(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Athlete> getAthlete(@PathVariable Long id) {
        return ResponseEntity.ok(athleteService.getAthlete(id));
    }

    @GetMapping
    public ResponseEntity<List<Athlete>> getAllAthletes() {
        return ResponseEntity.ok(athleteService.getAllAthletes());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Athlete> updateAthlete(@PathVariable Long id, @RequestBody AthleteRequest request) {
        return ResponseEntity.ok(athleteService.updateAthlete(id, request));
    }
}
