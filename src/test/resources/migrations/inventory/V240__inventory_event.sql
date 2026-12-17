CREATE TABLE IF NOT EXISTS inventory_event
(
    id           BIGSERIAL PRIMARY KEY,
    inventory_id INTEGER     NOT NULL REFERENCES inventory (id) ON DELETE CASCADE,
    type         TEXT        NOT NULL,
    created_at   TIMESTAMPTZ NOT NULL,
    created_by   TEXT,
    comment      TEXT,
    changes      JSONB
);

CREATE INDEX IF NOT EXISTS idx_inventory_event_inventory ON inventory_event (inventory_id, created_at, id);

-- Edit summaries were appended to resolution_comment as lines «Змінено (<user>): <summary>».
WITH src AS (SELECT i.*,
                    i.state = 'CLOSED' AND i.opened_at IS NULL AND i.requested_changes IS NOT NULL AS applied,
                    coalesce(jsonb_array_length(i.diff), 0) > 0                                     AS counted,
                    NULLIF(btrim(array_to_string(ARRAY(SELECT l.line
                                                       FROM unnest(string_to_array(i.resolution_comment, E'\n'))
                                                                WITH ORDINALITY AS l(line, n)
                                                       WHERE l.line !~ '^Змінено \('
                                                       ORDER BY l.n), E'\n')), '') AS resolution_text
             FROM inventory i
             WHERE NOT EXISTS (SELECT 1 FROM inventory_event e WHERE e.inventory_id = i.id)),
     events AS (SELECT id AS inventory_id, 'REQUESTED' AS type, requested_at AS created_at,
                       requested_by AS created_by, NULLIF(btrim(requested_comment), '') AS comment, 1 AS seq, 0 AS n
                FROM src
                UNION ALL
                SELECT id, 'REVERTED', reverted_at, reverted_by, NULLIF(btrim(revert_comment), ''), 2, 0
                FROM src
                WHERE reverted_at IS NOT NULL
                UNION ALL
                SELECT s.id, 'CHANGES_EDITED', coalesce(s.opened_at, s.closed_at, s.reverted_at, s.requested_at),
                       substring(l.line FROM '^Змінено \(([^)]*)\)'),
                       regexp_replace(l.line, '^Змінено \([^)]*\):\s*', ''), 3, l.n
                FROM src s,
                     unnest(string_to_array(s.resolution_comment, E'\n')) WITH ORDINALITY AS l(line, n)
                WHERE l.line ~ '^Змінено \('
                UNION ALL
                SELECT id, 'OPENED', opened_at, resolution_by, resolution_text, 4, 0
                FROM src
                WHERE opened_at IS NOT NULL
                UNION ALL
                SELECT id, 'REJECTED', coalesce(closed_at, requested_at), resolution_by, resolution_text, 5, 0
                FROM src
                WHERE state = 'REJECTED'
                UNION ALL
                SELECT id, 'APPLIED', coalesce(closed_at, requested_at), resolution_by, resolution_text, 5, 0
                FROM src
                WHERE applied
                UNION ALL
                SELECT id, 'COMPLETED', coalesce(closed_at, opened_at, requested_at), completed_by,
                       NULLIF(btrim(completed_comment), ''), 6, 0
                FROM src
                WHERE state = 'CLOSED' AND NOT applied AND (completed_by IS NOT NULL OR counted)
                UNION ALL
                SELECT id, 'CLOSED', coalesce(closed_at, opened_at, requested_at), NULL, NULL, 6, 0
                FROM src
                WHERE state = 'CLOSED' AND NOT applied AND completed_by IS NULL AND NOT counted)
INSERT
INTO inventory_event (inventory_id, type, created_at, created_by, comment)
SELECT inventory_id, type, created_at, created_by, comment
FROM events
ORDER BY inventory_id, created_at, seq, n;
