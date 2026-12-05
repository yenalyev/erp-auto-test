package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ProductionLocationColumnFixture;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.ProductionPage;
import com.erp.pages.ProductionLocationColumnPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Production")
@Feature("REQ-MFG-LOCATION — колонка Локація")
@Severity(SeverityLevel.NORMAL)
public class ProductionLocationColumnUiTest extends BaseUITest {
    private ProductionLocationColumnFixture data;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new ProductionLocationColumnFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupColumnData() { if (data != null) data.cleanup(); }

    @Test
    @TestCaseId("TC-PROD-LOC-UI-001")
    @Description("Всі локації: точний заголовок Локація замість Локація/Організм; клітинки двох власних записів відповідають storage.name.")
    public void locationHeaderAndCellsUseAgreedName() {
        var journal = start();
        journal.attachScreenshot("TC-PROD-LOC-UI-001 — global headers and own rows");
        assertThat(journal.headers()).containsOnlyOnce("Локація").doesNotContain("Локація/Організм");
        for (var record : data.getRecords()) assertThat(journal.locationForBatch(record.getBatchNumber()))
                .isEqualTo(record.getStorage().getName());
        data.assertRecordsUnchanged();
    }

    @Test
    @TestCaseId("TC-PROD-LOC-UI-002")
    @Description("Реальні UI-переходи all→parent→A→B→all. Локація видима за замовчуванням у кожному контексті; A/B ізольовані, parent/all містять обидва власні записи.")
    public void locationRemainsVisibleAcrossSidebarScopes() {
        var journal = start();
        var sidebar = new AppSidebarPage(page);
        SoftAssertions softly = new SoftAssertions();
        verifyScope(journal, null, softly);
        for (var scope : List.of(data.getParent(), data.getLocations().get(0), data.getLocations().get(1))) {
            Allure.step("Сайдбар → " + scope.getName(), () -> sidebar.selectWorkspaceByName(scope.getName()));
            verifyScope(journal, scope, softly);
        }
        sidebar.selectAllLocations();
        verifyScope(journal, null, softly);
        data.assertRecordsUnchanged();
        softly.assertAll();
    }

    @DataProvider(name = "scopes")
    public Object[][] scopes() { return new Object[][] {{"all"}, {"parent"}, {"child"}}; }

    @Test(dataProvider = "scopes")
    @TestCaseId("TC-PROD-LOC-UI-003")
    @Description("Колонки → Локація: приховати та повторно показати в all/parent/child. Вибір переживає reload і зміну sidebar; інші заголовки й власні рядки не змінюються. Повторний API GET обох записів.")
    public void userCanHideAndRestoreLocation(String scopeName) {
        var journal = start();
        var sidebar = new AppSidebarPage(page);
        StorageResponse scope = switch (scopeName) {
            case "parent" -> data.getParent();
            case "child" -> data.getLocations().getFirst();
            default -> null;
        };
        if (scope != null) sidebar.selectWorkspaceByName(scope.getName());
        filterOwnProduct();
        journal.waitForBatches(batches(scope));
        List<String> beforeHeaders = journal.headers().stream().filter(h -> !h.equals("Локація")).toList();
        var options = journal.columnOptions();
        journal.attachScreenshot("TC-PROD-LOC-UI-003 — " + scopeName + " before hiding; options=" + options);
        assertThat(options).as("Меню Колонки для %s", scopeName).containsOnlyOnce("Локація");
        journal.setColumnVisible("Локація", false);
        journal.attachScreenshot("TC-PROD-LOC-UI-003 — " + scopeName + " location hidden");
        assertThat(journal.headers()).containsExactlyElementsOf(beforeHeaders);
        journal.waitForBatches(batches(scope));
        page.reload();
        filterOwnProduct();
        journal.waitForBatches(batches(scope));
        assertThat(journal.headers()).doesNotContain("Локація");
        if (scope == null) sidebar.selectWorkspaceByName(data.getLocations().get(1).getName());
        else sidebar.selectAllLocations();
        filterOwnProduct();
        journal.waitForBatches(batches(scope == null ? data.getLocations().get(1) : null));
        assertThat(journal.headers()).doesNotContain("Локація");
        journal.setColumnVisible("Локація", true);
        page.reload();
        filterOwnProduct();
        journal.waitForBatches(batches(scope == null ? data.getLocations().get(1) : null));
        assertThat(journal.headers()).containsOnlyOnce("Локація");
        journal.attachScreenshot("TC-PROD-LOC-UI-003 — " + scopeName + " restored after reload");
        data.assertRecordsUnchanged();
    }

    @Test
    @TestCaseId("TC-PROD-LOC-UI-004")
    @Description("Суміжна регресія: Примітки приховуються/повертаються без зміни колонки локації, Продукт і дані залишаються; повторний GET обох записів незмінний.")
    public void otherColumnTogglePreservesRowsAndLocation() {
        var journal = start();
        var before = journal.headers();
        journal.setColumnVisible("Примітки", false);
        journal.waitForBatches(batches(null));
        assertThat(journal.headers()).containsExactlyElementsOf(before.stream().filter(h -> !h.equals("Примітки")).toList());
        journal.attachScreenshot("TC-PROD-LOC-UI-004 — notes hidden; location and rows preserved");
        journal.setColumnVisible("Примітки", true);
        assertThat(journal.headers()).containsExactlyElementsOf(before);
        data.assertRecordsUnchanged();
    }

    private ProductionLocationColumnPage start() {
        // These cases verify individual, ungrouped table columns in the desktop layout.
        page.setViewportSize(2048, 900);
        page.navigate(ConfigProvider.getBaseUrl());
        page.evaluate("localStorage.clear()");
        page.evaluate("u => {localStorage.setItem('selectedStorageId','all');localStorage.setItem('selectedStorageId:'+u,'all')}", UserRole.ADMIN.getUsername());
        // Initialization is once per method, so reload cannot overwrite the user's column choice.
        var production = new ProductionPage(page).open();
        new AppSidebarPage(page).waitForSidebarLoaded().selectAllLocations();
        production.filterByProduct(data.getMarker());
        var journal = new ProductionLocationColumnPage(page);
        journal.waitForBatches(batches(null));
        return journal;
    }

    private List<String> batches(StorageResponse scope) {
        return data.getRecords().stream().filter(record -> scope == null || scope == data.getParent()
                || record.getStorage().getId().equals(scope.getId())).map(ManufacturingItemResponse::getBatchNumber).toList();
    }

    private void verifyScope(ProductionLocationColumnPage journal, StorageResponse scope, SoftAssertions softly) {
        filterOwnProduct();
        journal.waitForBatches(batches(scope));
        String label = scope == null ? "all" : scope.getName();
        journal.attachScreenshot("TC-PROD-LOC-UI-002 — " + label);
        Allure.addAttachment("Headers — " + label, journal.headers().toString());
        softly.assertThat(journal.headers()).as("Локація завжди видима: %s", label).containsOnlyOnce("Локація");
        for (var record : data.getRecords()) if (batches(scope).contains(record.getBatchNumber())) {
            softly.assertThat(journal.locationForBatch(record.getBatchNumber())).as("Локація запису %s", record.getId())
                    .isEqualTo(record.getStorage().getName());
        }
    }

    private void filterOwnProduct() {
        // Product filters reset on a full navigation/reload; column preferences are tested separately.
        new ProductionPage(page).waitForLoaded().filterByProduct(data.getMarker());
        assertThat(page.url()).contains("/production");
    }
}
