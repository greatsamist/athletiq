
-- CALL GetCompletionRate(1, @completed, @total, @rate);
-- SELECT @completed AS completed, @total AS total_days, @rate AS completion_rate;

DELIMITER //
CREATE PROCEDURE GetCompletionRate(
    IN  athleteId      BIGINT,
    OUT completedCount INT,
    OUT totalDays      INT,
    OUT rate           DECIMAL(5,2)
)
BEGIN
    SELECT COUNT(*) INTO totalDays
    FROM plan_day pd
    JOIN workout_plan wp ON wp.id = pd.plan_id
    WHERE wp.athlete_id = athleteId;

    SELECT COUNT(*) INTO completedCount
    FROM workout_log
    WHERE athlete_id = athleteId;

    IF totalDays = 0 THEN
        SET rate = 0;
    ELSE
        SET rate = (completedCount / totalDays) * 100;
    END IF;
END //
DELIMITER ;



-- Procedure 2: GetAthleteSummary
-- Returns athlete profile + session breakdown by workout type

DELIMITER //
CREATE PROCEDURE GetAthleteSummary(IN athleteId BIGINT)
BEGIN
    SELECT name, fitness_level, goal, created_at
    FROM athlete
    WHERE id = athleteId;

    SELECT COUNT(*) AS total_workouts_logged
    FROM workout_log
    WHERE athlete_id = athleteId;

    SELECT pd.workout_type, COUNT(*) AS sessions_completed
    FROM workout_log wl
    JOIN plan_day pd ON pd.id = wl.plan_day_id
    WHERE wl.athlete_id = athleteId
    GROUP BY pd.workout_type;
END //
DELIMITER ;

-- CALL GetAthleteSummary(1);


-- Procedure 3: GetWeeklyFrequency
-- Returns number of sessions per week for a given athlete

DELIMITER //
CREATE PROCEDURE GetWeeklyFrequency(IN athleteId BIGINT)
BEGIN
    SELECT
        YEAR(logged_at)  AS year,
        WEEK(logged_at)  AS week_number,
        COUNT(*)         AS sessions
    FROM workout_log
    WHERE athlete_id = athleteId
    GROUP BY YEAR(logged_at), WEEK(logged_at)
    ORDER BY year, week_number;
END //
DELIMITER ;

-- CALL GetWeeklyFrequency(1);
