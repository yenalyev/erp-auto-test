package com.erp.tests.functional.non_series_production;

import com.erp.annotations.TestCaseId;
import com.erp.enums.NonSeriesProductionStatus;
import com.erp.enums.UserRole;
import com.erp.fixtures.NonSeriesHistoryCommentFixture;
import com.erp.models.response.ResourceHistoryResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

@Epic("Operation History")
@Feature("Non-series used operation comment")
public class NonSeriesHistoryCommentApiTest extends BaseFunctionalTest {
    private NonSeriesHistoryCommentFixture data;

    @AfterMethod(alwaysRun = true)
    public void cleanupCommentData() { if (data != null) { data.cleanup(); data = null; } }

    @Test
    @TestCaseId("TC-NSP-HIST-CMT-API-001")
    @Description("ADMIN створює власні динамічні локації. Клієнт POST передає description, amount=2 та дві resourceUsageList по 2 і 3. GET історії має повернути USED з цим описом, не назвою виробу.")
    public void inProgressDescriptionAppearsOnEveryUsedResource() {
        verifyCreated(NonSeriesProductionStatus.IN_PROGRESS);
    }

    @Test
    @TestCaseId("TC-NSP-HIST-CMT-API-002")
    @Description("Той самий клієнтський POST для DONE на власній динамічній локації як ADMIN. Перевірка коментарів усіх ресурсів та окремого сусіднього запису, повторного читання й ізоляції іншої динамічної локації.")
    public void doneDescriptionAppearsOnEveryUsedResource() {
        verifyCreated(NonSeriesProductionStatus.DONE);
    }

    private void verifyCreated(NonSeriesProductionStatus status) {
        prepare(status, description());
        assertThat(data.stocks()).containsEntry(data.items.get(0).getId(), 25.0)
                .containsEntry(data.items.get(1).getId(), 24.0);
        assertThat(data.history(data.otherStorageId, UserRole.ADMIN)).isEmpty();
        var firstRead = data.history(UserRole.ADMIN);
        assertThat(data.history(UserRole.ADMIN)).containsExactlyInAnyOrderElementsOf(firstRead);
        Allure.step("Точні коментарі та кількості кожної USED операції", () -> assertComments(firstRead, data.main.getDescription()));
    }

    @Test
    @TestCaseId("TC-NSP-HIST-CMT-API-003")
    @Description("Arrange → GET snapshot → PUT з тим самим payload і зміненим description → GET історії/залишків. Потім description=''. Інші поля та сусідня операція незмінні; редагування не додає списання.")
    public void editingAndClearingDescriptionPreservesUsageAndSibling() {
        prepare(NonSeriesProductionStatus.IN_PROGRESS, description());
        var before = data.history(UserRole.ADMIN);
        var stocks = data.stocks();
        String edited = "Оновлений опис «тест» <>& " + UUID.randomUUID();
        data.changeDescription(edited);
        var changed = data.history(UserRole.ADMIN);
        assertUnchangedExceptMainComment(before, changed);
        assertThat(data.stocks()).isEqualTo(stocks);
        // Collect both phases before checking the feature so a missing comment does not hide the blank edge.
        data.changeDescription("");
        var cleared = data.history(UserRole.ADMIN);
        assertUnchangedExceptMainComment(changed, cleared);
        assertThat(data.stocks()).isEqualTo(stocks);
        assertThat(data.read(data.sibling.getId()).getDescription()).isEqualTo(data.sibling.getDescription());
        assertSoftly(soft -> {
            for (var row : used(changed)) soft.assertThat(row.getComment()).as("Edited comment, amount=%s", row.getAmount())
                    .isEqualTo(row.getAmount() == 1.0 ? data.sibling.getDescription() : edited);
            for (var row : used(cleared)) {
                if (row.getAmount() == 1.0) soft.assertThat(row.getComment()).isEqualTo(data.sibling.getDescription());
                else soft.assertThat(row.getComment()).as("Cleared description").isNullOrEmpty();
            }
        });
    }

    private void prepare(NonSeriesProductionStatus status, String description) {
        data = new NonSeriesHistoryCommentFixture(testContext, apiExecutor);
        data.prepare(status, description);
    }

    private void assertComments(List<ResourceHistoryResponse> rows, String expected) {
        assertThat(used(rows)).hasSize(3);
        assertThat(used(rows)).extracting(ResourceHistoryResponse::getAmount).containsExactlyInAnyOrder(4.0, 6.0, 1.0);
        assertThat(rows.stream().filter(r -> "ADDED".equals(r.getResourceOperationType())).toList()).hasSize(2);
        assertSoftly(soft -> {
            for (var row : used(rows)) soft.assertThat(row.getComment()).as("USED resource=%s amount=%s", row.getResource().getId(), row.getAmount())
                    .isEqualTo(row.getAmount() == 1.0 ? data.sibling.getDescription() : expected);
        });
    }

    private static List<ResourceHistoryResponse> used(List<ResourceHistoryResponse> rows) {
        return rows.stream().filter(r -> "USED".equals(r.getResourceOperationType())).toList();
    }

    private static void assertUnchangedExceptMainComment(List<ResourceHistoryResponse> before, List<ResourceHistoryResponse> after) {
        assertThat(after).hasSameSizeAs(before);
        for (var previous : before) {
            var matches = after.stream().filter(r -> r.getResource().getId().equals(previous.getResource().getId())
                    && r.getResourceOperationType().equals(previous.getResourceOperationType())
                    && r.getAmount().equals(previous.getAmount())).toList();
            assertThat(matches).hasSize(1);
            var updated = matches.getFirst();
            assertThat(updated).usingRecursiveComparison().ignoringFields("comment").isEqualTo(previous);
            if (!"USED".equals(previous.getResourceOperationType()) || previous.getAmount() == 1.0)
                assertThat(updated.getComment()).as("Unrelated operation comment").isEqualTo(previous.getComment());
        }
    }

    private static String description() { return "Опис операції «виріб» <>& " + UUID.randomUUID(); }
}
