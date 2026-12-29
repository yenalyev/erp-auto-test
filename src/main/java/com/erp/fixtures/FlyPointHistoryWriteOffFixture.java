package com.erp.fixtures;

import com.erp.models.response.ResourceResponse;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseHelper;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/** Private PENDING source seam only. Stock and history are changed exclusively through ERP API. */
public final class FlyPointHistoryWriteOffFixture implements AutoCloseable {
    private final DatabaseHelper database;
    private final long storageId;
    private final long flyPointStorageId;
    private final String marker = "fph-flight-" + UUID.randomUUID().toString().replace("-", "");
    private Long documentId;

    public FlyPointHistoryWriteOffFixture(long storageId) {
        this(storageId, storageId);
    }

    public FlyPointHistoryWriteOffFixture(long storageId, long flyPointStorageId) {
        if (!ConfigProvider.isIsolatedLocalWorker()) {
            assertThat(System.getProperty("env")).isEqualTo("dev");
            assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
            assertThat(ConfigProvider.getDbUrl()).contains("candyshop-db.dev.cukerochka.sbs");
        }
        this.storageId = storageId;
        this.flyPointStorageId = flyPointStorageId;
        database = new DatabaseHelper();
    }

    @Step("Підготувати власний PENDING FLIGHT запис після імпорту для точки {storageId}")
    public long seed(ResourceResponse resource, int amount) throws Exception {
        var json = new ObjectMapper().writeValueAsString(List.of(Map.of("id", resource.getId(), "name", resource.getName())));
        try (var statement = database.getConnection().prepareStatement("""
                INSERT INTO storage_item_write_off
                    (date_time, storage_id, fly_point_storage_id, resources, external_resource_id,
                     external_resource_name, amount, source, operation_comment, status, source_id)
                VALUES (?, ?, ?, ?::jsonb, ?, ?, ?, 'FLIGHT', ?, 'PENDING', ?) RETURNING id
                """)) {
            statement.setTimestamp(1, Timestamp.from(Instant.now()));
            statement.setLong(2, storageId);
            statement.setLong(3, flyPointStorageId);
            statement.setString(4, json);
            statement.setString(5, marker);
            statement.setString(6, resource.getName());
            statement.setBigDecimal(7, java.math.BigDecimal.valueOf(amount));
            statement.setString(8, marker);
            statement.setString(9, marker);
            try (var row = statement.executeQuery()) {
                assertThat(row.next()).isTrue();
                documentId = row.getLong(1);
            }
        }
        Allure.addAttachment("Власне джерело списання", "id=" + documentId + ", storageId=" + storageId
                + ", flyPointStorageId=" + flyPointStorageId + ", marker=" + marker);
        return documentId;
    }

    @Override
    @Step("Прибрати незавершений source seed; зберегти проведений документ на архівованій тестовій точці")
    public void close() throws Exception {
        try {
            if (documentId == null) return;
            try (var statement = database.getConnection().prepareStatement("""
                    DELETE FROM storage_item_write_off WHERE id=? AND storage_id=? AND source_id=?
                    AND operation_comment=? AND status='PENDING'
                    """)) {
                statement.setLong(1, documentId); statement.setLong(2, storageId);
                statement.setString(3, marker); statement.setString(4, marker);
                statement.executeUpdate();
            }
            // Completed documents are audit history, like the receipts created by this suite.
            try (var statement = database.getConnection().prepareStatement(
                    "SELECT status FROM storage_item_write_off WHERE id=? AND storage_id=? AND source_id=?")) {
                statement.setLong(1, documentId); statement.setLong(2, storageId); statement.setString(3, marker);
                try (var row = statement.executeQuery()) {
                    if (row.next()) {
                        assertThat(row.getString(1)).isEqualTo("COMPLETED");
                        Allure.addAttachment("Cleanup джерела списання", "COMPLETED document " + documentId
                                + " retained with archived owned location " + storageId);
                    } else {
                        Allure.addAttachment("Cleanup джерела списання", "PENDING source " + documentId + " removed and absence verified");
                    }
                }
            }
        } finally { database.closeConnection(); }
    }
}
