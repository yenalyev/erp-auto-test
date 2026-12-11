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
        FlyPointsPage flyPoints = new FlyPointsPage(page).open();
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

        FlyPointsPage flyPoints = new FlyPointsPage(page).open();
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
    @Description("Заголовки таблиці, поля відбору та сортування за операцією на картці точки.")
    public void operationHistoryTableExposesRequestedColumnsFiltersAndSort() {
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
        FlyPointDetailPage detail = new FlyPointsPage(page).open()
                .openPoint(location.getId()).waitForHeading(location.getName())
                .openTab(FlyPointDetailPage.HISTORY_TAB);
        var table = page.getByRole(AriaRole.TABLE).filter(new Locator.FilterOptions().setHasText(resource.getName()));
        PlaywrightAssertions.assertThat(table.getByText(resource.getName())).isVisible();
        for (String filter : List.of("Період", "Ресурс", "Категорія", "Склад / Точка", "Постачальник", "Тип ресурсу")) {
            PlaywrightAssertions.assertThat(page.getByText(filter,
                    new Page.GetByTextOptions().setExact(true)).first()).isVisible();
        }
        detail.attachScreenshot("Колонки та фільтри історії точки");
        var headers = table.locator("thead th");
        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(headers.allInnerTexts().stream().map(String::trim).filter(s -> !s.isEmpty()).toList())
                    .as("Колонки операцій")
                    .containsExactly("Дата операції", "Ресурс", "Операція", "Кількість по операції",
                            "Залишок після операції");
            var operationSort = table.locator("thead").getByRole(
                    AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Операція").setExact(true));
            softly.assertThat(operationSort.count()).as("Доступне UI-сортування за операцією").isOne();
        });
        assertThat(page.waitForResponse(response -> isHistoryResponse(response, location.getId())
                        && query(response.url(), "sort") != null
                        && query(response.url(), "sort").startsWith("operation,"),
                () -> table.locator("thead").getByRole(
                        AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Операція").setExact(true)).click())
                .status()).isEqualTo(200);
    }

    @Test
    @TestCaseId("TC-FP-HIST-UI-003")
    @Description("Реальні операції, знаки та кольори кількості, залишок, сортування й відбори в історії точки.")
    public void historyFiltersAndSortsRealMovementsAndShowsSignedAmounts() {
        var today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
        var earlier = today.minusDays(2);
        String supplierName = "fp-history-ui-" + pointZulu.getId();
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
        Long categoryId = testContext.get(ContextKey.SHARED_RESOURCE_CATEGORY_ID);
        var alpha = resources.createUniqueResourceWithSupplier("fp-history-ui-alpha-", supplierName);
        historyResources.add(alpha);
        var zulu = resources.createUniqueResource("fp-history-ui-zulu-");
        historyResources.add(zulu);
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

        var detail = new FlyPointsPage(page).open().openPoint(pointZulu.getId()).waitForHeading(pointZulu.getName());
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
            PlaywrightAssertions.assertThat(groups).hasCount(3);
            resetHistoryFilters();
            selectHistoryFilter("storage", receiver.getId(), receiver.getName(), "storageIds");
            PlaywrightAssertions.assertThat(groups).hasCount(1);
            PlaywrightAssertions.assertThat(issueGroup).isVisible();
            resetHistoryFilters();
            selectHistoryFilter("supplier", supplierName, supplierName, "suppliers");
            PlaywrightAssertions.assertThat(groups).hasCount(2);
            PlaywrightAssertions.assertThat(controlGroup).hasCount(0);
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

        detail.attachScreenshot("Заголовки для сортування історії точки");
        SoftAssertions.assertSoftly(softly -> {
            var header = page.getByRole(AriaRole.TABLE).filter(new Locator.FilterOptions().setHas(oldGroup))
                    .locator("thead");
            for (var sort : Map.of("Дата", "dateTime", "Ресурс", "resource").entrySet()) {
                softly.check(() -> {
                    var button = header.getByRole(AriaRole.BUTTON,
                            new Locator.GetByRoleOptions().setName(sort.getKey()).setExact(true));
                    assertThat(button.count()).as("Кнопка сортування «%s»", sort.getKey()).isOne();
                    var response = page.waitForResponse(result -> isHistoryResponse(result, pointZulu.getId())
                                    && query(result.url(), "sort") != null
                                    && query(result.url(), "sort").startsWith(sort.getValue() + ","),
                            button::click);
                    assertThat(response.status()).isEqualTo(200);
                });
            }
        });
    }

    private void selectHistoryFilter(String filter, Object option, String search, String queryKey) {
        var prefix = "fly-point-history-filter-" + filter;
        page.getByTestId(prefix).click();
        if (search != null) {
            page.getByTestId(prefix + "-search").fill(search);
        }
        var response = page.waitForResponse(result -> isHistoryResponse(result, pointZulu.getId())
                        && String.valueOf(option).equals(query(result.url(), queryKey)),
                () -> page.getByTestId(prefix + "-option-" + option).click());
        assertThat(response.status()).isEqualTo(200);
        page.keyboard().press("Escape");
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
