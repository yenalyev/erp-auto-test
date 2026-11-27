package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.utils.helpers.ProductionBatchAssertions;
import com.erp.enums.StorageTechnologicalMapMode;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.ProductionFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.ShiftFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.fixtures.TechnologicalMapFixture;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.TechnologicalMapAlternativeGroupResourceResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.ResourceUsageResponse;
import com.erp.pages.ProductionCreateFormPage;
import com.erp.pages.ProductionUpdateFormPage;
import com.erp.pages.AppSidebarPage;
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
import org.testng.annotations.BeforeMethod;
import org.testng.SkipException;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Production")
@Feature("Batch recipe lock UI")
public class ProductionBatchRecipeConsistencyUiTest extends BaseUITest {

    private static final double MIN_STOCK = 200.0;
    private static final DateTimeFormatter BATCH_DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final List<Long> createdProductionIds = new ArrayList<>();
    private ProductionFixture productionFixture;
    private TechnologicalMapFixture techMapFixture;
    private StorageFixture storageFixture;
    private ShiftFixture shiftFixture;
    private Long shiftId;
    private UserFixture userFixture;
    private ResourceFixture resourceFixture;
    private final Set<Long> createdResourceIds = new LinkedHashSet<>();
    private UserFixture.BusinessActor ownerActor;
    private Long storageId;
    private String storageName;
    private StorageResponse otherStorage;
    private TechnologicalMapResponse firstMap;
    private TechnologicalMapResponse secondMap;
    private TechnologicalMapResponse thirdMap;
    private TechnologicalMapResponse singleMap;
    private String productName;
    private String groupName;
    private String firstAlternativeName;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        long parentId = storageFixture.createRootStorage("ui-prd-recipe-parent").getId();
        StorageResponse storage = storageFixture.createProductionStorage(
                parentId, "ui-prd-recipe-");
        storageId = storage.getId();
        storageName = storage.getName();
        otherStorage = storageFixture.createProductionStorage(
                parentId, "ui-prd-recipe-other-");
        userFixture = new UserFixture(testContext, apiExecutor);
        ownerActor = userFixture.createBusinessActor(
                getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER,
                List.of(storage, otherStorage));
        apiExecutor.setSessionForRole(UserRole.PRIMARY_LOCATION_OWNER, ownerActor.username(), ownerActor.password());
        shiftFixture = new ShiftFixture(testContext, apiExecutor);
        shiftId = shiftFixture.create(UserRole.ADMIN, storageId,
                shiftFixture.uniqueRequest("ui-prd-recipe-")).getId();
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        resourceFixture.fetchSharedUnit(1);
        resourceFixture.fetchSharedResourceCategory();
        productionFixture = new ProductionFixture(testContext, apiExecutor);
        techMapFixture = productionFixture.getTechMapFixture();
        techMapFixture.setMode(storageId, StorageTechnologicalMapMode.EDIT_ALLOWED);
        techMapFixture.setMode(otherStorage.getId(), StorageTechnologicalMapMode.EDIT_ALLOWED);
        var sharedRecipe = TechnologicalMapDataFactory.createProductionMapWithAlternativeGroup(
                techMapFixture.createAltGroupResources(), storageId);
        sharedRecipe.setStorageIds(Set.of(storageId, otherStorage.getId()));
        firstMap = techMapFixture.createTechMapWithRequest(UserRole.ADMIN, sharedRecipe);
        trackMapResources(firstMap);
        secondMap = techMapFixture.createAlternateActiveTechMap(UserRole.ADMIN, firstMap);
        thirdMap = techMapFixture.createAlternateActiveTechMap(UserRole.ADMIN, firstMap);
        singleMap = techMapFixture.createTechMapWithAlternativeGroup(UserRole.ADMIN, storageId);
        trackMapResources(singleMap);
        productName = firstMap.getOutput().getFirst().getResource().getName().trim();
        groupName = firstMap.getGroups().getFirst().getName();
        firstAlternativeName = firstMap.getGroups().getFirst().getAlternativeResources().stream()
                .filter(item -> Boolean.TRUE.equals(item.getIsDefault()))
                .map(TechnologicalMapAlternativeGroupResourceResponse::getResource)
                .map(resource -> resource.getName().trim())
                .findFirst()
                .orElseThrow();
    }

    @BeforeMethod(alwaysRun = true)
    public void prepareUiSession() {
        if (storageId == null || firstMap == null || secondMap == null) {
            throw new SkipException("Production recipe class fixture setup did not complete");
        }
        productionFixture.ensureStockForTechMapInputs(storageId, firstMap, MIN_STOCK);
        productionFixture.ensureStockForTechMapInputs(storageId, secondMap, MIN_STOCK);
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupProductions() {
        List<Long> reverse = new ArrayList<>(createdProductionIds);
        Collections.reverse(reverse);
        for (Long id : reverse) {
            try {
                productionFixture.deleteAs(UserRole.ADMIN, id, storageId);
            } catch (RuntimeException cleanupError) {
                log.warn("Failed to delete UI production {} during cleanup", id, cleanupError);
            }
        }
        createdProductionIds.clear();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupMaps() {
        if (shiftFixture != null && shiftId != null && storageId != null) {
            try {
                shiftFixture.deleteRaw(UserRole.ADMIN, shiftId, storageId);
            } catch (RuntimeException cleanupError) {
                log.warn("Failed to delete UI production shift {}", shiftId, cleanupError);
            }
        }
        if (techMapFixture == null || storageId == null) {
            if (storageFixture != null) {
                storageFixture.deactivateTrackedStorages(UserRole.ADMIN);
            }
            if (apiExecutor != null) {
                apiExecutor.restoreDefaultSessionForRole(UserRole.PRIMARY_LOCATION_OWNER);
            }
            if (userFixture != null) {
                userFixture.deactivateTrackedUsers();
            }
            cleanupResources();
            return;
        }
        try {
            for (TechnologicalMapResponse map : new TechnologicalMapResponse[]{thirdMap, singleMap}) {
                if (map != null) {
                    techMapFixture.deactivateTechMap(UserRole.ADMIN, map.getId(), storageId);
                }
            }
            if (secondMap != null) {
                techMapFixture.deactivateTechMap(UserRole.ADMIN, secondMap.getId(), storageId);
            }
        } catch (RuntimeException cleanupError) {
            log.warn("Failed to deactivate second UI tech map", cleanupError);
        }
        try {
            if (firstMap != null) {
                techMapFixture.deactivateTechMap(UserRole.ADMIN, firstMap.getId(), storageId);
            }
        } catch (RuntimeException cleanupError) {
            log.warn("Failed to deactivate first UI tech map", cleanupError);
        }
        try {
            techMapFixture.setMode(storageId, StorageTechnologicalMapMode.READ_ONLY);
        } catch (RuntimeException cleanupError) {
            log.warn("Failed to restore READ_ONLY tech-map mode", cleanupError);
        }
        InventoryFixture inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        for (Long resourceId : createdResourceIds) {
            try {
                inventoryFixture.removeResourceFromStorage(storageId, resourceId, UserRole.ADMIN);
            } catch (RuntimeException cleanupError) {
                log.warn("Failed to remove UI recipe resource {} from stock", resourceId, cleanupError);
            }
        }
        if (storageFixture != null) {
            storageFixture.deactivateTrackedStorages(UserRole.ADMIN);
        }
        cleanupResources();
        apiExecutor.restoreDefaultSessionForRole(UserRole.PRIMARY_LOCATION_OWNER);
        if (userFixture != null) {
            userFixture.deactivateTrackedUsers();
        }
    }

    private void trackMapResources(TechnologicalMapResponse map) {
        map.getInput().stream().map(ResourceUsageResponse::getResource)
                .forEach(resource -> createdResourceIds.add(resource.getId()));
        map.getOutput().stream().map(ResourceUsageResponse::getResource)
                .forEach(resource -> createdResourceIds.add(resource.getId()));
        map.getGroups().stream()
                .flatMap(group -> group.getAlternativeResources().stream())
                .map(TechnologicalMapAlternativeGroupResourceResponse::getResource)
                .forEach(resource -> createdResourceIds.add(resource.getId()));
    }

    private void cleanupResources() {
        if (resourceFixture == null) {
            return;
        }
        for (Long resourceId : createdResourceIds) {
            try {
                var response = resourceFixture.deactivate(UserRole.ADMIN, resourceId);
                if (response.statusCode() < 200 || response.statusCode() >= 300) {
                    log.warn("Failed to deactivate UI recipe resource {}: HTTP {}: {}",
                            resourceId, response.statusCode(), response.asString());
                }
            } catch (RuntimeException cleanupError) {
                log.warn("Failed to deactivate UI recipe resource {}", resourceId, cleanupError);
            }
        }
        createdResourceIds.clear();
    }

    @Test(priority = 10)
    @TestCaseId("TC-UI-PROD-BATCH-001")
    @Story("Changing an alternative switches away from the occupied batch")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Зайнята партія підставляє техкарту й альтернативу. Заміна альтернативи підбирає іншу партію, а старий запис і залишок зберігаються.")
    public void nonEmptyBatchAutofillsAndLocksRecipe() {
        String batch = createAnchor(firstMap);

        ProductionCreateFormPage form = openFormForProduct()
                .fillBatchNumber(batch)
                .waitForBatchRecipeLock(batch);

        assertThat(form.getSelectedTechMapLabel()).contains(firstMap.getName());
        assertThat(form.isTechMapDisabled()).isTrue();
        assertThat(form.getSelectedAlternativeResourceLabel(groupName)).contains(firstAlternativeName);
        assertThat(form.isAlternativeSelectionDisabled(groupName)).isFalse();
        assertThat(form.getBatchRecipeHint())
                .isEqualTo("Техкарту визначено партією " + batch
                        + ", якщо треба використати іншу - вкажіть інший номер партії для цього запису");
        form.attachScreenshot("TC-UI-PROD-BATCH-001 — recipe locked by batch");

        var alternative = firstMap.getGroups().getFirst().getAlternativeResources().stream()
                .filter(item -> !Boolean.TRUE.equals(item.getIsDefault())).findFirst().orElseThrow();
        long productId = outputId(firstMap);
        var oldBatch = ProductionBatchAssertions.captureProducedBatch(apiExecutor, storageId, UserRole.ADMIN,
                productId, batch, "до зміни альтернативи");
        form.selectAlternativeResource(groupName, alternative.getResource().getName().trim()).fillAmount("1");
        String suggested = waitForIndexedBatch(form, productId);
        assertThat(suggested).isNotEqualTo(batch);
        assertThat(form.getSelectedTechMapLabel()).contains(firstMap.getName());
        form.attachScreenshot("TC-UI-PROD-BATCH-001 — інша партія для нової альтернативи");

        var saved = saveProduction(form, firstMap, suggested);
        assertThat(saved.getInput()).extracting(input -> input.getResource().getId())
                .contains(alternative.getResource().getId());
        var original = ProductionBatchAssertions.captureProducedBatch(apiExecutor, storageId, UserRole.ADMIN,
                productId, batch, "після зміни альтернативи");
        assertThat(original).isEqualTo(oldBatch);
        assertThat(ProductionBatchAssertions.captureProducedBatch(apiExecutor, storageId, UserRole.ADMIN,
                productId, suggested, "нова партія").amount()).isEqualTo(1.0);
    }

    @Test(priority = 11)
    @TestCaseId("TC-UI-PROD-BATCH-002")
    @Story("Empty batch keeps recipe editable")
    @Severity(SeverityLevel.CRITICAL)
    public void emptyBatchLeavesRecipeFieldsEditable() {
        String emptyBatch = ProductionDataFactory.uniqueBatchNumber();

        ProductionCreateFormPage form = openFormForProduct()
                .fillBatchNumber(emptyBatch)
                .waitForBatchRecipeUnlock();

        assertThat(form.isTechMapDisabled()).isFalse();
        assertThat(form.getBatchRecipeHint()).isBlank();
        form.attachScreenshot("TC-UI-PROD-BATCH-002 — empty batch editable");
    }

    @Test(priority = 12)
    @TestCaseId("TC-UI-PROD-BATCH-003")
    @Story("Switch from non-empty to empty batch")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Recipe values are retained as an editable starting copy when the new batch is empty.")
    public void switchingToEmptyBatchUnlocksAndRetainsRecipe() {
        String occupiedBatch = createAnchor(firstMap);
        String emptyBatch = ProductionDataFactory.uniqueBatchNumber();
        ProductionCreateFormPage form = openFormForProduct()
                .fillBatchNumber(occupiedBatch)
                .waitForBatchRecipeLock(occupiedBatch);

        form.fillBatchNumber(emptyBatch).waitForBatchRecipeUnlock();

        assertThat(form.getSelectedTechMapLabel()).contains(firstMap.getName());
        assertThat(form.getSelectedAlternativeResourceLabel(groupName)).contains(firstAlternativeName);
        assertThat(form.isAlternativeSelectionDisabled(groupName)).isFalse();
        form.attachScreenshot("TC-UI-PROD-BATCH-003 — retained recipe unlocked");
    }

    @Test(priority = 13)
    @TestCaseId("TC-UI-PROD-BATCH-004")
    @Story("Switch between two non-empty batches")
    @Severity(SeverityLevel.BLOCKER)
    public void switchingToAnotherNonEmptyBatchAppliesItsRecipe() {
        String firstBatch = createAnchor(firstMap);
        String secondBatch = createAnchor(secondMap);
        ProductionCreateFormPage form = openFormForProduct()
                .fillBatchNumber(firstBatch)
                .waitForBatchRecipeLock(firstBatch);

        form.fillBatchNumber(secondBatch).waitForBatchRecipeLock(secondBatch);

        assertThat(form.getSelectedTechMapLabel()).contains(secondMap.getName());
        assertThat(form.isTechMapDisabled()).isTrue();
        assertThat(form.getBatchRecipeHint()).contains(secondBatch);
        form.attachScreenshot("TC-UI-PROD-BATCH-004 — second batch recipe applied");
    }

    @Test(priority = 20)
    @TestCaseId("TC-UI-PROD-BATCH-005")
    @Story("Stored recipe and batch are immutable in edit form")
    @Severity(SeverityLevel.CRITICAL)
    public void editFormDisablesTechMapAndBatchNumber() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        ManufacturingItemResponse anchor = productionFixture.createAs(
                UserRole.PRIMARY_LOCATION_OWNER, storageId, firstMap, 1.0, batch);
        createdProductionIds.add(anchor.getId());

        ProductionUpdateFormPage form = new ProductionUpdateFormPage(page)
                .open(anchor.getId(), storageId);

        assertThat(form.isTechMapDisabled()).isTrue();
        assertThat(form.isBatchNumberDisabled()).isTrue();
        assertThat(form.getBatchNumber()).isEqualTo(batch);
        assertThat(form.hasImmutableBatchHint()).isTrue();
        form.attachScreenshot("TC-UI-PROD-BATCH-005 — immutable edit fields");
    }

    @Test(priority = 30)
    @TestCaseId("TC-UI-PROD-BATCH-006")
    @Story("Default batch number follows date, product and index")
    @Severity(SeverityLevel.NORMAL)
    @Description("Після вибору рецепта форма пропонує номер у форматі дата–ID ресурсу–індекс.")
    public void defaultBatchNumberIncludesSelectedProduct() {
        ProductionCreateFormPage form = new ProductionCreateFormPage(page).open().ensureShiftSelected();
        Locator batchInput = page.locator("label")
                .filter(new Locator.FilterOptions().setHasText("Номер партії"))
                .locator("xpath=following-sibling::input[1]").first();
        assertThat(batchInput.isEnabled()).isTrue();
        assertThat(batchInput.inputValue()).isBlank();
        form.selectProduct(productName);
        assertThat(form.getBatchNumber()).isBlank();
        form.selectTechMapById(firstMap.getId());
        waitForIndexedBatch(form, outputId(firstMap));
        form.attachScreenshot("TC-UI-PROD-BATCH-006 — дата, ресурс та індекс партії");
    }

    @Test(priority = 31)
    @TestCaseId("TC-UI-PROD-BATCH-007")
    @Story("Manually entered batch number survives product selection")
    @Severity(SeverityLevel.NORMAL)
    @Description("Вибір продукту й перемикання техкарт не замінюють номер партії, який керівник локації ввів вручну.")
    public void selectingProductKeepsManualBatchNumber() {
        ProductionCreateFormPage form = new ProductionCreateFormPage(page).open().ensureShiftSelected();
        Locator batchInput = page.locator("label")
                .filter(new Locator.FilterOptions().setHasText("Номер партії"))
                .locator("xpath=following-sibling::input[1]").first();
        String manualNumber = "manual-batch-" + System.currentTimeMillis() % 1_000_000;

        form.fillBatchNumber(manualNumber);
        assertThat(batchInput.inputValue()).isEqualTo(manualNumber);

        form.selectProduct(productName);
        assertThat(batchInput.inputValue()).isEqualTo(manualNumber);
        form.selectTechMapById(firstMap.getId());
        assertThat(form.getBatchNumber()).isEqualTo(manualNumber);
        form.selectTechMapById(secondMap.getId());
        assertThat(form.getBatchNumber()).isEqualTo(manualNumber);
        form.attachScreenshot("TC-UI-PROD-BATCH-007 — manual number survives map changes");
    }

    @Test(priority = 32)
    @TestCaseId("TC-UI-PROD-BATCH-008")
    @Story("Changing date regenerates batch number")
    @Severity(SeverityLevel.NORMAL)
    @Description("Після зміни дати форма замінює ручний номер автоматичним з новою датою, ID ресурсу та індексом.")
    public void changingDateRegeneratesBatchNumber() {
        ProductionCreateFormPage form = openFormForProduct();
        form.selectTechMapById(firstMap.getId());
        LocalDate changedDate = LocalDate.parse(form.getDate()).minusDays(1);
        String manualNumber = "manual-batch-" + System.currentTimeMillis() % 1_000_000;
        form.fillBatchNumber(manualNumber);
        assertThat(form.getBatchNumber()).isEqualTo(manualNumber);
        form.fillDate(changedDate.toString());
        assertThat(form.getDate()).isEqualTo(changedDate.toString());
        waitForIndexedBatch(form, outputId(firstMap));
        assertThat(form.getSelectedTechMapLabel()).contains(firstMap.getName());
        form.attachScreenshot("TC-UI-PROD-BATCH-008 — автономер для нової дати");
    }

    @Test(priority = 33)
    @TestCaseId("TC-UI-PROD-BATCH-009")
    @Story("Changing location updates only the suggested batch number")
    @Severity(SeverityLevel.NORMAL)
    @Description("Зміна робочої локації виключає зайняту партію іншої локації з пропозиції. Ручне значення залишається.")
    public void changingLocationPreservesManualBatchNumber() {
        ProductionCreateFormPage form = openFormForProduct();
        long productId = outputId(firstMap);
        String firstLocationNumber = batchPrefix(form, productId) + "91";
        createAnchor(firstMap, firstLocationNumber, LocalDate.parse(form.getDate()));
        form.selectTechMapById(firstMap.getId()).waitForBatchNumber(firstLocationNumber);

        AppSidebarPage sidebar = new AppSidebarPage(page);
        sidebar.selectWorkspaceByName(otherStorage.getName());
        page.waitForCondition(() -> !firstLocationNumber.equals(form.getBatchNumber()),
                new Page.WaitForConditionOptions().setTimeout(ConfigProvider.getUiTimeoutSeconds() * 1000L));
        assertThat(waitForIndexedBatch(form, productId)).isNotEqualTo(firstLocationNumber);

        String manualNumber = "manual-location-" + System.currentTimeMillis() % 1_000_000;
        form.fillBatchNumber(manualNumber);
        sidebar.selectWorkspaceByName(storageName);
        assertThat(form.getBatchNumber()).isEqualTo(manualNumber);
        attachScreenshot("TC-UI-PROD-BATCH-009 — location preserves manual number");
    }

    @Test(priority = 34)
    @TestCaseId("TC-UI-PROD-BATCH-010")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Для трьох карт існують окремі індексні партії. А→Б→В→А повертає номер відповідного збереженого рецепта.")
    public void switchingTechMapsReplacesSuffixWithoutAccumulation() {
        ProductionCreateFormPage form = openFormForProduct();
        String prefix = batchPrefix(form, outputId(firstMap));
        Map<Long, String> expectedByMap = Map.of(
                firstMap.getId(), prefix + "101",
                secondMap.getId(), prefix + "102",
                thirdMap.getId(), prefix + "103");
        LocalDate date = LocalDate.parse(form.getDate());
        for (TechnologicalMapResponse map : List.of(firstMap, secondMap, thirdMap)) {
            createAnchor(map, expectedByMap.get(map.getId()), date);
        }
        for (TechnologicalMapResponse map : List.of(firstMap, secondMap, thirdMap, firstMap, firstMap)) {
            String expected = expectedByMap.get(map.getId());
            form.selectTechMapById(map.getId()).waitForBatchNumber(expected);
            assertThat(form.getBatchNumber()).isEqualTo(expected);
        }
        form.attachScreenshot("TC-UI-PROD-BATCH-010 — своя партія для кожної техкарти");
    }

    @Test(priority = 35)
    @TestCaseId("TC-UI-PROD-BATCH-011")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Через UI зберегти А і Б за одну дату з різними індексами. GET підтверджує записи, партії та точне списання. Повтор А додається в його партію.")
    public void twoTechMapsOnSameDayPersistSeparateBatches() {
        long outputId = firstMap.getOutput().getFirst().getResource().getId();
        var before = ProductionStockAssertions.capture(apiExecutor, storageId, UserRole.ADMIN,
                createdResourceIds, "до трьох виготовлень");
        var otherBefore = ProductionStockAssertions.capture(apiExecutor, otherStorage.getId(), UserRole.ADMIN,
                createdResourceIds, "інша локація до виготовлень");
        List<ManufacturingItemResponse> saved = new ArrayList<>();
        for (TechnologicalMapResponse map : List.of(firstMap, secondMap, firstMap)) {
            ProductionCreateFormPage form = openFormForProduct().selectTechMapById(map.getId()).fillAmount("1");
            String suggested = waitForIndexedBatch(form, outputId);
            form.attachScreenshot("TC-UI-PROD-BATCH-011 — before save " + map.getId());
            saved.add(saveProduction(form, map, suggested));
        }
        assertThat(saved.get(0).getBatchNumber()).isNotEqualTo(saved.get(1).getBatchNumber())
                .isEqualTo(saved.get(2).getBatchNumber());
        assertThat(ProductionBatchAssertions.captureProducedBatch(apiExecutor, storageId, UserRole.ADMIN,
                outputId, saved.get(0).getBatchNumber(), "партія А").amount()).isEqualTo(2.0);
        assertThat(ProductionBatchAssertions.captureProducedBatch(apiExecutor, storageId, UserRole.ADMIN,
                outputId, saved.get(1).getBatchNumber(), "партія Б").amount()).isEqualTo(1.0);
        var after = ProductionStockAssertions.capture(apiExecutor, storageId, UserRole.ADMIN,
                createdResourceIds, "після виготовлень");
        Map<Long, Double> deltas = new java.util.LinkedHashMap<>();
        createdResourceIds.forEach(id -> deltas.put(id, 0.0));
        saved.forEach(item -> item.getInput().forEach(input ->
                deltas.merge(input.getResource().getId(), -input.getTotalAmount(), Double::sum)));
        deltas.put(outputId, 3.0);
        ProductionStockAssertions.assertDelta(before, after, deltas, outputId);
        var otherAfter = ProductionStockAssertions.capture(apiExecutor, otherStorage.getId(), UserRole.ADMIN,
                createdResourceIds, "інша локація після виготовлень");
        assertThat(otherAfter.amounts()).isEqualTo(otherBefore.amounts());
    }

    @Test(priority = 36)
    @TestCaseId("TC-UI-PROD-BATCH-012")
    @Severity(SeverityLevel.NORMAL)
    @Description("Перехід між продуктами з кількома та однією картою оновлює ID ресурсу в автоматичному номері.")
    public void singleTechMapAndProductChangeKeepCorrectNumber() {
        ProductionCreateFormPage form = openFormForProduct().selectTechMapById(firstMap.getId());
        waitForIndexedBatch(form, outputId(firstMap));
        form.selectProduct(singleMap.getOutput().getFirst().getResource().getName());
        waitForIndexedBatch(form, outputId(singleMap));
        form.selectProduct(productName).selectTechMapById(secondMap.getId());
        waitForIndexedBatch(form, outputId(secondMap));
        form.attachScreenshot("TC-UI-PROD-BATCH-012 — номер для поточного продукту");
    }

    private static long outputId(TechnologicalMapResponse map) {
        return map.getOutput().getFirst().getResource().getId();
    }

    private static String batchPrefix(ProductionCreateFormPage form, long productId) {
        return LocalDate.parse(form.getDate()).format(BATCH_DATE) + "-" + productId + "-";
    }

    private String waitForIndexedBatch(ProductionCreateFormPage form, long productId) {
        Pattern indexedBatch = Pattern.compile(Pattern.quote(batchPrefix(form, productId)) + "[1-9][0-9]{0,8}");
        page.waitForCondition(() -> indexedBatch.matcher(form.getBatchNumber()).matches(),
                new Page.WaitForConditionOptions().setTimeout(ConfigProvider.getUiTimeoutSeconds() * 1000L));
        return form.getBatchNumber();
    }

    private ManufacturingItemResponse saveProduction(ProductionCreateFormPage form, TechnologicalMapResponse map,
                                                       String batchNumber) {
        var response = form.submitAndCapture();
        assertThat(response.ok()).as(response.text()).isTrue();
        List<ManufacturingItemResponse> items = io.restassured.path.json.JsonPath.from(response.text())
                .getList("", ManufacturingItemResponse.class);
        items.forEach(item -> createdProductionIds.add(item.getId()));
        assertThat(items).hasSize(1);
        ManufacturingItemResponse saved = productionFixture.getById(UserRole.ADMIN, items.getFirst().getId(), storageId);
        assertThat(saved.getBatchNumber()).isEqualTo(batchNumber);
        assertThat(saved.getTechnologicalMap().getId()).isEqualTo(map.getId());
        assertThat(saved.getProduct().getId()).isEqualTo(outputId(map));
        return saved;
    }

    private ProductionCreateFormPage openFormForProduct() {
        return new ProductionCreateFormPage(page).open()
                .ensureShiftSelected()
                .selectProduct(productName);
    }

    private String createAnchor(TechnologicalMapResponse map) {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        createAnchor(map, batch, LocalDate.now());
        return batch;
    }

    private void createAnchor(TechnologicalMapResponse map, String batch, LocalDate date) {
        ManufacturingItemResponse anchor = productionFixture.createAs(
                UserRole.PRIMARY_LOCATION_OWNER, storageId, map, 1.0, batch, date);
        createdProductionIds.add(anchor.getId());
    }

    private void injectRoleSession(UserRole role, long selectedStorageId) {
        injectSessionCookies(cachedSessionCookies(role), sessionCookieDomain());
        injectWorkspaceView(role, selectedStorageId);
    }
}
