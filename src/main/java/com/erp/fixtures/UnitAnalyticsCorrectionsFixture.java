package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.request.StorageRequest;
import com.erp.models.request.InventoryRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseHelper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Own locations and movements, with explicit publication in the disposable worker database. */
public class UnitAnalyticsCorrectionsFixture extends BaseFixture {
    private static final ObjectMapper JSON = new ObjectMapper();
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final RelocationFixture relocations;
    private final List<StorageResponse> battalions = new ArrayList<>();
    private final List<long[]> movements = new ArrayList<>();
    private String marker = "ua-" + UUID.randomUUID().toString().substring(0, 8);
    private Long resourceId;
    private Long categoryId;
    private Long cukSource;
    private Long foreignSource;
    private Long scopeOwnerId;
    private Long scopeOutsiderId;
    private JsonNode historicalSnapshot;
    private JsonNode historicalState;

    public UnitAnalyticsCorrectionsFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        relocations = new RelocationFixture(context, executor);
    }

    @Step("Arrange: власні батальйони 10, 2, 1 з однаковим префіксом")
    public void prepareBattalions() {
        if (!battalions.isEmpty()) return;
        for (int number : List.of(10, 2, 1)) {
            battalions.add(storages.createStorage(location(marker + "-" + number + " бат", null)
                    .milUnitType(MilUnitType.BATALION).milUnitNumber(number).build()));
        }
        Allure.addAttachment("Own battalions", battalions.toString());
    }

    private StorageRequest.StorageRequestBuilder location(String name, Long parentId) {
        return StorageRequest.builder().name(StorageDataFactory.uniqueName(name))
                .kind(StorageKind.LOCATION).features(Set.of(LocationFeature.RELOCATIONS))
                .parentId(parentId).relation(StorageRelation.INTERNAL)
                .accessMode(StorageAccessMode.FULL_ACCESS);
    }

    public List<StorageResponse> orderedBattalions() {
        return battalions.stream().sorted(Comparator.comparing(StorageResponse::getMilUnitNumber)).toList();
    }

    public List<String> orderedNames() {
        return orderedBattalions().stream().map(StorageResponse::getName).toList();
    }

    public boolean isHistoricalReplay() { return historicalSnapshot != null; }

    public BigDecimal expectedRemainder() {
        return isHistoricalReplay() ? historicalSnapshot.required("expectedRemainder").decimalValue() : new BigDecimal("12");
    }

    @Step("Replay: перевірити попередній власний snapshot без створення чи зміни даних")
    public void prepareHistoricalSnapshot(Path snapshot) {
        try { historicalSnapshot = JSON.readTree(snapshot.toFile()); }
        catch (Exception error) { throw new AssertionError("Cannot load historical snapshot", error); }
        marker = historicalSnapshot.required("marker").asText();
        assertThat(marker).matches("ua-[0-9a-f]{8}");
        resourceId = historicalSnapshot.required("resourceId").asLong();
        categoryId = historicalSnapshot.required("categoryId").asLong();
        cukSource = historicalSnapshot.required("cukSourceId").asLong();
        foreignSource = historicalSnapshot.required("foreignSourceId").asLong();
        assertThat(expectedRemainder()).as("Replay після початкового cleanup").isZero();
        for (JsonNode id : historicalSnapshot.required("battalionIds")) {
            var unit = storages.getById(UserRole.ADMIN, id.asLong());
            assertThat(unit.getName()).startsWith(marker + "-");
            assertThat(unit.getMilUnitType()).isEqualTo("BATALION");
            battalions.add(unit);
        }
        assertThat(orderedBattalions().stream().map(StorageResponse::getMilUnitNumber).toList()).containsExactly(1, 2, 10);
        historicalState = historicalState();
        Allure.addAttachment("Validated historical source controls", "application/json", historicalState.toPrettyString(), ".json");
    }

    private JsonNode historicalState() {
        var inventory = new InventoryFixture(testContext, apiExecutor);
        List<Long> ids = new ArrayList<>(battalions.stream().map(StorageResponse::getId).toList());
        ids.add(cukSource); ids.add(foreignSource);
        List<Object> state = new ArrayList<>();
        for (long id : ids) {
            var unit = storages.getById(UserRole.ADMIN, id);
            assertThat(unit.getName()).startsWith(marker + "-");
            assertThat(unit.getActive()).as("Власна локація залишається архівованою").isFalse();
            assertThat(inventory.listItems(id, UserRole.ADMIN, Map.of("showZeroStock", true))).isEmpty();
            state.add(unit);
        }
        var resource = resources.getById(UserRole.ADMIN, resourceId);
        assertThat(resource.getName()).startsWith(marker + "_");
        assertThat(resource.getActive()).isFalse();
        assertThat(resource.getCategory().getId()).isEqualTo(categoryId);
        state.add(resource);
        var config = json(apiExecutor.execute(ApiEndpointDefinition.APP_CONFIG_GET_ALL, UserRole.ADMIN));
        var source = storages.getById(UserRole.ADMIN, cukSource);
        assertThat(configValues(config, "cukrarnia_storage", null)).contains(source.getParent().getId());
        assertThat(storages.getById(UserRole.ADMIN, foreignSource).getParent()).isNull();
        var history = json(apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, UserRole.ADMIN,
                Map.of("receiverIds", orderedBattalions().getFirst().getId(), "productIds", resourceId,
                        "states", List.of("FINISHED"), "page", 0, "size", 100))).required("content");
        assertThat(history.size()).as("Рівно два незмінних контрольних отримання").isEqualTo(2);
        for (JsonNode expected : historicalSnapshot.required("relocations")) {
            var actual = rowFor(history, "id", expected.required("id").asLong());
            assertThat(actual.required("state").asText()).isEqualTo("FINISHED");
            assertThat(actual.required("sender").required("id").asLong()).isEqualTo(expected.required("senderId").asLong());
            assertThat(actual.required("recipient").required("id").asLong()).isEqualTo(orderedBattalions().getFirst().getId());
            assertThat(actual.required("items").size()).isEqualTo(1);
            var item = actual.required("items").get(0);
            assertThat(item.required("resource").required("id").asLong()).isEqualTo(resourceId);
            assertThat(item.required("amount").decimalValue()).isEqualByComparingTo(expected.required("amount").decimalValue());
        }
        state.add(history);
        return JSON.valueToTree(state);
    }

    @Step("Arrange: 7 од. від Цукрарні та 5 од. від стороннього джерела")
    public void prepareMovements() {
        prepareBattalions();
        prepareCukrarniaSourceAndResource();
        foreignSource = storages.createStorage(location(marker + "-foreign", null).build()).getId();
        long recipientId = orderedBattalions().getFirst().getId();
        seedAndSend(cukSource, recipientId, 7);
        seedAndSend(foreignSource, recipientId, 5);
        assertThat(relocations.getResourceStock(recipientId, resourceId, UserRole.ADMIN))
                .as("Фізично отримано обидва переміщення").isEqualTo(12);
        assertThat(relocations.getResourceStock(cukSource, resourceId, UserRole.ADMIN)).isZero();
        assertThat(relocations.getResourceStock(foreignSource, resourceId, UserRole.ADMIN)).isZero();
        Allure.addAttachment("Own source-filter data", "resource=" + resourceId + "; cuk=" + cukSource
                + "; foreign=" + foreignSource + "; movements="
                + movements.stream().map(Arrays::toString).toList());
        refreshWorkerAnalytics();
    }

    @Step("Підготувати обороти одного ресурсу у власному та сторонньому батальйонах")
    public StorageResponse prepareScopeControls(long ownerBattalionId) {
        scopeOwnerId = ownerBattalionId;
        StorageResponse outsider = storages.createStorage(location(marker + "-outside", null)
                .milUnitType(MilUnitType.BATALION).build());
        scopeOutsiderId = outsider.getId();
        prepareCukrarniaSourceAndResource();
        seedAndSend(cukSource, ownerBattalionId, 7);
        seedAndSend(cukSource, outsider.getId(), 5);
        assertThat(relocations.getResourceStock(ownerBattalionId, resourceId, UserRole.ADMIN)).isEqualTo(7);
        assertThat(relocations.getResourceStock(outsider.getId(), resourceId, UserRole.ADMIN)).isEqualTo(5);
        Allure.addAttachment("Scope controls", "owner=" + ownerBattalionId + "; outsider=" + outsider.getId()
                + "; resource=" + resourceId + "; movements="
                + movements.stream().map(Arrays::toString).toList());
        refreshWorkerAnalytics();
        return outsider;
    }

    @Step("Опублікувати підготовлені обороти в БД ізольованого воркера")
    private void refreshWorkerAnalytics() {
        if (!ConfigProvider.isIsolatedLocalWorker()) return;

        DatabaseHelper database = new DatabaseHelper();
        try (var statement = database.getValidatedConnection().createStatement()) {
            statement.setQueryTimeout(60);
            statement.execute("REFRESH MATERIALIZED VIEW analytics.vw_relocation_by_batalions");
        } catch (SQLException failure) {
            throw new IllegalStateException("Cannot refresh unit relocation analytics on the isolated worker", failure);
        } finally {
            database.closeConnection();
        }
    }

    private void prepareCukrarniaSourceAndResource() {
        JsonNode config = json(apiExecutor.execute(ApiEndpointDefinition.APP_CONFIG_GET_ALL, UserRole.ADMIN));
        List<Long> cukRoots = configValues(config, "cukrarnia_storage", null);
        assertThat(cukRoots).as("Налаштовано корінь Цукрарні; конфігурацію тест не змінює").isNotEmpty();
        categoryId = configValues(config, "unit_analytics_categories", "resource").stream()
                .findFirst().orElseThrow(() -> new AssertionError("No resource categories for unit analytics"));
        cukSource = storages.createStorage(location(marker + "-cuk", cukRoots.getFirst()).build()).getId();
        JsonNode units = json(apiExecutor.execute(ApiEndpointDefinition.MEASUREMENT_UNIT_GET_ALL, UserRole.ADMIN));
        long unitId = units.get(0).path("id").asLong();
        resourceId = resources.createUniqueResource(marker, unitId, categoryId).getId();
    }

    private void seedAndSend(long sourceId, long recipientId, int amount) {
        new InventoryFixture(testContext, apiExecutor).resetResourceStock(sourceId, resourceId, amount, UserRole.ADMIN);
        var sent = relocations.createSend(UserRole.ADMIN, sourceId, recipientId, resourceId, amount);
        movements.add(new long[]{sent.getId(), sourceId});
        var finished = sent.getState() == RelocationState.FINISHED ? sent
                : relocations.resolve(UserRole.ADMIN, sent.getId(), recipientId, RelocationState.FINISHED);
        assertThat(finished.getState()).isEqualTo(RelocationState.FINISHED);
    }

    public Map<String, Object> filters() {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("storageIds", orderedBattalions().stream().map(StorageResponse::getId).toList());
        query.put("resourceCategoryIds", List.of(categoryId));
        query.put("startDate", isHistoricalReplay() ? historicalSnapshot.required("startDate").asText()
                : LocalDate.now(ZoneId.of("Europe/Kyiv")).minusDays(1).toString());
        query.put("endDate", isHistoricalReplay() ? historicalSnapshot.required("endDate").asText()
                : LocalDate.now(ZoneId.of("Europe/Kyiv")).plusDays(1).toString());
        return query;
    }

    @Step("Read unit analytics {endpoint}")
    public JsonNode analytics(ApiEndpointDefinition endpoint) {
        JsonNode body = readAnalytics(endpoint, filters());
        Allure.addAttachment(endpoint.name(), "application/json", body.toPrettyString(), ".json");
        return body;
    }

    private JsonNode readAnalytics(ApiEndpointDefinition endpoint, Map<String, Object> query) {
        if (endpoint == ApiEndpointDefinition.UNIT_ANALYTICS_BY_RESOURCE_GET) {
            query.put("resourceCategoryId", query.remove("resourceCategoryIds"));
            query.put("fromDate", query.remove("startDate"));
            query.put("toDate", query.remove("endDate"));
            query.put("resourceName", marker);
            query.put("size", 100);
        }
        return json(apiExecutor.executeWithQueryParams(endpoint, UserRole.ADMIN, query));
    }

    public Set<Long> publishedScopeControls() {
        JsonNode rows = readAnalytics(ApiEndpointDefinition.UNIT_ANALYTICS_GET, scopeFilters()).required("units");
        Set<Long> published = new LinkedHashSet<>();
        for (JsonNode row : rows) {
            if (row.required("receivedAmount").decimalValue().signum() > 0) {
                published.add(row.required("storageId").asLong());
            }
        }
        return published;
    }

    @Step("ADMIN бачить обидва контрольні батальйони в {endpoint}")
    public void assertScopeControlsInView(ApiEndpointDefinition endpoint) {
        JsonNode body = readAnalytics(endpoint, scopeFilters());
        Allure.addAttachment("Control rows for " + endpoint.name(), "application/json", body.toPrettyString(), ".json");
        Set<Long> visible = new LinkedHashSet<>();
        if (endpoint == ApiEndpointDefinition.UNIT_ANALYTICS_BY_MONTH_GET) {
            for (JsonNode month : body) {
                for (JsonNode unit : month.required("units")) {
                    if (unit.required("totalIncome").decimalValue().signum() > 0) {
                        visible.add(unit.required("unit").required("id").asLong());
                    }
                }
            }
        } else if (endpoint == ApiEndpointDefinition.UNIT_ANALYTICS_BY_RESOURCE_GET) {
            for (JsonNode unit : body.required("content")) {
                if (unit.required("resourceId").asLong() == resourceId
                        && unit.required("totalIngress").decimalValue().signum() > 0) {
                    visible.add(unit.required("batalionId").asLong());
                }
            }
        } else {
            throw new IllegalArgumentException("Unsupported scope view: " + endpoint);
        }
        assertThat(visible).containsExactlyInAnyOrder(scopeOwnerId, scopeOutsiderId);
    }

    private Map<String, Object> scopeFilters() {
        Map<String, Object> query = filters();
        query.put("storageIds", List.of(scopeOwnerId, scopeOutsiderId));
        return query;
    }

    public BigDecimal periodReceived() {
        return rowFor(analytics(ApiEndpointDefinition.UNIT_ANALYTICS_GET).path("units"),
                "storageId", orderedBattalions().getFirst().getId()).path("receivedAmount").decimalValue();
    }

    public static JsonNode rowFor(JsonNode rows, String key, long id) {
        for (JsonNode row : rows) if (row.path(key).asLong() == id) return row;
        throw new AssertionError("No row for " + key + "=" + id + ": " + rows);
    }

    private static List<Long> configValues(JsonNode config, String name, String group) {
        List<Long> result = new ArrayList<>();
        for (JsonNode entry : config) if (name.equals(entry.path("name").asText())) {
            for (JsonNode value : entry.path("value")) {
                if (group == null || group.equals(value.path("name").asText())) {
                    for (JsonNode id : value.path("values")) result.add(Long.parseLong(id.asText()));
                }
            }
        }
        return result;
    }

    private static JsonNode json(Response response) {
        assertThat(response.statusCode()).as("API status").isEqualTo(200);
        try { return JSON.readTree(response.asString()); }
        catch (Exception error) { throw new AssertionError("Invalid analytics JSON", error); }
    }

    @Step("Cleanup: обнулити власні залишки, архівувати локації й ресурс; зберегти незмінну історію")
    public void cleanup() {
        if (isHistoricalReplay()) {
            if (historicalState != null) {
                assertThat(historicalState()).as("Read-only replay не змінив контрольні дані").isEqualTo(historicalState);
                Allure.addAttachment("Historical replay cleanup", "No new data or mutations; archived state, empty stock and both movements are unchanged.");
            }
            return;
        }
        if (ConfigProvider.isIsolatedLocalWorker()) return;
        // FINISHED internal relocations remain in the immutable history.
        // Zero stock rows also block resource deactivation: remove versioned rows explicitly.
        InventoryFixture inventory = new InventoryFixture(testContext, apiExecutor);
        List<Long> ownLocations = new ArrayList<>(battalions.stream().map(StorageResponse::getId).toList());
        if (scopeOwnerId != null) ownLocations.add(scopeOwnerId);
        if (scopeOutsiderId != null) ownLocations.add(scopeOutsiderId);
        if (cukSource != null) ownLocations.add(cukSource);
        if (foreignSource != null) ownLocations.add(foreignSource);
        for (Long own : ownLocations) {
            var stock = inventory.listItems(own, UserRole.ADMIN, Map.of("size", 1000, "page", 0, "showZeroStock", true));
            if (stock.isEmpty()) continue;
            assertThat(resourceId).as("Only the fixture's resource may be removed").isNotNull();
            assertThat(stock).allSatisfy(item -> assertThat(item.getResource().getId()).isEqualTo(resourceId));
            inventory.ensureClosed(own);
            inventory.openSession(own);
            try {
                inventory.conductInventory(own, UserRole.ADMIN, InventoryRequest.builder()
                        .resources(stock.stream().map(item -> ResourceUsageRequest.builder()
                                .resourceId(item.getResource().getId()).amount(BigDecimal.ZERO)
                                .version(item.getVersion()).removed(true).build()).toList())
                        .knownResourceIds(stock.stream().map(item -> item.getResource().getId()).toList())
                        .comment(marker + " cleanup").build());
            } finally { inventory.closeSession(own); }
            assertThat(inventory.listItems(own, UserRole.ADMIN, Map.of("showZeroStock", true))).isEmpty();
        }
        TestArtifactCleanup.cleanupRegionsAndStorages(new StorageRegionFixture(testContext, apiExecutor), storages);
        for (StorageResponse own : battalions) {
            assertThat(storages.getById(UserRole.ADMIN, own.getId()).getActive()).as("Archived own battalion").isFalse();
        }
        for (Long own : Arrays.asList(cukSource, foreignSource, scopeOutsiderId)) if (own != null) {
            assertThat(storages.getById(UserRole.ADMIN, own).getActive()).as("Archived own control location").isFalse();
        }
        if (resourceId != null) {
            assertThat(resources.deactivate(UserRole.ADMIN, resourceId).statusCode()).isBetween(200, 299);
            assertThat(resources.getById(UserRole.ADMIN, resourceId).getActive()).as("Archived own resource").isFalse();
        }
        Allure.addAttachment("Cleanup result", "Own locations archived and stock cleared; own resource archived. "
                + "Retained immutable movements: " + movements.stream().map(Arrays::toString).toList());
    }
}
