-- AthletIQ Database Schema
-- Create all tables 

CREATE DATABASE IF NOT EXISTS athletiq_db;
USE athletiq_db;

-- TABLES

CREATE TABLE athlete (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    name          VARCHAR(100) NOT NULL,
    email         VARCHAR(150) NOT NULL UNIQUE,
    fitness_level ENUM('BEGINNER','INTERMEDIATE','ADVANCED') NOT NULL DEFAULT 'BEGINNER',
    goal          VARCHAR(255),
    age           INT NULL,
    weight_kg     DOUBLE NULL,
    height_cm     DOUBLE NULL,
    created_at    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE workout_plan (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    athlete_id BIGINT NOT NULL,
    name       VARCHAR(150) NOT NULL,
    goal       VARCHAR(255),
    source     ENUM('AI','USER') NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_plan_athlete
        FOREIGN KEY (athlete_id) REFERENCES athlete(id)
        ON DELETE CASCADE
);

CREATE TABLE plan_day (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    plan_id      BIGINT NOT NULL,
    day_name     VARCHAR(20) NOT NULL,
    workout_type ENUM('STRENGTH','CARDIO','FLEXIBILITY','REST') NOT NULL,
    focus        VARCHAR(100),
    CONSTRAINT fk_day_plan
        FOREIGN KEY (plan_id) REFERENCES workout_plan(id)
        ON DELETE CASCADE
);

CREATE TABLE plan_exercise (
    id     BIGINT AUTO_INCREMENT PRIMARY KEY,
    day_id BIGINT NOT NULL,
    name   VARCHAR(100) NOT NULL,
    sets   INT,
    reps   VARCHAR(20),
    weight VARCHAR(20) NULL,
    CONSTRAINT fk_exercise_day
        FOREIGN KEY (day_id) REFERENCES plan_day(id)
        ON DELETE CASCADE
);

CREATE TABLE workout_log (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    athlete_id  BIGINT NOT NULL,
    plan_day_id BIGINT NOT NULL,
    logged_at   TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    notes       TEXT,
    CONSTRAINT fk_log_athlete
        FOREIGN KEY (athlete_id) REFERENCES athlete(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_log_plan_day
        FOREIGN KEY (plan_day_id) REFERENCES plan_day(id)
        ON DELETE CASCADE
);

-- INDEXES

CREATE INDEX idx_plan_athlete ON workout_plan(athlete_id);
CREATE INDEX idx_log_athlete  ON workout_log(athlete_id);
CREATE INDEX idx_log_plan_day ON workout_log(plan_day_id);
