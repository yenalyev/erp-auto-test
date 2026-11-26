package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.BusinessRole;
import com.erp.enums.MilUnitType;
import com.erp.enums.StorageKind;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.UnitManagementPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Exact single-role grants; no crew permission or administrator grant on the tested actor. */
@Epic("Inventory")
@Feature("Battalion stock visibility with LOCATION-only subtree grants")
public class BattalionInventoryVisibilityUiTest extends BaseUITest {
    private static final UserRole ACTOR = UserRole.CREW_READ;
    private StorageFixture storages;
    private ResourceFixture resources;
    private InventoryFixture inventory;
    private AccessFixture access;
    private UserFixture users;
    private final List<StorageResponse> owned = new ArrayList<>();
    private ResourceResponse resource;
    private UserFixture.BusinessActor actor;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storages = new StorageFixture(testContext, apiExecutor);
        resources = new ResourceFixture(testContext, apiExecutor);
        inventory = new InventoryFixture(testContext, apiExecutor);
        access = new AccessFixture(testContext, apiExecutor);
        users = new UserFixture(testContext, apiExecutor);
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
    }

    @Test @TestCaseId("TC-BAT-STOCK-001")
    @Description("Head, no crews, SUBTREE limited to LOCATION: own and child warehouse stocks remain visible.")
    public void headWithoutCrewsSubtreeLocations() { verify("TC-BAT-STOCK-001", false, true, false); }

    @Test @TestCaseId("TC-BAT-STOCK-002")
    @Description("Viewer, no crews, SUBTREE limited to LOCATION: own and child warehouse stocks remain visible.")
    public void viewerWithoutCrewsSubtreeLocations() { verify("TC-BAT-STOCK-002", true, true, false); }

    @Test @TestCaseId("TC-BAT-STOCK-003")
    public void headWithoutCrewsLocationOnly() { verify("TC-BAT-STOCK-003", false, false, false); }

    @Test @TestCaseId("TC-BAT-STOCK-004")
    public void viewerWithoutCrewsLocationOnly() { verify("TC-BAT-STOCK-004", true, false, false); }

    @Test @TestCaseId("TC-BAT-STOCK-005")
    public void headWithCrewSubtreeLocations() { verify("TC-BAT-STOCK-005", false, true, true); }

    @Test @TestCaseId("TC-BAT-STOCK-006")
    public void viewerWithCrewSubtreeLocations() { verify("TC-BAT-STOCK-006", true, true, true); }

    private StorageResponse track(StorageResponse storage) { owned.add(storage); return storage; }

    private void seed(long id, double amount) {
        inventory.openSession(id);
        inventory.conductInventory(id, UserRole.ADMIN,
                InventoryDataFactory.seedAmounts(Map.of(resource.getId(), amount)));
        inventory.ensureClosed(id);
    }

    private void verify(String caseId, boolean viewer, boolean subtree, boolean withCrew) {
        StorageResponse battalion = track(storages.createStorage(StorageDataFactory.unitStorage(
                storages.resolveParentUnit().getId(), "bat-stock-root")
                .milUnitType(MilUnitType.BATALION).build()));
        StorageResponse warehouse = track(storages.createChildStorage(battalion.getId(), "bat-stock-child"));
        StorageResponse outsider = track(storages.createChildStorage(
                storages.resolveParentUnit().getId(), "bat-stock-outsider"));
        StorageResponse crew = withCrew ? track(storages.createCrewStorage(battalion.getId(), "bat-stock-crew")) : null;
        assertThat(owned.stream().filter(s -> s.getKind() == StorageKind.CREW).count())
                .as("Explicit crew precondition").isEqualTo(withCrew ? 1L : 0L);
        assertThat(battalion.getMilUnitType()).isEqualTo("BATALION");
        resource = resources.createUniqueResource("bat-stock-resource");
        seed(battalion.getId(), 11.0);
        seed(warehouse.getId(), 7.0);
        seed(outsider.getId(), 19.0);
        actor = users.createBusinessActor(getPlaywrightSessionProvider(),
                BusinessRole.BUSINESS_UNIT_OWNER, List.of(battalion));
        String roleName = viewer ? UserFixture.BUSINESS_UNIT_VIEWER_ROLE_NAME : UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME;
        GrantScopeKind scope = subtree ? GrantScopeKind.SUBTREE : GrantScopeKind.LOCATION;
        access.revokeAll(actor.userId());
        access.ensureGrants(actor.userId(), List.of(roleName), List.of(), scope, battalion.getId(),
                subtree ? List.of(StorageKind.LOCATION) : null);
        var grants = access.grants(actor.userId(), false);
        assertThat(grants).hasSize(1).allSatisfy(grant -> {
            assertThat(grant.getRole().getName()).isEqualTo(roleName);
            assertThat(grant.getScopeKind()).isEqualTo(scope);
            assertThat(grant.getStorage().getId()).isEqualTo(battalion.getId());
            assertThat(grant.getPermissionKey()).isNull();
            if (subtree) assertThat(grant.getStorageKinds()).containsExactly(StorageKind.LOCATION);
        });
        apiExecutor.setSessionForRole(ACTOR, actor.username(), actor.password());
        var cookies = authService.getSessionForUser(actor.username(), actor.password());
        Allure.parameter("role", roleName);
        Allure.parameter("scope", scope);
        Allure.parameter("withCrew", withCrew);
        Allure.parameter("battalionId", battalion.getId());
        Allure.parameter("warehouseId", warehouse.getId());
        Allure.parameter("actor", actor.username());
        var me = apiExecutor.execute(ApiEndpointDefinition.USER_GET_ME, ACTOR);
        assertThat(me.statusCode()).isEqualTo(200);
        assertThat(me.jsonPath().getBoolean("isAdmin")).isFalse();
        assertThat(inventory.getResourceStock(battalion.getId(), resource.getId(), ACTOR)).isEqualTo(11.0);
        if (subtree) assertThat(inventory.getResourceStock(warehouse.getId(), resource.getId(), ACTOR)).isEqualTo(7.0);
        else assertThat(apiExecutor.execute(ApiEndpointDefinition.STORAGE_INVENTORY_GET, ACTOR,
                String.valueOf(warehouse.getId())).statusCode()).isIn(403, 404);
        assertThat(apiExecutor.execute(ApiEndpointDefinition.STORAGE_INVENTORY_GET, ACTOR,
                String.valueOf(outsider.getId())).statusCode()).isIn(403, 404);
        if (crew != null) assertThat(apiExecutor.execute(ApiEndpointDefinition.STORAGE_INVENTORY_GET, ACTOR,
                String.valueOf(crew.getId())).statusCode()).isIn(403, 404);

        browserContext.clearCookies();
        injectSessionCookies(cookies, sessionCookieDomain());
        injectWorkspaceView(actor.username(), battalion.getId());
        page.navigate(ConfigProvider.getBaseUrl() + "/");
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        // The single-location control renders a static workspace label instead of a picker.
        if (sidebar.isWorkspaceSelectorVisible()) sidebar.selectWorkspaceByName(battalion.getName());
        screenshot(caseId, "sidebar");
        assertThat(sidebar.isNavItemVisible("Залишки")).as("Stocks link visible for %s / %s", roleName, scope).isTrue();
        sidebar.openGroup("Залишки");
        UnitManagementPage stocks = new UnitManagementPage(page).waitForLoaded();
        stocks.waitForResourceInTable(resource.getName());
        assertThat(page.url()).contains("/inventory");
        assertThat(stocks.getResourceTotalAmount(resource.getName())).isEqualTo(subtree ? 18.0 : 11.0);
        screenshot(caseId, "battalion-stock");
        stocks.refreshInventoryTable();
        assertThat(page.url()).contains("/inventory");
        assertThat(stocks.getResourceTotalAmount(resource.getName())).isEqualTo(subtree ? 18.0 : 11.0);
        if (viewer) {
            assertThat(stocks.isConductInventoryButtonVisible()).isFalse();
            assertThat(stocks.isOpenInventoryButtonVisible()).isFalse();
        }
        if (subtree) {
            sidebar.selectWorkspaceByName(warehouse.getName());
            page.waitForCondition(() -> {
                try { return stocks.getResourceTotalAmount(resource.getName()) == 7.0; }
                catch (RuntimeException loading) { return false; }
            });
            assertThat(sidebar.isNavItemVisible("Залишки")).isTrue();
            assertThat(stocks.getResourceTotalAmount(resource.getName())).isEqualTo(7.0);
            screenshot(caseId, "child-stock");
        }
        assertThat(inventory.getResourceStock(battalion.getId(), resource.getId(), UserRole.ADMIN)).isEqualTo(11.0);
        assertThat(inventory.getResourceStock(warehouse.getId(), resource.getId(), UserRole.ADMIN)).isEqualTo(7.0);
        assertThat(inventory.getResourceStock(outsider.getId(), resource.getId(), UserRole.ADMIN)).isEqualTo(19.0);
    }

    private void screenshot(String caseId, String step) {
        attachScreenshot(caseId + " — " + step);
        String directory = System.getProperty("battalion.stock.evidence");
        if (directory != null) {
            try {
                Path target = Path.of(directory).toAbsolutePath();
                Files.createDirectories(target);
                page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(target.resolve(caseId + "-" + step + ".png")));
            } catch (java.io.IOException error) { throw new IllegalStateException(error); }
        }
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupScenario() {
        apiExecutor.restoreDefaultSessionForRole(ACTOR);
        SoftAssertions cleanup = new SoftAssertions();
        if (actor != null) {
            cleanup.check(() -> {
                users.deactivateUser(UserRole.ADMIN, actor.userId());
                assertThat(users.getUser(UserRole.ADMIN, actor.userId()).isEnabled()).isFalse();
                assertThat(access.grants(actor.userId(), false)).isEmpty();
                actor = null;
            });
        }
        for (StorageResponse storage : new ArrayList<>(owned).reversed()) {
            cleanup.check(() -> {
                if (resource != null) inventory.removeResourceFromStorage(storage.getId(), resource.getId(), UserRole.ADMIN);
                assertThat(storages.archiveStorage(UserRole.ADMIN, storage.getId())).isTrue();
                assertThat(storages.getById(UserRole.ADMIN, storage.getId()).getActive()).isFalse();
                storages.untrackForCleanup(storage.getId());
                owned.remove(storage);
            });
        }
        if (resource != null) cleanup.check(() -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200);
            resource = null;
        });
        cleanup.assertAll();
    }

    @AfterClass(alwaysRun = true)
    public void retryCleanup() { cleanupScenario(); }
}
