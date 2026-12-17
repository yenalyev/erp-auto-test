package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.LocationProfileCatalog;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.BusinessRole;
import com.erp.enums.LocationProfile;
import com.erp.enums.MilUnitType;
import com.erp.enums.UserRole;
import com.erp.fixtures.LocationProfileFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.FlyPointDailyBalanceFixture;
import com.erp.fixtures.FlyPointHistorySnapshotFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.FlyPointDetailPage;
import com.erp.pages.FlyPointsPage;
import com.erp.test_context.ContextKey;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

/** UI-покриття нового кабінету «Точки вильоту» для комірника батальйону. */
@Epic("Inventory")
@Feature("Fly points cabinet")
@Story("Battalion keeper fly points")
public class FlyPointsUiTest extends BaseUITest {

    private static final ObjectMapper JSON = new ObjectMapper();
    private static final Pattern POINTS_ROUTE = Pattern.compile(".*/api/v1/fly-points(?:\\?.*)?$");
    private static final Pattern UNASSIGNED_CREWS_ROUTE =
            Pattern.compile(".*/api/v1/fly-points/unassigned-crews(?:\\?.*)?$");

    private StorageFixture storages;
    private UserFixture users;
    private ResourceFixture resources;
    private final List<ResourceResponse> historyResources = new ArrayList<>();
    private final List<StorageResponse> historyLocations = new ArrayList<>();
    private StorageResponse warehouse;
    private StorageResponse pointAlpha;
    private StorageResponse pointZulu;
    private StorageResponse attachedCrew;
    private StorageResponse unassignedCrew;
    private UserFixture.BusinessActor keeper;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storages = new StorageFixture(testContext, apiExecutor);
        users = new UserFixture(testContext, apiExecutor);
        resources = new ResourceFixture(testContext, apiExecutor);

        var parent = storages.createRootStorage("fp-page-root-");
        historyLocations.add(parent);
        var battalion = storages.createStorage(StorageDataFactory.unitStorage(parent.getId(), "fp-page-battalion-")
                .milUnitType(MilUnitType.BATALION).build());
        historyLocations.add(battalion);
        assertThat(storages.getById(UserRole.ADMIN, battalion.getId()).getMilUnitType())
                .as("Ізольований батальйон для списку точок").isEqualTo(MilUnitType.BATALION.name());
        warehouse = storages.createStorage(LocationProfileFixture.buildRequest(
                LocationProfileCatalog.definition(LocationProfile.BATTALION_WARENHAUSE_UNIT), battalion.getId()));
        historyLocations.add(warehouse);
        pointAlpha = storages.createFlyPointStorage(warehouse.getId(), "fp-page-alpha-");
        pointZulu = storages.createFlyPointStorage(warehouse.getId(), "fp-page-zulu-");
        attachedCrew = storages.createCrewStorage(pointAlpha.getId(), "fp-page-attached-");
        unassignedCrew = storages.createCrewStorage(warehouse.getId(), "fp-page-unassigned-");
        historyLocations.addAll(List.of(pointAlpha, pointZulu, attachedCrew, unassignedCrew));
        keeper = users.createBusinessActor(
                getPlaywrightSessionProvider(), BusinessRole.UNIT_KOMIRNIK, List.of(warehouse));

        injectSessionCookies(
                authService.getSessionForUser(keeper.username(), keeper.password()),
                sessionCookieDomain());
        injectWorkspaceView(keeper.username(), warehouse.getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupFlyPointsScenario() {
        if (users != null) {
            users.deactivateTrackedUsers();
        }
        if (storages != null) {
            storages.deactivateTrackedStorages(UserRole.ADMIN);
        }
        SoftAssertions.assertSoftly(softly -> {
            for (var location : historyLocations) {
                softly.check(() -> assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse());
            }
            for (var resource : historyResources) {
                softly.check(() -> {
                    assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isIn(200, 204);
                    assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
                });
            }
        });
    }

    @Test(priority = 10)
    @TestCaseId(value = "TC-UI-FLY-POINTS-001", roles = BusinessRole.UNIT_KOMIRNIK,
            locationProfiles = LocationProfile.BATTALION_WARENHAUSE_UNIT)
    @Severity(SeverityLevel.CRITICAL)
    @Description("Комірник батальйону відкриває «Точки вильоту» із сайдбару; бачить заголовок "
            + "вибраного батальйону, дефолтну вкладку та блок фільтрів/сортування.")
    public void battalionKeeperOpensFlyPointsFromSidebar() {
        mockFlyPoints();

        FlyPointsPage flyPoints = new FlyPointsPage(page).openViaSidebar();
        flyPoints.waitForPointCards(2);

        assertThat(flyPoints.isSidebarEntryVisible()).isTrue();
        assertThat(flyPoints.isSidebarEntryActive()).isTrue();
        assertThat(page.url()).contains("/fly-points");
        assertThat(flyPoints.heading()).isEqualTo("Точки вильоту " + warehouse.getName());
        assertThat(flyPoints.isTabVisible(FlyPointsPage.POINTS_TAB)).isTrue();
        assertThat(flyPoints.isTabVisible(FlyPointsPage.UNASSIGNED_CREWS_TAB)).isTrue();
        assertThat(flyPoints.isTabSelected(FlyPointsPage.POINTS_TAB)).isTrue();
        assertThat(flyPoints.areFiltersVisible()).isTrue();
        assertThat(flyPoints.selectedStatus()).isEqualTo(FlyPointsPage.ACTIVE_STATUS);
        assertThat(flyPoints.selectedSort()).isEqualTo(FlyPointsPage.NAME_ASC);
        flyPoints.attachScreenshot("TC-UI-FLY-POINTS-001 — сторінка точок вильоту");
    }

    @Test(priority = 20)
    @TestCaseId(value = "TC-UI-FLY-POINTS-002", roles = BusinessRole.UNIT_KOMIRNIK,
            locationProfiles = LocationProfile.BATTALION_WARENHAUSE_UNIT)
    @Severity(SeverityLevel.CRITICAL)
    @Description("Картка точки показує назву, кількість екіпажів і наявність проблем зі списанням; "
            + "картка без екіпажів має відповідний статус.")
    public void flyPointCardsShowCrewAndWriteOffState() {
        mockFlyPoints();

        FlyPointsPage flyPoints = new FlyPointsPage(page).open();
        flyPoints.waitForPointCards(2);

        assertThat(flyPoints.pointCardText(pointAlpha.getId()))
                .contains(pointAlpha.getName(), "Екіпажів: 1");
        assertThat(flyPoints.writeOffIssueTitle(pointAlpha.getId()))
                .isEqualTo("Проблеми зі списанням: 2");
        assertThat(flyPoints.pointCardText(pointZulu.getId()))
                .contains(pointZulu.getName(), "Без екіпажів");
        assertThat(flyPoints.writeOffIssueTitle(pointZulu.getId())).isNull();
    }

    @Test(priority = 30)
    @TestCaseId(value = "TC-UI-FLY-POINTS-003", roles = BusinessRole.UNIT_KOMIRNIK,
            locationProfiles = LocationProfile.BATTALION_WARENHAUSE_UNIT)
    @Severity(SeverityLevel.NORMAL)
    @Description("Пошук, статус і сортування змінюють набір та порядок карток точок вильоту.")
    public void filtersAndSortingChangeVisibleFlyPointCards() {
        mockFlyPoints();

        FlyPointsPage flyPoints = new FlyPointsPage(page).open();
        flyPoints.waitForPointCards(2);
        assertThat(flyPoints.visiblePointNames())
                .containsExactly(pointAlpha.getName(), pointZulu.getName());

        flyPoints.selectSort(FlyPointsPage.NAME_DESC);
        assertThat(flyPoints.visiblePointNames())
                .containsExactly(pointZulu.getName(), pointAlpha.getName());

        flyPoints.selectStatus(FlyPointsPage.ALL_STATUSES);
        flyPoints.waitForPointCards(3);
        assertThat(flyPoints.visiblePointNames()).contains(inactivePointName());

        flyPoints.search(pointAlpha.getName());
        flyPoints.waitForPointCards(1);
        assertThat(flyPoints.visiblePointNames()).containsExactly(pointAlpha.getName());
    }

    @Test(priority = 40)
    @TestCaseId(value = "TC-UI-FLY-POINTS-004", roles = BusinessRole.UNIT_KOMIRNIK,
            locationProfiles = LocationProfile.BATTALION_WARENHAUSE_UNIT)
    @Severity(SeverityLevel.NORMAL)
    @Description("Вкладка «Екіпажі без точок» відкривається за view=crews і показує картки "
            + "неприв'язаних екіпажів.")
    public void unassignedCrewsTabShowsCrewCards() {
        mockFlyPoints();

        FlyPointsPage flyPoints = new FlyPointsPage(page).open()
                .openUnassignedCrews();
        flyPoints.waitForCrewCards(1);

        assertThat(flyPoints.isTabSelected(FlyPointsPage.UNASSIGNED_CREWS_TAB)).isTrue();
        assertThat(page.url()).contains("view=crews");
        assertThat(flyPoints.hasCrewCard(unassignedCrew.getId())).isTrue();
        assertThat(flyPoints.crewCardText(unassignedCrew.getId()))
                .contains(unassignedCrew.getName(), "Без точки вильоту", "Без залишків");
    }

    @Test(priority = 50)
    @TestCaseId(value = "TC-UI-FLY-POINTS-005", roles = BusinessRole.UNIT_KOMIRNIK,
            locationProfiles = LocationProfile.BATTALION_WARENHAUSE_UNIT)
    @Severity(SeverityLevel.CRITICAL)
    @Description("Клік по картці відкриває сторінку точки з заголовком і вкладками; "
            + "«Залишки» є дефолтною вкладкою.")
    public void pointCardOpensDetailWithStocksAsDefaultTab() {
        FlyPointsPage flyPoints = openAuthenticatedPoints();
        FlyPointDetailPage detail = flyPoints.openPoint(pointAlpha.getId())
                .waitForHeading(pointAlpha.getName());

        detail.attachScreenshot("Вкладки картки точки вильоту");
        assertThat(detail.heading()).isEqualTo("Точка вильоту " + pointAlpha.getName());
        assertThat(detail.isTabVisible(FlyPointDetailPage.STOCKS_TAB)).isTrue();
        assertThat(detail.isTabVisible(FlyPointDetailPage.HISTORY_TAB)).isTrue();
        assertThat(detail.isTabVisible(FlyPointDetailPage.INCOMING_TAB)).isFalse();
        assertThat(detail.isTabVisible(FlyPointDetailPage.USAGE_TAB)).isFalse();
        assertThat(detail.isTabSelected(FlyPointDetailPage.STOCKS_TAB))
                .as("«Залишки» мають бути дефолтною вкладкою сторінки точки")
                .isTrue();
        detail.openTab(FlyPointDetailPage.HISTORY_TAB);
        PlaywrightAssertions.assertThat(page.getByText("Нічого не знайдено.",
                new Page.GetByTextOptions().setExact(true))).isVisible();
        detail.attachScreenshot("Історія точки без операцій");
    }

    @Test(priority = 60)
    @TestCaseId(value = "TC-UI-FLY-POINTS-006", roles = BusinessRole.UNIT_KOMIRNIK,
            locationProfiles = LocationProfile.BATTALION_WARENHAUSE_UNIT)
    @Severity(SeverityLevel.CRITICAL)
    @Description("Вкладка «Залишки» на картці точки показує вбудовану таблицю запасів цієї точки.")
    public void stocksTabShowsInventoryScopedToFlyPoint() {
        mockFlyPoints();

        FlyPointsPage flyPoints = openAuthenticatedPoints();
        flyPoints.waitForPointCards(2);
        FlyPointDetailPage detail = flyPoints.openPoint(pointAlpha.getId())
                .openTab(FlyPointDetailPage.HISTORY_TAB);
        Response stock = page.waitForResponse(
                response -> "GET".equals(response.request().method())
                        && URI.create(response.url()).getPath().endsWith("/api/v1/storages/inventory")
                        && pointAlpha.getId().toString().equals(query(response.url(), "parentStorageId")),
                () -> detail.openStocks(pointAlpha.getId()));
        assertThat(stock.status()).as("Embedded stock query for the opened fly point").isEqualTo(200);
        Locator stockTitle = page.locator("[data-slot='card-title']")
                .filter(new Locator.FilterOptions().setHasText("Ресурси та залишки"))
                .filter(new Locator.FilterOptions().setHas(page.getByText(pointAlpha.getName(),
                        new Page.GetByTextOptions().setExact(true))));
        PlaywrightAssertions.assertThat(stockTitle).isVisible();
    }

    @Test
    @TestCaseId("TC-FP-HIST-UI-002")
    @Description("Денні колонки й поля відбору за AC-07, розгорнута операція +9 із залишком 9.")
    public void operationHistoryTableExposesRequestedColumnsAndFilters() {
        var location = storages.createFlyPointStorage(warehouse.getId(), "fp-history-ui-columns-");
        historyLocations.add(location);
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
        var resource = resources.createUniqueResource("fp-history-ui-columns-");
        historyResources.add(resource);
        var supplier = storages.createSupplierStorage("fp-history-ui-columns-supplier-");
        historyLocations.add(supplier);
        testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, supplier.getId());
        var today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
        new RelocationFixture(testContext, apiExecutor).createExternalReceive(UserRole.ADMIN,
                location.getId(), resource.getId(), 9, "history-columns-" + resource.getId(), false, today);
        FlyPointDetailPage detail = openAuthenticatedPoints()
                .openPoint(location.getId()).waitForHeading(location.getName())
                .openTab(FlyPointDetailPage.HISTORY_TAB);
        var table = page.getByRole(AriaRole.TABLE).filter(new Locator.FilterOptions().setHasText(resource.getName()));
        PlaywrightAssertions.assertThat(table.getByText(resource.getName())).isVisible();
        for (String filter : List.of("Період", "Ресурс", "Категорія", "Склад / Точка", "Постачальник", "Тип ресурсу")) {
            PlaywrightAssertions.assertThat(page.getByText(filter,
                    new Page.GetByTextOptions().setExact(true)).first()).isVisible();
        }
        historyGroup(today, resource.getId())
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Розгорнути")).click();
        var operation = page.locator("[data-testid^='fly-point-history-operation-']");
        PlaywrightAssertions.assertThat(operation).hasCount(1);
        PlaywrightAssertions.assertThat(operation).containsText("Надходження");
        PlaywrightAssertions.assertThat(operation.getByText(Pattern.compile("^\\+9 "))).isVisible();
        PlaywrightAssertions.assertThat(operation.getByRole(AriaRole.CELL).last()).hasText(Pattern.compile("^9 "));
        detail.attachScreenshot("TC-FP-HIST-UI-002 — денні колонки, фільтри й розгорнута операція");
        var headers = table.locator("thead th");
        assertThat(headers.allInnerTexts().stream().map(String::trim).filter(s -> !s.isEmpty()).toList())
                .as("Денні колонки за AC-07")
                .containsExactly("Дата", "Ресурс", "Залишок на початок", "Надходження",
                        "Списання / видача", "Залишок на кінець");
    }

    @Test
    @TestCaseId("TC-FP-HIST-UI-003")
    @Description("Реальні операції, знаки та кольори кількості, залишок, відбори й початковий порядок від найновішої дати.")
    public void historyFiltersRealMovementsAndShowsSignedAmounts() {
        var today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
        var earlier = today.minusDays(2);
        String supplierName = "fp-history-ui-" + pointZulu.getId();
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
        var categories = resources.fetchLeafResourceCategories();
        assertThat(categories).as("Дві незалежні листові категорії для UI-відбору").hasSizeGreaterThanOrEqualTo(2);
        Long categoryId = categories.getFirst().getId();
        var alpha = resources.createUniqueResourceWithSupplier("fp-history-ui-alpha-", supplierName, categoryId);
        historyResources.add(alpha);
        var zulu = resources.createUniqueResource("fp-history-ui-zulu-", categories.get(1).getId());
        historyResources.add(zulu);
        new com.erp.fixtures.LowValueWriteOffFixture(testContext, apiExecutor).setCategory(zulu, "LOW_VALUE_ITEM");
        var supplier = storages.createSupplierStorage("fp-history-ui-supplier-");
        historyLocations.add(supplier);
        var receiver = storages.createFlyPointStorage(warehouse.getId(), "fp-history-ui-recipient-");
        historyLocations.add(receiver);
        testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, supplier.getId());
        var relocation = new RelocationFixture(testContext, apiExecutor);
        relocation.createExternalReceive(UserRole.ADMIN, pointZulu.getId(), alpha.getId(), 11,
                "history-alpha-" + alpha.getId(), false, earlier);
        relocation.createExternalReceive(UserRole.ADMIN, pointZulu.getId(), zulu.getId(), 4,
                "history-zulu-" + zulu.getId(), false, today);
        relocation.createSendAndFinishBySender(UserRole.ADMIN, pointZulu.getId(), receiver.getId(), alpha.getId(), 3);

        var detail = openAuthenticatedPoints().openPoint(pointZulu.getId()).waitForHeading(pointZulu.getName());
        assertThat(page.waitForResponse(response -> isHistoryResponse(response, pointZulu.getId()),
                () -> detail.openTab(FlyPointDetailPage.HISTORY_TAB)).status()).isEqualTo(200);
        var oldGroup = historyGroup(earlier, alpha.getId());
        var issueGroup = historyGroup(today, alpha.getId());
        var controlGroup = historyGroup(today, zulu.getId());
        var groups = page.locator("[data-testid^='fly-point-history-row-']:not([data-testid$='-toggle'])");
        PlaywrightAssertions.assertThat(groups).hasCount(3);
        assertThat(groups.last().getAttribute("data-testid")).isEqualTo(oldGroup.getAttribute("data-testid"));
        oldGroup.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Розгорнути")).click();
        issueGroup.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Розгорнути")).click();
        var operationRows = page.locator("[data-testid^='fly-point-history-operation-']");
        var inbound = operationRows.filter(new Locator.FilterOptions().setHasText("Надходження"));
        var outbound = operationRows.filter(new Locator.FilterOptions().setHasText("Передача"));
        PlaywrightAssertions.assertThat(inbound.getByText(Pattern.compile("^\\+11 "))).hasClass(Pattern.compile("bg-green-"));
        PlaywrightAssertions.assertThat(outbound.getByText(Pattern.compile("^[−-]3 "))).hasClass(Pattern.compile("bg-red-"));
        PlaywrightAssertions.assertThat(outbound.getByText(receiver.getName(), new Locator.GetByTextOptions().setExact(false))).isVisible();
        PlaywrightAssertions.assertThat(outbound.getByRole(AriaRole.CELL).last()).hasText(Pattern.compile("^8 "));
        detail.attachScreenshot("Надходження +11, передача −3, залишок 8");

        Allure.step("Відбір за ресурсом, категорією, отримувачем, постачальником, типом і періодом", () -> {
            selectHistoryFilter("resource", alpha.getId(), alpha.getName(), "resourceIds");
            PlaywrightAssertions.assertThat(groups).hasCount(2);
            PlaywrightAssertions.assertThat(controlGroup).hasCount(0);
            resetHistoryFilters();
            selectHistoryFilter("category", categoryId, null, "resourceCategoryIds");
            PlaywrightAssertions.assertThat(groups).hasCount(2);
            PlaywrightAssertions.assertThat(controlGroup).hasCount(0);
            detail.attachScreenshot("TC-FP-HIST-UI-003 — категорія виключає контрольний ресурс");
            resetHistoryFilters();
            selectHistoryFilter("category", zulu.getCategory().getId(), null, "resourceCategoryIds");
            PlaywrightAssertions.assertThat(groups).hasCount(1);
            PlaywrightAssertions.assertThat(controlGroup).isVisible();
            resetHistoryFilters();
            selectHistoryFilter("storage", receiver.getId(), receiver.getName(), "storageIds");
            PlaywrightAssertions.assertThat(groups).hasCount(1);
            PlaywrightAssertions.assertThat(issueGroup).isVisible();
            resetHistoryFilters();
            selectHistoryFilter("supplier", supplierName, supplierName, "suppliers");
            PlaywrightAssertions.assertThat(groups).hasCount(2);
            PlaywrightAssertions.assertThat(controlGroup).hasCount(0);
            resetHistoryFilters();
            selectHistoryFilter("asset", "REGULAR", null, "assetCategories");
            PlaywrightAssertions.assertThat(groups).hasCount(2);
            PlaywrightAssertions.assertThat(controlGroup).hasCount(0);
            resetHistoryFilters();
            selectHistoryFilter("asset", "LOW_VALUE_ITEM", null, "assetCategories");
            PlaywrightAssertions.assertThat(groups).hasCount(1);
            PlaywrightAssertions.assertThat(controlGroup).isVisible();
            detail.attachScreenshot("TC-FP-HIST-UI-003 — тип залишає лише контрольний ресурс");
            resetHistoryFilters();
            selectHistoryFilter("asset", "NON_SERIES_PRODUCT", null, "assetCategories");
            PlaywrightAssertions.assertThat(groups).hasCount(0);
            resetHistoryFilters();
            page.getByTestId("fly-point-history-filter-period").click();
            assertThat(page.waitForResponse(response -> isHistoryResponse(response, pointZulu.getId())
                            && today.toString().equals(query(response.url(), "fromDate"))
                            && today.toString().equals(query(response.url(), "toDate")),
                    () -> page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("1 день").setExact(true)).click())
                    .status()).isEqualTo(200);
            PlaywrightAssertions.assertThat(oldGroup).hasCount(0);
            PlaywrightAssertions.assertThat(groups).hasCount(2);
            detail.attachScreenshot("Період один день");
            resetHistoryFilters();
        });

        detail.attachScreenshot("TC-FP-HIST-UI-003 — історія після скидання відборів");
    }

    @Test
    @TestCaseId("TC-FP-HIST-UI-004")
    @Description("CPMA-5855: API-підготовка +15 учора, +20 та −7 сьогодні; справжній перехід "
            + "до вкладки історії й розгортання рядка. Денний підсумок 15+20−7=28, деталі 35 і 28.")
    public void dailySummaryMatchesExpandedMovementsAndCurrentStock() throws Exception {
        var today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
        var location = storages.createFlyPointStorage(warehouse.getId(), "fp-daily-ui-");
        var recipient = storages.createFlyPointStorage(warehouse.getId(), "fp-daily-ui-recipient-");
        historyLocations.addAll(List.of(location, recipient));
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
        var resource = resources.createUniqueResource("fp-daily-ui-");
        historyResources.add(resource);
        var supplier = storages.createSupplierStorage("fp-daily-ui-supplier-");
        historyLocations.add(supplier);
        testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, supplier.getId());
        var relocation = new RelocationFixture(testContext, apiExecutor);
        relocation.createExternalReceive(UserRole.ADMIN, location.getId(), resource.getId(), 15,
                "daily-ui-opening-" + resource.getId(), false, today.minusDays(1));
        relocation.createExternalReceive(UserRole.ADMIN, location.getId(), resource.getId(), 20,
                "daily-ui-incoming-" + resource.getId(), false, today);
        relocation.createSendAndFinishBySender(UserRole.ADMIN, location.getId(), recipient.getId(), resource.getId(), 7);
        new FlyPointDailyBalanceFixture(testContext, apiExecutor).awaitBalances(location.getId(), resource.getId(),
                Map.of(today, new FlyPointDailyBalanceFixture.DailyBalance(15, 28)));
        var detail = openAuthenticatedPoints().openPoint(location.getId()).waitForHeading(location.getName());
        assertThat(page.waitForResponse(response -> isHistoryResponse(response, location.getId()),
                () -> detail.openTab(FlyPointDetailPage.HISTORY_TAB)).status()).isEqualTo(200);
        var group = historyGroup(today, resource.getId());
        PlaywrightAssertions.assertThat(group).isVisible();
        detail.attachScreenshot("TC-FP-HIST-UI-004 — денні залишки 15 +20 −7 =28");
        var cells = group.getByRole(AriaRole.CELL);
        SoftAssertions.assertSoftly(softly -> {
            softly.check(() -> PlaywrightAssertions.assertThat(cells.nth(3)).hasText(Pattern.compile("^15 ")));
            softly.check(() -> PlaywrightAssertions.assertThat(cells.nth(4)).hasText(Pattern.compile("^\\+20 ")));
            softly.check(() -> PlaywrightAssertions.assertThat(cells.nth(5)).hasText(Pattern.compile("^[−-]7 ")));
            softly.check(() -> PlaywrightAssertions.assertThat(cells.nth(6)).hasText(Pattern.compile("^28 ")));
        });
        group.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Розгорнути")).click();
        var operations = page.locator("[data-testid^='fly-point-history-operation-']");
        PlaywrightAssertions.assertThat(operations).hasCount(2);
        detail.attachScreenshot("TC-FP-HIST-UI-004 — розгорнуті операції з залишками 35 та 28");
        PlaywrightAssertions.assertThat(operations.filter(new Locator.FilterOptions().setHasText("Надходження"))
                .getByRole(AriaRole.CELL).last()).hasText(Pattern.compile("^35 "));
        PlaywrightAssertions.assertThat(operations.filter(new Locator.FilterOptions().setHasText("Передача"))
                .getByRole(AriaRole.CELL).last()).hasText(Pattern.compile("^28 "));
        assertThat(relocation.getResourceStock(location.getId(), resource.getId(), UserRole.ADMIN)).isEqualTo(28);
        assertThat(relocation.getResourceStock(recipient.getId(), resource.getId(), UserRole.ADMIN)).isEqualTo(7);
    }

    private void selectHistoryFilter(String filter, Object option, String search, String queryKey) {
        selectHistoryFilter(pointZulu.getId(), filter, option, search, queryKey);
    }

    private FlyPointsPage openAuthenticatedPoints() {
        Allure.step("Підтвердити сесію комірника перед UI після API-підготовки", () ->
                injectSessionCookies(authService.getSessionForUser(keeper.username(), keeper.password()),
                        sessionCookieDomain()));
        return new FlyPointsPage(page).open();
    }

    private void selectHistoryFilter(long pointId, String filter, Object option, String search, String queryKey) {
        var prefix = "fly-point-history-filter-" + filter;
        page.getByTestId(prefix).click();
        if (search != null) {
            page.getByTestId(prefix + "-search").fill(search);
        }
        var response = page.waitForResponse(result -> isHistoryResponse(result, pointId)
                        && String.valueOf(option).equals(query(result.url(), queryKey)),
                () -> page.getByTestId(prefix + "-option-" + option).click());
        assertThat(response.status()).isEqualTo(200);
        page.keyboard().press("Escape");
    }

    @Test
    @TestCaseId("TC-FP-HIST-UI-005")
    @Description("Найраніше надходження заднім числом без знімка: +10 D−1, +3 D−2, +5 D. "
            + "Реальні навігація, розгортання всіх днів і UI-відбори контрагента та періоду; 3/13/18 до 300 секунд.")
    public void earliestBackdatedDetailsMatchDailyEndsAndStayCorrectUnderUiFilters() throws Exception {
        var today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
        var location = storages.createFlyPointStorage(warehouse.getId(), "fp-earliest-ui-");
        historyLocations.add(location);
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
        var resource = resources.createUniqueResource("fp-earliest-ui-");
        historyResources.add(resource);
        var supplierA = storages.createSupplierStorage("fp-earliest-ui-supplier-a-");
        var supplierB = storages.createSupplierStorage("fp-earliest-ui-supplier-b-");
        historyLocations.addAll(List.of(supplierA, supplierB));
        var relocation = new RelocationFixture(testContext, apiExecutor);
        testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, supplierA.getId());
        var middle = relocation.createExternalReceive(UserRole.ADMIN, location.getId(), resource.getId(), 10,
                "earliest-ui-middle-" + resource.getId(), false, today.minusDays(1));
        try (var snapshots = new FlyPointHistorySnapshotFixture(location.getId(), resource.getId())) {
            snapshots.assertNoSnapshots();
            testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, supplierB.getId());
            var first = relocation.createExternalReceive(UserRole.ADMIN, location.getId(), resource.getId(), 3,
                    "earliest-ui-first-" + resource.getId(), false, today.minusDays(2));
            testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, supplierA.getId());
            var newest = relocation.createExternalReceive(UserRole.ADMIN, location.getId(), resource.getId(), 5,
                    "earliest-ui-newest-" + resource.getId(), false, today);
            var softly = new SoftAssertions();
            softly.check(() -> new FlyPointDailyBalanceFixture(testContext, apiExecutor)
                    .awaitOperationBalances(location.getId(), resource.getId(), Map.of(
                            first.getId(), java.math.BigDecimal.valueOf(3),
                            middle.getId(), java.math.BigDecimal.valueOf(13),
                            newest.getId(), java.math.BigDecimal.valueOf(18))));
            snapshots.attachCorrectionState();
            var detail = openAuthenticatedPoints().openPoint(location.getId()).waitForHeading(location.getName());
            assertThat(page.waitForResponse(response -> isHistoryResponse(response, location.getId()),
                    () -> detail.openTab(FlyPointDetailPage.HISTORY_TAB)).status()).isEqualTo(200);
            var groups = page.locator("[data-testid^='fly-point-history-row-']:not([data-testid$='-toggle'])");
            PlaywrightAssertions.assertThat(groups).hasCount(3);
            for (var entry : Map.of(today.minusDays(2), 3, today.minusDays(1), 13, today, 18).entrySet()) {
                var group = historyGroup(entry.getKey(), resource.getId());
                softly.check(() -> PlaywrightAssertions.assertThat(group.getByRole(AriaRole.CELL).nth(6))
                        .hasText(Pattern.compile("^" + entry.getValue() + " ")));
                group.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Розгорнути")).click();
            }
            detail.attachScreenshot("TC-FP-HIST-UI-005 — найраніший день і всі деталі 3 13 18");
            for (var entry : Map.of(first.getId(), 3, middle.getId(), 13, newest.getId(), 18).entrySet()) {
                // Each day in this scenario has one operation, rendered as the next table row.
                var date = entry.getKey().equals(first.getId()) ? today.minusDays(2)
                        : entry.getKey().equals(middle.getId()) ? today.minusDays(1) : today;
                var row = historyGroup(date, resource.getId()).locator("xpath=following-sibling::tr[1]");
                softly.check(() -> PlaywrightAssertions.assertThat(row.getByRole(AriaRole.CELL).last())
                        .hasText(Pattern.compile("^" + entry.getValue() + " ")));
            }
            selectHistoryFilter(location.getId(), "storage", supplierB.getId(), supplierB.getName(), "storageIds");
            PlaywrightAssertions.assertThat(groups).hasCount(1);
            var earliest = historyGroup(today.minusDays(2), resource.getId());
            var expand = earliest.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Розгорнути"));
            if (expand.count() > 0) expand.click();
            softly.check(() -> PlaywrightAssertions.assertThat(page.locator("[data-testid^='fly-point-history-operation-']")
                    .getByRole(AriaRole.CELL).last()).hasText(Pattern.compile("^3 ")));
            detail.attachScreenshot("TC-FP-HIST-UI-005 — контрагент залишає найраніший залишок 3");
            assertThat(page.waitForResponse(result -> isHistoryResponse(result, location.getId()),
                    () -> page.getByTestId("fly-point-history-filter-reset").click()).status()).isEqualTo(200);
            page.getByTestId("fly-point-history-filter-period").click();
            assertThat(page.waitForResponse(result -> isHistoryResponse(result, location.getId())
                            && today.toString().equals(query(result.url(), "fromDate"))
                            && today.toString().equals(query(result.url(), "toDate")),
                    () -> page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("1 день").setExact(true)).click())
                    .status()).isEqualTo(200);
            PlaywrightAssertions.assertThat(groups).hasCount(1);
            var current = historyGroup(today, resource.getId());
            expand = current.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Розгорнути"));
            if (expand.count() > 0) expand.click();
            softly.check(() -> PlaywrightAssertions.assertThat(page.locator("[data-testid^='fly-point-history-operation-']")
                    .getByRole(AriaRole.CELL).last()).hasText(Pattern.compile("^18 ")));
            detail.attachScreenshot("TC-FP-HIST-UI-005 — період D зберігає залишок 18");
            softly.assertThat(relocation.getResourceStock(location.getId(), resource.getId(), UserRole.ADMIN)).isEqualTo(18);
            softly.assertAll();
        }
    }

    private void resetHistoryFilters() {
        assertThat(page.waitForResponse(result -> isHistoryResponse(result, pointZulu.getId()),
                () -> page.getByTestId("fly-point-history-filter-reset").click()).status()).isEqualTo(200);
    }

    private Locator historyGroup(LocalDate date, long resourceId) {
        return page.getByTestId("fly-point-history-row-" + date + "-" + resourceId);
    }

    private static boolean isHistoryResponse(Response response, long id) {
        return "GET".equals(response.request().method())
                && URI.create(response.url()).getPath().endsWith("/fly-points/" + id + "/operation-history");
    }

    private void mockFlyPoints() {
        page.route(POINTS_ROUTE, route -> {
            String term = query(route.request().url(), "term");
            List<Map<String, Object>> points = pointCards();
            if (term != null && !term.isBlank()) {
                String normalized = term.toLowerCase(Locale.ROOT);
                points = points.stream()
                        .filter(point -> String.valueOf(point.get("name"))
                                .toLowerCase(Locale.ROOT)
                                .contains(normalized))
                        .toList();
            }
            fulfillJson(route, points);
        });
        page.route(UNASSIGNED_CREWS_ROUTE, route -> fulfillJson(route, List.of(Map.of(
                "id", unassignedCrew.getId(),
                "name", unassignedCrew.getName(),
                "active", true,
                "parent", parent(),
                "hasStock", false))));
    }

    private List<Map<String, Object>> pointCards() {
        return List.of(
                point(pointAlpha.getId(), pointAlpha.getName(), true, true, 1, 2),
                point(pointZulu.getId(), pointZulu.getName(), true, true, 0, 0),
                point(9_000_000_003L, inactivePointName(), false, false, 0, 0));
    }

    private Map<String, Object> point(long id, String name, boolean active, boolean hasStock,
                                      int crewsCount, int writeOffIssuesCount) {
        Map<String, Object> value = new LinkedHashMap<>();
        value.put("id", id);
        value.put("name", name);
        value.put("active", active);
        value.put("parent", parent());
        value.put("hasStock", hasStock);
        value.put("crewsCount", crewsCount);
        value.put("writeOffIssuesCount", writeOffIssuesCount);
        return value;
    }

    private Map<String, Object> parent() {
        return Map.of("id", warehouse.getId(), "name", warehouse.getName());
    }

    private String inactivePointName() {
        return "Middle inactive point " + warehouse.getId();
    }

    private static String query(String url, String key) {
        String raw = URI.create(url).getRawQuery();
        if (raw == null) {
            return null;
        }
        for (String part : raw.split("&")) {
            String[] pair = part.split("=", 2);
            String name = URLDecoder.decode(pair[0], StandardCharsets.UTF_8).replace("[]", "");
            if (name.equals(key) && pair.length == 2) {
                return URLDecoder.decode(pair[1], StandardCharsets.UTF_8);
            }
        }
        return null;
    }

    private static void fulfillJson(Route route, Object body) {
        try {
            route.fulfill(new Route.FulfillOptions()
                    .setStatus(200)
                    .setContentType("application/json")
                    .setBody(JSON.writeValueAsString(body)));
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Could not serialize mocked fly-points response", e);
        }
    }
}
