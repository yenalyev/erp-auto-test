package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.AccessFixture;
import com.erp.fixtures.InventoryAdminFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.InventoryProcessResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.InventoryProcessesPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-INV-ADMIN — Інвентаризація для адміна")
public class InventoryAdminUiTest extends BaseUITest {
    private static final UserRole SLOT = UserRole.DYNAMIC_GLOBAL_ACTOR;
    private InventoryAdminFixture fixture;
    private UserFixture users;
    private UserFixture.BusinessActor admin;
    private UserFixture.BusinessActor viewer;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new InventoryAdminFixture(testContext, apiExecutor);
        users = new UserFixture(testContext, apiExecutor);
        fixture.prepare();
        admin = users.createPermissionActor(getPlaywrightSessionProvider(),
                List.of(UserFixture.ADMINISTRATOR_ROLE_NAME, "Повний доступ"), List.of());
        viewer = users.createPermissionActor(getPlaywrightSessionProvider(),
                List.of("Адміністратор: перегляд"), List.of());
        AccessFixture access = new AccessFixture(testContext, apiExecutor);
        for (var actor : List.of(admin, viewer)) {
            assertThat(access.grants(actor.userId(), false)).allSatisfy(grant ->
                    assertThat(String.valueOf(grant.getScopeKind())).isEqualTo("ALL"));
            for (var location : fixture.locations()) {
                assertThat(access.hasEffectivePermission(actor.userId(), "inventory.read", location.getId()))
                        .as("Global inventory read for %s", actor.username()).isTrue();
            }
        }
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() {
        apiExecutor.restoreDefaultSessionForRole(SLOT);
        try { if (fixture != null) fixture.cleanup(); }
        finally {
            if (users != null) {
                users.deactivateTrackedUsers();
                for (var actor : java.util.stream.Stream.of(admin, viewer).filter(java.util.Objects::nonNull).toList()) {
                    assertThat(users.getUser(UserRole.ADMIN, actor.userId()).isEnabled())
                            .as("Own user deactivated: %s", actor.username()).isFalse();
                }
            }
        }
    }

    @Test @TestCaseId("TC-INV-ADMIN-API-001")
    @Description("GET processes: states=REQUESTED, no parentStorageId, size=2. Exact paginated IDs equal ADMIN baseline; unrelated OPEN/REJECTED excluded.")
    public void adminReadsAllRequestedPages() { assertApi(admin); }

    @Test @TestCaseId("TC-INV-ADMIN-API-002")
    @Description("Same client GET with global Адміністратор: перегляд; expected HTTP 200 and all branches, including nested locations, without state changes.")
    public void viewerReadsAllRequestedPages() { assertApi(viewer); }

    @Test @TestCaseId("TC-INV-ADMIN-UI-001")
    @Description("Select Всі локації in the actual sidebar, open Інвентаризація and verify the requested tab.")
    public void adminSeesSidebarAtAllLocations() { assertSidebar(admin, "TC-INV-ADMIN-UI-001"); }

    @Test @TestCaseId("TC-INV-ADMIN-UI-002")
    @Description("Адміністратор: перегляд must see Інвентаризація at Всі локації and enter the page. Assert required behavior even if current UPDATE navigation gate hides it.")
    public void viewerSeesSidebarAtAllLocations() { assertSidebar(viewer, "TC-INV-ADMIN-UI-002"); }

    @Test @TestCaseId("TC-INV-ADMIN-UI-003")
    @Description("Real requested table: follow all UI pages, compare exact process IDs with API baseline; assert location and request reason for each own row.")
    public void adminSeesAllRequestRows() { assertRows(admin, "TC-INV-ADMIN-UI-003"); }

    @Test @TestCaseId("TC-INV-ADMIN-UI-004")
    @Description("Read-only administrator sees every requested process from independent branches, without OPEN/REJECTED leakage or mutation.")
    public void viewerSeesAllRequestRows() { assertRows(viewer, "TC-INV-ADMIN-UI-004"); }

    @Test @TestCaseId("TC-INV-ADMIN-UI-005")
    @Description("REQ-INV-ADMIN. Адміністратор бачить глобальну чергу після вибору локації та повернення до всіх локацій.")
    public void adminRestoresAllLocationsAfterSwitch() { assertSwitch(admin, "TC-INV-ADMIN-UI-005"); }

    @Test @TestCaseId("TC-INV-ADMIN-UI-006")
    @Description("Same workspace transition for Адміністратор: перегляд; no stale parent filter or unauthorized changes.")
    public void viewerRestoresAllLocationsAfterSwitch() { assertSwitch(viewer, "TC-INV-ADMIN-UI-006"); }

    private void assertApi(UserFixture.BusinessActor actor) {
        List<Long> baseline = ids(fixture.requested(UserRole.ADMIN, null, 100));
        apiExecutor.setSessionForRole(SLOT, actor.username(), actor.password());
        List<InventoryProcessResponse> actual = fixture.requested(SLOT, null, 2);
        assertThat(ids(actual)).containsExactlyElementsOf(baseline)
                .containsAll(ids(fixture.requested()));
        fixture.assertUnchanged();
    }

    private AppSidebarPage login(UserFixture.BusinessActor actor) {
        browserContext.clearCookies();
        injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()), sessionCookieDomain());
        page.navigate(ConfigProvider.getBaseUrl());
        page.evaluate("localStorage.clear()");
        // Set initial storage once, so subsequent real workspace changes and reload are observable.
        page.evaluate("([u,s]) => {localStorage.setItem('selectedStorageId',s);localStorage.setItem('selectedStorageId:'+u,s)}",
                List.of(actor.username(), String.valueOf(fixture.locations().getFirst().getId())));
        page.navigate(ConfigProvider.getBaseUrl());
        return new AppSidebarPage(page).waitForSidebarLoaded();
    }

    private InventoryProcessesPage allLocations(UserFixture.BusinessActor actor) {
        login(actor).selectAllLocations();
        return new InventoryProcessesPage(page).open();
    }

    private void assertSidebar(UserFixture.BusinessActor actor, String id) {
        AppSidebarPage sidebar = login(actor).selectAllLocations();
        sidebar.attachScreenshot(id + " — all locations sidebar");
        assertThat(page.evaluate("u => localStorage.getItem('selectedStorageId:'+u)", actor.username())).isEqualTo("all");
        assertThat(sidebar.isNavItemVisible("Інвентаризація")).isTrue();
        sidebar.openGroup("Інвентаризація");
        new InventoryProcessesPage(page).waitForLoaded();
        assertThat(page.url()).contains("/inventory-processes");
        fixture.assertUnchanged();
    }

    private void assertRows(UserFixture.BusinessActor actor, String id) {
        var baseline = fixture.requested(UserRole.ADMIN, null, 100);
        var expected = ids(baseline);
        InventoryProcessesPage journal = allLocations(actor);
        journal.attachScreenshot(id + " — requested list");
        Map<Long, String> rows = journal.allRequestedRows();
        assertThat(rows.keySet()).containsExactlyInAnyOrderElementsOf(expected);
        for (var process : fixture.requested()) {
            // POST returns only the storage id on dev; the journal GET supplies its display name.
            var listed = baseline.stream().filter(row -> row.getId().equals(process.getId())).findFirst().orElseThrow();
            assertThat(listed.getStorage().getName()).isNotBlank();
            assertThat(rows.get(process.getId())).contains(listed.getStorage().getName(), process.getRequestedComment());
        }
        fixture.assertUnchanged();
    }

    private void assertSwitch(UserFixture.BusinessActor actor, String id) {
        InventoryProcessesPage journal = allLocations(actor);
        AppSidebarPage sidebar = new AppSidebarPage(page);
        long locationId = fixture.locations().getFirst().getId();
        String name = fixture.locations().getFirst().getName();
        if (actor == admin) {
            // REQ-INV-ADMIN keeps the full administrator's queue global in every workspace.
            var globalIds = ids(fixture.requested(UserRole.ADMIN, null, 100));
            sidebar.selectWorkspaceByName(name);
            page.waitForCondition(() -> String.valueOf(locationId).equals(
                    page.evaluate("u => localStorage.getItem('selectedStorageId:'+u)", actor.username())));
            journal.waitForLoaded();
            assertThat(journal.allRequestedRows().keySet()).containsExactlyInAnyOrderElementsOf(globalIds);
            page.waitForResponse(response -> isProcessResponseForScope(response, null), () -> page.reload()).finished();
            journal.waitForLoaded();
            assertThat(journal.allRequestedRows().keySet()).containsExactlyInAnyOrderElementsOf(globalIds);
            sidebar.selectAllLocations();
            page.waitForCondition(() -> "all".equals(
                    page.evaluate("u => localStorage.getItem('selectedStorageId:'+u)", actor.username())));
        } else {
            var scopedIds = ids(fixture.requested(UserRole.ADMIN, locationId, 100));
            page.waitForResponse(response -> isProcessResponseForScope(response, locationId),
                    () -> sidebar.selectWorkspaceByName(name)).finished();
            journal.waitForLoaded();
            journal.waitForRequestedRowCount(scopedIds.size());
            assertThat(journal.allRequestedRows().keySet()).containsExactlyInAnyOrderElementsOf(scopedIds);
            page.waitForResponse(response -> isProcessResponseForScope(response, null), sidebar::selectAllLocations).finished();
        }
        page.reload();
        journal.waitForLoaded();
        journal.attachScreenshot(id + " — restored global list");
        assertThat(page.evaluate("u => localStorage.getItem('selectedStorageId:'+u)", actor.username())).isEqualTo("all");
        assertThat(journal.allRequestedRows().keySet()).containsExactlyInAnyOrderElementsOf(
                ids(fixture.requested(UserRole.ADMIN, null, 100)));
        fixture.assertUnchanged();
    }

    private static List<Long> ids(List<InventoryProcessResponse> rows) {
        return rows.stream().map(InventoryProcessResponse::getId).toList();
    }

    private static boolean isProcessResponseForScope(com.microsoft.playwright.Response response, Long locationId) {
        if (!response.url().contains("/storages/inventory/processes?")
                || !response.request().method().equals("GET") || response.status() != 200) return false;
        var params = java.util.Arrays.asList(java.net.URI.create(response.url()).getRawQuery().split("&"));
        return locationId == null
                ? params.stream().noneMatch(param -> param.startsWith("parentStorageId="))
                : params.contains("parentStorageId=" + locationId);
    }
}
