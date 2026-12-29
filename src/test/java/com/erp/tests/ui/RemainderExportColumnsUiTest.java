package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.RemainderExportFixture;
import com.erp.pages.ExportAnalyticsPage;
import com.erp.utils.assertions.RemainderExportAssertions;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import org.testng.annotations.*;

@Epic("Експорт даних")
@Feature("Залишки — тип локації та приналежність")
@BrowserTimezone(BrowserTimezone.KYIV)
public class RemainderExportColumnsUiTest extends BaseUITest {
    private RemainderExportFixture data;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @Test
    @TestCaseId("TC-REM-COL-UI-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Admin: Експорт даних → Залишки → Експорт в Excel. Перевірка фактично завантаженого "
            + "файлу: старі/нові колонки, рядки LOCATION/FLY_POINT/CREW з кількостями, одиницею й категорією. "
            + "Запит має бути глобальним GET /export-remainder за сьогодні без фільтрів локацій.")
    public void downloadedRemaindersContainLocationMetadata() throws Exception {
        data = new RemainderExportFixture(testContext, apiExecutor);
        data.addKinds(ConfigProvider.getPrimaryTestLocationId(), null);
        var today = java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv"));
        var exportPage = new ExportAnalyticsPage(page).open().selectRemaindersExport()
                .selectRemainderDate(today);
        exportPage.attachScreenshot("TC-REM-COL-UI-001 — вибрано Залишки");
        RemainderExportAssertions.assertMatches(exportPage.downloadRemaindersWorkbook(today), data.expected());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupColumnsData() {
        try { if (data != null) data.cleanup(); }
        finally { data = null; }
    }
}
