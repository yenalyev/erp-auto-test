package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.BatchInspectorAccessFixture;
import com.erp.fixtures.UserFixture;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.BatchInspectorPage;
import com.erp.pages.AccessForbiddenPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-WMS-012 — доступ Відділу якості та Бухгалтерії")
public class BatchInspectorAccessTest extends BaseUITest {
    private BatchInspectorAccessFixture data;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new BatchInspectorAccessFixture(testContext, apiExecutor);
        data.prepare(getPlaywrightSessionProvider());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupAccessScenario() {
        if (data != null) data.cleanup();
    }

    @DataProvider
    public Object[][] readers() {
        return new Object[][]{{BusinessRole.QUALITY_DEPARTMENT}, {BusinessRole.ACCOUNTANT}};
    }

    @Test(priority = 10, dataProvider = "readers")
    @TestCaseId("TC-WMS-012-015")
    @Severity(SeverityLevel.CRITICAL)
    @Description("GET inspect?name як у UI: реальні системні ролі; повний контракт і дві локації дорівнюють Admin. Accountant призначений лише на origin.")
    public void businessRolesReadFullRouteAcrossLocations(BusinessRole role) {
        Allure.step("Прив'язати ізольованого бізнес-користувача " + role, () -> data.bind(data.actor(role)));
        data.assertFullRead(UserRole.DYNAMIC_GLOBAL_ACTOR);
        assertThat(data.inventory.inspectBatch("UNKNOWN-" + data.batchName, UserRole.DYNAMIC_GLOBAL_ACTOR)).isEmpty();
    }

    @Test(priority = 20, dataProvider = "readers")
    @TestCaseId("TC-WMS-012-016")
    @Severity(SeverityLevel.CRITICAL)
    public void businessRolesNavigateSearchAndReload(BusinessRole role) {
        login(data.actor(role));
        BatchInspectorPage inspector = new BatchInspectorPage(page).open();
        Allure.step("Перейти через групу Виробництво до Інспектора", inspector::openFromNavigation);
        inspector.search(data.batchName);
        assertVisibleRoute(inspector, "TC-WMS-012-016 — " + role + " search");
        inspector.search("UNKNOWN-" + data.batchName);
        assertThat(inspector.isNotFoundVisible("UNKNOWN-" + data.batchName)).isTrue();
        assertThat(inspector.hasInspection(data.batchName)).isFalse();
        Allure.step("Відкрити direct URL та перезавантажити", () -> {
            page.navigate(deepLink());
            waitForBatch();
            page.reload();
            waitForBatch();
        });
        assertVisibleRoute(inspector, "TC-WMS-012-016 — " + role + " direct URL reload");
    }

    @Test(priority = 30)
    @TestCaseId("TC-WMS-012-018")
    public void adminRetainsNavigationAndFullRoute() {
        browserContext.clearCookies();
        injectSessionCookies(getPlaywrightSessionProvider().getSession(UserRole.ADMIN.getUsername(),
                UserRole.ADMIN.getPassword()), sessionCookieDomain());
        injectAllLocationsView(UserRole.ADMIN);
        var inspector = new BatchInspectorPage(page).open().search(data.batchName);
        assertThat(new AppSidebarPage(page).waitForSidebarLoaded().isPageTabVisible(BatchInspectorPage.NAV_LABEL)).isTrue();
        assertVisibleRoute(inspector, "TC-WMS-012-018 — Admin regression");
        data.assertFullRead(UserRole.ADMIN);
    }

    @Test(priority = 40)
    @TestCaseId("TC-WMS-012-007")
    @Description("Звичайний власник локації та анонімний клієнт не отримують дані; дозволені бізнес-ролі перевіряються TC-WMS-012-015.")
    public void ownerAndAnonymousCannotReadBatch() {
        data.bind(data.owner);
        var ownerResponse = data.inventory.inspectBatchRaw(data.batchName, UserRole.DYNAMIC_GLOBAL_ACTOR);
        assertThat(ownerResponse.statusCode()).isEqualTo(403);
        assertThat(ownerResponse.asString()).doesNotContain(data.batchName, data.resource.getName());
        var anonymous = data.inventory.inspectBatchRaw(data.batchName, UserRole.ANONYMOUS);
        assertThat(anonymous.statusCode()).isEqualTo(401);
        assertThat(anonymous.asString()).doesNotContain(data.batchName);
    }

    @Test(priority = 50)
    @TestCaseId("TC-WMS-012-013")
    public void ownerCannotNavigateOrOpenDirectUrl() {
        login(data.owner);
        page.navigate(ConfigProvider.getBaseUrl() + "/inventory");
        var sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        assertThat(sidebar.isNavItemVisible(BatchInspectorPage.NAV_LABEL)).isFalse();
        assertThat(sidebar.isPageTabVisible(BatchInspectorPage.NAV_LABEL)).isFalse();
        page.navigate(deepLink());
        page.waitForCondition(() -> !page.url().contains(BatchInspectorPage.PATH)
                || new AccessForbiddenPage(page).isForbiddenMessageVisible());
        attachScreenshot("TC-WMS-012-013 — location owner denied");
        assertThat(new BatchInspectorPage(page).hasInspection(data.batchName)).isFalse();
    }

    @Test(priority = 60, dataProvider = "readers")
    @TestCaseId("TC-WMS-012-017")
    @Description("Відкликати призначення ролі, виконати повторний GET у вже виданій сесії, перевірити 403 без даних. Ролі відкликаються лише у власних тестових користувачів.")
    public void revokedRoleLosesAccess(BusinessRole role) {
        var actor = data.actor(role);
        data.bind(actor);
        data.assertFullRead(UserRole.DYNAMIC_GLOBAL_ACTOR);
        Allure.step("Відкликати роль " + role, () -> data.access.revokeAll(actor.userId()));
        var denied = data.inventory.inspectBatchRaw(data.batchName, UserRole.DYNAMIC_GLOBAL_ACTOR);
        assertThat(denied.statusCode()).isEqualTo(403);
        assertThat(denied.asString()).doesNotContain(data.batchName);
    }

    private void login(UserFixture.BusinessActor actor) {
        browserContext.clearCookies();
        injectSessionCookies(getPlaywrightSessionProvider().getSession(actor.username(), actor.password()), sessionCookieDomain());
        injectWorkspaceView(actor.username(), actor.storageIds().isEmpty() ? "all" : data.origin.getId());
    }

    private String deepLink() {
        return ConfigProvider.getBaseUrl() + BatchInspectorPage.PATH + "?name="
                + URLEncoder.encode(data.batchName, StandardCharsets.UTF_8);
    }

    private void waitForBatch() {
        page.getByRole(AriaRole.HEADING, new com.microsoft.playwright.Page.GetByRoleOptions()
                .setName(data.batchName).setExact(true)).waitFor();
    }

    private void assertVisibleRoute(BatchInspectorPage inspector, String screenshot) {
        inspector.attachScreenshot(screenshot);
        assertThat(inspector.hasInspection(data.batchName)).isTrue();
        assertThat(inspector.definitionValue(data.batchName, "Продукт")).contains(data.resource.getName());
        assertThat(inspector.sectionRows(data.batchName, "Залишок зараз")).hasSize(2)
                .anySatisfy(row -> assertThat(row).contains(data.origin.getName(), "7"))
                .anySatisfy(row -> assertThat(row).contains(data.destination.getName(), "4"));
        assertThat(inspector.sectionRows(data.batchName, "Рух по складах")).hasSize(2)
                .anySatisfy(row -> assertThat(row).contains(data.origin.getName(), data.destination.getName(), "4"));
    }
}
