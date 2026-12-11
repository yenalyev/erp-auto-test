package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapExcelFixture;
import com.erp.models.response.StorageResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.ExportAnalyticsPage;
import com.erp.pages.TechnologicalMapsListPage;
import com.erp.utils.assertions.TechMapExcelAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("REQ-MFG-XLSX-TECH-MAPS")
public class TechMapExcelExportUiTest extends BaseUITest {
    private TechMapExcelFixture data;

    @BeforeClass(alwaysRun = true)
    public void arrangeExportData() {
        data = new TechMapExcelFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.work.getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupExportData() {
        if (data != null) data.cleanup();
    }

    @Test @TestCaseId("TC-TM-XLSX-UI-001")
    public void techMapsButtonDownloadsFilteredWorkbook() throws IOException {
        var list = openFilteredList(data.work);
        list.filterByIngredient(data.raw.getName())
                .toggleProductCategory(data.product.getCategory().getId(), data.product.getCategory().getName())
                .clickTagFilterBadge(data.tag());
        assertThat(list.getDisplayedTechMapNames()).containsExactly(data.production.getName());
        list.attachScreenshot("TC-TM-XLSX-UI-001 — фільтри списку й кнопка Excel");
        assertThat(list.exportExcelButton()).isEnabled();
        byte[] workbook = list.downloadExcel();
        TechMapExcelAssertions.assertRows(TechMapExcelAssertions.rows(workbook), data.productionRows());
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-TM-XLSX-UI-002")
    public void parentLocationDownloadsVisibleChildTechMap() throws IOException {
        var list = openFilteredList(data.parent);
        list.attachScreenshot("TC-TM-XLSX-UI-002 — карта дочірньої локації у списку");
        TechMapExcelAssertions.assertRows(TechMapExcelAssertions.rows(list.downloadExcel()), data.productionRows());
    }

    @Test @TestCaseId("TC-TM-XLSX-UI-003")
    public void dataExportUsesSameWorkbookContract() throws IOException {
        var list = openFilteredList(data.work);
        list.attachScreenshot("TC-TM-XLSX-UI-003 — список для звірки двох експортів");
        var filtered = TechMapExcelAssertions.rows(list.downloadExcel());
        var export = new ExportAnalyticsPage(page).open().selectTechMapsExport();
        export.attachScreenshot("TC-TM-XLSX-UI-003 — Технологічні карти в Експорті даних");
        var global = TechMapExcelAssertions.rows(export.downloadTechMapsWorkbook());
        var ownedRows = global.stream().filter(row -> row.get(1).startsWith(data.marker)).toList();
        data.assertUnchanged();
        TechMapExcelAssertions.assertRows(ownedRows, data.allRows());
        assertThat(ownedRows.stream().filter(row -> row.getFirst().equals(data.production.getId().toString())))
                .containsExactlyInAnyOrderElementsOf(filtered);
    }

    private TechnologicalMapsListPage openFilteredList(StorageResponse location) {
        return Allure.step("Вибрати локацію " + location.getId() + " й відфільтрувати техкарти", () -> {
            var list = new TechnologicalMapsListPage(page).open();
            var sidebar = new AppSidebarPage(page);
            if (!location.getId().equals(data.work.getId())) {
                sidebar.selectWorkspaceByName(location.getName());
            }
            sidebar.waitForSelectedLocation(location.getName());
            list.filterByName(data.marker).filterByProduct(data.product.getName());
            assertThat(page.getByTestId("technological-map-row-" + data.production.getId())).isVisible();
            assertThat(list.getDisplayedTechMapNames()).containsExactly(data.production.getName());
            return list;
        });
    }
}
