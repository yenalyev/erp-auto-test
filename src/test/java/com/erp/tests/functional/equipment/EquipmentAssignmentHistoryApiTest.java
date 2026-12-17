package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.EquipmentStatus;
import com.erp.enums.UserRole;
import com.erp.fixtures.AccessFixture;
import com.erp.fixtures.EquipmentRestoreHistoryFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.request.EquipmentAssignmentRequest;
import com.erp.models.response.EquipmentHistoryResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.time.LocalDate;
import java.time.Instant;
import java.time.ZoneId;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment")
@Feature("CPMA-1235 Equipment assignment history")
public class EquipmentAssignmentHistoryApiTest extends BaseFunctionalTest {
    private EquipmentRestoreHistoryFixture fixture;
    private EquipmentRestoreHistoryFixture isolatedFixture;
    private UserFixture users;
    private String readerId;
    private boolean readerBound;

    @BeforeMethod(alwaysRun = true)
    public void prepareAssignmentHistory() {
        fixture = new EquipmentRestoreHistoryFixture(testContext, apiExecutor);
        fixture.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupAssignmentHistory() {
        try {
            if (readerBound) {
                apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR);
                readerBound = false;
            }
            if (users != null) {
                users.deactivateTrackedUsers();
                if (readerId != null) assertThat(users.getUser(UserRole.ADMIN, readerId).isEnabled()).isFalse();
            }
        } finally {
            try {
                if (isolatedFixture != null) isolatedFixture.cleanup();
            } finally {
                if (fixture != null) fixture.cleanup();
                isolatedFixture = null;
                users = null;
                readerId = null;
            }
        }
    }

    @Test(groups = {"equipment-assignment-history", "equipment-assignment-access", "equipment-assignment-api"})
    @TestCaseId("TC-EQ-AH-API-003")
    @Description("A freshly provisioned reader has equipment.read only on a fixture-created source. "
            + "GET global history includes its ASSIGNED/RETURNED and excludes an independently created location. "
            + "Reader assignment writes and anonymous reads are denied without changing either unit or history.")
    public void assignmentHistoryRespectsLocationAccess() {
        isolatedFixture = new EquipmentRestoreHistoryFixture(testContext, apiExecutor);
        isolatedFixture.prepare();
        var unit = fixture.create("reader-visible");
        var isolated = isolatedFixture.create("reader-hidden");
        assertThat(fixture.assign(unit.getId(), fixture.marker).statusCode()).isEqualTo(200);
        assertThat(fixture.returnItem(unit.getId(), fixture.marker).statusCode()).isEqualTo(200);
        assertThat(isolatedFixture.assign(isolated.getId(), isolatedFixture.marker).statusCode()).isEqualTo(200);
        assertThat(isolatedFixture.returnItem(isolated.getId(), isolatedFixture.marker).statusCode()).isEqualTo(200);
        var visibleHistory = fixture.history(unit.getId());
        var hiddenHistory = isolatedFixture.history(isolated.getId());
        var visibleState = fixture.item(unit.getId());
        var hiddenState = isolatedFixture.item(isolated.getId());

        users = new UserFixture(testContext, apiExecutor);
        var reader = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        readerId = reader.userId();
        var access = new AccessFixture(testContext, apiExecutor);
        access.ensureGrants(readerId, List.of(), List.of("equipment.read", "location.read"),
                GrantScopeKind.LOCATION, fixture.source);
        assertThat(access.hasEffectivePermission(readerId, "equipment.read", fixture.source)).isTrue();
        assertThat(access.hasEffectivePermission(readerId, "equipment.read", isolatedFixture.source)).isFalse();
        assertThat(access.hasEffectivePermission(readerId, "equipment.update", fixture.source)).isFalse();
        readerBound = true;
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR, reader.username(), reader.password());
        var today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
        Map<String, Object> dates = Map.of("fromDate", today.minusDays(1).toString(), "toDate", today.plusDays(1).toString());
        Allure.step("Scoped reader бачить лише історію доступної локації", () -> {
            var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_GET_HISTORY,
                    UserRole.DYNAMIC_GLOBAL_ACTOR, dates);
            assertThat(response.statusCode()).isEqualTo(200);
            Allure.addAttachment("Scoped assignment history", "application/json", response.asString(), ".json");
            assertThat(response.jsonPath().getList(".", EquipmentHistoryResponse.class))
                    .containsExactlyInAnyOrderElementsOf(visibleHistory);
            var own = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_UNIT_HISTORY,
                    UserRole.DYNAMIC_GLOBAL_ACTOR, null, unit.getId());
            assertThat(own.statusCode()).isEqualTo(200);
            assertThat(own.jsonPath().getList(".", EquipmentHistoryResponse.class))
                    .containsExactlyInAnyOrderElementsOf(visibleHistory);
        });
        Allure.step("Прямі assignment writes reader та anonymous reads відхилені", () -> {
            var body = EquipmentAssignmentRequest.builder().assigneeId(fixture.employee).note(fixture.marker).build();
            assertThat(apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_POST_ASSIGNMENT,
                    UserRole.DYNAMIC_GLOBAL_ACTOR, body, unit.getId()).statusCode()).isEqualTo(403);
            assertThat(apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_PUT_ASSIGNMENT_RETURN,
                    UserRole.DYNAMIC_GLOBAL_ACTOR, Map.of("note", fixture.marker), unit.getId()).statusCode()).isEqualTo(403);
            assertThat(apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_GET_HISTORY,
                    UserRole.ANONYMOUS, dates).statusCode()).isIn(401, 403);
            assertThat(apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_UNIT_HISTORY,
                    UserRole.ANONYMOUS, null, unit.getId()).statusCode()).isIn(401, 403);
        });
        assertThat(fixture.item(unit.getId())).usingRecursiveComparison().isEqualTo(visibleState);
        assertThat(isolatedFixture.item(isolated.getId())).usingRecursiveComparison().isEqualTo(hiddenState);
        assertThat(fixture.history(unit.getId())).containsExactlyInAnyOrderElementsOf(visibleHistory);
        assertThat(isolatedFixture.history(isolated.getId())).containsExactlyInAnyOrderElementsOf(hiddenHistory);
    }

    @Test(groups = {"equipment-assignment-history", "equipment-assignment-access", "equipment-assignment-api"})
    @TestCaseId("TC-EQ-AH-API-001")
    @Description("POST {assigneeId,note} and PUT {note}. Each transition adds exactly one shared history event with the correct employee and note. Prior events, sibling equipment and sibling location remain unchanged.")
    public void assignmentAndReturnShareOneHistory() {
        var unit = fixture.create("assignment-history");
        var control = fixture.create("control");
        Long id = unit.getId();
        var before = fixture.history(id);
        assertThat(before).extracting(EquipmentHistoryResponse::getOperation).contains("ADDED");
        var controlHistory = fixture.history(control.getId());
        var otherLocation = fixture.globalHistory(fixture.target);
        String assignmentNote = fixture.marker + " видано";
        String returnNote = fixture.marker + " повернуто";

        Allure.step("Закріпити обладнання за співробітником", () -> {
            assertThat(fixture.assign(id, assignmentNote).statusCode()).isEqualTo(200);
            assertThat(fixture.item(id).getStatus()).isEqualTo(EquipmentStatus.ASSIGNED);
        });
        var assignedHistory = fixture.history(id);
        assertTransition(before, assignedHistory, id, "ASSIGNED", assignmentNote);
        Allure.step("Повернути обладнання та повторно прочитати історію", () -> {
            assertThat(fixture.returnItem(id, returnNote).statusCode()).isEqualTo(200);
            assertThat(fixture.item(id).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        });
        var returnedHistory = fixture.history(id);
        assertTransition(assignedHistory, returnedHistory, id, "RETURNED", returnNote);
        assertThat(forUnit(fixture.globalHistory(fixture.rootId()), id))
                .containsExactlyInAnyOrderElementsOf(returnedHistory);
        assertThat(fixture.globalHistory(fixture.target)).containsExactlyInAnyOrderElementsOf(otherLocation);
        assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        assertThat(fixture.history(control.getId())).containsExactlyInAnyOrderElementsOf(controlHistory);
    }

    @Test(groups = {"equipment-assignment-history", "equipment-assignment-api"})
    @TestCaseId("TC-EQ-AH-API-002")
    @Description("Two authenticated overlapping PUT {note} requests from one ASSIGNED snapshot must produce only one RETURNED event in both views; the saved note belongs to a successful request. "
            + "Відомий дефект dev 2026-12-16 r1: HTTP 200/200 створили два RETURNED з різними примітками замість одного; збережено failing assert очікуваного інваріанта.")
    public void concurrentReturnCreatesOneHistoryEvent() throws Exception {
        // Bounded fresh snapshots reduce the chance of missing a race. Stop on the first violation.
        for (int round = 1; round <= 3; round++) {
            verifyConcurrentReturn(round);
        }
    }

    private void verifyConcurrentReturn(int round) throws Exception {
        var unit = fixture.create("concurrent-return-" + round);
        var control = fixture.create("control");
        Long id = unit.getId();
        var controlHistory = fixture.history(control.getId());
        assertThat(fixture.assign(id, fixture.marker + " видано").statusCode()).isEqualTo(200);
        assertThat(fixture.item(id).getStatus()).isEqualTo(EquipmentStatus.ASSIGNED);
        var before = fixture.history(id);
        assertThat(before).extracting(EquipmentHistoryResponse::getOperation)
                .containsExactlyInAnyOrder("ADDED", "ASSIGNED");
        var beforeLocation = fixture.globalHistory(fixture.source);
        var otherLocation = fixture.globalHistory(fixture.target);
        var assigned = fixture.detail(id);
        assertThat(((Map<?, ?>) assigned.get("currentAssignee")).get("id").toString())
                .isEqualTo(fixture.employee.toString());
        apiExecutor.sessionCookies(UserRole.ADMIN); // Warm authentication before releasing either worker.
        var start = new CyclicBarrier(2);
        List<ReturnAttempt> attempts;
        Allure.step("Одночасно надіслати повернення зі спільного ASSIGNED snapshot, раунд " + round);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var first = pool.submit(() -> returnAtBarrier(id, "A", start));
            var second = pool.submit(() -> returnAtBarrier(id, "B", start));
            attempts = List.of(first.get(60, TimeUnit.SECONDS), second.get(60, TimeUnit.SECONDS));
        }
        Allure.addAttachment("Assignment return overlap round " + round, attempts.toString());
        var successfulNotes = attempts.stream().filter(a -> a.status() == 200).map(ReturnAttempt::note).toList();
        var after = fixture.history(id);
        var locationAfter = fixture.globalHistory(fixture.source);
        var newEvents = after.stream().filter(row -> !before.contains(row)).toList();
        var soft = new SoftAssertions();
        soft.assertThat(Math.max(attempts.get(0).started(), attempts.get(1).started()))
                .as("Client request overlap")
                .isLessThan(Math.min(attempts.get(0).finished(), attempts.get(1).finished()));
        soft.assertThat(attempts).extracting(ReturnAttempt::status).contains(200)
                .allMatch(status -> Set.of(200, 400, 409).contains(status));
        soft.assertThat(newEvents).extracting(EquipmentHistoryResponse::getComment)
                .hasSize(1).allMatch(successfulNotes::contains);
        soft.assertThat(after).containsAll(before).hasSize(before.size() + 1);
        soft.assertThat(newEvents).extracting(EquipmentHistoryResponse::getOperation).containsExactly("RETURNED");
        soft.assertThat(locationAfter).containsAll(beforeLocation).hasSize(beforeLocation.size() + 1);
        soft.assertThat(forUnit(locationAfter, id))
                .containsExactlyInAnyOrderElementsOf(after);
        soft.assertThat(fixture.globalHistory(fixture.target)).containsExactlyInAnyOrderElementsOf(otherLocation);
        soft.assertThat(fixture.item(id).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        soft.assertThat(fixture.detail(id).get("currentAssignee")).isNull();
        soft.assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        soft.assertThat(fixture.history(control.getId())).containsExactlyInAnyOrderElementsOf(controlHistory);
        soft.assertAll();
        assertClosedAssignment(id);
    }

    @Test(groups = {"equipment-assignment-history", "equipment-assignment-api"})
    @TestCaseId("TC-EQ-AH-API-004")
    @Description("Two overlapping PUT {note:A}/{note:B} for DIFFERENT assigned units in one owned location both succeed. Each unit gains one RETURNED, notes remain isolated, the control unit and other location are unchanged.")
    public void concurrentReturnsOfDifferentUnitsRemainIsolated() throws Exception {
        var first = fixture.create("parallel-A");
        var second = fixture.create("parallel-B");
        var control = fixture.create("parallel-control");
        assertThat(fixture.assign(first.getId(), fixture.marker).statusCode()).isEqualTo(200);
        assertThat(fixture.assign(second.getId(), fixture.marker).statusCode()).isEqualTo(200);
        var beforeFirst = fixture.history(first.getId());
        var beforeSecond = fixture.history(second.getId());
        var beforeControl = fixture.history(control.getId());
        var beforeLocation = fixture.globalHistory(fixture.source);
        var otherLocation = fixture.globalHistory(fixture.target);
        apiExecutor.sessionCookies(UserRole.ADMIN);
        var barrier = new CyclicBarrier(2);
        List<ReturnAttempt> attempts;
        try (var pool = Executors.newFixedThreadPool(2)) {
            var a = pool.submit(() -> returnAtBarrier(first.getId(), "A", barrier));
            var b = pool.submit(() -> returnAtBarrier(second.getId(), "B", barrier));
            attempts = List.of(a.get(60, TimeUnit.SECONDS), b.get(60, TimeUnit.SECONDS));
        }
        Allure.addAttachment("Different unit return overlap", attempts.toString());
        assertThat(Math.max(attempts.get(0).started(), attempts.get(1).started()))
                .as("Client request overlap").isLessThan(Math.min(attempts.get(0).finished(), attempts.get(1).finished()));
        assertThat(attempts).extracting(ReturnAttempt::status).containsExactly(200, 200);
        assertTransition(beforeFirst, fixture.history(first.getId()), first.getId(), "RETURNED", "A");
        assertTransition(beforeSecond, fixture.history(second.getId()), second.getId(), "RETURNED", "B");
        assertThat(fixture.globalHistory(fixture.source)).containsAll(beforeLocation).hasSize(beforeLocation.size() + 2);
        assertClosedAssignment(first.getId());
        assertClosedAssignment(second.getId());
        assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        assertThat(fixture.history(control.getId())).containsExactlyInAnyOrderElementsOf(beforeControl);
        assertThat(fixture.globalHistory(fixture.target)).containsExactlyInAnyOrderElementsOf(otherLocation);
    }

    @Test(groups = {"equipment-assignment-history", "equipment-assignment-api"})
    @TestCaseId("TC-EQ-AH-API-005")
    @Description("Return ASSIGNED once with note A, then replay PUT {note:B} from the stale client state. No second event or note overwrite is allowed; all saved detail/history and the other location remain unchanged.")
    public void repeatedReturnDoesNotChangeSavedHistory() {
        var unit = fixture.create("repeat-return");
        assertThat(fixture.assign(unit.getId(), fixture.marker).statusCode()).isEqualTo(200);
        var before = fixture.history(unit.getId());
        Allure.step("Перше повернення з приміткою A", () ->
                assertThat(fixture.returnItem(unit.getId(), "A").statusCode()).isEqualTo(200));
        assertTransition(before, fixture.history(unit.getId()), unit.getId(), "RETURNED", "A");
        assertClosedAssignment(unit.getId());
        var saved = fixture.detail(unit.getId());
        var history = fixture.history(unit.getId());
        var location = fixture.globalHistory(fixture.source);
        var otherLocation = fixture.globalHistory(fixture.target);
        Allure.step("Повторити повернення зі старого стану з приміткою B", () ->
                assertThat(fixture.returnItem(unit.getId(), "B").statusCode()).isIn(200, 400, 409));
        assertThat(fixture.detail(unit.getId())).isEqualTo(saved);
        assertThat(fixture.history(unit.getId())).containsExactlyInAnyOrderElementsOf(history);
        assertThat(fixture.globalHistory(fixture.source)).containsExactlyInAnyOrderElementsOf(location);
        assertThat(fixture.globalHistory(fixture.target)).containsExactlyInAnyOrderElementsOf(otherLocation);
    }

    @SuppressWarnings("unchecked")
    private void assertClosedAssignment(Long id) {
        var detail = fixture.detail(id);
        assertThat(detail.get("status")).isEqualTo("AVAILABLE");
        assertThat(detail.get("currentAssignee")).isNull();
        var assignments = (List<Map<String, Object>>) detail.get("assignments");
        assertThat(assignments).singleElement().satisfies(assignment -> {
            assertThat(assignment.get("returnedAt")).isNotNull();
            assertThat(((Map<String, Object>) assignment.get("assignee")).get("id").toString())
                    .isEqualTo(fixture.employee.toString());
        });
    }

    private ReturnAttempt returnAtBarrier(Long id, String note, CyclicBarrier barrier) throws Exception {
        barrier.await(15, TimeUnit.SECONDS);
        Instant startedAt = Instant.now();
        long started = System.nanoTime();
        var response = fixture.returnItem(id, note);
        return new ReturnAttempt(id, note, response.statusCode(), started, System.nanoTime(),
                startedAt, Instant.now(), response.asString());
    }

    private void assertTransition(List<EquipmentHistoryResponse> before, List<EquipmentHistoryResponse> after,
                                  Long id, String operation, String note) {
        assertThat(after).containsAll(before).hasSize(before.size() + 1);
        assertThat(after.stream().filter(row -> !before.contains(row)).toList()).singleElement().satisfies(row -> {
            assertThat(row.getOperation()).isEqualTo(operation);
            assertThat(row.getEquipment().getId()).isEqualTo(id);
            assertThat(row.getStorage().getId()).isEqualTo(fixture.source);
            assertThat(row.getDateTime()).isNotNull();
            assertThat(row.getMessage()).contains(fixture.employeeName);
            assertThat(row.getComment()).isEqualTo(note);
        });
        assertThat(forUnit(fixture.globalHistory(fixture.source), id)).containsExactlyInAnyOrderElementsOf(after);
    }

    private List<EquipmentHistoryResponse> forUnit(List<EquipmentHistoryResponse> history, Long id) {
        return history.stream().filter(row -> id.equals(row.getEquipment().getId())).toList();
    }

    private record ReturnAttempt(Long equipmentId, String note, int status, long started, long finished,
                                 Instant startedAt, Instant finishedAt, String responseBody) {}
}
