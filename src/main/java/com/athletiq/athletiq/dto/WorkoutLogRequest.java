package com.athletiq.athletiq.dto;

public class WorkoutLogRequest {
    private Long planDayId;
    private String notes;

    public Long getPlanDayId() { return planDayId; }
    public void setPlanDayId(Long planDayId) { this.planDayId = planDayId; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
