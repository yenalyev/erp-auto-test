package com.erp.tests.functional.non_series_production;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.NonSeriesTransferFixture;
import com.erp.models.response.*;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Supplier;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Non-series production")
@Feature("CPMA-1066: transferable non-series results")
public class NonSeriesTransferApiTest extends BaseFunctionalTest {
    private NonSeriesTransferFixture data;
    private boolean ownerBound;

    @AfterMethod(alwaysRun = true)
    public void cleanupTransferData() {
        try { if (data != null) data.cleanup(); }
        finally {
            data = null;
            if (ownerBound) apiExecutor.restoreDefaultSessionForRole(UserRole.SECONDARY_LOCATION_OWNER);
            ownerBound = false;
        }
    }

    private void prepare() {
        data = new NonSeriesTransferFixture(testContext, apiExecutor);
        data.prepare();
    }

    @Test @TestCaseId("TC-NSP-MOVE-API-001")
    @Description("Клієнт POST: newProduct(name,measurementUnitId,categoryId), amount=10, usage=2; без product/status. Повторний GET, прапорець nonSeries, партія, PRODUCED/USED та ізоляція B/C.")
    public void outputIsStockResourceWithBatchWithoutStatus() {
        prepare();
        var response = data.readRaw();
        assertThat(response.statusCode()).isEqualTo(200);
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID);
        assertThat(response.jsonPath().getMap("")).doesNotContainKey("status");
        assertThat(data.read()).isEqualTo(data.main);
        assertThat(data.resources.getById(UserRole.ADMIN, data.productId()).getNonSeries()).isTrue();
        assertThat(data.main.getProductUnit().getId()).isEqualTo(data.raw.getUnit().getId());
        assertThat(data.main.getProductBatchUuid()).isNotNull();
        assertThat(data.main.getProductBatchName()).isNotBlank();
        data.assertStock(10, 0);
        var history = data.inventory.parseOperationHistory(data.inventory.getOperationHistoryToday(data.a.getId(), UserRole.ADMIN));
        assertThat(history.getOperationHistoryList().stream().filter(r -> r.getResource().getId().equals(data.productId())
                && "PRODUCED".equals(r.getResourceOperationType())).map(ResourceHistoryResponse::getAmount).toList())
                .containsExactly(10.0);
        assertThat(history.getOperationHistoryList().stream().filter(r -> r.getResource().getId().equals(data.raw.getId())
                && "USED".equals(r.getResourceOperationType())).map(ResourceHistoryResponse::getAmount).toList())
                .containsExactly(20.0);
    }

    @Test @TestCaseId("TC-NSP-MOVE-API-002")
    @Description("POST send з batchUuid/isProduced=true: A→B 4, приймання; потім решта 6. GET залишків/партій і незмінного snapshot виробництва, сировини й C.")
    public void partialThenFullTransferPreservesBatchAndProduction() {
        prepare();
        data.transfer(4);
        data.assertStock(6, 4);
        assertBatch(data.b.getId(), 4);
        data.transfer(6);
        data.assertStock(0, 10);
        assertBatch(data.b.getId(), 10);
        assertThat(data.read()).isEqualTo(data.main);
    }

    private void assertBatch(long location, double amount) {
        var batches = ProductionStockAssertions.queryBatches(apiExecutor, location, UserRole.ADMIN,
                data.productId(), true, data.main.getProductBatchName());
        assertThat(batches).singleElement().satisfies(batch -> {
            assertThat(batch.getBatchUuid()).isEqualTo(data.main.getProductBatchUuid());
            assertThat(batch.getAmount()).isEqualTo(amount);
        });
    }

    @Test @TestCaseId("TC-NSP-MOVE-API-003")
    @Description("Snapshot → send 11 при залишку 10 та send 0. Обидві операції відхилені без зміни всіх власних залишків і виробничого запису.")
    public void overdrawAndZeroTransferLeaveStockUnchanged() {
        prepare();
        var before = data.stocks();
        for (double amount : List.of(11.0, 0.0)) {
            var response = data.send(data.sendRequest(data.b.getId(), amount), UserRole.ADMIN);
            assertThat(response.statusCode()).as(response.asString()).isIn(400, 409, 422);
            assertThat(data.stocks()).isEqualTo(before);
            assertThat(data.read()).isEqualTo(data.main);
        }
    }

    @Test(groups = "nsp-description") @TestCaseId("TC-NSP-MOVE-API-004")
    @Description("Arrange→transfer 7→replay PUT snapshot з amount=6; DELETE джерела. Зовнішні результати вже на B: контрольована відмова, жодного часткового rollback.")
    public void reductionAndDeletionCannotInvalidateMovedOutput() {
        prepare();
        data.transfer(7);
        var before = data.stocks();
        var update = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_PUT_UPDATE, UserRole.ADMIN,
                data.updateRequest().toBuilder().amount(BigDecimal.valueOf(6)).build(), data.main.getId());
        assertThat(update.statusCode()).as(update.asString()).isIn(400, 409, 422);
        assertThat(data.stocks()).isEqualTo(before);
        var deletion = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_DELETE, UserRole.ADMIN,
                null, data.main.getId(), data.a.getId());
        assertThat(deletion.statusCode()).as(deletion.asString()).isIn(400, 409, 422);
        assertThat(data.stocks()).isEqualTo(before);
        assertThat(data.read()).isEqualTo(data.main);
    }

    @Test @TestCaseId("TC-NSP-MOVE-API-005")
    @Description("Два збережені payload send 7+7 з однієї партії 10, авторизація прогріта; latch і зафіксоване перекриття. Рівно один успіх, залишок A=3, B/C не зараховані до приймання.")
    public void competingTransfersCannotDoubleSpendOutput() throws Exception {
        prepare();
        var first = data.sendRequest(data.b.getId(), 7);
        var second = data.sendRequest(data.b.getId(), 7);
        var responses = race(() -> data.send(first, UserRole.ADMIN), () -> data.send(second, UserRole.ADMIN));
        assertThat(responses.stream().filter(r -> r.statusCode() == 200).count()).isEqualTo(1);
        assertThat(responses.stream().filter(r -> r.statusCode() != 200).map(Response::statusCode).toList())
                .allMatch(status -> Set.of(400, 409, 422).contains(status));
        data.assertStock(3, 0);
        assertThat(data.read()).isEqualTo(data.main);
    }

    @Test @TestCaseId("TC-NSP-MOVE-API-006")
    @Description("Сумісні конкурентні send 4+6 зі спільної партії 10. Погоджено: допустимий контрольований 409 з безпечним повтором після GET; обидві передачі зрештою зберігаються, A=0, точні суми 4/6, сировина/C незмінні.")
    public void compatibleTransfersDoNotLoseStockUpdates() throws Exception {
        prepare();
        var first = data.sendRequest(data.b.getId(), 4);
        var second = data.sendRequest(data.b.getId(), 6);
        var responses = new ArrayList<>(race(() -> data.send(first, UserRole.ADMIN), () -> data.send(second, UserRole.ADMIN)));
        for (int i = 0; i < responses.size(); i++) {
            var response = responses.get(i);
            assertThat(response.statusCode()).as(response.asString()).isIn(200, 409);
            if (response.statusCode() == 409) {
                assertThat(data.stock(data.a.getId(), data.productId())).isEqualTo(i == 0 ? 4 : 6);
                response = data.send(i == 0 ? first : second, UserRole.ADMIN);
                assertThat(response.statusCode()).as("Safe replay after conflict: %s", response.asString()).isEqualTo(200);
                responses.set(i, response);
            }
        }
        assertThat(responses.stream().map(r -> r.as(RelocationResponse.class).getId()).toList()).doesNotHaveDuplicates();
        assertThat(responses.stream().map(r -> r.as(RelocationResponse.class).getItems().getFirst().getAmount().doubleValue()).toList())
                .containsExactlyInAnyOrder(4.0, 6.0);
        data.assertStock(0, 0);
    }

    @Test @TestCaseId("TC-NSP-MOVE-API-007")
    @Description("Два конкурентні POST одного productResourceId amount=2, один snapshot. Нові унікальні партії/номери, точні output=14, raw=72, B/C=0; GET кожного успішного запису.")
    public void simultaneousProductionMintsDistinctBatches() throws Exception {
        prepare();
        var first = data.existingRequest(2);
        var second = data.existingRequest(2);
        var responses = race(() -> data.post(first, UserRole.ADMIN), () -> data.post(second, UserRole.ADMIN));
        assertThat(responses).allSatisfy(r -> assertThat(r.statusCode()).as(r.asString()).isEqualTo(200));
        var records = responses.stream().map(r -> r.as(NonSeriesProductionResponse.class)).toList();
        assertThat(records).extracting(NonSeriesProductionResponse::getProductBatchUuid).doesNotHaveDuplicates().doesNotContainNull();
        assertThat(records).extracting(NonSeriesProductionResponse::getProductBatchName).doesNotHaveDuplicates();
        for (var record : records) {
            var read = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.ADMIN,
                    null, record.getId(), data.a.getId());
            assertThat(read.statusCode()).isEqualTo(200);
            assertThat(read.as(NonSeriesProductionResponse.class)).usingRecursiveComparison()
                    .withComparatorForType(BigDecimal::compareTo, BigDecimal.class).isEqualTo(record);
        }
        assertThat(data.stock(data.a.getId(), data.productId())).isEqualTo(14);
        assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(72);
        assertThat(data.stock(data.b.getId(), data.productId())).isZero();
        assertThat(data.stock(data.c.getId(), data.productId())).isZero();
    }

    @Test @TestCaseId("TC-NSP-MOVE-API-008")
    @Description("Власний owner A: POST на today-2 дозволений, today-3 відхилений; admin може today-3. Новий контракт без status; дати рахуються від start. Cleanup усіх прийнятих записів.")
    public void twoDayBoundaryUsesStartAndAdminMayBackdate() {
        prepare(); bindOwner();
        var boundary = data.existingRequest(1).toBuilder().start(NonSeriesTransferFixture.today().minusDays(2)).build();
        var boundaryRecord = data.create(boundary, UserRole.SECONDARY_LOCATION_OWNER);
        var before = data.stocks();
        var old = boundary.toBuilder().start(NonSeriesTransferFixture.today().minusDays(3)).build();
        var rejected = data.post(old, UserRole.SECONDARY_LOCATION_OWNER);
        assertThat(rejected.statusCode()).as(rejected.asString()).isEqualTo(400);
        assertThat(data.stocks()).isEqualTo(before);
        var oldRecord = data.create(old, UserRole.ADMIN);
        assertThat(data.stock(data.a.getId(), data.productId())).isEqualTo(12);
        assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(76);
        var saved = data.stocks();
        var bypass = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_PUT_UPDATE, UserRole.SECONDARY_LOCATION_OWNER,
                old.toBuilder().start(NonSeriesTransferFixture.today()).description("attempted bypass").build(), oldRecord.getId());
        assertThat(bypass.statusCode()).as(bypass.asString()).isEqualTo(400);
        var deletion = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_DELETE, UserRole.SECONDARY_LOCATION_OWNER,
                null, oldRecord.getId(), data.a.getId());
        assertThat(deletion.statusCode()).as(deletion.asString()).isEqualTo(400);
        assertThat(data.stocks()).isEqualTo(saved);
        var unchanged = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.ADMIN,
                null, oldRecord.getId(), data.a.getId());
        assertThat(unchanged.statusCode()).isEqualTo(200);
        assertThat(unchanged.as(NonSeriesProductionResponse.class).getStart()).isEqualTo(old.getStart());
        assertThat(unchanged.as(NonSeriesProductionResponse.class).getDescription()).isEqualTo(old.getDescription());
        var adminUpdate = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_PUT_UPDATE, UserRole.ADMIN,
                old.toBuilder().description("admin backdated update").build(), oldRecord.getId());
        assertThat(adminUpdate.statusCode()).as(adminUpdate.asString()).isEqualTo(200);
        assertThat(data.stocks()).isEqualTo(saved);
        var allowedUpdate = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_PUT_UPDATE, UserRole.SECONDARY_LOCATION_OWNER,
                boundary.toBuilder().description("owner boundary update").build(), boundaryRecord.getId());
        assertThat(allowedUpdate.statusCode()).as(allowedUpdate.asString()).isEqualTo(200);
        var readBoundary = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.SECONDARY_LOCATION_OWNER,
                null, boundaryRecord.getId(), data.a.getId());
        assertThat(readBoundary.statusCode()).isEqualTo(200);
        assertThat(readBoundary.as(NonSeriesProductionResponse.class).getDescription()).isEqualTo("owner boundary update");
        assertThat(data.stocks()).isEqualTo(saved);
        var allowedDelete = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_DELETE, UserRole.SECONDARY_LOCATION_OWNER,
                null, boundaryRecord.getId(), data.a.getId());
        assertThat(allowedDelete.statusCode()).as(allowedDelete.asString()).isEqualTo(200);
        data.untrackProduction(boundaryRecord.getId());
        assertThat(apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.SECONDARY_LOCATION_OWNER,
                null, boundaryRecord.getId(), data.a.getId()).statusCode()).isIn(400, 404);
        assertThat(data.stock(data.a.getId(), data.productId())).isEqualTo(11);
        assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(78);
        assertThat(data.stock(data.b.getId(), data.productId())).isZero();
        assertThat(data.stock(data.c.getId(), data.productId())).isZero();
    }

    @Test @TestCaseId("TC-NSP-MOVE-API-009")
    @Description("Owner прив’язаний лише до власної A. Send із чужої C відхилено 403; дозволена send A→B не списує сировину, C незмінна. Відхилений PUT з storageId=B не переносить сам запис.")
    public void ownerScopeCannotBeForgedByStorageId() {
        prepare(); bindOwner();
        var before = data.stocks();
        var forbidden = data.send(data.sendRequest(data.b.getId(), 1).toBuilder().senderId(data.c.getId()).build(), UserRole.SECONDARY_LOCATION_OWNER);
        assertThat(forbidden.statusCode()).as(forbidden.asString()).isEqualTo(403);
        var forged = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_PUT_UPDATE, UserRole.SECONDARY_LOCATION_OWNER,
                data.updateRequest().toBuilder().storageId(data.b.getId()).build(), data.main.getId());
        assertThat(forged.statusCode()).as(forged.asString()).isEqualTo(403);
        assertThat(data.stocks()).isEqualTo(before);
        assertThat(data.read()).isEqualTo(data.main);
        var allowed = data.send(data.sendRequest(data.b.getId(), 1), UserRole.SECONDARY_LOCATION_OWNER);
        assertThat(allowed.statusCode()).as(allowed.asString()).isEqualTo(200);
        data.assertStock(9, 0);
    }

    @Test @TestCaseId("TC-NSP-MOVE-API-010")
    @Description("Суміжна регресія нового контракту: POST існуючого productResourceId=2 → PUT snapshot amount=3 → GET total → DELETE → GET total. Точні output/raw, незмінність сусіднього виробництва і B/C.")
    public void editDeleteAndFilteredTotalPreserveSibling() {
        prepare();
        var body = data.existingRequest(2);
        var created = data.create(body, UserRole.ADMIN);
        var updated = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_PUT_UPDATE, UserRole.ADMIN,
                body.toBuilder().amount(BigDecimal.valueOf(3)).build(), created.getId());
        assertThat(updated.statusCode()).as(updated.asString()).isEqualTo(200);
        assertThat(data.stock(data.a.getId(), data.productId())).isEqualTo(13);
        assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(74);
        assertTotal(13);
        var deleted = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_DELETE, UserRole.ADMIN,
                null, created.getId(), data.a.getId());
        assertThat(deleted.statusCode()).as(deleted.asString()).isEqualTo(200);
        data.untrackProduction(created.getId());
        var gone = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.ADMIN,
                null, created.getId(), data.a.getId());
        assertThat(gone.statusCode()).isIn(400, 404);
        data.assertStock(10, 0);
        assertTotal(10);
        assertThat(data.read()).isEqualTo(data.main);
    }

    private void assertTotal(double amount) {
        var query = Map.<String, Object>of("storageIds", List.of(data.a.getId()), "productSearch", data.main.getProduct());
        var total = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_TOTAL, UserRole.ADMIN, query);
        assertThat(total.statusCode()).isEqualTo(200);
        assertThat(total.jsonPath().getDouble("totalAmount")).isEqualTo(amount);
        var page = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_ALL, UserRole.ADMIN, query);
        assertThat(page.statusCode()).isEqualTo(200);
        assertThat(page.jsonPath().getList("content", NonSeriesProductionResponse.class).stream()
                .mapToDouble(p -> p.getAmount().doubleValue()).sum()).isEqualTo(amount);
    }

    @Test @TestCaseId("TC-NSP-MOVE-API-011")
    @Description("Невалідні POST: regular resource замість nonSeries та amount=0. Повторний GET залишків та сусіднього виробництва після кожної відмови.")
    public void invalidProductAndAmountDoNotCreatePhantomStock() {
        prepare();
        var before = data.stocks();
        var badProduct = data.existingRequest(1).toBuilder().productResourceId(data.raw.getId()).build();
        for (var body : List.of(badProduct, data.existingRequest(0))) {
            var response = data.post(body, UserRole.ADMIN);
            assertThat(response.statusCode()).as(response.asString()).isEqualTo(400);
            assertThat(data.stocks()).isEqualTo(before);
            assertThat(data.read()).isEqualTo(data.main);
        }
    }

    private void bindOwner() {
        var actor = data.users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER, List.of(data.a));
        apiExecutor.setSessionForRole(UserRole.SECONDARY_LOCATION_OWNER, actor.username(), actor.password());
        ownerBound = true;
        assertThat(data.users.getMe(UserRole.SECONDARY_LOCATION_OWNER).getAllowedStorageIds()).contains(data.a.getId()).doesNotContain(data.b.getId(), data.c.getId());
    }

    private record Timed(Response response, long start, long end) {}

    @SafeVarargs
    private final List<Response> race(Supplier<Response>... actions) throws Exception {
        // Warm the actual role/session before either request waits at the barrier.
        assertThat(apiExecutor.execute(ApiEndpointDefinition.USER_GET_ME, UserRole.ADMIN).statusCode()).isEqualTo(200);
        ExecutorService pool = Executors.newFixedThreadPool(actions.length);
        CountDownLatch ready = new CountDownLatch(actions.length), start = new CountDownLatch(1);
        List<Future<Timed>> futures = new ArrayList<>();
        try {
            for (var action : actions) futures.add(pool.submit(() -> {
                ready.countDown();
                if (!start.await(20, TimeUnit.SECONDS)) throw new IllegalStateException("Race barrier timed out");
                long began = System.nanoTime();
                Response response = action.get();
                return new Timed(response, began, System.nanoTime());
            }));
            assertThat(ready.await(20, TimeUnit.SECONDS)).isTrue();
            start.countDown();
            List<Timed> results = new ArrayList<>();
            for (var future : futures) results.add(future.get(90, TimeUnit.SECONDS));
            Allure.addAttachment("Concurrent request intervals", results.stream()
                    .map(r -> r.start + ".." + r.end + ": HTTP " + r.response.statusCode()).toList().toString());
            assertThat(results.stream().mapToLong(Timed::start).max().orElseThrow())
                    .as("Client request intervals overlap").isLessThan(results.stream().mapToLong(Timed::end).min().orElseThrow());
            return results.stream().map(Timed::response).toList();
        } finally { start.countDown(); pool.shutdownNow(); pool.awaitTermination(30, TimeUnit.SECONDS); }
    }
}
