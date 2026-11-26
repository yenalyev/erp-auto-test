package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.*;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.RelocationPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Battalion keeper journal access")
public class BattalionRelocationAccessUiTest extends BaseUITest {
    private static final UserRole ACTOR = UserRole.CREW_READ;
    private StorageFixture storages;
    private UserFixture users;
    private AccessFixture access;
    private InventoryFixture inventory;
    private ResourceFixture resources;
    private RelocationFixture relocations;
    private final List<StorageResponse> owned = new ArrayList<>();
    private final List<RelocationResponse> moves = new ArrayList<>();
    private UserFixture.BusinessActor actor;
    private ResourceResponse resource;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storages = new StorageFixture(testContext, apiExecutor);
        users = new UserFixture(testContext, apiExecutor);
        access = new AccessFixture(testContext, apiExecutor);
        inventory = new InventoryFixture(testContext, apiExecutor);
        resources = new ResourceFixture(testContext, apiExecutor);
        relocations = new RelocationFixture(testContext, apiExecutor);
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
    }

    @Test @TestCaseId("TC-BAT-REL-001")
    @Description("UI sends senderIds=P&receiverIds=P, states=CREATED,CANCELLED. Exactly two LOCATION grants on P, none on child A: only P→C may be returned. Known defect: hierarchy expansion leaks A→C in API/UI and totals.")
    public void keeperLocationOpensBattalion() { verify("TC-BAT-REL-001", GrantScopeKind.LOCATION, null); }

    @Test @TestCaseId("TC-BAT-REL-002")
    @Description("Open journal as keeper SUBTREE limited to LOCATION. UI sends own-side workspace IDs; CREW/FLY_POINT outside the grant must not break allowed requests.")
    public void keeperLocationSubtreeOpensBattalion() { verify("TC-BAT-REL-002", GrantScopeKind.SUBTREE, List.of(StorageKind.LOCATION)); }

    @Test @TestCaseId("TC-BAT-REL-003")
    @Description("Open journal as keeper SUBTREE of all location kinds, with child warehouse, crew and fly point. API and three UI tabs must show exact controls without 403.")
    public void keeperFullSubtreeOpensBattalion() { verify("TC-BAT-REL-003", GrantScopeKind.SUBTREE, null); }

    @Test @TestCaseId("TC-BAT-REL-004")
    @Description("LOCATION on P plus separate LOCATION on child A, without SUBTREE: journal senderIds=P&receiverIds=P must show P→C and A→C, while unrelated battalion remains inaccessible.")
    public void keeperExplicitChildLocationOpensBattalion() {
        verify("TC-BAT-REL-004", GrantScopeKind.LOCATION, null, true);
    }

    private StorageResponse track(StorageResponse location) { owned.add(location); return location; }

    private void seed(StorageResponse location) {
        inventory.openSession(location.getId());
        inventory.conductInventory(location.getId(), UserRole.ADMIN,
                InventoryDataFactory.seedAmounts(Map.of(resource.getId(), 20.0)));
        inventory.ensureClosed(location.getId());
    }

    private RelocationResponse send(StorageResponse from, StorageResponse to, String marker, boolean finish) {
        RelocationResponse move = relocations.createSendWithDescription(UserRole.ADMIN,
                from.getId(), to.getId(), resource.getId(), 1.0, marker);
        moves.add(move);
        if (finish) {
            move = relocations.resolve(UserRole.ADMIN, move.getId(), to.getId(), RelocationState.FINISHED, marker);
            moves.set(moves.size() - 1, move);
        }
        return move;
    }

    private void verify(String id, GrantScopeKind scope, List<StorageKind> kinds) {
        verify(id, scope, kinds, false);
    }

    private void verify(String id, GrantScopeKind scope, List<StorageKind> kinds, boolean explicitChild) {
        StorageResponse parent = track(storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName("bat-rel-parent"))
                .kind(StorageKind.LOCATION).features(Set.of(LocationFeature.RELOCATIONS))
                .relation(StorageRelation.INTERNAL).accessMode(StorageAccessMode.FULL_ACCESS).build()));
        StorageResponse battalion = track(storages.createStorage(StorageDataFactory.unitStorage(parent.getId(), "bat-rel-root")
                .milUnitType(MilUnitType.BATALION).build()));
        StorageResponse warehouse = track(storages.createChildStorage(battalion.getId(), "bat-rel-child"));
        track(storages.createCrewStorage(battalion.getId(), "bat-rel-crew"));
        track(storages.createFlyPointStorage(battalion.getId(), "bat-rel-point"));
        StorageResponse foreign = track(storages.createUnitStorage(parent.getId(), "bat-rel-foreign"));
        StorageResponse counterparty = track(storages.createChildStorage(parent.getId(), "bat-rel-counterparty"));
        resource = resources.createUniqueResource("bat-rel-resource");
        for (StorageResponse location : List.of(battalion, warehouse, foreign, counterparty)) seed(location);
        RelocationResponse active = send(battalion, counterparty, id + "-active", false);
        RelocationResponse sent = send(battalion, counterparty, id + "-sent", true);
        RelocationResponse received = send(counterparty, battalion, id + "-received", true);
        RelocationResponse child = send(warehouse, counterparty, id + "-child", false);
        send(foreign, counterparty, id + "-foreign", false);
        Map<Long, Double> before = stocks();
        Allure.addAttachment(id + " — scenario IDs", "text/plain", "P=" + battalion.getId()
                + ", A=" + warehouse.getId() + ", C=" + counterparty.getId()
                + ", allowed relocation=" + active.getId() + ", child relocation=" + child.getId());

        Allure.step("Create isolated keeper with exactly the two scoped roles", () -> {
            actor = users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.UNIT_KOMIRNIK, List.of(battalion));
            access.revokeAll(actor.userId());
            access.ensureGrants(actor.userId(), List.of(UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME,
                    UserFixture.CREW_WRITE_ROLE_NAME), List.of(), scope, battalion.getId(), kinds);
            if (explicitChild) access.ensureGrants(actor.userId(), List.of(UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME,
                    UserFixture.CREW_WRITE_ROLE_NAME), List.of(), GrantScopeKind.LOCATION, warehouse.getId());
            List<AccessGrantResponse> grants = access.grants(actor.userId(), false);
            Allure.addAttachment(id + " — scope proof", "text/plain", grants.toString());
            assertThat(grants).hasSize(explicitChild ? 4 : 2).allSatisfy(grant -> {
                assertThat(grant.getScopeKind()).isEqualTo(scope);
                assertThat(grant.getStorage().getId()).isIn(explicitChild
                        ? List.of(battalion.getId(), warehouse.getId()) : List.of(battalion.getId()));
                assertThat(grant.getPermissionKey()).isNull();
                if (kinds != null) assertThat(grant.getStorageKinds()).containsExactlyElementsOf(kinds);
            });
            assertThat(grants.stream().filter(g -> g.getStorage().getId().equals(battalion.getId())).count()).isEqualTo(2);
            if (explicitChild) assertThat(grants.stream().filter(g -> g.getStorage().getId().equals(warehouse.getId())).count()).isEqualTo(2);
            apiExecutor.setSessionForRole(ACTOR, actor.username(), actor.password());
            assertThat(users.getMe(ACTOR).getIsAdmin()).isFalse();
        });
        // RelocationPage sends the selected workspace as its own-side scope. The server
        // expands descendants; the expected data must still respect the actor's grants.
        List<Long> allowed = List.of(battalion.getId());
        boolean childAllowed = scope == GrantScopeKind.SUBTREE || explicitChild;
        List<String> activeMarkers = childAllowed ? List.of(active.getDescription(), child.getDescription()) : List.of(active.getDescription());
        List<Long> activeIds = childAllowed ? List.of(active.getId(), child.getId()) : List.of(active.getId());
        SoftAssertions checks = new SoftAssertions();
        Allure.step("API: exact controls, totals and foreign isolation", () -> {
            apiTab(checks, allowed, "В дорозі", activeIds);
            apiTab(checks, allowed, "Видано", List.of(sent.getId()));
            apiTab(checks, allowed, "Отримано", List.of(received.getId()));
            if (childAllowed) apiTab(checks, List.of(warehouse.getId()), "В дорозі", List.of(child.getId()));
            else for (ApiEndpointDefinition endpoint : List.of(ApiEndpointDefinition.RELOCATION_GET_PAGE, ApiEndpointDefinition.RELOCATION_GET_TOTALS)) {
                var denied = apiExecutor.executeWithQueryParams(endpoint, ACTOR,
                        Map.of("senderIds", List.of(warehouse.getId()), "receiverIds", List.of(warehouse.getId())));
                checks.assertThat(denied.statusCode()).as("Child without grant %s", endpoint).isEqualTo(403);
                checks.assertThat(denied.asString()).doesNotContain(child.getDescription());
            }
            for (ApiEndpointDefinition endpoint : List.of(ApiEndpointDefinition.RELOCATION_GET_PAGE, ApiEndpointDefinition.RELOCATION_GET_TOTALS)) {
                var denied = apiExecutor.executeWithQueryParams(endpoint, ACTOR,
                        Map.of("senderIds", List.of(foreign.getId()), "receiverIds", List.of(foreign.getId())));
                checks.assertThat(denied.statusCode()).as("Foreign %s", endpoint).isEqualTo(403);
                checks.assertThat(denied.asString()).doesNotContain(id + "-foreign");
            }
        });

        List<String> network = new ArrayList<>();
        List<String> errors = new ArrayList<>();
        page.onResponse(response -> {
            if (page.url().contains("/relocations") && response.url().contains("/api/v1/")) {
                String entry = response.status() + " " + response.url();
                network.add(entry);
                if (response.status() >= 400) errors.add(entry);
            }
        });
        Allure.step("UI: select battalion and open journal through sidebar", () -> {
            browserContext.clearCookies();
            injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()), sessionCookieDomain());
            injectWorkspaceView(actor.username(), battalion.getId());
            page.navigate(ConfigProvider.getBaseUrl() + "/");
            AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
            if (sidebar.isWorkspaceSelectorVisible()) sidebar.selectWorkspaceByName(battalion.getName());
            assertThat(sidebar.isNavItemVisible("Видати/Отримати")).isTrue();
            sidebar.openGroup("Видати/Отримати");
            new RelocationPage(page).waitForLoaded();
        });
        try {
            uiTab(checks, id, "В дорозі", activeMarkers);
            if (!childAllowed) checks.assertThat(new RelocationPage(page).isRowWithTextVisible(child.getDescription()))
                    .as("Child relocation outside LOCATION must be absent").isFalse();
            checks.assertThat(new RelocationPage(page).isRowWithTextVisible(id + "-foreign")).isFalse();
            uiTab(checks, id, "Отримано", List.of(received.getDescription()));
            uiTab(checks, id, "Видано", List.of(sent.getDescription()));
            checks.assertThat(errors).as("Opening and switching journal must not send forbidden or failed requests").isEmpty();
            checks.assertThat(network.stream().filter(s -> s.contains("/relocations?") || s.contains("/relocations/totals?")).count())
                    .as("Journal data and totals were requested").isGreaterThanOrEqualTo(6);
        } finally {
            Allure.addAttachment(id + " — HTTP status and URL", "text/plain", String.join("\n", network));
            checks.assertThat(stocks()).as("Read-only journal preserves all scenario stock").isEqualTo(before);
        }
        checks.assertAll();
    }

    private void apiTab(SoftAssertions checks, List<Long> allowed, String tab, List<Long> expected) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("states", tab.equals("В дорозі") ? List.of("CREATED", "CANCELLED") : List.of("FINISHED", "AUTO_FINISHED", "RETURNED"));
        if (!tab.equals("Отримано")) query.put("senderIds", allowed);
        if (!tab.equals("Видано")) query.put("receiverIds", allowed);
        query.put("size", 100);
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, ACTOR, query);
        Allure.addAttachment("API proof — " + tab + " — " + allowed, "text/plain",
                "query=" + query + "\nHTTP " + response.statusCode() + "\n" + response.asString());
        checks.assertThat(response.statusCode()).as("API %s", tab).isEqualTo(200);
        if (response.statusCode() == 200) checks.assertThat(response.as(PagedRelocationResponse.class).getContent())
                .extracting(RelocationResponse::getId).as("Exact API IDs %s", tab).containsExactlyInAnyOrderElementsOf(expected);
        var totals = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_TOTALS, ACTOR, query);
        Allure.addAttachment("API proof totals — " + tab + " — " + allowed, "text/plain",
                "query=" + query + "\nHTTP " + totals.statusCode() + "\n" + totals.asString());
        checks.assertThat(totals.statusCode()).as("API totals %s", tab).isEqualTo(200);
        if (totals.statusCode() == 200) {
            List<Number> amounts = totals.jsonPath().getList("units.amount");
            checks.assertThat(amounts.stream().mapToDouble(Number::doubleValue).sum())
                    .as("Exact totals amount %s", tab).isEqualTo((double) expected.size());
            checks.assertThat(totals.jsonPath().getInt("equipmentCount")).isZero();
        }
    }

    private void uiTab(SoftAssertions checks, String id, String tab, List<String> markers) {
        Allure.step("UI tab " + tab, () -> {
            page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(tab)).click();
            RelocationPage journal = new RelocationPage(page).waitForJournalDataSettled();
            checks.check(() -> page.waitForCondition(() -> journal.isJournalLoadErrorVisible() || markers.stream().allMatch(m -> page.getByText(m, new Page.GetByTextOptions().setExact(true)).count() > 0),
                    new Page.WaitForConditionOptions().setTimeout(15000)));
            attachScreenshot(id + " — " + tab);
            checks.assertThat(journal.isJournalLoadErrorVisible()).as("Journal loads: %s", tab).isFalse();
            checks.assertThat(journal.getDisplayedRowCount()).as("Exact UI row count %s", tab).isEqualTo(markers.size());
            for (String marker : markers) checks.assertThat(journal.isRowWithTextVisible(marker))
                    .as("UI control %s in %s", marker, tab).isTrue();
        });
    }

    private Map<Long, Double> stocks() {
        Map<Long, Double> result = new LinkedHashMap<>();
        for (StorageResponse location : owned) result.put(location.getId(), inventory.getResourceStock(location.getId(), resource.getId(), UserRole.ADMIN));
        return result;
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupScenario() {
        apiExecutor.restoreDefaultSessionForRole(ACTOR);
        SoftAssertions cleanup = new SoftAssertions();
        for (RelocationResponse move : new ArrayList<>(moves).reversed()) attempt(cleanup, () -> {
            // Internal history cannot be deleted: only AUTO_FINISHED relocations support DELETE.
            // Settle open shipments, then zero the isolated stock and archive its locations.
            if (move.getState() == RelocationState.CREATED) {
                RelocationResponse finished = relocations.resolve(UserRole.ADMIN, move.getId(), move.getRecipient().getId(),
                        RelocationState.FINISHED, move.getDescription());
                assertThat(finished.getState()).isEqualTo(RelocationState.FINISHED);
            }
            moves.remove(move);
        });
        if (actor != null) attempt(cleanup, () -> {
            users.deactivateUser(UserRole.ADMIN, actor.userId());
            assertThat(users.getUser(UserRole.ADMIN, actor.userId()).isEnabled()).isFalse();
            assertThat(access.grants(actor.userId(), false)).isEmpty();
            Allure.addAttachment("cleanup proof — actor " + actor.userId(), "text/plain", "GET enabled=false; active grants=[]");
            actor = null;
        });
        for (StorageResponse location : new ArrayList<>(owned).reversed()) attempt(cleanup, () -> {
            if (resource != null) inventory.removeResourceFromStorage(location.getId(), resource.getId(), UserRole.ADMIN);
            assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
            Allure.addAttachment("cleanup proof — location " + location.getId(), "text/plain",
                    "GET active=false; resource stock=" + (resource == null ? "n/a"
                            : inventory.getResourceStock(location.getId(), resource.getId(), UserRole.ADMIN)));
            if (resource != null) assertThat(inventory.getResourceStock(location.getId(), resource.getId(), UserRole.ADMIN)).isZero();
            storages.untrackForCleanup(location.getId());
            owned.remove(location);
        });
        if (resource != null) attempt(cleanup, () -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
            Allure.addAttachment("cleanup proof — resource " + resource.getId(), "text/plain", "GET active=false");
            resource = null;
        });
        cleanup.assertAll();
    }

    private void attempt(SoftAssertions cleanup, Runnable action) {
        try { action.run(); }
        catch (RuntimeException | AssertionError error) {
            cleanup.assertThat(error).as("Cleanup action must succeed; other owned artifacts are still attempted").isNull();
        }
    }

    @AfterClass(alwaysRun = true)
    public void retryCleanup() { cleanupScenario(); }
}
