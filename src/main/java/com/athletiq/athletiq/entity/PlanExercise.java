package com.athletiq.athletiq.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "plan_exercise")
public class PlanExercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "day_id", nullable = false)
    private Long dayId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column
    private Integer sets;

    @Column(length = 20)
    private String reps;

    @Column(length = 20)
    private String weight;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getDayId() { return dayId; }
    public void setDayId(Long dayId) { this.dayId = dayId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getSets() { return sets; }
    public void setSets(Integer sets) { this.sets = sets; }

    public String getReps() { return reps; }
    public void setReps(String reps) { this.reps = reps; }

    public String getWeight() { return weight; }
    public void setWeight(String weight) { this.weight = weight; }
}
