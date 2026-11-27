package com.erp.tests.functional.relocation;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.BattalionInternalRequestFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.Supplier;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.BattalionInternalRequestFixture.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Внутрішні запити батальйонів")
public class BattalionInternalRequestApiTest extends BaseFunctionalTest {
    private BattalionInternalRequestFixture f;

    @BeforeClass(alwaysRun = true)
    public void prepareScenario() {
        f = new BattalionInternalRequestFixture(testContext, apiExecutor);
        f.prepare(getPlaywrightSessionProvider());
    }

    @AfterMethod(alwaysRun = true)
    public void closeScenarioRequests() { if (f != null) f.closeRequests(); }

    @AfterClass(alwaysRun = true)
    public void cleanupScenario() { if (f != null) f.cleanup(); }

    @Test @TestCaseId("TC-BIR-API-001")
    @Description("Real UI POST /batch: requesterStorageId + requests[supplierStorageId,note,lines(resourceId,amount)]. LOCATION-scoped create is required; read alone and another location cannot create. Grant changes are restored in finally.")
    public void creationPermissionIsScoped() {
        Map<String, Double> before = f.stock();
        Set<Long> ids = f.ids(f.requester.getId());
        assertThat(f.create(OUTSIDER, f.payload(1)).statusCode()).isEqualTo(403);
        long id = f.create(1);
        success(f.get(REQUESTER, id));
        assertThat(f.get(OUTSIDER, id).statusCode()).isIn(403, 404);
        f.removeCreatePermission();
        try {
            success(f.get(REQUESTER, id));
            assertThat(f.create(REQUESTER, f.payload(1)).statusCode()).isEqualTo(403);
            assertThat(f.ids(f.requester.getId())).containsExactlyInAnyOrderElementsOf(union(ids, id));
            assertThat(f.stock()).isEqualTo(before);
        } finally {
            // This class's following scenarios require the original exact grant set.
            new com.erp.fixtures.AccessFixture(testContext, apiExecutor).ensureGrants(f.requesterActor.userId(),
                    List.of(), List.of(f.createKey), com.erp.models.access.GrantScopeKind.LOCATION, f.requester.getId());
            apiExecutor.evictSessionForRole(REQUESTER);
        }
    }

    @Test @TestCaseId("TC-BIR-API-002")
    @Description("Suppliers/sources use selected storageId. A mixed batch with one same-battalion supplier and one foreign-battalion supplier must be rejected atomically.")
    public void suppliersAndSourcesStayInBattalion() {
        Response r = apiExecutor.executeWithQueryParams(LOCATION_REQUEST_SUPPLIERS, REQUESTER, Map.of("storageId", f.requester.getId()));
        success(r);
        assertThat(longIds(r, "id")).contains(f.supplier.getId()).doesNotContain(f.requester.getId(), f.foreign.getId(), f.otherBattalion.getId());
        Response reverse = apiExecutor.executeWithQueryParams(LOCATION_REQUEST_SUPPLIERS, OUTSIDER, Map.of("storageId", f.foreign.getId()));
        success(reverse);
        assertThat(longIds(reverse, "id")).contains(f.otherBattalion.getId()).doesNotContain(f.requester.getId(), f.supplier.getId(), f.battalion.getId());
        Response sources = sources();
        assertThat(longIds(sources, "[0].sources.storageId")).contains(f.supplier.getId()).doesNotContain(f.foreign.getId());
        Set<Long> before = f.ids(f.requester.getId());
        Map<String, Double> stock = f.stock();
        Map<String, Object> body = new HashMap<>(f.payload(1));
        List<Object> requests = new ArrayList<>((List<?>) body.get("requests"));
        requests.add(((List<?>) f.payload(f.foreign.getId(), 1).get("requests")).getFirst());
        body.put("requests", requests);
        assertThat(f.create(REQUESTER, body).statusCode()).isEqualTo(400);
        assertThat(f.ids(f.requester.getId())).isEqualTo(before);
        assertThat(f.stock()).isEqualTo(stock);
    }

    @Test @TestCaseId("TC-BIR-API-003")
    public void stockIsVisibleWithoutSupplierInventoryGrant() {
        f.resetStock();
        Map<String, Double> before = f.stock();
        Response r = sources();
        assertThat(r.jsonPath().getDouble("[0].requesterAmount")).isEqualTo(3);
        assertThat(r.jsonPath().getDouble("[0].sources.find { it.storageId == " + f.supplier.getId() + " }.freeAmount")).isEqualTo(10);
        assertThat(longIds(r, "[0].sources.storageId")).doesNotContain(f.foreign.getId());
        assertThat(apiExecutor.execute(STORAGE_INVENTORY_GET, REQUESTER, null, f.supplier.getId()).statusCode()).isEqualTo(403);
        assertThat(f.stock()).isEqualTo(before);
    }

    @Test @TestCaseId("TC-BIR-API-004")
    public void commentsAndListsPersist() {
        Map<String, Double> before = f.stock();
        long id = f.create(2);
        Response r = f.get(REQUESTER, id);
        success(r);
        assertThat(r.jsonPath().getString("state")).isEqualTo("NEW");
        assertThat(r.jsonPath().getLong("requesterStorage.id")).isEqualTo(f.requester.getId());
        assertThat(r.jsonPath().getLong("supplierStorage.id")).isEqualTo(f.supplier.getId());
        assertThat(r.jsonPath().getDouble("lines[0].requestedAmount")).isEqualTo(2);
        assertThat(r.jsonPath().getList("comments.text", String.class)).contains(f.marker + "-initial-comment");
        success(apiExecutor.execute(LOCATION_REQUEST_ADD_COMMENT, RESPONDER, Map.of("text", f.marker + "-reply"), id));
        Response saved = f.get(REQUESTER, id);
        success(saved);
        assertThat(saved.jsonPath().getList("comments.text", String.class)).contains(f.marker + "-initial-comment", f.marker + "-reply");
        Response outgoing = f.list(REQUESTER, f.requester.getId(), "OUTGOING");
        Response incoming = f.list(RESPONDER, f.supplier.getId(), "INCOMING");
        success(outgoing); success(incoming);
        assertThat(longIds(outgoing, "content.id")).contains(id);
        assertThat(longIds(incoming, "content.id")).contains(id);
        assertThat(f.list(OUTSIDER, f.supplier.getId(), "INCOMING").statusCode()).isEqualTo(403);
        assertThat(apiExecutor.execute(LOCATION_REQUEST_ADD_COMMENT, OUTSIDER, Map.of("text", "forbidden"), id).statusCode()).isIn(403, 404);
        assertThat(f.stock()).isEqualTo(before);
    }

    @Test @TestCaseId("TC-BIR-API-005")
    @Description("Reject -1 and 0 atomically. Save 11 against stock=10 and the previously prepared request for 7 after supplier stock changes from 10 to 2. Both positive quantities survive readback without changing stock.")
    public void rejectsNonPositiveAmountsAndSavesRequestsAboveStock() {
        f.resetStock();
        Set<Long> before = f.ids(f.requester.getId());
        Map<String, Double> original = f.stock();
        String supplierStock = f.supplier.getId() + ":" + f.resource.getId();
        assertThat(original).containsEntry(supplierStock, 10.0);
        SoftAssertions checks = new SoftAssertions();
        for (double amount : List.of(-1.0, 0.0)) {
            Response r = f.create(REQUESTER, f.payload(amount));
            checks.assertThat(r.statusCode()).as("Reject amount %s: %s", amount, r.asString()).isEqualTo(400);
            checks.assertThat(f.ids(f.requester.getId())).as("No partial save for %s", amount).isEqualTo(before);
            checks.assertThat(f.stock()).isEqualTo(original);
        }
        checks.assertAll();

        long aboveStock = assertSavedAmount(f.create(REQUESTER, f.payload(11)), 11.0);
        Set<Long> afterFirst = union(before, aboveStock);
        assertThat(f.ids(f.requester.getId())).isEqualTo(afterFirst);
        assertThat(f.stock()).isEqualTo(original);

        Map<String, Object> snapshot = f.payload(7);
        f.setSupplierStock(2);
        Map<String, Double> changed = f.stock();
        Map<String, Double> expected = new TreeMap<>(original);
        expected.put(supplierStock, 2.0);
        assertThat(changed).isEqualTo(expected);
        long afterStockChange = assertSavedAmount(f.create(REQUESTER, snapshot), 7.0);
        assertThat(afterStockChange).isNotEqualTo(aboveStock);
        assertThat(f.ids(f.requester.getId())).isEqualTo(union(afterFirst, afterStockChange));
        assertThat(f.stock()).isEqualTo(changed);
    }

    private long assertSavedAmount(Response created, double amount) {
        success(created);
        assertThat(created.jsonPath().getList("id")).hasSize(1);
        long id = created.jsonPath().getLong("[0].id");
        Response saved = f.get(REQUESTER, id);
        success(saved);
        assertThat(saved.jsonPath().getDouble("lines[0].requestedAmount")).isEqualTo(amount);
        return id;
    }

    @Test @TestCaseId("TC-BIR-API-006")
    public void declineNeedsReasonAndResponderPermission() {
        f.resetStock();
        Map<String, Double> before = f.stock();
        long id = f.create(2);
        assertThat(f.decline(RESPONDER, id, f.supplier.getId(), "  ").statusCode()).isEqualTo(400);
        assertThat(f.decline(REQUESTER, id, f.supplier.getId(), "not allowed").statusCode()).isEqualTo(403);
        assertThat(f.decline(OUTSIDER, id, f.supplier.getId(), "not allowed").statusCode()).isEqualTo(403);
        assertThat(f.get(REQUESTER, id).jsonPath().getString("state")).isEqualTo("NEW");
        success(f.decline(RESPONDER, id, f.supplier.getId(), f.marker + "-reason"));
        Response saved = f.get(REQUESTER, id); success(saved);
        assertThat(saved.jsonPath().getString("state")).isEqualTo("DECLINED");
        assertThat(saved.jsonPath().getString("declineReason")).isEqualTo(f.marker + "-reason");
        assertThat(saved.jsonPath().getList("comments.text", String.class)).contains(f.marker + "-reason");
        assertThat(f.stock()).isEqualTo(before);
    }

    @Test @TestCaseId("TC-BIR-API-007")
    @Description("Supplier accepts by real relocation send payload including locationRequestId; requester receives it. ADMIN is used for preparation/receipt; supplier has scoped request read/respond plus the existing relocation read/create and own inventory/location read permissions.")
    public void shipAndReceiveChangeOnlyParticipantStock() {
        f.resetStock();
        Map<String, Double> before = f.stock();
        long id = f.create(4);
        Response r = f.ship(RESPONDER, f.shipmentBody(id, 4)); success(r);
        long shipment = r.jsonPath().getLong("id");
        Response saved = f.get(REQUESTER, id); success(saved);
        assertThat(saved.jsonPath().getString("state")).isEqualTo("SHIPPED");
        assertThat(saved.jsonPath().getLong("relocationId")).isEqualTo(shipment);
        assertThat(saved.jsonPath().getDouble("lines[0].sentAmount")).isEqualTo(4);
        f.receive(shipment);
        assertThat(f.get(REQUESTER, id).jsonPath().getString("state")).isEqualTo("DONE");
        Map<String, Double> expected = new TreeMap<>(before);
        expected.put(f.supplier.getId() + ":" + f.resource.getId(), 6.0);
        expected.put(f.requester.getId() + ":" + f.resource.getId(), 7.0);
        assertThat(f.stock()).isEqualTo(expected);
    }

    @Test @TestCaseId("TC-BIR-API-008")
    public void concurrentCompatibleRequestsKeepDistinctIds() throws Exception {
        f.resetStock();
        Map<String, Double> before = f.stock();
        // Resolve authorization on the caller thread before the barrier.
        success(f.list(REQUESTER, f.requester.getId(), "OUTGOING"));
        Map<String, Object> one = f.payload(2), two = f.payload(3);
        List<Timed> results = concurrent(() -> f.create(REQUESTER, one), () -> f.create(REQUESTER, two));
        results.forEach(t -> success(t.response()));
        long id1 = results.get(0).response().jsonPath().getLong("[0].id");
        long id2 = results.get(1).response().jsonPath().getLong("[0].id");
        assertThat(id1).isNotEqualTo(id2);
        assertThat(f.get(REQUESTER, id1).jsonPath().getDouble("lines[0].requestedAmount")).isEqualTo(2);
        assertThat(f.get(REQUESTER, id2).jsonPath().getDouble("lines[0].requestedAmount")).isEqualTo(3);
        assertThat(f.stock()).isEqualTo(before);
    }

    @Test @TestCaseId("TC-BIR-API-009")
    public void concurrentShipmentsCannotOverspendStock() throws Exception {
        f.resetStock();
        Map<String, Double> before = f.stock();
        long one = f.create(7), two = f.create(7);
        success(f.get(RESPONDER, one));
        var a = f.shipmentBody(one, 7);
        var b = f.shipmentBody(two, 7);
        List<Timed> results = concurrent(() -> f.ship(RESPONDER, a), () -> f.ship(RESPONDER, b));
        assertThat(results.stream().filter(t -> t.response().statusCode() >= 200 && t.response().statusCode() < 300).count()).isEqualTo(1);
        assertThat(results.stream().filter(t -> t.response().statusCode() >= 300).map(t -> t.response().statusCode()).toList())
                .allSatisfy(status -> assertThat(status).isIn(400, 409));
        Map<String, Double> expected = new TreeMap<>(before);
        expected.put(f.supplier.getId() + ":" + f.resource.getId(), 3.0);
        assertThat(f.stock()).isEqualTo(expected);
        List<String> states = List.of(f.get(REQUESTER, one).jsonPath().getString("state"), f.get(REQUESTER, two).jsonPath().getString("state"));
        assertThat(states).containsExactlyInAnyOrder("NEW", "SHIPPED");
    }

    private Response sources() {
        Response r = apiExecutor.executeWithQueryParams(LOCATION_REQUEST_SOURCES, REQUESTER,
                Map.of("storageId", f.requester.getId(), "resourceIds", f.resource.getId()));
        success(r); return r;
    }

    private static Set<Long> union(Set<Long> before, long id) { Set<Long> all = new HashSet<>(before); all.add(id); return all; }
    private static List<Long> longIds(Response r, String path) {
        return r.jsonPath().getList(path).stream().map(id -> ((Number) id).longValue()).toList();
    }

    private record Timed(Response response, long start, long end) { }
    private List<Timed> concurrent(Supplier<Response> one, Supplier<Response> two) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        CyclicBarrier barrier = new CyclicBarrier(2);
        try {
            List<Future<Timed>> futures = new ArrayList<>();
            for (Supplier<Response> action : List.of(one, two)) futures.add(pool.submit(() -> {
                barrier.await(10, TimeUnit.SECONDS);
                long start = System.nanoTime();
                Response r = action.get();
                return new Timed(r, start, System.nanoTime());
            }));
            List<Timed> result = new ArrayList<>();
            for (Future<Timed> future : futures) result.add(future.get(60, TimeUnit.SECONDS));
            Allure.addAttachment("Concurrent client intervals", "text/plain", result.stream()
                    .map(t -> "startNs=" + t.start() + " endNs=" + t.end() + " HTTP=" + t.response().statusCode() + " body=" + t.response().asString()).toList().toString());
            assertThat(Math.max(result.get(0).start(), result.get(1).start()))
                    .as("Client request intervals overlap").isLessThan(Math.min(result.get(0).end(), result.get(1).end()));
            return result;
        } finally { pool.shutdownNow(); }
    }
}
