package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.EquipmentRestoreHistoryFixture;
import com.erp.models.request.EquipmentStatusUpdateRequest;
import com.erp.models.response.EquipmentResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static org.assertj.core.api.Assertions.assertThat;
import static com.erp.utils.assertions.EquipmentRestoreHistoryAssertions.*;

@Epic("Equipment") @Feature("REQ-EQU-RESTORE-HISTORY")
public class EquipmentRestoreHistoryApiTest extends BaseFunctionalTest {
    private EquipmentRestoreHistoryFixture fixture;
    @BeforeMethod(alwaysRun = true) public void prepareRestore() {
        fixture = new EquipmentRestoreHistoryFixture(testContext, apiExecutor); fixture.prepare();
    }
    @AfterMethod(alwaysRun = true) public void cleanupRestore() { if (fixture != null) fixture.cleanup(); }

    @DataProvider public Object[][] comments() { return new Object[][] {{null}, {"Повернено №7 — придатне\nПеревірено ✓"}}; }

    @Test(dataProvider = "comments") @TestCaseId("TC-EQRH-API-001")
    @Description("Real UI payload PUT {status:AVAILABLE,comment}. Re-read both histories after RETIRED→AVAILABLE; one new restoration event, preserved write-off, unchanged sibling. ADDED with restoration message is allowed.")
    public void restorePersistsInBothHistories(String comment) {
        var item = fixture.create("restore"); var control = fixture.create("control");
        var controlHistory = fixture.history(control.getId());
        retire(item);
        restoreAndVerify(item, comment);
        assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        assertThat(fixture.history(control.getId())).containsExactlyInAnyOrderElementsOf(controlHistory);
    }

    @Test @TestCaseId("TC-EQRH-API-002")
    @Description("Two real write-off/restore cycles with distinct comments; repeat GET of unit and operations, preserving all earlier rows.")
    public void repeatedCyclesPreserveHistory() {
        var item = fixture.create("cycles");
        for (int cycle = 1; cycle <= 2; cycle++) { retire(item); restoreAndVerify(item, fixture.marker + " cycle " + cycle); }
    }

    @Test @TestCaseId("TC-EQRH-API-003")
    @Description("Anonymous AVAILABLE request on own RETIRED item must return 401/403, leaving state and both histories unchanged.")
    public void anonymousRestoreCannotMutate() {
        var item = fixture.create("anonymous"); retire(item);
        var retired = fixture.item(item.getId()); var before = fixture.history(item.getId()); var global = fixture.operations(fixture.source);
        var response = Allure.step("Неавторизоване повернення", () -> apiExecutor.execute(
                ApiEndpointDefinition.EQUIPMENT_PUT_STATUS, UserRole.ANONYMOUS,
                EquipmentStatusUpdateRequest.builder().status(EquipmentStatus.AVAILABLE).comment("test").build(), item.getId()));
        var soft = new SoftAssertions();
        soft.assertThat(response.statusCode()).isIn(401, 403);
        soft.assertThat(fixture.item(item.getId())).usingRecursiveComparison().isEqualTo(retired);
        soft.assertThat(fixture.history(item.getId())).containsExactlyInAnyOrderElementsOf(before);
        soft.assertThat(fixture.operations(fixture.source)).containsExactlyInAnyOrderElementsOf(global);
        soft.assertAll();
    }

    @Test @TestCaseId("TC-EQRH-API-004")
    @Description("Read source/root/target histories around restore. Dynamic sibling location must not acquire the source event; parent includes it.")
    public void restoreDoesNotLeakAcrossLocations() {
        var item = fixture.create("scope"); var control = fixture.create("control"); retire(item);
        var other = fixture.operations(fixture.target); var parent = fixture.operations(fixture.rootId());
        var controlHistory = fixture.history(control.getId());
        var row = restoreAndVerify(item, fixture.marker);
        assertThat(fixture.operations(fixture.rootId())).containsAll(parent).contains(row).hasSize(parent.size() + 1);
        assertThat(fixture.operations(fixture.target)).containsExactlyInAnyOrderElementsOf(other);
        assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        assertThat(fixture.history(control.getId())).containsExactlyInAnyOrderElementsOf(controlHistory);
    }

    @Test @TestCaseId("TC-EQRH-API-005")
    @Description("Two pre-authenticated concurrent AVAILABLE bodies from the same RETIRED snapshot, barrier and timing evidence. Exactly one restore transition; client overlap does not prove DB transaction overlap. "
            + "Відомий дефект dev, 29.10.2026: два перекриті запити повернули 200/200 і додали два записи повернення в історію одиниці та Історію операцій замість одного. "
            + "Доказ: equipment-restore-history-dev-20261029-1142, TC-EQRH-API-005. Assert очікує один запис і має залишатися FAIL до виправлення SUT.")
    public void concurrentRestoreHasOneTransition() throws Exception {
        var item = fixture.create("race"); var control = fixture.create("control"); retire(item);
        var retired = fixture.item(item.getId()); // Auth is warm before either worker starts.
        assertThat(retired.getStatus()).isEqualTo(EquipmentStatus.RETIRED);
        var before = fixture.history(item.getId()); var global = fixture.operations(fixture.source);
        var otherLocation = fixture.operations(fixture.target);
        var controlHistory = fixture.history(control.getId());
        var payloads = List.of(
                EquipmentStatusUpdateRequest.builder().status(EquipmentStatus.AVAILABLE).comment(fixture.marker).build(),
                EquipmentStatusUpdateRequest.builder().status(EquipmentStatus.AVAILABLE).comment(fixture.marker).build());
        Allure.addAttachment("Concurrent restore snapshot and payloads", "equipment=" + retired
                + "; payloads=" + payloads + "; startedAt=" + java.time.Instant.now());
        var barrier = new CyclicBarrier(2); long[][] intervals = new long[2][2];
        List<Integer> statuses;
        try (var pool = Executors.newFixedThreadPool(2)) {
            List<Future<io.restassured.response.Response>> futures = new ArrayList<>();
            for (int i = 0; i < 2; i++) { int index = i; futures.add(pool.submit(() -> {
                barrier.await(15, TimeUnit.SECONDS); intervals[index][0] = System.nanoTime();
                try { return apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_PUT_STATUS, UserRole.ADMIN,
                        payloads.get(index), retired.getId()); }
                finally { intervals[index][1] = System.nanoTime(); }
            })); }
            var responses = List.of(futures.get(0).get(60, TimeUnit.SECONDS), futures.get(1).get(60, TimeUnit.SECONDS));
            statuses = responses.stream().map(io.restassured.response.Response::statusCode).toList();
            for (int i = 0; i < responses.size(); i++) {
                Allure.addAttachment("Concurrent restore response " + i + " HTTP " + statuses.get(i),
                        "application/json", responses.get(i).asString(), ".json");
            }
        }
        Allure.addAttachment("Concurrent restore intervals", Arrays.deepToString(intervals) + "; statuses=" + statuses);
        var after = fixture.history(item.getId()); var globalAfter = fixture.operations(fixture.source);
        var soft = new SoftAssertions();
        soft.assertThat(Math.max(intervals[0][0], intervals[1][0])).as("Client request overlap").isLessThan(Math.min(intervals[0][1], intervals[1][1]));
        soft.assertThat(statuses).contains(200).allMatch(s -> Set.of(200, 400, 409).contains(s));
        soft.assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        soft.check(() -> assertOneRestore(before, after, item.getId(), fixture.source, fixture.marker));
        soft.check(() -> assertOneRestore(global, globalAfter, item.getId(), fixture.source, fixture.marker));
        soft.assertThat(added(global, globalAfter)).as("Both histories contain the same new event")
                .containsExactlyInAnyOrderElementsOf(added(before, after));
        soft.assertThat(fixture.operations(fixture.target)).as("Other location history is unchanged")
                .containsExactlyInAnyOrderElementsOf(otherLocation);
        soft.assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        soft.assertThat(fixture.history(control.getId())).containsExactlyInAnyOrderElementsOf(controlHistory);
        soft.assertAll();
    }

    private void retire(EquipmentResponse item) {
        var before = fixture.history(item.getId());
        assertThat(fixture.status(item.getId(), EquipmentStatus.RETIRED, fixture.marker + " write-off").statusCode()).isEqualTo(200);
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.RETIRED);
        assertThat(added(before, fixture.history(item.getId()))).singleElement()
                .satisfies(h -> assertThat(h.getOperation()).isEqualTo("WRITE_OFF"));
    }

    private com.erp.models.response.EquipmentHistoryResponse restoreAndVerify(EquipmentResponse item, String comment) {
        var before = fixture.history(item.getId()); var global = fixture.operations(fixture.source);
        assertThat(fixture.status(item.getId(), EquipmentStatus.AVAILABLE, comment).statusCode()).isEqualTo(200);
        assertThat(fixture.item(item.getId())).usingRecursiveComparison().isEqualTo(item.toBuilder().status(EquipmentStatus.AVAILABLE).build());
        var row = assertOneRestore(before, fixture.history(item.getId()), item.getId(), fixture.source, comment);
        var globalRow = assertOneRestore(global, fixture.operations(fixture.source), item.getId(), fixture.source, comment);
        assertThat(globalRow).isEqualTo(row);
        assertThat(fixture.history(item.getId())).contains(row);
        assertThat(fixture.operations(fixture.source)).contains(row);
        return row;
    }
}
