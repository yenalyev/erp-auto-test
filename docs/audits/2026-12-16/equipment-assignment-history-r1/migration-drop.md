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
DROP VIEW
SELECT 8
SELECT 2
SELECT 3
BEGIN
DROP TABLE
COMMIT
DO
                                       result                                       
------------------------------------------------------------------------------------
 TC-EQ-AH-MIG-002 PASS: legacy table absent; unified history and siblings unchanged
(1 row)

BEGIN
DROP TABLE
COMMIT
NOTICE:  table "equipment_assignment" does not exist, skipping
DO
                                       result                                       
------------------------------------------------------------------------------------
 TC-EQ-AH-MIG-002 PASS: legacy table absent; unified history and siblings unchanged
(1 row)

