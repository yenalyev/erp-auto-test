package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.EquipmentCommentFixture;
import com.erp.models.request.EquipmentStatusUpdateRequest;
import com.erp.models.response.*;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("REQ-EQU-COMMENT")
public class EquipmentCommentApiTest extends BaseFunctionalTest {
    private EquipmentCommentFixture fixture;
    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void recoverPriorOwnedTransit() {
        String manifest = System.getProperty("equipment.comment.recovery");
        if (manifest != null) EquipmentCommentFixture.recoverOwnedTransit(testContext, apiExecutor, manifest);
    }
    @BeforeMethod(alwaysRun = true)
    public void prepareComments() { fixture = new EquipmentCommentFixture(testContext, apiExecutor); fixture.prepare(); }
    @AfterMethod(alwaysRun = true)
    public void cleanupComments() { if (fixture != null) fixture.cleanup(); }

    @DataProvider public Object[][] invalidReasons() {
        return new Object[][] {{"omitted"}, {"null"}, {""}, {"   "}, {"\t\n"}};
    }
    @Test(dataProvider = "invalidReasons") @TestCaseId("TC-EQC-API-001")
    @Description("PUT status=RETIRED: omitted/null/empty/whitespace comment must be rejected; repeat GET of item and history; sibling unchanged. Known local implementation lacks comment validation.")
    public void rejectsMissingWriteOffReason(String reason) {
        var item = fixture.create("invalid"); var sibling = fixture.create("control");
        var before = fixture.history(item.getId()); var control = fixture.history(sibling.getId());
        Map<String, Object> body = new LinkedHashMap<>(); body.put("status", "RETIRED");
        if (!reason.equals("omitted")) body.put("comment", reason.equals("null") ? null : reason);
        var response = Allure.step("Списання без змістовної причини", () -> apiExecutor.execute(
                ApiEndpointDefinition.EQUIPMENT_PUT_STATUS, UserRole.ADMIN, body, item.getId()));
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(response.statusCode()).as("Validation status: %s", response.asString()).isEqualTo(400);
        softly.assertThat(fixture.item(item.getId())).usingRecursiveComparison().isEqualTo(item);
        softly.assertThat(fixture.history(item.getId())).usingRecursiveComparison().isEqualTo(before);
        softly.assertThat(fixture.item(sibling.getId())).usingRecursiveComparison().isEqualTo(sibling);
        softly.assertThat(fixture.history(sibling.getId())).usingRecursiveComparison().isEqualTo(control);
        softly.assertAll();
    }

    @Test @TestCaseId("TC-EQC-API-002")
    @Description("PUT {status: RETIRED, comment: Unicode multiline reason}; GET status and operation-specific persisted comment; control history unchanged.")
    public void persistsWriteOffReason() {
        var item = fixture.create("valid"); var control = fixture.create("control");
        var before = fixture.history(control.getId());
        String text = fixture.marker + " Несправність №7 — не ремонтується\nПеревірено: 'тест' <tag> & ✓";
        assertThat(fixture.status(item.getId(), EquipmentStatus.RETIRED, text).statusCode()).isEqualTo(200);
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.RETIRED);
        expectComment(item.getId(), "WRITE_OFF", text);
        assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        assertThat(fixture.history(control.getId())).usingRecursiveComparison().isEqualTo(before);
    }

    @DataProvider public Object[][] optionalComments() { return new Object[][] {{null}, {""}, {"Коментар №2\nПеревірено ✓"}}; }
    @Test(dataProvider = "optionalComments") @TestCaseId("TC-EQC-API-003")
    @Description("Real status body {status, comment}; repair and restore accept omitted comment and persist supplied text in their own history rows.")
    public void repairAndRestoreHaveOptionalComment(String comment) {
        var item = fixture.create("repair"); var control = fixture.create("control");
        var before = fixture.history(control.getId());
        var softly = new SoftAssertions();
        assertThat(fixture.status(item.getId(), EquipmentStatus.IN_REPAIR, comment).statusCode()).isEqualTo(200);
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.IN_REPAIR);
        if (comment != null && !comment.isEmpty()) softly.check(() -> expectComment(item.getId(), "BROKEN", comment));
        assertThat(fixture.status(item.getId(), EquipmentStatus.AVAILABLE, comment).statusCode()).isEqualTo(200);
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        if (comment != null && !comment.isEmpty()) softly.check(() -> expectComment(item.getId(), "REPAIRED", comment));
        assertThat(fixture.status(item.getId(), EquipmentStatus.RETIRED, "setup retirement reason").statusCode()).isEqualTo(200);
        var retiredHistory = fixture.history(item.getId());
        assertThat(fixture.status(item.getId(), EquipmentStatus.AVAILABLE, comment).statusCode()).isEqualTo(200);
        softly.assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        if (comment != null && !comment.isEmpty()) softly.assertThat(fixture.history(item.getId()).stream()
                .filter(h -> retiredHistory.stream().noneMatch(old -> Objects.equals(old.getDateTime(), h.getDateTime())
                        && Objects.equals(old.getOperation(), h.getOperation())))
                .map(EquipmentHistoryResponse::getComment).toList()).containsExactly(comment);
        assertThat(fixture.history(control.getId())).usingRecursiveComparison().isEqualTo(before);
        assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        softly.assertAll();
    }

    @Test(dataProvider = "optionalComments") @TestCaseId("TC-EQC-API-004")
    @Description("UI payload: assignment {assigneeId,note}, return {note}. Both accept omitted note; distinct supplied comments survive return without overwriting assignment history.")
    public void assignmentAndReturnHaveOptionalComment(String comment) {
        var item = fixture.create("assignment"); var control = fixture.create("control");
        var before = fixture.history(control.getId());
        assertThat(fixture.assign(item.getId(), comment).statusCode()).isEqualTo(200);
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.ASSIGNED);
        String returned = comment == null || comment.isEmpty() ? comment : "Повернення " + comment;
        assertThat(fixture.returnItem(item.getId(), returned).statusCode()).isEqualTo(200);
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        if (comment != null && !comment.isEmpty()) { expectComment(item.getId(), "ASSIGNED", comment); expectComment(item.getId(), "RETURNED", returned); }
        assertThat(fixture.history(control.getId())).usingRecursiveComparison().isEqualTo(before);
        assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
    }

    @Test(dataProvider = "optionalComments") @TestCaseId("TC-EQC-API-005")
    @Description("Real multipart receipt items[].description; send.description; resolve {state, resolutionComment, receivedDate, version}. User-approved contract 2026-10-29: receive displays send comment + space + receive comment, or send alone if receive is blank. Earlier send row and control remain unchanged.")
    public void receiptSendReceiveHaveOptionalComment(String comment) {
        var item = fixture.receive(fixture.marker + " receipt", comment);
        var control = fixture.create("control"); var before = fixture.history(control.getId());
        var softly = new SoftAssertions();
        if (comment != null && !comment.isEmpty()) softly.assertThat(fixture.history(item.getId()).stream()
                .filter(h -> h.getOperation().equals("ADDED")).map(EquipmentHistoryResponse::getComment).toList()).contains(comment);
        Long send = fixture.send(item.getId(), comment);
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.IN_TRANSIT);
        if (comment != null && !comment.isEmpty()) expectComment(item.getId(), "SENT", comment);
        String received = comment == null || comment.isEmpty() ? comment : "Отримання " + comment;
        String expectedReceived = comment == null || comment.isEmpty() ? "" : comment + " " + received;
        fixture.resolve(send, received);
        softly.assertThat(fixture.item(item.getId()).getStorage().getId()).isEqualTo(fixture.target);
        softly.assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        // Explicit user amendment: receive displays both comments; the earlier send row stays unchanged.
        if (comment != null && !comment.isEmpty()) {
            softly.assertThat(fixture.history(item.getId()).stream()
                    .filter(h -> h.getOperation().equals("RECEIVED")).map(EquipmentHistoryResponse::getComment).toList())
                    .contains(expectedReceived);
            softly.assertThat(fixture.history(item.getId()).stream()
                    .filter(h -> h.getOperation().equals("SENT")).map(EquipmentHistoryResponse::getComment).toList())
                    .contains(comment);
        }
        var history = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_GET_HISTORY, UserRole.ADMIN,
                Map.of("parentStorageId", fixture.target, "fromDate", java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv")).minusDays(1).toString(),
                        "toDate", java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv")).plusDays(1).toString()));
        assertThat(history.statusCode()).isEqualTo(200);
        if (comment != null && !comment.isEmpty()) softly.assertThat(history.jsonPath().getList(".", EquipmentHistoryResponse.class).stream()
                .filter(h -> h.getEquipment().getId().equals(item.getId()) && h.getOperation().equals("RECEIVED"))
                .map(EquipmentHistoryResponse::getComment).toList()).contains(expectedReceived);
        softly.assertThat(fixture.history(control.getId())).usingRecursiveComparison().isEqualTo(before);
        softly.assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        softly.assertAll();
    }

    @Test @TestCaseId("TC-EQC-API-006")
    @Description("Anonymous client cannot write off with a valid reason; item and history remain unchanged.")
    public void commentCannotBypassPermissions() {
        var item = fixture.create("rbac"); var before = fixture.history(item.getId());
        var response = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_PUT_STATUS, UserRole.ANONYMOUS,
                EquipmentStatusUpdateRequest.builder().status(EquipmentStatus.RETIRED).comment("valid reason").build(), item.getId());
        assertThat(response.statusCode()).isIn(401, 403);
        assertThat(fixture.item(item.getId())).usingRecursiveComparison().isEqualTo(item);
        assertThat(fixture.history(item.getId())).usingRecursiveComparison().isEqualTo(before);
    }

    @Test @TestCaseId("TC-EQC-API-007")
    @Description("Two real concurrent write-offs from the same snapshot with empty reasons must both fail validation; barrier, timing overlap and GET state/history evidence. Client overlap does not prove DB transaction overlap.")
    public void concurrentInvalidWriteOffsCannotMutate() throws Exception {
        var item = fixture.create("concurrent"); var before = fixture.history(item.getId());
        var barrier = new CyclicBarrier(2); long[][] intervals = new long[2][2];
        try (var pool = Executors.newFixedThreadPool(2)) {
            List<Future<Integer>> futures = new ArrayList<>();
            for (int i = 0; i < 2; i++) { int index = i; futures.add(pool.submit(() -> {
                barrier.await(15, TimeUnit.SECONDS); intervals[index][0] = System.nanoTime();
                try { return fixture.status(item.getId(), EquipmentStatus.RETIRED, index == 0 ? "" : "   ").statusCode(); }
                finally { intervals[index][1] = System.nanoTime(); }
            })); }
            List<Integer> statuses = List.of(futures.get(0).get(60, TimeUnit.SECONDS), futures.get(1).get(60, TimeUnit.SECONDS));
            Allure.addAttachment("Concurrent intervals", Arrays.deepToString(intervals) + "; statuses=" + statuses);
            var softly = new SoftAssertions();
            softly.assertThat(Math.max(intervals[0][0], intervals[1][0])).isLessThan(Math.min(intervals[0][1], intervals[1][1]));
            softly.assertThat(statuses).containsExactly(400, 400);
            softly.assertThat(fixture.item(item.getId())).usingRecursiveComparison().isEqualTo(item);
            softly.assertThat(fixture.history(item.getId())).usingRecursiveComparison().isEqualTo(before);
            softly.assertAll();
        }
    }

    private void expectComment(Long id, String operation, String comment) {
        assertThat(fixture.history(id).stream().filter(h -> operation.equals(h.getOperation())).toList())
                .as("Persisted comment for %s", operation).singleElement()
                .satisfies(h -> assertThat(h.getComment()).isEqualTo(comment));
    }
}
