package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.MilUnitType;
import com.erp.enums.UserRole;
import com.erp.fixtures.CrewRegionFixture;
import com.erp.fixtures.CrewRegionFixture.CrewRegionScenario;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageRegionResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.FlyPointsPage;
import com.erp.pages.InventoryEditPage;
import com.erp.pages.UnitManagementPage;
import com.erp.tests.functional.storage.StorageRegionsAllureDescriptions;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

/**
 * UI: інвентаризація CREW / FLY_POINT через картки сторінки /fly-points.
 */
@Slf4j
@Epic("Inventory")
@Feature("Crew / Fly Point Inventory UI")
@Story("Inventory on crew and fly point cards")
public class CrewFlyPointInventoryUiTest extends BaseUITest {

    private static final String RESOURCE_PREFIX = "ui-cfp-inv-";
    private static final double ISSUE_AMOUNT = 10.0;
    private static final double TARGET_AMOUNT = 14.0;

    private StorageFixture storageFixture;
    private StorageRegionFixture regionFixture;
    private CrewRegionFixture crewFixture;
    private RelocationFixture relocationFixture;
    private ResourceFixture resourceFixture;
    private InventoryFixture inventoryFixture;

    private Long sessionStorageId;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        crewFixture = new CrewRegionFixture(testContext, apiExecutor, storageFixture, regionFixture, MilUnitType.BATALION);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);

        storageFixture.prepareContext();
        resourceFixture.fetchSharedUnit(3);
        resourceFixture.fetchSharedResourceCategory();
        relocationFixture.prepareContext();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupSession() {
        if (sessionStorageId != null) {
            try {
                inventoryFixture.ensureClosed(sessionStorageId);
            } catch (Exception e) {
                log.warn("Session cleanup failed: {}", e.getMessage());
            }
            sessionStorageId = null;
        }
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupClass() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @Test(priority = 10)
    @TestCaseId({
            "TC-UI-CREW-015",
            "TC-UI-CREW-004"
    })
    @Description("Проведення інвентаризації з картки неприв’язаного екіпажу")
    @Severity(SeverityLevel.CRITICAL)
    public void crewAnalyticsOpensUnattachedCrewInventoryAndConduct() {
        CrewRegionScenario scenario = crewFixture.prepareSingleCrewScenario("ui-cfp-u-");
        ResourceResponse resource = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "u-");
        long crewId = scenario.crew().getId();
        String resourceName = normalizeName(resource.getName());

        relocationFixture.ensureStock(scenario.memberStorageId(), resource.getId(), 100.0);
        relocationFixture.seedCrewStock(
                UserRole.PRIMARY_LOCATION_OWNER,
                scenario.memberStorageId(),
                crewId,
                resource.getId(),
                ISSUE_AMOUNT);

        inventoryFixture.ensureClosed(crewId);
        inventoryFixture.openSession(crewId);
        sessionStorageId = crewId;

        injectRoleSession(UserRole.ADMIN, scenario.unit().getId());

        UnitManagementPage stock = new FlyPointsPage(page).open()
                .openUnassignedCrews()
                .openCrewStocks(crewId)
                .waitForConductButtonEnabled();
        assertThat(stock.isConductInventoryButtonEnabled()).isTrue();
        stock.clickConductInventory();

        InventoryEditPage edit = new InventoryEditPage(page).waitForLoaded();
        edit.updateAmountForResource(resourceName, String.valueOf((int) TARGET_AMOUNT));
        edit.saveChanges();

        assertThat(inventoryFixture.getResourceStock(crewId, resource.getId(), UserRole.ADMIN))
                .isCloseTo(TARGET_AMOUNT, within(0.01));
    }

    @Test(priority = 20)
    @TestCaseId("TC-UI-CREW-016")
    @Description("Залишки прив’язаного екіпажу відкриваються з картки точки")
    @Severity(SeverityLevel.CRITICAL)
    public void attachedCrewRowLinksToFlyPointDashboardNotCrewInventory() {
        CrewRegionScenario scenario = crewFixture.prepareAttachedCrewScenario("ui-cfp-a-");
        ResourceResponse resource = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "a-");
        long crewId = scenario.crew().getId();
        long flyPointId = scenario.flyPoint().getId();
        String resourceName = normalizeName(resource.getName());

        relocationFixture.ensureStock(scenario.memberStorageId(), resource.getId(), 100.0);
        relocationFixture.seedCrewStock(
                UserRole.PRIMARY_LOCATION_OWNER,
                scenario.memberStorageId(),
                crewId,
                resource.getId(),
                ISSUE_AMOUNT);

        injectRoleSession(UserRole.ADMIN, scenario.unit().getId());

        FlyPointsPage points = new FlyPointsPage(page).open();
        assertThat(points.pointCardText(flyPointId)).contains("Екіпажів: 1");
        points.openPoint(flyPointId);
        new UnitManagementPage(page).waitForResourceInTable(resourceName);
        points.open().openUnassignedCrews().expectCrewCard(crewId, false);
    }

    @Test(priority = 30)
    @TestCaseId("TC-UI-CREW-017")
    @Description("Проведення інвентаризації з картки точки вильоту")
    @Severity(SeverityLevel.CRITICAL)
    public void flyPointDashboardOpensInventoryAndConduct() {
        CrewRegionScenario scenario = crewFixture.prepareFlyPointScenario("ui-cfp-fp-");
        ResourceResponse resource = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "fp-");
        long flyPointId = scenario.flyPoint().getId();
        String resourceName = normalizeName(resource.getName());

        relocationFixture.ensureStock(scenario.memberStorageId(), resource.getId(), 100.0);
        relocationFixture.seedCrewStock(
                UserRole.PRIMARY_LOCATION_OWNER,
                scenario.memberStorageId(),
                flyPointId,
                resource.getId(),
                ISSUE_AMOUNT);

        inventoryFixture.ensureClosed(flyPointId);
        inventoryFixture.openSession(flyPointId);
        sessionStorageId = flyPointId;

        injectRoleSession(UserRole.ADMIN, scenario.unit().getId());

        new FlyPointsPage(page).openViaSidebar().openPoint(flyPointId);
        UnitManagementPage stock = new UnitManagementPage(page).waitForInventoryTableSettled()
                .waitForSessionOpenState(true)
                .waitForConductButtonEnabled();
        stock.clickConductInventory();

        InventoryEditPage edit = new InventoryEditPage(page).waitForLoaded();
        edit.updateAmountForResource(resourceName, String.valueOf((int) TARGET_AMOUNT));
        edit.saveChanges();

        assertThat(inventoryFixture.getResourceStock(flyPointId, resource.getId(), UserRole.ADMIN))
                .isCloseTo(TARGET_AMOUNT, within(0.01));
    }

    @Test(priority = 40)
    @TestCaseId("TC-UI-CREW-018")
    @Description("Розмежування залишків точки і неприв’язаних екіпажів за parentStorageId")
    @Severity(SeverityLevel.NORMAL)
    public void includeFlyPointStocksCheckboxTogglesAttachedRows() {
        CrewRegionScenario scenario = crewFixture.prepareAttachedCrewScenario("ui-cfp-cb-");
        ResourceResponse resource = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "cb-");
        long crewId = scenario.crew().getId();
        long flyPointId = scenario.flyPoint().getId();
        String resourceName = normalizeName(resource.getName());

        relocationFixture.ensureStock(scenario.memberStorageId(), resource.getId(), 100.0);
        relocationFixture.seedCrewStock(
                UserRole.PRIMARY_LOCATION_OWNER,
                scenario.memberStorageId(),
                crewId,
                resource.getId(),
                ISSUE_AMOUNT);

        injectRoleSession(UserRole.ADMIN, scenario.unit().getId());

        StorageResponse unassigned = storageFixture.createCrewStorage(scenario.unit().getId(), "ui-cfp-free-");
        FlyPointsPage points = new FlyPointsPage(page).open().openUnassignedCrews();
        points.expectCrewCard(unassigned.getId(), true);
        points.expectCrewCard(crewId, false);
        points.open();
        var response = page.waitForResponse(r -> "GET".equals(r.request().method())
                        && r.url().contains("/api/v1/storages/inventory?")
                        && r.url().matches(".*[?&]parentStorageId=" + flyPointId + "(&.*)?"),
                () -> points.openPoint(flyPointId));
        assertThat(response.status()).isEqualTo(200);
        new UnitManagementPage(page).waitForResourceInTable(resourceName);
    }

    @Test(priority = 45)
    @TestCaseId("TC-UI-CREW-025")
    @Description("Фільтр активних, неактивних і всіх екіпажів на сторінці точок вильоту")
    @Severity(SeverityLevel.CRITICAL)
    public void archivedCrewHiddenFromDefaultStocksTab() {
        CrewRegionScenario scenario = crewFixture.prepareSingleCrewScenario("ui-cfp-arch-");
        StorageResponse archivedCrew = storageFixture.createCrewStorage(
                scenario.unit().getId(), "ui-cfp-arch-crew-");
        ResourceResponse resource = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "arch-");

        relocationFixture.ensureStock(scenario.memberStorageId(), resource.getId(), 100.0);
        relocationFixture.seedCrewStock(
                UserRole.PRIMARY_LOCATION_OWNER,
                scenario.memberStorageId(),
                scenario.crew().getId(),
                resource.getId(),
                ISSUE_AMOUNT);
        relocationFixture.seedCrewStock(
                UserRole.PRIMARY_LOCATION_OWNER,
                scenario.memberStorageId(),
                archivedCrew.getId(),
                resource.getId(),
                ISSUE_AMOUNT);

        inventoryFixture.clearStock(archivedCrew.getId());
        assertThat(storageFixture.deactivate(UserRole.ADMIN, archivedCrew.getId()).statusCode())
                .as("архівація CREW для UI-фільтра")
                .isBetween(200, 299);

        injectRoleSession(UserRole.ADMIN, scenario.unit().getId());

        FlyPointsPage crews = new FlyPointsPage(page).open().openUnassignedCrews();
        crews.expectCrewCard(scenario.crew().getId(), true);
        crews.expectCrewCard(archivedCrew.getId(), false);
        crews.selectStatus("Неактивні");
        crews.expectCrewCard(archivedCrew.getId(), true);
        crews.expectCrewCard(scenario.crew().getId(), false);
        crews.selectStatus("Усі");
        crews.expectCrewCard(scenario.crew().getId(), true);
        crews.expectCrewCard(archivedCrew.getId(), true);
    }

    @Test(priority = 50)
    @TestCaseId("TC-UI-STR-RES-013")
    @Description(StorageRegionsAllureDescriptions.TC_UI_STR_RES_013)
    @Severity(SeverityLevel.CRITICAL)
    public void flyPointInventoryAutocompleteUsesUnitAncestorScope() {
        ResourceResponse visible = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "vis-");
        ResourceResponse hidden = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "hid-");
        String visibleName = normalizeName(visible.getName());
        String hiddenName = normalizeName(hidden.getName());

        StorageResponse parentUnit = storageFixture.resolveParentUnit();
        StorageResponse unit = storageFixture.createStorage(
                StorageDataFactory.restrictedStorage(parentUnit.getId(), "ui-fp-res-unit-").build());
        StorageRegionResponse region = regionFixture.createRegion(
                unit, StorageAccessMode.RESOURCES, "ui-fp-res-reg-");
        regionFixture.addRegionMembers(region.getId(), unit.getId());
        regionFixture.addRegionResources(region.getId(), visible.getId());

        StorageResponse flyPoint = storageFixture.createStorage(
                StorageDataFactory.flyPointStorage(unit.getId(), "ui-fp-res-fp-")
                        .accessMode(StorageAccessMode.REGIONS)
                        .build());
        long flyPointId = flyPoint.getId();

        inventoryFixture.ensureClosed(flyPointId);
        inventoryFixture.openSession(flyPointId);
        sessionStorageId = flyPointId;

        injectRoleSession(UserRole.ADMIN, ConfigProvider.getPrimaryTestLocationId());

        InventoryEditPage edit = new InventoryEditPage(page).open(flyPointId);
        assertThat(edit.isAddResourceOptionVisible(visibleName)).isTrue();
        edit.closeAddResourceAutocomplete();
        assertThat(edit.isAddResourceOptionVisible(hiddenName)).isFalse();
        edit.closeAddResourceAutocomplete();
    }

    @Test(priority = 60)
    @TestCaseId("TC-UI-FLY-INV-002")
    @Description(StorageRegionsAllureDescriptions.TC_UI_FLY_INV_002)
    @Severity(SeverityLevel.CRITICAL)
    public void adminUsesOpenedInventoryProcessOnFlyPointDeepLink() {
        CrewRegionScenario scenario = crewFixture.prepareFlyPointScenario("ui-fp-tog-");
        long flyPointId = scenario.flyPoint().getId();
        inventoryFixture.ensureClosed(flyPointId);
        inventoryFixture.openSession(flyPointId);
        sessionStorageId = flyPointId;

        injectRoleSession(UserRole.ADMIN, scenario.unit().getId());
        UnitManagementPage stock = new UnitManagementPage(page).openWithStorageIdQuery(flyPointId);
        assertThat(stock.isConductInventoryButtonEnabled()).isTrue();

        inventoryFixture.closeSession(flyPointId);
        sessionStorageId = null;
        stock.refreshInventoryTable();
        stock.waitForSessionOpenState(false);
        assertThat(stock.isConductInventoryButtonEnabled()).isFalse();
        assertThat(stock.isInventoryRequestButtonVisible()).isTrue();
    }

    @Test(priority = 61)
    @TestCaseId("TC-UI-FLY-INV-004")
    @Description(StorageRegionsAllureDescriptions.TC_UI_FLY_INV_004)
    @Severity(SeverityLevel.CRITICAL)
    public void flyPointConductDisabledWhenSessionClosed() {
        CrewRegionScenario scenario = crewFixture.prepareFlyPointScenario("ui-fp-cls-");
        long flyPointId = scenario.flyPoint().getId();
        inventoryFixture.ensureClosed(flyPointId);

        injectRoleSession(UserRole.ADMIN, scenario.unit().getId());
        UnitManagementPage stock = new UnitManagementPage(page).openWithStorageIdQuery(flyPointId);
        assertThat(stock.isConductInventoryButtonEnabled())
                .as("При closed session Провести disabled")
                .isFalse();
    }

    @Test(priority = 62)
    @TestCaseId("TC-UI-CREW-019")
    @Description(StorageRegionsAllureDescriptions.TC_UI_CREW_019)
    @Severity(SeverityLevel.CRITICAL)
    public void attachedCrewInventoryDeepLinkShowsEmptyOrForwardedStock() {
        CrewRegionScenario scenario = crewFixture.prepareAttachedCrewScenario("ui-att-dl-");
        ResourceResponse resource = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "adl-");
        long crewId = scenario.crew().getId();
        long flyPointId = scenario.flyPoint().getId();

        relocationFixture.ensureStock(scenario.memberStorageId(), resource.getId(), 100.0);
        relocationFixture.seedCrewStock(
                UserRole.PRIMARY_LOCATION_OWNER,
                scenario.memberStorageId(),
                crewId,
                resource.getId(),
                ISSUE_AMOUNT);

        double crewStock = inventoryFixture.getResourceStock(crewId, resource.getId(), UserRole.ADMIN);
        double fpStock = inventoryFixture.getResourceStock(flyPointId, resource.getId(), UserRole.ADMIN);
        assertThat(fpStock).isCloseTo(ISSUE_AMOUNT, within(0.01));

        inventoryFixture.ensureClosed(crewId);
        inventoryFixture.openSession(crewId);
        sessionStorageId = crewId;

        injectRoleSession(UserRole.ADMIN, scenario.unit().getId());
        UnitManagementPage stock = new UnitManagementPage(page).openWithStorageIdQuery(crewId);
        assertThat(page.url()).contains("storageId=" + crewId);
        // UX: after auto-forward crew shelf is empty — table may not list resource
        if (crewStock < 0.01) {
            assertThat(stock.isResourceVisibleInTable(normalizeName(resource.getName())))
                    .as("Attached CREW deep-link: залишок на FP, на CREW порожньо")
                    .isFalse();
        }
    }

    @Test(priority = 63)
    @TestCaseId("TC-UI-CREW-020")
    @Description(StorageRegionsAllureDescriptions.TC_UI_CREW_020)
    @Severity(SeverityLevel.NORMAL)
    public void crewAndFlyPointAbsentFromWorkspacePicker() {
        CrewRegionScenario scenario = crewFixture.prepareAttachedCrewScenario("ui-wks-");
        String crewName = scenario.crew().getName();
        String fpName = scenario.flyPoint().getName();

        injectRoleSession(UserRole.ADMIN, scenario.unit().getId());
        new UnitManagementPage(page).openForStorage(scenario.unit().getId());
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();

        assertThat(sidebar.isWorkspaceOptionVisible(crewName))
                .as("CREW не в sidebar workspace tree")
                .isFalse();
        assertThat(sidebar.isWorkspaceOptionVisible(fpName))
                .as("FLY_POINT не в sidebar workspace tree")
                .isFalse();
    }

    @Test(priority = 64)
    @TestCaseId({
            "TC-UI-CREW-021",
            "TC-UI-CREW-010"
    })
    @Description(StorageRegionsAllureDescriptions.TC_UI_CREW_021)
    @Severity(SeverityLevel.NORMAL)
    public void obsoleteCrewsModeUrlDoesNotCrash() {
        injectRoleSession(UserRole.ADMIN, ConfigProvider.getPrimaryTestLocationId());
        page.navigate(ConfigProvider.getBaseUrl() + "/inventory?mode=crews");
        new UnitManagementPage(page).waitForLoaded();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                page.locator("h1")).hasText("Залишки");
    }

    @Test(priority = 65)
    @TestCaseId("TC-UI-CREW-022")
    @Description(StorageRegionsAllureDescriptions.TC_UI_CREW_022)
    @Severity(SeverityLevel.CRITICAL)
    public void outsiderHasNoInventorySessionToggleOnFlyPointDeepLink() {
        CrewRegionScenario scenario = crewFixture.prepareFlyPointScenario("ui-rbac1-");
        long flyPointId = scenario.flyPoint().getId();
        inventoryFixture.ensureClosed(flyPointId);

        injectRoleSession(UserRole.SECONDARY_LOCATION_OWNER, ConfigProvider.getSecondaryTestLocationId());
        UnitManagementPage stock = new UnitManagementPage(page).openWithStorageIdQuery(flyPointId, false);
        assertThat(stock.isOpenInventoryButtonVisible())
                .as("Керівник іншої тестової локації без права inventory-status не бачить кнопку відкриття")
                .isFalse();
        assertThat(stock.isCloseInventoryButtonVisible()).isFalse();
    }

    @Test(priority = 66)
    @TestCaseId("TC-UI-CREW-023")
    @Description(StorageRegionsAllureDescriptions.TC_UI_CREW_023)
    @Severity(SeverityLevel.CRITICAL)
    public void outsiderHasNoConductOnFlyPointDeepLink() {
        CrewRegionScenario scenario = crewFixture.prepareFlyPointScenario("ui-rbac2-");
        long flyPointId = scenario.flyPoint().getId();
        inventoryFixture.openSession(flyPointId);
        sessionStorageId = flyPointId;

        injectRoleSession(UserRole.SECONDARY_LOCATION_OWNER, ConfigProvider.getSecondaryTestLocationId());
        UnitManagementPage stock = new UnitManagementPage(page).openWithStorageIdQuery(flyPointId, false);
        // Conduct hidden or disabled without inventory update perm
        if (stock.isConductInventoryButtonVisible()) {
            assertThat(stock.isConductInventoryButtonEnabled()).isFalse();
        }
    }

    @Test(priority = 70)
    @TestCaseId("TC-UI-CREW-024")
    @Description(StorageRegionsAllureDescriptions.TC_UI_CREW_024)
    @Severity(SeverityLevel.NORMAL)
    public void allLocationsBlocksInventorySessionToggle() {
        injectRoleSession(UserRole.ADMIN, ConfigProvider.getPrimaryTestLocationId());
        UnitManagementPage stock = new UnitManagementPage(page).openForAllLocations();
        assertThat(stock.isInventorySessionToggleBlocked()).isTrue();
    }

    private static String normalizeName(String name) {
        return name.trim().replaceAll("\\s+", " ");
    }

    private void injectRoleSession(UserRole role, long selectedStorageId) {
        Map<String, String> cookies = getPlaywrightSessionProvider()
                .getSession(role.getUsername(), role.getPassword());
        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];
        injectSessionCookies(cookies, domain);
        injectWorkspaceView(role, selectedStorageId);
    }
}
