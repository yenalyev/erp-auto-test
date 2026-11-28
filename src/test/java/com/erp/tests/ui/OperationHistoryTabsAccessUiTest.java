package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.AccessFixture;
import com.erp.fixtures.OperationHistoryTabsAccessFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.StorageResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.OperationHistoryTabsPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Page;
import io.qameta.allure.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.math.BigDecimal;
import java.util.zip.ZipFile;
import com.erp.utils.helpers.XlsxWorkbookReader;
import com.erp.utils.helpers.UiDownloadAssertions;
import java.util.*;
import java.util.function.Consumer;

import static com.erp.pages.OperationHistoryTabsPage.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Operation History")
@Feature("History tabs — real permissions and workspace scope")
@Severity(SeverityLevel.BLOCKER)
public class OperationHistoryTabsAccessUiTest extends BaseUITest {
    private static final UserRole SLOT = UserRole.DYNAMIC_GLOBAL_ACTOR;
    private static final List<String> RESOURCE_KEYS = List.of("location.read", "inventory.history.read", "relocation.read", "resource.read");
    private static final List<String> EQUIPMENT_KEYS = List.of("location.read", "equipment.read");
    private OperationHistoryTabsAccessFixture data;
    private OperationHistoryTabsAccessFixture locationIsolationData;
    private UserFixture users;
    private AccessFixture access;
    private final List<UserFixture.BusinessActor> actors = new ArrayList<>();

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        users = new UserFixture(testContext, apiExecutor);
        access = new AccessFixture(testContext, apiExecutor);
        data = new OperationHistoryTabsAccessFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void restoreActorSlot() { apiExecutor.restoreDefaultSessionForRole(SLOT); }

    @AfterClass(alwaysRun = true)
    public void cleanupAccessData() {
        List<String> errors = new ArrayList<>();
        for (var actor : actors) {
            try {
                users.deactivateUser(UserRole.ADMIN, actor.userId());
                org.assertj.core.api.Assertions.assertThat(users.getUser(UserRole.ADMIN, actor.userId()).isEnabled()).isFalse();
                org.assertj.core.api.Assertions.assertThat(access.grants(actor.userId(), false)).isEmpty();
            } catch (RuntimeException | AssertionError e) { errors.add("user " + actor.userId() + ": " + e); }
        }
        try { if (users != null) users.deactivateTrackedUsers(); }
        catch (RuntimeException e) { errors.add(e.toString()); }
        try { if (data != null) data.cleanup(); }
        catch (RuntimeException | AssertionError e) { errors.add(e.toString()); }
        try { if (locationIsolationData != null) locationIsolationData.cleanup(); }
        catch (RuntimeException | AssertionError e) { errors.add(e.toString()); }
        org.assertj.core.api.Assertions.assertThat(errors).as("Users, grants and data cleanup").isEmpty();
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-009")
    @Description("Real actor: inventory.history.read on A, no equipment.read. UI hides equipment; direct equipment GET is 403. Resource GET is 200 on A and 403 on C or mixed A+C.")
    public void resourceReaderCannotAccessEquipmentOrForeignResources() {
        var actor = actor(RESOURCE_KEYS, 0);
        bind(actor);
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "equipment.read", id(0))).isFalse();
        try (Network network = new Network()) {
            var history = start(actor, id(0));
            assertResources(history, Set.of(0));
            assertThat(history.tab(EQUIPMENT)).hasCount(0);
            assertThat(history.equipmentTable()).hasCount(0);
            directResources(Set.of(0), 200, Set.of(0));
            directResources(Set.of(2), 403, Set.of());
            directResources(Set.of(0, 2), 403, Set.of());
            directEquipment(id(0), 403, Set.of());
            network.assertNoSuccessfulEquipment();
            history.attachScreenshot("TC-HIST-TABS-UI-009 — resource reader, no equipment");
        }
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-010")
    @Description("Equipment-only actor A: equipment API 200, resource API 403, /history route 403. Grant inventory.history.read on A and reload: equipment tab becomes available with A only. Forced equipment C never exposes A or C.")
    public void equipmentReaderNeedsHistoryRoutePermission() {
        var actor = actor(EQUIPMENT_KEYS, 0);
        bind(actor);
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "inventory.history.read", id(0))).isFalse();
        var history = start(actor.username(), actor.password(), id(0), true);
        assertNoMarkers(history, Set.of());
        assertThat(history.tab(EQUIPMENT)).hasCount(0);
        directEquipment(id(0), 200, Set.of(0));
        directEquipment(id(2), 200, Set.of());
        directResources(Set.of(0), 403, Set.of());
        access.ensureGrants(actor.userId(), List.of(), List.of("inventory.history.read"), GrantScopeKind.LOCATION, id(0));
        page.reload();
        history.select(EQUIPMENT);
        assertEquipment(history, Set.of(0));
        history.attachScreenshot("TC-HIST-TABS-UI-010 — history route granted, scoped equipment visible");
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-011")
    @Description("Authenticated location reader without history/equipment permissions opens direct /history: no protected markers in visible panel or successful API payload; both direct APIs return 403.")
    public void directHistoryLinkDoesNotBypassMissingPermissions() {
        var actor = actor(List.of("location.read"), 0);
        bind(actor);
        try (Network network = new Network()) {
            var history = start(actor.username(), actor.password(), id(0), true);
            assertNoMarkers(history, Set.of());
            assertThat(history.equipmentTable()).hasCount(0);
            assertThat(history.resourceTable()).hasCount(0);
            assertThat(history.tab(EQUIPMENT)).hasCount(0);
            directResources(Set.of(0), 403, Set.of());
            directEquipment(id(0), 403, Set.of());
            network.assertNoProtectedSuccess();
            history.attachScreenshot("TC-HIST-TABS-UI-011 — direct URL without read grants");
        }
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-012")
    @Description("ADMIN changes real sidebar A→B→all→A while Resources is active. Query storageIds, response rows, visible rows and summary markers must follow each scope with no stale A/B data.")
    public void adminResourceHistoryFollowsLiveWorkspaceChanges() {
        try (Network network = new Network()) {
            var history = startAdmin(id(0));
            assertResources(history, Set.of(0));
            assertResourceScope(network.latest("resources"), Set.of(0), false);
            switchWorkspace(history, network, "resources", 1);
            assertResources(history, Set.of(1));
            switchWorkspace(history, network, "resources", null);
            assertResources(history, Set.of(0, 1, 2));
            switchWorkspace(history, network, "resources", 0);
            assertResources(history, Set.of(0));
            history.attachScreenshot("TC-HIST-TABS-UI-012 — admin resources A→B→all→A");
        }
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-013")
    @Description("ADMIN changes sidebar A→B→all→A in Equipment. parentStorageId, response, rows and cards follow workspace; resource table stays hidden.")
    public void adminEquipmentHistoryFollowsLiveWorkspaceChanges() {
        try (Network network = new Network()) {
            var history = startAdmin(id(0)).select(EQUIPMENT);
            assertEquipment(history, Set.of(0));
            assertEquipmentScope(network.latest("equipment"), 0);
            switchWorkspace(history, network, "equipment", 1);
            assertEquipment(history, Set.of(1));
            switchWorkspace(history, network, "equipment", null);
            assertEquipment(history, Set.of(0, 1, 2));
            switchWorkspace(history, network, "equipment", 0);
            assertEquipment(history, Set.of(0));
            history.attachScreenshot("TC-HIST-TABS-UI-013 — admin equipment A→B→all→A");
        }
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-014")
    @Description("Restricted real location head A+B: both tabs on A→B→all→A, positive A/B rows and negative C in UI/payload. C absent from selector; explicit C resource query is 403, equipment query has no rows.")
    public void multiLocationOwnerCannotLeakForeignHistoryThroughAllLocations() {
        var restricted = users.createMultiLocationOwner(getPlaywrightSessionProvider(), data.locations.subList(0, 2));
        var actor = new UserFixture.BusinessActor(restricted.userId(), restricted.username(), restricted.password(), null, List.of(id(0), id(1)));
        actors.add(actor);
        bind(actor);
        org.assertj.core.api.Assertions.assertThat(users.getMe(SLOT).getAllowedStorageIds()).contains(id(0), id(1)).doesNotContain(id(2));
        try (Network network = new Network()) {
            var history = start(actor, id(0));
            verifyBoth(history, Set.of(0));
            new AppSidebarPage(page).selectWorkspaceByName(data.locations.get(1).getName());
            verifyBoth(history, Set.of(1));
            new AppSidebarPage(page).selectAllLocations();
            verifyBoth(history, Set.of(0, 1));
            assertResourceScope(network.latest("resources"), Set.of(0, 1), false);
            assertPayload(network.latest("resources").body, "resources", Set.of(0, 1));
            assertPayload(network.latest("equipment").body, "equipment", Set.of(0, 1));
            org.assertj.core.api.Assertions.assertThat(new AppSidebarPage(page).isWorkspaceOptionVisible(data.locations.get(2).getName())).isFalse();
            directResources(Set.of(2), 403, Set.of());
            directResources(Set.of(0, 2), 403, Set.of());
            directEquipment(id(2), 200, Set.of());
            directEquipment(null, 200, Set.of(0, 1));
            new AppSidebarPage(page).selectWorkspaceByName(data.locations.getFirst().getName());
            verifyBoth(history, Set.of(0));
            history.attachScreenshot("TC-HIST-TABS-UI-014 — owner allowed A+B, forbidden C");
        }
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-015")
    @Description("Granular grants: resources on A+B, equipment only A. Switch active Equipment A→B: A data must disappear. All locations exposes resources A+B but equipment only A; direct B equipment has no rows.")
    public void mixedLocationPermissionsDoNotKeepEquipmentFromPreviousWorkspace() {
        var actor = actor(RESOURCE_KEYS, 0, 1);
        access.ensureGrants(actor.userId(), List.of(), List.of("equipment.read"), GrantScopeKind.LOCATION, id(0));
        bind(actor);
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "equipment.read", id(1))).isFalse();
        var history = start(actor, id(0)).select(EQUIPMENT);
        assertEquipment(history, Set.of(0));
        new AppSidebarPage(page).selectWorkspaceByName(data.locations.get(1).getName());
        // The tab can remain visible when the actor has equipment access elsewhere; payload and data must be scoped.
        if (history.tab(EQUIPMENT).count() > 0) {
            history.select(EQUIPMENT);
            assertNoMarkers(history, Set.of());
        }
        history.select(RESOURCES);
        assertResources(history, Set.of(1));
        directEquipment(id(1), 200, Set.of());
        new AppSidebarPage(page).selectAllLocations();
        assertResources(history, Set.of(0, 1));
        history.select(EQUIPMENT);
        assertEquipment(history, Set.of(0));
        directEquipment(null, 200, Set.of(0));
        history.attachScreenshot("TC-HIST-TABS-UI-015 — equipment on A only, resources A+B");
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-016")
    @Description("Select B through sidebar, switch both tabs, reload /history: workspace remains B and both positive B / negative A+C controls remain correct. No addInitScript can reset the real switch.")
    public void workspaceSelectionSurvivesTabChangesAndReload() {
        var history = startAdmin(id(0));
        new AppSidebarPage(page).selectWorkspaceByName(data.locations.get(1).getName());
        verifyBoth(history, Set.of(1));
        page.reload();
        var sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        String expectedWorkspace = data.locations.get(1).getName();
        page.waitForCondition(() -> expectedWorkspace.equals(sidebar.getSelectedLocationName()));
        verifyBoth(history, Set.of(1));
        history.attachScreenshot("TC-HIST-TABS-UI-016 — workspace B survives reload");
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-017")
    @Description("Revoke isolated actor equipment.read while Equipment is active. Same-session API becomes 403; reload refreshes real /me, hides equipment tab/data, preserves permitted resources.")
    public void revokedEquipmentGrantDoesNotSurviveSessionRefresh() {
        var keys = new ArrayList<>(RESOURCE_KEYS); keys.add("equipment.read");
        var actor = actor(keys, 0);
        bind(actor);
        var history = start(actor, id(0)).select(EQUIPMENT);
        assertEquipment(history, Set.of(0));
        var grant = access.grants(actor.userId(), false).stream()
                .filter(g -> "equipment.read".equals(g.getPermissionKey())).findFirst().orElseThrow();
        access.revoke(grant.getId(), "History tabs permission revocation regression");
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "equipment.read", id(0))).isFalse();
        directEquipment(id(0), 403, Set.of());
        page.reload();
        assertThat(history.tab(EQUIPMENT)).hasCount(0);
        assertThat(history.equipmentTable()).hasCount(0);
        history.select(RESOURCES);
        assertResources(history, Set.of(0));
        history.attachScreenshot("TC-HIST-TABS-UI-017 — revoked equipment, resources retained");
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-018")
    @Description("A non-admin actor with explicit ALL read grants sees A/B/C in both tabs and API. Proves ALL access without relying on ADMIN bypass.")
    public void globalReadGrantsWorkWithoutAdministratorRole() {
        var keys = new ArrayList<>(RESOURCE_KEYS); keys.add("equipment.read");
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), keys);
        actors.add(actor); bind(actor);
        var me = users.getMe(SLOT);
        org.assertj.core.api.Assertions.assertThat(me.getIsAdmin()).isFalse();
        org.assertj.core.api.Assertions.assertThat(me.getAllowedStorageIds()).contains(id(0), id(1), id(2));
        directResources(Set.of(0, 1, 2), 200, Set.of(0, 1, 2));
        try (Network network = new Network()) {
            var history = start(actor, id(0));
            assertResources(history, Set.of(0));
            assertResourceScope(network.latest("resources"), Set.of(0), false);
            switchWorkspace(history, network, "resources", null);
            verifyBoth(history, Set.of(0, 1, 2));
            directEquipment(null, 200, Set.of(0, 1, 2));
            history.attachScreenshot("TC-HIST-TABS-UI-018 — ALL grants without admin");
        }
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-019")
    @Description("SUBTREE on isolated parent P permits child A/B in both histories, but not external C. Real parent→A→all changes and direct API verify scope inheritance.")
    public void subtreeGrantsIncludeChildrenButExcludeForeignLocation() {
        var keys = new ArrayList<>(RESOURCE_KEYS); keys.add("equipment.read");
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        actors.add(actor);
        access.ensureGrants(actor.userId(), List.of(), keys, GrantScopeKind.SUBTREE, data.parent.getId());
        bind(actor);
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "inventory.history.read", id(0))).isTrue();
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "equipment.read", id(1))).isTrue();
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "inventory.history.read", id(2))).isFalse();
        var history = start(actor, data.parent.getId());
        verifyBoth(history, Set.of(0, 1));
        directResourceIds(List.of(data.parent.getId()), 200, Set.of(0, 1));
        directEquipment(data.parent.getId(), 200, Set.of(0, 1));
        new AppSidebarPage(page).selectWorkspaceByName(data.locations.getFirst().getName());
        verifyBoth(history, Set.of(0));
        new AppSidebarPage(page).selectAllLocations();
        verifyBoth(history, Set.of(0, 1));
        directResources(Set.of(2), 403, Set.of());
        directEquipment(id(2), 200, Set.of());
        history.attachScreenshot("TC-HIST-TABS-UI-019 — SUBTREE includes A+B, excludes C");
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-020")
    @Description("Відомий дефект dev: LOCATION-грант лише на P розкриває ресурсну історію дочірніх A/B у payload, картках і таблиці, хоча effective permissions на дітей false та прямий resource-запит A дає 403. Очікується ізоляція P без дітей, як для equipment history. Тест залишається FAIL до виправлення продукту.")
    public void parentLocationGrantDoesNotLeakUngrantedChildren() {
        // Other methods add parent/grandchild receipts to the class fixture. Keep this P truly empty.
        locationIsolationData = new OperationHistoryTabsAccessFixture(testContext, apiExecutor);
        var scenario = locationIsolationData;
        Allure.step("Create independent P/A/B and foreign C; P initially has no own operations", scenario::prepare);
        var keys = new ArrayList<>(RESOURCE_KEYS); keys.add("equipment.read");
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        actors.add(actor);
        access.ensureGrants(actor.userId(), List.of(), keys, GrantScopeKind.LOCATION, scenario.parent.getId());
        Allure.step("Verify exactly five direct LOCATION P grants, without roles or inherited access", () -> {
            var grants = access.grants(actor.userId(), false);
            org.assertj.core.api.Assertions.assertThat(grants).hasSize(keys.size()).allSatisfy(grant -> {
                org.assertj.core.api.Assertions.assertThat(grant.getRole()).isNull();
                org.assertj.core.api.Assertions.assertThat(grant.getScopeKind()).isEqualTo(GrantScopeKind.LOCATION);
                org.assertj.core.api.Assertions.assertThat(grant.getStorage().getId()).isEqualTo(scenario.parent.getId());
            });
            org.assertj.core.api.Assertions.assertThat(grants.stream().map(g -> g.getPermissionKey()).toList())
                    .containsExactlyInAnyOrderElementsOf(keys);
            for (String key : keys) {
                org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), key, scenario.parent.getId()))
                        .as("%s on P", key).isTrue();
                for (var location : scenario.locations)
                    org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), key, location.getId()))
                            .as("%s on ungranted %s", key, location.getId()).isFalse();
            }
            Allure.addAttachment("LOCATION effective scope", "Five direct LOCATION grants on P=" + scenario.parent.getId()
                    + "; all five permissions true on P, false on A/B/C="
                    + scenario.locations.stream().map(StorageResponse::getId).toList());
        });
        var baseline = resourceHistoryAt(UserRole.ADMIN, List.of(scenario.parent.getId()));
        org.assertj.core.api.Assertions.assertThat(baseline.jsonPath().getList("operationHistoryList"))
                .as("ADMIN positive control: two real child receipts, no foreign C").hasSize(2);
        org.assertj.core.api.Assertions.assertThat(baseline.jsonPath().getList("totalAddedResources.amount", Double.class))
                .containsExactlyInAnyOrder(3.0, 3.0);
        for (int i : List.of(0, 1)) org.assertj.core.api.Assertions.assertThat(baseline.asString())
                .contains(scenario.resourceItems.get(i).getName());
        org.assertj.core.api.Assertions.assertThat(baseline.asString()).doesNotContain(scenario.resourceItems.get(2).getName());
        bind(actor);
        org.assertj.core.api.SoftAssertions soft = new org.assertj.core.api.SoftAssertions();
        OperationHistoryTabsPage history;
        try (Network network = new Network()) {
            history = start(actor, scenario.parent.getId()).select(RESOURCES);
            Reply resources = network.latest("resources");
            page.waitForCondition(() -> history.visibleCardTitles().count() > 0);
            org.assertj.core.api.Assertions.assertThat(params(resources.url).get("storageIds"))
                    .as("Real UI requests only P").containsExactly(String.valueOf(scenario.parent.getId()));
            Allure.addAttachment("LOCATION parent resource payload", "application/json", resources.body, ".json");
            var parent = resourceHistoryAt(SLOT, List.of(scenario.parent.getId()));
            org.assertj.core.api.Assertions.assertThat(parent.statusCode()).isEqualTo(200);
            soft.assertThat(parent.jsonPath().getList("operationHistoryList")).as("Empty P: API operations").isEmpty();
            soft.assertThat(parent.jsonPath().getList("totalAddedResources")).as("Empty P: API received totals").isEmpty();
            soft.assertThat(new io.restassured.path.json.JsonPath(resources.body).getList("operationHistoryList"))
                    .as("Empty P: actual UI response operations").isEmpty();
            soft.assertThat(history.summaryCard("Отримано").locator("li").count()).as("Empty P: received card entries").isZero();
            soft.assertThat(history.summaryCard("Отримано").innerText()).as("Empty P: received card empty state").contains("Немає операцій");
            history.attachScreenshot("TC-HIST-TABS-UI-020 — LOCATION parent, resources must exclude children");
            for (int i : List.of(0, 1, 2)) {
                String marker = scenario.resourceItems.get(i).getName();
                soft.assertThat(resources.body).as("LOCATION parent must not expose child resource %s", i).doesNotContain(marker);
                soft.assertThat(history.resourceRow(marker).count()).as("UI child resource %s", i).isZero();
                soft.assertThat(history.summaryCard("Отримано").innerText()).as("Received card child %s", i).doesNotContain(marker);
            }
            Allure.step("Direct A/B and mixed P+A remain forbidden in the same session", () -> {
                for (var ids : List.of(List.of(scenario.locations.get(0).getId()), List.of(scenario.locations.get(1).getId()),
                        List.of(scenario.parent.getId(), scenario.locations.get(0).getId())))
                    soft.assertThat(resourceHistoryAt(SLOT, ids).statusCode()).as("Forbidden resource query %s", ids).isEqualTo(403);
            });
            history.select(EQUIPMENT);
            soft.assertThat(new io.restassured.path.json.JsonPath(network.latest("equipment").body).getList("$"))
                    .as("Equipment P control is empty").isEmpty();
        }
        // Release the response-body listener before navigating away from the current document.
        // Chromium can discard queued response bodies during reload.
        Allure.step("Own P receipt must survive filtering while A/B/C remain excluded", () -> {
            var own = scenario.prepareParentResource();
            var response = resourceHistoryAt(SLOT, List.of(scenario.parent.getId()));
            soft.assertThat(response.statusCode()).as("Own P API status").isEqualTo(200);
            soft.assertThat(response.jsonPath().getList("operationHistoryList.resource.id", Long.class))
                    .as("Own P API operation resource IDs").containsExactly(own.getId());
            soft.assertThat(response.jsonPath().getList("totalAddedResources.resource.id", Long.class))
                    .as("Own P API received resource IDs").containsExactly(own.getId());
            soft.assertThat(response.jsonPath().getList("totalAddedResources.amount", Double.class))
                    .as("Own P API received amounts").containsExactly(7.0);
            history.open().select(RESOURCES);
            assertThat(history.resourceRow(own.getName())).hasCount(1);
            assertThat(history.summaryCard("Отримано")).containsText(own.getName());
            soft.assertThat(history.summaryCard("Отримано").locator("li").count()).as("Own P: one received card entry").isEqualTo(1);
            soft.assertThat(history.summaryCard("Отримано").locator("li").innerText())
                    .as("Own P: received card shows seven units").containsPattern("\\b7\\b");
            for (var resource : scenario.resourceItems) {
                soft.assertThat(history.resourceRow(resource.getName()).count()).as("Own P: exclude child row").isZero();
                soft.assertThat(history.summaryCard("Отримано").innerText()).as("Own P: exclude child summary").doesNotContain(resource.getName());
            }
            Allure.addAttachment("LOCATION P own receipt visible rows and card", history.resourceRows() + "\n" + history.summaryCard("Отримано").innerText());
            history.attachScreenshot("TC-HIST-TABS-UI-020 — own P=7, no child totals");
        });
        soft.assertAll();
    }

    @Step("Resource history role={role}, storageIds={ids}, from=today, to=tomorrow")
    private io.restassured.response.Response resourceHistoryAt(UserRole role, List<Long> ids) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_OPERATION_HISTORY_GET, role,
                Map.of("storageIds", ids.stream().map(String::valueOf).collect(java.util.stream.Collectors.joining(",")),
                        "from", LocalDate.now().toString(), "to", LocalDate.now().plusDays(1).toString()));
        Allure.addAttachment("Resource history " + role + " " + ids + " HTTP " + response.statusCode(),
                "application/json", response.asString(), ".json");
        return response;
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-021")
    @Description("Реальний Excel-експорт: GET storage=P&start=today&end=tomorrow, як operationHistoryApi.exportData. LOCATION лише P має зберегти власний рядок P=7 і виключити A/B/C з усіх листів та XML XLSX. Прямі A та P+A дають 403. Кнопка UI перевіряється за фактичним Download і параметрами. Після зміни гранту на SUBTREE явний export storage=A&storage=B містить обидва дочірні рядки, але не P/C. Без mocks.")
    public void parentLocationExcelExportDoesNotLeakUngrantedChildren() throws Exception {
        var parentResource = data.prepareParentResource();
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        actors.add(actor);
        access.ensureGrants(actor.userId(), List.of(), RESOURCE_KEYS, GrantScopeKind.LOCATION, data.parent.getId());
        bind(actor);
        org.assertj.core.api.Assertions.assertThat(users.getMe(SLOT).getIsAdmin()).isFalse();
        for (int i : List.of(0, 1, 2))
            org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "inventory.history.read", id(i)))
                    .as("LOCATION P must not grant child %s", i).isFalse();
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "inventory.history.read", data.parent.getId())).isTrue();

        var deniedChild = exportHistory(List.of(id(0)), 403);
        var deniedMixed = exportHistory(List.of(data.parent.getId(), id(0)), 403);
        Allure.addAttachment("Child export denied", deniedChild.asString());
        Allure.addAttachment("Mixed parent + child export denied", deniedMixed.asString());
        byte[] apiBytes = exportHistory(List.of(data.parent.getId()), 200).asByteArray();
        var apiSheets = saveAndReadExport(apiBytes, "location-parent-api.xlsx");
        assertExportRow(apiSheets, parentResource.getName(), data.parent.getName(), 7);

        var history = start(actor, data.parent.getId()).select(RESOURCES);
        byte[] uiBytes = downloadParentHistoryExport();
        var uiSheets = saveAndReadExport(uiBytes, "location-parent-ui.xlsx");
        assertExportRow(uiSheets, parentResource.getName(), data.parent.getName(), 7);
        history.attachScreenshot("TC-HIST-TABS-UI-021 — LOCATION parent export downloaded");

        var soft = new org.assertj.core.api.SoftAssertions();
        assertNoChildExportData(soft, apiBytes, apiSheets, "API LOCATION export");
        assertNoChildExportData(soft, uiBytes, uiSheets, "UI LOCATION export");

        // Positive child controls prove that missing markers cannot pass because XLSX parsing/export is empty.
        access.replaceGrants(actor.userId(), List.of(), RESOURCE_KEYS, GrantScopeKind.SUBTREE, data.parent.getId());
        for (int i : List.of(0, 1))
            org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "inventory.history.read", id(i))).isTrue();
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "inventory.history.read", id(2))).isFalse();
        byte[] subtreeBytes = exportHistory(List.of(id(0), id(1)), 200).asByteArray();
        var subtreeSheets = saveAndReadExport(subtreeBytes, "subtree-children-api.xlsx");
        assertExportRow(subtreeSheets, data.resourceItems.get(0).getName(), data.locations.get(0).getName(), 3);
        assertExportRow(subtreeSheets, data.resourceItems.get(1).getName(), data.locations.get(1).getName(), 3);
        org.assertj.core.api.Assertions.assertThat(exportRows(subtreeSheets)).hasSize(2);
        org.assertj.core.api.Assertions.assertThat(subtreeSheets.toString()).doesNotContain(parentResource.getName(), data.resourceItems.get(2).getName());
        soft.assertAll();
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-022")
    @Description("Відомий дефект dev: SUBTREE P показує в JSON/таблиці P=7, A/B=3+3, онука D=11 (4 операції/24), але Excel storage=P через API та UI містить лише P=7 (1 операція). Очікується однаковий snapshot ресурс/локація/вид/кількість/коментар. Явний P+A+B+D є позитивним контролем і містить усі 4 записи; він не замінює головний запит батька. Стороння C виключена. Без mocks; FAIL до виправлення продукту.")
    public void parentSubtreeExcelExportMatchesHistoryIncludingDescendants() throws Exception {
        var parentResource = data.prepareParentResource();
        var grandchildResource = data.prepareGrandchildResource();
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        actors.add(actor);
        access.ensureGrants(actor.userId(), List.of(), RESOURCE_KEYS, GrantScopeKind.SUBTREE, data.parent.getId());
        bind(actor);
        org.assertj.core.api.Assertions.assertThat(users.getMe(SLOT).getIsAdmin()).isFalse();
        var allowed = List.of(data.parent, data.locations.get(0), data.locations.get(1), data.grandchild);
        Allure.step("SUBTREE P grants every required permission on P/A/B/D and excludes C", () -> {
            for (String permission : RESOURCE_KEYS) {
                for (var location : allowed)
                    org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), permission, location.getId()))
                            .as("%s on allowed location %s", permission, location.getId()).isTrue();
                org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), permission, id(2)))
                        .as("%s on foreign C", permission).isFalse();
            }
        });

        Map<String, List<String>> expected = new LinkedHashMap<>();
        expected.put(parentResource.getName(), List.of(data.parent.getName(), "Отримано", "7", "erp-auto-test external receive"));
        expected.put(data.resourceItems.get(0).getName(), List.of(data.locations.get(0).getName(), "Отримано", "3", "erp-auto-test external receive"));
        expected.put(data.resourceItems.get(1).getName(), List.of(data.locations.get(1).getName(), "Отримано", "3", "erp-auto-test external receive"));
        expected.put(grandchildResource.getName(), List.of(data.grandchild.getName(), "Отримано", "11", "erp-auto-test external receive"));

        try (Network network = new Network()) {
            var history = start(actor, data.parent.getId()).select(RESOURCES);
            Reply reply = network.latest("resources");
            org.assertj.core.api.Assertions.assertThat(params(reply.url).get("storageIds")).containsExactly(String.valueOf(data.parent.getId()));
            var api = new com.fasterxml.jackson.databind.ObjectMapper().readTree(reply.body);
            var apiSnapshot = new LinkedHashMap<String, List<String>>();
            for (var row : api.path("operationHistoryList")) {
                org.assertj.core.api.Assertions.assertThat(row.path("resourceOperationType").asText()).isEqualTo("ADDED");
                apiSnapshot.put(row.path("resource").path("name").asText(), List.of(row.path("toUnit").path("name").asText(),
                        "Отримано", row.path("amount").decimalValue().stripTrailingZeros().toPlainString(), row.path("comment").asText()));
            }
            org.assertj.core.api.Assertions.assertThat(api.path("operationHistoryList").size()).isEqualTo(4);
            org.assertj.core.api.Assertions.assertThat(apiSnapshot).isEqualTo(expected);
            for (var entry : expected.entrySet()) {
                var row = history.resourceRow(entry.getKey());
                assertThat(row).hasCount(1);
                assertThat(row.locator("td").nth(1)).containsText(entry.getValue().get(0));
                assertThat(row.locator("td").nth(2)).hasText(entry.getValue().get(1));
                String quantity = row.locator("td").nth(3).innerText().strip().split("\\s+")[0].replace(',', '.');
                org.assertj.core.api.Assertions.assertThat(new BigDecimal(quantity)).isEqualByComparingTo(new BigDecimal(entry.getValue().get(2)));
                assertThat(row.locator("td").nth(4)).hasText(entry.getValue().get(3));
            }
            assertThat(history.resourceRow(data.resourceItems.get(2).getName())).hasCount(0);
            history.attachScreenshot("TC-HIST-TABS-UI-022 — SUBTREE parent table includes P+A+B+D");
            Allure.addAttachment("SUBTREE parent history JSON", "application/json", reply.body, ".json");
            Allure.addAttachment("SUBTREE expected history snapshot", "application/json", new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(expected), ".json");

            var explicitSheets = saveAndReadExport(exportHistory(allowed.stream().map(StorageResponse::getId).toList(), 200).asByteArray(),
                    "subtree-explicit-descendants-control.xlsx");
            org.assertj.core.api.Assertions.assertThat(exportSnapshot(explicitSheets)).isEqualTo(expected);
            org.assertj.core.api.Assertions.assertThat(exportRows(explicitSheets)).hasSize(4);
            org.assertj.core.api.Assertions.assertThat(explicitSheets.toString()).doesNotContain(data.resourceItems.get(2).getName(), data.locations.get(2).getName());

            var apiSheets = saveAndReadExport(exportHistory(List.of(data.parent.getId()), 200).asByteArray(), "subtree-parent-api.xlsx");
            var uiSheets = saveAndReadExport(downloadParentHistoryExport(), "subtree-parent-ui.xlsx");
            history.attachScreenshot("TC-HIST-TABS-UI-022 — SUBTREE parent Excel downloaded");
            Allure.addAttachment("SUBTREE resource export comparison", "application/json",
                    new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(Map.of(
                            "expected", expected, "history", apiSnapshot,
                            "explicitDescendants", exportSnapshot(explicitSheets),
                            "parentApi", exportSnapshot(apiSheets), "parentUi", exportSnapshot(uiSheets))), ".json");
            var soft = new org.assertj.core.api.SoftAssertions();
            soft.assertThat(exportSnapshot(apiSheets)).as("SUBTREE parent API XLSX must match all four history rows").isEqualTo(expected);
            soft.assertThat(exportSnapshot(uiSheets)).as("SUBTREE parent UI XLSX must match all four history rows").isEqualTo(expected);
            soft.assertThat(exportRows(apiSheets)).as("API export has no missing or duplicate operations").hasSize(4);
            soft.assertThat(exportRows(uiSheets)).as("UI export has no missing or duplicate operations").hasSize(4);
            soft.assertThat(apiSheets.toString()).as("API export excludes foreign C").doesNotContain(data.resourceItems.get(2).getName(), data.locations.get(2).getName());
            soft.assertThat(uiSheets.toString()).as("UI export excludes foreign C").doesNotContain(data.resourceItems.get(2).getName(), data.locations.get(2).getName());
            soft.assertAll();
        }
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-023")
    @Description("UI GET /equipment/history/export?parentStorageId=P&fromDate&toDate. SUBTREE: JSON, таблиця, API XLSX і UI Download містять рівно P/A/B/D без C та ресурсів. Перевіряються сім полів, відсутність дублів, окремий ресурсний експорт та збереження workspace/періоду. Без mocks.")
    public void parentSubtreeEquipmentScopeAndExportAvailability() throws Exception {
        var parentResource = data.prepareParentResource();
        data.prepareParentAndGrandchildEquipment();
        var keys = new ArrayList<>(RESOURCE_KEYS); keys.add("equipment.read");
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        actors.add(actor);
        access.ensureGrants(actor.userId(), List.of(), keys, GrantScopeKind.SUBTREE, data.parent.getId());
        bind(actor);
        org.assertj.core.api.Assertions.assertThat(users.getMe(SLOT).getIsAdmin()).isFalse();
        var allowed = List.of(data.parent, data.locations.get(0), data.locations.get(1), data.grandchild);
        for (var location : allowed) for (String key : List.of("equipment.read", "inventory.history.read"))
            org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), key, location.getId()))
                    .as("SUBTREE %s on %s", key, location.getName()).isTrue();
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "equipment.read", id(2))).isFalse();

        Map<String, String> expectedLocations = new LinkedHashMap<>();
        expectedLocations.put(data.parentEquipment.getName(), data.parent.getName());
        expectedLocations.put(data.units.get(0).getName(), data.locations.get(0).getName());
        expectedLocations.put(data.units.get(1).getName(), data.locations.get(1).getName());
        expectedLocations.put(data.grandchildEquipment.getName(), data.grandchild.getName());
        try (Network network = new Network()) {
            var history = start(actor, data.parent.getId()).select(EQUIPMENT);
            Reply reply = network.latest("equipment");
            org.assertj.core.api.Assertions.assertThat(params(reply.url).get("parentStorageId")).containsExactly(String.valueOf(data.parent.getId()));
            var json = new com.fasterxml.jackson.databind.ObjectMapper().readTree(reply.body);
            Allure.addAttachment("SUBTREE equipment history JSON", "application/json", reply.body, ".json");
            org.assertj.core.api.Assertions.assertThat(json.size()).isEqualTo(4);
            Map<String, String> actualLocations = new LinkedHashMap<>();
            for (var item : json) {
                String name = item.path("equipment").path("name").asText();
                String storage = item.path("storage").path("name").asText();
                org.assertj.core.api.Assertions.assertThat(actualLocations.put(name, storage)).as("No duplicate fixture equipment").isNull();
                org.assertj.core.api.Assertions.assertThat(item.path("operation").asText()).isEqualTo("ADDED");
                var row = history.equipmentRow(name);
                assertThat(row).hasCount(1);
                assertThat(row.locator("td").nth(1)).hasText(storage);
                assertThat(row.locator("td").nth(2)).hasText("Додано");
                var details = row.locator("td").nth(3);
                if (!item.path("message").asText().isBlank()) assertThat(details).containsText(item.path("message").asText());
                String comment = item.path("comment").asText("");
                var commentBlock = details.locator(":scope > div");
                if (comment.isBlank()) assertThat(commentBlock).hasCount(0);
                else assertThat(commentBlock).hasText(comment);
            }
            org.assertj.core.api.Assertions.assertThat(actualLocations).isEqualTo(expectedLocations);
            assertThat(history.equipmentRow(data.units.get(2).getName())).hasCount(0);
            assertThat(history.resourceTable()).hasCount(0);
            history.attachScreenshot("TC-HIST-TABS-UI-023 — SUBTREE equipment table includes P+A+B+D");
            Allure.addAttachment("SUBTREE equipment expected locations", "application/json",
                    new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(expectedLocations), ".json");

            org.assertj.core.api.Assertions.assertThat(network.exportRequests).as("Equipment tab does not invoke resource export").isEmpty();
            String periodUrl = page.url();

            history.select(RESOURCES);
            assertThat(page.getByTestId("operation-history-export")).isVisible();
            var download = downloadHistoryExport();
            var resourceSheets = saveAndReadExport(download.bytes, "equipment-tab-resource-export-control.xlsx");
            assertExportRow(resourceSheets, parentResource.getName(), data.parent.getName(), 7);
            for (String equipmentName : expectedLocations.keySet())
                org.assertj.core.api.Assertions.assertThat(resourceSheets.toString()).doesNotContain(equipmentName);
            org.assertj.core.api.Assertions.assertThat(resourceSheets.toString()).doesNotContain(data.units.get(2).getName(), data.locations.get(2).getName());
            org.assertj.core.api.Assertions.assertThat(network.exportRequests).hasSize(1);
            int exports = network.exportRequests.size();
            history.attachScreenshot("TC-HIST-TABS-UI-023 — separate resource Excel control downloaded");

            history.select(EQUIPMENT);
            for (var expected : expectedLocations.entrySet()) {
                assertThat(history.equipmentRow(expected.getKey())).hasCount(1);
                assertThat(history.equipmentRow(expected.getKey()).locator("td").nth(1)).hasText(expected.getValue());
            }
            assertThat(history.equipmentRow(data.units.get(2).getName())).hasCount(0);
            org.assertj.core.api.Assertions.assertThat(network.exportRequests).hasSize(exports);
            org.assertj.core.api.Assertions.assertThat(params(page.url()).get("startDate")).isEqualTo(params(periodUrl).get("startDate"));
            org.assertj.core.api.Assertions.assertThat(params(page.url()).get("endDate")).isEqualTo(params(periodUrl).get("endDate"));
            org.assertj.core.api.Assertions.assertThat(new AppSidebarPage(page).getSelectedLocationName()).isEqualTo(data.parent.getName());
            history.attachScreenshot("TC-HIST-TABS-UI-023 — Equipment Excel must be available for P+A+B+D");
            assertThat(page.getByTestId("operation-history-equipment-export")).isVisible();
            assertEquipmentWorkbook(exportEquipment(data.parent.getId(), LocalDate.now(), LocalDate.now().plusDays(1), 200).asByteArray(),
                    json, "subtree-equipment-api.xlsx");
            assertUiEquipmentWorkbook(downloadEquipmentHistory(data.parent.getId(), LocalDate.now(), LocalDate.now().plusDays(1)),
                    json, "subtree-equipment-ui.xlsx");
        }
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-024")
    @Description("LOCATION P: реальні JSON, таблиця, API XLSX та UI Download містять лише P; A/B/D/C і ресурсні рядки відсутні. Payload як у equipmentHistoryApi.exportByPeriod.")
    public void parentLocationEquipmentExcelContainsOnlyParent() throws Exception {
        data.prepareParentAndGrandchildEquipment();
        var actor = equipmentActor(GrantScopeKind.LOCATION);
        for (var location : List.of(data.locations.get(0), data.locations.get(1), data.grandchild, data.locations.get(2)))
            org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "equipment.read", location.getId())).isFalse();
        var json = equipmentJson(data.parent.getId(), LocalDate.now(), LocalDate.now().plusDays(1));
        org.assertj.core.api.Assertions.assertThat(json.size()).isEqualTo(1);
        org.assertj.core.api.Assertions.assertThat(json.get(0).path("equipment").path("name").asText()).isEqualTo(data.parentEquipment.getName());
        var history = start(actor, data.parent.getId()).select(EQUIPMENT);
        assertThat(history.equipmentRow(data.parentEquipment.getName())).hasCount(1);
        for (var unit : List.of(data.units.get(0), data.units.get(1), data.units.get(2), data.grandchildEquipment))
            assertThat(history.equipmentRow(unit.getName())).hasCount(0);
        history.attachScreenshot("TC-HIST-TABS-UI-024 — LOCATION P excludes A/B/D/C");
        assertEquipmentWorkbook(exportEquipment(data.parent.getId(), LocalDate.now(), LocalDate.now().plusDays(1), 200).asByteArray(),
                json, "location-equipment-api.xlsx");
        assertUiEquipmentWorkbook(downloadEquipmentHistory(data.parent.getId(), LocalDate.now(), LocalDate.now().plusDays(1)),
                json, "location-equipment-ui.xlsx");
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-025")
    @Description("Період до створення даних: порожній equipment JSON і таблиця, API та реальний UI Download XLSX із сімома заголовками без операцій.")
    public void emptyEquipmentPeriodDownloadsHeadersOnly() throws Exception {
        var actor = equipmentActor(GrantScopeKind.LOCATION);
        LocalDate from = LocalDate.now().minusYears(2), to = from.plusDays(1);
        var json = equipmentJson(data.parent.getId(), from, to);
        org.assertj.core.api.Assertions.assertThat(json.size()).isZero();
        var history = start(actor, data.parent.getId()).open(from, to).select(EQUIPMENT);
        assertThat(history.emptyMessage()).isVisible();
        assertThat(history.equipmentTable()).hasCount(0);
        history.attachScreenshot("TC-HIST-TABS-UI-025 — empty period equipment export");
        assertEquipmentWorkbook(exportEquipment(data.parent.getId(), from, to, 200).asByteArray(), json, "empty-equipment-api.xlsx");
        assertUiEquipmentWorkbook(downloadEquipmentHistory(data.parent.getId(), from, to), json, "empty-equipment-ui.xlsx");
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-026")
    @Description("Реальний UI: затримано equipment export request. Кнопка недоступна під час завантаження. Після контрольованого HTTP 503 є повідомлення і кнопку можна натиснути знову.")
    public void equipmentExcelShowsLoadingAndGenerationError() {
        var actor = equipmentActor(GrantScopeKind.LOCATION);
        var history = start(actor, data.parent.getId()).select(EQUIPMENT);
        var button = page.getByTestId("operation-history-equipment-export");
        history.attachScreenshot("TC-HIST-TABS-UI-026 — export before generation");
        assertThat(button).isEnabled();
        String routePattern = "**" + ApiEndpointDefinition.EQUIPMENT_HISTORY_EXPORT_GET.getPathTemplate() + "?*";
        com.microsoft.playwright.Route[] pending = new com.microsoft.playwright.Route[1];
        Consumer<com.microsoft.playwright.Route> handler = route -> pending[0] = route;
        page.route(routePattern, handler);
        try {
            button.click();
            page.waitForCondition(() -> pending[0] != null);
            assertThat(button.locator("svg.animate-spin")).isVisible();
            assertThat(button).isDisabled();
            history.attachScreenshot("TC-HIST-TABS-UI-026 — generation pending, duplicate click disabled");
            pending[0].fulfill(new com.microsoft.playwright.Route.FulfillOptions().setStatus(503)
                    .setContentType("application/json").setBody("{\"message\":\"controlled equipment export failure\"}"));
            pending[0] = null;
            assertThat(page.getByText("Не вдалося завантажити файл", new Page.GetByTextOptions().setExact(true))).isVisible();
            assertThat(button).isEnabled();
            history.attachScreenshot("TC-HIST-TABS-UI-026 — export error visible, button restored");
        } finally {
            if (pending[0] != null) pending[0].abort();
            page.unroute(routePattern, handler);
        }
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-027")
    @Description("API GET equipment/history/export: ресурсний читач отримує 403, LOCATION P має рівно одну операцію P у JSON/XLSX. Effective equipment.read на A/B/D/C відсутні; прямі A/D/C повинні давати 403. Відомий дефект: 200 із порожнім XLSX замість 403. UI equipment.read без inventory.history.read не відкриває history. Усі статуси та розібрані XLSX зберігаються до SoftAssertions FAIL.")
    public void equipmentExportEnforcesPermissionsAndRequestedLocations() throws Exception {
        data.prepareParentAndGrandchildEquipment();
        var resourcesOnly = actor(RESOURCE_KEYS, 0);
        bind(resourcesOnly);
        exportEquipment(id(0), LocalDate.now(), LocalDate.now().plusDays(1), 403);
        var resourceHistory = start(resourcesOnly, id(0));
        assertThat(resourceHistory.tab(EQUIPMENT)).hasCount(0);
        resourceHistory.attachScreenshot("TC-HIST-TABS-UI-027 — resource-only actor cannot export equipment");
        var noHistory = actor(EQUIPMENT_KEYS, 0);
        start(noHistory.username(), noHistory.password(), id(0), true)
                .attachScreenshot("TC-HIST-TABS-UI-027 — missing history route permission");
        var locationActor = equipmentActor(GrantScopeKind.LOCATION);
        Allure.step("Підтвердити LOCATION P без успадкованого equipment.read на A/B/D/C", () -> {
            for (var location : List.of(data.locations.get(0), data.locations.get(1), data.grandchild, data.locations.get(2)))
                org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(locationActor.userId(), "equipment.read", location.getId()))
                        .as("No effective equipment.read on forbidden location %s", location.getId()).isFalse();
        });
        var permitted = equipmentJson(data.parent.getId(), LocalDate.now(), LocalDate.now().plusDays(1));
        org.assertj.core.api.Assertions.assertThat(permitted.size()).as("Positive control: exactly one operation P").isEqualTo(1);
        org.assertj.core.api.Assertions.assertThat(permitted.get(0).path("equipment").path("name").asText())
                .isEqualTo(data.parentEquipment.getName());
        assertEquipmentWorkbook(exportEquipment(data.parent.getId(), LocalDate.now(), LocalDate.now().plusDays(1), 200).asByteArray(),
                permitted, "permission-positive-equipment.xlsx");
        var soft = new org.assertj.core.api.SoftAssertions();
        var observations = new ArrayList<Map<String, Object>>();
        for (Long denied : List.of(id(0), data.grandchild.getId(), id(2))) {
            var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_HISTORY_EXPORT_GET, SLOT,
                    Map.of("parentStorageId", denied, "fromDate", LocalDate.now().toString(), "toDate", LocalDate.now().plusDays(1).toString()));
            Allure.addAttachment("Forbidden equipment export status " + denied, String.valueOf(response.statusCode()));
            var observation = new LinkedHashMap<String, Object>();
            observation.put("parentStorageId", denied);
            observation.put("expectedStatus", 403);
            observation.put("actualStatus", response.statusCode());
            observation.put("contentType", response.contentType());
            if (response.statusCode() == 200) {
                byte[] bytes = response.asByteArray();
                Allure.addAttachment("Forbidden equipment export response " + denied,
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", new ByteArrayInputStream(bytes), ".xlsx");
                try {
                    var sheets = XlsxWorkbookReader.sheets(bytes);
                    observation.put("sheets", sheets);
                    observation.put("operationRows", exportRows(sheets).size());
                } catch (Exception | AssertionError e) {
                    observation.put("workbookParseError", e.toString());
                }
            }
            observations.add(observation);
            soft.assertThat(response.statusCode()).as("Explicit forbidden equipment export location %s must return 403", denied).isEqualTo(403);
        }
        Allure.addAttachment("Forbidden equipment exports — structured observations", "application/json",
                new com.fasterxml.jackson.databind.ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(observations), ".json");
        // No multi-location payload is specified: capture repeated scalar parameters without inventing an expected status.
        var mixed = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_HISTORY_EXPORT_GET, SLOT,
                Map.of("parentStorageId", List.of(data.parent.getId(), id(2)), "fromDate", LocalDate.now().toString(), "toDate", LocalDate.now().plusDays(1).toString()));
        Allure.addAttachment("Mixed scalar parameters — diagnostic only", "parentStorageId=P&parentStorageId=C; status=" + mixed.statusCode()
                + "; multi-location format is not specified by current client contract; not an AC PASS");
        soft.assertAll();
    }

    @Test @TestCaseId("TC-HIST-TABS-UI-028")
    @Description("ADMIN створює окремі A/B/C і переміщує A→C, C→A з FINISHED. LOCATION A: JSON і XLSX визначають scope за локацією події; ADDED обладнання, яке вже у C, зберігається, ADDED у C обладнання, що вже у A, виключений. SENT/RECEIVED підтверджують коментарі та накладну, підготовлену підтримуваним Invoice API. Погоджений cleanup: власне переміщене обладнання RETIRED, незмінна історія збережена, незалежні отримання видалено, локації/ресурси архівовано з readback.")
    public void equipmentExportUsesHistoricalOperationLocation() throws Exception {
        var movementData = new OperationHistoryTabsAccessFixture(testContext, apiExecutor);
        var transfers = new ArrayList<com.erp.models.response.RelocationResponse>();
        var equipment = new com.erp.fixtures.EquipmentFixture(testContext, apiExecutor);
        Throwable primaryFailure = null;
        try {
            movementData.prepare();
            long allowed = movementData.locations.get(0).getId(), foreign = movementData.locations.get(2).getId();
            var outgoing = movementData.units.get(0);
            var incoming = movementData.units.get(2);
            var first = equipment.sendEquipment(UserRole.ADMIN, allowed, foreign, outgoing.getId());
            transfers.add(first);
            movementData.retainHistoricalEquipment(outgoing.getId());
            equipment.resolveEquipment(UserRole.ADMIN, first.getId(), foreign, com.erp.enums.RelocationState.FINISHED);
            var second = equipment.sendEquipment(UserRole.ADMIN, foreign, allowed, incoming.getId());
            transfers.add(second);
            movementData.retainHistoricalEquipment(incoming.getId());
            equipment.resolveEquipment(UserRole.ADMIN, second.getId(), allowed, com.erp.enums.RelocationState.FINISHED);
            // Generate the optional invoice through the supported API; automatic async rendering is a separate dependency.
            var invoiceRequest = com.erp.models.request.InvoiceDataRequest.builder().operationDate(LocalDate.now())
                    .operationType("Видача").sendName(movementData.locations.get(0).getName())
                    .receiveName(movementData.locations.get(2).getName()).sendingPersonName("Test").receivingPersonName("Test")
                    .items(List.of(com.erp.models.request.InvoiceItemRequest.builder().name(outgoing.getName())
                            .unit("шт").category("II").priceForItem(BigDecimal.ZERO).totalAmount(1).build())).build();
            var invoices = new com.erp.fixtures.InvoiceFixture(testContext, apiExecutor);
            var generated = invoices.generateRaw(UserRole.ADMIN, allowed, first.getId(), invoiceRequest);
            org.assertj.core.api.Assertions.assertThat(generated.statusCode()).as("Create own invoice positive control").isEqualTo(200);
            byte[] pdf = generated.asByteArray();
            org.assertj.core.api.Assertions.assertThat(pdf)
                    .as("Generate invoice PDF for relocation %s, HTTP %s, content type=%s, bytes=%s",
                            first.getId(), generated.statusCode(), generated.contentType(), pdf.length)
                    .startsWith("%PDF-".getBytes(StandardCharsets.US_ASCII));
            org.assertj.core.api.Assertions.assertThat(invoices.invoiceExists(UserRole.ADMIN, first.getId(), allowed))
                    .as("Invoice exists for relocation %s after successful generation", first.getId())
                    .isTrue();
            org.assertj.core.api.Assertions.assertThat(apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, outgoing.getId())
                    .as(com.erp.models.response.EquipmentResponse.class).getStorage().getId()).isEqualTo(foreign);
            org.assertj.core.api.Assertions.assertThat(apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, incoming.getId())
                    .as(com.erp.models.response.EquipmentResponse.class).getStorage().getId()).isEqualTo(allowed);
            var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
            actors.add(actor);
            var keys = new ArrayList<>(RESOURCE_KEYS); keys.add("equipment.read");
            access.ensureGrants(actor.userId(), List.of(), keys, GrantScopeKind.LOCATION, allowed);
            bind(actor);
            var json = equipmentJson(allowed, LocalDate.now(), LocalDate.now().plusDays(1));
            org.assertj.core.api.Assertions.assertThat(json.size()).isEqualTo(3);
            var operations = new ArrayList<String>();
            for (var item : json) {
                org.assertj.core.api.Assertions.assertThat(item.path("storage").path("id").asLong()).isEqualTo(allowed);
                operations.add(item.path("equipment").path("name").asText() + "/" + item.path("operation").asText());
            }
            org.assertj.core.api.Assertions.assertThat(operations).containsExactlyInAnyOrder(
                    outgoing.getName() + "/ADDED", outgoing.getName() + "/SENT", incoming.getName() + "/RECEIVED");
            org.assertj.core.api.Assertions.assertThat(json.findValuesAsText("comment")).contains("erp-auto-test equipment send");
            org.assertj.core.api.Assertions.assertThat(json.findValuesAsText("invoiceNumber").stream().filter(s -> !s.isBlank() && !s.equals("null")))
                    .as("At least one invoice is present so its XLSX column is actually exercised").isNotEmpty();
            var history = start(actor, allowed).select(EQUIPMENT);
            assertThat(history.equipmentRow(outgoing.getName())).hasCount(2);
            assertThat(history.equipmentRow(incoming.getName())).hasCount(1);
            history.attachScreenshot("TC-HIST-TABS-UI-028 — historical scope after opposite-direction moves");
            assertEquipmentWorkbook(exportEquipment(allowed, LocalDate.now(), LocalDate.now().plusDays(1), 200).asByteArray(),
                    json, "historical-location-equipment-api.xlsx");
            assertUiEquipmentWorkbook(downloadEquipmentHistory(allowed, LocalDate.now(), LocalDate.now().plusDays(1)),
                    json, "historical-location-equipment-ui.xlsx");
        } catch (RuntimeException | AssertionError error) {
            primaryFailure = error;
            throw error;
        } finally {
            var errors = new ArrayList<String>();
            // User approved retaining immutable FINISHED history and retiring only the owned moved units.
            Allure.addAttachment("Retained immutable own transfers", transfers.stream().map(t -> String.valueOf(t.getId()))
                    .collect(java.util.stream.Collectors.joining(",")));
            try { movementData.cleanup(); } catch (RuntimeException | AssertionError e) { errors.add(e.toString()); }
            Allure.addAttachment("Historical-location cleanup", errors.isEmpty() ? "PASS" : String.join("\n", errors));
            if (!errors.isEmpty()) {
                var cleanupFailure = new AssertionError("Moved fixture cleanup: " + errors);
                if (primaryFailure != null) primaryFailure.addSuppressed(cleanupFailure);
                else throw cleanupFailure;
            }
        }
    }

    private UserFixture.BusinessActor equipmentActor(GrantScopeKind kind) {
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        actors.add(actor);
        var keys = new ArrayList<>(RESOURCE_KEYS); keys.add("equipment.read");
        access.ensureGrants(actor.userId(), List.of(), keys, kind, data.parent.getId());
        bind(actor);
        org.assertj.core.api.Assertions.assertThat(users.getMe(SLOT).getIsAdmin()).isFalse();
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "equipment.read", data.parent.getId())).isTrue();
        return actor;
    }

    private com.fasterxml.jackson.databind.JsonNode equipmentJson(Long storage, LocalDate from, LocalDate to) throws Exception {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_GET_HISTORY, SLOT,
                Map.of("parentStorageId", storage, "fromDate", from.toString(), "toDate", to.toString()));
        org.assertj.core.api.Assertions.assertThat(response.statusCode()).isEqualTo(200);
        Allure.addAttachment("Equipment JSON comparison snapshot", "application/json", response.asString(), ".json");
        return new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.asString());
    }

    private io.restassured.response.Response exportEquipment(Long storage, LocalDate from, LocalDate to, int status) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_HISTORY_EXPORT_GET, SLOT,
                Map.of("parentStorageId", storage, "fromDate", from.toString(), "toDate", to.toString()));
        Allure.addAttachment("Equipment API export status " + storage, String.valueOf(response.statusCode()));
        org.assertj.core.api.Assertions.assertThat(response.statusCode()).as("Equipment export for %s", storage).isEqualTo(status);
        return response;
    }

    private byte[] downloadEquipmentHistory(Long storage, LocalDate from, LocalDate to) throws Exception {
        var button = page.getByTestId("operation-history-equipment-export");
        assertThat(button).isEnabled();
        com.microsoft.playwright.Response[] response = new com.microsoft.playwright.Response[1];
        var download = page.waitForDownload(() -> response[0] = page.waitForResponse(
                r -> URI.create(r.url()).getPath().endsWith(ApiEndpointDefinition.EQUIPMENT_HISTORY_EXPORT_GET.getPathTemplate())
                        && "GET".equals(r.request().method()), button::click));
        org.assertj.core.api.Assertions.assertThat(response[0].status()).isEqualTo(200);
        org.assertj.core.api.Assertions.assertThat(params(response[0].url())).isEqualTo(Map.of(
                "parentStorageId", List.of(String.valueOf(storage)), "fromDate", List.of(from.toString()), "toDate", List.of(to.toString())));
        org.assertj.core.api.Assertions.assertThat(download.failure()).isNull();
        UiDownloadAssertions.assertNonEmptyXlsx(download.path(), Files.size(download.path()), "Equipment history UI download");
        Allure.addAttachment("Equipment browser export URL", response[0].url());
        return Files.readAllBytes(download.path());
    }

    @Step("Звірити всі сім полів XLSX обладнання з JSON без пропусків та дублів")
    private void assertEquipmentWorkbook(byte[] bytes, com.fasterxml.jackson.databind.JsonNode json, String name) throws Exception {
        assertEquipmentWorkbook(bytes, json, name, java.time.ZoneId.of("Europe/Kyiv"));
    }

    private void assertUiEquipmentWorkbook(byte[] bytes, com.fasterxml.jackson.databind.JsonNode json, String name) throws Exception {
        String browserZone = (String) page.evaluate("() => Intl.DateTimeFormat().resolvedOptions().timeZone");
        assertEquipmentWorkbook(bytes, json, name, java.time.ZoneId.of(browserZone));
    }

    private void assertEquipmentWorkbook(byte[] bytes, com.fasterxml.jackson.databind.JsonNode json, String name,
                                         java.time.ZoneId exportZone) throws Exception {
        Path destination = Path.of(System.getProperty("allure.results.directory", "target/allure-results"))
                .toAbsolutePath().getParent().resolve("history-export-evidence").resolve(name);
        Files.createDirectories(destination.getParent()); Files.write(destination, bytes);
        UiDownloadAssertions.assertNonEmptyXlsx(destination, bytes.length, name);
        var sheets = XlsxWorkbookReader.sheets(bytes);
        Allure.addAttachment(name, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", new ByteArrayInputStream(bytes), ".xlsx");
        String rowsJson = new com.fasterxml.jackson.databind.ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(sheets);
        Files.writeString(destination.resolveSibling(name + ".rows.json"), rowsJson);
        Allure.addAttachment(name + " parsed rows", "application/json", rowsJson, ".json");
        org.assertj.core.api.Assertions.assertThat(sheets).hasSize(1);
        org.assertj.core.api.Assertions.assertThat(sheets.values().iterator().next().getFirst()).containsExactly(
                "Дата", "Обладнання", "Склад/локація", "Тип операції", "Повідомлення", "Коментар", "Номер накладної");
        var labels = Map.of("ADDED", "Додано", "SENT", "Відправлено", "RECEIVED", "Отримано", "PRODUCED", "Вироблено", "WRITE_OFF", "Списано");
        var formatter = java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm").withZone(exportZone);
        List<List<String>> expected = new ArrayList<>();
        for (var row : json) expected.add(List.of(formatter.format(java.time.Instant.parse(row.path("dateTime").asText())),
                row.path("equipment").path("name").asText(), row.path("storage").path("name").asText(),
                Objects.requireNonNull(labels.get(row.path("operation").asText())), row.path("message").asText(""),
                row.path("comment").asText(""), row.path("invoiceNumber").asText("")));
        org.assertj.core.api.Assertions.assertThat(exportRows(sheets)).containsExactlyInAnyOrderElementsOf(expected);
        for (var resource : data.resourceItems)
            org.assertj.core.api.Assertions.assertThat(sheets.toString()).doesNotContain(resource.getName());
    }

    private Map<String, List<String>> exportSnapshot(Map<String, List<List<String>>> sheets) {
        Map<String, List<String>> snapshot = new LinkedHashMap<>();
        for (var row : exportRows(sheets)) {
            org.assertj.core.api.Assertions.assertThat(row).hasSize(8);
            var previous = snapshot.put(row.get(3), List.of(row.get(0), row.get(2), new BigDecimal(row.get(4)).stripTrailingZeros().toPlainString(), row.get(7)));
            org.assertj.core.api.Assertions.assertThat(previous).as("No duplicate resource rows in controlled fixture").isNull();
        }
        return snapshot;
    }

    private byte[] downloadParentHistoryExport() throws Exception {
        return downloadHistoryExport().bytes;
    }

    private record HistoryExportDownload(byte[] bytes, String url) { }

    private HistoryExportDownload downloadHistoryExport() throws Exception {
        var exportButton = page.getByTestId("operation-history-export");
        assertThat(exportButton).isEnabled();
        com.microsoft.playwright.Response[] response = new com.microsoft.playwright.Response[1];
        var download = page.waitForDownload(() -> response[0] = page.waitForResponse(
                r -> URI.create(r.url()).getPath().contains("/export") && "GET".equals(r.request().method()),
                exportButton::click));
        org.assertj.core.api.Assertions.assertThat(response[0].status()).isEqualTo(200);
        var query = params(response[0].url());
        org.assertj.core.api.Assertions.assertThat(query.get("storage")).containsExactly(String.valueOf(data.parent.getId()));
        org.assertj.core.api.Assertions.assertThat(query.get("start")).containsExactly(LocalDate.now().toString());
        org.assertj.core.api.Assertions.assertThat(query.get("end")).containsExactly(LocalDate.now().plusDays(1).toString());
        org.assertj.core.api.Assertions.assertThat(download.failure()).isNull();
        UiDownloadAssertions.assertNonEmptyXlsx(download.path(), Files.size(download.path()), "Operation history export");
        Allure.addAttachment("Browser export URL", response[0].url());
        return new HistoryExportDownload(Files.readAllBytes(download.path()), response[0].url());
    }

    private io.restassured.response.Response exportHistory(List<Long> storages, int expectedStatus) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_OPERATION_HISTORY_EXPORT_GET, SLOT,
                Map.of("storage", storages, "start", LocalDate.now().toString(), "end", LocalDate.now().plusDays(1).toString()));
        org.assertj.core.api.Assertions.assertThat(response.statusCode()).as("Export for %s", storages).isEqualTo(expectedStatus);
        return response;
    }

    private Map<String, List<List<String>>> saveAndReadExport(byte[] bytes, String name) throws Exception {
        Path destination = Path.of(System.getProperty("allure.results.directory", "target/allure-results"))
                .toAbsolutePath().getParent().resolve("history-export-evidence").resolve(name);
        Files.createDirectories(destination.getParent());
        Files.write(destination, bytes);
        UiDownloadAssertions.assertNonEmptyXlsx(destination, bytes.length, name);
        var sheets = XlsxWorkbookReader.sheets(bytes); // Includes hidden sheets and hidden rows.
        org.assertj.core.api.Assertions.assertThat(sheets).hasSize(1);
        org.assertj.core.api.Assertions.assertThat(sheets.values().iterator().next().getFirst()).hasSize(8);
        Allure.addAttachment(name, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", new ByteArrayInputStream(bytes), ".xlsx");
        Allure.addAttachment(name + " all sheet rows", "application/json", new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(sheets), ".json");
        Files.writeString(destination.resolveSibling(name + ".rows.json"), new com.fasterxml.jackson.databind.ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(sheets));
        return sheets;
    }

    private List<List<String>> exportRows(Map<String, List<List<String>>> sheets) {
        return sheets.values().stream().flatMap(rows -> rows.stream().skip(1)).filter(row -> row.stream().anyMatch(s -> !s.isBlank())).toList();
    }

    private void assertExportRow(Map<String, List<List<String>>> sheets, String resource, String storage, int amount) {
        var rows = exportRows(sheets).stream().filter(r -> r.size() > 4 && r.get(3).equals(resource)).toList();
        org.assertj.core.api.Assertions.assertThat(rows).as("Positive export row %s", resource).hasSize(1);
        org.assertj.core.api.Assertions.assertThat(rows.getFirst().get(0)).isEqualTo(storage);
        org.assertj.core.api.Assertions.assertThat(new BigDecimal(rows.getFirst().get(4))).isEqualByComparingTo(BigDecimal.valueOf(amount));
    }

    private void assertNoChildExportData(org.assertj.core.api.SoftAssertions soft, byte[] bytes,
                                       Map<String, List<List<String>>> sheets, String label) throws Exception {
        StringBuilder xml = new StringBuilder();
        Path temporary = Files.createTempFile("operation-history-scope-", ".xlsx");
        try {
            Files.write(temporary, bytes);
            // SXSSFWorkbook writes ZIP64 data descriptors. Read the central directory rather than ZipInputStream.
            try (var zip = new ZipFile(temporary.toFile())) {
                for (var entries = zip.entries(); entries.hasMoreElements();) {
                    var entry = entries.nextElement();
                    if (entry.getName().endsWith(".xml")) try (var stream = zip.getInputStream(entry)) {
                        xml.append(new String(stream.readAllBytes(), StandardCharsets.UTF_8));
                    }
                }
            }
        } finally {
            Files.deleteIfExists(temporary);
        }
        soft.assertThat(exportRows(sheets)).as(label + " contains only the permitted P operation").hasSize(1);
        for (int i : List.of(0, 1, 2)) {
            soft.assertThat(sheets.toString()).as(label + " worksheet child " + i).doesNotContain(data.resourceItems.get(i).getName(), data.locations.get(i).getName());
            soft.assertThat(xml.toString()).as(label + " OOXML child " + i).doesNotContain(data.resourceItems.get(i).getName(), data.locations.get(i).getName());
        }
    }

    private UserFixture.BusinessActor actor(List<String> keys, int... locations) {
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        actors.add(actor);
        for (int location : locations) access.ensureGrants(actor.userId(), List.of(), keys, GrantScopeKind.LOCATION, id(location));
        for (int location : locations) for (String key : keys)
            org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), key, id(location)))
                    .as("Fixture effective %s on %s", key, location).isTrue();
        return actor;
    }

    private void bind(UserFixture.BusinessActor actor) {
        apiExecutor.setSessionForRole(SLOT, actor.username(), actor.password());
    }

    private OperationHistoryTabsPage startAdmin(long storageId) {
        return start(UserRole.ADMIN.getUsername(), UserRole.ADMIN.getPassword(), storageId);
    }
    private OperationHistoryTabsPage start(UserFixture.BusinessActor actor, long storageId) {
        return start(actor.username(), actor.password(), storageId);
    }
    private OperationHistoryTabsPage start(String username, String password, long storageId) {
        return start(username, password, storageId, false);
    }
    private OperationHistoryTabsPage start(String username, String password, long storageId, boolean denied) {
        browserContext.clearCookies();
        injectSessionCookies(authService.getSessionForUser(username, password), sessionCookieDomain());
        page.navigate(ConfigProvider.getBaseUrl());
        page.evaluate("([u,s]) => {localStorage.clear();localStorage.setItem('selectedStorageId',s);localStorage.setItem('selectedStorageId:'+u,s)}",
                List.of(username, String.valueOf(storageId)));
        var history = new OperationHistoryTabsPage(page);
        if (denied) {
            page.navigate(ConfigProvider.getBaseUrl() + "/history?startDate=" + LocalDate.now() + "&endDate=" + LocalDate.now().plusDays(1));
            assertThat(page.getByText("У вас немає прав для перегляду цієї сторінки.", new Page.GetByTextOptions().setExact(true))).isVisible();
        } else history.open();
        var annotation = org.testng.Reporter.getCurrentTestResult().getMethod().getConstructorOrMethod().getMethod().getAnnotation(TestCaseId.class);
        history.attachScreenshot(annotation.value()[0] + " — initial workspace/session");
        return history;
    }
    private long id(int index) { return data.locations.get(index).getId(); }

    private void verifyBoth(OperationHistoryTabsPage history, Set<Integer> expected) {
        history.select(RESOURCES); assertResources(history, expected);
        history.select(EQUIPMENT); assertEquipment(history, expected);
    }
    private void assertResources(OperationHistoryTabsPage history, Set<Integer> expected) {
        assertThat(history.tab(RESOURCES)).hasAttribute("aria-selected", "true");
        for (int i = 0; i < 3; i++) {
            String marker = data.resourceItems.get(i).getName();
            assertThat(history.resourceRow(marker)).hasCount(expected.contains(i) ? 1 : 0);
            var card = history.summaryCard("Отримано");
            if (expected.contains(i)) assertThat(card).containsText(marker); else assertThat(card).not().containsText(marker);
        }
        assertThat(history.equipmentTable()).hasCount(0);
    }
    private void assertEquipment(OperationHistoryTabsPage history, Set<Integer> expected) {
        assertThat(history.tab(EQUIPMENT)).hasAttribute("aria-selected", "true");
        for (int i = 0; i < 3; i++) {
            String marker = data.units.get(i).getName();
            assertThat(history.equipmentRow(marker)).hasCount(expected.contains(i) ? 1 : 0);
            var card = history.summaryCard("Додано");
            if (expected.contains(i)) assertThat(card).containsText(marker); else assertThat(card).not().containsText(marker);
        }
        assertThat(history.resourceTable()).hasCount(0);
    }
    private void assertNoMarkers(OperationHistoryTabsPage history, Set<Integer> expected) {
        var content = history.activePanel().count() == 0 ? page.locator("body") : history.activePanel();
        for (int i = 0; i < 3; i++) if (!expected.contains(i)) {
            assertThat(content).not().containsText(data.resourceItems.get(i).getName());
            assertThat(content).not().containsText(data.units.get(i).getName());
        }
    }

    private void directResources(Set<Integer> requested, int status, Set<Integer> expected) {
        directResourceIds(requested.stream().sorted().map(this::id).toList(), status, expected);
    }
    private void directResourceIds(List<Long> requested, int status, Set<Integer> expected) {
        String ids = requested.stream().map(String::valueOf).collect(java.util.stream.Collectors.joining(","));
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_OPERATION_HISTORY_GET, SLOT,
                Map.of("storageIds", ids, "from", LocalDate.now().toString(), "to", LocalDate.now().plusDays(1).toString()));
        org.assertj.core.api.Assertions.assertThat(response.statusCode()).isEqualTo(status);
        assertPayload(response.asString(), "resources", expected);
    }
    private void directEquipment(Long storageId, int status, Set<Integer> expected) {
        Map<String, Object> query = new LinkedHashMap<>();
        if (storageId != null) query.put("parentStorageId", storageId);
        query.put("fromDate", LocalDate.now().toString()); query.put("toDate", LocalDate.now().plusDays(1).toString());
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_GET_HISTORY, SLOT, query);
        org.assertj.core.api.Assertions.assertThat(response.statusCode()).isEqualTo(status);
        assertPayload(response.asString(), "equipment", expected);
    }
    private void assertPayload(String body, String kind, Set<Integer> expected) {
        Allure.addAttachment("Scoped " + kind + " response", "application/json", body, ".json");
        for (int i = 0; i < 3; i++) {
            String marker = kind.equals("resources") ? data.resourceItems.get(i).getName() : data.units.get(i).getName();
            if (expected.contains(i)) org.assertj.core.api.Assertions.assertThat(body).contains(marker);
            else org.assertj.core.api.Assertions.assertThat(body).doesNotContain(marker);
        }
    }
    private void switchWorkspace(OperationHistoryTabsPage history, Network network, String kind, Integer index) {
        int checkpoint = network.replies.size();
        var sidebar = new AppSidebarPage(page);
        String workspace = index == null ? "Всі локації" : data.locations.get(index).getName();
        if (index == null) sidebar.selectAllLocations(); else sidebar.selectWorkspaceByName(workspace);
        Reply reply = network.next(kind, checkpoint);
        if (reply.status != 200) {
            Allure.addAttachment("Failed " + kind + " history response for " + workspace, reply.body);
        }
        org.assertj.core.api.Assertions.assertThat(reply.status)
                .as("%s history for workspace '%s' (request URL %s bytes)", kind, workspace,
                        reply.url.getBytes(StandardCharsets.UTF_8).length)
                .isEqualTo(200);

        boolean resources = kind.equals("resources");
        Set<Integer> expected = index == null ? Set.of(0, 1, 2) : Set.of(index);
        if (resources) assertResourceScope(reply, expected, index == null);
        else assertEquipmentScope(reply, index);
        assertThat(history.tab(resources ? RESOURCES : EQUIPMENT)).hasAttribute("aria-selected", "true");
        assertPayload(reply.body, kind, expected);
    }
    private Map<String, List<String>> params(String url) {
        Map<String, List<String>> values = new LinkedHashMap<>();
        for (String raw : Optional.ofNullable(URI.create(url).getRawQuery()).orElse("").split("&")) {
            String[] pair = raw.split("=", 2);
            if (pair.length == 2) values.computeIfAbsent(URLDecoder.decode(pair[0], StandardCharsets.UTF_8), k -> new ArrayList<>())
                    .addAll(Arrays.asList(URLDecoder.decode(pair[1], StandardCharsets.UTF_8).split(",")));
        }
        return values;
    }
    private void assertResourceScope(Reply reply, Set<Integer> expected, boolean mayIncludeOthers) {
        Set<String> actual = new HashSet<>(params(reply.url).getOrDefault("storageIds", List.of()));
        Set<String> wanted = expected.stream().map(i -> String.valueOf(id(i))).collect(java.util.stream.Collectors.toSet());
        if (mayIncludeOthers) org.assertj.core.api.Assertions.assertThat(actual).containsAll(wanted);
        else org.assertj.core.api.Assertions.assertThat(actual).isEqualTo(wanted);
    }
    private void assertEquipmentScope(Reply reply, Integer expected) {
        var ids = params(reply.url).getOrDefault("parentStorageId", List.of());
        if (expected == null) org.assertj.core.api.Assertions.assertThat(ids).allMatch(String::isBlank);
        else org.assertj.core.api.Assertions.assertThat(ids).isEqualTo(List.of(String.valueOf(id(expected))));
    }
    private record Reply(String kind, String url, int status, String body) { }
    private class Network implements AutoCloseable {
        final List<Reply> replies = new ArrayList<>();
        final List<String> exportRequests = new ArrayList<>();
        final Consumer<com.microsoft.playwright.Request> exportListener = request -> {
            if ("GET".equals(request.method()) && URI.create(request.url()).getPath().contains("/export")) exportRequests.add(request.url());
        };
        final Consumer<com.microsoft.playwright.Response> listener = response -> {
            String kind = response.url().contains("/statistics/resource-operation-history") ? "resources"
                    : response.url().contains("/equipment/history") && !response.url().contains("/export") ? "equipment" : null;
            if (kind != null && "GET".equals(response.request().method())) replies.add(new Reply(kind, response.url(), response.status(), response.text()));
        };
        Network() { page.onResponse(listener); page.onRequest(exportListener); }
        Reply latest(String kind) {
            page.waitForCondition(() -> replies.stream().anyMatch(r -> r.kind.equals(kind) && r.status == 200));
            return replies.stream().filter(r -> r.kind.equals(kind) && r.status == 200).reduce((a, b) -> b).orElseThrow();
        }
        Reply next(String kind, int checkpoint) {
            page.waitForCondition(() -> replies.subList(checkpoint, replies.size()).stream().anyMatch(r -> r.kind.equals(kind)));
            return replies.subList(checkpoint, replies.size()).stream().filter(r -> r.kind.equals(kind)).findFirst().orElseThrow();
        }
        void assertNoSuccessfulEquipment() { org.assertj.core.api.Assertions.assertThat(replies).noneMatch(r -> r.kind.equals("equipment") && r.status == 200); }
        void assertNoProtectedSuccess() { org.assertj.core.api.Assertions.assertThat(replies).noneMatch(r -> r.status == 200); }
        @Override public void close() {
            page.offResponse(listener);
            page.offRequest(exportListener);
            Allure.addAttachment("History export requests", String.join("\n", exportRequests));
            Allure.addAttachment("History network scopes", replies.stream().map(r -> r.status + " " + r.url).collect(java.util.stream.Collectors.joining("\n")));
        }
    }
}
