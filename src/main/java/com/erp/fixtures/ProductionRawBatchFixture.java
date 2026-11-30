package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.enums.UserRole;
import com.erp.models.query.ProductionJournalQuery;
import com.erp.models.request.ManufacturingListRequest;
import com.erp.models.request.ResourceBatchSelectionRequest;
import com.erp.models.response.*;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import io.restassured.response.Response;
import lombok.Getter;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/** Isolated locations/resources; every successful POST is tracked, including unexpectedly accepted invalid requests. */
@Getter
public class ProductionRawBatchFixture {
    private final ApiExecutor api;
    private final TestContext context;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final ProductionFixture production;
    private final List<Long> createdIds = new ArrayList<>();
    private Long storageId;
    private TechnologicalMapResponse techMap;
    private Long rawId;
    private Long fifoId;
    private Long productId;
    private StorageItemBatchResponse batchA;
    private StorageItemBatchResponse batchB;
    private StorageItemBatchResponse secondRawBatch;
    private StorageItemBatchResponse fifoTail;

    public ProductionRawBatchFixture(TestContext context, ApiExecutor api) {
        this.context = context;
        this.api = api;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        production = new ProductionFixture(context, api);
    }

    public void prepare() {
        prepare(false);
    }

    void prepare(boolean firstInputAdjustable) {
        storageId = storages.createProductionStorage(ConfigProvider.getPrimaryTestLocationId(), "raw-batch-rule-").getId();
        production.prepareContext(storageId, firstInputAdjustable);
        techMap = context.get(ContextKey.PRODUCTION_TECH_MAP);
        rawId = techMap.getInput().get(0).getResource().getId();
        fifoId = techMap.getInput().get(1).getResource().getId();
        productId = techMap.getOutput().getFirst().getResource().getId();
        batchA = seed(rawId, "raw-A-", 500);
        batchB = seed(rawId, "raw-B-", 500);
        secondRawBatch = seed(fifoId, "raw-second-", 500);
        fifoTail = seed(fifoId, "fifo-tail-", 500);
        setManual(rawId, true);
    }

    public StorageItemBatchResponse seed(Long resourceId, String prefix, double amount) {
        String name = prefix + UUID.randomUUID();
        var request = RelocationDataFactory.buildReceiveRequest(
                RelocationStockSeeder.resolveSupplierStorageId(), storageId, resourceId, amount, name);
        assertThat(api.executeRelocationReceive(request, UserRole.ADMIN).statusCode()).isBetween(200, 299);
        return ProductionStockAssertions.queryBatches(api, storageId, UserRole.ADMIN, resourceId, false, name)
                .stream().filter(b -> name.equals(b.getBatchNumber())).findFirst().orElseThrow();
    }

    public void setManual(Long resourceId, boolean enabled) {
        assertThat(api.execute(ApiEndpointDefinition.RESOURCE_BATCH_SELECTION_PUT, UserRole.ADMIN,
                new ResourceBatchSelectionRequest(enabled), storageId, resourceId).statusCode()).isBetween(200, 299);
    }

    public ManufacturingListRequest request(String batch, UUID rawUuid, double amount) {
        ManufacturingListRequest request = ProductionDataFactory.buildCreateRequest(techMap, amount, LocalDate.now(), batch);
        pick(request, rawId, rawUuid);
        return request;
    }

    public void pick(ManufacturingListRequest request, Long resourceId, UUID uuid) {
        request.getItems().forEach(item -> item.getInputs().stream()
                .filter(input -> resourceId.equals(input.getResourceId())).forEach(input -> input.setBatchUuid(uuid)));
    }

    public Response post(ManufacturingListRequest request) {
        Response response = production.tryCreateAs(UserRole.ADMIN, storageId, request);
        if (response.statusCode() == 200) track(response.jsonPath().getList("", ManufacturingItemResponse.class));
        return response;
    }

    public ManufacturingItemResponse create(String batch, UUID rawUuid) {
        Response response = post(request(batch, rawUuid, 1));
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        return response.jsonPath().getList("", ManufacturingItemResponse.class).getFirst();
    }

    public void track(List<ManufacturingItemResponse> items) {
        items.forEach(item -> createdIds.add(item.getId()));
    }

    public BatchInspectionResponse inspect(String name) {
        return new InventoryFixture(context, api).inspectBatch(name, UserRole.ADMIN).stream()
                .filter(item -> item.getResource() != null && productId.equals(item.getResource().getId()))
                .findFirst().orElseThrow();
    }

    public void assertRawIngredients(String batch, Set<String> expectedNames) {
        assertThat(inspect(batch).getIngredients().stream()
                .filter(i -> rawId.equals(i.getResource().getId()) && "MANUAL".equals(i.getSelection()))
                .map(BatchInspectionResponse.Ingredient::getBatchName).collect(Collectors.toSet()))
                .containsExactlyInAnyOrderElementsOf(expectedNames);
    }

    public record Snapshot(Map<Long, Double> stock, Map<String, Double> batches, long journal, String ingredients) {}

    public Snapshot snapshot(String productBatch) {
        Set<Long> ids = Set.of(rawId, fifoId, productId);
        Map<String, Double> batches = new TreeMap<>();
        for (Long id : ids) {
            ProductionStockAssertions.queryBatches(api, storageId, UserRole.ADMIN, id, null, null)
                    .forEach(b -> batches.merge(id + ":" + b.getBatchUuid(), b.getAmount(), Double::sum));
        }
        String ingredients = productBatch == null ? "" : inspect(productBatch).getIngredients().stream()
                .map(Object::toString).sorted().toList().toString();
        Response journal = api.executeWithQueryParams(ApiEndpointDefinition.PRODUCTION_GET_JOURNAL_PAGE,
                UserRole.ADMIN, ProductionJournalQuery.uiDefaults(storageId).toQueryParams());
        assertThat(journal.statusCode()).as("Journal snapshot under the same actor as the write").isEqualTo(200);
        return new Snapshot(ProductionStockAssertions.capture(api, storageId, UserRole.ADMIN, ids, "raw batch rule").amounts(),
                batches, DatabaseIntegrityValidator.extractPageTotalElements(journal), ingredients);
    }

    public void cleanupProductions() {
        List<Long> reverse = new ArrayList<>(createdIds);
        Collections.reverse(reverse);
        List<String> failures = new ArrayList<>();
        for (Long id : reverse) {
            try {
                production.deleteAs(UserRole.ADMIN, id, storageId);
                createdIds.remove(id);
            } catch (RuntimeException | AssertionError e) { failures.add(id + ": " + e.getMessage()); }
        }
        assertThat(failures).as("Production cleanup failures").isEmpty();
    }

    public void cleanup() {
        List<String> failures = new ArrayList<>();
        cleanupStep(this::cleanupProductions, failures);
        if (techMap != null) cleanupStep(() -> production.getTechMapFixture()
                .deactivateTechMap(UserRole.ADMIN, techMap.getId(), storageId), failures);
        if (rawId != null) cleanupStep(() -> setManual(rawId, false), failures);
        if (fifoId != null) cleanupStep(() -> setManual(fifoId, false), failures);
        for (Long id : Arrays.asList(rawId, fifoId, productId)) {
            if (id != null) cleanupStep(() -> resources.deactivate(UserRole.ADMIN, id), failures);
        }
        cleanupStep(() -> storages.deactivateTrackedStorages(UserRole.ADMIN), failures);
        assertThat(failures).as("Fixture cleanup failures").isEmpty();
    }

    private void cleanupStep(Runnable step, List<String> failures) {
        try { step.run(); } catch (RuntimeException | AssertionError e) { failures.add(e.toString()); }
    }
}
