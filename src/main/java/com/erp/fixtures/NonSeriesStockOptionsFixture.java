package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/** All locations and resources belong to this run; existing stock is never used. */
public class NonSeriesStockOptionsFixture extends BaseFixture {
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final InventoryFixture inventory;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> materials = new ArrayList<>();
    private final List<Long> productions = new ArrayList<>();
    public final String marker = "nsp-stock-" + UUID.randomUUID().toString().substring(0, 8);
    public StorageResponse location;
    public StorageResponse control;
    public StorageResponse empty;
    public ResourceResponse positive;
    public ResourceResponse fractional;
    public ResourceResponse zero;
    public ResourceResponse elsewhere;
    public ResourceResponse catalogOnly;

    public NonSeriesStockOptionsFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
    }

    @Step("Підготувати власні локації й залишки 3 / 0.25 / 0 та контрольну локацію")
    public void prepare() {
        fetchSharedUnit(1);
        fetchSharedResourceCategory();
        var root = own(storages.createRootStorage(marker + "-root"));
        location = own(storages.createProductionStorage(root.getId(), marker + "-main"));
        control = own(storages.createProductionStorage(root.getId(), marker + "-control"));
        empty = own(storages.createProductionStorage(root.getId(), marker + "-empty"));
        positive = material("positive");
        fractional = material("fraction");
        zero = material("zero");
        elsewhere = material("elsewhere");
        catalogOnly = material("catalog");
        set(location.getId(), positive, 3);
        set(location.getId(), fractional, 0.25);
        set(location.getId(), zero, 2);
        set(location.getId(), zero, 0);
        set(control.getId(), zero, 7);
        set(control.getId(), elsewhere, 5);
        assertThat(snapshot(location.getId())).containsExactlyInAnyOrderEntriesOf(Map.of(
                positive.getId(), 3.0, fractional.getId(), 0.25, zero.getId(), 0.0));
        assertThat(snapshot(empty.getId())).isEmpty();
    }

    private StorageResponse own(StorageResponse value) { locations.add(value); return value; }
    private ResourceResponse material(String suffix) {
        var value = resources.createUniqueResource(marker + "-" + suffix);
        materials.add(value);
        return value;
    }

    @Step("Змінити власний залишок ресурсу {resource.name} на {amount} і перевірити GET")
    public void set(long storage, ResourceResponse resource, double amount) {
        inventory.resetResourceStock(storage, resource.getId(), amount, UserRole.ADMIN);
        assertThat(snapshot(storage)).containsEntry(resource.getId(), amount);
    }

    @Step("Прочитати точні залишки власної локації {storage}")
    public Map<Long, Double> snapshot(long storage) {
        var result = new LinkedHashMap<Long, Double>();
        inventory.listItems(storage, UserRole.ADMIN).forEach(row ->
                result.put(row.getResource().getId(), row.getAmount()));
        return result;
    }

    @Step("Створити власний виріб із повною витратою 3 одиниць сировини")
    public long consumePositiveStock() {
        var request = com.erp.data.factories.non_series_production.NonSeriesProductionDataFactory
                .buildCreateRequest(location.getId(), com.erp.enums.NonSeriesProductionStatus.IN_PROGRESS,
                        marker + "-product", 1, List.of(
                                com.erp.data.factories.non_series_production.NonSeriesProductionDataFactory
                                        .usage(positive.getId(), 3)));
        var response = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_POST_CREATE,
                UserRole.ADMIN, request);
        validateSuccess(response, "Create owned production");
        long id = response.jsonPath().getLong("id");
        productions.add(id);
        assertThat(snapshot(location.getId())).containsEntry(positive.getId(), 0.0);
        return id;
    }

    @Step("Створити виріб із двома ресурсами: витрачено 3 та {fractionalUsage}")
    public long consumeMixedStock(double fractionalUsage) {
        var request = com.erp.data.factories.non_series_production.NonSeriesProductionDataFactory
                .buildCreateRequest(location.getId(), com.erp.enums.NonSeriesProductionStatus.IN_PROGRESS,
                        marker + "-mixed", 1, List.of(
                                com.erp.data.factories.non_series_production.NonSeriesProductionDataFactory
                                        .usage(positive.getId(), 3),
                                com.erp.data.factories.non_series_production.NonSeriesProductionDataFactory
                                        .usage(fractional.getId(), fractionalUsage)));
        var response = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_POST_CREATE,
                UserRole.ADMIN, request);
        validateSuccess(response, "Create owned mixed-resource production");
        long id = response.jsonPath().getLong("id");
        productions.add(id);
        assertUsage(id, Map.of(positive.getId(), 3.0, fractional.getId(), fractionalUsage));
        assertThat(snapshot(location.getId())).containsEntry(positive.getId(), 0.0)
                .containsEntry(fractional.getId(), 0.25 - fractionalUsage);
        return id;
    }

    @Step("GET виробу {id}: перевірити точний збережений склад сировини {expected}")
    public com.erp.models.response.NonSeriesProductionResponse assertUsage(long id, Map<Long, Double> expected) {
        var saved = new NonSeriesProductionFixture(testContext, apiExecutor)
                .getById(UserRole.ADMIN, id, location.getId());
        assertThat(saved.getAmount()).isEqualByComparingTo("1");
        assertThat(saved.getResourceUsageList()).hasSize(expected.size());
        assertThat(saved.getResourceUsageList()).extracting(row -> row.getResource().getId())
                .containsExactlyInAnyOrderElementsOf(expected.keySet());
        for (var row : saved.getResourceUsageList()) {
            assertThat(row.getAmount()).isEqualByComparingTo(
                    java.math.BigDecimal.valueOf(expected.get(row.getResource().getId())));
        }
        return saved;
    }

    @Step("Видалити лише власні несерійні виробництва")
    public void deleteProductions() {
        for (long id : List.copyOf(productions)) {
            validateSuccess(apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_DELETE,
                    UserRole.ADMIN, null, id, location.getId()), "Delete owned production");
            productions.remove(id);
        }
    }

    @Step("Прочитати джерело варіантів форми /storage-item для {storage}")
    public Map<Long, Double> formSource(long storage) {
        var response = apiExecutor.execute(ApiEndpointDefinition.LOW_VALUE_STORAGE_ITEMS,
                UserRole.ADMIN, (Object) null, storage);
        validateSuccess(response, "Read form stock source");
        var result = new LinkedHashMap<Long, Double>();
        for (var row : response.jsonPath().getList("", com.erp.models.response.StorageItemResponse.class)) {
            assertThat(result.put(row.getResource().getId(), row.getAmount())).as("Unique resource ID").isNull();
        }
        return result;
    }

    @Step("Прибрати власні складські рядки, архівувати ресурси й локації, перевірити GET")
    public void cleanup() {
        var softly = new SoftAssertions();
        softly.check(this::deleteProductions);
        for (var storage : locations.reversed()) {
            softly.check(() -> {
                inventory.clearStock(storage.getId());
                for (var resource : materials) {
                    inventory.removeResourceFromStorage(storage.getId(), resource.getId(), UserRole.ADMIN);
                }
                assertThat(snapshot(storage.getId())).isEmpty();
                storages.archiveOwnedEmptyStorage(storage, locations);
            });
        }
        for (var resource : materials) {
            softly.check(() -> {
                var response = resources.deactivate(UserRole.ADMIN, resource.getId());
                assertThat(response.statusCode()).as("Archive resource: %s", response.asString()).isIn(200, 204);
                assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
            });
        }
        softly.assertAll();
    }
}
