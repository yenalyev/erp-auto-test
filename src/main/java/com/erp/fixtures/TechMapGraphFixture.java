package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.StorageTechnologicalMapMode;
import com.erp.enums.UserRole;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.config.ConfigProvider;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Owns every location and graph resource; never uses configured business location IDs. */
public class TechMapGraphFixture {
    public final String marker = "tm-graph-" + UUID.randomUUID().toString().substring(0, 8);
    public final TechnologicalMapFixture maps;
    public final AccessFixture access;
    public final UserFixture users;
    public StorageResponse parent, location, control;
    public ResourceResponse raw, bottomProduct, middleProduct, product, otherRaw, otherProduct, altProduct, alternative;
    public TechnologicalMapResponse root, middle, bottom, sibling, grouped, palette;
    public ResourceResponse paletteProduct;
    private final ApiExecutor api;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final Map<TechnologicalMapResponse, Long> ownedMaps = new LinkedHashMap<>();
    private final List<Long> ownedResources = new ArrayList<>();
    private final List<String> actors = new ArrayList<>();

    public TechMapGraphFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        maps = new TechnologicalMapFixture(context, api);
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        access = new AccessFixture(context, api);
        users = new UserFixture(context, api);
    }

    @Step("Arrange: власні локації та A → B → C → сировина, незалежна й групова карти")
    public void prepare() {
        parent = storages.createRootStorage(marker + "-parent-");
        location = storages.createProductionStorage(parent.getId(), marker + "-main-");
        control = storages.createProductionStorage(parent.getId(), marker + "-control-");
        maps.setMode(location.getId(), StorageTechnologicalMapMode.EDIT_ALLOWED);
        maps.setMode(control.getId(), StorageTechnologicalMapMode.EDIT_ALLOWED);
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        raw = resource("raw"); bottomProduct = resource("C"); middleProduct = resource("B"); product = resource("A");
        otherRaw = resource("other-raw"); otherProduct = resource("other-product");
        altProduct = resource("group-product"); alternative = resource("non-default");
        bottom = create("C", control.getId(), raw, bottomProduct, List.of());
        middle = create("B", location.getId(), bottomProduct, middleProduct, List.of());
        root = create("A", location.getId(), middleProduct, product, List.of());
        sibling = create("sibling", location.getId(), otherRaw, otherProduct, List.of());
        var group = TechnologicalMapAlternativeGroupRequest.builder().name(marker + "-group")
                .alternativeResources(List.of(
                        TechnologicalMapAlternativeGroupResourceRequest.builder().resourceId(middleProduct.getId())
                                .amount(1.0).isDefault(true).build(),
                        TechnologicalMapAlternativeGroupResourceRequest.builder().resourceId(alternative.getId())
                                .amount(1.0).isDefault(false).build())).build();
        grouped = create("grouped", location.getId(), raw, altProduct, List.of(group));
    }

    private ResourceResponse resource(String suffix) {
        var resource = resources.createUniqueResource(marker + "-" + suffix);
        ownedResources.add(resource.getId());
        return resource;
    }

    @Step("Підготувати окрему карту з двома незалежними альтернативними групами для легенди")
    public void preparePalette() {
        paletteProduct = resource("palette-product");
        palette = create("palette", location.getId(), raw, paletteProduct, List.of(
                paletteGroup("first", middleProduct, alternative),
                paletteGroup("second", otherProduct, otherRaw)));
    }

    private TechnologicalMapAlternativeGroupRequest paletteGroup(String suffix, ResourceResponse primary,
                                                                  ResourceResponse secondary) {
        return TechnologicalMapAlternativeGroupRequest.builder().name(marker + "-" + suffix)
                .alternativeResources(List.of(
                        TechnologicalMapAlternativeGroupResourceRequest.builder().resourceId(primary.getId())
                                .amount(1.0).isDefault(true).build(),
                        TechnologicalMapAlternativeGroupResourceRequest.builder().resourceId(secondary.getId())
                                .amount(1.0).isDefault(false).build())).build();
    }

    private TechnologicalMapResponse create(String name, long storageId, ResourceResponse input,
                                           ResourceResponse output, List<TechnologicalMapAlternativeGroupRequest> groups) {
        return create(name, storageId, input, List.of(new ResourceUsageRequest(output.getId(), 1.0)), groups);
    }

    private TechnologicalMapResponse create(String name, long storageId, ResourceResponse input,
                                            List<ResourceUsageRequest> outputs,
                                            List<TechnologicalMapAlternativeGroupRequest> groups) {
        var map = maps.createTechMapWithRequest(UserRole.ADMIN, TechnologicalMapRequest.builder()
                .name(marker + "-" + name).type("PRODUCTION").storageIds(Set.of(storageId))
                .input(List.of(new ResourceUsageRequest(input.getId(), 2.0)))
                .output(outputs).groups(groups).build());
        ownedMaps.put(map, storageId);
        return map;
    }

    @Step("Створити техкарту з {count} різними виходами, спільним входом і групою альтернатив")
    public TechnologicalMapResponse createMultiOutputGraph(int count) {
        List<ResourceUsageRequest> outputs = new ArrayList<>();
        for (int index = 1; index <= count; index++) {
            var output = resource("out-" + count + "-" + index);
            outputs.add(new ResourceUsageRequest(output.getId(), index + 1.0));
        }
        var group = paletteGroup("multi-" + count, middleProduct, alternative);
        return create("multi-" + count, location.getId(), raw, outputs, List.of(group));
    }

    public void trackActor(UserFixture.BusinessActor actor) { actors.add(actor.userId()); }

    @Step("GET chain техкарти {mapId} як {role}")
    public Response chainRaw(UserRole role, long mapId) {
        return api.execute(ApiEndpointDefinition.TECH_MAP_CHAIN, role, null, mapId);
    }

    public TechnologicalMapChainResponse chain(UserRole role, long mapId) {
        var response = chainRaw(role, mapId);
        assertThat(response.statusCode()).as("chain HTTP; body=%s", response.asString()).isEqualTo(200);
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.TECH_MAP_CHAIN);
        var result = response.as(TechnologicalMapChainResponse.class);
        assertThat(result.getForTechMapId()).isEqualTo(mapId);
        return result;
    }

    @Step("Повторний GET: перегляд не змінив жодної карти, норм або версій")
    public void assertUnchanged() {
        ownedMaps.forEach((map, storageId) -> {
            assertThat(maps.getById(UserRole.ADMIN, map.getId(), storageId))
                    .usingRecursiveComparison().isEqualTo(map);
            assertThat(maps.getVersionsByGroupId(UserRole.ADMIN, map.getGroupId(), storageId))
                    .extracting(TechnologicalMapResponse::getId).containsExactly(map.getId());
        });
    }

    @Step("Cleanup: архівувати власні карти, ресурси, локації та користувачів; перевірити GET")
    public void cleanup() {
        if (ConfigProvider.isIsolatedLocalWorker()) {
            api.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR);
            return;
        }
        List<Throwable> failures = new ArrayList<>();
        ownedMaps.forEach((map, storageId) -> attempt(failures, () -> {
            assertThat(maps.deactivateTechMap(UserRole.ADMIN, map.getId(), storageId).statusCode()).isIn(200, 204);
            assertThat(maps.getActiveTechMapsByName(storageId, UserRole.ADMIN, map.getName())).isEmpty();
        }));
        for (long id : ownedResources) attempt(failures, () -> {
            assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isIn(200, 204);
            assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
        });
        var ownedStorages = java.util.stream.Stream.of(control, location, parent).filter(Objects::nonNull).toList();
        for (var storage : ownedStorages) {
            attempt(failures, () -> storages.archiveOwnedEmptyStorage(storage, ownedStorages));
        }
        for (String id : actors) attempt(failures, () -> {
            access.revokeAll(id);
            assertThat(access.grants(id, false)).isEmpty();
        });
        attempt(failures, users::deactivateTrackedUsers);
        attempt(failures, () -> api.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR));
        Allure.addAttachment("Graph fixture cleanup — " + marker, "text/plain",
                "Map IDs: " + ownedMaps.keySet().stream().map(TechnologicalMapResponse::getId).toList()
                        + "\nResource IDs: " + ownedResources
                        + "\nLocation IDs: " + ownedStorages.stream().map(StorageResponse::getId).toList()
                        + "\nActor IDs: " + actors + "\nFailures: " + failures);
        assertThat(failures).as("Graph fixture cleanup failures").isEmpty();
    }

    private static void attempt(List<Throwable> failures, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError failure) { failures.add(failure); }
    }
}
