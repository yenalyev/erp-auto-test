package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.CrewMovesFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.UserFixture;
import com.erp.fixtures.CrewMovesFixture.Period;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.CrewMovesPage;
import com.erp.pages.FlyPointIncidentPage;
import com.erp.pages.RelocationCreateOutputFlyPointPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import org.assertj.core.api.SoftAssertions;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Crews")
@Feature("Crew movement history")
public class CrewMovesUiTest extends BaseUITest {
    private StorageFixture storages;
    private CrewMovesFixture data;
    private ResourceFixture resources;
    private ResourceResponse resource;
    private UserFixture users;

    @BeforeMethod
    public void prepareHistoryAndLogin() throws SQLException {
        if (!"dev".equals(System.getProperty("env")) && !ConfigProvider.isIsolatedLocalWorker()) {
            throw new SkipException("Owned synthetic history requires dev or an isolated local worker");
        }
        var database = getDbHelper();
        if (database == null) throw new SkipException("Requires use.database=true for isolated historical periods");
        storages = new StorageFixture(testContext, apiExecutor);
        data = new CrewMovesFixture(database, storages);
        data.prepare(ConfigProvider.getPrimaryTestLocationId());
        injectSessionCookies(authService.getSessionForUser(UserRole.ADMIN.getUsername(), UserRole.ADMIN.getPassword()), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.root.getId());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupOwnedHistory() throws SQLException {
        try {
            if (users != null) users.deactivateTrackedUsers();
            if (resource != null && data != null) {
                var inventory = new InventoryFixture(testContext, apiExecutor);
                inventory.clearStock(data.pointA.getId());
                inventory.clearStock(data.pointB.getId());
                resources.deactivate(UserRole.ADMIN, resource.getId());
            }
        }
        finally {
            resource = null;
            users = null;
            try { if (data != null) data.close(); }
            finally {
                data = null;
                if (storages != null) storages.deactivateTrackedStorages(UserRole.ADMIN);
            }
        }
    }

    @Test @TestCaseId("TC-CMOV-UI-001")
    @Description("The movement tab opens on /fly-points?view=crew-moves; only-unprocessed is selected, crew cells are grouped, processed rows have no actions, counter counts three pending periods.")
    public void tabShowsGroupedHistoryAndPendingActions() {
        var history = new CrewMovesPage(page).open();
        assertThat(history.rows()).hasCount(4);
        assertThat(page.getByTestId("crew-moves-filter-only-unprocessed")).isChecked();
        assertThat(history.badge()).hasText("3");
        assertThat(history.rows().first().locator("td").first()).hasAttribute("rowspan", "3");
        assertThat(history.action(0, "ignore")).isVisible();
        assertThat(history.action(0, "relocate")).isVisible();
        assertThat(history.action(0, "create-incident")).isVisible();
        assertThat(history.action(2, "ignore")).hasCount(0);
        assertThat(history.action(2, "relocate")).hasCount(0);
        assertThat(history.action(2, "create-incident")).hasCount(0);
        history.attachScreenshot("TC-CMOV-UI-001 — grouped movement history and actions");
    }

    @Test @TestCaseId("TC-CMOV-UI-002")
    @Description("Real UI search and date picker send crewName/flyPointName/fromDate/toDate; filters intersect and unmatched crew shows empty state.")
    public void crewPointAndDateFiltersIntersect() {
        var history = new CrewMovesPage(page).open().crew(data.crewA.getName());
        assertThat(history.rows()).hasCount(3);
        history.period(data.middle.plusDays(1), data.latest.minusDays(1));
        assertThat(history.rows()).hasCount(1);
        assertThat(history.rows().first()).containsText(data.pointB.getName());
        history.period(null, null);
        assertThat(history.rows()).hasCount(3);
        history.point(data.pointB.getName());
        assertThat(history.rows()).hasCount(1);
        history.period(data.first.minusDays(3), data.first.minusDays(1));
        assertThat(history.rows()).hasCount(0);
        history.period(null, null);
        assertThat(history.rows()).hasCount(1);
        history.crew("absent-" + data.root.getName());
        assertThat(history.rows()).hasCount(0);
        assertThat(page.getByTestId("crew-moves-empty")).isVisible();
        history.crew("").point("");
        assertThat(history.rows()).hasCount(4);
        history.attachScreenshot("TC-CMOV-UI-002 — combined filters and empty state");
    }

    @Test @TestCaseId("TC-CMOV-UI-003")
    @Description("Ignore latest sends {date: fromDate}, removes the handled crew, then acknowledges the sibling: tab count 3→1→0. Reload preserves zero, all-history retains four handled rows; sibling stays unchanged until its own action.")
    public void ignoreRefreshesBadgeAndRetainsProcessedHistory() throws SQLException {
        var sibling = data.managedUntil(data.crewB.getId());
        var history = new CrewMovesPage(page).open();
        history.ignore(0);
        assertThat(history.rows()).hasCount(1);
        assertThat(history.badge()).hasText("1");
        org.assertj.core.api.Assertions.assertThat(data.managedUntil(data.crewA.getId())).isEqualTo(data.latest);
        org.assertj.core.api.Assertions.assertThat(data.managedUntil(data.crewB.getId())).isEqualTo(sibling);
        history.ignore(0);
        assertThat(history.rows()).hasCount(0);
        assertThat(history.badge()).hasCount(0);
        history.open();
        assertThat(history.badge()).hasCount(0);
        history.showAll();
        assertThat(history.rows()).hasCount(4);
        assertThat(history.action(0, "ignore")).hasCount(0);
        history.attachScreenshot("TC-CMOV-UI-003 — handled history remains accessible");
    }

    @Test @TestCaseId("TC-CMOV-UI-004")
    @Description("Перемістити залишки on the older B row while crew is currently at A opens the real B issuance form, prefills 5 not A's 7, carries exact returnTo, and cancels back to history. No event is acknowledged.")
    public void relocationActionOpensPrefilledIssuanceForm() throws SQLException {
        seedPointStock();
        var before = data.managedUntil(data.crewA.getId());
        var history = new CrewMovesPage(page).open();
        history.relocate(1);
        page.waitForURL("**/relocation/create-output-fly-point?**");
        org.assertj.core.api.Assertions.assertThat(page.url()).contains("flyPointId=" + data.pointB.getId(), "prefillStock=1");
        history.assertReturnToHistory();
        new RelocationCreateOutputFlyPointPage(page).waitForLoaded().waitForPrefilledStock(resource.getName(), "5")
                .attachScreenshot("TC-CMOV-UI-004 — issuance form opened from movement");
        history.cancelForm();
        assertThat(history.rows()).hasCount(4);
        org.assertj.core.api.Assertions.assertThat(data.managedUntil(data.crewA.getId())).isEqualTo(before);
    }

    @Test @TestCaseId("TC-CMOV-UI-005")
    @Description("Incident on the older B row while crew is currently at A opens the real B incident form with exact returnTo and cancels back to history. Opening/cancelling does not acknowledge events.")
    public void incidentActionOpensCorrectPointForm() throws SQLException {
        seedPointStock();
        var before = data.managedUntil(data.crewA.getId());
        var history = new CrewMovesPage(page).open();
        history.incident(1);
        page.waitForURL("**/inventory/create-incident/" + data.pointB.getId() + "?**");
        history.assertReturnToHistory();
        new FlyPointIncidentPage(page).waitForLoaded()
                .selectFullStock(resource.getName())
                .attachScreenshot("TC-CMOV-UI-005 — incident form opened from movement");
        history.cancelForm();
        assertThat(history.rows()).hasCount(4);
        org.assertj.core.api.Assertions.assertThat(data.managedUntil(data.crewA.getId())).isEqualTo(before);
    }

    @Test @TestCaseId("TC-CMOV-UI-006")
    @Description("Відомий дефект: current tk-ui renders the counter only on the tab. Requirement: sidebar Точки вильоту must also display three new movement periods, including when another tab is selected.")
    public void sidebarShowsPendingMovementCount() {
        var history = new CrewMovesPage(page).open();
        assertThat(history.badge()).hasText("3");
        page.getByRole(AriaRole.TAB, new com.microsoft.playwright.Page.GetByRoleOptions().setName("Точки вильоту").setExact(true)).click();
        page.reload();
        assertThat(history.badge()).hasText("3");
        history.attachScreenshot("TC-CMOV-UI-006 — sidebar movement counter requirement");
        assertThat(history.sidebarLink()).isVisible();
        org.assertj.core.api.Assertions.assertThat(history.sidebarCount()).as("exact sidebar badge on another tab after reload").isEqualTo("3");
    }

    @Test @TestCaseId("TC-CMOV-UI-007")
    @Description("Fault injection limited to PUT managed-until: HTTP 500 displays an error, leaves row/actions/counter intact and does not change either crew watermark.")
    public void failedIgnoreKeepsEventPending() throws SQLException {
        var before = data.managedUntil(data.crewA.getId());
        var history = new CrewMovesPage(page).open();
        page.route("**/api/v1/crews/*/managed-until", route -> route.fulfill(
                new com.microsoft.playwright.Route.FulfillOptions().setStatus(500).setContentType("application/json").setBody("{}")));
        history.action(0, "ignore").click();
        assertThat(page.getByText("Не вдалося проігнорувати зміни", new com.microsoft.playwright.Page.GetByTextOptions().setExact(true))).isVisible();
        assertThat(history.rows()).hasCount(4);
        assertThat(history.badge()).hasText("3");
        org.assertj.core.api.Assertions.assertThat(data.managedUntil(data.crewA.getId())).isEqualTo(before);
        org.assertj.core.api.Assertions.assertThat(data.managedUntil(data.crewB.getId())).isEqualTo(before);
        history.attachScreenshot("TC-CMOV-UI-007 — failed ignore preserves pending event");
    }

    @Test @TestCaseId("TC-CMOV-UI-009")
    @Description("Відомий дефект: sidebar badge lifecycle 0→1→0 after a new owned synthetic history period and ignore. Tab count and API must agree; reload preserves state; sibling history/watermark unchanged. No source ingestion is simulated.")
    public void sidebarCounterFollowsNewEventAndIgnoreToZero() throws SQLException {
        data.setManagedUntil(data.crewA.getId(), data.latest);
        data.setManagedUntil(data.crewB.getId(), data.latest);
        var sibling = data.managedUntil(data.crewB.getId());
        var history = new CrewMovesPage(page).open();
        assertThat(history.badge()).hasCount(0);
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(history.sidebarCount()).as("zero has no badge").isEmpty();
        LocalDate day = data.databaseToday();
        data.replaceHistory(data.crewA, List.of(
                new Period(data.pointA, data.first.atStartOfDay(), day.atStartOfDay()),
                new Period(data.pointB, day.atStartOfDay(), LocalDate.of(2099, 12, 31).atStartOfDay())));
        history.open();
        assertThat(history.badge()).hasText("1");
        assertThat(history.action(0, "ignore")).isVisible();
        softly.assertThat(pendingCount()).isEqualTo(1);
        softly.assertThat(history.sidebarCount()).as("new movement sidebar badge").isEqualTo("1");
        history.open();
        assertThat(history.badge()).hasText("1");
        softly.assertThat(history.sidebarCount()).as("badge survives reload").isEqualTo("1");
        history.attachScreenshot("TC-CMOV-UI-009 — new event before ignore");
        history.ignore(0);
        assertThat(history.badge()).hasCount(0);
        assertThat(history.rows()).hasCount(0);
        softly.assertThat(pendingCount()).isZero();
        softly.assertThat(history.sidebarCount()).as("last event acknowledged").isEmpty();
        history.open().showAll();
        assertThat(history.rows()).hasCount(3);
        softly.assertThat(data.managedUntil(data.crewB.getId())).isEqualTo(sibling);
        softly.assertAll();
    }

    @Test @TestCaseId("TC-CMOV-UI-010")
    @Description("25 owned crew periods span two real UI pages. Next/previous preserve exact row contents and order; a crew-name filter resets page to 0. No duplicate/missing rows across the boundary; count remains 26 including sibling.")
    public void paginationAndFilteringPreserveHistory() throws SQLException {
        var start = data.databaseToday().minusDays(50);
        List<Period> periods = new ArrayList<>();
        for (int index = 0; index < 25; index++) {
            periods.add(new Period(index % 2 == 0 ? data.pointA : data.pointB,
                    start.plusDays(index).atStartOfDay(), index == 24
                    ? LocalDate.of(2099, 12, 31).atStartOfDay() : start.plusDays(index + 1).atStartOfDay()));
        }
        data.replaceHistory(data.crewA, periods);
        data.setManagedUntil(data.crewA.getId(), start.minusDays(1));
        var expected = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_MOVES, UserRole.ADMIN,
                Map.of("parentStorageId", data.root.getId(), "processed", false, "size", 100));
        org.assertj.core.api.Assertions.assertThat(expected.statusCode()).isEqualTo(200);
        List<Map<String, Object>> expectedRows = expected.jsonPath().getList("content");
        var history = new CrewMovesPage(page).open();
        assertThat(history.rows()).hasCount(20);
        var firstPage = history.rows().allTextContents();
        assertHistoryDates(history, expectedRows.subList(0, 20));
        assertThat(page.getByTestId("crew-moves-page-prev")).isDisabled();
        history.page(1);
        assertThat(history.rows()).hasCount(6);
        assertHistoryDates(history, expectedRows.subList(20, 26));
        assertThat(page.getByTestId("crew-moves-page-next")).isDisabled();
        history.page(0);
        assertThat(history.rows()).hasText(firstPage.toArray(String[]::new));
        history.page(1).crew(data.crewB.getName());
        assertThat(history.rows()).hasCount(1);
        assertThat(history.rows().first()).containsText(data.crewB.getName());
        // A one-page result has a page summary and no navigation arrows.
        assertThat(page.getByText("Сторінка 1 з 1")).isVisible();
        assertThat(page.getByTestId("crew-moves-page-prev")).hasCount(0);
        assertThat(page.getByTestId("crew-moves-page-next")).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(pendingCount()).isEqualTo(26);
        history.attachScreenshot("TC-CMOV-UI-010 — filter resets second page");
    }

    @Test @TestCaseId("TC-CMOV-UI-011")
    @Description("Unprocessed period without a fly-point has only Ignore; processed=null after removing an owned team mapping has no actions. Real API data, no mocked permissions or history responses; sibling remains actionable.")
    public void missingPositionAndTeamMappingRestrictActions() throws SQLException {
        data.replaceHistory(data.crewA, List.of(new Period(data.subUnit,
                data.latest.atStartOfDay(), LocalDate.of(2099, 12, 31).atStartOfDay())));
        var history = new CrewMovesPage(page).open();
        assertThat(history.rows()).hasCount(2);
        assertThat(history.action(0, "ignore")).isVisible();
        assertThat(history.action(0, "relocate")).hasCount(0);
        assertThat(history.action(0, "create-incident")).hasCount(0);
        data.removeTeamMapping(data.crewA.getId());
        history.open().showAll();
        assertThat(history.rows()).hasCount(2);
        assertThat(history.action(0, "ignore")).hasCount(0);
        assertThat(history.action(0, "relocate")).hasCount(0);
        assertThat(history.action(0, "create-incident")).hasCount(0);
        assertThat(history.action(1, "ignore")).isVisible();
        assertThat(history.badge()).hasText("1");
        history.attachScreenshot("TC-CMOV-UI-011 — unavailable row actions and actionable sibling");
    }

    @Test @TestCaseId("TC-CMOV-UI-012")
    @Description("An isolated real actor with location.read, crews.read and inventory.write-off.manage but no incident.create can open movement history and see Ignore/Relocate, while Incident is absent. No permissions are mocked; admin scenario provides positive control.")
    public void incidentActionRequiresActualCreatePermission() {
        users = new UserFixture(testContext, apiExecutor);
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(),
                List.of("location.read", "crews.read", "inventory.write-off.manage"));
        browserContext.clearCookies();
        injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()), sessionCookieDomain());
        injectWorkspaceView(actor.username(), data.root.getId());
        var history = new CrewMovesPage(page).open();
        assertThat(history.rows()).hasCount(4);
        assertThat(history.action(0, "ignore")).isVisible();
        assertThat(history.action(0, "relocate")).isVisible();
        assertThat(history.action(0, "create-incident")).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(pendingCount()).isEqualTo(3);
        history.attachScreenshot("TC-CMOV-UI-012 — actor without incident.create");
    }

    @Test @TestCaseId("TC-CMOV-UI-013")
    @Description("Current two-calendar UI rejects a reversed draft with disabled Apply and preserves committed filters. End-only and start-only intervals independently exclude records; resetting restores the crew history and leaves pending count unchanged.")
    public void calendarRejectsReversedDraftAndSupportsOpenIntervals() {
        var history = new CrewMovesPage(page).open().crew(data.crewA.getName());
        history.rejectReversedPeriod(data.latest, data.middle);
        assertThat(history.rows()).hasCount(3);
        history.period(null, data.first.plusDays(1));
        assertThat(history.rows()).hasCount(1);
        assertThat(history.rows().first()).containsText(data.first.format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")));
        history.period(data.latest.plusDays(1), null);
        assertThat(history.rows()).hasCount(1);
        assertThat(history.rows().first()).containsText(data.pointA.getName());
        history.period(null, null);
        assertThat(history.rows()).hasCount(3);
        org.assertj.core.api.Assertions.assertThat(pendingCount()).isEqualTo(3);
        history.attachScreenshot("TC-CMOV-UI-013 — independent open date intervals and reset");
    }

    private void assertHistoryDates(CrewMovesPage history, List<Map<String, Object>> expected) {
        var display = java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy");
        for (int index = 0; index < expected.size(); index++) {
            var row = history.rows().nth(index);
            assertThat(row).containsText(LocalDate.parse((String) expected.get(index).get("fromDate")).format(display));
            assertThat(row).containsText((String) expected.get(index).get("positionName"));
        }
    }

    private long pendingCount() {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_UNPROCESSED_MOVES_COUNT,
                UserRole.ADMIN, Map.of("parentStorageId", data.root.getId()));
        org.assertj.core.api.Assertions.assertThat(response.statusCode()).isEqualTo(200);
        return Long.parseLong(response.asString());
    }

    private void seedPointStock() {
        resources = new ResourceFixture(testContext, apiExecutor);
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
        resource = resources.createUniqueResource("crew-moves-form-");
        var inventory = new InventoryFixture(testContext, apiExecutor);
        inventory.resetResourceStock(data.pointA.getId(), resource.getId(), 7, UserRole.ADMIN);
        inventory.resetResourceStock(data.pointB.getId(), resource.getId(), 5, UserRole.ADMIN);
    }
}
