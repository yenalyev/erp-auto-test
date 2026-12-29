package com.erp.fixtures;

import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseHelper;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.sql.Date;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

/** Isolated opening-snapshot seam. Never runs global snapshot/correction jobs. */
public final class FlyPointHistorySnapshotFixture implements AutoCloseable {
    private final DatabaseHelper database;
    private final long pointId;
    private final long resourceId;
    private LocalDate openingDay;

    public FlyPointHistorySnapshotFixture(long pointId, long resourceId) {
        if (!ConfigProvider.isIsolatedLocalWorker()) {
            assertThat(System.getProperty("env")).isEqualTo("dev");
            assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
            assertThat(ConfigProvider.getDbUrl()).contains("candyshop-db.dev.cukerochka.sbs");
        }
        this.pointId = pointId;
        this.resourceId = resourceId;
        database = new DatabaseHelper();
    }

    @Step("Підтвердити відсутність знімків власної пари точка/ресурс")
    public void assertNoSnapshots() throws Exception {
        try (var query = database.getValidatedConnection().prepareStatement(
                "SELECT count(*) FROM storage_item_a WHERE storage_id=? AND resource_id=?")) {
            query.setLong(1, pointId);
            query.setLong(2, resourceId);
            try (var rows = query.executeQuery()) {
                assertThat(rows.next()).isTrue();
                assertThat(rows.getLong(1)).isZero();
            }
        }
        Allure.addAttachment("Знімки власного залишку", "pointId=" + pointId + ", resourceId=" + resourceId + ", snapshots=0");
    }

    @Step("Створити нульовий початковий знімок лише для власної історії до першого руху")
    public void seedEmptyOpening(LocalDate day) throws Exception {
        assertNoSnapshots();
        // A fresh resource has no movements before day; zero is its known opening balance.
        // The stock item exists after the D-1 receipt, but that receipt is later than day.
        try (var query = database.getValidatedConnection().prepareStatement("""
                INSERT INTO storage_item_a(id, from_date, to_date, amount, resource_id, storage_id)
                SELECT i.id, ?, '2099-12-31', 0, i.resource_id, i.storage_id
                FROM storage_item i WHERE i.storage_id=? AND i.resource_id=?
                AND NOT EXISTS (SELECT 1 FROM resource_operation_history h
                    WHERE h.storage_id=i.storage_id AND h.resource_id=i.resource_id
                    AND (h.date_time AT TIME ZONE 'Europe/Kyiv')::date < ?)
                """)) {
            query.setDate(1, Date.valueOf(day));
            query.setLong(2, pointId);
            query.setLong(3, resourceId);
            query.setDate(4, Date.valueOf(day));
            assertThat(query.executeUpdate()).isOne();
            openingDay = day;
        }
        try (var query = database.getValidatedConnection().prepareStatement("SELECT stock_balance_at(?, ?, ?)")) {
            query.setLong(1, pointId);
            query.setLong(2, resourceId);
            query.setDate(3, Date.valueOf(day));
            try (var rows = query.executeQuery()) {
                assertThat(rows.next()).isTrue();
                assertThat(rows.getBigDecimal(1)).isEqualByComparingTo("0");
            }
        }
        Allure.addAttachment("Початковий знімок власного залишку", "pointId=" + pointId + ", resourceId=" + resourceId
                + ", day=" + day + ", opening=0 (readback stock_balance_at=0)");
    }

    @Step("Зберегти стан поправок власного залишку")
    public void attachCorrectionState() throws Exception {
        try (var query = database.getValidatedConnection().prepareStatement("""
                SELECT count(*) FILTER (WHERE from_date IS NULL) pending, count(*) total
                FROM storage_item_a_correction WHERE storage_id=? AND resource_id=?
                """)) {
            query.setLong(1, pointId);
            query.setLong(2, resourceId);
            try (var rows = query.executeQuery()) {
                assertThat(rows.next()).isTrue();
                Allure.addAttachment("Стан поправок власного залишку", "pointId=" + pointId + ", resourceId=" + resourceId
                        + ", pending=" + rows.getLong("pending") + ", total=" + rows.getLong("total"));
            }
        }
    }

    @Override
    @Step("Прибрати лише створений цим fixture початковий знімок та перевірити видалення")
    public void close() throws Exception {
        try {
            if (openingDay != null) {
                try (var query = database.getValidatedConnection().prepareStatement("""
                        DELETE FROM storage_item_a WHERE storage_id=? AND resource_id=?
                        AND from_date=? AND to_date='2099-12-31' AND amount=0
                        """)) {
                    query.setLong(1, pointId);
                    query.setLong(2, resourceId);
                    query.setDate(3, Date.valueOf(openingDay));
                    assertThat(query.executeUpdate()).isOne();
                }
                assertNoSnapshots();
            }
        } finally {
            database.closeConnection();
        }
    }
}
