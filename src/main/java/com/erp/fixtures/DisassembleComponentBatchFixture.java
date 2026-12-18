package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.ProductionStockAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.*;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.*;

/** CPMA-1277: all mutation targets belong to this execution. */
public class DisassembleComponentBatchFixture extends BaseFixture {
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> ownedResources = new ArrayList<>();
    private final Map<Long, Long> maps = new LinkedHashMap<>();
    private final Set<Long> records = new LinkedHashSet<>();
    public final String marker = "dis-components-" + UUID.randomUUID().toString().substring(0, 8);
    public Long storageId, controlId;
    public ResourceResponse input, first, second, untouched;
    public TechnologicalMapResponse techMap, alternateMap;

    public DisassembleComponentBatchFixture(TestContext context, ApiExecutor api) {
        super(context, api);
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
    }

    @Step("Підготувати власні локації, дві складові й контрольний ресурс")
    public void prepare() {
        fetchSharedUnit(1);
        fetchSharedResourceCategory();
        var parent = track(storages.createRootStorage("dis-components-parent-"));
        var source = track(storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName("dis-components-source-"))
                .kind(StorageKind.LOCATION).relation(StorageRelation.EXTERNAL)
                .features(Set.of(LocationFeature.RELOCATIONS)).accessMode(StorageAccessMode.FULL_ACCESS).build()));
        storageId = track(storages.createProductionStorage(parent.getId(), "dis-components-main-")).getId();
        controlId = track(storages.createProductionStorage(parent.getId(), "dis-components-control-")).getId();
        input = resource("input"); first = resource("first"); second = resource("second"); untouched = resource("control");
        for (Long location : List.of(storageId, controlId)) {
            RelocationStockSeeder.receiveFromSupplier(apiExecutor, UserRole.ADMIN, source.getId(), location,
                    Map.of(input.getId(), 100.0, untouched.getId(), 7.0));
        }
        new TechnologicalMapFixture(testContext, apiExecutor).setMode(storageId, StorageTechnologicalMapMode.EDIT_ALLOWED);
        techMap = createMap("A"); alternateMap = createMap("B");
    }

    private StorageResponse track(StorageResponse value) { locations.add(value); return value; }
    private ResourceResponse resource(String suffix) {
        var value = resources.createUniqueResource(marker + "-" + suffix + "-");
        ownedResources.add(value); return value;
    }
    private TechnologicalMapResponse createMap(String suffix) {
        var body = TechnologicalMapRequest.builder().name(marker + "-" + suffix).type("DISASSEMBLE")
                .input(List.of(new ResourceUsageRequest(input.getId(), 1.0)))
                .output(List.of(new ResourceUsageRequest(first.getId(), 0.5), new ResourceUsageRequest(second.getId(), 1.5)))
                .storageIds(Set.of(storageId)).build();
        var response = apiExecutor.execute(TECH_MAP_CREATE, UserRole.ADMIN, body);
        assertThat(response.statusCode()).as("Create owned tech map").isEqualTo(200);
        var value = response.as(TechnologicalMapResponse.class);
        maps.put(value.getId(), storageId); return value;
    }

    /** Same shape as useDisassembleCreate.handleSubmit: batchNumber on EACH output, input per run. */
    public DisassembleListRequest request(TechnologicalMapResponse map, double amount, String a, String b) {
        return DisassembleListRequest.builder().items(List.of(DisassembleItemRequest.builder()
                .disassembledItemId(input.getId()).techMapId(map.getId()).amount(amount)
                .date(LocalDate.now(ZoneId.of("Europe/Kyiv")))
                .inputs(List.of(new ResourceUsageRequest(input.getId(), 1.0)))
                .outputs(List.of(new ProcessResourceOutputRequest(first.getId(), 0.5, amount * 0.5, a),
                        new ProcessResourceOutputRequest(second.getId(), 1.5, amount * 1.5, b))).build())).build();
    }
    public String batch(String suffix) { return marker + "-" + suffix; }

    @Step("POST розбір із партіями кожної складової")
    public Response create(DisassembleListRequest body, UserRole role) {
        var response = apiExecutor.execute(DISASSEMBLE_POST_CREATE, role, body, storageId);
        trackResponse(response); return response;
    }
    public synchronized void trackResponse(Response response) {
        if (response.statusCode() == 200) records.addAll(response.jsonPath().getList("id", Long.class));
    }
    /** Track the real browser POST before any assertion, including unexpected successful records. */
    public synchronized List<Long> trackBrowserCreated(String body) {
        List<Long> ids = io.restassured.path.json.JsonPath.from(body).getList("id", Long.class);
        records.addAll(ids);
        return ids;
    }
    public long createdId(Response response) {
        assertThat(response.statusCode()).as("Create response: %s", response.asString()).isEqualTo(200);
        assertThat(response.jsonPath().getList("id", Long.class)).hasSize(1);
        return response.jsonPath().getLong("[0].id");
    }
    public Response get(long id) {
        var response = apiExecutor.execute(DISASSEMBLE_GET_BY_ID, UserRole.ADMIN, null, id, storageId);
        assertThat(response.statusCode()).isEqualTo(200); return response;
    }
    public Response update(long id, DisassembleListRequest body) {
        return apiExecutor.execute(DISASSEMBLE_PUT_UPDATE, UserRole.ADMIN, body, id, storageId);
    }
    public void delete(long id) {
        var response = apiExecutor.execute(DISASSEMBLE_DELETE, UserRole.ADMIN, null, id, storageId);
        assertThat(response.statusCode()).as("Delete owned record %s", id).isIn(200, 204);
        records.remove(id);
    }
    @Step("Підтвердити UI-видалення повторним GET і відсутністю запису в журналі")
    public void assertBrowserDeleted(long id) {
        var response = apiExecutor.execute(DISASSEMBLE_GET_BY_ID, UserRole.ADMIN, null, id, storageId);
        assertThat(response.statusCode()).as("Deleted owned disassembly GET %s", id).isEqualTo(404);
        var journal = apiExecutor.executeWithQueryParams(DISASSEMBLE_GET_PAGE, UserRole.ADMIN,
                Map.of("storageIds", List.of(storageId), "size", 100));
        assertThat(journal.statusCode()).isEqualTo(200);
        assertThat(journal.jsonPath().getList("content.id", Long.class)).doesNotContain(id);
        records.remove(id);
    }

    public void assertBatchHasNoStock(long resourceId, String name) {
        assertThat(batches(resourceId).stream().filter(b -> name.equals(b.getBatchNumber()))
                .mapToDouble(b -> b.getAmount()).sum()).as("Zero stock in deleted component batch %s", name).isZero();
    }
    public List<StorageItemBatchResponse> batches(long resourceId) {
        var response = apiExecutor.executeWithQueryParams(STORAGE_ITEM_BATCHES_GET_BY_RESOURCE, UserRole.ADMIN,
                Map.of("storageId", storageId, "resourceId", resourceId));
        assertThat(response.statusCode()).as("Read component batches").isEqualTo(200);
        return response.jsonPath().getList("", StorageItemBatchResponse.class);
    }
    @Step("Перевірити збережені назви, різні UUID, номенклатуру та кількість у партіях")
    public void assertBatches(long id, String a, String b, double amountA, double amountB) {
        var outputs = get(id).jsonPath().getList("outputs", Map.class);
        assertThat(outputs).hasSize(2);
        Map<Long, String> actual = new HashMap<>();
        for (var output : outputs) actual.put(((Number)((Map<?,?>)output.get("resource")).get("id")).longValue(),
                (String) output.get("batchNumber"));
        assertThat(actual).containsExactlyInAnyOrderEntriesOf(Map.of(first.getId(), a, second.getId(), b));
        var batchA = matching(first.getId(), a);
        var batchB = matching(second.getId(), b);
        assertThat(batchA.getBatchUuid()).isNotNull().isNotEqualTo(batchB.getBatchUuid());
        assertThat(batchB.getBatchUuid()).isNotNull();
        assertThat(batchA.getAmount()).isCloseTo(amountA, within(0.0001));
        assertThat(batchB.getAmount()).isCloseTo(amountB, within(0.0001));
        Allure.addAttachment("Component batch UUIDs", a + "=" + batchA.getBatchUuid() + "\n" + b + "=" + batchB.getBatchUuid());
    }
    public StorageItemBatchResponse matching(long resourceId, String name) {
        var matches = batches(resourceId).stream().filter(value -> name.equals(value.getBatchNumber())).toList();
        assertThat(matches).as("Exactly one batch %s for resource %s", name, resourceId).hasSize(1);
        return matches.getFirst();
    }
    public Set<Long> resourceIds() { return Set.of(input.getId(), first.getId(), second.getId(), untouched.getId()); }
    public ProductionStockAssertions.StockSnapshot stock() { return stock(storageId); }
    public ProductionStockAssertions.StockSnapshot stock(long location) {
        return ProductionStockAssertions.capture(apiExecutor, location, UserRole.ADMIN, resourceIds(), marker);
    }
    public List<Object> snapshot() {
        return List.of(stock(), stock(controlId), batches(first.getId()), batches(second.getId()), journal());
    }
    private Object journal() {
        var response = apiExecutor.executeWithQueryParams(DISASSEMBLE_GET_PAGE, UserRole.ADMIN,
                Map.of("storageIds", List.of(storageId), "size", 100));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("content");
    }
    @Step("Точні зміни залишків та незмінна контрольна локація")
    public void assertDelta(ProductionStockAssertions.StockSnapshot before, Object control, double inputAmount) {
        var after = stock();
        assertThat(after.amountOf(input.getId()) - before.amountOf(input.getId())).isCloseTo(-inputAmount, within(0.0001));
        assertThat(after.amountOf(first.getId()) - before.amountOf(first.getId())).isCloseTo(inputAmount * 0.5, within(0.0001));
        assertThat(after.amountOf(second.getId()) - before.amountOf(second.getId())).isCloseTo(inputAmount * 1.5, within(0.0001));
        assertThat(after.amountOf(untouched.getId())).isEqualTo(before.amountOf(untouched.getId()));
        assertThat(stock(controlId)).isEqualTo(control);
    }

    public record TimedResponse(Response response, long start, long end) { }
    @Step("Одночасно надіслати два payload зі спільного snapshot через barrier")
    public List<TimedResponse> concurrent(DisassembleListRequest a, DisassembleListRequest b) throws Exception {
        // Authentication/session is warmed on the caller thread before the barrier.
        getWarmSession();
        var barrier = new CyclicBarrier(2);
        var pool = Executors.newFixedThreadPool(2);
        var futures = new ArrayList<Future<TimedResponse>>();
        try {
            for (var body : List.of(a, b)) futures.add(pool.submit(() -> {
                barrier.await(15, TimeUnit.SECONDS);
                long start = System.nanoTime();
                var response = create(body, UserRole.ADMIN);
                return new TimedResponse(response, start, System.nanoTime());
            }));
            var results = new ArrayList<TimedResponse>();
            Exception failure = null;
            for (var future : futures) try { results.add(future.get(90, TimeUnit.SECONDS)); }
                catch (Exception error) { failure = error; }
            if (failure != null) throw failure;
            Allure.addAttachment("Client overlap (monotonic ns)", results.toString().replaceAll("response=.*?, start=", "start="));
            assertThat(Math.max(results.get(0).start(), results.get(1).start()))
                    .as("Client HTTP intervals overlap; DB transaction overlap is not proven")
                    .isLessThan(Math.min(results.get(0).end(), results.get(1).end()));
            return results;
        } finally { pool.shutdown(); if (!pool.awaitTermination(100, TimeUnit.SECONDS)) pool.shutdownNow(); }
    }
    private void getWarmSession() { stock(); }

    public void cleanupCreatedRecords() {
        List<String> failures = new ArrayList<>();
        for (var id : new ArrayList<>(records)) attempt(() -> delete(id), failures);
        assertThat(failures).as("Owned component disassemblies cleanup").isEmpty();
    }

    @Step("Cleanup власних записів, техкарт, ресурсів; повторний GET архівації локацій")
    public void cleanup() {
        List<String> failures = new ArrayList<>();
        attempt(this::cleanupCreatedRecords, failures);
        maps.forEach((id, location) -> attempt(() -> assertThat(new TechnologicalMapFixture(testContext, apiExecutor)
                .deactivateTechMap(UserRole.ADMIN, id, location).statusCode()).isBetween(200, 299), failures));
        attempt(() -> storages.deactivateTrackedStorages(UserRole.ADMIN), failures);
        for (var location : locations) attempt(() -> {
            assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
            Allure.addAttachment("Archived owned location", location.getId().toString());
        }, failures);
        for (var resource : ownedResources) attempt(() -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200, 299);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        }, failures);
        assertThat(failures).as("CPMA-1277 cleanup").isEmpty();
    }
    private void attempt(Runnable step, List<String> failures) {
        try { step.run(); } catch (RuntimeException | AssertionError error) { failures.add(error.toString()); }
    }
}
