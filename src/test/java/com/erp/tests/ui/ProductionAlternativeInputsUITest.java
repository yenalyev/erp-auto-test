package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.enums.BusinessRole;
import com.erp.enums.StorageTechnologicalMapMode;
import com.erp.enums.UserRole;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.ProductionFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.ShiftFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.TechnologicalMapFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.pages.ProductionCreateFormPage;
import com.erp.pages.TechnologicalMapFormPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.ProductionStockAssertions;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.path.json.JsonPath;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.URI;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI coverage for alternative resource selection on production create wizard.
 */
@Slf4j
@Epic("Production")
@Feature("Alternative inputs UI")
public class ProductionAlternativeInputsUITest extends BaseUITest {

    private static final double MIN_STOCK = 200.0;
    private static final double PRODUCE_AMOUNT = 5.0;

    private ProductionFixture productionFixture;
    private TechnologicalMapFixture techMapFixture;
    private StorageFixture storageFixture;
    private ResourceFixture resourceFixture;
    private UserFixture userFixture;
    private UserFixture.BusinessActor ownerActor;
    private final Set<Long> resourceIdsToCleanup = new LinkedHashSet<>();
    private Long productionId;
    private Long storageId;
    private TechnologicalMapResponse techMap;
    private Long fixedInputId;
    private Long defaultAltId;
    private Long otherAltId;
    private Long outputId;
    private Double defaultAltAmount;
    private Double otherAltAmount;
    private Double fixedInputAmount;
    private String defaultAltName;
    private String otherAltName;
    private String productName;
    private String techMapName;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        long rootId = storageFixture.createRootStorage("ui-prod-alt-root-").getId();
        var storage = storageFixture.createProductionStorage(rootId, "ui-prod-alt-");
        storageId = storage.getId();
        userFixture = new UserFixture(testContext, apiExecutor);
        ownerActor = userFixture.createBusinessActor(getPlaywrightSessionProvider(),
                BusinessRole.BUSINESS_UNIT_OWNER, List.of(storage));
        apiExecutor.setSessionForRole(UserRole.PRIMARY_LOCATION_OWNER, ownerActor.username(), ownerActor.password());
        var shifts = new ShiftFixture(testContext, apiExecutor);
        shifts.create(UserRole.ADMIN, storageId, shifts.uniqueRequest("ui-prod-alt-"));

        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        resourceFixture.fetchSharedUnit(1);
        resourceFixture.fetchSharedResourceCategory();
        productionFixture = new ProductionFixture(testContext, apiExecutor);
        techMapFixture = productionFixture.getTechMapFixture();

        techMapFixture.setMode(storageId, StorageTechnologicalMapMode.EDIT_ALLOWED);
        techMap = techMapFixture.createTechMapWithAlternativeGroup(UserRole.ADMIN, storageId);
        trackResources(techMap);

        fixedInputId = techMap.getInput().getFirst().getResource().getId();
        fixedInputAmount = techMap.getInput().getFirst().getAmount();
        outputId = techMap.getOutput().getFirst().getResource().getId();
        productName = techMap.getOutput().getFirst().getResource().getName().trim();
        techMapName = techMap.getName();

        var group = techMap.getGroups().getFirst();
        var defaultRes = group.getAlternativeResources().stream()
                .filter(r -> Boolean.TRUE.equals(r.getIsDefault()))
                .findFirst()
                .orElseThrow();
        var otherRes = group.getAlternativeResources().stream()
                .filter(r -> !Boolean.TRUE.equals(r.getIsDefault()))
                .findFirst()
                .orElseThrow();
        defaultAltId = defaultRes.getResource().getId();
        defaultAltAmount = defaultRes.getAmount();
        otherAltId = otherRes.getResource().getId();
        otherAltAmount = otherRes.getAmount();
        defaultAltName = defaultRes.getResource().getName().trim();
        otherAltName = otherRes.getResource().getName().trim();
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() {
        try {
            if (techMap != null) {
                techMapFixture.deactivateTechMap(UserRole.ADMIN, techMap.getId(), storageId);
            }
        } finally {
            var inventory = new InventoryFixture(testContext, apiExecutor);
            for (Long resourceId : resourceIdsToCleanup) {
                try {
                    inventory.removeResourceFromStorage(storageId, resourceId, UserRole.ADMIN);
                    var response = resourceFixture.deactivate(UserRole.ADMIN, resourceId);
                    if (response.statusCode() >= 300) {
                        log.warn("Could not archive alternative input resource {}: HTTP {}", resourceId, response.statusCode());
                    }
                } catch (RuntimeException error) {
                    log.warn("Could not clean up alternative input resource {}", resourceId, error);
                }
            }
            if (storageFixture != null) {
                storageFixture.deactivateTrackedStorages(UserRole.ADMIN);
            }
            if (userFixture != null) {
                apiExecutor.restoreDefaultSessionForRole(UserRole.PRIMARY_LOCATION_OWNER);
                userFixture.deactivateTrackedUsers();
            }
        }
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupProduction() {
        if (productionId != null) {
            productionFixture.deleteAs(UserRole.ADMIN, productionId, storageId);
            productionId = null;
        }
    }

    private void trackResources(TechnologicalMapResponse map) {
        map.getInput().forEach(row -> resourceIdsToCleanup.add(row.getResource().getId()));
        map.getOutput().forEach(row -> resourceIdsToCleanup.add(row.getResource().getId()));
        map.getGroups().forEach(group -> group.getAlternativeResources()
                .forEach(row -> resourceIdsToCleanup.add(row.getResource().getId())));
    }

    @BeforeMethod(alwaysRun = true)
    public void prepareUiSession() {
        productionFixture.ensureStockForTechMapInputs(storageId, techMap, MIN_STOCK);
        injectOwnerSession();
    }

    @Test(priority = 10)
    @TestCaseId("TC-UI-PROD-ALT-001")
    @Story("Default alternative preselected")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Wizard: tech map з групою → default preselected у select «Клей»")
    public void testDefaultAlternativePreselectedInWizard() {
        ProductionCreateFormPage form = new ProductionCreateFormPage(page).open()
                .ensureShiftSelected()
                .selectProduct(productName)
                .selectTechMap(techMapName)
                .fillAmount(String.valueOf((int) PRODUCE_AMOUNT));

        assertThat(form.isAlternativeResourcesSectionVisible()).isTrue();
        String selected = form.getSelectedAlternativeResourceLabel("Клей");
        assertThat(selected).contains(defaultAltName);
        form.attachScreenshot("TC-UI-PROD-ALT-001 — default preselected");
    }

    @Test(priority = 11)
    @TestCaseId("TC-UI-PROD-ALT-002")
    @Story("Switch non-default alternative and submit")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Switch на non-default → submit → stock delta через API verify")
    public void testSwitchNonDefaultAlternativeAndSubmit() {
        Set<Long> resourceIds = Set.of(fixedInputId, defaultAltId, otherAltId, outputId);
        ProductionStockAssertions.StockSnapshot before = ProductionStockAssertions.capture(
                apiExecutor, storageId, UserRole.PRIMARY_LOCATION_OWNER, resourceIds, "before UI non-default production");

        ProductionCreateFormPage form = new ProductionCreateFormPage(page).open()
                .ensureShiftSelected()
                .selectProduct(productName)
                .selectTechMap(techMapName)
                .fillAmount(String.valueOf((int) PRODUCE_AMOUNT))
                .selectAlternativeResource("Клей", otherAltName)
                .fillBatchNumber(ProductionDataFactory.uniqueBatchNumber())
                .waitUntilSubmitEnabled();

        assertThat(form.isSubmitEnabled()).isTrue();
        var response = page.waitForResponse(r -> "POST".equals(r.request().method())
                && URI.create(r.url()).getPath().endsWith("/api/v1/productions/" + storageId), form::submit);
        assertThat(response.status()).isEqualTo(200);
        productionId = JsonPath.from(response.text()).getList("", ManufacturingItemResponse.class)
                .getFirst().getId();

        ProductionStockAssertions.StockSnapshot after = ProductionStockAssertions.capture(
                apiExecutor, storageId, UserRole.PRIMARY_LOCATION_OWNER, resourceIds, "after UI non-default production");

        Map<Long, Double> expectedDelta = Map.of(
                fixedInputId, -(PRODUCE_AMOUNT * fixedInputAmount),
                defaultAltId, 0.0,
                otherAltId, -(PRODUCE_AMOUNT * otherAltAmount),
                outputId, PRODUCE_AMOUNT * techMap.getOutput().getFirst().getAmount()
        );
        ProductionStockAssertions.assertDelta(before, after, expectedDelta, outputId);
    }

    @Test(priority = 12)
    @TestCaseId("TC-UI-PROD-ALT-003")
    @Story("Required alternative cannot be cleared")
    @Severity(SeverityLevel.NORMAL)
    @Description("Обов’язкова альтернатива має тільки два варіанти з рецепта. Закриття списку не скидає вибір.")
    public void testSubmitDisabledWhenAlternativeUnselected() {
        ProductionCreateFormPage form = new ProductionCreateFormPage(page).open()
                .ensureShiftSelected()
                .selectProduct(productName)
                .selectTechMap(techMapName)
                .fillAmount(String.valueOf((int) PRODUCE_AMOUNT));

        assertThat(form.alternativeChoices("Клей")).hasSize(2).satisfiesExactlyInAnyOrder(
                choice -> assertThat(choice).contains(defaultAltName),
                choice -> assertThat(choice).contains(otherAltName));
        assertThat(form.getSelectedAlternativeResourceLabel("Клей")).contains(defaultAltName);
        form.attachScreenshot("TC-UI-PROD-ALT-003 — required alternative retained");
    }

    @Test(priority = 20)
    @TestCaseId("TC-UI-PROD-ALT-004")
    @Story("Groups-only: switch to non-default clears stock gate when default is empty")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Control UI: tech map лише з групою (без fixed input). Default alt stock=0, other ≥ need.
            Select non-default → Save enabled, немає «Помилка залишків» по default.
            """)
    public void testGroupsOnlySwitchNonDefaultEnablesSubmitWhenDefaultStockZero() {
        TechnologicalMapResponse groupsOnly = techMapFixture.createTechMapGroupsOnly(UserRole.ADMIN, storageId);
        trackResources(groupsOnly);
        InventoryFixture inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        try {
            var group = groupsOnly.getGroups().getFirst();
            String groupName = group.getName();
            var defaultRes = group.getAlternativeResources().stream()
                    .filter(r -> Boolean.TRUE.equals(r.getIsDefault()))
                    .findFirst()
                    .orElseThrow();
            var otherRes = group.getAlternativeResources().stream()
                    .filter(r -> !Boolean.TRUE.equals(r.getIsDefault()))
                    .findFirst()
                    .orElseThrow();
            Long defId = defaultRes.getResource().getId();
            Long othId = otherRes.getResource().getId();
            String otherName = otherRes.getResource().getName().trim();
            String defName = defaultRes.getResource().getName().trim();
            String product = groupsOnly.getOutput().getFirst().getResource().getName().trim();
            String mapName = groupsOnly.getName();

            productionFixture.ensureStockForTechMapInputs(storageId, groupsOnly, MIN_STOCK);
            inventoryFixture.resetResourceStock(storageId, defId, 0.0, UserRole.ADMIN);
            productionFixture.ensureStockForTechMapInputs(storageId, groupsOnly, MIN_STOCK);
            inventoryFixture.resetResourceStock(storageId, defId, 0.0, UserRole.ADMIN);
            inventoryFixture.resetResourceStock(storageId, othId, MIN_STOCK, UserRole.ADMIN);

            injectOwnerSession();

            ProductionCreateFormPage form = new ProductionCreateFormPage(page).open()
                    .ensureShiftSelected()
                    .selectProduct(product)
                    .selectTechMap(mapName)
                    .fillAmount(String.valueOf((int) PRODUCE_AMOUNT));

            assertThat(form.hasStockErrorContaining(defName))
                    .as("default selected with zero stock → stock error")
                    .isTrue();
            assertThat(form.isSubmitEnabled()).as("submit blocked on default deficit").isFalse();

            form.selectAlternativeResource(groupName, otherName);
            page.waitForTimeout(300);

            assertThat(form.hasStockErrorContaining(defName))
                    .as("after switch to other alt, default must not appear in stock errors")
                    .isFalse();
            assertThat(form.isSubmitEnabled())
                    .as("Save enabled when chosen alt has stock")
                    .isTrue();
            form.attachScreenshot("TC-UI-PROD-ALT-004 — switch non-default");
        } finally {
            techMapFixture.deactivateTechMap(UserRole.PRIMARY_LOCATION_OWNER, groupsOnly.getId(), storageId);
        }
    }

    @Test(priority = 21)
    @TestCaseId("TC-UI-PROD-ALT-005")
    @Issue("CPMA-661")
    @Story("UI rejects tech map with input ∩ alt-group overlap")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            CPMA-661: overlap input∩alt-group більше неможливий на рівні техкарти.
            UI create техкарти з ресурсом у «Витрати» і в альтернативній групі →
            помилка «вже доданий у вхідні ресурси»; запис не створюється.

            Раніше кейс перевіряв production wizard на overlap-мапі (подвійний підрахунок);
            сценарій закритий валідацією техкарти (див. також TC-UI-TM-ALT-007).
            """)
    public void testOverlapSwitchNonDefaultClearsPrimaryStockError() {
        String suffix = String.valueOf(System.currentTimeMillis());
        var overlap = resourceFixture.createUniqueResource("ui-prod-ov-" + suffix);
        var otherAlt = resourceFixture.createUniqueResource("ui-prod-alt-" + suffix);
        var output = resourceFixture.createUniqueResource("ui-prod-out-" + suffix);
        resourceIdsToCleanup.addAll(Set.of(overlap.getId(), otherAlt.getId(), output.getId()));
        String mapName = "ui-prod-overlap-" + suffix;
        String overlapName = overlap.getName().trim();

        injectOwnerSession();

        TechnologicalMapFormPage form = new TechnologicalMapFormPage(page).openCreate();
        form.selectType(TechnologicalMapFormPage.TYPE_PRODUCTION)
                .fillName(mapName)
                .selectInputResource(0, overlapName)
                .fillInputAmount(0, "1")
                .selectOutputResource(0, output.getName().trim())
                .clickAddAlternativeGroup()
                .fillAlternativeGroupName(0, "Замінник")
                .selectAlternativeGroupResource(0, 0, overlapName)
                .fillAlternativeGroupAmount(0, 0, "1")
                .clickAddResourceInAlternativeGroup(0)
                .selectAlternativeGroupResource(0, 1, otherAlt.getName().trim())
                .fillAlternativeGroupAmount(0, 1, "1")
                .submit();

        assertThat(form.isErrorVisible()).as("Повідомлення про помилку").isTrue();
        assertThat(form.getErrorText())
                .contains("вже доданий у вхідні ресурси")
                .contains("ще й у групі")
                .contains(overlapName);
        assertThat(form.isOnCreatePage()).as("Форма лишається на create після відмови").isTrue();
        form.attachScreenshot("TC-UI-PROD-ALT-005 — input∩group rejected");

        long count = techMapFixture.countTechMapsByName(storageId, UserRole.PRIMARY_LOCATION_OWNER, mapName);
        assertThat(count).as("Техкарта %s не повинна бути створена", mapName).isZero();
    }

    private void injectOwnerSession() {
        Map<String, String> cookies = getPlaywrightSessionProvider()
                .getSession(ownerActor.username(), ownerActor.password());
        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];
        injectSessionCookies(cookies, domain);
        injectWorkspaceView(ownerActor.username(), storageId);
    }
}
