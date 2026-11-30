package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ShiftFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.ProductionCreateFormPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.util.Map;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Coverage gap smokes")
@Feature("Domain UI smokes")
public class CoverageGapUiSmokeTest extends BaseUITest {

    private long storageId;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storageId = ConfigProvider.getPrimaryTestLocationId();
        Map<String, String> cookies = getPlaywrightSessionProvider()
                .getSession(UserRole.ADMIN.getUsername(), UserRole.ADMIN.getPassword());
        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];
        injectSessionCookies(cookies, domain);
        injectWorkspaceView(UserRole.ADMIN, storageId);
    }

    private void openApp() {
        page.navigate(ConfigProvider.getBaseUrl() + "/production");
        page.waitForLoadState();
    }

    @Test(priority = 10)
    @TestCaseId("TC-PO-UI-001")
    @Story("Production orders list")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Адмін відкриває вкладку «Виробничі замовлення».")
    public void productionOrdersTabOpens() {
        openApp();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.openGroup(AppSidebarPage.GROUP_ORDERS);
        sidebar.openPageTab(AppSidebarPage.TAB_PRODUCTION_ORDERS);
        assertThat(page.url()).contains("/production-orders");
        page.locator("body").waitFor();
    }

    @Test(priority = 20)
    @TestCaseId("TC-SHIFT-UI-001")
    @Story("Shifts dictionary")
    @Severity(SeverityLevel.CRITICAL)
    public void shiftsTabOpens() {
        openApp();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.openGroup(AppSidebarPage.GROUP_PRODUCTION);
        sidebar.openPageTab(AppSidebarPage.TAB_SHIFTS);
        assertThat(page.url()).contains("/shifts");
    }

    @Test(priority = 30)
    @TestCaseId("TC-SHIFT-UI-002")
    @Story("Production form requires shift")
    @Severity(SeverityLevel.CRITICAL)
    @Description("На створеній виробничій локації форма позначає зміну обов’язковою і автоматично вибирає єдину доступну зміну цієї локації.")
    public void productionCreateFormHasShiftField() {
        var storages = new StorageFixture(testContext, apiExecutor);
        var shifts = new ShiftFixture(testContext, apiExecutor);
        var location = storages.createProductionStorage(storages.resolveParentUnit().getId(), "ui-shift-selection-");
        long locationId = location.getId();
        try {
            var shift = shifts.create(UserRole.ADMIN, locationId, shifts.uniqueRequest("ui-shift-selection-"));
            try {
                var form = new ProductionCreateFormPage(page);
                var response = page.waitForResponse(reply -> "GET".equals(reply.request().method())
                                && URI.create(reply.url()).getPath().endsWith("/api/v1/shifts/" + locationId),
                        () -> form.openForStorage(locationId));
                assertThat(response.status()).as("HTTP GET %s", response.url()).isEqualTo(200);
                PlaywrightAssertions.assertThat(page.locator("form label[data-required='true']")
                        .filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Зміна\\s*\\*\\s*$")))).isVisible();
                PlaywrightAssertions.assertThat(form.selectedShift()).hasText(shift.getName());
                attachScreenshot("TC-SHIFT-UI-002 — обов’язкова зміна створеної локації");
            } finally {
                var deleted = shifts.deleteRaw(UserRole.ADMIN, shift.getId(), locationId);
                if (deleted.statusCode() == 400) {
                    assertThat(deleted.jsonPath().getList("errors[0].messages", String.class))
                            .containsExactly("Зміну не можна видалити якщо вона остання");
                    Allure.addAttachment("Cleanup виробничої зміни",
                            "ERP захищає останню зміну, shiftId=" + shift.getId() + ", locationId=" + locationId);
                } else {
                    assertThat(deleted.statusCode()).as(deleted.asString()).isBetween(200, 299);
                }
            }
        } finally {
            assertThat(storages.archiveStorage(UserRole.ADMIN, locationId))
                    .as("Створену виробничу локацію %s архівовано", locationId)
                    .isTrue();
        }
    }

    @Test(priority = 40)
    @TestCaseId("TC-DICT-003")
    @Story("Employees UI")
    @Severity(SeverityLevel.NORMAL)
    @Description("REQ-DICT-001 AC-02: розділ «Персонал».")
    public void employeesTabOpens() {
        openApp();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.openGroup("Персонал");
        awaitPage("/staff", "TC-DICT-003");
    }

    @Test(priority = 50)
    @TestCaseId("TC-PRICE-UI-001")
    @Story("Prices UI")
    public void pricesTabOpens() {
        openApp();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.openGroup("Ресурси");
        sidebar.openPageTab(AppSidebarPage.TAB_PRICES);
        awaitPage("/resources-price", "TC-PRICE-UI-001");
    }

    @Test(priority = 60)
    @TestCaseId("TC-EQU-CAT-UI-001")
    @Story("Equipment categories UI")
    public void equipmentCategoriesTabOpens() {
        openApp();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.openGroup(AppSidebarPage.GROUP_EQUIPMENT);
        sidebar.openPageTab(AppSidebarPage.TAB_EQUIPMENT_CATEGORIES);
        awaitPage("/equipment-categories", "TC-EQU-CAT-UI-001");
    }

    @Test(priority = 70)
    @TestCaseId("TC-ANL-UI-001")
    @Story("Production analytics UI")
    public void productionAnalyticsTabOpens() {
        openApp();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.openCollapsiblePath(AppSidebarPage.GROUP_ANALYTICS, "/analytics/production");
        awaitPage("/analytics/production", "TC-ANL-UI-001");
    }

    @Test(priority = 80)
    @TestCaseId("TC-ANL-UI-002")
    @Story("Daily report UI")
    public void dailyReportTabOpens() {
        openApp();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.openGroup(AppSidebarPage.GROUP_PRODUCTION);
        sidebar.openPageTab(AppSidebarPage.TAB_DAILY_REPORT);
        awaitPage("/production-daily-report", "TC-ANL-UI-002");
    }

    @Test(priority = 100)
    @TestCaseId("TC-ANL-UI-004")
    @Story("Audit UI")
    public void auditLogOpens() {
        openApp();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.openCollapsibleItem("Доступ", AppSidebarPage.GROUP_AUDIT);
        awaitPage("/audit", "TC-ANL-UI-004");
    }

    private void awaitPage(String route, String caseId) {
        page.waitForURL(url -> java.net.URI.create(url).getPath().equals(route));
        attachScreenshot(caseId + " — " + route);
    }
}
