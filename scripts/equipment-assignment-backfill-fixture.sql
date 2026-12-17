-- Minimal schema and pre-migration data for the CPMA-1235 backfill.
-- Run in a disposable PostgreSQL database before the unmodified V228 migration.
CREATE TABLE employee (id bigint PRIMARY KEY, call_sign text NOT NULL);
CREATE TABLE equipment_model (id bigint PRIMARY KEY, name text NOT NULL);
CREATE TABLE equipment (id bigint PRIMARY KEY, model_id bigint, storage_id bigint, kind text, inventory_number text);
CREATE TABLE equipment_kit (equipment_id bigint PRIMARY KEY, name text);
CREATE TABLE equipment_assignment (
    id bigint PRIMARY KEY, equipment_id bigint NOT NULL, assignee_id bigint NOT NULL,
    assigned_at timestamp NOT NULL, returned_at timestamp, assigned_by text NOT NULL, note text NOT NULL
);
CREATE UNIQUE INDEX ON equipment_assignment (equipment_id) WHERE returned_at IS NULL;
CREATE TABLE equipment_operation_history (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY, equipment_id bigint NOT NULL,
    date_time timestamptz NOT NULL, storage_id bigint NOT NULL, operation text NOT NULL,
    message text NOT NULL, comment text, created_by text, context jsonb
);

SET TIME ZONE 'UTC';
INSERT INTO employee VALUES (101, 'ALPHA'), (102, 'BRAVO');
INSERT INTO equipment_model VALUES (1, 'Backfill model');
INSERT INTO equipment VALUES
    (1, 1, 10, 'UNIT', 'INV-1'), (2, 1, 10, 'UNIT', 'INV-2'), (3, 1, 10, 'UNIT', 'INV-3');
INSERT INTO equipment_assignment VALUES
    (1, 1, 101, '2026-01-01 08:00:00', '2026-01-01 08:00:03', 'actor-a', 'Note A'),
    (2, 1, 102, '2026-01-01 08:00:06', NULL, 'actor-b', 'Note B'),
    (3, 2, 101, '2026-01-01 09:00:00', '2026-01-01 09:00:03', 'actor-a', 'Note C'),
    (4, 2, 102, '2026-01-01 10:00:00', NULL, 'actor-b', 'Note D'),
    (5, 3, 101, '2026-01-01 11:00:00', '2026-01-01 11:00:03', 'actor-a', 'Note E');
INSERT INTO equipment_operation_history (equipment_id, date_time, storage_id, operation, message) VALUES
    (1, '2026-01-01 08:00:00+00', 10, 'ASSIGNED', 'Основний засіб INV-1 закріплено за ALPHA'),
    (1, '2026-01-01 08:00:03+00', 10, 'ASSIGNED', 'Основний засіб INV-1 повернуто'),
    (2, '2026-01-01 09:00:00+00', 10, 'ASSIGNED', 'Основний засіб INV-2 закріплено за ALPHA'),
    (2, '2026-01-01 09:00:03+00', 10, 'ASSIGNED', 'Основний засіб INV-2 повернуто'),
    (2, '2026-01-01 08:59:00+00', 10, 'ADDED', 'Основний засіб INV-2 додано');

CREATE VIEW expected_assignment_events AS
    SELECT equipment_id, assignee_id, assigned_at AT TIME ZONE 'UTC' AS date_time, 'ASSIGNED' AS operation,
           note AS comment, assigned_by AS created_by FROM equipment_assignment
    UNION ALL
    SELECT equipment_id, assignee_id, returned_at AT TIME ZONE 'UTC', 'RETURNED', note, NULL
    FROM equipment_assignment WHERE returned_at IS NOT NULL;

CREATE VIEW actual_assignment_events AS
    SELECT h.equipment_id, (entry.ref->>'id')::bigint AS assignee_id, h.date_time,
           h.operation, h.comment, h.created_by
    FROM equipment_operation_history h
    LEFT JOIN LATERAL jsonb_array_elements(h.context) entry(ref) ON entry.ref->>'type' = 'EMPLOYEE'
    WHERE h.operation IN ('ASSIGNED', 'RETURNED');
