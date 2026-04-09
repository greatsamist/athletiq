
-- ATHLETES
INSERT INTO athlete (name, email, fitness_level, goal, age, weight_kg, height_cm) VALUES
  ('James Okafor',   'james@example.com',   'INTERMEDIATE', 'Build muscle',          26, 82.0,  178.0),
  ('Sofia Mensah',   'sofia@example.com',   'BEGINNER',     'Lose weight',           31, 68.5,  165.0),
  ('Daniel Park',    'daniel@example.com',  'ADVANCED',     'Improve performance',   24, 77.0,  180.0),
  ('Aisha Nwosu',    'aisha@example.com',   'BEGINNER',     'Get fit',               28, 72.0,  162.0),
  ('Lucas Ferreira', 'lucas@example.com',   'INTERMEDIATE', 'Endurance training',    33, 75.5,  175.0),
  ('Emma Walsh',     'emma@example.com',    'ADVANCED',     'Strength and cardio',   27, 61.0,  168.0),
  ('Kwame Asante',   'kwame@example.com',   'BEGINNER',     'Build fitness base',    22, 70.0,  172.0),
  ('Nina Kovacs',    'nina@example.com',    'INTERMEDIATE', 'Tone up',               29, 58.0,  160.0),
  ('Tunde Bello',    'tunde@example.com',   'ADVANCED',     'Marathon training',     35, 69.0,  174.0),
  ('Rachel Kim',     'rachel@example.com',  'BEGINNER',     'Stay active',           30, 55.0,  158.0);


-- WORKOUT PLANS
INSERT INTO workout_plan (athlete_id, name, goal, source) VALUES
  (1, '5-Day Hypertrophy',       'Build muscle',         'USER'),
  (1, 'AI Strength Plan',        'Build muscle',         'AI'),
  (2, 'Beginner Full Body',      'Lose weight',          'USER'),
  (3, 'Advanced Performance',    'Improve performance',  'USER'),
  (3, 'AI Performance Plan',     'Improve performance',  'AI'),
  (4, 'Starter Programme',       'Get fit',              'USER'),
  (5, 'Endurance Base',          'Endurance training',   'USER'),
  (5, 'AI Endurance Plan',       'Endurance training',   'AI'),
  (6, 'Strength + Cardio Split', 'Strength and cardio',  'USER'),
  (7, 'Beginner 3-Day',          'Build fitness base',   'USER'),
  (8, 'Toning Programme',        'Tone up',              'USER'),
  (9, 'Marathon Prep',           'Marathon training',    'USER'),
  (9, 'AI Marathon Plan',        'Marathon training',    'AI'),
  (10,'Active Lifestyle Plan',   'Stay active',          'USER');


-- PLAN DAYS
INSERT INTO plan_day (plan_id, day_name, workout_type, focus) VALUES
  -- Plan 1: 5-Day Hypertrophy
  (1, 'Monday',    'STRENGTH',    'Chest and Triceps'),
  (1, 'Tuesday',   'STRENGTH',    'Back and Biceps'),
  (1, 'Wednesday', 'REST',        'Active Recovery'),
  (1, 'Thursday',  'STRENGTH',    'Legs'),
  (1, 'Friday',    'STRENGTH',    'Shoulders and Core'),
  -- Plan 2: AI Strength Plan
  (2, 'Monday',    'STRENGTH',    'Upper Body Push'),
  (2, 'Tuesday',   'CARDIO',      'Steady State Run'),
  (2, 'Wednesday', 'STRENGTH',    'Lower Body'),
  (2, 'Thursday',  'FLEXIBILITY', 'Mobility Work'),
  (2, 'Friday',    'STRENGTH',    'Full Body'),
  -- Plan 3: Beginner Full Body
  (3, 'Monday',    'STRENGTH',    'Full Body A'),
  (3, 'Wednesday', 'CARDIO',      'Walking and Jogging'),
  (3, 'Friday',    'STRENGTH',    'Full Body B'),
  -- Plan 4: Advanced Performance
  (4, 'Monday',    'STRENGTH',    'Upper Body'),
  (4, 'Tuesday',   'CARDIO',      'Intervals'),
  (4, 'Thursday',  'STRENGTH',    'Lower Body'),
  (4, 'Friday',    'CARDIO',      'Long Run'),
  (4, 'Saturday',  'FLEXIBILITY', 'Stretching'),
  -- Plan 5: AI Performance Plan
  (5, 'Monday',    'STRENGTH',    'Power and Speed'),
  (5, 'Tuesday',   'CARDIO',      'Tempo Run'),
  (5, 'Thursday',  'STRENGTH',    'Olympic Lifts'),
  (5, 'Friday',    'CARDIO',      'Fartlek'),
  (5, 'Saturday',  'FLEXIBILITY', 'Recovery'),
  -- Plan 6: Starter Programme
  (6, 'Monday',    'STRENGTH',    'Full Body'),
  (6, 'Wednesday', 'CARDIO',      'Light Jog'),
  (6, 'Friday',    'STRENGTH',    'Full Body'),
  -- Plan 7: Endurance Base
  (7, 'Tuesday',   'CARDIO',      'Easy Run'),
  (7, 'Thursday',  'CARDIO',      'Tempo Run'),
  (7, 'Saturday',  'CARDIO',      'Long Run'),
  -- Plan 9: Marathon Prep
  (9, 'Monday',    'STRENGTH',    'Legs and Core'),
  (9, 'Tuesday',   'CARDIO',      'Easy Run'),
  (9, 'Thursday',  'CARDIO',      'Intervals'),
  (9, 'Friday',    'STRENGTH',    'Upper Body'),
  (9, 'Sunday',    'CARDIO',      'Long Run');


-- PLAN EXERCISES
INSERT INTO plan_exercise (day_id, name, sets, reps, weight) VALUES
  -- Day 1: Chest and Triceps
  (1, 'Bench Press',           4, '8',    '80kg'),
  (1, 'Incline Dumbbell Press',3, '10',   '26kg'),
  (1, 'Cable Fly',             3, '12',   '15kg'),
  (1, 'Tricep Dips',           3, '12',   'bodyweight'),
  (1, 'Skull Crushers',        3, '10',   '30kg'),
  -- Day 2: Back and Biceps
  (2, 'Pull-Ups',              4, '8',    'bodyweight'),
  (2, 'Bent Over Row',         4, '10',   '60kg'),
  (2, 'Seated Cable Row',      3, '12',   '50kg'),
  (2, 'Barbell Curl',          3, '10',   '30kg'),
  (2, 'Hammer Curl',           3, '12',   '14kg'),
  -- Day 3: Active Recovery
  (3, 'Foam Rolling',          1, '10min', NULL),
  (3, 'Hip Flexor Stretch',    2, '60s',   NULL),
  (3, 'Cat-Cow',               2, '10',    NULL),
  -- Day 4: Legs
  (4, 'Squat',                 4, '8',    '100kg'),
  (4, 'Romanian Deadlift',     3, '10',   '80kg'),
  (4, 'Leg Press',             3, '12',   '120kg'),
  (4, 'Calf Raise',            4, '15',   '60kg'),
  (4, 'Leg Curl',              3, '12',   '40kg'),
  -- Day 5: Shoulders and Core
  (5, 'Overhead Press',        4, '8',    '50kg'),
  (5, 'Lateral Raise',         3, '15',   '10kg'),
  (5, 'Face Pull',             3, '15',   '20kg'),
  (5, 'Plank',                 3, '60s',   NULL),
  (5, 'Ab Wheel',              3, '10',    NULL),
  -- Day 6: Upper Body Push (AI plan)
  (6, 'Push Press',            4, '6',    '55kg'),
  (6, 'Dumbbell Bench',        3, '10',   '30kg'),
  (6, 'Tricep Pushdown',       3, '12',   '25kg'),
  -- Day 7: Steady State Run
  (7, 'Treadmill Run',         1, '30min', NULL),
  -- Day 8: Lower Body
  (8, 'Deadlift',              4, '5',    '120kg'),
  (8, 'Bulgarian Split Squat', 3, '10',   '20kg each'),
  (8, 'Glute Bridge',          3, '15',   '60kg'),
  -- Day 11: Full Body A (beginner)
  (11,'Goblet Squat',          3, '12',   '12kg'),
  (11,'Dumbbell Row',          3, '12',   '10kg'),
  (11,'Push-Up',               3, '10',   'bodyweight'),
  -- Day 14: Upper Body (advanced)
  (14,'Bench Press',           5, '5',    '100kg'),
  (14,'Weighted Pull-Up',      4, '6',    '20kg'),
  (14,'Dips',                  3, '10',   'bodyweight'),
  -- Day 31: Legs and Core (marathon)
  (31,'Squat',                 3, '10',   '80kg'),
  (31,'Lunges',                3, '12',   '20kg each'),
  (31,'Plank',                 3, '45s',   NULL);


-- WORKOUT LOGS
INSERT INTO workout_log (athlete_id, plan_day_id, logged_at, notes) VALUES
  (1, 1,  '2026-01-06 07:30:00', 'Good session, hit all sets'),
  (1, 2,  '2026-01-07 08:00:00', 'Back felt strong today'),
  (1, 4,  '2026-01-09 07:45:00', 'Legs were tough'),
  (1, 5,  '2026-01-10 08:00:00', NULL),
  (1, 1,  '2026-01-13 07:30:00', 'Increased bench by 2.5kg'),
  (1, 2,  '2026-01-14 08:00:00', NULL),
  (1, 4,  '2026-01-16 07:45:00', 'Added 5kg to squat'),
  (1, 5,  '2026-01-17 08:00:00', NULL),
  (1, 1,  '2026-01-20 07:30:00', NULL),
  (1, 2,  '2026-01-21 08:00:00', 'New PR on deadlift'),
  (2, 11, '2026-01-06 09:00:00', 'First gym session ever'),
  (2, 12, '2026-01-08 09:30:00', '20 min walk and light jog'),
  (2, 13, '2026-01-10 09:00:00', 'Felt much better than Monday'),
  (2, 11, '2026-01-13 09:00:00', 'Getting easier'),
  (2, 12, '2026-01-15 09:30:00', NULL),
  (2, 13, '2026-01-17 09:00:00', NULL),
  (3, 14, '2026-01-05 06:00:00', NULL),
  (3, 15, '2026-01-06 06:30:00', '5x400m intervals'),
  (3, 16, '2026-01-08 06:00:00', NULL),
  (3, 17, '2026-01-10 06:30:00', '18km long run'),
  (3, 14, '2026-01-12 06:00:00', NULL),
  (3, 15, '2026-01-13 06:30:00', 'Faster than last week'),
  (3, 16, '2026-01-15 06:00:00', NULL),
  (3, 17, '2026-01-17 06:30:00', '20km'),
  (4, 24, '2026-01-07 10:00:00', 'First session'),
  (4, 25, '2026-01-09 10:00:00', NULL),
  (5, 27, '2026-01-06 06:00:00', 'Easy 5km'),
  (5, 28, '2026-01-08 06:30:00', '8km tempo'),
  (5, 29, '2026-01-11 07:00:00', '15km long run'),
  (5, 27, '2026-01-13 06:00:00', NULL),
  (6, 1,  '2026-01-06 17:30:00', 'Good push day'),
  (6, 2,  '2026-01-07 17:30:00', NULL),
  (6, 4,  '2026-01-09 17:30:00', NULL),
  (6, 1,  '2026-01-13 17:30:00', NULL),
  (7, 24, '2026-01-07 08:00:00', 'Nervous but good'),
  (7, 25, '2026-01-09 08:00:00', NULL),
  (8, 11, '2026-01-06 18:00:00', NULL),
  (8, 13, '2026-01-10 18:00:00', NULL),
  (9, 30, '2026-01-05 05:30:00', 'Easy pace'),
  (9, 31, '2026-01-07 05:30:00', 'Easy 8km'),
  (9, 32, '2026-01-09 05:30:00', 'Intervals felt good'),
  (9, 34, '2026-01-12 05:30:00', '22km, new longest run'),
  (9, 30, '2026-01-14 05:30:00', NULL),
  (9, 31, '2026-01-15 05:30:00', NULL),
  (9, 32, '2026-01-16 05:30:00', 'Felt strong'),
  (9, 34, '2026-01-19 05:30:00', '24km'),
  (10,24, '2026-01-06 12:00:00', 'Quick lunchtime session'),
  (10,25, '2026-01-08 12:00:00', NULL),
  (10,24, '2026-01-13 12:00:00', NULL),
  (10,25, '2026-01-15 12:00:00', NULL);

