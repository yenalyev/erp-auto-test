CREATE TABLE
CREATE TABLE
CREATE TABLE
CREATE TABLE
CREATE TABLE
CREATE INDEX
CREATE TABLE
SET
INSERT 0 2
INSERT 0 1
INSERT 0 3
INSERT 0 5
INSERT 0 5
CREATE VIEW
CREATE VIEW
BEGIN
UPDATE 2
SELECT 5
SELECT 4
SELECT 5
SELECT 3
INSERT 0 2
INSERT 0 1
UPDATE 2
UPDATE 2
UPDATE 8
UPDATE 2
COMMIT
 discrepancy | equipment_id | assignee_id |       date_time        | operation | comment | created_by 
-------------+--------------+-------------+------------------------+-----------+---------+------------
 missing     |            1 |         102 | 2026-01-01 08:00:06+00 | ASSIGNED  | Note B  | actor-b
(1 row)

 discrepancy | equipment_id | assignee_id | date_time | operation | comment | created_by 
-------------+--------------+-------------+-----------+-----------+---------+------------
(0 rows)

SELECT 7
BEGIN
UPDATE 0
SELECT 5
SELECT 7
SELECT 5
SELECT 3
INSERT 0 0
INSERT 0 0
UPDATE 0
UPDATE 0
UPDATE 0
UPDATE 0
COMMIT
 discrepancy | equipment_id | assignee_id |       date_time        | operation | comment | created_by 
-------------+--------------+-------------+------------------------+-----------+---------+------------
 missing     |            1 |         102 | 2026-01-01 08:00:06+00 | ASSIGNED  | Note B  | actor-b
(1 row)

 discrepancy | equipment_id | assignee_id | date_time | operation | comment | created_by 
-------------+--------------+-------------+-----------+-----------+---------+------------
(0 rows)

ERROR:  CPMA-1235 migration did not preserve history exactly once
CONTEXT:  PL/pgSQL function inline_code_block line 9 at RAISE
