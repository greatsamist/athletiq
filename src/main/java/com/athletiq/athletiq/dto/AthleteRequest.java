package com.athletiq.athletiq.dto;

public class AthleteRequest {
    private String name;
    private String email;
    private String fitnessLevel; // BEGINNER, INTERMEDIATE, ADVANCED
    private String goal;
    private Integer age;        // e.g. 25
    private Double weightKg;    // e.g. 75.5
    private Double heightCm;    // e.g. 180.5

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFitnessLevel() { return fitnessLevel; }
    public void setFitnessLevel(String fitnessLevel) { this.fitnessLevel = fitnessLevel; }

    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public Double getWeightKg() { return weightKg; }
    public void setWeightKg(Double weightKg) { this.weightKg = weightKg; }

    public Double getHeightCm() { return heightCm; }
    public void setHeightCm(Double heightCm) { this.heightCm = heightCm; }
}
