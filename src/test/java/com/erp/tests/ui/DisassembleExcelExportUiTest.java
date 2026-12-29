package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.DisassembleExcelExportFixture;
import com.erp.pages.DisassembleExcelExportPage;
import com.erp.utils.assertions.DisassembleExportAssertions;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Production")
@Feature("Розбір — експорт в Excel")
@BrowserTimezone(BrowserTimezone.KYIV)
public class DisassembleExcelExportUiTest extends BaseUITest {
    private DisassembleExcelExportFixture fixture;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareExcelData() {
        fixture = new DisassembleExcelExportFixture(testContext, apiExecutor);
        fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.storageId);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupExcelData() { if (fixture != null) fixture.cleanup(); }

    @Test @TestCaseId("TC-DIS-XLSX-UI-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Виробництво → Тип робіт Розбір → доступна активна кнопка Експорт в Excel. "
            + "Перевірка реального журналу на власній динамічній локації.")
    public void exportIsAvailableForDisassemble() {
        var journal = new DisassembleExcelExportPage(page).open()
                .search(fixture.input.getName(), fixture.first.getOutputs().getFirst().getBatchNumber());
        journal.attachScreenshot("TC-DIS-XLSX-UI-001 — Розбір перед експортом");
        journal.expectExportAvailable();
    }

    @Test @TestCaseId("TC-DIS-XLSX-UI-002")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Реальний UI download; XLSX містить погоджені дату, локацію, продукт, категорію, об'єм і примітки двох записів "
            + "обраної локації, багаторядкові примітки; виключає іншу локацію та інший ресурс тієї ж локації. "
            + "Записи й залишки не змінені. Реальний browser download через кнопку журналу.")
    public void downloadedWorkbookContainsDisassembleRecords() throws Exception {
        var before = fixture.snapshot();
        var journal = new DisassembleExcelExportPage(page).open()
                .search(fixture.input.getName(), fixture.first.getOutputs().getFirst().getBatchNumber());
        journal.attachScreenshot("TC-DIS-XLSX-UI-002 — фільтр ресурсу та локація");
        DisassembleExportAssertions.assertRecords(journal.download(),
                List.of(fixture.first, fixture.second), fixture.input.getCategory().getName());
        assertThat(fixture.snapshot()).as("Export must not change records or stock").isEqualTo(before);
    }
}
