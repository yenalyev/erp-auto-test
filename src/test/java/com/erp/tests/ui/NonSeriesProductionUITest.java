package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.non_series_production.NonSeriesProductionDataFactory;
import com.erp.enums.NonSeriesProductionStatus;
import com.erp.enums.UserRole;
import com.erp.fixtures.NonSeriesProductionFixture;
import com.erp.models.query.NonSeriesProductionQuery;
import com.erp.pages.NonSeriesProductionFormPage;
import com.erp.pages.NonSeriesProductionListPage;
import com.erp.test_context.ContextKey;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.erp.models.response.NonSeriesProductionResponse;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI tests for Non-Series Production (/non-series-production).
 */
@Slf4j
@Epic("Non-Series Production")
@Feature("Non-Series Production UI")
public class NonSeriesProductionUITest extends BaseUITest {

    /** Minimum stock for 2 units at >75% consumption (integer math). */
    private static final double MIN_STOCK_FOR_TWO_UNITS_TEST = 6.0;
    private static final double MIN_STOCK_USAGE_RATIO = 0.75;

    private NonSeriesProductionFixture fixture;
    private String resourceName;
    private double seededStock;
    private long storageId;
    private Long resourceId;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();

        fixture = new NonSeriesProductionFixture(testContext, apiExecutor);
        fixture.prepareContext();

        resourceName = testContext.get(ContextKey.NON_SERIES_RESOURCE_NAME);
        resourceId = testContext.get(ContextKey.NON_SERIES_RESOURCE_ID);
        storageId = ConfigProvider.getPrimaryTestLocationId();

        log.info("Injecting the generated location owner's session cookies into BrowserContext");
        Map<String, String> cookies = getPlaywrightSessionProvider()
                .getSession(UserRole.PRIMARY_LOCATION_OWNER.getUsername(), UserRole.PRIMARY_LOCATION_OWNER.getPassword());

        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];

        injectSessionCookies(cookies, domain);
        browserContext.addInitScript(
                "localStorage.setItem('selectedStorageId', '" + storageId + "');");
        log.info("Generated location owner session injected — domain: {}, storageId: {}", domain, storageId);
    }

    @BeforeMethod(alwaysRun = true)
    public void refreshStockSnapshot() {
        seededStock = fixture.getResourceStock(storageId, resourceId);
    }

    @Test(priority = 20)
    @TestCaseId("TC-UI-NSP-001")
    @Story("Create and edit non-series production")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            PRIMARY_LOCATION_OWNER створює 1 од. несерійного виробництва з повною витратою сировини,
            перевіряє запис у журналі й редагує опис при нульовому залишку.
            """)
    public void createAndCompleteNonSeriesProduction() {
        final String productName = NonSeriesProductionDataFactory.uniqueProductName();
        final double usagePerUnit = seededStock;
        final String trimmedResourceName = trimmedResourceName();

        log.info("TC-UI-NSP-001: product={}, resource={}, usagePerUnit={}, stock={}",
                productName, trimmedResourceName, usagePerUnit, seededStock);

        runCreateAndEditFlow(
                productName, 1, usagePerUnit, trimmedResourceName, "TC-UI-NSP-001");
    }

    @Test(priority = 10)
    @TestCaseId("TC-UI-NSP-002")
    @Story("Create and edit non-series production — two units")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            PRIMARY_LOCATION_OWNER створює 2 од. несерійного виробництва.
            Цілісна витрата сировини на одиницю: загальне списання > 75% запасу.
            Далі — перевірка журналу, редагування опису і звірка залишків.
            """)
    public void createTwoUnitsWithMajorStockConsumptionAndComplete() {
        final int productAmount = 2;
        final double availableStock = seededStock;

        assertThat(availableStock)
                .as("На складі має бути достатньо сировини для тесту (мін. %.0f)", MIN_STOCK_FOR_TWO_UNITS_TEST)
                .isGreaterThanOrEqualTo(MIN_STOCK_FOR_TWO_UNITS_TEST);

        final long usagePerUnit = NonSeriesProductionDataFactory.usagePerUnitForStockUsageAbove(
                availableStock, productAmount, MIN_STOCK_USAGE_RATIO);
        final String productName = NonSeriesProductionDataFactory.uniqueProductName();
        final String trimmedResourceName = trimmedResourceName();
        final long stockUnits = (long) Math.floor(availableStock);
        final long totalUsage = productAmount * usagePerUnit;

        assertThat(totalUsage)
                .as("Загальна витрата має бути більше 75%% запасу")
                .isGreaterThan((long) Math.floor(stockUnits * MIN_STOCK_USAGE_RATIO));
        assertThat(totalUsage)
                .as("Загальна витрата не повинна перевищувати запас")
                .isLessThanOrEqualTo(stockUnits);

        log.info("TC-UI-NSP-002: product={}, resource={}, units={}, usagePerUnit={}, stock={}, totalUsage={}",
                productName, trimmedResourceName, productAmount, usagePerUnit, availableStock, totalUsage);

        Allure.parameter("productAmount", productAmount);
        Allure.parameter("availableStock", availableStock);
        Allure.parameter("usagePerUnit", usagePerUnit);
        Allure.parameter("totalUsage", totalUsage);

        runCreateAndEditFlow(
                productName, productAmount, usagePerUnit, trimmedResourceName, "TC-UI-NSP-002");
    }

    @Test(priority = 15)
    @TestCaseId({
            "TC-UI-NSP-004",
            "TC-NON-SER-MAN-008"
    })
    @Story("Create non-series production without resources")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            PRIMARY_LOCATION_OWNER створює несерійне виробництво без додавання сировини (AC-06, TC-NON-SER-MAN-008).
            Перед тестом фіксуємо залишки на складі через API; після — перевіряємо запис у журналі
            і що залишки не змінились.
            """)
    public void createWithoutResourcesLeavesStockUnchanged() {
        final String productName = NonSeriesProductionDataFactory.uniqueProductName();
        final Map<Long, Double> stockBefore = fixture.getInventorySnapshot(storageId);

        assertThat(stockBefore)
                .as("На складі має бути хоча б один ресурс для перевірки незмінності залишків")
                .isNotEmpty();

        Allure.parameter("stockSnapshotBefore", stockBefore);
        log.info("TC-UI-NSP-004: product={}, stockSnapshot={}", productName, stockBefore);

        NonSeriesProductionListPage listPage = new NonSeriesProductionListPage(page);

        Allure.step("Відкрити журнал несерійного виробництва", () -> {
            listPage.open();
            listPage.attachScreenshot("TC-UI-NSP-004 — list initial");
        });

        NonSeriesProductionFormPage createForm = Allure.step(
                "Створити виріб без використаної сировини", () -> {
                    NonSeriesProductionFormPage form = listPage.clickNewItem();
                    form.selectProductWithoutStock().fillProductName(productName)
                            .setProductAmount(1)
                            .setWorkerQty(2);
                    form.attachScreenshot("TC-UI-NSP-004 — create form before save");
                    return form;
                });

        final NonSeriesProductionListPage listAfterCreate = Allure.step("Зберегти новий виріб", () -> {
            NonSeriesProductionListPage saved = createForm.saveProduct();
            assertThat(saved.isOnListPage())
                    .as("Після створення має бути редирект на /non-series-production")
                    .isTrue();
            return saved;
        });

        Allure.step("Перевірити, що виріб є в журналі", () -> {
            listAfterCreate.filterByProduct(productName);
            listAfterCreate.attachScreenshot("TC-UI-NSP-004 — list after create");

            assertThat(listAfterCreate.isProductVisible(productName))
                    .as("Виріб '%s' має з'явитися в журналі", productName)
                    .isTrue();
        });

        Allure.step("Перевірити запис через API і відсутність використаної сировини", () -> {
            NonSeriesProductionResponse created = fixture.findByProduct(productName);
            assertThat(created.getId()).isNotNull();
            assertThat(created.getAmount()).isEqualByComparingTo(BigDecimal.ONE);
            assertThat(created.getStatus()).isNull();
            assertThat(created.getResourceUsageList())
                    .as("Несерійне виробництво без сировини має мати порожній список витрат")
                    .isEmpty();

            Allure.parameter("createdId", created.getId());
        });

        Allure.step("Перевірити, що залишки на складі не змінились", () -> {
            fixture.assertInventoryUnchanged(storageId, stockBefore);
        });

        Allure.parameter("User", UserRole.PRIMARY_LOCATION_OWNER.getUsername());
        Allure.parameter("Product", productName);
        Allure.parameter("URL", listAfterCreate.currentUrl());

        log.info("TC-UI-NSP-004 PASSED — url: {}", listAfterCreate.currentUrl());
    }

    @Test(priority = 5)
    @TestCaseId("TC-UI-NSP-003")
    @Story("Total volume display")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після застосування фільтрів «Пошук виробу» та «Статус» UI показує «Загальний об'єм: N од»,
            де N збігається з GET /non-series-production/total для тих самих параметрів.
            """)
    public void displayedTotalVolumeMatchesApiWithFilters() {
        final String searchPrefix = NonSeriesProductionDataFactory.uniqueProductSearchPrefix();
        fixture.ensureStockAtLeast(storageId, resourceId, 20.0);

        Allure.step("Підготувати тестові записи через API", () -> {
            fixture.createAs(
                    UserRole.PRIMARY_LOCATION_OWNER,
                    NonSeriesProductionStatus.IN_PROGRESS,
                    searchPrefix + "-A",
                    2,
                    resourceId,
                    1.0);
            fixture.createAs(
                    UserRole.PRIMARY_LOCATION_OWNER,
                    NonSeriesProductionStatus.DONE,
                    searchPrefix + "-B",
                    3,
                    resourceId,
                    1.0);
            Allure.parameter("productSearch", searchPrefix);
        });

        NonSeriesProductionQuery query = NonSeriesProductionQuery.builder()
                .storageId(storageId)
                .productSearch(searchPrefix)
                .build();
        final BigDecimal expectedTotal = fixture.getTotalAmount(query);

        NonSeriesProductionListPage listPage = new NonSeriesProductionListPage(page);

        Allure.step("Відкрити журнал і застосувати фільтри", () -> {
            listPage.open();
            listPage.filterByProduct(searchPrefix);
            listPage.attachScreenshot("TC-UI-NSP-003 — filtered list with total");
        });

        Allure.step("Перевірити «Загальний об'єм» на UI проти API", () -> {
            listPage.waitForDisplayedTotalVolume(expectedTotal);

            assertThat(listPage.getDisplayedTotalVolume())
                    .as("UI total for productSearch='%s'", searchPrefix)
                    .isEqualByComparingTo(expectedTotal);
            assertThat(expectedTotal)
                    .as("Очікуваний об'єм для підготовлених даних")
                    .isEqualByComparingTo(BigDecimal.valueOf(5));

            Allure.parameter("expectedTotal", expectedTotal);
            Allure.parameter("displayedTotal", listPage.getDisplayedTotalVolume());
        });

        log.info("TC-UI-NSP-003 PASSED — expected={}, displayed={}",
                expectedTotal, listPage.getDisplayedTotalVolume());
    }

    private void runCreateAndEditFlow(String productName,
                                                   int productAmount,
                                                   double usagePerUnit,
                                                   String trimmedResourceName,
                                                   String testId) {
        NonSeriesProductionListPage listPage = new NonSeriesProductionListPage(page);

        Allure.step("Відкрити журнал несерійного виробництва", () -> {
            listPage.open();
            listPage.attachScreenshot(testId + " — list initial");
        });

        NonSeriesProductionFormPage createForm = Allure.step(
                "Створити виріб з використаною сировиною", () -> {
                    NonSeriesProductionFormPage form = listPage.clickNewItem();
                    form.selectProductWithoutStock().fillProductName(productName)
                            .setProductAmount(productAmount)
                            .setWorkerQty(2)
                            .addResourceUsage(trimmedResourceName, usagePerUnit);
                    form.attachScreenshot(testId + " — create form before save");
                    return form;
                });

        final NonSeriesProductionListPage listAfterCreate = Allure.step("Зберегти новий виріб", () -> {
            NonSeriesProductionListPage saved = createForm.saveProduct();
            assertThat(saved.isOnListPage())
                    .as("Після створення має бути редирект на /non-series-production")
                    .isTrue();
            return saved;
        });

        Allure.step("Перевірити, що виріб є в журналі", () -> {
            listAfterCreate.filterByProduct(productName);
            listAfterCreate.attachScreenshot(testId + " — list after create");

            assertThat(listAfterCreate.isProductVisible(productName))
                    .as("Виріб '%s' має з'явитися в журналі", productName)
                    .isTrue();
        });

        NonSeriesProductionFormPage editForm = Allure.step(
                "Відкрити несерійне виробництво для редагування (кнопка «Редагувати»)", () -> {
                    NonSeriesProductionFormPage form = listAfterCreate.clickEditForProduct(productName);
                    assertThat(form.isEditMode())
                            .as("Має відкритися форма редагування")
                            .isTrue();
                    return form;
                });

        Allure.step("Перевірити «доступно» у блоці «Використана сировина на одиницю» "
                + "(витрата на це НСВ + залишок API)", () -> {
            double apiInventoryAmount = fixture.getResourceStock(storageId, resourceId);
            double consumedForProduction = usagePerUnit * productAmount;
            double expectedAvailable = consumedForProduction + apiInventoryAmount;
            double uiDisplayedAvailable = editForm.getDisplayedAvailableQuantity(trimmedResourceName);

            Allure.parameter("consumedForProduction", consumedForProduction);
            Allure.parameter("apiInventoryAmount", apiInventoryAmount);
            Allure.parameter("expectedAvailable", expectedAvailable);
            Allure.parameter("uiDisplayedAvailable", uiDisplayedAvailable);
            Allure.parameter("uiMinusExpectedDelta", uiDisplayedAvailable - expectedAvailable);

            editForm.assertDisplayedAvailableMatchesConsumedPlusInventory(
                    trimmedResourceName, consumedForProduction, apiInventoryAmount);
            editForm.attachScreenshot(testId + " — edit form resource availability");
        });

        String updatedDescription = testId + " — змінений опис " + productName;
        double stockAfterCreate = fixture.getResourceStock(storageId, resourceId);
        assertThat(stockAfterCreate).isCloseTo(seededStock - usagePerUnit * productAmount,
                org.assertj.core.api.Assertions.within(0.01));
        Allure.step("Оновити опис виробу", () -> {
            editForm.fillDescription(updatedDescription);
            editForm.attachScreenshot(testId + " — edit form before save");
        });

        final NonSeriesProductionListPage listAfterUpdate = Allure.step(
                "Перевірити активність кнопки «Зберегти виріб» і зберегти зміни", () -> {
                    editForm.assertSaveButtonPresent();
                    NonSeriesProductionListPage saved = editForm.saveProduct();
                    assertThat(saved.isOnListPage())
                            .as("Після редагування має бути редирект на /non-series-production")
                            .isTrue();
                    return saved;
                });

        Allure.step("Перевірити журнал, збережений опис і залишки", () -> {
            listAfterUpdate.filterByProduct(productName);
            assertThat(listAfterUpdate.isProductVisible(productName)).isTrue();
            var updated = fixture.findByProduct(productName);
            assertThat(updated.getDescription()).isEqualTo(updatedDescription);
            assertThat(updated.getStatus()).isNull();
            assertThat(fixture.getResourceStock(storageId, resourceId))
                    .isCloseTo(stockAfterCreate, org.assertj.core.api.Assertions.within(0.01));
            listAfterUpdate.attachScreenshot(testId + " — list after update");
        });

        Allure.parameter("User", UserRole.PRIMARY_LOCATION_OWNER.getUsername());
        Allure.parameter("Product", productName);
        Allure.parameter("Resource", trimmedResourceName);
        Allure.parameter("URL", listAfterUpdate.currentUrl());

        log.info("{} PASSED — url: {}", testId, listAfterUpdate.currentUrl());
    }

    private String trimmedResourceName() {
        return resourceName == null ? "" : resourceName.trim();
    }
}
