package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.UnitType;
import com.erp.enums.UserRole;
import com.erp.fixtures.AlertFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.StorageAlertResponse;
import com.erp.models.request.InventoryRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.pages.StorageAlertsPage;
import com.erp.pages.UnitManagementPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Page;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.Allure;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-ALERT")
@Slf4j
public class AlertStorageTypeUiTest extends BaseUITest {

    private AlertFixture alertFixture;
    private InventoryFixture inventoryFixture;
    private ResourceFixture resourceFixture;
    private StorageFixture storageFixture;
    private StorageRegionFixture regionFixture;
    private UserFixture userFixture;
    private Long parentId;
    private final List<AlertFixture.TypedAlertSeed> createdSeeds = new ArrayList<>();

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        alertFixture = new AlertFixture(testContext, apiExecutor);
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        storageFixture = new StorageFixture(testContext, apiExecutor);
        regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        userFixture = new UserFixture(testContext, apiExecutor);
        resourceFixture.prepareContext();

        StorageResponse member = storageFixture.getById(UserRole.ADMIN, ConfigProvider.getPrimaryTestLocationId());
        parentId = member.getParent() != null ? member.getParent().getId() : member.getId();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupStoragesAfterMethod() {
        cleanupCreatedSeeds();
        if (userFixture != null) {
            userFixture.deactivateTrackedUsers();
        }
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupStoragesAfterClass() {
        cleanupCreatedSeeds();
        if (userFixture != null) {
            userFixture.deactivateTrackedUsers();
        }
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @DataProvider(name = "inventoryStorageTypes")
    public Object[][] inventoryStorageTypes() {
        return new Object[][]{
                {UnitType.STORAGE},
                {UnitType.UNIT},
                {UnitType.PRODUCTION},
                {UnitType.CREW},
                {UnitType.FLY_POINT}
        };
    }

    @Test(priority = 10, dataProvider = "inventoryStorageTypes")
    @TestCaseId("TC-UI-ALERT-003")
    @Story("Alerts page for every storage type")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Дефект: для UNIT на /alerts/{storageId} сповіщення по залишках не відображаються.
            На /inventory: спочатку рядки з налаштованим алертом, потім решта
            (zzz-alert вище aaa-plain попри алфавіт); бейдж «відсутній» + «(мін. 10)».
            Далі /alerts/{id} показує збережений поріг.
            Для CREW/FLY_POINT заголовок відповідає дочірньому ID; пороги батьківської
            UNIT ізольовані. Зміна порогу через UI зберігається лише на дочірній локації.
            """)
    public void alertsPageShowsThresholdForEveryStorageType(UnitType type) {
        Allure.parameter("storageType", type.name());
        AlertFixture.TypedAlertSeed seed = alertFixture.seedAlertForType(
                storageFixture, resourceFixture, inventoryFixture,
                parentId, type, AlertFixture.DEFAULT_LIMIT);
        createdSeeds.add(seed);
        boolean detachedLocation = type == UnitType.CREW || type == UnitType.FLY_POINT;
        StorageResponse workspace = detachedLocation
                ? storageFixture.getById(UserRole.ADMIN, seed.storage().getParent().getId())
                : seed.storage();
        StorageAlertResponse parentAlert = detachedLocation
                ? alertFixture.createOrUpdateStockAlert(
                        UserRole.ADMIN, workspace.getId(), seed.plain().getId(), 37.5)
                : null;
        UserFixture.BusinessActor owner = userFixture.createBusinessActor(
                getPlaywrightSessionProvider(),
                detachedLocation ? BusinessRole.UNIT_KOMIRNIK : BusinessRole.BUSINESS_UNIT_OWNER,
                detachedLocation ? List.of(workspace, seed.storage()) : List.of(seed.storage()));
        injectOwnerSession(owner, workspace.getId());

        UnitManagementPage stock = openInventory(seed.storage().getId())
                .setShowZeroStock(true)
                .searchAndWaitForResource(seed.searchToken(), seed.alerted().getName());
        if (!stock.isResourceVisibleInTable(seed.plain().getName())) {
            stock.refreshInventoryTable().searchAndWaitForResource(seed.searchToken(), seed.plain().getName());
        }
        // Use one DOM snapshot: sorting and loading can replace rows between two reads.
        var indices = new int[2];
        page.waitForCondition(() -> {
            var rows = stock.getVisibleResourceNames();
            indices[0] = UnitManagementPage.indexOfResource(rows, seed.alerted().getName());
            indices[1] = UnitManagementPage.indexOfResource(rows, seed.plain().getName());
            return indices[0] >= 0 && indices[1] >= 0;
        }, new Page.WaitForConditionOptions().setTimeout(30_000));
        int alertedIdx = indices[0];
        int plainIdx = indices[1];
        assertThat(alertedIdx).as("рядок з алертом знайдено type=%s", type).isGreaterThanOrEqualTo(0);
        assertThat(plainIdx).as("рядок без алерту знайдено type=%s", type).isGreaterThanOrEqualTo(0);
        assertThat(alertedIdx)
                .as("спочатку залишки з алертом, потім решта (type=%s)", type)
                .isLessThan(plainIdx);
        stock.waitForInventoryTableSettled();
        // A second search response can replace the row between a successful poll and isVisible().
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                stock.statusBadge(seed.alerted().getName(), UnitManagementPage.BADGE_ABSENT).first())
                .isVisible(new com.microsoft.playwright.assertions.LocatorAssertions.IsVisibleOptions()
                        .setTimeout(30_000));
        assertThat(stock.hasStatusBadge(seed.plain().getName(), UnitManagementPage.BADGE_ABSENT)).isFalse();
        assertThat(stock.hasStatusBadge(seed.plain().getName(), UnitManagementPage.BADGE_BELOW_NORM)).isFalse();
        assertThat(stock.hasStatusBadge(seed.plain().getName(), UnitManagementPage.BADGE_ENOUGH)).isFalse();
        String locationCell = stock.getLocationCellText(seed.alerted().getName());
        assertThat(locationCell).as("підпис мін. на /inventory type=%s", type).contains("мін.");
        assertThat(locationCell).contains(String.valueOf((int) AlertFixture.DEFAULT_LIMIT));
        stock.attachScreenshot("TC-UI-ALERT-003 inventory — " + type.name());

        StorageAlertsPage alerts;
        if (stock.isConfigureAlertsButtonVisible()) {
            alerts = stock.openConfigureAlerts();
        } else {
            Allure.step("Кнопка «Налаштувати сповіщення» відсутня — deep-link /alerts/" + seed.storage().getId());
            alerts = new StorageAlertsPage(page).open(seed.storage().getId());
        }

        assertThat(alerts.isOnAlertsPath(seed.storage().getId()))
                .as("URL /alerts/%s for type %s", seed.storage().getId(), type)
                .isTrue();
        assertThat(alerts.showsResource(seed.resource().getName()))
                .as("ресурс на /alerts/%s type=%s не порожній", seed.storage().getId(), type)
                .isTrue();
        assertThat(alerts.showsThreshold(seed.resource().getName(), AlertFixture.DEFAULT_LIMIT))
                .as("поріг %s на type=%s", (int) AlertFixture.DEFAULT_LIMIT, type)
                .isTrue();

        assertThat(alerts.headingText()).isEqualTo("Сповіщення по залишках");
        assertThat(alerts.locationName())
                .as("опис /alerts/{id} відповідає локації у URL, type=%s", type)
                .isEqualTo(seed.storage().getName());

        alerts.attachScreenshot("TC-UI-ALERT-003 alerts — " + type.name());
        if (detachedLocation) {
            assertThat(page.getByText(seed.plain().getName()).count())
                    .as("поріг батьківської UNIT відсутній на дочірній локації").isZero();
            var saved = alerts.setThreshold(seed.alerted().getName(), 12.5).saveRaw();
            Allure.addAttachment("Child alert UI save — " + type, "application/json",
                    saved.request().postData());
            assertThat(saved.status()).as("збереження порогу дочірньої локації").isBetween(200, 299);
            assertThat(io.restassured.path.json.JsonPath.from(saved.request().postData()).getLong("storageId"))
                    .as("UI надсилає дочірній storageId").isEqualTo(seed.storage().getId());
            StorageAlertResponse childAfter = alertFixture.getByStorageId(seed.storage().getId(), UserRole.ADMIN);
            assertThat(childAfter.getStorage().getId()).isEqualTo(seed.storage().getId());
            assertThat(childAfter.getResourceAlerts()).singleElement().satisfies(row -> {
                assertThat(row.getResource().getId()).isEqualTo(seed.alerted().getId());
                assertThat(row.getValue()).isEqualByComparingTo("12.5");
            });
            assertThat(alertFixture.getByStorageId(workspace.getId(), UserRole.ADMIN))
                    .as("збереження дочірнього порогу не змінює сповіщення UNIT")
                    .usingRecursiveComparison()
                    .withComparatorForType(java.math.BigDecimal::compareTo, java.math.BigDecimal.class)
                    .isEqualTo(parentAlert);
            alerts.open(seed.storage().getId());
            assertThat(alerts.showsThreshold(seed.alerted().getName(), 12.5)).isTrue();
            assertThat(alerts.locationName()).isEqualTo(seed.storage().getName());
            alerts.attachScreenshot("TC-UI-ALERT-003 child saved — " + type.name());
            StorageAlertsPage parentPage = alerts.open(workspace.getId());
            assertThat(parentPage.showsResource(seed.plain().getName())).isTrue();
            assertThat(parentPage.locationName()).isEqualTo(workspace.getName());
            assertThat(parentPage.showsThreshold(seed.plain().getName(), 37.5)).isTrue();
            assertThat(page.getByText(seed.alerted().getName()).count()).isZero();
            parentPage.attachScreenshot("TC-UI-ALERT-003 parent isolated — " + type.name());
        }
    }

    private UnitManagementPage openInventory(long storageId) {
        return new UnitManagementPage(page).openWithStorageIdQuery(storageId, false);
    }

    private void cleanupCreatedSeeds() {
        if (createdSeeds.isEmpty()) {
            return;
        }
        if (TestArtifactCleanup.shouldSkipApiCleanup()) {
            createdSeeds.clear();
            return;
        }
        for (AlertFixture.TypedAlertSeed seed : createdSeeds) {
            if (seed.type() == UnitType.CREW || seed.type() == UnitType.FLY_POINT) {
                long parentStorageId = seed.storage().getParent().getId();
                alertFixture.removeResourceFromAlerts(
                        parentStorageId, seed.plain().getId(), UserRole.ADMIN);
                // Creating a parent alert persists a zero-stock row; remove it explicitly,
                // otherwise resource archiving is blocked even after the UNIT is archived.
                var parentItems = inventoryFixture.listItems(parentStorageId, UserRole.ADMIN,
                        Map.of("showZeroStock", true, "size", 1000));
                var parentRow = parentItems.stream()
                        .filter(item -> seed.plain().getId().equals(item.getResource().getId()))
                        .findFirst();
                if (parentRow.isPresent()) {
                    inventoryFixture.ensureClosed(parentStorageId);
                    inventoryFixture.openSession(parentStorageId);
                    try {
                        inventoryFixture.conductInventory(parentStorageId, UserRole.ADMIN,
                                InventoryRequest.builder()
                                        .knownResourceIds(List.of(seed.plain().getId()))
                                        .resources(List.of(ResourceUsageRequest.builder()
                                                .resourceId(seed.plain().getId())
                                                .version(parentRow.get().getVersion())
                                                .amount(java.math.BigDecimal.ZERO).removed(true).build()))
                                        .comment("Alert parent zero-stock cleanup").build());
                    } finally {
                        inventoryFixture.closeSession(parentStorageId);
                    }
                }
            }
            try {
                alertFixture.removeResourceFromAlerts(
                        seed.storage().getId(), seed.alerted().getId(), UserRole.ADMIN);
            } catch (RuntimeException e) {
                log.warn("Could not remove alert for resource {}", seed.alerted().getId(), e);
            }
            for (var resource : List.of(seed.alerted(), seed.plain())) {
                try {
                    inventoryFixture.removeResourceFromStorage(
                            seed.storage().getId(), resource.getId(), UserRole.ADMIN);
                } catch (RuntimeException e) {
                    log.warn("Could not clear resource {} from storage {}",
                            resource.getId(), seed.storage().getId(), e);
                }
                try {
                    var response = resourceFixture.deactivate(UserRole.ADMIN, resource.getId());
                    if (response.statusCode() < 200 || response.statusCode() >= 300) {
                        log.warn("Could not deactivate resource {}: HTTP {}",
                                resource.getId(), response.statusCode());
                    }
                } catch (RuntimeException e) {
                    log.warn("Could not deactivate resource {}", resource.getId(), e);
                }
            }
        }
        createdSeeds.clear();
    }

    private void injectOwnerSession(UserFixture.BusinessActor owner, long selectedStorageId) {
        browserContext.clearCookies();
        Map<String, String> cookies = authService.getSessionForUser(owner.username(), owner.password());
        injectSessionCookies(cookies, sessionCookieDomain());
        browserContext.addInitScript(
                "localStorage.setItem('selectedStorageId', '" + selectedStorageId + "');"
                        + "localStorage.setItem('selectedStorageId:" + owner.username() + "', '"
                        + selectedStorageId + "');");
    }
}
