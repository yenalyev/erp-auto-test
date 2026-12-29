package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.LocationProfile;
import com.erp.enums.StorageTechnologicalMapMode;
import com.erp.enums.UserRole;
import com.erp.fixtures.LocationProfileFixture;
import com.erp.fixtures.ProductionFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.ResourceTrackerActorScope;
import com.erp.fixtures.TechnologicalMapFixture;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.request.TechnologicalMapRequest;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.PagedResourceRelocationViewerResponse;
import com.erp.models.response.ResourceRelocationSumViewerResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.ResourceRelocationViewerPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.UiDownloadAssertions;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

/**
 * UI coverage for an isolated user with the built-in Resource Viewer role — sidebar smoke + journal search/sum.
 */
@Slf4j
@Epic("Resource Viewer")
@Feature("UI — Відстеження ресурсів")
public class ResourceViewerUiTest extends BaseUITest {

    private static final String SIDEBAR_LABEL = "Відстеження ресурсів";
    private static final double ALC_PER_UNIT = 2.0;
    private static final double PRODUCE_AMOUNT = 5.0;
    private static final double RELOCATE_AMOUNT = 5.0;
    private static final double STOCK_PAD = 100.0;

    private TechnologicalMapFixture techMapFixture;
    private ProductionFixture productionFixture;
    private RelocationFixture relocationFixture;
    private ResourceFixture resourceFixture;
    private LocationProfileFixture locationProfileFixture;
    private ResourceTrackerActorScope trackerActorScope;

    private Long productionStorageId;
    private Long receiverUnitId;
    private String receiverUnitName;
    private Long receiverParentId;
    private String receiverParentName;
    private TechnologicalMapResponse techMap;
    private ResourceResponse alcohol;
    private ResourceResponse product;
    private Long trackingCategoryId;
    private double expectedAlcoholSum;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();

        productionFixture = new ProductionFixture(testContext, apiExecutor);
        techMapFixture = productionFixture.getTechMapFixture();
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        locationProfileFixture = new LocationProfileFixture(testContext, apiExecutor);

        techMapFixture.prepareContext();
        resourceFixture.prepareContext();
        relocationFixture.prepareContext();

        productionStorageId = locationProfileFixture
                .create(LocationProfile.TSUK_PRODUCTION, 1)
                .locations().getFirst().getId();
        var receivers = locationProfileFixture.create(LocationProfile.BATTALION_WARENHAUSE_UNIT, 1);
        var receiver = receivers.locations().getFirst();
        receiverParentId = receivers.parent().getId();
        receiverParentName = receivers.parent().getName();
        receiverUnitId = receiver.getId();
        receiverUnitName = receiver.getName();
        techMapFixture.setMode(productionStorageId, StorageTechnologicalMapMode.EDIT_ALLOWED);

        String suffix = String.valueOf(System.currentTimeMillis());
        trackingCategoryId = resolveTrackingCategoryId();
        alcohol = resourceFixture.createUniqueResource(
                "UI-RVW-ALC-" + suffix,
                trackingCategoryId);
        product = resourceFixture.createUniqueResource(
                "UI-RVW-P-" + suffix,
                trackingCategoryId);

        TechnologicalMapRequest request = TechnologicalMapDataFactory
                .createProductionMapWithStorages(
                        "UI-RVW-BOM",
                        List.of(new ResourceUsageRequest(alcohol.getId(), ALC_PER_UNIT)),
                        List.of(new ResourceUsageRequest(product.getId(), 1.0)),
                        Set.of(productionStorageId))
                .build();
        techMap = techMapFixture.createTechMapWithRequest(UserRole.ADMIN, request);

        productionFixture.ensureStockForTechMapInputs(productionStorageId, techMap, STOCK_PAD);
        ManufacturingItemResponse produced = productionFixture.createWithUniqueBatch(
                UserRole.ADMIN, productionStorageId, techMap, PRODUCE_AMOUNT);
        relocationFixture.createSendWithBatch(
                UserRole.ADMIN,
                productionStorageId,
                receiverUnitId,
                product.getId(),
                RELOCATE_AMOUNT,
                produced.getBatchNumber(),
                true);
        expectedAlcoholSum = RELOCATE_AMOUNT * ALC_PER_UNIT;

        trackerActorScope = new ResourceTrackerActorScope(testContext, apiExecutor, getPlaywrightSessionProvider());
        injectResourceViewerSession();
    }

    @AfterClass(alwaysRun = true)
    public void teardown() {
        if (techMap != null && techMapFixture != null && productionStorageId != null) {
            try {
                techMapFixture.deactivateTechMap(UserRole.ADMIN, techMap.getId(), productionStorageId);
            } catch (RuntimeException e) {
                log.warn("Tech map deactivate failed: {}", e.getMessage());
            }
            try {
                techMapFixture.setMode(productionStorageId, StorageTechnologicalMapMode.READ_ONLY);
            } catch (RuntimeException e) {
                log.warn("Restore READ_ONLY failed: {}", e.getMessage());
            }
        }
        if (locationProfileFixture != null) {
            locationProfileFixture.cleanup();
        }
        try {
            if (resourceFixture != null) {
                if (alcohol != null) resourceFixture.deactivate(UserRole.ADMIN, alcohol.getId());
                if (product != null) resourceFixture.deactivate(UserRole.ADMIN, product.getId());
            }
        } finally {
            if (trackerActorScope != null) trackerActorScope.release();
        }
    }

    @Test(priority = 10)
    @TestCaseId("TC-UI-RVW-001")
    @Story("Sidebar smoke for Resource Viewer")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Динамічний RESOURCE_VIEWER: у sidebar видимий пункт «Відстеження ресурсів»;
            сторінка /resources-viewer/relocation відкривається з h1 журналу.
            """)
    public void resourceViewerSidebarAndPageOpen() {
        ResourceRelocationViewerPage viewer = Allure.step(
                "Відкрити журнал через URL",
                () -> new ResourceRelocationViewerPage(page).open());
        assertThat(viewer.isLoaded()).isTrue();
        assertThat(viewer.areSearchControlsVisible())
                .as("на сторінці доступні фільтри та кнопка пошуку")
                .isTrue();
        assertThat(viewer.isJournalAreaVisible())
                .as("на сторінці доступна область журналу")
                .isTrue();
        viewer.attachScreenshot("TC-UI-RVW-001 — page loaded");

        AppSidebarPage sidebar = new AppSidebarPage(page);
        Allure.step("Перевірити sidebar Resource Viewer", () -> {
            assertThat(sidebar.isSidebarVisible()).isTrue();
            assertThat(sidebar.isNavItemVisible(SIDEBAR_LABEL))
                    .as("Resource Viewer має бачити «Відстеження ресурсів»")
                    .isTrue();
        });
    }

    @Test(priority = 20)
    @TestCaseId("TC-UI-RVW-002")
    @Story("Search shows table and summary matching API")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після вибору Alcohol + конкретного зовнішнього отримувача + Шукати:
            картка «Сумарно переміщено» збігається з sums з GET /relocations;
            у таблиці видно назви Alcohol / Product.
            """)
    public void resourceViewerSearchMatchesApiSum() {
        double apiSum = fetchApiSum(alcohol.getId());
        assertThat(apiSum).isCloseTo(expectedAlcoholSum, within(0.001));

        ResourceRelocationViewerPage viewer = Allure.step(
                "Відкрити viewer і виконати пошук",
                () -> {
                    ResourceRelocationViewerPage pageObject = new ResourceRelocationViewerPage(page).open()
                            .restoreResourceFilters(
                                    Map.of(alcohol.getId(), alcohol.getName()),
                                    receiverUnitId,
                                    receiverUnitName);
                    pageObject.waitForJournalRowCount(product.getName(), 1);
                    return pageObject;
                });

        viewer.attachScreenshot("TC-UI-RVW-002 — after search");

        Allure.step("Картка «Сумарно переміщено»", () -> {
            assertThat(viewer.isSummaryCardVisible()).isTrue();
            Double uiAmount = viewer.summaryAmountForResource(alcohol.getName());
            assertThat(uiAmount)
                    .as("UI sum для Alcohol має збігатися з API")
                    .isNotNull()
                    .isCloseTo(apiSum, within(0.05));
        });

        Allure.step("Таблиця містить Alcohol і Product", () -> {
            assertThat(viewer.journalRowCountContaining(product.getName()))
                    .as("фізичне переміщення продукту показане рівно один раз")
                    .isEqualTo(1);
            assertThat(viewer.journalRowContainsAll(
                    product.getName(), alcohol.getName(), "10"))
                    .as("єдиний рядок містить продукт, компонент і 10 одиниць компонента")
                    .isTrue();
        });
    }

    @Test(priority = 30)
    @TestCaseId("TC-UI-RVW-003")
    @Story("Excel export uses current Resource Viewer filters")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Excel використовує застосоване дерево отримувачів; незастосоване виключення дитини не змінює експорт")
    public void resourceViewerExportsCurrentFilteredResult() {
        ResourceRelocationViewerPage viewer = new ResourceRelocationViewerPage(page).open()
                .restoreResourceFilters(
                        Map.of(alcohol.getId(), alcohol.getName()),
                        receiverParentId,
                        receiverParentName)
                .waitForJournalRowCount(product.getName(), 1);
        viewer.selectReceiver(receiverUnitName); // draft exclusion, before Search
        viewer.attachScreenshot("TC-UI-RVW-003 — draft exclusion before export");
        var download = new ResourceRelocationViewerPage.ExportDownloadResult[1];
        var exportRequest = page.waitForRequest(r -> r.url().contains("/resources-viewer/export"),
                () -> download[0] = Allure.step("Завантажити Excel застосованого пошуку", viewer::exportCurrentResult));
        String query = URLDecoder.decode(exportRequest.url(), StandardCharsets.UTF_8);
        assertThat(query).contains("receiverIds=" + receiverParentId, "resourceIds=" + alcohol.getId())
                .doesNotContain("excludedReceiverIds=", "receiverIds=-");
        UiDownloadAssertions.assertNonEmptyXlsx(
                download[0].path(), download[0].sizeBytes(), "Resource Viewer Excel");
    }

    @Test(priority = 40)
    @TestCaseId("TC-UI-RVW-004")
    @Story("Category-only grouping removes duplicate movement rows")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Для пошуку лише за категорією перемикач групування доступний і ввімкнений
            за замовчуванням; готовий виріб та його компонент зі спільної категорії
            дають один рядок фізичного переміщення з позначкою «Згруповано».
            """)
    public void categoryOnlySearchGroupsProductAndComponentIntoOneMovementRow() {
        ResourceRelocationViewerPage viewer = new ResourceRelocationViewerPage(page).open()
                .restoreCategoryFilter(trackingCategoryId, receiverUnitId, receiverUnitName);

        assertThat(viewer.isLowestComponentGroupingEnabled()).isTrue();
        assertThat(viewer.isLowestComponentGroupingChecked()).isTrue();

        viewer.waitForJournalRowCount(product.getName(), 1);
        viewer.attachScreenshot("TC-UI-RVW-004 — category grouping");

        assertThat(viewer.journalRowCountContaining(product.getName()))
                .as("category-only пошук не дублює фізичне переміщення")
                .isEqualTo(1);
        assertThat(viewer.journalRowContainsAll(product.getName(), alcohol.getName()))
                .isTrue();
        assertThat(viewer.journalRowHasGroupedMark(product.getName()))
                .as("UI пояснює, що один з рівнів BOM було згорнуто")
                .isTrue();
    }

    @Test(priority = 50)
    @TestCaseId("TC-UI-RVW-005")
    @Story("Explicit product and semi-finished selection shows both decompositions")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Якщо явно вибрані готовий виріб і його напівфабрикат, перемикач category-only
            grouping вимкнений, а таблиця показує обидва логічні представлення relocation.
            """)
    public void explicitProductAndComponentSelectionShowsBothDecompositions() {
        ResourceRelocationViewerPage viewer = new ResourceRelocationViewerPage(page).open()
                .restoreResourceFilters(
                        Map.of(
                                product.getId(), product.getName(),
                                alcohol.getId(), alcohol.getName()),
                        receiverUnitId,
                        receiverUnitName);

        assertThat(viewer.isLowestComponentGroupingEnabled())
                .as("явний вибір ресурсів вимикає category-only grouping")
                .isFalse();

        viewer.waitForJournalRowCount(product.getName(), 2);
        viewer.attachScreenshot("TC-UI-RVW-005 — explicit product and component");

        assertThat(viewer.journalRowCountContaining(product.getName()))
                .as("декомпозиція готового виробу та явно вибраний рівень показані окремо")
                .isEqualTo(2);
        assertThat(viewer.tableContainsText(alcohol.getName())).isTrue();
        assertThat(viewer.groupedMarkCountInRows(product.getName()))
                .as("явно вибрані рівні не позначаються як згорнуті")
                .isZero();
    }

    @Test(priority = 60)
    @TestCaseId("TC-UI-RVW-006")
    @Story("Receiver tree roots and default selection")
    @Severity(SeverityLevel.CRITICAL)
    @Description("RESOURCE_VIEWER бачить дерево Отримувачі з трьома групами; за замовчуванням вибрано ПМ 414")
    public void receiverTreeHasUnitGroups() {
        ResourceRelocationViewerPage viewer = new ResourceRelocationViewerPage(page).open().clearFilters();
        assertThat(viewer.receiverRootNames()).containsExactly("ПМ 414", "СБС без ПМ 414", "Інші");
        assertThat(viewer.savedFilters().get("selectedReceivers")).isEqualTo(List.of(-1));
        assertThat(page.locator("#isPm414, #isSbs, #isOthers").count()).isZero();
        viewer.attachScreenshot("TC-UI-RVW-006 — receiver tree roots");
    }

    @Test(priority = 70)
    @TestCaseId("TC-UI-RVW-007")
    @Story("Roots and individual receivers can be combined")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Дерево дозволяє спільний вибір ПМ 414 і конкретного отримувача з групи Інші; запит передає unit414Pm та receiverIds")
    public void receiverTreeCombinesGroupAndStorage() {
        ResourceRelocationViewerPage viewer = new ResourceRelocationViewerPage(page).open()
                .restoreResourceOnlyFilter(alcohol.getId(), alcohol.getName())
                .selectReceiver("ПМ 414").selectReceiver(receiverUnitName);
        assertThat(viewer.savedFilters().get("selectedReceivers"))
                .isEqualTo(List.of(-1, receiverUnitId.intValue()));
        String query = searchUrl(viewer);
        assertThat(query).contains("unit414Pm=ПМ 414", "receiverIds=" + receiverUnitId)
                .doesNotContain("unitsOther=", "unitSbsExcept414Pm=", "excludedReceiverIds=", "receiverIds=-");
        viewer.waitForJournalRowCount(product.getName(), 1);
        viewer.attachScreenshot("TC-UI-RVW-007 — group and individual receiver");
    }

    @Test(priority = 80)
    @TestCaseId("TC-UI-RVW-008")
    @Story("Exclude and restore a descendant of a selected receiver")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Вибір батька включає дочірнього отримувача; повторний клік по дочірньому виключає його через excludedReceiverIds; Повернути відновлює дані")
    public void receiverTreeExcludesAndRestoresDescendant() {
        ResourceRelocationViewerPage viewer = new ResourceRelocationViewerPage(page).open()
                .restoreResourceOnlyFilter(alcohol.getId(), alcohol.getName())
                .selectReceiver(receiverParentName);
        searchUrl(viewer);
        viewer.waitForJournalRowCount(product.getName(), 1);
        assertThat(viewer.summaryAmountForResource(alcohol.getName())).isCloseTo(expectedAlcoholSum, within(0.05));

        viewer.selectReceiver(receiverUnitName);
        assertThat(viewer.savedFilters().get("selectedReceivers")).isEqualTo(List.of(receiverParentId.intValue()));
        assertThat(viewer.savedFilters().get("excludedReceivers")).isEqualTo(List.of(receiverUnitId.intValue()));
        String query = searchUrl(viewer);
        assertThat(query).contains("receiverIds=" + receiverParentId, "excludedReceiverIds=" + receiverUnitId);
        viewer.waitForJournalRowCount(product.getName(), 0);
        assertThat(viewer.summaryAmountForResource(alcohol.getName())).isNull();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("resource-viewer-empty"))
                .containsText("Переміщень за обраний період немає");
        viewer.attachScreenshot("TC-UI-RVW-008 — descendant excluded");

        page.reload();
        viewer.waitForLoaded();
        assertThat(viewer.savedFilters().get("excludedReceivers")).isEqualTo(List.of(receiverUnitId.intValue()));
        viewer.returnExcludedReceiver(receiverUnitName);
        assertThat(searchUrl(viewer)).doesNotContain("excludedReceiverIds=");
        viewer.waitForJournalRowCount(product.getName(), 1);
        assertThat(viewer.summaryAmountForResource(alcohol.getName())).isCloseTo(expectedAlcoholSum, within(0.05));
        viewer.attachScreenshot("TC-UI-RVW-008 — descendant restored");
    }

    @Test(priority = 90)
    @TestCaseId("TC-UI-RVW-009")
    @Story("Receiver reset and full filter clear")
    @Severity(SeverityLevel.NORMAL)
    @Description("Скинути в дереві прибирає вибір і виключення; Очистити повертає ПМ 414, поточний місяць і порожні фільтри")
    public void clearingRestoresDefaultReceiverTree() {
        ResourceRelocationViewerPage viewer = new ResourceRelocationViewerPage(page).open()
                .restoreResourceOnlyFilter(alcohol.getId(), alcohol.getName())
                .selectReceiver(receiverParentName).selectReceiver(receiverUnitName);
        viewer.resetReceivers();
        assertThat(viewer.savedFilters().get("selectedReceivers")).isEqualTo(List.of());
        assertThat(viewer.savedFilters().get("excludedReceivers")).isEqualTo(List.of());
        assertThat(viewer.savedFilters().get("selectedResources")).isNotEqualTo(List.of());
        viewer.selectReceiver(receiverParentName).selectReceiver(receiverUnitName).clearFilters();
        Map<String, Object> filters = viewer.savedFilters();
        assertThat(filters.get("selectedReceivers")).isEqualTo(List.of(-1));
        for (String field : List.of("selectedSenders", "selectedResources", "selectedCategories", "excludedReceivers")) {
            assertThat(filters.get(field)).as(field).isEqualTo(List.of());
        }
        assertThat(filters.get("selectedSupplier")).isEqualTo("");
        assertThat(filters.get("groupByLowestComponents")).isEqualTo(true);
        var today = java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv"));
        assertThat(filters.get("startDate")).isEqualTo(today.withDayOfMonth(1).toString());
        assertThat(filters.get("endDate")).isEqualTo(today.withDayOfMonth(today.lengthOfMonth()).toString());
        viewer.attachScreenshot("TC-UI-RVW-009 — default filters restored");
    }

    @Test(priority = 100)
    @TestCaseId("TC-UI-RVW-018")
    @Story("Migrate saved filters from the flat receiver selector")
    @Description("Старі Option[] отримувачів і батальйонів мігрують у numeric IDs; явний вибір має пріоритет над групами")
    public void legacyReceiverFiltersMigrateToTree() {
        ResourceRelocationViewerPage viewer = new ResourceRelocationViewerPage(page).open();
        Map<String, Object> legacy = Map.of(
                "selectedReceivers", List.of(Map.of("value", receiverUnitId.toString(), "label", receiverUnitName)),
                "selectedBattalions", List.of(Map.of("value", receiverParentId.toString(), "label", receiverParentName)),
                "isPm414", true, "isOthers", true,
                "selectedResources", List.of(Map.of("id", alcohol.getId().intValue(), "name", alcohol.getName())));
        page.evaluate("f => localStorage.setItem('resourceRelocationFilters', JSON.stringify(f))", legacy);
        var migratedRequest = page.waitForRequest(
                r -> r.url().contains("/resources-viewer/relocations"), () -> page.reload());
        viewer.waitForLoaded();
        String query = URLDecoder.decode(migratedRequest.url(), StandardCharsets.UTF_8);
        assertThat(query).contains("receiverIds=" + receiverUnitId, "receiverIds=" + receiverParentId)
                .doesNotContain("unitsOther=", "unit414Pm=", "selectedBattalions=");
        viewer.selectReceiver("ПМ 414"); // Persist the migration through a choice outside the existing subtree.
        assertThat(viewer.savedFilters()).doesNotContainKeys("isPm414", "isOthers", "selectedBattalions");
        assertThat(viewer.savedFilters().get("selectedReceivers"))
                .isEqualTo(List.of(receiverUnitId.intValue(), receiverParentId.intValue(), -1));
        viewer.attachScreenshot("TC-UI-RVW-018 — legacy receiver filters migrated");
    }

    @Test(priority = 110)
    @TestCaseId("TC-UI-RVW-019")
    @Story("Optional invoice and status columns persist after reload")
    public void optionalColumnsPersistAfterReload() {
        ResourceRelocationViewerPage viewer = new ResourceRelocationViewerPage(page).open();
        for (String name : List.of("Накладна", "Статус")) {
            var option = openColumnOption(name);
            boolean wasVisible = "true".equals(option.getAttribute("aria-checked"));
            option.click();
            closeColumnMenu();
            page.reload();
            viewer.waitForLoaded();
            assertThat(page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(name).setExact(true)).count())
                    .as("column %s after reload", name).isEqualTo(wasVisible ? 0 : 1);
            openColumnOption(name).click();
            closeColumnMenu();
        }
        viewer.attachScreenshot("TC-UI-RVW-019 — optional columns restored");
    }

    private com.microsoft.playwright.Locator openColumnOption(String name) {
        var option = page.getByRole(AriaRole.MENUITEMCHECKBOX,
                new Page.GetByRoleOptions().setName(name).setExact(true));
        if (!option.isVisible()) {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Колонки").setExact(true)).click();
        }
        option.waitFor();
        return option;
    }

    private void closeColumnMenu() {
        page.keyboard().press("Escape");
        page.getByRole(AriaRole.MENU).waitFor(new com.microsoft.playwright.Locator.WaitForOptions()
                .setState(com.microsoft.playwright.options.WaitForSelectorState.HIDDEN));
    }

    private String searchUrl(ResourceRelocationViewerPage viewer) {
        var request = page.waitForRequest(r -> r.url().contains("/resources-viewer/relocations"), viewer::search);
        return URLDecoder.decode(request.url(), StandardCharsets.UTF_8);
    }

    private void injectResourceViewerSession() {
        var actor = trackerActorScope.acquire();
        log.info("Injecting dynamic RESOURCE_VIEWER session for UI tests: {}", actor.username());
        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];
        injectSessionCookies(
                getPlaywrightSessionProvider().getSession(
                        actor.username(),
                        actor.password()),
                domain);
    }

    private com.erp.fixtures.InventoryBomFallbackFixture inventoryBomScenario;

    @Test(priority = 100)
    @TestCaseId("TC-UI-RVW-BOM-001")
    @Story("CPMA-1065: same-day inventory fallback through UI")
    @Description("API arrange: карта B×2 → A, інвентаризація A=10, FIFO-видача 4 без production. UI: встановити отримувача, вибрати B і натиснути Шукати; A видимий, сума B=8.")
    public void inventorySameDayMapIsVisibleByComponent() {
        inventoryBomScenario = new com.erp.fixtures.InventoryBomFallbackFixture(testContext, apiExecutor, productionStorageId);
        inventoryBomScenario.arrange(map -> {});
        var viewer = new ResourceRelocationViewerPage(page).open().restoreReceiverOnlyFilter(
                inventoryBomScenario.receiver.getId(), inventoryBomScenario.receiver.getName());
        viewer.selectResource(inventoryBomScenario.component.getName()).search();
        viewer.attachScreenshot("CPMA-1065 — пошук B після інвентаризації");
        assertThat(viewer.journalRowCountContaining(inventoryBomScenario.product.getName())).isEqualTo(1);
        assertThat(viewer.summaryAmountForResource(inventoryBomScenario.component.getName()))
                .isNotNull().isCloseTo(8.0, within(0.001));
        inventoryBomScenario.assertViewer();
    }

    @org.testng.annotations.AfterMethod(alwaysRun = true)
    public void cleanupInventoryBomScenario() {
        if (inventoryBomScenario != null) {
            try { inventoryBomScenario.cleanup(); } finally { inventoryBomScenario = null; }
        }
    }

    private double fetchApiSum(Long resourceId) {
        Map<String, Object> params = new HashMap<>();
        params.put("resourceIds", List.of(resourceId));
        params.put("receiverIds", receiverUnitId);
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                UserRole.RESOURCE_VIEWER,
                params);
        assertThat(response.statusCode()).isEqualTo(200);
        PagedResourceRelocationViewerResponse page = response.as(PagedResourceRelocationViewerResponse.class);
        List<ResourceRelocationSumViewerResponse> sums =
                page.getSums() != null ? page.getSums() : List.of();
        return sums.stream()
                .filter(s -> resourceId.equals(s.getResourceId()))
                .map(ResourceRelocationSumViewerResponse::getAmount)
                .filter(a -> a != null)
                .mapToDouble(BigDecimal::doubleValue)
                .sum();
    }

    private Long resolveTrackingCategoryId() {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.APP_CONFIG_GET_ALL,
                UserRole.ADMIN);
        List<Map<String, Object>> entries = response.jsonPath().getList("");
        if (entries != null) {
            for (Map<String, Object> entry : entries) {
                if (!"resource_tracking_categories".equals(entry.get("name"))) {
                    continue;
                }
                Object value = entry.get("value");
                if (!(value instanceof List<?> options)) {
                    continue;
                }
                for (Object option : options) {
                    if (!(option instanceof Map<?, ?> optionMap)) {
                        continue;
                    }
                    Object values = optionMap.get("values");
                    if (values instanceof List<?> ids && !ids.isEmpty() && ids.getFirst() != null) {
                        return Long.parseLong(String.valueOf(ids.getFirst()));
                    }
                }
            }
        }
        throw new SkipException("На env не налаштовано resource_tracking_categories для UI fixture");
    }

}
