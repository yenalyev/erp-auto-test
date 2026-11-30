package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.models.request.TechnologicalMapRequest;
import com.erp.models.request.UpdateNotesRequest;
import com.erp.enums.UserRole;
import com.erp.models.query.ProductionJournalQuery;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.BatchRecipeResponse;
import com.erp.models.response.ProductionProcessTagStatisticResponse;
import com.erp.models.response.ResourceCategoryResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.ShiftResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.validators.SchemaRegistry;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Slf4j
public class ProductionFixture extends BaseFixture {

    private static final double INPUT_STOCK = 100.0;

    private final TechnologicalMapFixture techMapFixture;
    private final ResourceFixture resourceFixture;
    private final UserRole journalReader;

    public ProductionFixture(TestContext testContext, ApiExecutor apiExecutor) {
        this(testContext, apiExecutor, UserRole.PRIMARY_LOCATION_OWNER);
    }

    public ProductionFixture(TestContext testContext, ApiExecutor apiExecutor, UserRole journalReader) {
        super(testContext, apiExecutor);
        this.techMapFixture = new TechnologicalMapFixture(testContext, apiExecutor);
        this.resourceFixture = new ResourceFixture(testContext, apiExecutor);
        this.journalReader = journalReader;
    }

    @Step("FIXTURE: Підготовка середовища для тестів виробництва")
    public void prepareContext() {
        prepareContext(ConfigProvider.getPrimaryTestLocationId());
    }

    /** Uses an isolated owner location while preserving the default setup for other suites. */
    public void prepareContext(Long storageId) {
        prepareContext(storageId, false);
    }

    void prepareContext(Long storageId, boolean firstInputAdjustable) {
        if (testContext.get(ContextKey.PRODUCTION_TECH_MAP) != null) {
            return;
        }

        // Unit + category for unique resource creation (do not reuse catalog shared resources —
        // staging often has deactivated first-page resources, and UPDATE/DELETE validate active).
        resourceFixture.fetchSharedUnit(1);
        resourceFixture.fetchSharedResourceCategory();

        String suffix = String.valueOf(System.currentTimeMillis());
        ResourceResponse input1 = resourceFixture.createUniqueResource("PRD-IN1-" + suffix);
        ResourceResponse input2 = resourceFixture.createUniqueResource("PRD-IN2-" + suffix);
        ResourceResponse output = resourceFixture.createUniqueResource("PRD-OUT-" + suffix);
        List<ResourceResponse> isolatedResources = List.of(input1, input2, output);

        TechnologicalMapRequest request = TechnologicalMapDataFactory
                .createProductionTechMap(isolatedResources, storageId)
                .build();
        if (firstInputAdjustable) {
            request.getInput().getFirst().setAdjustableAmount(true);
        }
        TechnologicalMapResponse techMap = techMapFixture.createTechMapWithRequest(UserRole.ADMIN, request);

        testContext.set(ContextKey.PRODUCTION_TECH_MAP, techMap);
        testContext.set(ContextKey.DYNAMIC_TECH_MAP, techMap);
        testContext.set(ContextKey.DYNAMIC_TECH_MAP_ID, techMap.getId());
        testContext.set(ContextKey.PRODUCTION_INPUT_RESOURCE_IDS, List.of(input1.getId(), input2.getId()));
        testContext.set(ContextKey.PRODUCTION_OUTPUT_RESOURCE_ID, output.getId());

        seedStockViaRelocation(storageId, input1.getId(), input2.getId());
        log.info("Production fixture ready: techMap={}, storage={}, inputs=[{}, {}], outputResource={}",
                techMap.getId(), storageId, input1.getId(), input2.getId(), output.getId());
    }

    @Step("API: GET журнал виробництва (сторінка {query.page}, size={query.pageSize})")
    public List<ManufacturingItemResponse> getJournalPage(ProductionJournalQuery query) {
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.PRODUCTION_GET_JOURNAL_PAGE,
                journalReader,
                query.toQueryParams());
        validateSuccess(response, "Get production journal page");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.PRODUCTION_GET_JOURNAL_PAGE);
        return DatabaseIntegrityValidator.extractList(response, ManufacturingItemResponse.class);
    }

    @Step("API: GET totalElements журналу виробництва")
    public long getJournalTotalElements(ProductionJournalQuery query) {
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.PRODUCTION_GET_JOURNAL_PAGE,
                journalReader,
                query.toQueryParams());
        validateSuccess(response, "Get production journal total elements");
        return DatabaseIntegrityValidator.extractPageTotalElements(response);
    }

    @Step("API: GET категорії ресурсів")
    public List<ResourceCategoryResponse> getResourceCategories() {
        Response response = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_GET_ALL, journalReader);
        validateSuccess(response, "Get resource categories");
        return DatabaseIntegrityValidator.extractList(response, ResourceCategoryResponse.class);
    }

    @Step("API: Map productId → categoryId для ресурсів журналу")
    public Map<Long, Long> getProductCategoryMapForIds(Collection<Long> resourceIds) {
        Map<Long, Long> productCategoryMap = new LinkedHashMap<>();
        if (resourceIds == null) {
            return productCategoryMap;
        }
        for (Long resourceId : resourceIds) {
            if (resourceId == null || productCategoryMap.containsKey(resourceId)) {
                continue;
            }
            ResourceResponse resource = resourceFixture.getById(journalReader, resourceId);
            if (resource.getCategory() != null && resource.getCategory().getId() != null) {
                productCategoryMap.put(resourceId, resource.getCategory().getId());
            }
        }
        return productCategoryMap;
    }

    @Step("API: Map productId → categoryId з довідника ресурсів storageId={storageId}")
    public Map<Long, Long> getProductCategoryMap(long storageId) {
        Map<Long, Long> productCategoryMap = new LinkedHashMap<>();
        int page = 0;
        int pageSize = 500;
        int totalPages;
        do {
            Map<String, Object> params = new LinkedHashMap<>();
            params.put("storageId", storageId);
            params.put("page", page);
            params.put("size", pageSize);
            Response response = apiExecutor.executeWithQueryParams(
                    ApiEndpointDefinition.RESOURCE_GET_ALL, UserRole.PRIMARY_LOCATION_OWNER, params);
            validateSuccess(response, "Get resources for category map page=" + page);
            mergeResourceCategoryPage(response, productCategoryMap);
            Integer pages = response.jsonPath().getInt("page.totalPages");
            totalPages = pages == null || pages < 1 ? 1 : pages;
            page++;
        } while (page < totalPages);
        return productCategoryMap;
    }

    private static void mergeResourceCategoryPage(Response response, Map<Long, Long> productCategoryMap) {
        boolean paged = response.getBody().asString().stripLeading().startsWith("{");
        String listPath = paged ? "content" : "$";
        List<Object> resources = response.jsonPath().getList(listPath);
        if (resources == null || resources.isEmpty()) {
            return;
        }
        String itemPrefix = paged ? "content[%d]" : "[%d]";
        for (int i = 0; i < resources.size(); i++) {
            String prefix = String.format(itemPrefix, i);
            Long resourceId = response.jsonPath().getLong(prefix + ".id");
            Long categoryId = response.jsonPath().getLong(prefix + ".category.id");
            if (resourceId != null && categoryId != null) {
                productCategoryMap.put(resourceId, categoryId);
            }
        }
    }

    @Step("API: GET production id={productionId}")
    public ManufacturingItemResponse getById(UserRole role, Long productionId, Long storageId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.PRODUCTION_GET_BY_ID,
                role,
                null,
                productionId,
                storageId);
        validateSuccess(response, "Get production id=" + productionId);
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.PRODUCTION_GET_BY_ID);
        return response.as(ManufacturingItemResponse.class);
    }

    @Step("API: PATCH notes для виробництва {productionId} на локації {storageId}")
    public ManufacturingItemResponse updateNotes(UserRole role,
                                                 Long productionId,
                                                 Long storageId,
                                                 String notes) {
        UpdateNotesRequest request = UpdateNotesRequest.builder().notes(notes).build();
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.PRODUCTION_PATCH_NOTES,
                role,
                request,
                productionId,
                storageId);
        validateSuccess(response, "Patch production notes id=" + productionId);
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.PRODUCTION_PATCH_NOTES);
        return response.as(ManufacturingItemResponse.class);
    }

    @Step("API: GET tag-statistics для журналу виробництва")
    public List<ProductionProcessTagStatisticResponse> getTagStatistics(ProductionJournalQuery query) {
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.PRODUCTION_TAG_STATISTICS_GET,
                UserRole.PRIMARY_LOCATION_OWNER,
                query.toQueryParams());
        validateSuccess(response, "Get production tag statistics");
        return DatabaseIntegrityValidator.extractList(response, ProductionProcessTagStatisticResponse.class);
    }

    @Step("API: GET каталог production-process-tags для storageId={storageId}")
    public Collection<String> getProductionProcessTags(long storageId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.APP_CONFIG_PRODUCTION_PROCESS_TAGS_GET,
                UserRole.PRIMARY_LOCATION_OWNER,
                String.valueOf(storageId));
        validateSuccess(response, "Get production process tags catalog");
        List<String> tags = response.jsonPath().getList("$", String.class);
        return tags != null ? tags : List.of();
    }

    @Step("API: створити виробництво з унікальною партією")
    public ManufacturingItemResponse createWithUniqueBatch(UserRole role,
                                                           Long storageId,
                                                           TechnologicalMapResponse techMap,
                                                           double amount) {
        return createAs(role, storageId, techMap, amount, ProductionDataFactory.uniqueBatchNumber());
    }

    public TechnologicalMapFixture getTechMapFixture() {
        return techMapFixture;
    }

    @Step("API: GET recipe партії «{batchNumber}» для продукту {productId}")
    public BatchRecipeResponse getBatchRecipe(UserRole role,
                                              Long storageId,
                                              Long productId,
                                              String batchNumber) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.PRODUCTION_GET_BATCH_RECIPE,
                role,
                null,
                storageId,
                productId,
                batchNumber);
        validateSuccess(response, "Get batch recipe for batch=" + batchNumber);
        return response.as(BatchRecipeResponse.class);
    }

    @Step("API: створити виробництво — {amount} од., партія «{batchNumber}»")
    public ManufacturingItemResponse createAs(UserRole role,
                                              Long storageId,
                                              TechnologicalMapResponse techMap,
                                              double amount,
                                              String batchNumber) {
        return createAs(role, storageId, techMap, amount, batchNumber, java.time.LocalDate.now());
    }

    @Step("API: створити виробництво — {amount} од., партія «{batchNumber}», дата {date}")
    public ManufacturingItemResponse createAs(UserRole role,
                                              Long storageId,
                                              TechnologicalMapResponse techMap,
                                              double amount,
                                              String batchNumber,
                                              java.time.LocalDate date) {
        var request = com.erp.data.factories.production.ProductionDataFactory
                .buildCreateRequest(techMap, amount, date, batchNumber);
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.PRODUCTION_POST_CREATE,
                role,
                request,
                String.valueOf(storageId));
        validateSuccess(response, "Create production batch=" + batchNumber);
        List<ManufacturingItemResponse> created = response.jsonPath()
                .getList("", ManufacturingItemResponse.class);
        if (created == null || created.isEmpty()) {
            throw new IllegalStateException("Empty create production response");
        }
        return created.getFirst();
    }

    @Step("API: створити виробництво зі зміною «{shift.name}» — {amount} од., партія «{batchNumber}»")
    public ManufacturingItemResponse createAsWithShift(UserRole role,
                                                       Long storageId,
                                                       TechnologicalMapResponse techMap,
                                                       double amount,
                                                       String batchNumber,
                                                       java.time.LocalDate date,
                                                       ShiftResponse shift) {
        var request = ProductionDataFactory.buildCreateRequest(techMap, amount, date, batchNumber);
        request.setShift(com.erp.models.request.ShiftSnapshotRequest.builder()
                .shiftId(shift.getId())
                .name(shift.getName())
                .workerQty(shift.getWorkerQty())
                .timeStart(shift.getTimeStart())
                .timeEnd(shift.getTimeEnd())
                .build());
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.PRODUCTION_POST_CREATE,
                role,
                request,
                String.valueOf(storageId));
        validateSuccess(response, "Create production with shift, batch=" + batchNumber);
        List<ManufacturingItemResponse> created = response.jsonPath()
                .getList("", ManufacturingItemResponse.class);
        if (created == null || created.isEmpty()) {
            throw new IllegalStateException("Empty create production response");
        }
        return created.getFirst();
    }

    /**
     * Records the actual totals consumed by adjustable inputs without changing the map recipe.
     */
    @Step("API: створити виробництво з фактичними витратами input, партія «{batchNumber}»")
    public ManufacturingItemResponse createAsWithInputTotals(
            UserRole role,
            Long storageId,
            TechnologicalMapResponse techMap,
            double amount,
            String batchNumber,
            Map<Long, Double> inputTotals) {
        var request = ProductionDataFactory.buildCreateRequest(
                techMap, amount, java.time.LocalDate.now(), batchNumber);
        var item = request.getItems().getFirst();
        Map<Long, Double> unmatched = new LinkedHashMap<>(inputTotals);
        for (var input : item.getInputs()) {
            Double override = unmatched.remove(input.getResourceId());
            if (override != null) {
                input.setTotalAmount(BigDecimal.valueOf(override));
            }
        }
        if (!unmatched.isEmpty()) {
            throw new IllegalArgumentException(
                    "Input totals refer to resources outside tech map " + techMap.getId() + ": " + unmatched.keySet());
        }
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.PRODUCTION_POST_CREATE,
                role,
                request,
                String.valueOf(storageId));
        validateSuccess(response, "Create production with adjustable input totals, batch=" + batchNumber);
        List<ManufacturingItemResponse> created = response.jsonPath()
                .getList("", ManufacturingItemResponse.class);
        if (created == null || created.isEmpty()) {
            throw new IllegalStateException("Empty create production response");
        }
        return created.getFirst();
    }

    @Step("API: оновити виробництво id={productionId} — новий обсяг {amount} од., партія «{batchNumber}»")
    public ManufacturingItemResponse updateAs(UserRole role,
                                              Long productionId,
                                              Long storageId,
                                              TechnologicalMapResponse techMap,
                                              double amount,
                                              String batchNumber) {
        Response response = updateRaw(role, productionId, storageId, techMap, amount, batchNumber);
        validateSuccess(response, "Update production id=" + productionId);
        return response.as(ManufacturingItemResponse.class);
    }

    @Step("API: PUT production (raw response) id={productionId}")
    public Response updateRaw(UserRole role,
                              Long productionId,
                              Long storageId,
                              TechnologicalMapResponse techMap,
                              double amount,
                              String batchNumber) {
        var request = com.erp.data.factories.production.ProductionDataFactory
                .buildCreateRequest(techMap, amount, java.time.LocalDate.now(), batchNumber);
        return apiExecutor.execute(
                ApiEndpointDefinition.PRODUCTION_PUT_UPDATE,
                role,
                request,
                productionId,
                storageId);
    }

    @Step("API: видалити виробництво id={productionId} зі складу {storageId}")
    public void deleteAs(UserRole role, Long productionId, Long storageId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.PRODUCTION_DELETE,
                role,
                null,
                productionId,
                storageId);
        validateSuccess(response, "Delete production id=" + productionId);
    }

    @Step("FIXTURE: Забезпечити мінімальний запас сировини на складі {storageId}")
    public void ensureInputStockAtLeast(Long storageId, Long input1, Long input2, double minimum) {
        topUpIfNeeded(storageId, input1, minimum);
        topUpIfNeeded(storageId, input2, minimum);
    }

    @Step("FIXTURE: Забезпечити мінімальний запас для ресурсів техкарти (fixed + alternatives) на складі {storageId}")
    public void ensureStockForTechMapInputs(Long storageId, TechnologicalMapResponse techMap, double minimum) {
        Map<Long, Double> amounts = new LinkedHashMap<>();
        if (techMap.getInput() != null) {
            for (var usage : techMap.getInput()) {
                if (usage.getResource() != null) {
                    amounts.put(usage.getResource().getId(), minimum);
                }
            }
        }
        if (techMap.getGroups() != null) {
            for (var group : techMap.getGroups()) {
                if (group.getAlternativeResources() == null) {
                    continue;
                }
                for (var alt : group.getAlternativeResources()) {
                    if (alt.getResource() != null) {
                        amounts.put(alt.getResource().getId(), minimum);
                    }
                }
            }
        }
        for (Map.Entry<Long, Double> entry : amounts.entrySet()) {
            topUpIfNeeded(storageId, entry.getKey(), entry.getValue());
        }
    }

    @Step("API: створити виробництво з явним вибором alternativeInputs")
    public ManufacturingItemResponse createAsWithAlternatives(
            UserRole role,
            Long storageId,
            TechnologicalMapResponse techMap,
            double amount,
            List<com.erp.models.request.AlternativeInputRequest> alternativeInputs) {
        return createAsWithAlternatives(role, storageId, techMap, amount,
                ProductionDataFactory.uniqueBatchNumber(), alternativeInputs);
    }

    @Step("API: створити виробництво з явним вибором alternativeInputs, партія «{batchNumber}»")
    public ManufacturingItemResponse createAsWithAlternatives(
            UserRole role,
            Long storageId,
            TechnologicalMapResponse techMap,
            double amount,
            String batchNumber,
            List<com.erp.models.request.AlternativeInputRequest> alternativeInputs) {
        var request = ProductionDataFactory.buildCreateRequest(
                techMap, amount, java.time.LocalDate.now(),
                batchNumber, alternativeInputs);
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.PRODUCTION_POST_CREATE,
                role,
                request,
                String.valueOf(storageId));
        validateSuccess(response, "Create production with alternativeInputs");
        List<ManufacturingItemResponse> created = response.jsonPath()
                .getList("", ManufacturingItemResponse.class);
        if (created == null || created.isEmpty()) {
            throw new IllegalStateException("Empty create production response");
        }
        return created.getFirst();
    }

    @Step("API: PUT production (raw request) id={productionId}")
    public Response updateRaw(UserRole role,
                              Long productionId,
                              Long storageId,
                              com.erp.models.request.ManufacturingListRequest request) {
        return apiExecutor.execute(
                ApiEndpointDefinition.PRODUCTION_PUT_UPDATE,
                role,
                request,
                productionId,
                storageId);
    }

    @Step("API: спроба створити виробництво (очікується помилка валідації)")
    public Response tryCreateAs(UserRole role,
                                Long storageId,
                                com.erp.models.request.ManufacturingListRequest request) {
        return apiExecutor.execute(
                ApiEndpointDefinition.PRODUCTION_POST_CREATE,
                role,
                request,
                String.valueOf(storageId));
    }

    @Step("API: Отримати залишок ресурсу {resourceId} на складі {storageId}")
    public double getResourceStock(Long storageId, Long resourceId) {
        return ProductionStockAssertions.resourceStockExact(apiExecutor, storageId, UserRole.ADMIN, resourceId);
    }

    private void topUpIfNeeded(Long storageId, Long resourceId, double minimum) {
        double current = getResourceStock(storageId, resourceId);
        if (current >= minimum) {
            return;
        }
        double toAdd = minimum - current;
        RelocationStockSeeder.receiveFromSupplier(
                apiExecutor,
                UserRole.ADMIN,
                storageId,
                Map.of(resourceId, toAdd));
        double after = getResourceStock(storageId, resourceId);
        log.info("Topped up resource {} on storage {}: {} → {}", resourceId, storageId, current, after);
    }

    @Step("FIXTURE: Seed input stock via relocation receive (SUPPLIER → storage {storageId})")
    private void seedStockViaRelocation(Long storageId, Long input1, Long input2) {
        RelocationStockSeeder.receiveFromSupplier(
                apiExecutor,
                UserRole.ADMIN,
                storageId,
                Map.of(input1, INPUT_STOCK, input2, INPUT_STOCK));
        log.info("Seeded stock via relocation receive: storage={}, resources=[{}, {}], amount={}",
                storageId, input1, input2, INPUT_STOCK);
    }
}
