package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.AlertFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageItemResponse;
import com.erp.pages.InventoryEditPage;
import com.erp.pages.UnitManagementPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.PollUtils;
import com.microsoft.playwright.Response;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-ALERT")
public class AlertStockHighlightUiTest extends BaseUITest {

    private AlertFixture alertFixture;
    private InventoryFixture inventoryFixture;
    private RelocationFixture relocationFixture;
    private ResourceFixture resourceFixture;
    private StorageFixture storageFixture;
    private StorageRegionFixture regionFixture;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        alertFixture = new AlertFixture(testContext, apiExecutor);
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        storageFixture = new StorageFixture(testContext, apiExecutor);
        regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        relocationFixture.prepareContext();
        resourceFixture.prepareContext();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupStoragesAfterMethod() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupStoragesAfterClass() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @Test(priority = 10)
    @TestCaseId("TC-UI-ALERT-001")
    @Story("Inventory status badges")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            tk-ui InventoryPage.getStatusBadge: 100 → «відсутній» / destructive,
            60 → «менше норми» / warning, 40 → «достатньо» / green; підпис (мін. N).
            Ресурс без порогу — без цих бейджів.
            """)
    public void statusBadgesOnInventoryPage() {
        OpenedInventory opened = openHighlightedInventory();
        AlertFixture.StockHighlightSeed seed = opened.seed();
        UnitManagementPage stock = opened.page();

        assertThat(stock.hasResourceStatusText(seed.red().getName(), UnitManagementPage.BADGE_ABSENT))
                .as("бейдж «відсутній»").isTrue();
        assertThat(stock.statusBadgeVariant(seed.red().getName(), UnitManagementPage.BADGE_ABSENT))
                .isEqualTo("destructive");

        assertThat(stock.hasStatusBadge(seed.yellow().getName(), UnitManagementPage.BADGE_BELOW_NORM))
                .as("бейдж «менше норми»").isTrue();
        assertThat(stock.statusBadgeVariant(seed.yellow().getName(), UnitManagementPage.BADGE_BELOW_NORM))
                .isEqualTo("warning");

        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                stock.statusBadge(seed.green().getName(), UnitManagementPage.BADGE_ENOUGH).first())
                .isVisible(new com.microsoft.playwright.assertions.LocatorAssertions.IsVisibleOptions()
                        .setTimeout(10_000));
        assertThat(stock.statusBadgeVariant(seed.green().getName(), UnitManagementPage.BADGE_ENOUGH))
                .isEqualTo("green");

        String yellowLocation = stock.getLocationCellText(seed.yellow().getName());
        assertThat(yellowLocation).contains("мін.");
        assertThat(yellowLocation).contains(String.valueOf((int) AlertFixture.DEFAULT_LIMIT));

        assertThat(stock.hasStatusBadge(seed.plain().getName(), UnitManagementPage.BADGE_ABSENT)).isFalse();
        assertThat(stock.hasStatusBadge(seed.plain().getName(), UnitManagementPage.BADGE_BELOW_NORM)).isFalse();
        assertThat(stock.hasStatusBadge(seed.plain().getName(), UnitManagementPage.BADGE_ENOUGH)).isFalse();

        stock.attachScreenshot("TC-UI-ALERT-001 — status badges");
    }

    @Test(priority = 20)
    @TestCaseId("TC-UI-ALERT-002")
    @Story("Default sorting: pin alerts to top")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Назви aaa-ok / bbb-plain / mmm-low / zzz-out — алфавітно green перший.
            Без кліків заголовків red і yellow вище green і plain: алерти впливають лише на default.
            Уточнення користувача 2026-12-08: кастомне сортування не має пріоритету алертів;
            його перевіряє InventorySortingUiTest з ізольованими даними.
            """)
    public void alertedRowsPinnedAboveNameSort() {
        OpenedInventory opened = openHighlightedInventory();
        AlertFixture.StockHighlightSeed seed = opened.seed();
        UnitManagementPage stock = opened.page();

        int redIdx = stock.indexOfResource(seed.red().getName());
        int yellowIdx = stock.indexOfResource(seed.yellow().getName());
        int greenIdx = stock.indexOfResource(seed.green().getName());
        int plainIdx = stock.indexOfResource(seed.plain().getName());
        assertThat(List.of(redIdx, yellowIdx, greenIdx, plainIdx))
                .as("усі 4 ресурси видимі після пошуку")
                .allMatch(idx -> idx >= 0);
        assertThat(redIdx).as("red вище green").isLessThan(greenIdx);
        assertThat(redIdx).as("red вище plain").isLessThan(plainIdx);
        assertThat(yellowIdx).as("yellow вище green").isLessThan(greenIdx);
        assertThat(yellowIdx).as("yellow вище plain").isLessThan(plainIdx);

        stock.attachScreenshot("TC-UI-ALERT-002 — pin-to-top");
    }

    @Test(priority = 30)
    @TestCaseId("TC-UI-ALERT-005")
    @Story("Zero stock with configured alert")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            За вимкненого тогла «Показувати нульові залишки» ресурс з amount=0
            і налаштованим сповіщенням лишається в таблиці, а нульовий ресурс
            без сповіщення прихований. Після ввімкнення тогла обидва видимі;
            після вимкнення і видалення сповіщення перший також приховується.
            """)
    public void zeroStockWithAlertRemainsVisibleWhenToggleIsOff() {
        AlertFixture.StockHighlightSeed seed = alertFixture.seedHighlightScenario(
                storageFixture, resourceFixture, relocationFixture, inventoryFixture);
        long storageId = seed.storage().getId();
        ResourceResponse unalertedZero = resourceFixture.createUniqueResource(
                seed.searchToken() + "-zero-without-alert-");
        inventoryFixture.resetResourceStock(storageId, unalertedZero.getId(), 1.0, UserRole.ADMIN);
        inventoryFixture.depleteToZero(storageId, unalertedZero.getId());

        StorageItemResponse alertedItem = inventoryFixture.findItemIncludingZero(
                storageId, seed.red().getId(), UserRole.ADMIN);
        StorageItemResponse unalertedItem = inventoryFixture.findItemIncludingZero(
                storageId, unalertedZero.getId(), UserRole.ADMIN);
        assertThat(alertedItem).as("ресурс з алертом має рядок залишку").isNotNull();
        assertThat(alertedItem.getAmount()).as("залишок ресурсу з алертом").isZero();
        assertThat(unalertedItem).as("контрольний ресурс має рядок залишку").isNotNull();
        assertThat(unalertedItem.getAmount()).as("контрольний залишок").isZero();
        assertThat(unalertedItem.getAlertLimit()).as("контрольний ресурс без алерту").isNull();

        injectRoleSession(UserRole.ADMIN, storageId);
        page = browserContext.newPage();
        UnitManagementPage stock = new UnitManagementPage(page)
                .openWithStorageIdQuery(storageId, false)
                .waitForLoaded()
                .setShowZeroStock(false)
                .searchAndWaitForResource(seed.searchToken(), seed.yellow().getName());

        assertThat(stock.isShowZeroStockOn()).as("тогл вимкнений").isFalse();
        assertThat(stock.isResourceVisibleInTable(seed.red().getName()))
                .as("нульовий ресурс з алертом видимий при вимкненому тоглі").isTrue();
        assertThat(stock.getResourceTotalAmount(seed.red().getName())).isZero();
        assertThat(stock.hasStatusBadge(seed.red().getName(), UnitManagementPage.BADGE_ABSENT))
                .as("статус нульового ресурсу з алертом").isTrue();
        assertThat(stock.isResourceVisibleInTable(unalertedZero.getName()))
                .as("нульовий ресурс без алерту прихований").isFalse();
        stock.attachScreenshot("TC-UI-ALERT-005 — toggle off");

        stock.setShowZeroStock(true).waitForResourceInTable(unalertedZero.getName());
        assertThat(stock.isResourceVisibleInTable(seed.red().getName())).isTrue();
        assertThat(stock.getResourceTotalAmount(unalertedZero.getName())).isZero();

        stock.setShowZeroStock(false).waitForResourceAbsentFromTable(unalertedZero.getName());
        alertFixture.removeResourceFromAlerts(storageId, seed.red().getId(), UserRole.ADMIN);
        stock.refreshInventoryTable()
                .searchAndWaitForResource(seed.searchToken(), seed.yellow().getName())
                .waitForResourceAbsentFromTable(seed.red().getName());
        assertThat(stock.isShowZeroStockOn()).isFalse();
        stock.attachScreenshot("TC-UI-ALERT-005 — alert removed");
    }

    @Test(priority = 40)
    @TestCaseId("TC-UI-ALERT-008")
    @Story("Inventory removes a zero-stock resource with a stock alert")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Через UI вилучити з інвентаризації ресурс з amount=0 і налаштованим сповіщенням: PUT не повертає HTTP 500, нульовий рядок і поріг сповіщення зберігаються.")
    public void inventoryUiOmitsZeroStockResourceWithAlertWithoutServerError() {
        AlertFixture.StockHighlightSeed seed = alertFixture.seedHighlightScenario(
                storageFixture, resourceFixture, relocationFixture, inventoryFixture);
        long storageId = seed.storage().getId();
        long resourceId = seed.yellow().getId();

        inventoryFixture.openSession(storageId);
        try {
            inventoryFixture.setResourceAmount(storageId, UserRole.ADMIN, resourceId, 0.0);
        } finally {
            inventoryFixture.closeSession(storageId);
        }

        StorageItemResponse zeroItem = inventoryFixture.findItemIncludingZero(
                storageId, resourceId, UserRole.ADMIN);
        assertThat(zeroItem).as("нульовий StorageItem існує перед UI-видаленням").isNotNull();
        assertThat(zeroItem.getId()).isNotNull();
        assertThat(zeroItem.getAmount()).isZero();
        assertThat(zeroItem.getAlertLimit()).isCloseTo(AlertFixture.DEFAULT_LIMIT, org.assertj.core.data.Offset.offset(0.01));

        inventoryFixture.openSession(storageId);
        injectRoleSession(UserRole.ADMIN, storageId);
        page = browserContext.newPage();
        InventoryEditPage inventory = new InventoryEditPage(page).open(storageId);

        assertThat(inventory.isResourceListed(seed.yellow().getName()))
                .as("нульовий ресурс зі сповіщенням показаний у формі інвентаризації")
                .isTrue();
        assertThat(Double.parseDouble(inventory.getResourceAmountInputValue(seed.yellow().getName())))
                .isZero();

        inventory.removeResource(seed.yellow().getName());
        assertThat(inventory.isResourceListed(seed.yellow().getName()))
                .as("ресурс вилучений з UI snapshot перед збереженням")
                .isFalse();

        Response saveResponse = inventory.saveChangesRaw();
        assertThat(saveResponse.status())
                .as("UI-видалення нульового ресурсу зі сповіщенням не повинно повертати HTTP 500")
                .isBetween(200, 299);
        var snapshot = new io.restassured.path.json.JsonPath(saveResponse.request().postData());
        var removed = snapshot.getList("resources", com.erp.models.request.ResourceUsageRequest.class).stream()
                .filter(item -> java.util.Objects.equals(item.getResourceId(), resourceId))
                .toList();
        assertThat(removed).singleElement().satisfies(item -> {
            assertThat(item.getRemoved()).isTrue();
            assertThat(item.getAmount()).isZero();
            assertThat(item.getVersion()).isEqualTo(zeroItem.getVersion());
        });
        assertThat(snapshot.<Number>getList("knownResourceIds").stream().map(Number::longValue))
                .contains(resourceId);

        PollUtils.waitUntilTrue(
                () -> inventoryFixture.findItemIncludingZero(storageId, resourceId, UserRole.ADMIN) != null,
                20_000,
                "alerted resource " + resourceId + " remains available as zero stock");
        StorageItemResponse preserved = inventoryFixture.findItemIncludingZero(
                storageId, resourceId, UserRole.ADMIN);
        assertThat(preserved.getAmount()).isZero();
        assertThat(preserved.getAlertLimit())
                .as("поріг сповіщення збережений")
                .isCloseTo(AlertFixture.DEFAULT_LIMIT, org.assertj.core.data.Offset.offset(0.01));
        inventory.attachScreenshot("TC-UI-ALERT-008 — zero resource removed without 500");
    }

    private OpenedInventory openHighlightedInventory() {
        AlertFixture.StockHighlightSeed seed = alertFixture.seedHighlightScenario(
                storageFixture, resourceFixture, relocationFixture, inventoryFixture);
        injectRoleSession(UserRole.ADMIN, seed.storage().getId());
        page = browserContext.newPage();
        UnitManagementPage stock = new UnitManagementPage(page)
                .openForStorage(seed.storage().getId())
                .waitForLoaded()
                .searchAndWaitForResource(seed.searchToken(), seed.red().getName());
        return new OpenedInventory(seed, stock);
    }

    private record OpenedInventory(AlertFixture.StockHighlightSeed seed, UnitManagementPage page) {}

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
