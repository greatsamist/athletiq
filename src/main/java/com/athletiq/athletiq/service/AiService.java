package com.athletiq.athletiq.service;

import com.athletiq.athletiq.entity.Athlete;
import com.athletiq.athletiq.entity.PlanDay;
import com.athletiq.athletiq.entity.PlanExercise;
import com.athletiq.athletiq.entity.WorkoutPlan;
import com.athletiq.athletiq.enums.PlanSource;
import com.athletiq.athletiq.enums.WorkoutType;
import com.athletiq.athletiq.exception.ResourceNotFoundException;
import com.athletiq.athletiq.repository.AthleteRepository;
import com.athletiq.athletiq.repository.PlanDayRepository;
import com.athletiq.athletiq.repository.PlanExerciseRepository;
import com.athletiq.athletiq.repository.WorkoutLogRepository;
import com.athletiq.athletiq.repository.WorkoutPlanRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class AiService {

    private final RestTemplate restTemplate;
    private final AthleteRepository athleteRepository;
    private final WorkoutPlanRepository workoutPlanRepository;
    private final PlanDayRepository planDayRepository;
    private final PlanExerciseRepository planExerciseRepository;
    private final WorkoutLogRepository workoutLogRepository;
    private final ObjectMapper objectMapper;

    @Value("${anthropic.api.key}")
    private String apiKey;

    @Value("${anthropic.model}")
    private String model;

    public AiService(RestTemplate restTemplate,
                     AthleteRepository athleteRepository,
                     WorkoutPlanRepository workoutPlanRepository,
                     PlanDayRepository planDayRepository,
                     PlanExerciseRepository planExerciseRepository,
                     WorkoutLogRepository workoutLogRepository) {
        this.restTemplate = restTemplate;
        this.athleteRepository = athleteRepository;
        this.workoutPlanRepository = workoutPlanRepository;
        this.planDayRepository = planDayRepository;
        this.planExerciseRepository = planExerciseRepository;
        this.workoutLogRepository = workoutLogRepository;
        this.objectMapper = new ObjectMapper();
    }

    public WorkoutPlan generatePlan(Long athleteId) {
        Athlete athlete = athleteRepository.findById(athleteId)
                .orElseThrow(() -> new ResourceNotFoundException("Athlete not found with id: " + athleteId));

        String prompt = buildPrompt(athlete);
        String jsonResponse = callClaude(prompt);
        return parseAndSave(jsonResponse, athlete);
    }

    private String buildPrompt(Athlete athlete) {
        long totalLogs = workoutLogRepository.countByAthleteId(athlete.getId());
        long strengthLogs = workoutLogRepository.countStrengthByAthlete(athlete.getId());
        long cardioLogs = workoutLogRepository.countCardioByAthlete(athlete.getId());

        return "You are a professional fitness coach. Generate a 5-day workout plan for an athlete.\n" +
                "Athlete profile:\n" +
                "- Name: " + athlete.getName() + "\n" +
                "- Fitness level: " + athlete.getFitnessLevel() + "\n" +
                "- Goal: " + athlete.getGoal() + "\n" +
                (athlete.getAge() != null ? "- Age: " + athlete.getAge() + " years\n" : "") +
                (athlete.getWeightKg() != null ? "- Weight: " + athlete.getWeightKg() + " kg\n" : "") +
                (athlete.getHeightCm() != null ? "- Height: " + athlete.getHeightCm() + " cm\n" : "") +
                "- Workouts completed so far: " + totalLogs + "\n" +
                "- Strength sessions: " + strengthLogs + ", Cardio sessions: " + cardioLogs + "\n" +
                "\nRespond with ONLY valid JSON in this exact format, no other text:\n" +
                "{\n" +
                "  \"planName\": \"string\",\n" +
                "  \"days\": [\n" +
                "    {\n" +
                "      \"dayName\": \"Monday\",\n" +
                "      \"workoutType\": \"STRENGTH\",\n" +
                "      \"focus\": \"string\",\n" +
                "      \"exercises\": [\n" +
                "        { \"name\": \"string\", \"sets\": 3, \"reps\": \"10\", \"weight\": \"60kg\" }\n" +
                "      ]\n" +
                "    }\n" +
                "  ]\n" +
                "}\n" +
                "workoutType must be one of: STRENGTH, CARDIO, FLEXIBILITY, REST.\n" +
                "Include exactly 5 days. Return only JSON.";
    }

    private String callClaude(String prompt) {
        String url = "https://api.anthropic.com/v1/messages";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("x-api-key", apiKey);
        headers.set("anthropic-version", "2023-06-01");

        Map<String, Object> body = Map.of(
                "model", model,
                "max_tokens", 1500,
                "messages", List.of(Map.of("role", "user", "content", prompt))
        );

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, request, String.class);

        try {
            JsonNode root = objectMapper.readTree(response.getBody());
            return root.path("content").get(0).path("text").asText();
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse Claude response: " + e.getMessage());
        }
    }

    private WorkoutPlan parseAndSave(String json, Athlete athlete) {
        try {
            String cleaned = json.trim();
            if (cleaned.startsWith("```")) {
                cleaned = cleaned.replaceAll("```[a-z]*\\n?", "").replaceAll("```", "").trim();
            }

            JsonNode root = objectMapper.readTree(cleaned);

            WorkoutPlan plan = new WorkoutPlan();
            plan.setAthleteId(athlete.getId());
            plan.setName(root.path("planName").asText("AI Generated Plan"));
            plan.setGoal(athlete.getGoal());
            plan.setSource(PlanSource.AI);
            plan = workoutPlanRepository.save(plan);

            List<PlanDay> savedDays = new ArrayList<>();
            for (JsonNode dayNode : root.path("days")) {
                PlanDay day = new PlanDay();
                day.setPlanId(plan.getId());
                day.setDayName(dayNode.path("dayName").asText());
                day.setFocus(dayNode.path("focus").asText());

                String typeStr = dayNode.path("workoutType").asText("STRENGTH");
                try {
                    day.setWorkoutType(WorkoutType.valueOf(typeStr.toUpperCase()));
                } catch (IllegalArgumentException e) {
                    day.setWorkoutType(WorkoutType.STRENGTH);
                }
                day = planDayRepository.save(day);

                List<PlanExercise> savedExercises = new ArrayList<>();
                for (JsonNode exNode : dayNode.path("exercises")) {
                    PlanExercise ex = new PlanExercise();
                    ex.setDayId(day.getId());
                    ex.setName(exNode.path("name").asText());
                    ex.setSets(exNode.path("sets").asInt(3));
                    ex.setReps(exNode.path("reps").asText("10"));
                    ex.setWeight(exNode.path("weight").asText(null));
                    savedExercises.add(planExerciseRepository.save(ex));
                }
                day.setExercises(savedExercises);
                savedDays.add(day);
            }

            plan.setDays(savedDays);
            return plan;

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse AI workout JSON: " + e.getMessage());
        }
    }
}
