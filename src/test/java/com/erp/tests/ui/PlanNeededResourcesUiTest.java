package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.PlanNeededResourcesFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.PlanResponse;
import com.erp.models.response.ResourceCategoryResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.pages.PlanExecutionPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.PollUtils;
import io.restassured.response.Response;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import lombok.extern.slf4j.Slf4j;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

@Slf4j
@Epic("Plans")
@Feature("Потрібні ресурси (Виконання плану)")
public class PlanNeededResourcesUiTest extends BaseUITest {

    private PlanNeededResourcesFixture fixture;
    private StorageFixture storageFixture;
    private InventoryFixture inventoryFixture;
    private ResourceFixture resourceFixture;
    private Long ownerStorageId;

    private final List<PlanResponse> plans = new ArrayList<>();
    private final List<ManufacturingItemResponse> productions = new ArrayList<>();
    private Long productionStorageId;
    private final List<CleanupMap> maps = new ArrayList<>();
    private final List<ResourceResponse> createdResources = new ArrayList<>();
    private final List<Long> storagesNewestFirst = new ArrayList<>();

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new PlanNeededResourcesFixture(testContext, apiExecutor);
        fixture.prepareContext();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        ownerStorageId = ConfigProvider.getPrimaryTestLocationId();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupArtifacts() {
        if (fixture != null) {
            for (PlanResponse plan : plans) {
                try {
                    fixture.techMaps().deleteLocationPlan(plan.getId());
                } catch (Exception e) {
                    log.warn("Plan cleanup failed: {}", e.getMessage());
                }
            }
        }
        plans.clear();
        if (fixture != null && productionStorageId != null) {
            for (ManufacturingItemResponse production : productions) {
                try {
                    fixture.production().deleteAs(UserRole.ADMIN, production.getId(), productionStorageId);
                } catch (Exception e) {
                    log.warn("Production cleanup failed: {}", e.getMessage());
                }
            }
        }
        productions.clear();
        productionStorageId = null;
        if (fixture != null) {
            for (CleanupMap map : maps) {
                try {
                    fixture.cleanupTechMap(map.techMap(), map.storageId());
                } catch (Exception e) {
                    log.warn("Tech map cleanup failed: {}", e.getMessage());
                }
            }
        }
        maps.clear();
        if (inventoryFixture != null) {
            for (Long storageId : storagesNewestFirst) {
                for (ResourceResponse resource : createdResources) {
                    try {
                        inventoryFixture.removeResourceFromStorage(
                                storageId, resource.getId(), UserRole.ADMIN);
                    } catch (RuntimeException e) {
                        log.warn("Resource {} inventory cleanup failed on storage {}",
                                resource.getId(), storageId, e);
                    }
                }
            }
        }
        if (storageFixture != null) {
            for (Long storageId : storagesNewestFirst) {
                try {
                    storageFixture.archiveStorage(UserRole.ADMIN, storageId);
                    storageFixture.untrackForCleanup(storageId);
                } catch (Exception e) {
                    log.warn("Storage archive failed {}: {}", storageId, e.getMessage());
                }
            }
            storagesNewestFirst.clear();
            storageFixture.deactivateTrackedStorages(UserRole.ADMIN);
        } else {
            storagesNewestFirst.clear();
        }
        if (resourceFixture != null) {
            for (ResourceResponse resource : createdResources) {
                try {
                    Response response = resourceFixture.deactivate(UserRole.ADMIN, resource.getId());
                    if (response.statusCode() < 200 || response.statusCode() >= 300) {
                        log.warn("Resource {} deactivation failed: HTTP {}: {}",
                                resource.getId(), response.statusCode(), response.asString());
                    }
                } catch (RuntimeException e) {
                    log.warn("Resource {} deactivation failed", resource.getId(), e);
                }
            }
        }
        createdResources.clear();
        if (fixture != null) {
            fixture.clearCreatedResourceIds();
        }
    }

    @Test(priority = 10)
    @TestCaseId("TC-PLN-NR-001")
    @Story("Tab availability")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Вкладка «Потрібні ресурси» активна для поточного місяця на конкретній локації.")
    public void neededTabActiveForCurrentMonth() {
        IsolatedChain isolated = arrangeCanonicalUnderOwner();
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, isolated.storageId());
        PlanExecutionPage planPage = new PlanExecutionPage(page).open().openNeededResourcesTab();

        assertThat(planPage.isNeededTabEnabled()).isTrue();
        assertThat(planPage.isNeededRowVisible(isolated.chain().getRaw().getName())
                || planPage.isNeededRowVisible(isolated.chain().getIntermediate().getName()))
                .as("Таблиця потреби показує входи техкарти")
                .isTrue();
        planPage.attachScreenshot("TC-PLN-NR-001 needed tab");
    }

    @Test(priority = 20)
    @TestCaseId("TC-PLN-NR-002")
    @Story("Tab availability")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Для завершеного місяця вкладка показує повідомлення, що розрахунок недоступний.")
    public void neededCalculationUnavailableForPastMonth() {
        IsolatedChain isolated = arrangeCanonicalUnderOwner();
        YearMonth past = YearMonth.now().minusMonths(1);
        plans.add(fixture.createPlan(
                isolated.storageId(), isolated.chain().getProduct().getId(), past, 5));

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, isolated.storageId());
        PlanExecutionPage planPage = new PlanExecutionPage(page).open().openNeededResourcesTab();
        assertThat(planPage.isNeededTabEnabled()).isTrue();

        planPage.selectPeriodAt(1).openNeededResourcesTab();
        assertThat(planPage.isNeededTabEnabled())
                .as("Вкладка лишається доступною для перегляду стану завершеного місяця")
                .isTrue();
        assertThat(planPage.isNeededUnavailableVisible())
                .as("Для завершеного місяця показано «Розрахунок недоступний»")
                .isTrue();
        planPage.attachScreenshot("TC-PLN-NR-002 past month");
    }

    @Test(priority = 30)
    @TestCaseId("TC-PLN-NR-003")
    @Story("Tab availability")
    @Severity(SeverityLevel.NORMAL)
    @Description("«Всі локації» — банер замість вкладок виконання і потреби.")
    public void allLocationsShowsGuardInsteadOfTabs() {
        injectAllLocationsSession(UserRole.ADMIN);
        PlanExecutionPage planPage = new PlanExecutionPage(page).openWithoutExecutionFetch();

        page.waitForCondition(planPage::isAllLocationsGuardVisible,
                new com.microsoft.playwright.Page.WaitForConditionOptions().setTimeout(30_000));
        assertThat(planPage.isAllLocationsGuardVisible()).isTrue();
        assertThat(planPage.isNeededTabVisible()).isFalse();
        planPage.attachScreenshot("TC-PLN-NR-003 all locations");
    }

    @Test(priority = 40)
    @TestCaseId("TC-PLN-NR-016")
    @Story("Table")
    @Severity(SeverityLevel.NORMAL)
    @Description("Колонки, бейдж «виробляється», дефіцитні рядки.")
    public void tableColumnsAndProducedBadge() {
        IsolatedChain isolated = arrangeCanonicalUnderOwner();
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, isolated.storageId());
        PlanExecutionPage planPage = new PlanExecutionPage(page).open().openNeededResourcesTab();

        assertThat(planPage.isNeededHeaderVisible("Ресурс")).isTrue();
        assertThat(planPage.isNeededHeaderVisible("Категорія")).isTrue();
        assertThat(planPage.isNeededHeaderVisible("Потрібно")).isTrue();
        assertThat(planPage.isNeededHeaderVisible("На складі")).isTrue();
        assertThat(planPage.isNeededHeaderVisible("Дефіцит")).isTrue();
        assertThat(planPage.isNeededProducedBadgeVisible(isolated.chain().getIntermediate().getName())).isTrue();
        assertThat(planPage.isNeededProducedBadgeVisible(isolated.chain().getRaw().getName())).isFalse();
        assertThat(planPage.getNeededAmount(isolated.chain().getIntermediate().getName()))
                .isCloseTo((PlanNeededResourcesFixture.PLAN_GOAL - PlanNeededResourcesFixture.PRODUCED)
                        * PlanNeededResourcesFixture.INTERMEDIATE_PER_PRODUCT, within(0.2));
        planPage.attachScreenshot("TC-PLN-NR-016 table");
    }

    @Test(priority = 50)
    @TestCaseId("TC-PLN-NR-017")
    @Story("Table")
    @Severity(SeverityLevel.MINOR)
    @Description("Empty state: «Немає потреби в додаткових ресурсах».")
    public void emptyStateWhenNoNeed() {
        StorageResponse storage = storageFixture.createProductionStorage(ownerStorageId, "nr-ui-empty-");
        storagesNewestFirst.add(0, storage.getId());
        PlanNeededResourcesFixture.Chain chain = trackChain(storage.getId(), fixture.createTwoLevelChain(storage.getId()));

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storage.getId());
        PlanExecutionPage planPage = new PlanExecutionPage(page).open().openNeededResourcesTab();
        assertThat(planPage.isNeededEmptyVisible()).isTrue();
        assertThat(chain.getProduct().getName()).isNotBlank();
        planPage.attachScreenshot("TC-PLN-NR-017 empty");
    }

    @Test(priority = 60)
    @TestCaseId("TC-PLN-NR-020")
    @Story("Filters")
    @Severity(SeverityLevel.NORMAL)
    @Description("Фільтр «Категорії» лишає лише ресурси обраної категорії.")
    public void categoryFilterHidesOtherRows() {
        List<ResourceCategoryResponse> categories = fixture.listCategories();
        if (categories == null || categories.size() < 2) {
            throw new SkipException("Need ≥2 resource categories for TC-PLN-NR-020");
        }
        StorageResponse storage = storageFixture.createProductionStorage(ownerStorageId, "nr-ui-cat-");
        storagesNewestFirst.add(0, storage.getId());
        PlanNeededResourcesFixture.Chain chain = trackChain(
                storage.getId(),
                fixture.createTwoLevelChain(
                        Set.of(storage.getId()),
                        categories.get(0).getId(),
                        categories.get(1).getId()));
        plans.add(fixture.createCurrentMonthPlan(storage.getId(), chain.getProduct().getId(), 20));

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storage.getId());
        PlanExecutionPage planPage = new PlanExecutionPage(page).open().openNeededResourcesTab();
        assertThat(planPage.isNeededRowVisible(chain.getIntermediate().getName())).isTrue();
        assertThat(planPage.isNeededRowVisible(chain.getRaw().getName())).isTrue();

        planPage.selectNeededCategory(categories.get(1).getName());
        assertThat(planPage.isNeededRowVisible(chain.getRaw().getName())).isTrue();
        assertThat(planPage.isNeededRowVisible(chain.getIntermediate().getName())).isFalse();
        planPage.attachScreenshot("TC-PLN-NR-020 category filter");
    }

    @Test(priority = 70)
    @TestCaseId("TC-PLN-NR-021")
    @Story("Filters")
    @Severity(SeverityLevel.NORMAL)
    @Description("«Лише дефіцит» ховає покриті рядки; empty фільтрів, якщо всі відсіяні.")
    public void onlyShortagesFilter() {
        StorageResponse storage = storageFixture.createProductionStorage(ownerStorageId, "nr-ui-def-");
        storagesNewestFirst.add(0, storage.getId());
        PlanNeededResourcesFixture.Chain chain = trackChain(storage.getId(), fixture.createTwoLevelChain(storage.getId()));
        plans.add(fixture.createCurrentMonthPlan(storage.getId(), chain.getProduct().getId(), 10));
        fixture.seedStock(storage.getId(), chain.getIntermediate().getId(), 1000);

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storage.getId());
        PlanExecutionPage planPage = new PlanExecutionPage(page).open().openNeededResourcesTab();
        assertThat(planPage.isNeededRowVisible(chain.getIntermediate().getName())).isTrue();

        planPage.setOnlyShortages(true);
        assertThat(planPage.isNeededRowVisible(chain.getIntermediate().getName())).isFalse();
        assertThat(planPage.isNeededFilterEmptyVisible() || planPage.getNeededRowCount() == 0).isTrue();
        planPage.attachScreenshot("TC-PLN-NR-021 shortages");
    }

    @Test(priority = 80)
    @TestCaseId("TC-PLN-NR-022")
    @Story("Filters")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Перемикач «Враховувати залишки на складі» перемикає includeStock.")
    public void includeStockCheckbox() {
        IsolatedChain isolated = arrangeCanonicalUnderOwner();
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, isolated.storageId());
        PlanExecutionPage planPage = new PlanExecutionPage(page).open().openNeededResourcesTab();
        planPage.setIncludeStock(true);
        assertThat(planPage.isIncludeStockChecked()).isTrue();
        double withStock = planPage.getNeededShortageAmount(isolated.chain().getRaw().getName());

        planPage.setIncludeStock(false);
        double withoutStock = PollUtils.waitUntil(
                () -> planPage.getNeededShortageAmount(isolated.chain().getRaw().getName()),
                shortage -> shortage > withStock,
                10_000,
                "Needed shortage after excluding stock");
        assertThat(withoutStock).isGreaterThan(withStock);
        planPage.attachScreenshot("TC-PLN-NR-022 include stock");
    }

    @Test(priority = 90)
    @TestCaseId("TC-PLN-NR-023")
    @Story("Filters")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Режим «Залишок до виконання» перемикає includeProduced.")
    public void includeProducedCheckbox() {
        IsolatedChain isolated = arrangeCanonicalUnderOwner();
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, isolated.storageId());
        PlanExecutionPage planPage = new PlanExecutionPage(page).open().openNeededResourcesTab();
        String component = isolated.chain().getIntermediate().getName();
        planPage.setIncludeProduced(false).waitForNeededAmount(component, 200);
        assertThat(planPage.getNeededAmount(component)).isEqualTo(200);

        planPage.setIncludeProduced(true).waitForNeededAmount(component, 140);
        assertThat(planPage.getNeededAmount(component)).isEqualTo(140);
        planPage.attachScreenshot("TC-PLN-NR-023 include produced");
    }

    @Test(priority = 100)
    @TestCaseId("TC-PLN-NR-024")
    @Story("Filters")
    @Severity(SeverityLevel.MINOR)
    @Description("Сортування таблиці потреби за назвою.")
    public void sortByResourceName() {
        IsolatedChain isolated = arrangeCanonicalUnderOwner();
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, isolated.storageId());
        PlanExecutionPage planPage = new PlanExecutionPage(page).open().openNeededResourcesTab();
        planPage.clickNeededSort("Ресурс");
        List<String> asc = planPage.neededResourceNames();
        planPage.clickNeededSort("Ресурс");
        List<String> desc = planPage.neededResourceNames();
        assertThat(asc).isNotEmpty();
        assertThat(desc).containsExactlyElementsOf(asc.reversed());
        planPage.attachScreenshot("TC-PLN-NR-024 sort");
    }

    @Test(priority = 110)
    @TestCaseId("TC-PLN-NR-025")
    @Story("Filters")
    @Severity(SeverityLevel.MINOR)
    @Description("«Скопіювати» — TSV потреби.")
    public void copyNeededTableTsv() {
        IsolatedChain isolated = arrangeCanonicalUnderOwner();
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, isolated.storageId());
        PlanExecutionPage planPage = new PlanExecutionPage(page).open().openNeededResourcesTab();
        planPage.installClipboardCapture();
        planPage.clickCopyNeeded();
        planPage.waitForNeededCopiedFeedback();
        String copied = planPage.getCapturedClipboardText();
        assertThat(copied).contains("Ресурс");
        assertThat(copied).contains("Категорія");
        assertThat(copied).contains(isolated.chain().getRaw().getName());
        planPage.attachScreenshot("TC-PLN-NR-025 copy");
    }

    @Test(priority = 120)
    @TestCaseId("TC-PLN-NR-033")
    @Story("Drill-down")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Розгортання рядка показує «Звідки потреба» з ланцюжком техкарт.")
    public void expandRowShowsSources() {
        IsolatedChain isolated = arrangeCanonicalUnderOwner();
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, isolated.storageId());
        PlanExecutionPage planPage = new PlanExecutionPage(page).open().openNeededResourcesTab();
        planPage.expandNeededRow(isolated.chain().getRaw().getName());
        String sources = planPage.getNeededSourcesText();
        assertThat(sources).contains("Звідки потреба");
        assertThat(sources).contains(isolated.chain().getProduct().getName());
        assertThat(sources).contains("ТК «");
        planPage.collapseNeededRow(isolated.chain().getRaw().getName());
        assertThat(planPage.isNeededSourcesVisible()).isFalse();
        planPage.attachScreenshot("TC-PLN-NR-033 expand");
    }

    @Test(priority = 130)
    @TestCaseId("TC-PLN-NR-044")
    @Story("Parent location")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Перемикання парент ↔ дитина оновлює таблицю потреби.")
    public void parentVersusChildAmounts() {
        StorageResponse parent = storageFixture.createProductionStorage(ownerStorageId, "nr-ui-par-");
        StorageResponse childA = storageFixture.createProductionStorage(parent.getId(), "nr-ui-ca-");
        StorageResponse childB = storageFixture.createProductionStorage(parent.getId(), "nr-ui-cb-");
        storagesNewestFirst.add(childB.getId());
        storagesNewestFirst.add(childA.getId());
        storagesNewestFirst.add(parent.getId());

        PlanNeededResourcesFixture.Chain chain = trackChain(childA.getId(), fixture.createTwoLevelChain(
                Set.of(childA.getId(), childB.getId()),
                testContext.get(com.erp.test_context.ContextKey.SHARED_RESOURCE_CATEGORY_ID),
                testContext.get(com.erp.test_context.ContextKey.SHARED_RESOURCE_CATEGORY_ID)));
        plans.add(fixture.createCurrentMonthPlan(childA.getId(), chain.getProduct().getId(), 100));
        plans.add(fixture.createCurrentMonthPlan(childB.getId(), chain.getProduct().getId(), 50));

        injectRoleSession(UserRole.ADMIN, parent.getId());
        PlanExecutionPage parentPage = new PlanExecutionPage(page).open().openNeededResourcesTab();
        double parentNeeded = parentPage.getNeededAmount(chain.getIntermediate().getName());
        parentPage.attachScreenshot("TC-PLN-NR-044 parent");

        injectRoleSession(UserRole.ADMIN, childA.getId());
        page.reload();
        PlanExecutionPage childPage = new PlanExecutionPage(page).open().openNeededResourcesTab();
        double childNeeded = childPage.getNeededAmount(chain.getIntermediate().getName());
        assertThat(parentNeeded).isGreaterThan(childNeeded);
        childPage.attachScreenshot("TC-PLN-NR-044 child");
    }

    private IsolatedChain arrangeCanonicalUnderOwner() {
        StorageResponse storage = storageFixture.createProductionStorage(ownerStorageId, "nr-ui-can-");
        storagesNewestFirst.add(0, storage.getId());
        PlanNeededResourcesFixture.Chain chain = trackChain(storage.getId(), fixture.createTwoLevelChain(storage.getId()));
        productions.add(fixture.seedCanonicalPlanProductionAndStock(storage.getId(), chain));
        productionStorageId = storage.getId();
        fixture.techMaps().getLocationPlans(storage.getId()).stream()
                .filter(p -> YearMonth.now().getMonthValue() == p.getMonth()
                        && YearMonth.now().getYear() == p.getYear())
                .forEach(plans::add);
        return new IsolatedChain(storage.getId(), chain);
    }

    private PlanNeededResourcesFixture.Chain trackChain(Long storageId, PlanNeededResourcesFixture.Chain chain) {
        maps.add(new CleanupMap(chain.getProductMap(), storageId));
        maps.add(new CleanupMap(chain.getIntermediateMap(), storageId));
        createdResources.add(chain.getProduct());
        createdResources.add(chain.getIntermediate());
        createdResources.add(chain.getRaw());
        return chain;
    }

    private void injectRoleSession(UserRole role, long selectedStorageId) {
        injectSessionCookies(cachedSessionCookies(role), sessionCookieDomain());
        browserContext.addInitScript(
                "localStorage.setItem('selectedStorageId', '" + selectedStorageId + "');"
                        + "localStorage.setItem('selectedStorageId:" + role.getUsername()
                        + "', '" + selectedStorageId + "');");
    }

    private void injectAllLocationsSession(UserRole role) {
        injectSessionCookies(cachedSessionCookies(role), sessionCookieDomain());
        browserContext.addInitScript("localStorage.setItem('selectedStorageId', 'all');"
                + "localStorage.setItem('selectedStorageId:" + role.getUsername() + "', 'all');");
    }

    private record IsolatedChain(Long storageId, PlanNeededResourcesFixture.Chain chain) {
    }

    private record CleanupMap(TechnologicalMapResponse techMap, Long storageId) {
    }
}
