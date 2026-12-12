USE student_results;
-- Retrieve and calculate results (same grading policy as Java).
SELECT student_id, student_name, english, mathematics, science,
       english+mathematics+science AS total,
       ROUND((english+mathematics+science)/3.0, 2) AS average,
       CASE WHEN LEAST(english, mathematics, science) < 40 THEN 'F'
            WHEN (english+mathematics+science)/3.0 >= 90 THEN 'A+'
            WHEN (english+mathematics+science)/3.0 >= 80 THEN 'A'
            WHEN (english+mathematics+science)/3.0 >= 70 THEN 'B'
            WHEN (english+mathematics+science)/3.0 >= 60 THEN 'C'
            WHEN (english+mathematics+science)/3.0 >= 50 THEN 'D'
            ELSE 'E' END AS grade
FROM students ORDER BY total DESC, student_id;
SELECT COUNT(*) AS student_count, SUM(english+mathematics+science) AS total_marks,
       AVG((english+mathematics+science)/3.0) AS class_average,
       MAX(english+mathematics+science) AS highest_total FROM students;
SELECT * FROM students WHERE student_id = 'S001';
-- Demonstrate CRUD without leaving changes behind (InnoDB default).
START TRANSACTION;
INSERT INTO students VALUES ('DEMO_SQL', 'Demo', 70, 80, 90);
UPDATE students SET english=85 WHERE student_id='DEMO_SQL';
SELECT * FROM students WHERE student_id='DEMO_SQL';
DELETE FROM students WHERE student_id='DEMO_SQL';
ROLLBACK;
