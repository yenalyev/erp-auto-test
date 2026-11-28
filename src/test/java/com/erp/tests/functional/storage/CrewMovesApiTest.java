package com.erp.tests.functional.storage;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.enums.BusinessRole;
import com.erp.fixtures.CrewMovesFixture;
import com.erp.fixtures.UserFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.config.LocalFixtureEnvironment;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDateTime;
import com.erp.fixtures.CrewMovesFixture.Period;
import org.assertj.core.api.SoftAssertions;
import static org.assertj.core.api.Assertions.assertThat;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

@Epic("Crews")
@Feature("Crew movement history")
public class CrewMovesApiTest extends StorageApiTestBase {
    private CrewMovesFixture data;
    private UserFixture users;
    private ResourceFixture resources;
    private ResourceResponse resource;

    @BeforeMethod
    public void prepareHistory() throws SQLException {
        if (!LocalFixtureEnvironment.allows("dev")) {
            throw new SkipException("Synthetic crew history requires dev or an isolated local worker");
        }
        var database = getDbHelper();
        if (database == null) throw new SkipException("Requires use.database=true for isolated historical periods");
        data = new CrewMovesFixture(database, storageFixture);
        data.prepare(ConfigProvider.getPrimaryTestLocationId());
    }

    @AfterMethod(alwaysRun = true)
    public void removeSyntheticHistory() throws SQLException {
        try {
            if (users != null) users.deactivateTrackedUsers();
            if (resource != null && data != null) {
                var inventory = new InventoryFixture(testContext, apiExecutor);
                inventory.clearStock(data.pointA.getId());
                inventory.clearStock(data.pointB.getId());
                resources.deactivate(UserRole.ADMIN, resource.getId());
            }
        } finally {
            resource = null;
            if (data != null) { try { data.close(); } finally { data = null; } }
        }
    }

    @Test @TestCaseId("TC-CMOV-API-001")
    @Description("GET /crews/moves: storage_a snapshots merge consecutive identical parents; A→B→A remains three periods. Fixture tests the history query, not source ingestion.")
    public void mergesSameParentSnapshotsAndPreservesReturnMovement() {
        Response response = history(Map.of());
        response.then().body(matchesJsonSchemaInClasspath("schemas/crews/crew-moves-page-schema.json"));
        assertThat(response.jsonPath().getInt("page.totalElements")).isEqualTo(4);
        var rows = rows(response);
        assertThat(rows).extracting(r -> ((Number) r.get("crewId")).longValue())
                .containsExactly(data.crewA.getId(), data.crewA.getId(), data.crewA.getId(), data.crewB.getId());
        assertThat(rows.subList(0, 3)).extracting(r -> r.get("positionName"))
                .containsExactly(data.pointA.getName(), data.pointB.getName(), data.pointA.getName());
        assertThat(rows.subList(0, 3)).extracting(r -> r.get("fromDate"))
                .containsExactly(data.latest.toString(), data.middle.toString(), data.first.toString());
        assertThat(rows.subList(0, 3)).extracting(r -> r.get("processed"))
                .containsExactly(false, false, true);
    }

    @Test @TestCaseId("TC-CMOV-API-002")
    @Description("Client filters crewName/flyPointName are case-insensitive substrings; date interval uses inclusive overlap, combined filters intersect; absent match is an empty page.")
    public void filtersByCrewPointAndInclusiveOverlappingDates() {
        assertThat(rows(history(Map.of("crewName", data.crewA.getName().toUpperCase())))).hasSize(3);
        assertThat(rows(history(Map.of("flyPointName", data.pointB.getName().toUpperCase())))).hasSize(2);
        assertThat(rows(history(Map.of("crewName", data.crewA.getName().substring(2, data.crewA.getName().length() - 2).toUpperCase()))))
                .hasSize(3).allSatisfy(r -> assertThat(((Number) r.get("crewId")).longValue()).isEqualTo(data.crewA.getId()));
        assertThat(rows(history(Map.of("flyPointName", data.pointB.getName().substring(2, data.pointB.getName().length() - 2).toUpperCase()))))
                .hasSize(2).allSatisfy(r -> assertThat(((Number) r.get("positionId")).longValue()).isEqualTo(data.pointB.getId()));
        var combined = rows(history(Map.of("crewName", data.crewA.getName(),
                "flyPointName", data.pointB.getName(), "fromDate", data.middle.plusDays(1).toString(),
                "toDate", data.latest.minusDays(1).toString())));
        assertThat(combined).hasSize(1);
        assertThat(combined.getFirst().get("positionName")).isEqualTo(data.pointB.getName());
        // At a shared boundary both neighboring intervals overlap.
        assertThat(rows(history(Map.of("crewName", data.crewA.getName(), "fromDate", data.middle.toString(),
                "toDate", data.middle.toString())))).hasSize(2);
        assertThat(rows(history(Map.of("crewName", "absent-" + data.root.getName())))).isEmpty();
        assertThat(rows(history(Map.of("toDate", data.first.minusDays(1).toString())))).isEmpty();
        assertThat(count()).isEqualTo(3);
    }

    @Test @TestCaseId("TC-CMOV-API-003")
    @Description("The client defaults processed=false: select crews with pending changes and keep their processed history as context. Counter counts periods, not crews.")
    public void pendingFilterSelectsCrewsAndRetainsTheirWholeHistory() {
        assertThat(rows(history(Map.of("processed", false)))).hasSize(4);
        assertThat(rows(history(Map.of("processed", true)))).isEmpty();
        assertThat(count()).isEqualTo(3);
        assertThat(rows(history(Map.of("parentStorageId", data.pointA.getId()))))
                .hasSize(3).allSatisfy(r -> assertThat(((Number) r.get("crewId")).longValue()).isEqualTo(data.crewA.getId()));
    }

    @Test @TestCaseId("TC-CMOV-API-004")
    @Description("GET /crews/moves page/size partitions a deterministic crew-name/date-desc sequence without duplicate or missing periods.")
    public void paginationPreservesStableHistoryOrder() {
        var all = rows(history(Map.of()));
        var firstPage = history(Map.of("page", 0, "size", 2));
        var secondPage = history(Map.of("page", 1, "size", 2));
        assertThat(firstPage.jsonPath().getInt("page.totalPages")).isEqualTo(2);
        assertThat(rows(firstPage)).containsExactlyElementsOf(all.subList(0, 2));
        assertThat(rows(secondPage)).containsExactlyElementsOf(all.subList(2, 4));
        assertThat(rows(history(Map.of("page", 2, "size", 2)))).isEmpty();
    }

    @Test @TestCaseId("TC-CMOV-API-005")
    @Description("Client PUT /crews/{id}/managed-until body {date: row.fromDate}: ignore through middle, replay, then latest. Count decreases 3→2→2→1; sibling crew/history and actual storage parents stay unchanged.")
    public void ignoreThroughDateIsIdempotentAndIsolated() throws SQLException {
        resources = new ResourceFixture(testContext, apiExecutor);
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
        resource = resources.createUniqueResource("crew-moves-ignore-");
        var inventory = new InventoryFixture(testContext, apiExecutor);
        inventory.resetResourceStock(data.pointA.getId(), resource.getId(), 7, UserRole.ADMIN);
        inventory.resetResourceStock(data.pointB.getId(), resource.getId(), 5, UserRole.ADMIN);
        var sibling = rows(history(Map.of("crewName", data.crewB.getName())));
        var siblingDate = data.managedUntil(data.crewB.getId());
        assertThat(ignore(Map.of("date", data.middle.toString())).statusCode()).isEqualTo(200);
        assertThat(count()).isEqualTo(2);
        assertThat(data.managedUntil(data.crewA.getId())).isEqualTo(data.middle);
        assertThat(ignore(Map.of("date", data.middle.toString())).statusCode()).isEqualTo(200);
        assertThat(count()).isEqualTo(2);
        assertThat(ignore(Map.of("date", data.latest.toString())).statusCode()).isEqualTo(200);
        assertThat(count()).isEqualTo(1);
        assertThat(rows(history(Map.of("processed", false)))).containsExactlyElementsOf(sibling);
        assertThat(rows(history(Map.of("crewName", data.crewA.getName(), "processed", true))))
                .hasSize(3).allSatisfy(r -> assertThat(r.get("processed")).isEqualTo(true));
        assertThat(data.managedUntil(data.crewB.getId())).isEqualTo(siblingDate);
        assertThat(rows(history(Map.of("crewName", data.crewB.getName())))).isEqualTo(sibling);
        assertThat(storageFixture.getById(UserRole.ADMIN, data.crewA.getId()).getParent().getId()).isEqualTo(data.pointA.getId());
        assertThat(storageFixture.getById(UserRole.ADMIN, data.crewB.getId()).getParent().getId()).isEqualTo(data.pointB.getId());
        assertThat(inventory.getResourceStock(data.pointA.getId(), resource.getId(), UserRole.ADMIN)).isEqualTo(7);
        assertThat(inventory.getResourceStock(data.pointB.getId(), resource.getId(), UserRole.ADMIN)).isEqualTo(5);
    }

    @DataProvider public Object[][] invalidDates() {
        Map<String, Object> nullDate = new HashMap<>(); nullDate.put("date", null);
        return new Object[][] {{Map.of()}, {nullDate}, {Map.of("date", "invalid")}, {Map.of("date", "2026-02-30")}};
    }

    @Test(dataProvider = "invalidDates") @TestCaseId("TC-CMOV-API-006")
    @Description("PUT managed-until rejects missing/null/malformed/impossible date with 400, without changing either crew or pending count.")
    public void invalidIgnoreIsAtomic(Map<String, Object> body) throws SQLException {
        var beforeA = data.managedUntil(data.crewA.getId());
        var beforeB = data.managedUntil(data.crewB.getId());
        assertThat(ignore(body).statusCode()).isEqualTo(400);
        assertThat(data.managedUntil(data.crewA.getId())).isEqualTo(beforeA);
        assertThat(data.managedUntil(data.crewB.getId())).isEqualTo(beforeB);
        assertThat(count()).isEqualTo(3);
    }

    @Test @TestCaseId("TC-CMOV-API-007")
    @Description("Unknown crew returns 404 for {date}; existing histories and counts remain unchanged.")
    public void unknownCrewDoesNotAcknowledgeOtherEvents() {
        var before = rows(history(Map.of()));
        assertThat(apiExecutor.execute(ApiEndpointDefinition.CREW_PUT_MANAGED_UNTIL, UserRole.ADMIN,
                Map.of("date", data.latest.toString()), Long.MAX_VALUE).statusCode()).isEqualTo(404);
        assertThat(rows(history(Map.of()))).isEqualTo(before);
        assertThat(count()).isEqualTo(3);
    }

    @Test @TestCaseId("TC-CMOV-API-008")
    @Description("Anonymous requests to history/count/managed-until are denied; 5xx or a login HTML page are not accepted as authorization enforcement.")
    public void anonymousCannotReadOrAcknowledgeMoves() throws SQLException {
        for (var endpoint : List.of(ApiEndpointDefinition.CREW_GET_MOVES, ApiEndpointDefinition.CREW_GET_UNPROCESSED_MOVES_COUNT)) {
            var response = apiExecutor.executeWithQueryParams(endpoint, UserRole.ANONYMOUS, Map.of("parentStorageId", data.root.getId()));
            assertThat(response.statusCode()).isIn(401, 403);
        }
        assertThat(apiExecutor.execute(ApiEndpointDefinition.CREW_PUT_MANAGED_UNTIL, UserRole.ANONYMOUS,
                Map.of("date", data.latest.toString()), data.crewA.getId()).statusCode()).isIn(401, 403);
        assertThat(data.managedUntil(data.crewA.getId())).isEqualTo(data.first.plusDays(5));
        assertThat(count()).isEqualTo(3);
    }

    @Test @TestCaseId("TC-CMOV-API-012")
    @Description("A keeper granted only an unrelated owned unit cannot read another unit's history/count or acknowledge its crew. A keeper granted the target unit can read and acknowledge; unrelated crew is unchanged.")
    public void scopedPermissionsProtectHistoryCounterAndIgnore() throws SQLException {
        users = new UserFixture(testContext, apiExecutor);
        var foreign = storageFixture.createUnitStorage(ConfigProvider.getPrimaryTestLocationId(), "moves-unrelated-");
        var outsider = users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.UNIT_KOMIRNIK, List.of(foreign));
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, outsider.username(), outsider.password());
        for (var endpoint : List.of(ApiEndpointDefinition.CREW_GET_MOVES, ApiEndpointDefinition.CREW_GET_UNPROCESSED_MOVES_COUNT)) {
            assertThat(apiExecutor.executeWithQueryParams(endpoint, UserRole.DYNAMIC_LOCATION_OWNER,
                    Map.of("parentStorageId", data.root.getId())).statusCode()).isEqualTo(403);
        }
        assertThat(apiExecutor.execute(ApiEndpointDefinition.CREW_PUT_MANAGED_UNTIL, UserRole.DYNAMIC_LOCATION_OWNER,
                Map.of("date", data.latest.toString()), data.crewA.getId()).statusCode()).isEqualTo(403);
        assertThat(count()).isEqualTo(3);
        var keeper = users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.UNIT_KOMIRNIK, List.of(data.root));
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, keeper.username(), keeper.password());
        assertThat(apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_MOVES, UserRole.DYNAMIC_LOCATION_OWNER,
                Map.of("parentStorageId", data.root.getId())).statusCode()).isEqualTo(200);
        assertThat(apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_UNPROCESSED_MOVES_COUNT, UserRole.DYNAMIC_LOCATION_OWNER,
                Map.of("parentStorageId", data.root.getId())).statusCode()).isEqualTo(200);
        assertThat(apiExecutor.execute(ApiEndpointDefinition.CREW_PUT_MANAGED_UNTIL, UserRole.DYNAMIC_LOCATION_OWNER,
                Map.of("date", data.latest.toString()), data.crewA.getId()).statusCode()).isEqualTo(200);
        assertThat(count()).isEqualTo(1);
        assertThat(data.managedUntil(data.crewB.getId())).isEqualTo(data.first.plusDays(5));
    }

    @Test @TestCaseId("TC-CMOV-API-013")
    @Description("Owned storage_a seam: three A→B→A periods at distinct hours of one database day remain three pending periods. No tie order is assumed after API date truncation; sibling history is unchanged.")
    public void sameDayReturnKeepsEveryMovement() throws SQLException {
        var day = data.databaseToday();
        var sibling = rows(history(Map.of("crewName", data.crewB.getName())));
        data.setManagedUntil(data.crewA.getId(), day.minusDays(1));
        data.replaceHistory(data.crewA, List.of(
                new Period(data.pointA, day.atTime(8, 0), day.atTime(10, 0)),
                new Period(data.pointB, day.atTime(10, 0), day.atTime(12, 0)),
                new Period(data.pointA, day.atTime(12, 0), openEnd())));
        var moves = rows(history(Map.of("crewName", data.crewA.getName())));
        assertThat(moves).hasSize(3);
        assertThat(moves).extracting(r -> ((Number) r.get("positionId")).longValue())
                .containsExactlyInAnyOrder(data.pointA.getId(), data.pointB.getId(), data.pointA.getId());
        assertThat(moves).allSatisfy(r -> {
            assertThat(r.get("fromDate")).isEqualTo(day.toString());
            assertThat(r.get("processed")).isEqualTo(false);
        });
        assertThat(count()).isEqualTo(4);
        assertThat(rows(history(Map.of("crewName", data.crewB.getName())))).isEqualTo(sibling);
    }

    @Test @TestCaseId("TC-CMOV-API-014")
    @Description("Відомий дефект: PUT {date: today} acknowledges existing history; a later same-day movement must be pending and increase count again. Current date-only watermark can suppress it. Synthetic history seam, sibling unchanged.")
    public void movementAfterSameDayIgnoreBecomesUnreadAgain() throws SQLException {
        var day = data.databaseToday();
        var sibling = rows(history(Map.of("crewName", data.crewB.getName())));
        data.setManagedUntil(data.crewA.getId(), day.minusDays(1));
        data.replaceHistory(data.crewA, List.of(
                new Period(data.pointA, day.minusDays(1).atTime(8, 0), day.atTime(8, 0)),
                new Period(data.pointB, day.atTime(8, 0), openEnd())));
        assertThat(count()).isEqualTo(2);
        assertThat(ignore(Map.of("date", day.toString())).statusCode()).isEqualTo(200);
        assertThat(count()).isEqualTo(1);
        data.replaceHistory(data.crewA, List.of(
                new Period(data.pointA, day.minusDays(1).atTime(8, 0), day.atTime(8, 0)),
                new Period(data.pointB, day.atTime(8, 0), day.atTime(16, 0)),
                new Period(data.pointA, day.atTime(16, 0), openEnd())));
        var after = rows(history(Map.of("crewName", data.crewA.getName())));
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(after).hasSize(3);
        softly.assertThat(after.stream().filter(r -> "2099-12-31".equals(r.get("toDate"))).toList())
                .singleElement().satisfies(r -> softly.assertThat(r.get("processed")).as("new same-day period").isEqualTo(false));
        softly.assertThat(count()).as("sibling + new event").isEqualTo(2);
        softly.assertThat(rows(history(Map.of("crewName", data.crewB.getName())))).isEqualTo(sibling);
        softly.assertAll();
    }

    @Test @TestCaseId("TC-CMOV-API-015")
    @Description("Відомий дефект: the actual DEFAULT watermark current_date must not suppress a newly recorded move today. Own team mapping only; history seam begins at yesterday's point A and moves to B today.")
    public void defaultWatermarkDoesNotHideTodaysNewMovement() throws SQLException {
        var day = data.databaseToday();
        var sibling = rows(history(Map.of("crewName", data.crewB.getName())));
        data.useDefaultManagedUntil(data.crewA.getId());
        assertThat(data.managedUntil(data.crewA.getId())).isEqualTo(day);
        data.replaceHistory(data.crewA, List.of(
                new Period(data.pointA, day.minusDays(1).atTime(8, 0), day.atTime(9, 0)),
                new Period(data.pointB, day.atTime(9, 0), openEnd())));
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(rows(history(Map.of("crewName", data.crewA.getName()))).stream()
                        .filter(r -> day.toString().equals(r.get("fromDate"))).toList())
                .singleElement().satisfies(r -> softly.assertThat(r.get("processed")).isEqualTo(false));
        softly.assertThat(count()).isEqualTo(2);
        softly.assertThat(rows(history(Map.of("crewName", data.crewB.getName())))).isEqualTo(sibling);
        softly.assertAll();
    }

    @Test @TestCaseId("TC-CMOV-API-016")
    @Description("Відомий дефект: a stale client PUT {date: middle} after successful {date: latest} must not reintroduce acknowledged notifications. Server currently assigns the older watermark directly; sibling must remain unchanged.")
    public void staleIgnoreCannotReopenAcknowledgedEvents() throws SQLException {
        var sibling = rows(history(Map.of("crewName", data.crewB.getName())));
        assertThat(ignore(Map.of("date", data.latest.toString())).statusCode()).isEqualTo(200);
        assertThat(count()).isEqualTo(1);
        assertThat(ignore(Map.of("date", data.middle.toString())).statusCode()).isEqualTo(200);
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(data.managedUntil(data.crewA.getId())).isEqualTo(data.latest);
        softly.assertThat(count()).isEqualTo(1);
        softly.assertThat(rows(history(Map.of("crewName", data.crewA.getName()))))
                .allSatisfy(r -> assertThat(r.get("processed")).isEqualTo(true));
        softly.assertThat(rows(history(Map.of("crewName", data.crewB.getName())))).isEqualTo(sibling);
        softly.assertAll();
    }

    @Test @TestCaseId("TC-CMOV-API-017")
    @Description("One-sided fromDate and toDate select overlapping periods independently, without changing pending count or sibling history. A nonexistent point combined with a valid crew returns empty.")
    public void openEndedDateFiltersAreIndependentAndReadOnly() {
        var sibling = rows(history(Map.of("crewName", data.crewB.getName())));
        assertThat(rows(history(Map.of("fromDate", data.latest.plusDays(1).toString())))).hasSize(2)
                .allSatisfy(r -> assertThat(r.get("fromDate")).isEqualTo(data.latest.toString()));
        assertThat(rows(history(Map.of("toDate", data.first.plusDays(1).toString())))).singleElement()
                .satisfies(r -> assertThat(r.get("fromDate")).isEqualTo(data.first.toString()));
        assertThat(rows(history(Map.of("crewName", data.crewA.getName(), "flyPointName", "absent-" + data.root.getName())))).isEmpty();
        assertThat(count()).isEqualTo(3);
        assertThat(rows(history(Map.of("crewName", data.crewB.getName())))).isEqualTo(sibling);
    }

    private LocalDateTime openEnd() { return java.time.LocalDate.of(2099, 12, 31).atStartOfDay(); }

    private Response ignore(Map<String, Object> body) {
        return apiExecutor.execute(ApiEndpointDefinition.CREW_PUT_MANAGED_UNTIL, UserRole.ADMIN, body, data.crewA.getId());
    }
    private long count() {
        Response response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_UNPROCESSED_MOVES_COUNT,
                UserRole.ADMIN, Map.of("parentStorageId", data.root.getId()));
        assertThat(response.statusCode()).isEqualTo(200);
        return Long.parseLong(response.asString());
    }
    private Response history(Map<String, ?> extra) {
        Map<String, Object> query = new HashMap<>(Map.of("parentStorageId", data.root.getId(), "size", 100));
        query.putAll(extra);
        Response response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_MOVES, UserRole.ADMIN, query);
        assertThat(response.statusCode()).as("crew history").isEqualTo(200);
        return response;
    }
    private List<Map<String, Object>> rows(Response response) { return response.jsonPath().getList("content"); }
}
