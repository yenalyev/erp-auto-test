package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapExcelFixture;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.ExportAnalyticsPage;
import com.erp.pages.TechnologicalMapsListPage;
import com.erp.utils.assertions.TechMapExcelAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import io.qameta.allure.Description;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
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
        Allure.step("Змінити назву у UI та завантажити порожній відфільтрований Excel", () -> {
            list.filterByName(data.marker + "-no-match");
            assertThat(list.getDisplayedTechMapNames()).isEmpty();
            list.attachScreenshot("TC-TM-XLSX-UI-001 — фільтр без збігів перед експортом");
            String filters = page.url();
            TechMapExcelAssertions.assertRows(TechMapExcelAssertions.rows(list.downloadExcel()), java.util.List.of());
            assertThat(page.url()).isEqualTo(filters);
        });
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-TM-XLSX-UI-002")
    public void parentLocationDownloadsVisibleChildTechMap() throws IOException {
        var list = new TechnologicalMapsListPage(page).open();
        var sidebar = new AppSidebarPage(page);
        page.waitForResponse(response -> java.net.URI.create(response.url()).getPath()
                        .endsWith(com.erp.api.endpoints.ApiEndpointDefinition.TECH_MAP_GET_ALL.getPath())
                        && response.url().contains("storageIds") && response.status() == 200,
                () -> sidebar.selectWorkspaceByName(data.parent.getName()));
        sidebar.waitForSelectedLocation(data.parent.getName());
        list.waitForLoaded();
        assertThat(list.getDisplayedTechMapNames()).containsExactlyInAnyOrder(
                data.production.getName(), data.otherProduct.getName());
        list.attachScreenshot("TC-TM-XLSX-UI-002 — карта дочірньої локації у списку");
        String filters = page.url();
        TechMapExcelAssertions.assertRows(TechMapExcelAssertions.rows(list.downloadExcel()), data.activeProductionRows());
        assertThat(page.url()).isEqualTo(filters);
        sidebar.waitForSelectedLocation(data.parent.getName());
        list.filterByName(data.marker).filterByProduct(data.product.getName());
        TechMapExcelAssertions.assertRows(TechMapExcelAssertions.rows(list.downloadExcel()), data.productionRows());
        data.assertUnchanged();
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

    @Test(priority = 1) @TestCaseId("TC-TM-XLSX-UI-004")
    @Description("У UI змінити output amount з 2 на 4 та зберегти реальний PUT форми з початковими storageIds/input/output/groups. "
            + "Поки актуальна версія активна, архівний список і Excel порожні. Через меню рядка архівувати актуальну версію; "
            + "в архіві одна група з актуальним ID, XLSX містить її input=1.5/output=4 та статус Архівна без старого ID.")
    public void archivedGroupDownloadsOnlyLatestVersionAfterUiEdit() throws IOException {
        var original = data.createVersionCandidate();
        var list = new TechnologicalMapsListPage(page).open();
        new AppSidebarPage(page).selectWorkspaceByName(data.work.getName());
        new AppSidebarPage(page).waitForSelectedLocation(data.work.getName());
        list.filterByName(original.getName());
        var form = list.editTechMap(original.getId());
        form.fillOutputAmount(0, "4");
        form.attachScreenshot("TC-TM-XLSX-UI-004 — вихід 4 перед збереженням нової версії");
        var saved = page.waitForResponse(r -> "PUT".equals(r.request().method())
                        && java.net.URI.create(r.url()).getPath().endsWith("/api/v1/technological-maps/" + original.getId()),
                () -> page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Зберегти").setExact(true)).click());
        assertThat(saved.status()).as(saved.text()).isEqualTo(200);
        var revised = io.restassured.path.json.JsonPath.from(saved.text()).getObject("", TechnologicalMapResponse.class);
        data.trackRevision(original, revised);
        page.waitForURL(url -> java.net.URI.create(url).getPath().equals(TechnologicalMapsListPage.PATH));
        list = new TechnologicalMapsListPage(page).waitForLoaded();
        list.filterByName(original.getName());
        assertThat(page.getByTestId("technological-map-row-" + revised.getId())).isVisible();
        assertThat(list.getDisplayedTechMapNames()).containsExactly(original.getName());
        TechMapExcelAssertions.assertRows(TechMapExcelAssertions.rows(list.downloadExcel()),
                data.latestVersionRows(revised, "Активна"));
        list.filterArchived();
        list.attachScreenshot("TC-TM-XLSX-UI-004 — архів порожній поки актуальна версія активна");
        assertThat(list.getDisplayedTechMapNames()).isEmpty();
        TechMapExcelAssertions.assertRows(TechMapExcelAssertions.rows(list.downloadExcel()), java.util.List.of());
        list.filterActive().archiveTechMap(revised.getId());
        data.trackArchivedVersion(revised);
        list.filterArchived();
        list.attachScreenshot("TC-TM-XLSX-UI-004 — один архівний рядок групи перед Excel");
        assertThat(page.getByTestId("technological-map-row-" + revised.getId())).isVisible();
        assertThat(page.getByTestId("technological-map-row-" + original.getId())).hasCount(0);
        assertThat(list.getDisplayedTechMapNames()).containsExactly(original.getName());
        String filters = page.url();
        var rows = TechMapExcelAssertions.rows(list.downloadExcel());
        assertThat(page.url()).isEqualTo(filters);
        TechMapExcelAssertions.assertRows(rows, data.latestVersionRows(revised, "Архівна"));
        data.assertUnchanged();
    }

    private TechnologicalMapsListPage openFilteredList(StorageResponse location) {
        return Allure.step("Вибрати локацію " + location.getId() + " й відфільтрувати техкарти", () -> {
            var list = new TechnologicalMapsListPage(page).open();
            var sidebar = new AppSidebarPage(page);
            sidebar.selectWorkspaceByName(location.getName());
            sidebar.waitForSelectedLocation(location.getName());
            list.filterByName(data.marker).filterByProduct(data.product.getName());
            assertThat(page.getByTestId("technological-map-row-" + data.production.getId())).isVisible();
            assertThat(list.getDisplayedTechMapNames()).containsExactly(data.production.getName());
            return list;
        });
    }
}
