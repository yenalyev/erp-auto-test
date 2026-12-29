package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.MilUnitType;
import com.erp.enums.UserRole;
import com.erp.fixtures.CrewRegionFixture;
import com.erp.fixtures.CrewRegionFixture.CrewRegionScenario;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.FlyPointsPage;
import com.erp.tests.functional.storage.StorageRegionsAllureDescriptions;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI: «Керівник локації» + «Екіпажі: перегляд» — sidebar та залишки екіпажів батальйону.
 */
@Slf4j
@Epic("Inventory")
@Feature("Crew battalion stocks")
@Story("Crew-Read analytics UI")
public class CrewBattalionStocksUiTest extends BaseUITest {

    private static final String RESOURCE_PREFIX = "ui-crew-rbac-";
    private static final String SCENARIO_PREFIX = "ui-crew-rbac-";
    private static final double ISSUE_AMOUNT = 7.0;

    private StorageFixture storageFixture;
    private StorageRegionFixture regionFixture;
    private CrewRegionFixture crewFixture;
    private ResourceFixture resourceFixture;
    private RelocationFixture relocationFixture;
    private UserFixture userFixture;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        crewFixture = new CrewRegionFixture(testContext, apiExecutor, storageFixture, regionFixture, MilUnitType.BATALION);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        userFixture = new UserFixture(testContext, apiExecutor);

        resourceFixture.fetchSharedUnit(3);
        resourceFixture.fetchSharedResourceCategory();
        relocationFixture.prepareContext();
        userFixture.ensureCrewBattalionUser(getPlaywrightSessionProvider(), UserRole.CREW_READ);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupScenario() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupClassArtifacts() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @Test
    @TestCaseId("TC-UI-CREW-RBAC-001")
    @Description("Роль Crew-Read бачить екіпаж батальйону та залишок підготовленого ресурсу в його картці.")
    @Severity(SeverityLevel.CRITICAL)
    public void crewReadUserSeesBattalionStocksInAnalytics() {
        long memberStorageId = ConfigProvider.getUnitStorageId();
        CrewRegionScenario scenario = crewFixture.prepareSingleCrewScenarioUnder(
                SCENARIO_PREFIX, memberStorageId, ConfigProvider.getPrimaryTestLocationId(), memberStorageId);

        ResourceResponse resource = resourceFixture.createUniqueResource(RESOURCE_PREFIX);
        relocationFixture.ensureStock(scenario.memberStorageId(), resource.getId(), 50.0);
        relocationFixture.seedCrewStock(
                UserRole.PRIMARY_LOCATION_OWNER,
                scenario.memberStorageId(),
                scenario.crew().getId(),
                resource.getId(),
                ISSUE_AMOUNT);

        authService.invalidateSession(
                UserRole.CREW_READ.getUsername(), UserRole.CREW_READ.getPassword());
        apiExecutor.clearSessionCache();
        injectSessionCookies(cachedSessionCookies(UserRole.CREW_READ), sessionCookieDomain());
        injectWorkspaceView(UserRole.CREW_READ, memberStorageId);

        long id = scenario.crew().getId();
        var inventory = new com.erp.fixtures.InventoryFixture(testContext, apiExecutor);
        var item = inventory.findItemIncludingZero(id, resource.getId(), UserRole.ADMIN);
        assertThat(item).as("Seeded crew inventory before UI navigation").isNotNull();
        assertThat(item.getAmount()).as("Quantity after FINISHED").isEqualTo(ISSUE_AMOUNT);
        var reader = apiExecutor.execute(com.erp.api.endpoints.ApiEndpointDefinition.STORAGE_INVENTORY_GET,
                UserRole.CREW_READ, String.valueOf(id));
        io.qameta.allure.Allure.addAttachment("Crew reader inventory control",
                "status=" + reader.statusCode() + ", resource=" + resource.getId()
                        + ", present=" + reader.asString().contains(resource.getName().trim()));
        var list = new FlyPointsPage(page).open().openUnassignedCrews();
        list.expectCrewCard(id, true);
        assertThat(list.crewCardText(id)).contains(scenario.crew().getName());
        java.util.function.Consumer<com.microsoft.playwright.Response> audit = response -> {
            String url = response.url();
            if (url.contains("/api/") && (url.contains("inventory") || url.contains("stocks"))) {
                io.qameta.allure.Allure.addAttachment("Crew UI inventory request",
                        response.status() + " " + url.split("[?]")[0]);
            }
        };
        page.onResponse(audit);
        try {
            var stocks = list.openCrewStocks(id);
            stocks.searchExactStock(resource.getName().trim(), ISSUE_AMOUNT);
            stocks.attachScreenshot("TC-UI-CREW-RBAC-001 — залишки екіпажу");
        } finally {
            page.offResponse(audit);
        }
    }
}
