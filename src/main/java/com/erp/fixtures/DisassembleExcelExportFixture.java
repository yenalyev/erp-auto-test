package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.request.StorageRequest;
import com.erp.models.request.UpdateNotesRequest;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.ProductionStockAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** All locations, including the parent and stock source, belong to this execution. */
public class DisassembleExcelExportFixture extends BaseFixture {
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final DisassembleFixture disassemble;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> ownedResources = new ArrayList<>();
    private final Map<Long, Long> records = new LinkedHashMap<>();
    private final Map<Long, Long> maps = new LinkedHashMap<>();
    public final String marker = "dis-xlsx-" + UUID.randomUUID().toString().substring(0, 8);
    public Long storageId, otherStorageId;
    public ResourceResponse input, output, unrelatedInput;
    public DisassembleItemResponse first, second, elsewhere, unrelated;

    public DisassembleExcelExportFixture(TestContext context, ApiExecutor api) {
        super(context, api);
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        disassemble = new DisassembleFixture(context, api);
    }

    @Step("Підготувати ізольовані записи Розбору для Excel")
    public void prepare() {
        fetchSharedUnit(1);
        fetchSharedResourceCategory();
        var parent = track(storages.createRootStorage("dis-xlsx-parent-"));
        var source = track(storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName("dis-xlsx-source-"))
                .kind(StorageKind.LOCATION).relation(StorageRelation.EXTERNAL)
                .features(Set.of(LocationFeature.RELOCATIONS)).accessMode(StorageAccessMode.FULL_ACCESS).build()));
        var primary = track(storages.createProductionStorage(parent.getId(), "dis-xlsx-main-"));
        var other = track(storages.createProductionStorage(parent.getId(), "dis-xlsx-other-"));
        storageId = primary.getId();
        otherStorageId = other.getId();
        input = resource(marker + "-input-");
        output = resource(marker + "-output-");
        unrelatedInput = resource(marker + "-control-");
        for (Long location : List.of(storageId, otherStorageId)) {
            RelocationStockSeeder.receiveFromSupplier(apiExecutor, UserRole.ADMIN,
                    source.getId(), location, Map.of(input.getId(), 100.0));
            var map = disassemble.createDisassembleTechMapAs(UserRole.ADMIN, location, List.of(input, output));
            maps.put(map.getId(), location);
            if (location.equals(storageId)) {
                first = create(location, map, 2.5, marker + "-A");
                second = create(location, map, 4.0, marker + "-B");
            } else elsewhere = create(location, map, 7.0, marker + "-OTHER");
        }
        RelocationStockSeeder.receiveFromSupplier(apiExecutor, UserRole.ADMIN,
                source.getId(), storageId, Map.of(unrelatedInput.getId(), 100.0));
        var controlMap = disassemble.createDisassembleTechMapAs(UserRole.ADMIN, storageId,
                List.of(unrelatedInput, output));
        maps.put(controlMap.getId(), storageId);
        unrelated = create(storageId, controlMap, 9.0, marker + "-CONTROL");
        String notes = "Розбір для Excel — " + marker + "\nДруга лінія, 2.5 од.";
        var response = apiExecutor.execute(ApiEndpointDefinition.DISASSEMBLE_PATCH_NOTES,
                UserRole.ADMIN, new UpdateNotesRequest(notes), first.getId(), storageId);
        assertThat(response.statusCode()).as("Set owned record notes").isEqualTo(200);
        first = disassemble.getById(UserRole.ADMIN, first.getId(), storageId);
        assertThat(first.getNotes()).as("Persisted multiline notes").isEqualTo(notes);
    }

    private StorageResponse track(StorageResponse storage) { locations.add(storage); return storage; }
    private ResourceResponse resource(String prefix) {
        var resource = resources.createUniqueResource(prefix);
        ownedResources.add(resource);
        return resource;
    }

    private DisassembleItemResponse create(Long location, TechnologicalMapResponse map, double amount, String batch) {
        var response = disassemble.createAs(UserRole.ADMIN, location, map, amount, amount, batch);
        var items = response.jsonPath().getList("", DisassembleItemResponse.class);
        for (var item : items) records.put(item.getId(), location);
        assertThat(items).hasSize(1);
        return disassemble.getById(UserRole.ADMIN, items.getFirst().getId(), location);
    }

    @Step("Знімок записів та залишків обох тестових локацій")
    public List<Object> snapshot() {
        List<Object> result = new ArrayList<>();
        records.forEach((id, location) -> result.add(disassemble.getById(UserRole.ADMIN, id, location)));
        for (Long location : List.of(storageId, otherStorageId)) result.add(ProductionStockAssertions.capture(
                apiExecutor, location, UserRole.ADMIN,
                Set.of(input.getId(), output.getId(), unrelatedInput.getId()), "Excel read-only"));
        return result;
    }

    @Step("Прибрати записи/техкарти та підтвердити архівацію всіх тестових локацій GET")
    public void cleanup() {
        List<String> failures = new ArrayList<>();
        records.forEach((id, location) -> cleanupStep(() -> {
            var response = disassemble.deleteRaw(UserRole.ADMIN, id, location);
            assertThat(response.statusCode()).as("Delete owned disassemble %s", id).isIn(200, 204);
        }, failures));
        maps.forEach((id, location) -> cleanupStep(() -> {
            var response = new TechnologicalMapFixture(testContext, apiExecutor)
                    .deactivateTechMap(UserRole.ADMIN, id, location);
            assertThat(response.statusCode()).as("Deactivate own tech map %s", id).isBetween(200, 299);
        }, failures));
        cleanupStep(() -> storages.deactivateTrackedStorages(UserRole.ADMIN), failures);
        for (var location : locations) cleanupStep(() -> {
            assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive())
                    .as("Archived location %s", location.getId()).isFalse();
            Allure.addAttachment("Archived test location", location.getId().toString());
        }, failures);
        for (var resource : ownedResources) cleanupStep(() -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode())
                    .as("Deactivate owned resource %s", resource.getId()).isBetween(200, 299);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive())
                    .as("Archived resource %s", resource.getId()).isFalse();
        }, failures);
        assertThat(failures).as("Excel fixture cleanup").isEmpty();
    }

    private void cleanupStep(Runnable step, List<String> failures) {
        try { step.run(); } catch (RuntimeException | AssertionError failure) { failures.add(failure.toString()); }
    }
}
