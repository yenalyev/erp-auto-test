package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.enums.EquipmentStatus;
import com.erp.fixtures.EquipmentRestoreHistoryFixture;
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
import java.util.Set;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment")
@Feature("CPMA-1235 Equipment assignment history")
public class EquipmentAssignmentHistoryApiTest extends BaseFunctionalTest {
    private EquipmentRestoreHistoryFixture fixture;

    @BeforeMethod(alwaysRun = true)
    public void prepareAssignmentHistory() {
        fixture = new EquipmentRestoreHistoryFixture(testContext, apiExecutor);
        fixture.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupAssignmentHistory() {
        if (fixture != null) {
            fixture.cleanup();
        }
    }

    @Test(groups = "equipment-assignment-history")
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

    @Test(groups = "equipment-assignment-history")
    @TestCaseId("TC-EQ-AH-API-002")
    @Description("Two authenticated overlapping PUT {note} requests from one ASSIGNED snapshot must produce only one RETURNED event in both views; the saved note belongs to a successful request.")
    public void concurrentReturnCreatesOneHistoryEvent() throws Exception {
        var unit = fixture.create("concurrent-return");
        var control = fixture.create("control");
        Long id = unit.getId();
        var controlHistory = fixture.history(control.getId());
        assertThat(fixture.assign(id, fixture.marker + " видано").statusCode()).isEqualTo(200);
        assertThat(fixture.item(id).getStatus()).isEqualTo(EquipmentStatus.ASSIGNED);
        var before = fixture.history(id);
        var start = new CyclicBarrier(2);
        List<ReturnAttempt> attempts;
        try (var pool = Executors.newFixedThreadPool(2)) {
            var first = pool.submit(() -> returnAtBarrier(id, fixture.marker + " A", start));
            var second = pool.submit(() -> returnAtBarrier(id, fixture.marker + " B", start));
            attempts = List.of(first.get(60, TimeUnit.SECONDS), second.get(60, TimeUnit.SECONDS));
        }
        Allure.addAttachment("Assignment return overlap", attempts.toString());
        var successfulNotes = attempts.stream().filter(a -> a.status() == 200).map(ReturnAttempt::note).toList();
        var after = fixture.history(id);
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
        soft.assertThat(forUnit(fixture.globalHistory(fixture.source), id))
                .containsExactlyInAnyOrderElementsOf(after);
        soft.assertThat(fixture.item(id).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        soft.assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        soft.assertThat(fixture.history(control.getId())).containsExactlyInAnyOrderElementsOf(controlHistory);
        soft.assertAll();
    }

    private ReturnAttempt returnAtBarrier(Long id, String note, CyclicBarrier barrier) throws Exception {
        barrier.await(15, TimeUnit.SECONDS);
        long started = System.nanoTime();
        int status = fixture.returnItem(id, note).statusCode();
        return new ReturnAttempt(note, status, started, System.nanoTime());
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

    private record ReturnAttempt(String note, int status, long started, long finished) {}
}
