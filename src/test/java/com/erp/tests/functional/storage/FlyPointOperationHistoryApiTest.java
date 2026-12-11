package com.erp.tests.functional.storage;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.BusinessRole;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.fixtures.IncidentFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.LowValueWriteOffFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.fixtures.FlyPointHistoryWriteOffFixture;
import com.erp.models.request.RelocationOutputRequest;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.ContextKey;
import com.erp.tests.BaseTest;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("Fly point operation history")
public class FlyPointOperationHistoryApiTest extends BaseTest {

    private static final UserRole ADMIN = UserRole.ADMIN;
    private static final ZoneId KYIV = ZoneId.of("Europe/Kyiv");
    private final List<ResourceResponse> createdResources = new ArrayList<>();
    private final List<StorageResponse> createdLocations = new ArrayList<>();
    private StorageFixture storages;
    private ResourceFixture resources;
    private RelocationFixture relocations;
    private UserFixture users;
    private StorageResponse root;
    private StorageResponse unit;
    private StorageResponse point;
    private StorageResponse otherPoint;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storages = new StorageFixture(testContext, apiExecutor);
        resources = new ResourceFixture(testContext, apiExecutor);
        relocations = new RelocationFixture(testContext, apiExecutor);
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
        users = new UserFixture(testContext, apiExecutor);
        root = track(storages.createRootStorage("fp-history-root-"));
        unit = track(storages.createUnitStorage(root.getId(), "fp-history-unit-"));
        point = track(storages.createFlyPointStorage(unit.getId(), "fp-history-point-"));
        otherPoint = track(storages.createFlyPointStorage(unit.getId(), "fp-history-control-"));
        var supplier = track(storages.createSupplierStorage("fp-history-supplier-"));
        testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, supplier.getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanUpHistoryFixtures() {
        if (storages == null) {
            return;
        }
        if (users != null) {
            users.deactivateTrackedUsers();
        }
        storages.deactivateTrackedStorages(ADMIN);
        SoftAssertions.assertSoftly(softly -> {
            for (var location : createdLocations) {
                softly.check(() -> assertThat(storages.getById(ADMIN, location.getId()).getActive())
                        .as("Архівована локація %s", location.getId()).isFalse());
            }
            for (var resource : createdResources) {
                softly.check(() -> {
                    assertThat(resources.deactivate(ADMIN, resource.getId()).statusCode()).isIn(200, 204);
                    assertThat(resources.getById(ADMIN, resource.getId()).getActive()).isFalse();
                });
            }
        });
    }

    @Test
    @TestCaseId("TC-FP-HIST-API-001")
    public void historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint() {
        var resource = resource("movements");
        var receipt = receive(point, resource, 20, LocalDate.now(KYIV), "incoming");
        var issue = relocations.createSendAndFinishBySender(ADMIN, point.getId(), otherPoint.getId(),
                resource.getId(), 6);
        var loss = relocations.createSend(ADMIN, point.getId(), otherPoint.getId(), resource.getId(), 3);
        new IncidentFixture(testContext, apiExecutor).createIncident(ADMIN, loss, "fp-history-loss-" + loss.getId());
        new InventoryFixture(testContext, apiExecutor).resetResourceStock(point.getId(), resource.getId(), 10, ADMIN);

        var groups = history(point, Map.of("resourceIds", resource.getId()));
        var rows = flatten(groups);
        var otherRows = operations(otherPoint, resource, Map.of());
        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(rows).as("Чотири рухи залишку та окрема інформаційна подія втрати").hasSize(5);
            softly.assertThat(groups.stream().map(Group::totalOut).reduce(BigDecimal.ZERO, BigDecimal::add))
                    .as("Втрата в дорозі не списує запас повторно").isEqualByComparingTo("10");
            softly.check(() -> assertMovement(byDocument(rows, receipt.getId()), "ADDED", "IN", 20, 20));
            softly.check(() -> {
                var issued = byDocument(rows, issue.getId());
                assertMovement(issued, "REMOVED", "OUT", 6, 14);
                assertThat(issued.otherStorage().id()).isEqualTo(otherPoint.getId());
            });
            softly.check(() -> {
                var incident = rows.stream().filter(r -> "INCIDENT_WRITE_OFF".equals(r.operation())).toList();
                assertThat(incident).singleElement().satisfies(r ->
                        assertMovement(r, "INCIDENT_WRITE_OFF", "NONE", 3, 11));
            });
            softly.check(() -> assertMovement(rows.stream().filter(r -> r.operationId() == loss.getId()
                    && "REMOVED".equals(r.operation())).findFirst().orElseThrow(), "REMOVED", "OUT", 3, 11));
            softly.check(() -> {
                var inventory = rows.stream().filter(r -> "REMOVED_INV".equals(r.operation())).toList();
                assertThat(inventory).singleElement().satisfies(r ->
                        assertMovement(r, "REMOVED_INV", "OUT", 1, 10));
            });
            softly.assertThat(relocations.getResourceStock(point.getId(), resource.getId(), ADMIN)).isEqualTo(10);
            softly.assertThat(otherRows).singleElement()
                    .satisfies(r -> assertMovement(r, "ADDED", "IN", 6, 6));
            softly.assertThat(relocations.getResourceStock(otherPoint.getId(), resource.getId(), ADMIN)).isEqualTo(6);
        });
    }

    @Test
    @TestCaseId("TC-FP-HIST-API-002")
    public void backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder() {
        var resource = resource("backdate");
        var today = LocalDate.now(KYIV);
        var older = receive(point, resource, 10, today.minusDays(2), "older");
        var newest = receive(point, resource, 7, today, "newest");
        receive(otherPoint, resource, 30, today, "control");
        var initial = history(point, Map.of("resourceIds", resource.getId()));
        var control = operations(otherPoint, resource, Map.of());
        Allure.step("Додати надходження між двома вже проведеними операціями");
        var backdated = receive(point, resource, 5, today.minusDays(1), "backdated");
        var updated = history(point, Map.of("resourceIds", resource.getId()));
        var onlyToday = operations(point, resource, Map.of("fromDate", today.toString(), "toDate", today.toString()));
        var ascending = history(point, Map.of("resourceIds", resource.getId(), "sort", "dateTime,asc"));
        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(initial).extracting(Group::date).containsExactly(today, today.minusDays(2));
            softly.assertThat(updated).extracting(Group::date).containsExactly(today, today.minusDays(1), today.minusDays(2));
            softly.assertThat(ascending).extracting(Group::date).containsExactly(today.minusDays(2), today.minusDays(1), today);
            softly.check(() -> assertOperationSequence(flatten(initial), List.of(newest, older), List.of(17, 10)));
            softly.check(() -> assertOperationSequence(flatten(updated), List.of(newest, backdated, older), List.of(22, 15, 10)));
            softly.check(() -> assertOperationSequence(onlyToday, List.of(newest), List.of(22)));
            softly.assertThat(relocations.getResourceStock(point.getId(), resource.getId(), ADMIN)).isEqualTo(22);
            softly.assertThat(operations(otherPoint, resource, Map.of())).containsExactlyElementsOf(control);
        });
    }

    @Test
    @TestCaseId("TC-FP-HIST-API-008")
    @Description("Клієнт useRelocationCreateOutput передає senderId, recipientId, date та items з batches. "
            + "Видача −4 заднім числом між +10 і +7 має перерахувати пізніший balanceAfter до 13; "
            + "підтвердження доставки відправником не має повторно списувати залишок.")
    public void backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock() {
        var resource = resource("backdated-issue");
        var controlResource = resource("backdated-issue-control");
        var today = LocalDate.now(KYIV);
        var older = receive(point, resource, 10, today.minusDays(2), "issue-older");
        var newest = receive(point, resource, 7, today, "issue-newest");
        receive(point, controlResource, 9, today, "issue-control");
        var control = operations(point, controlResource, Map.of());
        assertOperationSequence(operations(point, resource, Map.of()), List.of(newest, older), List.of(17, 10));
        assertThat(operations(otherPoint, resource, Map.of())).isEmpty();

        var request = RelocationDataFactory.buildSendRequest(point.getId(), otherPoint.getId(),
                resource.getId(), 4, "fp-history-backdated-issue-" + resource.getId())
                .toBuilder().date(today.minusDays(1)).build();
        var response = Allure.step("Видати 4 датою D−1 після вже проведеного надходження D",
                () -> relocations.sendRaw(ADMIN, request));
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        var sent = response.as(RelocationResponse.class);
        var completed = relocations.resolve(ADMIN, sent.getId(), point.getId(), RelocationState.FINISHED);
        assertThat(completed.getState()).isEqualTo(RelocationState.FINISHED);

        var updated = history(point, Map.of("resourceIds", resource.getId()));
        var currentDay = operations(point, resource, Map.of("fromDate", today.toString(), "toDate", today.toString()));
        var recipient = operations(otherPoint, resource, Map.of());
        var controlAfter = operations(point, controlResource, Map.of());
        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(updated).extracting(Group::date)
                    .containsExactly(today, today.minusDays(1), today.minusDays(2));
            softly.check(() -> assertOperationSequence(flatten(updated), List.of(newest, sent, older), List.of(13, 6, 10)));
            softly.check(() -> assertMovement(byDocument(flatten(updated), sent.getId()), "REMOVED", "OUT", 4, 6));
            softly.check(() -> assertOperationSequence(currentDay, List.of(newest), List.of(13)));
            softly.assertThat(recipient).singleElement().satisfies(row -> {
                assertThat(row.operationId()).isEqualTo(sent.getId());
                assertMovement(row, "ADDED", "IN", 4, 4);
            });
            softly.assertThat(relocations.getResourceStock(point.getId(), resource.getId(), ADMIN)).isEqualTo(13);
            softly.assertThat(relocations.getResourceStock(otherPoint.getId(), resource.getId(), ADMIN)).isEqualTo(4);
            softly.assertThat(controlAfter).containsExactlyElementsOf(control);
            softly.assertThat(relocations.getResourceStock(point.getId(), controlResource.getId(), ADMIN)).isEqualTo(9);
        });
    }

    @Test
    @TestCaseId("TC-FP-HIST-API-009")
    @Description("StorageIncidentModel з форми create-incident: storageId, dateTime, description, "
            + "resources[{resourceId,amount,batches:[{batchUuid,amount,isProduced:false}]}]. "
            + "Часткове списання використовує вибрану партію з GET, як useInventoryCreateIncident. "
            + "Пряма подія списує 3 один раз; DELETE відновлює запас та історію.")
    public void incidentAtPointDebitsStockOnceAndCancellationRestoresHistory() {
        var resource = resource("point-incident");
        var today = LocalDate.now(KYIV);
        var receipt = receive(point, resource, 10, today, "incident-before");
        receive(otherPoint, resource, 7, today, "incident-control");
        var control = operations(otherPoint, resource, Map.of());
        var incidents = new IncidentFixture(testContext, apiExecutor);
        var batchUuid = com.erp.utils.helpers.ProductionStockAssertions.requireBatchUuid(apiExecutor,
                point.getId(), ADMIN, resource.getId(), "incident-before-" + resource.getId(), false);
        int incidentId = incidents.createStorageIncident(ADMIN, point.getId(), resource.getId(), 3, batchUuid,
                "fp-history-point-incident-" + resource.getId());
        try {
            var groups = history(point, Map.of("resourceIds", resource.getId()));
            var rows = flatten(groups);
            SoftAssertions.assertSoftly(softly -> {
                softly.assertThat(rows).hasSize(2);
                softly.assertThat(rows.stream().filter(row -> row.operationId() == incidentId
                                && "INCIDENT_WRITE_OFF_INV".equals(row.operation())).toList())
                        .singleElement().satisfies(row -> assertMovement(row, "INCIDENT_WRITE_OFF_INV", "OUT", 3, 7));
                softly.assertThat(groups.stream().map(Group::totalOut).reduce(BigDecimal.ZERO, BigDecimal::add))
                        .isEqualByComparingTo("3");
                softly.assertThat(relocations.getResourceStock(point.getId(), resource.getId(), ADMIN)).isEqualTo(7);
                softly.assertThat(operations(otherPoint, resource, Map.of())).containsExactlyElementsOf(control);
            });
        } finally {
            incidents.deleteStorageIncident(ADMIN, point.getId(), incidentId);
            assertThat(relocations.getResourceStock(point.getId(), resource.getId(), ADMIN)).isEqualTo(10);
            assertThat(operations(point, resource, Map.of())).singleElement()
                    .satisfies(row -> {
                        assertThat(row.operationId()).isEqualTo(receipt.getId());
                        assertMovement(row, "ADDED", "IN", 10, 10);
                    });
            assertThat(operations(otherPoint, resource, Map.of())).containsExactlyElementsOf(control);
        }
    }

    @Test
    @TestCaseId("TC-FP-HIST-API-010")
    @Description("Власний PENDING FLIGHT запис після JDBC seed; клієнт WriteOffTab надсилає "
            + "PUT complete з writeOffIdentifiers. Перевіряються журнал, історія, запас і повторне проведення; "
            + "глобальний імпорт подій Файти не запускається.")
    public void completedFlightWriteOffAppearsExactlyOnceInPointHistory() throws Exception {
        var resource = resource("flight-write-off");
        var today = LocalDate.now(KYIV);
        receive(point, resource, 10, today, "flight-before");
        receive(otherPoint, resource, 7, today, "flight-control");
        var control = operations(otherPoint, resource, Map.of());
        try (var source = new FlyPointHistoryWriteOffFixture(point.getId())) {
            long documentId = source.seed(resource, 3);
            var payload = Map.of("writeOffIdentifiers", List.of(documentId));
            var complete = apiExecutor.execute(ApiEndpointDefinition.INVENTORY_WRITE_OFF_PUT_COMPLETE, ADMIN, payload);
            assertThat(complete.statusCode()).as(complete.asString()).isEqualTo(200);
            var journal = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.INVENTORY_WRITE_OFF_GET_PAGE,
                    ADMIN, Map.of("storageId", point.getId(), "size", 100));
            assertThat(journal.statusCode()).isEqualTo(200);
            Allure.addAttachment("Журнал власного списання", "application/json", journal.asString(), ".json");
            List<Map<String, Object>> documents = journal.jsonPath().getList("content");
            assertThat(documents.stream().filter(row -> ((Number) row.get("id")).longValue() == documentId).toList())
                    .singleElement().satisfies(row -> assertThat(row.get("status")).isEqualTo("COMPLETED"));
            var rows = operations(point, resource, Map.of());
            SoftAssertions.assertSoftly(softly -> {
                softly.assertThat(rows).hasSize(2);
                softly.assertThat(rows.stream().filter(row -> row.operationId() == documentId
                        && "WRITE_OFF".equals(row.operationSource())).toList()).singleElement()
                        .satisfies(row -> assertMovement(row, "REMOVED", "OUT", 3, 7));
                softly.assertThat(relocations.getResourceStock(point.getId(), resource.getId(), ADMIN)).isEqualTo(7);
                softly.assertThat(operations(otherPoint, resource, Map.of())).containsExactlyElementsOf(control);
            });
            Allure.step("Повторне проведення не має створювати другий рух");
            assertThat(apiExecutor.execute(ApiEndpointDefinition.INVENTORY_WRITE_OFF_PUT_COMPLETE, ADMIN, payload)
                    .statusCode()).isEqualTo(200);
            assertThat(operations(point, resource, Map.of())).containsExactlyElementsOf(rows);
            assertThat(relocations.getResourceStock(point.getId(), resource.getId(), ADMIN)).isEqualTo(7);
            assertThat(operations(otherPoint, resource, Map.of())).containsExactlyElementsOf(control);
        }
    }

    @Test
    @TestCaseId("TC-FP-HIST-API-003")
    public void historyFiltersResourcePeriodCounterpartySupplierAndType() {
        var supplier = "fp-history-filter-" + point.getId();
        var resource = resources.createUniqueResourceWithSupplier("fp-history-filter-alpha-", supplier);
        createdResources.add(resource);
        var control = resource("filter-zulu");
        var today = LocalDate.now(KYIV);
        receive(unit, resource, 12, today, "stock");
        var fromUnit = relocations.createSendAndFinishBySender(ADMIN, unit.getId(), point.getId(),
                resource.getId(), 8);
        var toOtherPoint = relocations.createSendAndFinishBySender(ADMIN, point.getId(), otherPoint.getId(),
                resource.getId(), 2);
        var controlReceipt = receive(point, control, 4, today, "filter-control");
        SoftAssertions.assertSoftly(softly -> {
            softly.check(() -> assertThat(operations(point, resource, Map.of()))
                    .extracting(Operation::operationId).containsExactlyInAnyOrder(fromUnit.getId(), toOtherPoint.getId()));
            softly.check(() -> assertThat(operations(point, resource, Map.of("storageIds", unit.getId())))
                    .extracting(Operation::operationId).containsExactly(fromUnit.getId()));
            softly.check(() -> assertThat(operations(point, resource, Map.of("storageIds", otherPoint.getId())))
                    .extracting(Operation::operationId).containsExactly(toOtherPoint.getId()));
            softly.check(() -> assertThat(flatten(history(point, Map.of("suppliers", supplier))))
                    .extracting(Operation::operationId).containsExactlyInAnyOrder(fromUnit.getId(), toOtherPoint.getId()));
            softly.check(() -> assertThat(flatten(history(point, Map.of("resourceCategoryIds",
                    testContext.get(ContextKey.SHARED_RESOURCE_CATEGORY_ID)))))
                    .extracting(Operation::operationId)
                    .contains(fromUnit.getId(), toOtherPoint.getId(), controlReceipt.getId()));
            softly.check(() -> assertThat(flatten(history(point, Map.of("assetCategories", "REGULAR"))))
                    .extracting(Operation::operationId).contains(fromUnit.getId(), toOtherPoint.getId(), controlReceipt.getId()));
            softly.check(() -> assertThat(flatten(history(point, Map.of("suppliers", supplier + "-absent")))).isEmpty());
            softly.check(() -> assertThat(operations(point, resource, Map.of("toDate", today.minusDays(1).toString()))).isEmpty());
            softly.check(() -> assertThat(history(point, Map.of("fromDate", today.toString(),
                    "toDate", today.toString(), "sort", "resource,asc")))
                    .extracting(group -> group.resource().name()).containsSubsequence(resource.getName(), control.getName()));
            softly.check(() -> assertThat(operations(point, resource, Map.of("sort", "operation,asc")))
                    .extracting(Operation::operation).containsExactly("ADDED", "REMOVED"));
            softly.check(() -> assertThat(operations(point, resource, Map.of("sort", "operation,desc")))
                    .extracting(Operation::operation).containsExactly("REMOVED", "ADDED"));
        });
    }

    @Test
    @TestCaseId("TC-FP-HIST-API-004")
    public void simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock() throws Exception {
        var resource = resource("race");
        var today = LocalDate.now(KYIV);
        var middle = receive(point, resource, 10, today.minusDays(1), "race-before");
        receive(otherPoint, resource, 40, today.minusDays(1), "race-control");
        var control = operations(otherPoint, resource, Map.of());
        var gate = new CyclicBarrier(2);
        try (var workers = Executors.newFixedThreadPool(2)) {
            var left = workers.submit(concurrentReceipt(resource, today.minusDays(2), 3, "race-left", gate));
            var right = workers.submit(concurrentReceipt(resource, today, 5, "race-right", gate));
            var first = left.get(45, TimeUnit.SECONDS);
            var second = right.get(45, TimeUnit.SECONDS);
            Allure.addAttachment("Інтервали двох запитів (nanoseconds)", first + "\n" + second);
            assertThat(Math.max(first.started(), second.started())).isLessThan(Math.min(first.finished(), second.finished()));
            var history = operations(point, resource, Map.of());
            SoftAssertions.assertSoftly(softly -> {
                softly.assertThat(history).hasSize(3);
                softly.check(() -> assertMovement(byDocument(history, first.documentId()), "ADDED", "IN", 3, 3));
                softly.check(() -> assertMovement(byDocument(history, middle.getId()), "ADDED", "IN", 10, 13));
                softly.check(() -> assertMovement(byDocument(history, second.documentId()), "ADDED", "IN", 5, 18));
                softly.assertThat(relocations.getResourceStock(point.getId(), resource.getId(), ADMIN)).isEqualTo(18);
                softly.assertThat(operations(otherPoint, resource, Map.of())).containsExactlyElementsOf(control);
            });
        }
    }

    @Test
    @TestCaseId("TC-FP-HIST-API-005")
    public void conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory() throws Exception {
        var resource = resource("conflict");
        var today = LocalDate.now(KYIV);
        var receipt = receive(point, resource, 10, today, "conflict-before");
        var historyBefore = operations(point, resource, Map.of());
        assertThat(historyBefore).singleElement().satisfies(r -> assertMovement(r, "ADDED", "IN", 10, 10));
        assertThat(operations(otherPoint, resource, Map.of())).isEmpty();
        var first = RelocationDataFactory.buildSendRequest(point.getId(), otherPoint.getId(),
                resource.getId(), 7, "fp-history-conflict-first").toBuilder().date(today).build();
        var second = first.toBuilder().description("fp-history-conflict-second").build();
        var gate = new CyclicBarrier(2);
        try (var workers = Executors.newFixedThreadPool(2)) {
            var left = workers.submit(concurrentIssue(first, gate));
            var right = workers.submit(concurrentIssue(second, gate));
            var outcomes = List.of(left.get(45, TimeUnit.SECONDS), right.get(45, TimeUnit.SECONDS));
            Allure.addAttachment("Результати конкурентної видачі",
                    outcomes.stream().map(result -> "%d %d %d".formatted(result.response().statusCode(),
                            result.started(), result.finished())).toList().toString());
            var created = outcomes.stream().filter(result -> result.response().statusCode() == 200)
                    .map(result -> result.response().as(RelocationResponse.class)).toList();
            RelocationResponse issue = null;
            try {
                assertThat(Math.max(outcomes.get(0).started(), outcomes.get(1).started()))
                        .isLessThan(Math.min(outcomes.get(0).finished(), outcomes.get(1).finished()));
                assertThat(created).as("Зі спільних 10 одиниць прийнята лише одна видача по 7").hasSize(1);
                assertThat(outcomes.stream().map(result -> result.response().statusCode()).filter(code -> code != 200).toList())
                        .singleElement().satisfies(code -> assertThat(code).isIn(400, 409, 422));
                issue = relocations.resolve(ADMIN, created.getFirst().getId(), point.getId(), RelocationState.FINISHED);
            } finally {
                if (issue == null) {
                    for (var document : created) {
                        relocations.deleteRelocation(ADMIN, document.getId(), point.getId());
                    }
                }
            }
            var source = operations(point, resource, Map.of());
            assertThat(source).hasSize(2);
            assertMovement(byDocument(source, receipt.getId()), "ADDED", "IN", 10, 10);
            assertMovement(byDocument(source, issue.getId()), "REMOVED", "OUT", 7, 3);
            assertThat(operations(otherPoint, resource, Map.of())).singleElement()
                    .satisfies(row -> assertMovement(row, "ADDED", "IN", 7, 7));
            assertThat(relocations.getResourceStock(point.getId(), resource.getId(), ADMIN)).isEqualTo(3);
        }
    }

    @Test
    @TestCaseId("TC-FP-HIST-API-006")
    public void keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit() {
        var unrelatedUnit = track(storages.createUnitStorage(root.getId(), "fp-history-unrelated-unit-"));
        var unrelatedPoint = track(storages.createFlyPointStorage(unrelatedUnit.getId(), "fp-history-unrelated-point-"));
        var resource = resource("rights");
        var today = LocalDate.now(KYIV);
        var own = receive(point, resource, 8, today, "rights-own");
        receive(unrelatedPoint, resource, 13, today, "rights-unrelated");
        var keeper = users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.UNIT_KOMIRNIK, List.of(unit));
        var role = UserRole.PRIMARY_LOCATION_OWNER;
        apiExecutor.setSessionForRole(role, keeper.username(), keeper.password());
        try {
            var visible = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.FLY_POINT_GET_OPERATION_HISTORY,
                    role, Map.of("resourceIds", resource.getId()), point.getId());
            assertThat(visible.statusCode()).isEqualTo(200);
            assertThat(flatten(visible.as(HistoryPage.class).content())).singleElement()
                    .satisfies(r -> assertThat(r.operationId()).isEqualTo(own.getId()));
            var denied = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.FLY_POINT_GET_OPERATION_HISTORY,
                    role, Map.of("resourceIds", resource.getId()), unrelatedPoint.getId());
            Allure.addAttachment("Стан запитів до своєї і сторонньої точки", visible.statusCode() + " / " + denied.statusCode());
            assertThat(denied.statusCode()).isEqualTo(403);
        } finally {
            apiExecutor.restoreDefaultSessionForRole(role);
        }
    }

    @Test
    @TestCaseId("TC-FP-HIST-API-007")
    public void lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory() {
        var resource = resource("low-value");
        var writeOffs = new LowValueWriteOffFixture(testContext, apiExecutor);
        writeOffs.setCategory(resource, "LOW_VALUE_ITEM");
        var today = LocalDate.now(KYIV);
        var receipt = receive(point, resource, 10, today, "low-value-before");
        receive(otherPoint, resource, 7, today, "low-value-control");
        var control = operations(otherPoint, resource, Map.of());
        var document = writeOffs.create(ADMIN, writeOffs.body(point.getId(),
                List.of(LowValueWriteOffFixture.asset(resource.getId(), 3))));
        try {
            Allure.step("Перечитати списання малоцінного ресурсу та історію контрольної точки");
            var rows = operations(point, resource, Map.of());
            SoftAssertions.assertSoftly(softly -> {
                softly.assertThat(rows).hasSize(2);
                softly.assertThat(rows.stream().filter(r -> "LOW_VALUE_WRITE_OFF".equals(r.operation())).toList())
                        .singleElement().satisfies(row -> {
                            assertThat(row.operationId()).isEqualTo(document);
                            assertMovement(row, "LOW_VALUE_WRITE_OFF", "OUT", 3, 7);
                        });
                softly.assertThat(relocations.getResourceStock(point.getId(), resource.getId(), ADMIN)).isEqualTo(7);
                softly.assertThat(operations(otherPoint, resource, Map.of())).containsExactlyElementsOf(control);
            });
        } finally {
            Allure.step("Скасувати власне списання та підтвердити видалення повторним GET");
            writeOffs.remove(document, point.getId());
            assertThat(relocations.getResourceStock(point.getId(), resource.getId(), ADMIN)).isEqualTo(10);
            assertThat(operations(point, resource, Map.of())).singleElement()
                    .satisfies(row -> {
                        assertThat(row.operationId()).isEqualTo(receipt.getId());
                        assertMovement(row, "ADDED", "IN", 10, 10);
                    });
            assertThat(operations(otherPoint, resource, Map.of())).containsExactlyElementsOf(control);
        }
    }

    private Callable<ReceiptInterval> concurrentReceipt(ResourceResponse resource, LocalDate date, int amount,
                                                        String batch, CyclicBarrier gate) {
        return () -> {
            gate.await(20, TimeUnit.SECONDS);
            long started = System.nanoTime();
            var receipt = receive(point, resource, amount, date, batch);
            return new ReceiptInterval(receipt.getId(), started, System.nanoTime());
        };
    }

    private Callable<IssueInterval> concurrentIssue(RelocationOutputRequest request, CyclicBarrier gate) {
        return () -> {
            gate.await(20, TimeUnit.SECONDS);
            long started = System.nanoTime();
            var response = relocations.sendRaw(ADMIN, request);
            return new IssueInterval(response, started, System.nanoTime());
        };
    }

    private StorageResponse track(StorageResponse location) {
        createdLocations.add(location);
        return location;
    }

    private ResourceResponse resource(String suffix) {
        var resource = resources.createUniqueResource("fp-history-" + suffix + "-");
        createdResources.add(resource);
        return resource;
    }

    private RelocationResponse receive(StorageResponse target, ResourceResponse resource, int amount,
                                       LocalDate date, String batch) {
        return relocations.createExternalReceive(ADMIN, target.getId(), resource.getId(), amount,
                batch + "-" + resource.getId(), false, date);
    }

    private List<Operation> operations(StorageResponse location, ResourceResponse resource, Map<String, ?> query) {
        var params = new HashMap<String, Object>(query);
        params.put("resourceIds", resource.getId());
        return flatten(history(location, params));
    }

    @Step("Перечитати історію точки з відбором {query}")
    private List<Group> history(StorageResponse location, Map<String, ?> query) {
        var params = new HashMap<String, Object>(query);
        params.put("size", 100);
        var response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.FLY_POINT_GET_OPERATION_HISTORY, ADMIN, params, location.getId());
        Allure.addAttachment("Історія точки " + location.getId(), "application/json", response.asString(), ".json");
        assertThat(response.statusCode()).as("GET history of %s", location.getId()).isEqualTo(200);
        return response.as(HistoryPage.class).content();
    }

    private static List<Operation> flatten(List<Group> groups) {
        return groups.stream().flatMap(group -> group.operations().stream()).toList();
    }

    private static Operation byDocument(List<Operation> operations, long documentId) {
        var matches = operations.stream().filter(row -> row.operationId() == documentId).toList();
        assertThat(matches).as("Запис історії для документа %s", documentId).hasSize(1);
        return matches.getFirst();
    }

    private static void assertMovement(Operation row, String operation, String direction, int amount, int balance) {
        assertThat(row.operation()).isEqualTo(operation);
        assertThat(row.direction()).isEqualTo(direction);
        assertThat(row.amount()).isEqualByComparingTo(BigDecimal.valueOf(amount));
        assertThat(row.balanceAfter()).as("Залишок після операції %s", row.operationId())
                .isEqualByComparingTo(BigDecimal.valueOf(balance));
    }

    private static void assertOperationSequence(List<Operation> operations, List<RelocationResponse> documents,
                                                List<Integer> balances) {
        assertThat(operations).extracting(Operation::operationId)
                .containsExactlyElementsOf(documents.stream().map(RelocationResponse::getId).toList());
        for (int index = 0; index < operations.size(); index++) {
            assertThat(operations.get(index).balanceAfter()).isEqualByComparingTo(BigDecimal.valueOf(balances.get(index)));
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private record HistoryPage(List<Group> content) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    private record Group(LocalDate date, Reference resource, List<Operation> operations, BigDecimal totalOut) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    private record Reference(long id, String name) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    private record Operation(long id, long operationId, String operation, String operationSource, String direction,
                             BigDecimal amount, BigDecimal balanceAfter, Reference otherStorage) {}

    private record ReceiptInterval(long documentId, long started, long finished) {}

    private record IssueInterval(Response response, long started, long finished) {}
}
