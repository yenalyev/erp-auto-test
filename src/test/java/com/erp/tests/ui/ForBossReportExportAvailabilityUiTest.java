package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.pages.ForBossReportPage;
import com.erp.utils.assertions.ForBossReportAssertions;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Read-only regression: fixture data must not hide an export failure on existing data. */
@Epic("Аналітика")
@Feature("Звіт для Шефа — експорт наявних даних")
@Story("HTTP 500 при експорті за жовтень 2026")
@Severity(SeverityLevel.CRITICAL)
public class ForBossReportExportAvailabilityUiTest extends BaseUITest {
    private final String month = System.getProperty("boss.export.month", "2026-10");

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @Test
    @TestCaseId("TC-BOSS-API-007")
    @Description("Без створення чи зміни даних: admin надсилає GET "
            + "/api/v1/analytics/dashboards/for-boss/export?months=2026-10, як forBossApi.exportExcel. "
            + "Очікуємо HTTP 200 і читабельний XLSX; розхідники та Сумарно звіряємо з totals API. "
            + "Місяць можна перевизначити через boss.export.month.")
    public void apiExportsExistingOctoberData() throws IOException {
        var response = apiExecutor.executeWithQueryParams(FOR_BOSS_EXPORT_GET, UserRole.ADMIN,
                Map.of("months", List.of(month)));
        Allure.addAttachment("Existing-data export HTTP status", Integer.toString(response.statusCode()));
        assertThat(response.statusCode()).as("Existing-data export for %s: %s", month,
                response.statusCode() == 200 ? "XLSX" : response.asString()).isEqualTo(200);
        verifyAndSave(response.asByteArray(), "api");
    }

    @Test
    @TestCaseId("TC-BOSS-UI-003")
    @Description("На незмінених даних admin відкриває Звіт для Шефа, вибирає жовтень 2026 "
            + "і натискає Експорт в Excel. Очікуємо HTTP 200, успішне скачування читабельного XLSX "
            + "та збіг розхідників і Сумарно з totals API. Місяць: boss.export.month.")
    public void uiExportsExistingOctoberData() throws IOException {
        var report = new ForBossReportPage(page).open(month);
        report.attachScreenshot("TC-BOSS-UI-003 — existing data, selected month " + month);
        verifyAndSave(report.downloadExcel(), "ui");
    }

    private void verifyAndSave(byte[] bytes, String channel) throws IOException {
        Allure.addAttachment("Existing-data " + channel + " export " + month,
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bytes), "xlsx");
        Path evidence = Path.of(System.getProperty("test.output.directory", "target"), "evidence");
        Files.createDirectories(evidence);
        Files.write(evidence.resolve("boss-" + month + "-" + channel + ".xlsx"), bytes);
        var actual = ForBossReportAssertions.excel(bytes);
        var totals = ForBossReportAssertions.snapshot(FOR_BOSS_TOTALS_GET,
                apiExecutor.executeWithQueryParams(FOR_BOSS_TOTALS_GET, UserRole.ADMIN,
                        Map.of("months", List.of(month))));
        assertThat(actual.get("misc/Розхідники")).as("Consumables on existing data")
                .isEqualByComparingTo(totals.get("stuffAmount"));
        BigDecimal sum = ForBossReportAssertions.TOTAL_FIELDS.stream()
                .filter(field -> !field.equals("amunitionAmount")).map(totals::get)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        assertThat(actual.get("misc/Сумарно")).as("Subtotal includes existing consumables")
                .isEqualByComparingTo(sum);
    }
}
