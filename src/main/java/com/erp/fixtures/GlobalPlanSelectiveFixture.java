package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.global_plan.GlobalPlanDataFactory;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.config.LocalFixtureEnvironment;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.assertj.core.api.SoftAssertions;

import java.nio.file.*;
import java.time.*;
import java.util.*;

import static com.erp.data.factories.global_plan.GlobalPlanDataFactory.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Every location/resource/map belongs to this scenario; no owner-storage configuration. */
public class GlobalPlanSelectiveFixture {
    public final String marker = "gp-selective-" + UUID.randomUUID();
    public final ApiExecutor api;
    public final UserFixture users;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final TechnologicalMapFixture maps;
    private final GlobalPlanFixture globalPlans;
    private final ObjectMapper json = new ObjectMapper().findAndRegisterModules();
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> ownedResources = new ArrayList<>();
    private final Map<Long, Long> ownedMaps = new LinkedHashMap<>();
    private final Set<Long> ownedPlans = Collections.synchronizedSet(new LinkedHashSet<>());
    public StorageResponse root, a, b, control;
    public ResourceResponse product, semi, q, t, v, manual, raw;
    public TechnologicalMapResponse productMap, semiMap, qMap, tMap, vMap, newProductMap;
    public GlobalPlanResponse gp;
    public PlanResponse planA, planB, planControl;
    public DecompositionRequest savedSnapshot, recalculated;
    public YearMonth period;

    public GlobalPlanSelectiveFixture(TestContext context, ApiExecutor api) {
        this.api = api; users = new UserFixture(context, api);
        storages = new StorageFixture(context, api); resources = new ResourceFixture(context, api);
        maps = new TechnologicalMapFixture(context, api);
        globalPlans = new GlobalPlanFixture(context, api);
    }

    @Step("Arrange: власні A/B/control; GP → A P10/S20, B Q5/T6/V7; ручні B T99/V7/M4")
    public void prepare() {
        assertThat("dev".equals(System.getProperty("env", "dev")) || LocalFixtureEnvironment.isIsolatedLocal())
                .as("Selective plan fixture requires dev or an isolated local worker").isTrue();
        root = location(storages.createRootStorage(marker + "-root-"));
        a = location(storages.createProductionStorage(root.getId(), marker + "-A-"));
        b = location(storages.createProductionStorage(root.getId(), marker + "-B-"));
        control = location(storages.createProductionStorage(root.getId(), marker + "-control-"));
        resources.fetchSharedUnit(1); resources.fetchSharedResourceCategory();
        product = resource("P"); semi = resource("S"); q = resource("Q"); t = resource("T");
        v = resource("V"); manual = resource("manual"); raw = resource("raw");
        productMap = map("P", a, List.of(usage(semi, 2), usage(raw, 1)), product);
        semiMap = map("S", a, List.of(usage(raw, 1)), semi);
        qMap = map("Q", b, List.of(usage(raw, 1)), q);
        tMap = map("T", b, List.of(usage(raw, 1)), t);
        vMap = map("V", b, List.of(usage(raw, 1)), v);
        period = allocatePeriod();
        var created = api.execute(ApiEndpointDefinition.GLOBAL_PLAN_POST_CREATE, UserRole.ADMIN,
                GlobalPlanRequest.builder().description(marker).month(period.getMonthValue()).year(period.getYear())
                        .output(List.of(usage(product, 10), usage(q, 5), usage(t, 6), usage(v, 7))).build());
        if (created.statusCode() >= 200 && created.statusCode() < 300) gp = created.as(GlobalPlanResponse.class);
        manifest(); ok(created);
        var original = decomposition(productMap.getId(), 20);
        assertThat(decompose(original).isComplete()).isTrue();
        ok(generate(original, List.of(), UserRole.ADMIN));
        planA = locationPlan(a); planB = locationPlan(b);
        assertOutput(planA, Map.of(product.getId(), 10.0, semi.getId(), 20.0));
        assertOutput(planB, Map.of(q.getId(), 5.0, t.getId(), 6.0, v.getId(), 7.0));
        var controlCreated = api.execute(ApiEndpointDefinition.PLAN_POST_CREATE, UserRole.ADMIN,
                PlanRequest.builder().storageId(control.getId()).description(marker + " control")
                        .month(period.getMonthValue()).year(period.getYear()).output(List.of(usage(manual, 8))).build());
        trackPlan(controlCreated); ok(controlCreated); planControl = controlCreated.as(PlanResponse.class);
        var edited = update(planB.getId(), manualBody(99, 4)); ok(edited);
        planB = readPlan(planB.getId());
        assertOutput(planB, Map.of(t.getId(), 99.0, v.getId(), 7.0, manual.getId(), 4.0));
        savedSnapshot = readGlobal().getDecomposition();
        assertThat(mapIds(savedSnapshot)).contains(productMap.getId(), semiMap.getId(), qMap.getId(), tMap.getId(), vMap.getId());
        manifest();
    }

    private YearMonth allocatePeriod() {
        YearMonth current = YearMonth.now(ZoneId.of("Europe/Kyiv"));
        if (LocalFixtureEnvironment.isIsolatedLocal()) {
            globalPlans.clearOccupiedLocalPeriod(current);
            return current;
        }
        var all = api.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_ALL, UserRole.ADMIN); ok(all);
        var existing = DatabaseIntegrityValidator.extractList(all, GlobalPlanResponse.class);
        YearMonth period = current;
        for (int i = 0; i < 240; i++, period = period.plusMonths(1)) {
            var candidate = period;
            if (existing.stream().noneMatch(p -> p.getMonth() == candidate.getMonthValue() && p.getYear() == candidate.getYear())) break;
        }
        return period;
    }

    private StorageResponse location(StorageResponse result) { locations.add(result); manifest(); return result; }
    private ResourceResponse resource(String name) {
        var result = resources.createUniqueResource(marker + "-" + name + "-"); ownedResources.add(result); manifest(); return result;
    }
    public ResourceUsageRequest usage(ResourceResponse resource, double amount) { return new ResourceUsageRequest(resource.getId(), amount); }
    private TechnologicalMapResponse map(String name, StorageResponse storage, List<ResourceUsageRequest> inputs, ResourceResponse output) {
        var result = maps.createTechMapWithRequest(UserRole.ADMIN, TechnologicalMapDataFactory.createProductionMapWithStorages(
                marker + "-map-" + name, inputs, List.of(usage(output, 1)), Set.of(storage.getId())).build());
        ownedMaps.put(result.getId(), storage.getId()); manifest(); return result;
    }

    private DecompositionRequest decomposition(long mapId, int semiAmount) {
        return DecompositionRequest.builder().blocks(List.of(
                block(item(product.getId(), assignment(a.getId(), mapId, "10")),
                      item(q.getId(), assignment(b.getId(), qMap.getId(), "5")),
                      item(t.getId(), assignment(b.getId(), tMap.getId(), "6")),
                      item(v.getId(), assignment(b.getId(), vMap.getId(), "7"))),
                block(item(semi.getId(), assignment(a.getId(), semiMap.getId(), String.valueOf(semiAmount)))))).build();
    }

    @Step("Mutate: техкарта P version+1, S2 → S3; snapshot GP і локальні плани ще незмінні")
    public void changeMap() {
        var update = TechnologicalMapDataFactory.fromExisting(productMap).build();
        update.getInput().stream().filter(row -> row.getResourceId().equals(semi.getId())).findFirst().orElseThrow()
                .setAmount(java.math.BigDecimal.valueOf(3));
        var response = maps.updateTechMap(UserRole.ADMIN, productMap.getId(), update);
        ok(response); newProductMap = response.as(TechnologicalMapResponse.class);
        ownedMaps.put(newProductMap.getId(), a.getId()); manifest();
        assertThat(newProductMap.getId()).isNotEqualTo(productMap.getId());
        assertThat(newProductMap.getVersion()).isEqualTo(productMap.getVersion() + 1);
        assertThat(mapIds(readGlobal().getDecomposition())).contains(productMap.getId()).doesNotContain(newProductMap.getId());
        assertUnchangedAll();
        // Replay the persisted blocks/assignments, changing only the invalid map and the dependent S amount as the UI rescales it.
        recalculated = json.convertValue(savedSnapshot, DecompositionRequest.class);
        for (var block : recalculated.getBlocks()) for (var item : block.getItems()) for (var assignment : item.getAssignments()) {
            if (assignment.getTechnologicalMapId().equals(productMap.getId())) assignment.setTechnologicalMapId(newProductMap.getId());
            if (item.getResourceId().equals(semi.getId())) assignment.setAmount(java.math.BigDecimal.valueOf(30));
        }
        var decomposition = decompose(recalculated);
        assertThat(decomposition.isComplete()).isTrue();
        assertThat(decomposition.getLocationPlans()).filteredOn(p -> p.getStorage().getId().equals(a.getId())).singleElement()
                .satisfies(p -> assertThat(p.getOutput()).anySatisfy(output -> {
                    assertThat(output.getResource().getId()).isEqualTo(semi.getId()); assertThat(output.getAmount()).isEqualTo(30.0);
                }));
    }

    public DecompositionResponse decompose(DecompositionRequest request) {
        var response = api.execute(ApiEndpointDefinition.GLOBAL_PLAN_DECOMPOSE, UserRole.ADMIN, request, gp.getId());
        ok(response); return response.as(DecompositionResponse.class);
    }
    public Map<String, Object> generationBody(DecompositionRequest request, List<Map<String, Long>> choices) {
        return Map.of("blocks", request.getBlocks(), "takeGenerated", choices);
    }
    @Step("Preview реального blocks snapshot без mutation")
    public Response preview() { return api.execute(ApiEndpointDefinition.GLOBAL_PLAN_GENERATE_PREVIEW, UserRole.ADMIN, Map.of("blocks", recalculated.getBlocks()), gp.getId()); }
    @Step("Generate зі збережених assignments та явного takeGenerated")
    public Response generate(DecompositionRequest request, List<Map<String, Long>> choices, UserRole role) {
        var response = api.execute(ApiEndpointDefinition.GLOBAL_PLAN_GENERATE, role, generationBody(request, choices), gp.getId());
        trackGeneration(response); return response;
    }
    public void trackGeneration(Response response) {
        if (response.statusCode() < 200 || response.statusCode() >= 300) return;
        for (var plan : response.as(GenerationResponse.class).getPlans()) ownedPlans.add(plan.getPlan().getId());
        manifest();
    }
    private void trackPlan(Response response) { if (response.statusCode() >= 200 && response.statusCode() < 300) { ownedPlans.add(response.jsonPath().getLong("id")); manifest(); } }
    public Response update(long id, PlanRequest request) { return api.execute(ApiEndpointDefinition.PLAN_PUT_UPDATE, UserRole.ADMIN, request, id); }
    public PlanRequest manualBody(double tAmount, double addedAmount) {
        return PlanRequest.builder().description(marker + " ручні правки B").storageId(b.getId())
                .month(period.getMonthValue()).year(period.getYear())
                .output(List.of(usage(t, tAmount), usage(v, 7), usage(manual, addedAmount))).build();
    }
    public PlanRequest affectedConflictBody() {
        return PlanRequest.builder().description(marker + " A manually changed").storageId(a.getId())
                .month(period.getMonthValue()).year(period.getYear())
                .output(List.of(usage(product, 10), usage(semi, 27))).build();
    }
    public PlanResponse readPlan(long id) {
        var response = api.execute(ApiEndpointDefinition.PLAN_GET_BY_ID, UserRole.ADMIN, null, id); ok(response); return response.as(PlanResponse.class);
    }
    public GlobalPlanResponse readGlobal() {
        var response = api.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_BY_ID, UserRole.ADMIN, null, gp.getId()); ok(response); return response.as(GlobalPlanResponse.class);
    }
    public List<PlanResponse> plans(StorageResponse storage) {
        var response = api.execute(ApiEndpointDefinition.PLAN_GET_ALL, UserRole.ADMIN, String.valueOf(storage.getId())); ok(response);
        return DatabaseIntegrityValidator.extractList(response, PlanResponse.class).stream()
                .filter(p -> p.getMonth().equals(period.getMonthValue()) && p.getYear().equals(period.getYear())).toList();
    }
    public PlanResponse locationPlan(StorageResponse storage) { var list = plans(storage); assertThat(list).hasSize(1); ownedPlans.add(list.getFirst().getId()); return list.getFirst(); }

    public static Set<Long> mapIds(DecompositionRequest snapshot) {
        var ids = new LinkedHashSet<Long>();
        for (var block : snapshot.getBlocks()) for (var item : block.getItems()) for (var a : item.getAssignments()) ids.add(a.getTechnologicalMapId());
        return ids;
    }
    public static void assertOutput(PlanResponse plan, Map<Long, Double> expected) {
        var actual = new LinkedHashMap<Long, Double>();
        for (var row : plan.getOutput()) { assertThat(actual).doesNotContainKey(row.getResource().getId()); actual.put(row.getResource().getId(), row.getAmount()); }
        assertThat(actual).isEqualTo(expected);
    }
    @Step("GET: ручні додавання/видалення/кількості B, її id/опис/період та control незмінні")
    public void assertProtected(PlanResponse expectedB) {
        assertThat(readPlan(expectedB.getId())).usingRecursiveComparison().isEqualTo(expectedB);
        assertThat(readPlan(planControl.getId())).usingRecursiveComparison().isEqualTo(planControl);
        assertThat(plans(b)).extracting(PlanResponse::getId).containsExactly(expectedB.getId());
        assertThat(plans(control)).extracting(PlanResponse::getId).containsExactly(planControl.getId());
    }
    public void assertUnchangedAll() {
        assertProtected(planB); assertThat(readPlan(planA.getId())).usingRecursiveComparison().isEqualTo(planA);
    }
    @Step("GET: A P10/S30, B/control захищені, snapshot містить нову карту")
    public void assertUpdated(PlanResponse expectedB) {
        assertOutput(locationPlan(a), Map.of(product.getId(), 10.0, semi.getId(), 30.0));
        assertProtected(expectedB);
        assertThat(mapIds(readGlobal().getDecomposition())).contains(newProductMap.getId()).doesNotContain(productMap.getId());
        Allure.addAttachment("Selective generation persisted state", "A=" + locationPlan(a) + "\nB=" + readPlan(expectedB.getId()) + "\ncontrol=" + readPlan(planControl.getId()));
    }

    private synchronized void manifest() {
        try {
            var path = Path.of(System.getProperty("test.output.directory", "target"), marker + "-owned.json");
            Files.createDirectories(path.getParent());
            json.writerWithDefaultPrettyPrinter().writeValue(path.toFile(), Map.of(
                    "marker", marker, "environment", System.getProperty("env", "dev"),
                    "locations", locations.stream().map(l -> Map.of("id",l.getId(),"name",l.getName())).toList(),
                    "resources", ownedResources.stream().map(r -> Map.of("id",r.getId(),"name",r.getName())).toList(),
                    "maps", ownedMaps, "plans", List.copyOf(ownedPlans), "globalPlanId", gp == null ? 0 : gp.getId()));
        } catch (Exception e) { throw new IllegalStateException("Owned GP selective manifest", e); }
    }

    @Step("Cleanup власного GP, усіх локальних планів, техкарт, ресурсів і локацій з повторними GET")
    public void cleanup() {
        var softly = new SoftAssertions();
        softly.check(users::deactivateTrackedUsers);
        if (gp != null) softly.check(() -> {
            var deleted = api.execute(ApiEndpointDefinition.GLOBAL_PLAN_DELETE, UserRole.ADMIN, null, gp.getId());
            assertThat(deleted.statusCode()).isIn(200,204,404);
            assertThat(api.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_BY_ID, UserRole.ADMIN, null, gp.getId()).statusCode()).isEqualTo(404);
        });
        if (period != null) for (var storage : List.of(a,b,control)) if (storage != null) softly.check(() -> {
            for (var p : plans(storage)) { assertThat(p.getOutput()).allSatisfy(row -> assertThat(ownedResources.stream().map(ResourceResponse::getId).toList()).contains(row.getResource().getId())); ownedPlans.add(p.getId()); }
        });
        for (long id : List.copyOf(ownedPlans)) softly.check(() -> {
            assertThat(api.execute(ApiEndpointDefinition.PLAN_DELETE, UserRole.ADMIN, null, id).statusCode()).isIn(200,204,404);
            // Entity-based permission resolution denies an absent plan before the controller's not-found handler.
            assertThat(api.execute(ApiEndpointDefinition.PLAN_GET_BY_ID, UserRole.ADMIN, null, id).statusCode()).isIn(403,404);
        });
        if (period != null) for (var storage : List.of(a,b,control)) softly.check(() -> assertThat(plans(storage))
                .as("GET list independently proves deletion of own plans").isEmpty());
        for (var storage : locations) if (ownedMaps.containsValue(storage.getId())) softly.check(() -> {
            for (var active : maps.getActiveTechMapsByName(storage.getId(), UserRole.ADMIN, marker)) {
                assertThat(ownedMaps).containsKey(active.getId());
                assertThat(maps.deactivateTechMap(UserRole.ADMIN, active.getId(), storage.getId()).statusCode()).isBetween(200,299);
            }
            assertThat(maps.getActiveTechMapsByName(storage.getId(), UserRole.ADMIN, marker)).isEmpty();
        });
        for (var resource : ownedResources) softly.check(() -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200,299);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        });
        for (var storage : locations.reversed()) softly.check(() -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, storage.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, storage.getId()).getActive()).isFalse();
            storages.untrackForCleanup(storage.getId());
        });
        manifest(); softly.assertAll();
    }
    public static void ok(Response response) { assertThat(response.statusCode()).as(response.asString()).isEqualTo(200); }
}
