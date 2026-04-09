package com.athletiq.athletiq.service;

import com.athletiq.athletiq.dto.AthleteRequest;
import com.athletiq.athletiq.entity.Athlete;
import com.athletiq.athletiq.enums.FitnessLevel;
import com.athletiq.athletiq.exception.ResourceNotFoundException;
import com.athletiq.athletiq.repository.AthleteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AthleteService {

    private final AthleteRepository athleteRepository;

    public AthleteService(AthleteRepository athleteRepository) {
        this.athleteRepository = athleteRepository;
    }

    public Athlete createAthlete(AthleteRequest request) {
        if (athleteRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already registered: " + request.getEmail());
        }
        Athlete athlete = new Athlete();
        athlete.setName(request.getName());
        athlete.setEmail(request.getEmail());
        athlete.setGoal(request.getGoal());
        if (request.getFitnessLevel() != null) {
            athlete.setFitnessLevel(FitnessLevel.valueOf(request.getFitnessLevel().toUpperCase()));
        }
        athlete.setAge(request.getAge());
        athlete.setWeightKg(request.getWeightKg());
        athlete.setHeightCm(request.getHeightCm());
        return athleteRepository.save(athlete);
    }

    public Athlete getAthlete(Long id) {
        return athleteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Athlete not found with id: " + id));
    }

    public List<Athlete> getAllAthletes() {
        return athleteRepository.findAll();
    }

    public Athlete updateAthlete(Long id, AthleteRequest request) {
        Athlete athlete = getAthlete(id);
        if (request.getName() != null) athlete.setName(request.getName());
        if (request.getGoal() != null) athlete.setGoal(request.getGoal());
        if (request.getFitnessLevel() != null) {
            athlete.setFitnessLevel(FitnessLevel.valueOf(request.getFitnessLevel().toUpperCase()));
        }
        if (request.getAge() != null) athlete.setAge(request.getAge());
        if (request.getWeightKg() != null) athlete.setWeightKg(request.getWeightKg());
        if (request.getHeightCm() != null) athlete.setHeightCm(request.getHeightCm());
        return athleteRepository.save(athlete);
    }
}
