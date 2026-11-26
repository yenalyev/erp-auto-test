package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.*;
import com.erp.models.query.ProductionJournalQuery;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import com.erp.utils.helpers.ProductionBatchAssertions;
import com.erp.utils.helpers.ProductionStockAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/** Owns the full location tree and resources; business writes use an ephemeral location owner. */
public class ProductionAlternativeBatchFixture {
    public static final UserRole ACTOR = UserRole.DYNAMIC_LOCATION_OWNER;
    private final ApiExecutor api;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final TechnologicalMapFixture maps;
    private final ProductionFixture production;
    private final ShiftFixture shifts;
    private final UserFixture users;
    private final RelocationFixture relocations;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> ownedResources = new ArrayList<>();
    private final Map<Long, Long> productionLocations = new LinkedHashMap<>();
    private final Map<Long, Long> receiveLocations = new LinkedHashMap<>();
    public final LocalDate date = LocalDate.now(ZoneId.of("Europe/Kyiv"));
    public final String marker = "alt-day-" + UUID.randomUUID().toString().substring(0, 8);
    public StorageResponse storage, control;
    public TechnologicalMapResponse map;
    public ShiftResponse shift;
    public UserFixture.BusinessActor actor;

    public ProductionAlternativeBatchFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        maps = new TechnologicalMapFixture(context, api);
        production = new ProductionFixture(context, api);
        shifts = new ShiftFixture(context, api);
        users = new UserFixture(context, api);
        relocations = new RelocationFixture(context, api);
    }

    @Step("Arrange: власне дерево локацій, техкарта з двома групами, залишки та керівник")
    public void prepare(PlaywrightSessionProvider playwright) {
        StorageResponse parent = location(storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(marker + "-parent"))
                .kind(StorageKind.LOCATION).features(Set.of(LocationFeature.RELOCATIONS))
                .relation(StorageRelation.INTERNAL).accessMode(StorageAccessMode.FULL_ACCESS).build()));
        storage = location(storages.createProductionStorage(parent.getId(), marker + "-work"));
        control = location(storages.createProductionStorage(parent.getId(), marker + "-control"));
        StorageResponse supplier = location(storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(marker + "-supplier"))
                .kind(StorageKind.LOCATION).features(Set.of(LocationFeature.RELOCATIONS))
                .relation(StorageRelation.EXTERNAL).accessMode(StorageAccessMode.FULL_ACCESS).build()));
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        for (int i = 0; i < 6; i++) ownedResources.add(resources.createUniqueResource(marker + "-r" + i + "-"));
        var request = TechnologicalMapDataFactory.createProductionMapWithTwoGroups(ownedResources, storage.getId());
        request.setStorageIds(Set.of(storage.getId(), control.getId()));
        map = maps.createTechMapWithRequest(UserRole.ADMIN, request);
        for (StorageResponse target : List.of(storage, control)) {
            for (ResourceResponse resource : ownedResources.subList(0, 5)) {
                var receive = RelocationDataFactory.buildReceiveRequest(supplier.getId(), target.getId(),
                        resource.getId(), 100, marker + "-raw-" + resource.getId() + "-" + target.getId());
                Response received = api.executeRelocationReceive(receive, UserRole.ADMIN);
                assertThat(received.statusCode()).isBetween(200, 299);
                receiveLocations.put(received.as(RelocationResponse.class).getId(), target.getId());
            }
        }
        shift = shifts.create(UserRole.ADMIN, storage.getId(), shifts.uniqueRequest(marker));
        // A spare shift permits deleting the used shift during cleanup (the last shift is protected).
        shifts.create(UserRole.ADMIN, storage.getId(), shifts.uniqueRequest(marker + "-spare"));
        actor = users.createBusinessActor(playwright, BusinessRole.BUSINESS_UNIT_OWNER, List.of(storage));
        api.setSessionForRole(ACTOR, actor.username(), actor.password());
        Allure.addAttachment("Isolated alternative batch fixture", "marker=" + marker + ", storage="
                + storage.getId() + ", control=" + control.getId() + ", techMap=" + map.getId());
    }

    private StorageResponse location(StorageResponse value) { locations.add(value); return value; }
    public Long productId() { return map.getOutput().getFirst().getResource().getId(); }
    public String productName() { return map.getOutput().getFirst().getResource().getName().trim(); }
    public Set<Long> resourceIds() { return ownedResources.stream().map(ResourceResponse::getId).collect(Collectors.toSet()); }

    public TechnologicalMapAlternativeGroupResourceResponse choice(int groupIndex, boolean alternative) {
        return map.getGroups().get(groupIndex).getAlternativeResources().stream()
                .filter(item -> Boolean.TRUE.equals(item.getIsDefault()) != alternative).findFirst().orElseThrow();
    }

    public List<AlternativeInputRequest> selections(boolean first, boolean second) {
        List<AlternativeInputRequest> result = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            var selected = choice(i, i == 0 ? first : second);
            result.add(AlternativeInputRequest.builder().groupId(map.getGroups().get(i).getId())
                    .resourceId(selected.getResource().getId()).amount(selected.getAmount()).build());
        }
        return result;
    }

    public ManufacturingListRequest request(String batch, boolean first, boolean second) {
        var request = ProductionDataFactory.buildCreateRequest(map, 1, date, batch, selections(first, second));
        request.setShift(ShiftSnapshotRequest.builder().shiftId(shift.getId()).name(shift.getName())
                .workerQty(shift.getWorkerQty()).timeStart(shift.getTimeStart()).timeEnd(shift.getTimeEnd()).build());
        return request;
    }

    @Step("POST виготовлення на локацію {locationId}")
    public Response post(ManufacturingListRequest body, Long locationId) {
        Response response = api.execute(ApiEndpointDefinition.PRODUCTION_POST_CREATE, ACTOR, body, String.valueOf(locationId));
        if (response.statusCode() == 200) track(response.jsonPath().getList("", ManufacturingItemResponse.class), locationId);
        return response;
    }

    public void track(List<ManufacturingItemResponse> items, Long locationId) {
        for (var item : items) productionLocations.put(item.getId(), locationId);
    }

    @Step("GET: рецепт і дані збереженого виготовлення")
    public ManufacturingItemResponse assertSaved(Long id, String batch, boolean first, boolean second) {
        var saved = production.getById(ACTOR, id, storage.getId());
        assertThat(saved.getBatchNumber()).isEqualTo(batch);
        assertThat(saved.getDate()).isEqualTo(date);
        assertThat(saved.getTechnologicalMap().getId()).isEqualTo(map.getId());
        assertThat(saved.getAmount()).isEqualTo(1);
        var recipe = production.getBatchRecipe(ACTOR, storage.getId(), productId(), batch);
        assertThat(recipe.getTechMapId()).isEqualTo(map.getId());
        assertThat(recipe.getSelections()).hasSize(2);
        for (var expected : selections(first, second)) {
            assertThat(recipe.getSelections()).anySatisfy(actual -> {
                assertThat(actual.getGroupId()).isEqualTo(expected.getGroupId());
                assertThat(actual.getResourceId()).isEqualTo(expected.getResourceId());
            });
        }
        return saved;
    }

    public record Snapshot(ProductionStockAssertions.StockSnapshot stock, Map<String, Double> batches, long journal) { }

    @Step("Знімок залишків, усіх партій та журналу локації {locationId}")
    public Snapshot snapshot(Long locationId) {
        Map<String, Double> batches = new TreeMap<>();
        for (Long resourceId : resourceIds()) {
            ProductionStockAssertions.queryBatches(api, locationId, UserRole.ADMIN, resourceId, null, null)
                    .forEach(batch -> batches.put(resourceId + ":" + batch.getBatchUuid(), batch.getAmount()));
        }
        return new Snapshot(ProductionStockAssertions.capture(api, locationId, UserRole.ADMIN, resourceIds(), marker),
                batches, journalSize(locationId));
    }

    private long journalSize(Long locationId) {
        Response journal = api.executeWithQueryParams(ApiEndpointDefinition.PRODUCTION_GET_JOURNAL_PAGE,
                UserRole.ADMIN, ProductionJournalQuery.uiDefaults(locationId).toQueryParams());
        assertThat(journal.statusCode()).isEqualTo(200);
        return DatabaseIntegrityValidator.extractPageTotalElements(journal);
    }

    @Step("Точне списання вибраних ресурсів; інші замінники незмінні")
    public void assertDelta(Snapshot before, Snapshot after, boolean first, boolean second) {
        Map<Long, Double> delta = new LinkedHashMap<>();
        resourceIds().forEach(id -> delta.put(id, 0.0));
        map.getInput().forEach(input -> delta.merge(input.getResource().getId(), -input.getAmount(), Double::sum));
        selections(first, second).forEach(input -> delta.merge(input.getResourceId(), -input.getAmount(), Double::sum));
        delta.put(productId(), 1.0);
        ProductionStockAssertions.assertDelta(before.stock(), after.stock(), delta, productId());
        assertThat(after.journal()).isEqualTo(before.journal() + 1);
    }

    public void assertBatchAmount(String batch, double amount) {
        assertThat(ProductionBatchAssertions.findProducedBatch(api, storage.getId(), UserRole.ADMIN, productId(), batch))
                .hasValueSatisfying(value -> assertThat(value.getAmount()).isEqualTo(amount));
    }

    @Step("Cleanup: видалити всі створені записи та перевірити журнал повторним GET")
    public void cleanupProductions() {
        List<String> failures = new ArrayList<>();
        List<Long> ids = new ArrayList<>(productionLocations.keySet());
        Collections.reverse(ids);
        for (Long id : ids) {
            Long locationId = productionLocations.get(id);
            try {
                long before = journalSize(locationId);
                production.deleteAs(UserRole.ADMIN, id, locationId);
                productionLocations.remove(id);
                assertThat(journalSize(locationId)).isEqualTo(before - 1);
            } catch (Throwable error) { failures.add("production " + id + ": " + error.getMessage()); }
        }
        assertThat(failures).as("Production cleanup").isEmpty();
    }

    @Step("Cleanup: архівація тільки власних локацій, ресурсів та користувача")
    public void cleanup() {
        List<String> failures = new ArrayList<>();
        try { cleanupProductions(); } catch (Throwable error) { failures.add(error.toString()); }
        for (var receive : receiveLocations.entrySet()) {
            try { relocations.deleteRelocation(UserRole.ADMIN, receive.getKey(), receive.getValue()); }
            catch (Throwable error) { failures.add("receive " + receive.getKey() + ": " + error.getMessage()); }
        }
        if (map != null) {
            try { maps.deactivateTechMap(UserRole.ADMIN, map.getId(), storage.getId()); }
            catch (Throwable error) { failures.add("map: " + error.getMessage()); }
        }
        if (shift != null) {
            try { assertThat(shifts.deleteRaw(UserRole.ADMIN, shift.getId(), storage.getId()).statusCode()).isBetween(200, 299); }
            catch (Throwable error) { failures.add("shift: " + error.getMessage()); }
        }
        for (var location : new StorageResponse[]{storage, control}) {
            if (location == null) continue;
            try { removeOwnedStockRows(new com.erp.test_context.GlobalTestContext(), api, location.getId(), resourceIds()); }
            catch (Throwable error) { failures.add("stock rows " + location.getId() + ": " + error.getMessage()); }
        }
        try { users.deactivateTrackedUsers(); } catch (Throwable error) { failures.add("users: " + error.getMessage()); }
        api.restoreDefaultSessionForRole(ACTOR);
        List<StorageResponse> reverse = new ArrayList<>(locations);
        Collections.reverse(reverse);
        for (var location : reverse) {
            try {
                assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue();
                assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
            } catch (Throwable error) { failures.add("location " + location.getId() + ": " + error.getMessage()); }
        }
        for (var resource : ownedResources) {
            try { assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200, 299); }
            catch (Throwable error) { failures.add("resource " + resource.getId() + ": " + error.getMessage()); }
        }
        Allure.addAttachment("Alternative batch cleanup", failures.isEmpty() ? "PASS: locations verified inactive; production removal verified in journal GET" : failures.toString());
        assertThat(failures).as("Fixture cleanup").isEmpty();
    }

    /** Explicit removed=true also removes zero rows, which otherwise prevent resource archival. */
    @Step("Cleanup: прибрати лише власні складські рядки, включно з нульовими")
    public static void removeOwnedStockRows(TestContext context, ApiExecutor api, long storageId, Set<Long> ownedIds) {
        var inventory = new InventoryFixture(context, api);
        var items = inventory.listItems(storageId, UserRole.ADMIN, Map.of("showZeroStock", true, "size", 1000));
        assertThat(items).allSatisfy(item -> assertThat(item.getResource().getId()).isIn(ownedIds));
        if (items.isEmpty()) return;
        inventory.ensureClosed(storageId);
        inventory.openSession(storageId);
        try {
            var current = inventory.listItems(storageId, UserRole.ADMIN, Map.of("showZeroStock", true, "size", 1000));
            assertThat(current).allSatisfy(item -> assertThat(item.getResource().getId()).isIn(ownedIds));
            var removed = current.stream().map(item -> ResourceUsageRequest.builder()
                    .resourceId(item.getResource().getId()).amount(java.math.BigDecimal.ZERO)
                    .version(item.getVersion()).removed(true).build()).toList();
            inventory.conductInventory(storageId, UserRole.ADMIN, InventoryRequest.builder().resources(removed)
                    .knownResourceIds(current.stream().map(item -> item.getResource().getId()).toList()).build());
        } finally { inventory.closeSession(storageId); }
        assertThat(inventory.listItems(storageId, UserRole.ADMIN, Map.of("showZeroStock", true, "size", 1000))).isEmpty();
    }
}
