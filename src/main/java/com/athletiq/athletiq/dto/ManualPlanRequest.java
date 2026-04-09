package com.athletiq.athletiq.dto;

import java.util.List;

public class ManualPlanRequest {
    private String name;
    private String goal;
    private List<DayRequest> days;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }

    public List<DayRequest> getDays() { return days; }
    public void setDays(List<DayRequest> days) { this.days = days; }

    public static class DayRequest {
        private String dayName;
        private String workoutType;
        private String focus;
        private List<ExerciseRequest> exercises;

        public String getDayName() { return dayName; }
        public void setDayName(String dayName) { this.dayName = dayName; }

        public String getWorkoutType() { return workoutType; }
        public void setWorkoutType(String workoutType) { this.workoutType = workoutType; }

        public String getFocus() { return focus; }
        public void setFocus(String focus) { this.focus = focus; }

        public List<ExerciseRequest> getExercises() { return exercises; }
        public void setExercises(List<ExerciseRequest> exercises) { this.exercises = exercises; }
    }

    public static class ExerciseRequest {
        private String name;
        private Integer sets;
        private String reps;
        private String weight;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public Integer getSets() { return sets; }
        public void setSets(Integer sets) { this.sets = sets; }

        public String getReps() { return reps; }
        public void setReps(String reps) { this.reps = reps; }

        public String getWeight() { return weight; }
        public void setWeight(String weight) { this.weight = weight; }
    }
}
