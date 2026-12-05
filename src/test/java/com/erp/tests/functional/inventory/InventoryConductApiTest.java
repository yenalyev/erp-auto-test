package com.erp.tests.functional.inventory;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.request.InventoryRequest;
import com.erp.models.response.InventoryProcessResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageItemResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.ContextKey;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.DataProvider;

import java.util.List;
import java.util.Map;

import static com.erp.models.response.InventoryEventResponse.Type.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

@Slf4j
@Epic("Inventory")
@Feature("REQ-WMS-003 Conduct")
public class InventoryConductApiTest extends InventoryApiTestBase {

    private UserFixture ownerFixture;
    private UserFixture.BusinessActor inventoryOwner;

    @BeforeClass(dependsOnMethods = "setupInventoryApiSuite")
    public void assignLocationOwnerWithInventoryWriteAccess() {
        ownerFixture = new UserFixture(testContext, apiExecutor);
        StorageResponse storage = new StorageFixture(testContext, apiExecutor)
                .getById(UserRole.ADMIN, primaryTestLocationId);
        UserFixture.BusinessActor owner = ownerFixture.createBusinessActor(
                getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER, List.of(storage));
        inventoryOwner = owner;
        apiExecutor.setSessionForRole(UserRole.PRIMARY_LOCATION_OWNER, owner.username(), owner.password());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupLocationOwner() {
        if (ownerFixture != null) {
            try {
                apiExecutor.restoreDefaultSessionForRole(UserRole.PRIMARY_LOCATION_OWNER);
            } finally {
                ownerFixture.deactivateTrackedUsers();
            }
        }
    }

    @Test(priority = 10)
    @TestCaseId("TC-WMS-003-005")
    @Story("Owner can conduct when session open")
    @Severity(SeverityLevel.CRITICAL)
    public void ownerCanConductWhenSessionOpen() {
        String reason = "Підозра на розбіжність залишку";
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, reason);
        inventoryFixture.approveInventory(
                primaryTestLocationId, UserRole.ADMIN, "Погоджено для звірки");
        double stock = inventoryFixture.getResourceStock(primaryTestLocationId, anchorResourceId, UserRole.PRIMARY_LOCATION_OWNER);
        assertThat(stock).isGreaterThan(0);

        List<StorageItemResponse> items = inventoryFixture.listItems(primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER);
        InventoryRequest request = InventoryDataFactory.mergeWithExisting(
                        items, Map.of(anchorResourceId, stock + 1.0)).toBuilder()
                .comment("Фактичний залишок підтверджено")
                .build();
        inventoryFixture.conductInventory(primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, request);

        assertThat(inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER).getState())
                .isEqualTo("CLOSED");
        InventoryProcessResponse completed = inventoryFixture.requireInventoryProcess(
                requested.getId(), UserRole.ADMIN);
        log.info("Completed inventory process diff: {}", completed.getDiff());
        assertThat(completed.getState()).isEqualTo("CLOSED");
        assertThat(completed.getRequestedComment()).isEqualTo(reason);
        assertThat(completed.getOpenedAt()).isNotNull();
        assertThat(completed.getClosedAt()).isNotNull();
        assertThat(completed.getDiff()).isNotNull();
        assertThat(completed.getDiff().isArray()).isTrue();
        assertThat(completed.getDiff().size()).isPositive();
    }

    @Test(priority = 15)
    @TestCaseId("TC-INV-PROC-006")
    @Story("Inventory can be submitted only once")
    @Severity(SeverityLevel.CRITICAL)
    public void ownerCannotSubmitCompletedInventoryTwice() {
        inventoryFixture.requestInventory(
                primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, "Разова контрольна звірка");
        inventoryFixture.approveInventory(
                primaryTestLocationId, UserRole.ADMIN, "Погоджено");
        List<StorageItemResponse> items = inventoryFixture.listItems(primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER);
        InventoryRequest request = InventoryDataFactory.mergeWithExisting(items, Map.of()).toBuilder()
                .comment("Результат першого проведення")
                .build();

        inventoryFixture.conductInventory(primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, request);
        Response repeated = inventoryFixture.conductInventoryRaw(
                primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, request);

        assertThat(repeated.statusCode()).isEqualTo(403);
        assertThat(inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER).getState())
                .isEqualTo("CLOSED");
    }

    @Test(priority = 18)
    @TestCaseId("TC-INV-PROC-007")
    @Story("Completed inventory history stores changed resource and delta")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Історія зберігає ідентичність ресурсу, залишки до й після та різницю для змінених ресурсів.")
    public void completedInventoryHistoryStoresResourceDelta() {
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, "Перевірка історії результату");
        inventoryFixture.approveInventory(
                primaryTestLocationId, UserRole.ADMIN, "Погоджено для перевірки історії");
        double before = inventoryFixture.getResourceStock(
                primaryTestLocationId, anchorResourceId, UserRole.PRIMARY_LOCATION_OWNER);
        double after = before + 3.0;
        List<StorageItemResponse> items = inventoryFixture.listItems(
                primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER);
        InventoryRequest request = InventoryDataFactory.mergeWithExisting(
                        items, Map.of(anchorResourceId, after)).toBuilder()
                .comment("Збережено результат звірки")
                .build();

        inventoryFixture.conductInventory(primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, request);
        InventoryProcessResponse completed = inventoryFixture.requireInventoryProcess(
                requested.getId(), UserRole.ADMIN);
        com.fasterxml.jackson.databind.JsonNode resourceDiff = completed.getDiff().findValue("resourceId");
        assertThat(resourceDiff).as("History must contain resource rows").isNotNull();
        com.fasterxml.jackson.databind.JsonNode row = completed.getDiff().findParents("resourceId").stream()
                .filter(node -> node.path("resourceId").asLong() == anchorResourceId)
                .findFirst()
                .orElseThrow(() -> new AssertionError(
                        "No diff row for resource " + anchorResourceId + ": " + completed.getDiff()));

        assertThat(row.path("resourceName").asText()).isNotBlank();
        assertThat(row.path("diffAmount").asDouble())
                .as("Історія зберігає різницю фактичного й попереднього залишків")
                .isCloseTo(3.0, within(0.01));
        assertThat(row.path("beforeAmount").isNumber()).isTrue();
        assertThat(row.path("afterAmount").isNumber()).isTrue();
        assertThat(row.path("beforeAmount").asDouble()).isCloseTo(before, within(0.01));
        assertThat(row.path("afterAmount").asDouble()).isCloseTo(after, within(0.01));
    }

    @DataProvider(name = "completionComments")
    public Object[][] completionComments() {
        return new Object[][] {
                {UserRole.PRIMARY_LOCATION_OWNER, "Фактичний перерахунок\nРядок 2: <b>текст</b> & 'лапки'", "Фактичний перерахунок\nРядок 2: <b>текст</b> & 'лапки'"},
                {UserRole.ADMIN, "я".repeat(1000), "я".repeat(1000)},
                {UserRole.PRIMARY_LOCATION_OWNER, null, null},
                {UserRole.ADMIN, "   ", null}
        };
    }

    @Test(priority = 19, dataProvider = "completionComments")
    @TestCaseId("TC-INV-CLOSED-001")
    @Story("Completion comment and author persist independently for each process")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Клієнт надсилає PUT /storages/{id}/inventory: повний resources snapshot з GET,
            одна змінена кількість і comment. GET списку CLOSED повертає completedComment
            та фактичного виконавця; requestedComment/resolutionComment не підміняються.
            Наступне проведення на тій самій локації не змінює попередній запис.
            """)
    public void completedCommentAndAuthorAreIsolated(UserRole role, String comment, String expected) {
        InventoryProcessResponse first = inventoryFixture.requestInventory(
                primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, "Причина запиту");
        InventoryProcessResponse approved = inventoryFixture.approveInventory(
                primaryTestLocationId, UserRole.ADMIN, "Коментар погодження");
        List<StorageItemResponse> before = inventoryFixture.listItems(primaryTestLocationId, UserRole.ADMIN);
        double amount = inventoryFixture.getResourceStock(primaryTestLocationId, anchorResourceId, UserRole.ADMIN);
        inventoryFixture.conductInventory(primaryTestLocationId, role,
                InventoryDataFactory.mergeWithExisting(before, Map.of(anchorResourceId, amount + 1))
                        .toBuilder().comment(comment).build());

        InventoryProcessResponse completed = closedProcess(first.getId());
        assertThat(completed.lastEvent(COMPLETED).comment()).isEqualTo(expected);
        assertThat(completed.getCompletedBy()).isEqualTo(
                role == UserRole.PRIMARY_LOCATION_OWNER ? inventoryOwner.username() : UserRole.ADMIN.getUsername());
        assertThat(completed.getRequestedComment()).isEqualTo(first.getRequestedComment());
        assertThat(completed.getRequestedBy()).isEqualTo(first.getRequestedBy());
        assertThat(completed.lastEvent(OPENED).comment()).isEqualTo(approved.lastEvent(OPENED).comment());
        assertThat(completed.getResolutionBy()).isEqualTo(approved.getResolutionBy());
        assertThat(inventoryFixture.getResourceStock(primaryTestLocationId, anchorResourceId, UserRole.ADMIN))
                .isCloseTo(amount + 1, within(0.01));
        Map<Long, Double> expectedStock = new java.util.TreeMap<>();
        before.forEach(item -> expectedStock.put(item.getResource().getId(), item.getAmount()));
        expectedStock.put(anchorResourceId, amount + 1);
        Map<Long, Double> actualStock = new java.util.TreeMap<>();
        inventoryFixture.listItems(primaryTestLocationId, UserRole.ADMIN)
                .forEach(item -> actualStock.put(item.getResource().getId(), item.getAmount()));
        assertThat(actualStock).as("Повний snapshot: змінено лише обраний ресурс").isEqualTo(expectedStock);

        InventoryProcessResponse second = inventoryFixture.requestInventory(
                primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, "Наступна перевірка");
        inventoryFixture.approveInventory(primaryTestLocationId, UserRole.ADMIN, null);
        inventoryFixture.conductInventory(primaryTestLocationId, UserRole.ADMIN,
                InventoryDataFactory.mergeWithExisting(
                        inventoryFixture.listItems(primaryTestLocationId, UserRole.ADMIN),
                        Map.of(anchorResourceId, amount + 2))
                        .toBuilder().comment("Інший коментар").build());
        assertThat(closedProcess(second.getId()).lastEvent(COMPLETED).comment()).isEqualTo("Інший коментар");
        assertThat(closedProcess(first.getId())).usingRecursiveComparison().isEqualTo(completed);
    }

    @Test(priority = 19)
    @TestCaseId("TC-INV-CLOSED-002")
    @Story("Rejection and manual close do not invent completion details")
    @Severity(SeverityLevel.NORMAL)
    public void rejectedAndManuallyClosedProcessesHaveNoCompletionComment() {
        InventoryProcessResponse rejected = inventoryFixture.requestInventory(
                primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, "Причина відхиленого запиту");
        inventoryFixture.rejectInventory(primaryTestLocationId, UserRole.ADMIN, "Пояснення відхилення");
        InventoryProcessResponse rejectedAfter = inventoryFixture.requireInventoryProcess(rejected.getId(), UserRole.ADMIN);
        assertThat(rejectedAfter.getState()).isEqualTo("REJECTED");
        assertThat(rejectedAfter.getEvents()).noneMatch(event -> event.type() == COMPLETED);
        assertThat(rejectedAfter.getCompletedBy()).isNull();
        assertThat(rejectedAfter.lastEvent(REJECTED).comment()).isEqualTo("Пояснення відхилення");

        InventoryProcessResponse manual = inventoryFixture.requestInventory(
                primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, "Запит для ручного закриття");
        inventoryFixture.approveInventory(primaryTestLocationId, UserRole.ADMIN, "Рішення адміністратора");
        inventoryFixture.closeSession(primaryTestLocationId);
        InventoryProcessResponse closed = closedProcess(manual.getId());
        assertThat(closed.getEvents()).noneMatch(event -> event.type() == COMPLETED);
        assertThat(closed.getCompletedBy()).isNull();
        assertThat(closed.lastEvent(OPENED).comment()).isEqualTo("Рішення адміністратора");
        assertThat(inventoryFixture.requireInventoryProcess(rejected.getId(), UserRole.ADMIN))
                .usingRecursiveComparison().isEqualTo(rejectedAfter);
    }

    private InventoryProcessResponse closedProcess(long processId) {
        return inventoryFixture.listInventoryProcesses(UserRole.ADMIN, Map.of(
                        "states", "CLOSED", "parentStorageId", primaryTestLocationId,
                        "page", 0, "size", 100, "sort", "requestedAt,desc")).stream()
                .filter(process -> process.getId().equals(processId))
                .findFirst().orElseThrow(() -> new AssertionError("Closed process not found: " + processId));
    }

    @Test(priority = 20)
    @TestCaseId({"TC-WMS-003-006", "TC-WMS-003-020"})
    @Story("Owner updates resource amount")
    @Severity(SeverityLevel.CRITICAL)
    public void ownerUpdatesResourceAmount() {
        inventoryFixture.openSession(primaryTestLocationId);
        double before = inventoryFixture.getResourceStock(primaryTestLocationId, anchorResourceId, UserRole.PRIMARY_LOCATION_OWNER);
        double target = before + 5.0;

        inventoryFixture.setResourceAmount(primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, anchorResourceId, target);

        assertThat(inventoryFixture.getResourceStock(primaryTestLocationId, anchorResourceId, UserRole.PRIMARY_LOCATION_OWNER))
                .isCloseTo(target, within(0.01));
    }

    @Test(priority = 25)
    @TestCaseId("TC-WMS-003-021")
    @Story("Negative inventory amount is rejected")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Від’ємний фактичний залишок під час інвентаризації відхиляється; обліковий залишок не змінюється.")
    public void negativeInventoryAmountIsRejected() {
        inventoryFixture.openSession(primaryTestLocationId);
        double before = inventoryFixture.getResourceStock(
                primaryTestLocationId, anchorResourceId, UserRole.ADMIN);
        List<StorageItemResponse> items = inventoryFixture.listItems(primaryTestLocationId, UserRole.ADMIN);
        InventoryRequest request = InventoryDataFactory.mergeWithExisting(
                items, Map.of(anchorResourceId, -1.0));

        Response response = inventoryFixture.conductInventoryRaw(
                primaryTestLocationId, UserRole.ADMIN, request);
        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(inventoryFixture.getResourceStock(primaryTestLocationId, anchorResourceId, UserRole.ADMIN))
                .as("Відхилена інвентаризація не змінює залишок")
                .isCloseTo(before, within(0.01));
        assertThat(inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.ADMIN).getState())
                .isEqualTo("OPEN");
    }

    @Test(priority = 30)
    @TestCaseId("TC-WMS-003-007")
    @Story("Admin updates resource amount")
    @Severity(SeverityLevel.CRITICAL)
    public void adminUpdatesResourceAmount() {
        String reason = "Адміністративна звірка";
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                primaryTestLocationId, UserRole.ADMIN, reason);
        inventoryFixture.approveInventory(
                primaryTestLocationId, UserRole.ADMIN, "Відкрито адміністратором");
        double before = inventoryFixture.getResourceStock(primaryTestLocationId, anchorResourceId, UserRole.ADMIN);
        double target = Math.max(1.0, before - 2.0);

        List<StorageItemResponse> items = inventoryFixture.listItems(primaryTestLocationId, UserRole.ADMIN);
        InventoryRequest request = InventoryDataFactory.mergeWithExisting(
                items, Map.of(anchorResourceId, target)).toBuilder()
                .comment("Результат адміністративної звірки")
                .build();
        inventoryFixture.conductInventory(primaryTestLocationId, UserRole.ADMIN, request);

        assertThat(inventoryFixture.getResourceStock(primaryTestLocationId, anchorResourceId, UserRole.ADMIN))
                .isCloseTo(target, within(0.01));
        InventoryProcessResponse completed = inventoryFixture.requireInventoryProcess(
                requested.getId(), UserRole.ADMIN);
        assertThat(completed.getState()).isEqualTo("CLOSED");
        assertThat(completed.getRequestedComment()).isEqualTo(reason);
        assertThat(completed.getClosedAt()).isNotNull();
        assertThat(completed.getDiff()).isNotNull();
    }

    @Test(priority = 40)
    @TestCaseId("TC-WMS-003-008")
    @Story("Conduct blocked when session closed")
    @Severity(SeverityLevel.CRITICAL)
    public void conductBlockedWhenSessionClosed() {
        double amount = inventoryFixture.getResourceStock(primaryTestLocationId, anchorResourceId, UserRole.PRIMARY_LOCATION_OWNER);
        InventoryRequest request = InventoryDataFactory.seedAmounts(
                Map.of(anchorResourceId, amount + 1.0));

        Response response = inventoryFixture.conductInventoryRaw(
                primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER, request);
        assertThat(response.statusCode()).isEqualTo(403);
    }

    @Test(priority = 50)
    @TestCaseId("TC-WMS-003-009")
    @Story("Add resource not previously on storage")
    @Severity(SeverityLevel.CRITICAL)
    public void addResourceNotOnStorage() {
        inventoryFixture.openSession(primaryTestLocationId);
        List<ResourceResponse> catalog = testContext.get(ContextKey.SHARED_AVAILABLE_RESOURCES);
        ResourceResponse newResource = inventoryFixture.pickResourceNotOnStorage(
                primaryTestLocationId, UserRole.ADMIN, catalog);

        List<StorageItemResponse> items = inventoryFixture.listItems(primaryTestLocationId, UserRole.ADMIN);
        InventoryRequest request = InventoryDataFactory.mergeWithExisting(
                items, Map.of(newResource.getId(), 5.0));
        inventoryFixture.conductInventory(primaryTestLocationId, UserRole.ADMIN, request);

        trackStorageResourceForCleanup(newResource.getId());

        assertThat(inventoryFixture.getResourceStock(primaryTestLocationId, newResource.getId(), UserRole.ADMIN))
                .isCloseTo(5.0, within(0.01));
    }

    @Test(priority = 60)
    @TestCaseId("TC-WMS-003-010")
    @Story("Remove resource from storage via inventory")
    @Severity(SeverityLevel.CRITICAL)
    public void removeResourceFromStorage() {
        inventoryFixture.openSession(primaryTestLocationId);

        List<StorageItemResponse> items = inventoryFixture.listItems(primaryTestLocationId, UserRole.ADMIN);
        InventoryRequest request = InventoryDataFactory.copyExcept(items, anchorResourceId);
        inventoryFixture.conductInventory(primaryTestLocationId, UserRole.ADMIN, request);

        assertThat(inventoryFixture.getResourceStock(primaryTestLocationId, anchorResourceId, UserRole.ADMIN))
                .isCloseTo(0.0, within(0.01));
    }

    @Test(priority = 70)
    @TestCaseId("TC-WMS-003-011")
    @Story("Owner 2 cannot conduct on Owner 1 storage")
    @Severity(SeverityLevel.CRITICAL)
    public void owner2CannotConductOnOwner1Storage() {
        inventoryFixture.openSession(primaryTestLocationId);
        List<StorageItemResponse> items = inventoryFixture.listItems(primaryTestLocationId, UserRole.ADMIN);
        InventoryRequest request = InventoryDataFactory.mergeWithExisting(items, Map.of());

        Response response = inventoryFixture.conductInventoryRaw(
                primaryTestLocationId, UserRole.SECONDARY_LOCATION_OWNER, request);
        assertThat(response.statusCode()).isEqualTo(403);
    }
}
