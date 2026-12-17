package com.erp.tests.functional.inventory;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.InventoryRevertFixture;
import com.erp.models.response.InventoryEventResponse;
import com.erp.models.response.InventoryProcessResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.models.response.InventoryEventResponse.Type.*;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("REQ-INV-COMMENTS")
public class InventoryEventApiTest extends BaseFunctionalTest {
    private static final UserRole ADMIN = UserRole.ADMIN;
    private InventoryRevertFixture data;

    @BeforeMethod(alwaysRun = true)
    public void arrange() {
        data = new InventoryRevertFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        if (data != null) data.cleanup();
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-API-001")
    public void openCountAndRevertKeepTheSameHistory() {
        var requested = request();
        var opened = persisted(data.inventory.approveInventory(data.source.getId(), ADMIN, comment("open")));
        assertAppend(requested, opened, OPENED, comment("open"));

        var amounts = Map.of(data.surplus.getId(), 15.0, data.shortage.getId(), 5.0, data.sibling.getId(), 7.0);
        data.inventory.conductInventory(data.source.getId(), ADMIN, data.request(amounts, false));
        var completed = data.read(opened.getId());
        assertAppend(opened, completed, COMPLETED, comment("completed"));
        assertThat(completed.getState()).isEqualTo("CLOSED");
        assertThat(data.stock(data.source.getId())).isEqualTo(amounts);
        data.process = completed;

        var reverted = persisted(success(data.revert(comment("revert"))));
        assertAppend(completed, reverted, REVERTED, comment("revert"));
        data.assertRequested(comment("revert"));
        data.assertRestored();

        var reopened = data.inventory.approveInventory(data.source.getId(), ADMIN, comment("reopen"));
        assertAppend(reverted, persisted(reopened), OPENED, comment("reopen"));
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-API-002")
    public void rejectAndManualCloseKeepEarlierEvents() {
        var requested = request();
        var rejected = persisted(data.inventory.rejectInventory(data.source.getId(), ADMIN, comment("reject")));
        assertAppend(requested, rejected, REJECTED, comment("reject"));

        for (String closeComment : new String[] {comment("close"), null}) {
            var manualRequest = persisted(data.inventory.requestInventory(data.source.getId(), ADMIN, comment("manual request")));
            var opened = persisted(data.inventory.approveInventory(data.source.getId(), ADMIN, null));
            assertAppend(manualRequest, opened, OPENED, null);
            var closed = success(apiExecutor.execute(STORAGE_INVENTORY_CLOSE_DELETE, ADMIN,
                    closeComment == null ? Map.of() : Map.of("comment", closeComment), opened.getId()));
            assertAppend(opened, persisted(closed), CLOSED, closeComment);
            assertThat(closed.getCompletedBy()).isNull();
        }
        assertThat(data.read(rejected.getId())).isEqualTo(rejected);
        assertThat(data.stock(data.source.getId())).isEqualTo(data.baseline());
        data.assertControl();
    }

    @Test
    @TestCaseId("TC-INV-REMOVE-RES-API-001")
    @Description("Колишні PUT редагування та застосування недоступні для ADMIN. "
            + "Запит, історія й залишки власної та контрольної локацій зберігаються.")
    public void legacyResourceActionsAreUnavailable() {
        var request = request();
        long storageId = data.source.getId();
        var state = data.inventory.getInventoryState(storageId, ADMIN);
        var changes = List.of(Map.of("resourceId", data.surplus.getId(), "delta", 4, "newBatch", false));

        var edit = Allure.step("Перевірити колишній PUT редагування ресурсів", () ->
                apiExecutor.execute(STORAGE_INVENTORY_REQUESTED_CHANGES_PUT, ADMIN,
                        Map.of("changes", changes), storageId));
        var apply = Allure.step("Перевірити колишній PUT застосування змін", () ->
                apiExecutor.execute(STORAGE_INVENTORY_APPLY_CHANGES_PUT, ADMIN,
                        Map.of("storageId", storageId, "comment", comment("apply"))));
        Allure.addAttachment("Legacy HTTP status", "edit=" + edit.statusCode() + ", apply=" + apply.statusCode());

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(edit.statusCode()).as("Removed edit route").isIn(404, 405);
            softly.assertThat(apply.statusCode()).as("Removed apply route").isIn(404, 405);
            softly.assertThat(data.read(request.getId())).isEqualTo(request);
            softly.assertThat(data.inventory.getInventoryState(storageId, ADMIN)).isEqualTo(state);
            softly.assertThat(data.stock(storageId)).isEqualTo(data.baseline());
        });
        data.assertControl();
    }

    private InventoryProcessResponse request() {
        var requested = persisted(data.inventory.requestInventory(data.source.getId(), ADMIN, comment("request")));
        assertThat(requested.getEvents()).singleElement().satisfies(event ->
                assertEvent(event, REQUESTED, comment("request")));
        return requested;
    }

    private InventoryProcessResponse persisted(InventoryProcessResponse response) {
        return Allure.step("Звірити той самий процес у GET журналу та GET стану складу", () -> {
            var saved = data.read(response.getId());
            // The mutation returns Java nanoseconds, while stored PostgreSQL timestamps have microsecond precision.
            assertThat(saved.getEvents()).usingRecursiveComparison()
                    .withComparatorForType((left, right) ->
                                    Duration.between(left, right).abs().compareTo(Duration.ofNanos(1_000)) <= 0
                                            ? 0 : left.compareTo(right),
                            Instant.class)
                    .isEqualTo(response.getEvents());
            var state = data.inventory.getInventoryState(data.source.getId(), ADMIN);
            assertThat(state.getInventoryId()).isEqualTo(saved.getId());
            assertThat(state.getState()).isEqualTo(saved.getState());
            assertThat(state.getEvents()).isEqualTo(saved.getEvents());
            return saved;
        });
    }

    private void assertAppend(InventoryProcessResponse before, InventoryProcessResponse after,
                              InventoryEventResponse.Type type, String comment) {
        assertThat(after.getId()).isEqualTo(before.getId());
        var previous = before.getEvents();
        var history = after.getEvents();
        assertThat(history).hasSize(previous.size() + 1)
                .startsWith(previous.toArray(InventoryEventResponse[]::new));
        assertEvent(history.getLast(), type, comment);
        assertThat(history.getLast().createdAt()).isAfterOrEqualTo(previous.getLast().createdAt());
        assertThat(history.stream().map(InventoryEventResponse::id).toList()).doesNotHaveDuplicates();
    }

    private void assertEvent(InventoryEventResponse event, InventoryEventResponse.Type type, String comment) {
        assertThat(event.type()).isEqualTo(type);
        assertThat(event.comment()).isEqualTo(comment);
        assertThat(event.id()).isPositive();
        assertThat(event.createdAt()).isNotNull();
        assertThat(event.createdBy()).isEqualTo(ADMIN.getUsername());
    }

    private InventoryProcessResponse success(Response response) {
        assertThat(response.statusCode()).as("Inventory response: %s", response.asString()).isEqualTo(200);
        return response.as(InventoryProcessResponse.class);
    }

    private String comment(String action) { return data.marker + " " + action; }
}
