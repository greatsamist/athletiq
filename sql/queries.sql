
-- Create a new athlete
INSERT INTO athlete (name, email, fitness_level, goal, age, weight_kg, height_cm)
VALUES ('Matt', 'matt@gmail.com', 'INTERMEDIATE',
        'Build muscle and improve endurance', 28, 80.5, 178.0);

-- Read: get a single athlete by ID
SELECT * FROM athlete WHERE id = 1;

-- Read: get all athletes
SELECT * FROM athlete ORDER BY created_at DESC;

-- Update: change an athlete's goal and weight
UPDATE athlete
SET goal = 'Marathon training', weight_kg = 78.5
WHERE id = 1;

-- Delete: remove an athlete (cascades to all related data)
-- DELETE FROM athlete WHERE id = 1;


-- =============================================
-- JOINS AND RETRIEVAL
-- =============================================

-- Get a full workout plan with all days and exercises
SELECT
    wp.name        AS plan_name,
    wp.source,
    pd.day_name,
    pd.workout_type,
    pd.focus,
    pe.name        AS exercise,
    pe.sets,
    pe.reps,
    pe.weight
FROM workout_plan wp
JOIN plan_day      pd ON pd.plan_id = wp.id
JOIN plan_exercise pe ON pe.day_id  = pd.id
WHERE wp.id = 1
ORDER BY pd.id, pe.id;

-- Get all workout logs for an athlete with day details
SELECT
    wl.logged_at,
    pd.day_name,
    pd.workout_type,
    pd.focus,
    wl.notes
FROM workout_log wl
JOIN plan_day pd ON pd.id = wl.plan_day_id
WHERE wl.athlete_id = 1
ORDER BY wl.logged_at DESC;

-- Get all AI-generated plans with athlete name
SELECT
    a.name        AS athlete,
    wp.name       AS plan_name,
    wp.created_at
FROM workout_plan wp
JOIN athlete a ON a.id = wp.athlete_id
WHERE wp.source = 'AI'
ORDER BY wp.created_at DESC;


-- =============================================
-- AGGREGATION
-- =============================================

-- Count sessions per workout type for an athlete
SELECT
    pd.workout_type,
    COUNT(*) AS sessions
FROM workout_log wl
JOIN plan_day pd ON pd.id = wl.plan_day_id
WHERE wl.athlete_id = 1
GROUP BY pd.workout_type
ORDER BY sessions DESC;

-- Weekly workout frequency for an athlete
SELECT
    YEAR(logged_at) AS year,
    WEEK(logged_at) AS week,
    COUNT(*)        AS sessions
FROM workout_log
WHERE athlete_id = 1
GROUP BY YEAR(logged_at), WEEK(logged_at)
ORDER BY year, week;

-- Most popular exercises across all plans
SELECT
    name,
    COUNT(*) AS times_programmed
FROM plan_exercise
GROUP BY name
ORDER BY times_programmed DESC
LIMIT 10;

-- Athletes with the most workout logs
SELECT
    a.name,
    COUNT(wl.id) AS total_logs
FROM athlete a
LEFT JOIN workout_log wl ON wl.athlete_id = a.id
GROUP BY a.id, a.name
ORDER BY total_logs DESC;

-- Average sessions per week per athlete
SELECT
    a.name,
    ROUND(
        COUNT(wl.id) /
        NULLIF(TIMESTAMPDIFF(WEEK, MIN(wl.logged_at), MAX(wl.logged_at)), 0),
    1) AS avg_sessions_per_week
FROM athlete a
JOIN workout_log wl ON wl.athlete_id = a.id
GROUP BY a.id, a.name
HAVING COUNT(wl.id) > 1;

-- Record count per table (proof of sample data)
SELECT 'athlete'        AS table_name, COUNT(*) AS records FROM athlete
UNION ALL
SELECT 'workout_plan',  COUNT(*) FROM workout_plan
UNION ALL
SELECT 'plan_day',      COUNT(*) FROM plan_day
UNION ALL
SELECT 'plan_exercise', COUNT(*) FROM plan_exercise
UNION ALL
SELECT 'workout_log',   COUNT(*) FROM workout_log;


-- =============================================
-- STORED PROCEDURE CALLS
-- =============================================

-- Completion rate for athlete 1
CALL GetCompletionRate(1, @completed, @total, @rate);
SELECT @completed AS completed, @total AS total_days, @rate AS completion_rate;

-- Full summary for athlete 3
CALL GetAthleteSummary(3);

-- Weekly frequency for athlete 9
CALL GetWeeklyFrequency(9);
