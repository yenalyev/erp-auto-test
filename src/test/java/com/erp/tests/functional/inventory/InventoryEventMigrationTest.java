package com.erp.tests.functional.inventory;

import com.erp.annotations.TestCaseId;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseHelper;
import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import org.testng.SkipException;
import org.testng.annotations.Test;

import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("REQ-INV-COMMENTS")
public class InventoryEventMigrationTest {
    @Test
    @TestCaseId("TC-INV-COMMENTS-API-005")
    public void transfersLegacyHistoryInOrderWithoutDuplicates() throws Exception {
        if (!ConfigProvider.useDatabase()) throw new SkipException("V240 requires PostgreSQL");
        String sql;
        try (var file = Objects.requireNonNull(getClass().getResourceAsStream(
                "/migrations/inventory/V240__inventory_event.sql"))) {
            sql = new String(file.readAllBytes(), StandardCharsets.UTF_8);
        }
        assertThat(sql).doesNotContain("public.", "public\".", "search_path");
        var db = new DatabaseHelper();
        try {
            Connection connection = db.getConnection();
            connection.setAutoCommit(false);
            try (var statement = connection.createStatement()) {
                statement.execute("SET LOCAL search_path = pg_temp");
                statement.execute("SET LOCAL TIME ZONE 'UTC'");
                statement.execute("SET LOCAL statement_timeout = '15s'");
                statement.execute("""
                        CREATE TEMP TABLE inventory (
                            id integer PRIMARY KEY, state text NOT NULL, requested_at timestamptz NOT NULL,
                            requested_by text, requested_comment text, opened_at timestamptz, closed_at timestamptz,
                            resolution_by text, resolution_comment text, completed_by text, completed_comment text,
                            reverted_at timestamptz, reverted_by text, revert_comment text,
                            requested_changes jsonb, diff jsonb
                        ) ON COMMIT DROP
                        """);
                // A TEMP table ensures the real migration touches only the test transaction.
                statement.execute("""
                        CREATE TEMP TABLE inventory_event (
                            id bigserial PRIMARY KEY, inventory_id integer NOT NULL REFERENCES inventory(id),
                            type text NOT NULL, created_at timestamptz NOT NULL, created_by text,
                            comment text, changes jsonb
                        ) ON COMMIT DROP
                        """);
                statement.execute("""
                        INSERT INTO inventory VALUES
                          (1,'CLOSED','2026-11-01 08:00Z','keeper','перший запит','2026-11-01 09:00Z',
                           '2026-11-01 09:30Z','admin',E'Змінено (editor): +2 → +4\\nдозвіл\\nдругий рядок',
                           'counter','пораховано',NULL,NULL,NULL,NULL,'[{}]'),
                          (2,'REJECTED','2026-11-01 08:00Z','op','другий запит',NULL,'2026-11-01 10:00Z',
                           'reviewer','відкладено',NULL,NULL,NULL,NULL,NULL,NULL,NULL),
                          (3,'REQUESTED','2026-11-01 08:00Z','keeper','повторний запит',NULL,NULL,
                           NULL,NULL,NULL,NULL,'2026-11-01 11:00Z','reverter','скасовано',NULL,NULL),
                          (4,'CLOSED','2026-11-01 08:00Z','keeper','зміни',NULL,'2026-11-01 11:00Z',
                           'admin','застосовано',NULL,NULL,NULL,NULL,NULL,'[{}]','[{}]')
                        """);
                Allure.step("Run the Forgejo V240 snapshot twice on session-local tables", () -> {
                    statement.execute(sql);
                    statement.execute(sql);
                });

                var events = new ArrayList<Event>();
                try (var rows = statement.executeQuery("""
                        SELECT inventory_id, type, to_char(created_at, 'HH24:MI'), created_by, comment
                        FROM inventory_event ORDER BY inventory_id, created_at, id
                        """)) {
                    while (rows.next()) events.add(new Event(rows.getInt(1), rows.getString(2),
                            rows.getString(3), rows.getString(4), rows.getString(5)));
                }
                Allure.addAttachment("Migrated event rows", events.toString());
                assertThat(events).containsExactlyElementsOf(List.of(
                        new Event(1, "REQUESTED", "08:00", "keeper", "перший запит"),
                        new Event(1, "CHANGES_EDITED", "09:00", "editor", "+2 → +4"),
                        new Event(1, "OPENED", "09:00", "admin", "дозвіл\nдругий рядок"),
                        new Event(1, "COMPLETED", "09:30", "counter", "пораховано"),
                        new Event(2, "REQUESTED", "08:00", "op", "другий запит"),
                        new Event(2, "REJECTED", "10:00", "reviewer", "відкладено"),
                        new Event(3, "REQUESTED", "08:00", "keeper", "повторний запит"),
                        new Event(3, "REVERTED", "11:00", "reverter", "скасовано"),
                        new Event(4, "REQUESTED", "08:00", "keeper", "зміни"),
                        new Event(4, "APPLIED", "11:00", "admin", "застосовано")));
            } finally {
                connection.rollback();
            }
        } finally {
            db.closeConnection();
        }
    }

    private record Event(int inventoryId, String type, String time, String author, String comment) {}
}
