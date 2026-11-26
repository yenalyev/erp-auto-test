package com.erp.tests.functional.inventory;

import com.erp.annotations.TestCaseId;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseHelper;
import io.qameta.allure.*;
import org.testng.SkipException;
import org.testng.annotations.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import static org.assertj.core.api.Assertions.assertThat;

/** Executes the real migration in a rolled-back transaction over PostgreSQL TEMP tables. */
@Epic("Inventory")
@Feature("REQ-WMS-003 legacy completion comments")
public class InventoryCommentMigrationTest {
    private DatabaseHelper database;
    private Connection connection;

    @BeforeClass(alwaysRun = true)
    public void connect() {
        if (!ConfigProvider.useDatabase()) {
            throw new SkipException("Migration requires PostgreSQL: use -Duse.database=true");
        }
        database = new DatabaseHelper();
        connection = database.getConnection();
    }

    @BeforeMethod
    public void createLegacyTables() throws Exception {
        connection.setAutoCommit(false);
        execute("SET LOCAL search_path = pg_temp");
        execute("SET LOCAL TIME ZONE 'UTC'");
        execute("SET LOCAL statement_timeout = '15s'");
        execute("""
                CREATE TEMP TABLE inventory (
                    id bigint PRIMARY KEY, storage_id bigint NOT NULL, state text NOT NULL,
                    opened_at timestamptz, closed_at timestamptz,
                    requested_comment text DEFAULT 'request', resolution_comment text DEFAULT 'approval'
                ) ON COMMIT DROP
                """);
        execute("""
                CREATE TEMP TABLE resource_operation_history (
                    storage_id bigint, created_at timestamptz, created_by text,
                    operation_source text, comment text
                ) ON COMMIT DROP
                """);
        try (Statement statement = connection.createStatement();
             ResultSet rows = statement.executeQuery("""
                     SELECT count(*) FROM pg_class
                     WHERE relnamespace = pg_my_temp_schema()
                       AND relname IN ('inventory', 'resource_operation_history')
                     """)) {
            assertThat(rows.next()).isTrue();
            assertThat(rows.getInt(1)).as("Both migration targets must be session TEMP tables").isEqualTo(2);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void rollback() throws Exception {
        if (connection != null && !connection.isClosed()) {
            connection.rollback();
            connection.setAutoCommit(true);
        }
    }

    @AfterClass(alwaysRun = true)
    public void disconnect() {
        if (database != null) database.closeConnection();
    }

    @Test
    @TestCaseId("TC-INV-CLOSED-MIG-001")
    @Severity(SeverityLevel.CRITICAL)
    public void migratesLegacyCommentAndAuthorOnceForMultipleChangedResources() throws Exception {
        inventory(1, 10, "CLOSED", "2026-10-01 08:00Z", "2026-10-01 09:00Z");
        history(10, "2026-10-01 09:00Z", "legacy-owner", "INVENTORY", "Старий коментар\nДругий рядок ' & <b>");
        history(10, "2026-10-01 09:00Z", "legacy-owner", "INVENTORY", "Старий коментар\nДругий рядок ' & <b>");
        migrate();
        assertCompletion(1, "legacy-owner", "Старий коментар\nДругий рядок ' & <b>");
        try (Statement statement = connection.createStatement();
             ResultSet rows = statement.executeQuery("SELECT count(*) FROM inventory")) {
            assertThat(rows.next()).isTrue();
            assertThat(rows.getInt(1)).isEqualTo(1);
        }
    }

    @Test
    @TestCaseId("TC-INV-CLOSED-MIG-002")
    @Severity(SeverityLevel.CRITICAL)
    public void doesNotUseAnotherLocationDateSourceOrMissingComment() throws Exception {
        inventory(1, 10, "CLOSED", "2026-10-01 08:00Z", "2026-10-01 09:00Z");
        inventory(2, 20, "CLOSED", "2026-10-01 08:00Z", "2026-10-01 09:00Z");
        inventory(3, 30, "CLOSED", "2026-10-01 08:00Z", "2026-10-01 09:00Z");
        inventory(4, 40, "CLOSED", "2026-10-01 08:00Z", "2026-10-01 09:00Z");
        inventory(5, 50, "OPEN", "2026-10-01 08:00Z", null);
        history(99, "2026-10-01 09:00Z", "other-storage", "INVENTORY", "other location");
        history(10, "2026-10-02 09:00Z", "other-day", "INVENTORY", "other day");
        history(20, "2026-10-01 09:00Z", "sender", "RELOCATION", "other source");
        history(30, "2026-10-01 09:00Z", "owner", "INVENTORY", null);
        history(50, "2026-10-01 09:00Z", "owner", "INVENTORY", "open process");
        migrate();
        for (long id = 1; id <= 5; id++) assertCompletion(id, null, null);
    }

    @Test
    @TestCaseId("TC-INV-CLOSED-MIG-005")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            V144 об'єднує історичні операції локації за день в один процес.
            V153 + V154 повинні перенести всі різні коментарі цього процесу,
            не дублюючи коментар через кілька змінених ресурсів. Порядок текстів не заданий SQL.
            """)
    public void preservesAllDistinctCommentsOfMergedHistoricalInventory() throws Exception {
        inventory(1, 10, "CLOSED", "2026-10-01 15:11Z", "2026-10-01 15:11Z");
        String first = "За результатами першої звірки\nДодаткове пояснення";
        String second = "Повторна звірка після збою файлу";
        String third = "Уточнення статусів: \"Проведено\" та \"Очікує\"";
        history(10, "2026-10-01 09:00Z", "legacy-owner", "INVENTORY", first);
        history(10, "2026-10-01 09:00Z", "legacy-owner", "INVENTORY", first);
        history(10, "2026-10-01 12:00Z", "legacy-owner", "INVENTORY", second);
        history(10, "2026-10-01 15:11Z", "legacy-owner", "INVENTORY", third);
        migrate();
        String[] actual = completion(1);
        assertThat(actual[0]).isEqualTo("legacy-owner");
        assertThat(actual[1]).containsOnlyOnce(first).containsOnlyOnce(second).containsOnlyOnce(third);
        assertThat(actual[1]).hasSize(first.length() + second.length() + third.length() + 4);
    }

    private void migrate() throws Exception {
        executeMigration("inventory.comment.migration.path", "V153__inventory_comment.sql");
        executeMigration("inventory.comment.fix.path", "V154__inventory_comment_fix.sql");
    }

    private void executeMigration(String overrideProperty, String filename) throws Exception {
        String override = System.getProperty(overrideProperty);
        String sql;
        if (override != null && !override.isBlank()) {
            sql = Files.readString(Path.of(override));
        } else {
            try (var stream = getClass().getResourceAsStream("/migrations/inventory/" + filename)) {
                if (stream == null) throw new IllegalStateException("Missing migration snapshot: " + filename);
                sql = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            }
        }
        Allure.addAttachment(filename + " executed on TEMP tables", "text/plain", sql);
        // Only the reviewed, unqualified SQL snapshot is supported: pg_temp excludes application tables.
        assertThat(sql).as("Migration must not qualify application schemas")
                .doesNotContain("public.", "public\".", "search_path");
        execute(sql);
    }

    private void inventory(long id, long storage, String state, String opened, String closed) throws Exception {
        try (var statement = connection.prepareStatement("""
                INSERT INTO inventory(id, storage_id, state, opened_at, closed_at)
                VALUES (?, ?, ?, CAST(? AS timestamptz), CAST(? AS timestamptz))
                """)) {
            statement.setLong(1, id);
            statement.setLong(2, storage);
            statement.setString(3, state);
            statement.setString(4, opened);
            statement.setString(5, closed);
            statement.executeUpdate();
        }
    }

    private void history(long storage, String at, String who, String source, String comment) throws Exception {
        try (var statement = connection.prepareStatement("""
                INSERT INTO resource_operation_history(storage_id, created_at, created_by, operation_source, comment)
                VALUES (?, CAST(? AS timestamptz), ?, ?, ?)
                """)) {
            statement.setLong(1, storage);
            statement.setString(2, at);
            statement.setString(3, who);
            statement.setString(4, source);
            statement.setString(5, comment);
            statement.executeUpdate();
        }
    }

    private String[] completion(long id) throws Exception {
        try (var statement = connection.prepareStatement("""
                SELECT completed_by, completed_comment, requested_comment, resolution_comment FROM inventory WHERE id = ?
                """)) {
            statement.setLong(1, id);
            try (var rows = statement.executeQuery()) {
                assertThat(rows.next()).as("Inventory %s still exists", id).isTrue();
                assertThat(rows.getString(3)).isEqualTo("request");
                assertThat(rows.getString(4)).isEqualTo("approval");
                return new String[] {rows.getString(1), rows.getString(2)};
            }
        }
    }

    private void assertCompletion(long id, String who, String comment) throws Exception {
        assertThat(completion(id)).as("Completion details for inventory %s", id).containsExactly(who, comment);
    }

    private void execute(String sql) throws Exception {
        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }
}
