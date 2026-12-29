package com.erp.tests.functional.analytics;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.RemainderExportFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.assertions.RemainderExportAssertions;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map;

import static com.erp.api.endpoints.ApiEndpointDefinition.EXPORT_REMAINDER_GET;
import static com.erp.api.endpoints.ApiEndpointDefinition.STORAGE_INVENTORY_STOCK_HISTORY;
import static com.erp.tests.functional.analytics.StockBackfill.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Експорт даних")
@Feature("Залишки — вибір дати")
public class RemainderExportDateApiTest extends BaseFunctionalTest {
    private RemainderExportFixture data;

    @Test
    @TestCaseId("TC-REM-DATE-API-001")
    @Description("Той самий власний ресурс на LOCATION/FLY_POINT/CREW: без atDate та за сьогодні "
            + "кількості 2.25/3.25/4.25; на 01.09.2026 новий ресурс відсутній. "
            + "Повторний історичний експорт після поточного не повертає поточні рядки. Cleanup власних даних.")
    public void historicalDateExcludesLaterStockAndTodayMatchesCurrentStock() {
        data = new RemainderExportFixture(testContext, apiExecutor);
        data.addKinds(ConfigProvider.getPrimaryTestLocationId(), null);
        LocalDate today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
        RemainderExportAssertions.assertMatches(export(Map.of()), data.expected());
        assertNewResourceAbsent(export(Map.of("atDate", "2026-09-01")));
        RemainderExportAssertions.assertMatches(export(Map.of("atDate", today.toString())), data.expected());
        assertNewResourceAbsent(export(Map.of("atDate", "2026-09-01")));
    }

    @DataProvider
    public Object[][] invalidDates() {
        return new Object[][] {{"2026-02-30"}, {"01.09.2026"}, {"not-a-date"}, {"2026-09-01T00:00:00Z"}};
    }

    @Test(dataProvider = "invalidDates")
    @TestCaseId("TC-REM-DATE-API-002")
    @Description("Некоректна дата та не-ISO формат atDate відхиляються HTTP 400, а не Excel із поточними залишками.")
    public void invalidDateIsRejected(String date) {
        var response = apiExecutor.executeWithQueryParams(EXPORT_REMAINDER_GET, UserRole.ADMIN, Map.of("atDate", date));
        assertThat(response.statusCode()).as("atDate=%s", date).isEqualTo(400);
    }

    @Test
    @TestCaseId("TC-REM-DATE-API-003")
    @Description("Історичний експорт не обходить авторизацію: анонімний GET із валідною датою повертає 401/403.")
    public void anonymousCannotExportHistoricalStock() {
        var response = apiExecutor.executeWithQueryParams(EXPORT_REMAINDER_GET, UserRole.ANONYMOUS,
                Map.of("atDate", "2026-09-01"));
        assertThat(response.statusCode()).isIn(401, 403);
    }

    @Test
    @TestCaseId("TC-REM-DATE-API-004")
    @Description("Read-only JDBC: знайти ненульовий завершений історичний інтервал від 01.09.2026. "
            + "На обох включних межах порівняти точну числову кількість Excel із незалежно прочитаним "
            + "інтервалом storage_item_a. Без -Duse.database=true — явний SKIP.")
    public void historicalAmountMatchesInclusiveIntervalBoundaries() throws Exception {
        if (getDbHelper() == null) throw new org.testng.SkipException(
                "Історичні кількості потребують read-only JDBC: -Duse.database=true -Dssh.enabled=false");
        String sql = """
                select s.name, r.name, a.amount, a.from_date, a.to_date
                from storage_item_a a
                join storage s on s.id = a.storage_id
                join resource r on r.id = a.resource_id
                where a.amount > 0 and a.from_date >= date '2026-09-01'
                  and a.from_date <= a.to_date and a.to_date < current_date
                order by a.to_date desc, a.id
                limit 1
                """;
        String storage;
        String resource;
        java.math.BigDecimal amount;
        LocalDate from;
        LocalDate to;
        try (var statement = getDbHelper().getValidatedConnection().prepareStatement(sql);
             var result = statement.executeQuery()) {
            assertThat(result.next()).as("Існує ненульовий завершений історичний інтервал").isTrue();
            storage = result.getString(1);
            resource = result.getString(2);
            amount = result.getBigDecimal(3);
            from = result.getDate(4).toLocalDate();
            to = result.getDate(5).toLocalDate();
        }
        for (LocalDate date : java.util.stream.Stream.of(from, to).distinct().toList()) {
            byte[] bytes = export(Map.of("atDate", date.toString()));
            var rows = RemainderExportAssertions.rows(bytes);
            int storageColumn = rows.getFirst().indexOf("Склад");
            int resourceColumn = rows.getFirst().indexOf("Назва");
            var matching = java.util.stream.IntStream.range(1, rows.size())
                    .filter(i -> storage.equals(rows.get(i).get(storageColumn))
                            && resource.equals(rows.get(i).get(resourceColumn))).boxed().toList();
            assertThat(matching).as("Один історичний рядок %s / %s за %s", storage, resource, date).hasSize(1);
            var amounts = com.erp.utils.helpers.XlsxWorkbookReader.numericColumnValues(bytes, "Залишок", "Кількість");
            assertThat(amounts.get(matching.getFirst() - 1))
                    .as("Кількість на включній межі %s", date).isEqualByComparingTo(amount);
        }
    }

    @Test
    @TestCaseId("TC-REM-DATE-API-005")
    @Description("Два GET inventory/history?resourceId для контрольної пари. Відомий дефект V257: "
            + "подвійний рух давав −35148 замість 11886 на початок 01.11 за Києвом.")
    public void referenceHistoryMatchesMovements() throws Exception {
        var item = reference(getDbHelper());
        Allure.addAttachment("Контрольний розрахунок", item.current() + " - " + item.movement()
                + " = " + item.expected() + ", V257 = " + item.original().add(item.delta()));
        assertThat(item.expected()).isEqualByComparingTo(REFERENCE_AMOUNT);
        for (int read = 1; read <= 2; read++) {
            assertThat(history(item)).as("Історія, читання %s", read).isEqualByComparingTo(item.expected());
        }
    }

    @Test
    @TestCaseId("TC-REM-DATE-API-006")
    @Description("GET export-remainder?atDate=2026-11-01. Перевірити всі внутрішні пари з ненульовою "
            + "відновленою поправкою. На розбіжностях повторити читання через inventory/history?resourceId.")
    public void affectedBalancesMatchMovements() throws Exception {
        var items = candidates(getDbHelper());
        assertThat(items.stream().filter(i -> i.original().compareTo(i.expected()) == 0).count())
                .as("Вибірка містить помилкові поправки").isPositive();
        verifyWorkbook(items);
    }

    @Test
    @TestCaseId("TC-REM-DATE-API-007")
    @Description("GET export-remainder?atDate=2026-11-01. Звірити правильні ненульові поправки V257 "
            + "за рухами без відбору за фактичним результатом ремонту.")
    public void correctBackfillsArePreserved() throws Exception {
        var controls = candidates(getDbHelper()).stream().filter(Item::wasCorrect).toList();
        assertThat(controls).as("Є поправки, які не можна відкочувати").isNotEmpty();
        verifyWorkbook(controls);
    }

    private void verifyWorkbook(List<Item> items) throws Exception {
        var book = workbook(export(Map.of("atDate", DAY.toString())));
        List<String> problems = new ArrayList<>();
        int absentZeros = 0;
        for (var item : items) {
            var amounts = book.getOrDefault(item.key(), List.of());
            if (amounts.isEmpty() && item.expected().signum() == 0) {
                absentZeros++;
                continue;
            }
            if (amounts.size() != 1 || amounts.getFirst().compareTo(item.expected()) != 0) {
                problems.add(item.ids() + " current=" + item.current() + " movement=" + item.movement()
                        + " expected=" + item.expected() + " XLSX=" + amounts + " history=" + history(item));
            }
        }
        Allure.addAttachment("V257 · звірка", "pairs=" + items.size() + " absentZeros=" + absentZeros
                + " mismatches=" + problems.size() + "\n" + String.join("\n", problems));
        assertThat(problems).as("Залишок на початок %s", DAY).isEmpty();
    }

    private record Interval(long storageId, long resourceId, String fromDate, String toDate,
                            BigDecimal amount, BigDecimal correction) {}

    private BigDecimal history(Item item) throws Exception {
        var response = apiExecutor.executeWithQueryParams(STORAGE_INVENTORY_STOCK_HISTORY, UserRole.ADMIN,
                Map.of("resourceId", item.resourceId()), item.storageId());
        assertThat(response.statusCode()).as("Історія %s", item.ids()).isEqualTo(200);
        var intervals = new com.fasterxml.jackson.databind.ObjectMapper().readValue(response.asByteArray(), Interval[].class);
        var matches = java.util.Arrays.stream(intervals).filter(i -> !DAY.isBefore(LocalDate.parse(i.fromDate()))
                && !DAY.isAfter(LocalDate.parse(i.toDate()))).toList();
        if (matches.isEmpty()) return null;
        assertThat(matches).as("Без перекриття інтервалів %s", item.ids()).hasSize(1);
        var row = matches.getFirst();
        assertThat(row.storageId()).isEqualTo(item.storageId());
        assertThat(row.resourceId()).isEqualTo(item.resourceId());
        return row.amount().add(row.correction());
    }

    private byte[] export(Map<String, Object> params) {
        var response = apiExecutor.executeWithQueryParams(EXPORT_REMAINDER_GET, UserRole.ADMIN, params);
        assertThat(response.statusCode()).as("Експорт залишків %s", params).isEqualTo(200);
        byte[] bytes = response.asByteArray();
        Allure.addAttachment("Залишки " + params, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bytes), "xlsx");
        return bytes;
    }

    private void assertNewResourceAbsent(byte[] bytes) {
        var rows = RemainderExportAssertions.rows(bytes);
        int name = rows.getFirst().indexOf("Назва");
        String resource = data.expected().getFirst().resource();
        assertThat(rows.stream().skip(1).map(row -> row.get(name))).doesNotContain(resource);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupDateData() {
        try { if (data != null) data.cleanup(); }
        finally { data = null; }
    }
}
