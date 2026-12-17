package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceExportFixture;
import com.erp.pages.ExportAnalyticsPage;
import com.erp.utils.assertions.ResourceExportAssertions;
import io.qameta.allure.*;
import org.testng.annotations.*;

@Epic("Експорт даних")
@Feature("Ресурси — ID в Excel")
public class ResourceExcelExportUiTest extends BaseUITest {
    private ResourceExportFixture data;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @Test
    @TestCaseId("TC-RES-XLS-ID-UI-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Експорт даних → Ресурси (Довідник) → Експорт в Excel. Реальний download, GET без query/body, "
            + "Ідентифікатор у A1, точні ID та метадані активного/архівованого ресурсів. API лише для arrange/readback/cleanup.")
    public void resourcesDownloadHasIdAsFirstColumn() throws Exception {
        data = new ResourceExportFixture(testContext, apiExecutor);
        data.arrange();
        var before = data.stableCatalogueIds();
        var exportPage = new ExportAnalyticsPage(page).open().selectResourcesExport();
        exportPage.attachScreenshot("TC-RES-XLS-ID-UI-001 — вибрано Ресурси (Довідник)");
        byte[] bytes = exportPage.downloadResourcesWorkbook();
        data.assertUnchanged();
        ResourceExportAssertions.assertHeaders(bytes);
        ResourceExportAssertions.assertResourceRows(bytes, data.expectedRows());
        var after = data.stableCatalogueIds();
        if (before.isEmpty() || after.isEmpty() || !before.equals(after)) {
            throw new org.testng.SkipException("Full ID comparison blocked: control catalogue changed or was unavailable; "
                    + "UI download, uniqueness and exact active/archived metadata assertions already passed");
        }
        ResourceExportAssertions.assertCompleteIds(bytes, before.orElseThrow());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupExportResources() { if (data != null) data.cleanup(); }
}
