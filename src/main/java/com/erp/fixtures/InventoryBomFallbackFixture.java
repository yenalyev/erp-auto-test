package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.request.TechnologicalMapRequest;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.function.Consumer;
import static org.assertj.core.api.Assertions.*;

/** CPMA-1065: isolated inventory stock, with no production operation. */
public class InventoryBomFallbackFixture {
    private final ApiExecutor api;
    private final Long insideScopeParentId;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final TechnologicalMapFixture maps;
    private final InventoryFixture inventory;
    private final RelocationFixture relocations;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> ownedResources = new ArrayList<>();
    public StorageResponse sender, receiver, control;
    public ResourceResponse component, product, unrelated;
    public TechnologicalMapResponse map;
    public RelocationResponse movement;
    private final String marker = "CPMA1065-" + UUID.randomUUID().toString().substring(0, 8);

    public InventoryBomFallbackFixture(TestContext context, ApiExecutor api, Long insideScopeParentId) {
        this.api = api;
        this.insideScopeParentId = insideScopeParentId;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        maps = new TechnologicalMapFixture(context, api);
        inventory = new InventoryFixture(context, api);
        relocations = new RelocationFixture(context, api);
    }

    @Step("CPMA-1065: карта B×2 → A, інвентаризація A=10, FIFO-видача A=4")
    public void arrange(Consumer<TechnologicalMapResponse> beforeInventory) {
        var root = own(storages.createChildStorage(insideScopeParentId, marker));
        var externalRoot = own(storages.createRootStorage(marker + "-external"));
        sender = own(storages.createProductionStorage(root.getId(), marker + "-sender"));
        receiver = own(storages.createChildStorage(externalRoot.getId(), marker + "-receiver"));
        control = own(storages.createChildStorage(root.getId(), marker + "-control"));
        resources.fetchSharedUnit(0);
        resources.fetchSharedResourceCategory();
        component = resource("B"); product = resource("A"); unrelated = resource("unrelated");
        maps.setMode(sender.getId(), StorageTechnologicalMapMode.EDIT_ALLOWED);
        map = maps.createTechMapWithRequest(UserRole.ADMIN, TechnologicalMapRequest.builder()
                .name(marker).type("PRODUCTION").storageIds(Set.of(sender.getId()))
                .input(List.of(new ResourceUsageRequest(component.getId(), 2.0)))
                .output(List.of(new ResourceUsageRequest(product.getId(), 1.0))).build());
        beforeInventory.accept(map);
        var savedMap = api.execute(ApiEndpointDefinition.TECH_MAP_GET_BY_ID, UserRole.ADMIN,
                null, map.getId(), sender.getId());
        assertThat(savedMap.statusCode()).isEqualTo(200);
        map = savedMap.as(TechnologicalMapResponse.class);
        inventory.resetResourceStock(sender.getId(), product.getId(), 10, UserRole.ADMIN);
        var production = api.execute(ApiEndpointDefinition.PRODUCTION_GET_ALL_BY_STORE_ID,
                UserRole.ADMIN, null, sender.getId());
        assertThat(production.statusCode()).isEqualTo(200);
        assertThat(production.jsonPath().getList("content")).as("No production record on owned sender").isEmpty();
        var request = com.erp.data.factories.relocation.RelocationDataFactory
                .buildSendRequest(sender.getId(), receiver.getId(), product.getId(), 4.0)
                .toBuilder().date(LocalDate.now(ZoneId.of("Europe/Kyiv"))).build();
        var response = api.execute(ApiEndpointDefinition.RELOCATION_POST_SEND, UserRole.ADMIN, request);
        assertThat(response.statusCode()).isEqualTo(200);
        movement = response.as(RelocationResponse.class);
        assertThat(movement.getCreatedAt()).isAfterOrEqualTo(map.getDateTime());
        Allure.addAttachment("CPMA-1065 owned IDs", "marker=" + marker + "; locations=" + locations
                .stream().map(StorageResponse::getId).toList() + "; map=" + map.getId()
                + "; mapCreated=" + map.getDateTime() + "; movement=" + movement.getId()
                + "; movementCreated=" + movement.getCreatedAt() + "; date=" + movement.getDate());
        assertThat(inventory.getResourceStock(sender.getId(), product.getId(), UserRole.ADMIN)).isEqualTo(6);
    }

    @Step("CPMA-1065: фільтр B, точне переміщення, sum=8, isProduct=true та ізоляція")
    public void assertViewer() {
        var result = read(component.getId());
        var scoped = api.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                UserRole.RESOURCE_VIEWER, Map.of("resourceIds", List.of(component.getId()),
                        "relocationIds", List.of(movement.getId())));
        Allure.addAttachment("CPMA-1065 diagnostic exact invoice", "application/json", scoped.asString(), ".json");
        Allure.addAttachment("CPMA-1065 viewer", result.toString());
        org.assertj.core.api.SoftAssertions softly = new org.assertj.core.api.SoftAssertions();
        softly.assertThat(result.getSums()).singleElement().satisfies(sum -> {
            assertThat(sum.getResourceId()).isEqualTo(component.getId());
            assertThat(sum.getAmount()).isEqualByComparingTo("8");
        });
        softly.assertThat(result.getContent()).singleElement().satisfies(row -> {
            assertThat(row.getRelocationId()).isEqualTo(movement.getId());
            assertThat(row.getIsProduct()).isTrue();
            assertThat(row.getProduct().getId()).isEqualTo(product.getId());
        });
        var excluded = read(unrelated.getId());
        softly.assertThat(excluded.getContent()).isEmpty();
        softly.assertThat(excluded.getSums()).allSatisfy(sum -> {
            assertThat(sum.getResourceId()).isEqualTo(unrelated.getId());
            assertThat(sum.getAmount()).isEqualByComparingTo("0");
        });
        softly.assertThat(inventory.getResourceStock(sender.getId(), product.getId(), UserRole.ADMIN)).isEqualTo(6);
        softly.assertThat(inventory.getResourceStock(control.getId(), product.getId(), UserRole.ADMIN)).isZero();
        softly.assertThat(inventory.getResourceStock(sender.getId(), component.getId(), UserRole.ADMIN)).isZero();
        softly.assertAll();
    }

    private PagedResourceRelocationViewerResponse read(Long resourceId) {
        var response = api.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                UserRole.RESOURCE_VIEWER, Map.of("resourceIds", List.of(resourceId),
                        "receiverIds", List.of(receiver.getId())));
        assertThat(response.statusCode()).isEqualTo(200);
        Allure.addAttachment("CPMA-1065 response target=" + resourceId, "application/json", response.asString(), ".json");
        return response.as(PagedResourceRelocationViewerResponse.class);
    }

    @Step("CPMA-1065 cleanup із повторним GET архівованих локацій")
    public void cleanup() {
        var failures = new ArrayList<String>();
        if (movement != null) attempt(() -> relocations.resolve(UserRole.ADMIN, movement.getId(), receiver.getId(), RelocationState.FINISHED), failures);
        if (map != null) attempt(() -> assertThat(maps.deactivateTechMap(UserRole.ADMIN, map.getId(), sender.getId()).statusCode()).isEqualTo(200), failures);
        for (var location : locations.reversed()) attempt(() -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
            storages.untrackForCleanup(location.getId());
        }, failures);
        for (var resource : ownedResources) attempt(() -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        }, failures);
        assertThat(failures).as("CPMA1065 cleanup").isEmpty();
    }
    private void attempt(Runnable action, List<String> failures) {
        try { action.run(); } catch (RuntimeException | AssertionError e) { failures.add(e.toString()); }
    }
    private StorageResponse own(StorageResponse value) { locations.add(value); return value; }
    private ResourceResponse resource(String suffix) {
        var value = resources.createUniqueResource(marker + "-" + suffix);
        ownedResources.add(value); return value;
    }
}
