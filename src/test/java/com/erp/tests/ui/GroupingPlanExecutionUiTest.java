package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.LocationFeature;
import com.erp.fixtures.GroupingPlanExecutionFixture;
import com.erp.models.response.StorageResponse;
import com.erp.pages.GroupingPlanExecutionPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import org.testng.annotations.*;

import static com.erp.enums.UserRole.ADMIN;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Виробничі плани")
@Feature("Виконання плану по групуючій локації")
public class GroupingPlanExecutionUiTest extends BaseUITest {
    private GroupingPlanExecutionFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareGroups() {
        data = new GroupingPlanExecutionFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(ADMIN), sessionCookieDomain());
        injectWorkspaceView(ADMIN, data.production.getId());
    }

    @AfterMethod(alwaysRun = true)
    public void verifyNavigationDidNotMutateLocations() {
        if (data != null && data.control != null) data.assertUnchanged();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupGroups() {
        if (data != null) data.cleanup();
    }

    @Test(groups = "plan-execution-electronics") @TestCaseId("TC-PLAN-GROUP-UI-001")
    @Description("Реально вибрати динамічний аналог Електроніки: батьківська локація без власних features, з дочірньою виробничою локацією. Вкладка має бути видимою; клієнт надсилає поточний month/year і categoryIds у POST statistics/execution групи.")
    public void electronicsGroupShowsExecution() {
        openShell();
        expectGroup(data.electronics, "TC-PLAN-GROUP-UI-001");
    }

    @Test(groups = "plan-execution-nonmetals") @TestCaseId("TC-PLAN-GROUP-UI-002")
    public void nonmetalsGroupShowsExecution() {
        openShell();
        expectGroup(data.nonmetals, "TC-PLAN-GROUP-UI-002");
    }

    @Test(groups = "plan-execution-electronics") @TestCaseId("TC-PLAN-GROUP-UI-003")
    public void deployedElectronicsShowsExecution() {
        var location = data.namedGroup("Електроніка");
        openShell();
        // The named business parent currently has no capability flags; its name is the requirement.
        expectExecution(location, "TC-PLAN-GROUP-UI-003");
    }

    @Test(groups = "plan-execution-nonmetals") @TestCaseId("TC-PLAN-GROUP-UI-004")
    public void deployedNonmetalsShowsExecution() {
        var location = data.namedGroup("Неметали");
        openShell();
        expectExecution(location, "TC-PLAN-GROUP-UI-004");
    }

    @Test(groups = "plan-execution-electronics") @TestCaseId("TC-PLAN-GROUP-UI-005")
    public void switchingProductionAndGroupsKeepsNavigation() {
        openShell();
        expectExecution(data.production, "TC-PLAN-GROUP-UI-005 — виробнича до груп");
        expectGroup(data.electronics, "TC-PLAN-GROUP-UI-005 — Електроніка");
        expectExecution(data.production, "TC-PLAN-GROUP-UI-005 — виробнича після груп");
    }

    @Test(groups = "plan-execution-electronics") @TestCaseId("TC-PLAN-GROUP-UI-006")
    public void nonProducingControlHidesExecution() {
        openShell();
        var view = new GroupingPlanExecutionPage(page).selectAndOpenPlans(data.control);
        view.attachScreenshot("TC-PLAN-GROUP-UI-006 — контроль без виробництва й групи");
        assertThat(view.executionTab()).hasCount(0);
    }

    @Step("Відкрити shell на глобальних планах із власною початковою локацією")
    private void openShell() {
        page.navigate(ConfigProvider.getBaseUrl() + "/global-plans");
    }

    private void expectGroup(StorageResponse location, String evidence) {
        org.assertj.core.api.Assertions.assertThat(location.getFeatures())
                .isEmpty();
        expectExecution(location, evidence);
    }

    @Step("Перевірити доступність виконання плану для {location.name}")
    private void expectExecution(StorageResponse location, String evidence) {
        var view = new GroupingPlanExecutionPage(page).selectAndOpenPlans(location);
        view.attachScreenshot(evidence + " — вибраний workspace та вкладки");
        assertThat(view.executionTab()).isVisible();
        var response = view.openExecution(location);
        Allure.addAttachment(evidence + " — execution response", response.status() + " " + response.url());
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        assertThat(page).hasURL(ConfigProvider.getBaseUrl() + "/plan-execution");
        view.attachScreenshot(evidence + " — виконання плану вибраної локації");
    }
}
