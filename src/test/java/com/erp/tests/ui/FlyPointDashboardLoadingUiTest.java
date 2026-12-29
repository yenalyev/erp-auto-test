package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.MilUnitType;
import com.erp.enums.UserRole;
import com.erp.fixtures.CrewRegionFixture;
import com.erp.fixtures.CrewRegionFixture.CrewRegionScenario;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.FlyPointDetailPage;
import com.erp.pages.FlyPointsPage;
import com.erp.pages.UnitManagementPage;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Route;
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
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI: завантаження залишків на картці точки вильоту.
 */
@Slf4j
@Epic("Inventory")
@Feature("Crew / Fly Point Inventory UI")
@Story("Fly-point inventory loading")
public class FlyPointDashboardLoadingUiTest extends BaseUITest {

    private static final String RESOURCE_PREFIX = "ui-fly-load-";
    private static final double ISSUE_AMOUNT = 10.0;
    private static final String CATEGORIES_ROUTE = "**/api/v1/resources/categories";

    private StorageFixture storageFixture;
    private StorageRegionFixture regionFixture;
    private CrewRegionFixture crewFixture;
    private RelocationFixture relocationFixture;
    private ResourceFixture resourceFixture;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        crewFixture = new CrewRegionFixture(testContext, apiExecutor, storageFixture, regionFixture, MilUnitType.BATALION);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);

        storageFixture.prepareContext();
        resourceFixture.fetchSharedUnit(3);
        resourceFixture.fetchSharedResourceCategory();
        relocationFixture.prepareContext();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupArtifacts() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupClass() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @Test(priority = 10)
    @TestCaseId("TC-UI-FLY-LOAD-001")
    @Description("Із бічного меню відкривається картка точки з доступним фільтром і залишком ресурсу")
    @Severity(SeverityLevel.CRITICAL)
    public void sidebarFlyPointStocksFinishesLoadingAndShowsTable() {
        SeededFlyPoint seed = seedFlyPointWithStock("ui-fll-1-");
        openList(seed).openPoint(seed.flyPointId());
        verifyStocks(seed);
    }

    @Test(priority = 20)
    @TestCaseId("TC-UI-FLY-LOAD-002")
    @Description("Залишки та пошук доступні до завершення запиту довідника категорій")
    @Severity(SeverityLevel.CRITICAL)
    public void stocksTableVisibleWhileShortStatsPending() {
        SeededFlyPoint seed = seedFlyPointWithStock("ui-fll-2-");
        FlyPointsPage list = openList(seed);
        List<Route> held = new ArrayList<>();
        page.route(CATEGORIES_ROUTE, held::add);
        try {
            list.openPoint(seed.flyPointId());
            verifyStocks(seed);
            assertThat(held).as("Перехоплено запит категорій").isNotEmpty();
        } finally {
            page.unroute(CATEGORIES_ROUTE);
            held.forEach(Route::resume);
        }
    }

    @Test(priority = 30)
    @TestCaseId("TC-UI-FLY-LOAD-003")
    @Description("Помилка довідника категорій не блокує відображення та пошук залишків")
    @Severity(SeverityLevel.NORMAL)
    public void abortShortStatsDoesNotLeaveInfiniteSpinner() {
        SeededFlyPoint seed = seedFlyPointWithStock("ui-fll-3-");
        FlyPointsPage list = openList(seed);
        List<Route> aborted = new ArrayList<>();
        page.route(CATEGORIES_ROUTE, route -> {
            route.abort();
            aborted.add(route);
        });
        try {
            list.openPoint(seed.flyPointId());
            verifyStocks(seed);
            assertThat(aborted).as("Скасовано запит категорій").isNotEmpty();
        } finally {
            page.unroute(CATEGORIES_ROUTE);
        }
    }

    @Test(priority = 40)
    @TestCaseId("TC-UI-FLY-LOAD-004")
    @Description("Залишки доступні після перемикання вкладок картки точки вильоту")
    @Severity(SeverityLevel.NORMAL)
    public void switchingDashboardSubTabsDoesNotLeaveSpinner() {
        SeededFlyPoint seed = seedFlyPointWithStock("ui-fll-4-");
        FlyPointDetailPage detail = openList(seed).openPoint(seed.flyPointId());
        verifyStocks(seed);
        detail.openTab(FlyPointDetailPage.HISTORY_TAB)
                .openTab("Списання")
                .openStocks(seed.flyPointId());
        verifyStocks(seed);
    }

    private FlyPointsPage openList(SeededFlyPoint seed) {
        injectRoleSession(UserRole.ADMIN, seed.unitId());
        return new FlyPointsPage(page).openViaSidebar();
    }

    private void verifyStocks(SeededFlyPoint seed) {
        PlaywrightAssertions.assertThat(page.getByTestId("inventory-filter-name")).isEnabled();
        UnitManagementPage stock = new UnitManagementPage(page)
                .searchExactStock(seed.resourceName(), ISSUE_AMOUNT);
        stock.attachScreenshot("Залишки точки вильоту");
    }

    private SeededFlyPoint seedFlyPointWithStock(String prefix) {
        CrewRegionScenario scenario = crewFixture.prepareFlyPointScenario(prefix);
        ResourceResponse resource = resourceFixture.createUniqueResource(RESOURCE_PREFIX);
        relocationFixture.ensureStock(scenario.memberStorageId(), resource.getId(), 100.0);
        relocationFixture.seedCrewStock(
                UserRole.PRIMARY_LOCATION_OWNER,
                scenario.memberStorageId(),
                scenario.flyPoint().getId(),
                resource.getId(),
                ISSUE_AMOUNT);
        return new SeededFlyPoint(
                scenario.unit().getId(),
                scenario.flyPoint().getId(),
                normalizeName(resource.getName()));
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

    private record SeededFlyPoint(long unitId, long flyPointId, String resourceName) {
    }
}
