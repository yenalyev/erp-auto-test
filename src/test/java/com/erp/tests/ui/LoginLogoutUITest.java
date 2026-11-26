package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.StorageResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.LoginPage;
import com.erp.pages.ProductionPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI authentication for the configured administrator and the owner of a test production location.
 *
 * TC-UI-003 — login as admin
 * TC-UI-004 — login as the test location owner
 * TC-UI-005 — logout as admin
 * TC-UI-006 — logout as the test location owner
 */
@Slf4j
@Epic("Authentication & Authorization")
@Feature("Login / Logout UI")
public class LoginLogoutUITest extends BaseUITest {

    private static final String POST_LOGIN_PATH = "/production";
    private static final String LOCATION_OWNER_LABEL = "Керівник створеної локації";

    private StorageFixture storages;
    private UserFixture users;
    private UserFixture.BusinessActor locationOwner;

    /** Each test must start unauthenticated — context is shared at class level. */
    @BeforeMethod(alwaysRun = true)
    @Override
    public void testSetup() {
        browserContext.clearCookies();
        super.testSetup();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupLocationOwner() {
        if (users != null) users.deactivateTrackedUsers();
        if (storages != null) storages.deactivateTrackedStorages(UserRole.ADMIN);
    }

    @Test(priority = 1)
    @TestCaseId("TC-UI-003")
    @Story("Login UI — admin")
    @Severity(SeverityLevel.BLOCKER)
    @Description("ADMIN: відкрити форму логіну, увійти та дочекатися редиректу на /production з username у sidebar.")
    public void testLoginAsAdmin() {
        performLogin(UserRole.ADMIN.name(), UserRole.ADMIN.getUsername(), UserRole.ADMIN.getPassword());
    }

    @Test(priority = 2)
    @TestCaseId("TC-UI-004")
    @Story("Login UI — test location owner")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Створити керівника виробничої локації. Увійти через форму логіну й перевірити відкриття журналу /production.")
    public void testLoginAsLocationOwner() {
        UserFixture.BusinessActor actor = locationOwner();
        performLogin(LOCATION_OWNER_LABEL, actor.username(), actor.password());
    }

    @Test(priority = 3)
    @TestCaseId("TC-UI-005")
    @Story("Logout UI — admin")
    @Severity(SeverityLevel.BLOCKER)
    @Description("ADMIN: увійти, натиснути «Вийти» у sidebar та перевірити повернення на форму логіну.")
    public void testLogoutAsAdmin() {
        performLogout(UserRole.ADMIN.name(), UserRole.ADMIN.getUsername(), UserRole.ADMIN.getPassword());
    }

    @Test(priority = 4)
    @TestCaseId("TC-UI-006")
    @Story("Logout UI — test location owner")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Увійти як керівник створеної виробничої локації. Натиснути «Вийти» й перевірити повернення на форму логіну.")
    public void testLogoutAsLocationOwner() {
        UserFixture.BusinessActor actor = locationOwner();
        performLogout(LOCATION_OWNER_LABEL, actor.username(), actor.password());
    }

    private UserFixture.BusinessActor locationOwner() {
        if (locationOwner == null) {
            storages = new StorageFixture(testContext, apiExecutor);
            users = new UserFixture(testContext, apiExecutor);
            StorageResponse root = storages.createRootStorage("ui-login-root");
            StorageResponse production = storages.createProductionStorage(root.getId(), "ui-login-production");
            locationOwner = users.createBusinessActor(getPlaywrightSessionProvider(),
                    BusinessRole.BUSINESS_UNIT_OWNER, List.of(production));
        }
        return locationOwner;
    }

    private void performLogin(String role, String username, String password) {
        String frontendUrl = ConfigProvider.getBaseUrl();
        String backendUrl = ConfigProvider.getBackendUrl();

        log.info("Login test — role={}, user={}", role, username);

        LoginPage loginPage = new LoginPage(page);
        loginPage.open(backendUrl, frontendUrl + POST_LOGIN_PATH);

        assertThat(loginPage.isLoginFormVisible())
                .as("Keycloak login form should be visible")
                .isTrue();

        loginPage.attachScreenshot("Login form — " + role);

        String landingUrl = loginPage.login(username, password, POST_LOGIN_PATH);

        assertThat(landingUrl)
                .as("After login the browser should land on the production journal")
                .contains(POST_LOGIN_PATH);

        ProductionPage productionPage = new ProductionPage(page);
        productionPage.waitForLoaded();

        assertThat(productionPage.isLoaded())
                .as("Production journal page should be rendered after login")
                .isTrue();

        productionPage.attachScreenshot("Production page after login — " + role);

        Allure.parameter("Role", role);
        Allure.parameter("User", username);
        Allure.parameter("Landing URL", landingUrl);
        log.info("Login PASSED — role={}, url={}", role, landingUrl);
    }

    private void performLogout(String role, String username, String password) {
        String frontendUrl = ConfigProvider.getBaseUrl();
        String backendUrl = ConfigProvider.getBackendUrl();

        log.info("Logout test — role={}, user={}", role, username);

        LoginPage loginPage = new LoginPage(page);
        loginPage.open(backendUrl, frontendUrl + POST_LOGIN_PATH);

        assertThat(loginPage.isLoginFormVisible())
                .as("Keycloak login form should be visible before logout test login")
                .isTrue();

        loginPage.login(username, password, POST_LOGIN_PATH);

        ProductionPage productionPage = new ProductionPage(page);
        productionPage.waitForLoaded();

        assertThat(productionPage.isLoaded())
                .as("Production journal page should be rendered before logout")
                .isTrue();

        AppSidebarPage sidebar = new AppSidebarPage(page);
        assertThat(sidebar.isUserMenuVisible())
                .as("Sidebar user menu should be visible before logout (role=%s)", role)
                .isTrue();

        sidebar.openUserMenu().logout().waitForLoggedOut();

        sidebar.attachScreenshot("After logout — " + role);

        String currentUrl = loginPage.currentUrl();
        assertThat(currentUrl.contains("/realms/") || currentUrl.contains("/login"))
                .as("After logout the browser should be on Keycloak or login URL, got: %s", currentUrl)
                .isTrue();

        if (loginPage.isLoginFormVisible()) {
            loginPage.attachScreenshot("Login form after logout — " + role);
        }

        Allure.parameter("Role", role);
        Allure.parameter("User", username);
        Allure.parameter("URL after logout", currentUrl);
        log.info("Logout PASSED — role={}, url={}", role, currentUrl);
    }
}
