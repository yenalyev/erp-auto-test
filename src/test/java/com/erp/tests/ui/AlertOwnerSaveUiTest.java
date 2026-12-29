package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.AlertFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageAlertResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.StorageAlertsPage;
import com.erp.pages.UnitManagementPage;
import com.erp.test_context.ContextKey;
import com.microsoft.playwright.Response;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-ALERT")
public class AlertOwnerSaveUiTest extends BaseUITest {

    private AlertFixture alerts;
    private StorageFixture storages;
    private UserFixture users;
    private UserFixture.BusinessActor owner;
    private StorageResponse storage;
    private ResourceResponse resource;
    private StorageAlertResponse initialAlert;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void setupOwnerAndStorage() {
        alerts = new AlertFixture(testContext, apiExecutor);
        storages = new StorageFixture(testContext, apiExecutor);
        users = new UserFixture(testContext, apiExecutor);

        ResourceFixture resources = new ResourceFixture(testContext, apiExecutor);
        resources.prepareContext();
        List<ResourceResponse> available = testContext.get(ContextKey.SHARED_AVAILABLE_RESOURCES);
        resource = available.getFirst();

        storage = storages.createUniqueStorage("alrt-ui-owner-");
        initialAlert = alerts.createOrUpdateStockAlert(UserRole.ADMIN, storage.getId(), resource.getId(), 1.0);
        owner = users.createBusinessActor(
                getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER, List.of(storage));
    }

    @AfterClass(alwaysRun = true)
    public void cleanupOwnerAndStorage() {
        try {
            if (alerts != null && storage != null) {
                alerts.deleteAlertForStorage(storage.getId(), UserRole.ADMIN);
            }
        } finally {
            if (users != null) {
                users.deactivateTrackedUsers();
            }
            if (storages != null) {
                storages.deactivateTrackedStorages(UserRole.ADMIN);
            }
        }
    }

    @Test
    @TestCaseId("TC-UI-ALERT-004")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Керівник створеної локації змінює поріг з 1 до 2 на /alerts/{id} і зберігає його для цієї локації.")
    public void locationOwnerCanSaveStockAlertFromPage() {
        injectSessionCookies(
                authService.getSessionForUser(owner.username(), owner.password()),
                sessionCookieDomain());
        injectWorkspaceView(owner.username(), storage.getId());

        new UnitManagementPage(page).openWithStorageIdQuery(storage.getId(), false);
        String stockUrl = page.url();
        StorageAlertsPage alertsPage = new StorageAlertsPage(page).open(storage.getId());
        String resourceName = resource.getName().trim();
        assertThat(alertsPage.isOnAlertsPath(storage.getId())).isTrue();
        assertThat(alertsPage.showsResource(resourceName)).isTrue();
        assertThat(alertsPage.headingText()).isEqualTo("Сповіщення по залишках");
        assertThat(alertsPage.locationName()).isEqualTo(storage.getName());

        Response save = alertsPage.setThreshold(resourceName, 2.0).saveRaw();
        assertThat(save.status())
                .as("Save alert from owner UI, %s %s", save.request().method(), save.url())
                .isBetween(200, 299);
        assertThat(save.request().method()).isEqualTo("PUT");
        assertThat(URI.create(save.url()).getPath()).endsWith("/api/v1/alerts/" + initialAlert.getId());
        JsonPath payload = JsonPath.from(save.request().postData());
        assertThat(payload.getLong("storageId")).isEqualTo(storage.getId());
        assertThat(payload.getList("resourceAlerts")).hasSize(1);
        assertThat(payload.getLong("resourceAlerts[0].resourceId")).isEqualTo(resource.getId());
        assertThat(payload.getDouble("resourceAlerts[0].value")).isEqualTo(2.0);
        page.waitForURL(stockUrl);
        assertThat(page.getByText("Не вдалося зберегти сповіщення").count()).isZero();

        StorageAlertResponse saved = alerts.getByStorageId(storage.getId(), UserRole.ADMIN);
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isEqualTo(initialAlert.getId());
        assertThat(saved.getStorage().getId()).isEqualTo(storage.getId());
        assertThat(saved.getResourceAlerts()).singleElement().satisfies(row -> {
            assertThat(row.getResource().getId()).isEqualTo(resource.getId());
            assertThat(row.getValue()).isEqualByComparingTo("2");
        });
        alertsPage.open(storage.getId());
        assertThat(alertsPage.showsThreshold(resourceName, 2.0)).isTrue();
        alertsPage.attachScreenshot("TC-UI-ALERT-004 — saved by location owner");
    }
}
