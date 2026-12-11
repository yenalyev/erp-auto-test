package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.*;
import com.erp.models.request.*;
import com.erp.models.query.DefectQuery;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.helpers.ProductionStockAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static org.assertj.core.api.Assertions.assertThat;

/** All mutations are scoped to this fixture's IDs, including unexpected accepted negative requests. */
public class TechMapMultiOutputFixture {
    public final String marker = "tm-mo-" + UUID.randomUUID().toString().substring(0, 8);
    public final TechnologicalMapFixture maps;
    public StorageResponse parent, location, control, supplier;
    public ResourceResponse raw, first, second, bridge, unused;
    public TechnologicalMapResponse source, sibling;
    private final ApiExecutor api;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final RelocationFixture relocations;
    private final UserFixture users;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<Long> resourceIds = new ArrayList<>();
    private final Map<Long, TechnologicalMapResponse> ownedMaps = new LinkedHashMap<>();
    private final Map<Long, Long> productions = new ConcurrentHashMap<>();
    private final Map<Long, Long> receives = new LinkedHashMap<>();
    private final Set<Long> defects = new LinkedHashSet<>();
    private boolean actorBound;
    private boolean rawManualSelection;

    public TechMapMultiOutputFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        maps = new TechnologicalMapFixture(context, api);
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        relocations = new RelocationFixture(context, api);
        users = new UserFixture(context, api);
    }

    @Step("Arrange: власні parent, work, control та п'ять ресурсів")
    public void prepare() {
        parent = own(storages.createRootStorage(marker + "-parent"));
        location = own(storages.createProductionStorage(parent.getId(), marker + "-work"));
        control = own(storages.createProductionStorage(parent.getId(), marker + "-control"));
        maps.setMode(location.getId(), StorageTechnologicalMapMode.EDIT_ALLOWED);
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        raw = resource("sheet"); first = resource("A"); second = resource("B");
        bridge = resource("C"); unused = resource("unused");
        sibling = create(mapRequest("sibling", unused, List.of(new ResourceUsageRequest(bridge.getId(), 1.0))));
        Allure.addAttachment("Owned multi-output fixture", "marker=" + marker + ", work=" + location.getId()
                + ", control=" + control.getId() + ", resources=" + resourceIds);
    }

    private StorageResponse own(StorageResponse value) { locations.add(value); return value; }
    private ResourceResponse resource(String suffix) {
        return trackResource(resources.createUniqueResource(marker + "-" + suffix + "-"));
    }

    @Step("Підготувати {count} різних вихідних ресурсів із власними ID")
    public List<ResourceResponse> outputResources(int count) {
        if (count < 2) throw new IllegalArgumentException("At least two outputs required");
        var result = new ArrayList<ResourceResponse>(List.of(first, second));
        while (result.size() < count) result.add(resource("output-" + (result.size() + 1)));
        return result;
    }

    @Step("GET каталогу з вагою лише для власних ресурсів")
    public List<ResourceResponse> weightedResources() {
        var response = api.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_GET_ALL, UserRole.ADMIN,
                Map.of("name", marker, "includeFields", "productWeight", "size", 100));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("content", ResourceResponse.class);
    }

    private ResourceResponse trackResource(ResourceResponse value) {
        resourceIds.add(value.getId());
        return value;
    }

    @Step("Окремі виробничі ресурси категорії, що входить до залишків добового звіту")
    public void useDailyReportStockCategory() {
        // DailyReportFacade includes category 6 in REPORT_ITEM_CATEGORIES.
        long reportCategory = 6L;
        raw = trackResource(resources.createUniqueResource(marker + "-report-sheet-", reportCategory));
        first = trackResource(resources.createUniqueResource(marker + "-report-A-", reportCategory));
        second = trackResource(resources.createUniqueResource(marker + "-report-B-", reportCategory));
    }

    public TechnologicalMapRequest mapRequest(String suffix, ResourceResponse input, List<ResourceUsageRequest> output) {
        return TechnologicalMapRequest.builder().name(marker + "-" + suffix).type("PRODUCTION")
                .storageIds(Set.of(location.getId())).input(List.of(new ResourceUsageRequest(input.getId(), 1.0)))
                .output(output).build();
    }

    public TechnologicalMapRequest sourceRequest() {
        return mapRequest("two-outputs", raw, List.of(new ResourceUsageRequest(first.getId(), 2.0),
                new ResourceUsageRequest(second.getId(), 3.0)));
    }

    @Step("Підготувати трубу в метрах, заготовки в штуках і брухт у кілограмах")
    public TechnologicalMapRequest pipeCuttingRequest(boolean adjustableScrap) {
        raw = resourceWithUnit("pipe", "м", "m");
        first = resourceWithUnit("housing", "шт", "шт.", "pcs");
        second = resourceWithUnit("scrap", "кг", "kg");
        var scrap = new ResourceUsageRequest(second.getId(), 0.25);
        scrap.setAdjustableAmount(adjustableScrap);
        return mapRequest("pipe-cutting", raw, List.of(new ResourceUsageRequest(first.getId(), 3.0), scrap));
    }

    private ResourceResponse resourceWithUnit(String suffix, String... unitNames) {
        Long unitId = resources.resolveMeasurementUnitId(unitNames);
        return trackResource(resources.createUniqueResource(marker + "-" + suffix + "-", unitId,
                unused.getCategory().getId()));
    }

    public ManufacturingRunRequest pipeCuttingRun(String suffix, int runs, BigDecimal scrapTotal) {
        var draft = request(suffix, runs).items().getFirst();
        var scrap = draft.outputs().getLast();
        return new ManufacturingRunRequest(null, List.of(new ManufacturingRunRequest.Item(draft.techMapId(),
                draft.amountOfTechMapRuns(), draft.date(), List.of(draft.outputs().getFirst(),
                new ManufacturingRunRequest.Output(scrap.resourceId(), scrap.batchNumber(), scrapTotal)),
                List.of(ResourceUsageRequest.builder().resourceId(raw.getId()).build()), draft.alternativeInputs())));
    }

    @Step("GET виготовлення і звірка норм, фактичного випуску та списання труби")
    public Response assertPipeCutting(long id, int runs, BigDecimal scrap, boolean adjustableScrap) {
        var response = api.execute(ApiEndpointDefinition.PRODUCTION_GET_BY_ID, UserRole.ADMIN, null, id, location.getId());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        Allure.addAttachment("Збережене виготовлення", response.asString());
        var json = response.jsonPath();
        assertThat(json.getLong("technologicalMap.id")).isEqualTo(source.getId());
        assertThat(json.getDouble("techMapRuns")).isEqualTo((double) runs);
        assertThat(json.getList("outputs")).hasSize(2);
        String housing = "outputs.find { it.resource.id == " + first.getId() + " }";
        String scrapRow = "outputs.find { it.resource.id == " + second.getId() + " }";
        assertThat(json.getDouble(housing + ".amount")).isEqualTo(3.0);
        assertThat(json.getDouble(housing + ".totalAmount")).isEqualTo(3.0 * runs);
        assertThat(json.getBoolean(housing + ".adjustableAmount")).isFalse();
        assertThat(json.getDouble(scrapRow + ".amount")).isEqualTo(0.25);
        assertThat(json.getDouble(scrapRow + ".totalAmount")).isEqualTo(scrap.doubleValue());
        assertThat(json.getBoolean(scrapRow + ".adjustableAmount")).isEqualTo(adjustableScrap);
        assertThat(json.getList("input.resource.id", Long.class)).containsExactly(raw.getId());
        assertThat(json.getDouble("input[0].totalAmount")).isEqualTo((double) runs);
        return response;
    }

    public void assertPipeStock(ProductionStockAssertions.StockSnapshot before, int runs, double scrap) {
        var after = stock(location.getId());
        var expected = new LinkedHashMap<Long, Double>();
        for (Long id : resourceIds) expected.put(id, 0.0);
        expected.put(raw.getId(), (double) -runs);
        expected.put(first.getId(), 3.0 * runs);
        expected.put(second.getId(), scrap);
        ProductionStockAssertions.assertDelta(before, after, expected, first.getId());
    }

    @Step("Створити техкарту й відразу відстежити id для cleanup")
    public TechnologicalMapResponse create(TechnologicalMapRequest request) {
        Response response = api.execute(ApiEndpointDefinition.TECH_MAP_CREATE, UserRole.ADMIN, request);
        trackMap(response);
        assertThat(response.statusCode()).as("Create map: %s", response.asString()).isEqualTo(200);
        return response.as(TechnologicalMapResponse.class);
    }

    public void trackMap(Response response) {
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            var value = response.as(TechnologicalMapResponse.class);
            if (value.getId() != null) ownedMaps.put(value.getId(), value);
        }
    }

    public void ensureSource() { if (source == null) source = create(sourceRequest()); }

    @Step("Arrange: отримати 30 листів на власну локацію")
    public void seedStock() {
        supplier = own(storages.createStorage(StorageRequest.builder()
                .name(com.erp.data.factories.storage.StorageDataFactory.uniqueName(marker + "-supplier"))
                .kind(StorageKind.LOCATION).relation(StorageRelation.EXTERNAL)
                .features(Set.of(LocationFeature.RELOCATIONS)).accessMode(StorageAccessMode.FULL_ACCESS).build()));
        receiveRawBatch(30, marker + "-raw");
    }

    @Step("Отримати {amount} листів у партію {number}")
    public void receiveRawBatch(int amount, String number) {
        var request = RelocationDataFactory.buildReceiveRequest(supplier.getId(), location.getId(), raw.getId(),
                amount, number);
        var response = api.executeRelocationReceive(request, UserRole.ADMIN);
        if (response.statusCode() == 200) receives.put(response.as(RelocationResponse.class).getId(), location.getId());
        assertThat(response.statusCode()).as("Receive raw: %s", response.asString()).isEqualTo(200);
    }

    public StorageItemBatchResponse rawBatch(String number) {
        var matches = ProductionStockAssertions.queryBatches(api, location.getId(), UserRole.ADMIN,
                raw.getId(), false, number).stream().filter(batch -> number.equals(batch.getBatchNumber())).toList();
        assertThat(matches).hasSize(1);
        return matches.getFirst();
    }

    @Step("Встановити ручний вибір партії лише для власної сировини на work-локації")
    public void setManualRawBatchSelection(boolean enabled) {
        var changed = api.execute(ApiEndpointDefinition.RESOURCE_BATCH_SELECTION_PUT, UserRole.ADMIN,
                new ResourceBatchSelectionRequest(enabled), location.getId(), raw.getId());
        assertThat(changed.statusCode()).isBetween(200, 299);
        rawManualSelection = enabled;
        var saved = api.execute(ApiEndpointDefinition.RESOURCE_BATCH_SELECTION_GET, UserRole.ADMIN, location.getId().toString());
        assertThat(saved.statusCode()).isEqualTo(200);
        var ids = saved.jsonPath().getList("", Long.class);
        assertThat(ids.contains(raw.getId())).isEqualTo(enabled);
    }

    public ManufacturingRunRequest request(String suffix, double runs) {
        ensureSource();
        return new ManufacturingRunRequest(null, List.of(new ManufacturingRunRequest.Item(source.getId(),
                BigDecimal.valueOf(runs), LocalDate.now(ZoneId.of("Europe/Kyiv")),
                List.of(new ManufacturingRunRequest.Output(first.getId(), marker + "-A-" + suffix),
                        new ManufacturingRunRequest.Output(second.getId(), marker + "-B-" + suffix)),
                List.of(new ResourceUsageRequest(raw.getId(), 1.0)), List.of())));
    }

    @Step("Запитати номери партій для кожного виходу, як форма виробництва")
    public ManufacturingRunRequest withSuggestedBatches(ManufacturingRunRequest request) {
        var item = request.items().getFirst();
        var response = api.execute(ApiEndpointDefinition.PRODUCTION_SUGGEST_BATCH_NUMBERS, UserRole.ADMIN,
                new ManufacturingRunRequest.Item(item.techMapId(), item.amountOfTechMapRuns(), item.date(),
                        List.of(), item.inputs(), item.alternativeInputs()), location.getId());
        assertThat(response.statusCode()).as("Batch suggestions: %s", response.asString()).isEqualTo(200);
        var suggestions = response.jsonPath().getList("", Map.class);
        assertThat(suggestions).hasSize(2);
        List<ManufacturingRunRequest.Output> outputs = new ArrayList<>();
        for (var suggestion : suggestions) {
            var id = ((Number) suggestion.get("resourceId")).longValue();
            String number = (String) suggestion.get("batchNumber");
            assertThat(number).isNotBlank();
            outputs.add(new ManufacturingRunRequest.Output(id, number));
        }
        assertThat(outputs).extracting(ManufacturingRunRequest.Output::resourceId)
                .containsExactlyInAnyOrder(first.getId(), second.getId());
        assertThat(outputs).extracting(ManufacturingRunRequest.Output::batchNumber).doesNotHaveDuplicates();
        return new ManufacturingRunRequest(request.shift(), List.of(new ManufacturingRunRequest.Item(item.techMapId(),
                item.amountOfTechMapRuns(), item.date(), outputs, item.inputs(), item.alternativeInputs())));
    }

    @Step("POST реального багатовихідного payload на локацію {storageId}")
    public Response post(ManufacturingRunRequest request, UserRole role, Long storageId) {
        var response = api.execute(ApiEndpointDefinition.PRODUCTION_POST_CREATE, role, request, storageId);
        trackProductions(response, storageId);
        return response;
    }

    public void trackProductions(Response response, Long storageId) {
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            for (Object id : response.jsonPath().getList("id")) productions.put(((Number) id).longValue(), storageId);
        }
    }

    public ProductionStockAssertions.StockSnapshot stock(Long storageId) {
        return ProductionStockAssertions.capture(api, storageId, UserRole.ADMIN, Set.copyOf(resourceIds), marker);
    }

    @Step("Повторний GET: обидва виходи, партії та точні кількості")
    public void assertSaved(long id, ManufacturingRunRequest request) {
        var response = api.execute(ApiEndpointDefinition.PRODUCTION_GET_BY_ID, UserRole.ADMIN, null, id, location.getId());
        assertThat(response.statusCode()).isEqualTo(200);
        var item = request.items().getFirst();
        assertThat(response.jsonPath().getLong("technologicalMap.id")).isEqualTo(source.getId());
        var outputs = response.jsonPath().getList("outputs", Map.class);
        assertThat(outputs).hasSize(2);
        List<UUID> batchIds = new ArrayList<>();
        for (var expected : item.outputs()) {
            var output = outputs.stream().filter(value -> ((Number) ((Map<?, ?>) value.get("resource"))
                    .get("id")).longValue() == expected.resourceId()).findFirst().orElseThrow();
            double norm = expected.resourceId().equals(first.getId()) ? 2.0 : 3.0;
            assertThat(((Number) output.get("amount")).doubleValue()).isEqualTo(norm);
            assertThat(((Number) output.get("totalAmount")).doubleValue()).isEqualTo(norm * item.amountOfTechMapRuns().doubleValue());
            assertThat(output.get("batchNumber")).isEqualTo(expected.batchNumber());
            var batch = ProductionStockAssertions.queryBatches(api, location.getId(), UserRole.ADMIN,
                    expected.resourceId(), true, expected.batchNumber());
            assertThat(batch).hasSize(1);
            batchIds.add(batch.getFirst().getBatchUuid());
        }
        assertThat(item.outputs()).extracting(ManufacturingRunRequest.Output::batchNumber).doesNotHaveDuplicates();
        assertThat(batchIds).doesNotContainNull().doesNotHaveDuplicates();
        Allure.addAttachment("Persisted multi-output production", response.asString());
    }

    public void assertDelta(ProductionStockAssertions.StockSnapshot before, double runs) {
        var after = stock(location.getId());
        for (Long id : resourceIds) {
            double delta = id.equals(raw.getId()) ? -runs : id.equals(first.getId()) ? 2 * runs : id.equals(second.getId()) ? 3 * runs : 0;
            assertThat(after.amountOf(id)).as("Stock delta for resource %s", id).isEqualTo(before.amountOf(id) + delta);
        }
    }

    public void bindOwner(PlaywrightSessionProvider playwright) {
        bindOwner(playwright, List.of());
    }

    public void bindOwner(PlaywrightSessionProvider playwright, List<String> permissionKeys) {
        var actor = users.createBusinessActor(playwright, BusinessRole.BUSINESS_UNIT_OWNER, List.of(location), permissionKeys);
        actorBound = true;
        api.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, actor.username(), actor.password());
    }

    public void assertSiblingUnchanged() {
        assertThat(maps.getById(UserRole.ADMIN, sibling.getId(), location.getId()))
                .usingRecursiveComparison().isEqualTo(sibling);
    }

    public List<Long> journalIds(Long storageId) {
        var response = api.execute(ApiEndpointDefinition.PRODUCTION_GET_ALL_BY_STORE_ID,
                UserRole.ADMIN, String.valueOf(storageId));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("content.id", Long.class);
    }

    public StorageItemBatchResponse batch(ManufacturingRunRequest.Output output) {
        var matches = producedBatches(output);
        assertThat(matches).hasSize(1);
        return matches.getFirst();
    }

    public List<StorageItemBatchResponse> producedBatches(ManufacturingRunRequest.Output output) {
        return ProductionStockAssertions.queryBatches(api, location.getId(), UserRole.ADMIN,
                output.resourceId(), true, output.batchNumber());
    }

    @Step("Multipart POST: брак з ID виробництва і вибраним вихідним ресурсом")
    public Response postDefect(DefectRequest request) {
        var response = api.executeDefectCreate(request, UserRole.ADMIN);
        trackDefect(response);
        return response;
    }

    public void trackDefect(Response response) {
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            defects.add(response.as(DefectResponse.class).getId());
        }
    }

    public List<Long> defectJournalIds() {
        var response = api.executeWithQueryParams(ApiEndpointDefinition.DEFECT_GET_PAGE, UserRole.ADMIN,
                DefectQuery.builder().storageId(location.getId()).build().toListQueryParams());
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("content.id", Long.class);
    }

    @Step("Видалити власний брак та перевірити журнал")
    public void deleteDefect(Long id) {
        var response = api.execute(ApiEndpointDefinition.DEFECT_DELETE, UserRole.ADMIN, null, id, location.getId());
        assertThat(response.statusCode()).as(response.asString()).isIn(200, 204);
        defects.remove(id);
        assertThat(defectJournalIds()).doesNotContain(id);
    }

    @Step("Cleanup: видалити власні виготовлення; перевірити повторним GET")
    public void cleanupProductions() {
        var failures = new ArrayList<String>();
        Map.copyOf(productions).forEach((id, storageId) -> attempt(failures, () -> {
            var response = api.execute(ApiEndpointDefinition.PRODUCTION_DELETE, UserRole.ADMIN, null, id, storageId);
            assertThat(response.statusCode()).isIn(200, 204);
            productions.remove(id);
            assertThat(journalIds(storageId)).doesNotContain(id);
        }));
        assertThat(failures).as("Production cleanup").isEmpty();
    }

    @Step("Cleanup: лише власні карти, отримання, ресурси, локації та actor; GET архівації")
    public void cleanup() {
        var failures = new ArrayList<String>();
        for (Long id : List.copyOf(defects)) attempt(failures, () -> deleteDefect(id));
        attempt(failures, this::cleanupProductions);
        if (rawManualSelection) attempt(failures, () -> setManualRawBatchSelection(false));
        var mapList = new ArrayList<>(ownedMaps.values());
        Collections.reverse(mapList);
        for (var map : mapList) attempt(failures, () -> {
            var active = maps.getActiveTechMapsByName(location.getId(), UserRole.ADMIN, map.getName());
            if (active.stream().anyMatch(value -> value.getId().equals(map.getId()))) {
                assertThat(maps.deactivateTechMap(UserRole.ADMIN, map.getId(), location.getId()).statusCode()).isIn(200, 204);
            }
            assertThat(maps.getActiveTechMapsByName(location.getId(), UserRole.ADMIN, map.getName()))
                    .noneMatch(value -> value.getId().equals(map.getId()));
        });
        receives.forEach((id, storage) -> attempt(failures, () -> relocations.deleteRelocation(UserRole.ADMIN, id, storage)));
        for (var storage : locations.reversed()) attempt(failures, () -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, storage.getId()))
                    .as("Archive owned location %s", storage.getId()).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, storage.getId()).getActive()).isFalse();
            storages.untrackForCleanup(storage.getId());
        });
        for (Long id : resourceIds) attempt(failures, () -> {
            assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isIn(200, 204);
            assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
        });
        attempt(failures, users::deactivateTrackedUsers);
        if (actorBound) attempt(failures, () -> api.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER));
        Allure.addAttachment("Multi-output cleanup", "marker=" + marker + ", failures=" + failures);
        assertThat(failures).as("Multi-output fixture cleanup").isEmpty();
    }

    private static void attempt(List<String> failures, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError error) { failures.add(error.toString()); }
    }
}
