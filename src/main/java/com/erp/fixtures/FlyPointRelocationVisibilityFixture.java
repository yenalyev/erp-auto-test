package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Allure;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Two warehouses share exactly the same points. All locations and actors are owned by this run. */
public final class FlyPointRelocationVisibilityFixture {
    public final StorageFixture storages;
    public final StorageRegionFixture regions;
    public final UserFixture users;
    public final RelocationFixture relocations;
    public final ResourceFixture resources;
    public final LocationProfileFixture profiles;
    public StorageResponse battalion, warehouseA, warehouseB, pointA, pointB, otherBattalion, seedStorage;
    public UserFixture.BusinessActor creator, peer, parent, sibling, outsider;
    public ResourceResponse resource;
    public final List<RelocationResponse> owned = new ArrayList<>();
    public final String marker = "fpvis-" + UUID.randomUUID().toString().substring(0, 8);
    private final ApiExecutor api;
    private final TestContext context;

    public FlyPointRelocationVisibilityFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        this.context = context;
        storages = new StorageFixture(context, api);
        regions = new StorageRegionFixture(context, api);
        users = new UserFixture(context, api);
        relocations = new RelocationFixture(context, api);
        resources = new ResourceFixture(context, api);
        profiles = new LocationProfileFixture(context, api);
    }

    public void prepare(PlaywrightSessionProvider provider) {
        var locations = profiles.create(LocationProfile.BATTALION_WARENHAUSE_UNIT, 2);
        battalion = locations.parent();
        warehouseA = locations.locations().get(0);
        warehouseB = locations.locations().get(1);
        otherBattalion = profiles.create(LocationProfile.BATTALION_UNIT, 1).locations().getFirst();
        // Points belong to the battalion, not either warehouse: origin cannot be inferred from sender.
        pointA = storages.createFlyPointStorage(battalion.getId(), marker + "-point-a-");
        pointB = storages.createFlyPointStorage(battalion.getId(), marker + "-point-b-");
        var region = regions.createRegion(battalion, StorageAccessMode.CREWS, marker + "-region-");
        regions.addRegionMembers(region.getId(), warehouseA.getId(), warehouseB.getId());
        regions.addRegionLocations(region.getId(), pointA.getId(), pointB.getId());
        creator = actor(provider, warehouseA, warehouseB, pointA, pointB);
        peer = actor(provider, warehouseA, pointA, pointB);
        parent = actor(provider, battalion);
        // Deliberately has the same access to the points as peer. Visibility must depend on origin.
        sibling = actor(provider, warehouseB, pointA, pointB);
        outsider = actor(provider, otherBattalion);
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        resource = resources.createUniqueResource(marker + "-resource-");
        // Keep the stock seed out of every tested sender hierarchy, including the history tabs.
        seedStorage = storages.createChildStorage(battalion.getParent().getId(), marker + "-seed-");
        relocations.ensureStock(seedStorage.getId(), resource.getId(), 30);
        RelocationResponse seed = relocations.createSendAndFinishBySender(UserRole.ADMIN,
                seedStorage.getId(), pointA.getId(), resource.getId(), 30);
        owned.add(seed);
    }

    private UserFixture.BusinessActor actor(PlaywrightSessionProvider provider, StorageResponse... locations) {
        var actor = users.createBusinessActor(provider, BusinessRole.CREW_INVENTORY_OPERATOR, List.of(locations));
        var grants = new AccessFixture(context, api).grants(actor.userId(), false);
        assertThat(grants).as("Exactly the two requested roles per assigned location")
                .hasSize(locations.length * 2);
        for (StorageResponse location : locations) {
            var local = grants.stream().filter(g -> g.getStorage() != null
                    && Objects.equals(g.getStorage().getId(), location.getId())).toList();
            assertThat(local).extracting(g -> g.getRole().getName())
                    .containsExactlyInAnyOrder("Екіпажі: облік", "Керівник локації");
        }
        assertThat(grants).allSatisfy(g -> {
            assertThat(g.getScopeKind()).isEqualTo(GrantScopeKind.LOCATION);
            assertThat(g.getPermissionKey()).as("No additional individual permissions").isNull();
        });
        Allure.addAttachment("Visibility actor grants " + actor.userId(),
                "Екіпажі: облік + Керівник локації; LOCATION only; storageIds=" + actor.storageIds());
        return actor;
    }

    public void bind(UserFixture.BusinessActor actor) {
        api.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, actor.username(), actor.password());
    }

    public void finish(RelocationResponse row) {
        if (row.getState() == RelocationState.CREATED) {
            relocations.resolve(UserRole.ADMIN, row.getId(), pointA.getId(), RelocationState.FINISHED);
            row.setState(RelocationState.FINISHED);
        }
    }

    public void cleanup() {
        List<Throwable> failures = new ArrayList<>();
        for (RelocationResponse row : owned) attempt(failures, () -> finish(row));
        if (resource != null) {
            var inventory = new InventoryFixture(context, api);
            for (StorageResponse storage : Arrays.asList(seedStorage, pointA, pointB)) {
                if (storage != null) attempt(failures, () -> {
                    inventory.ensureClosed(storage.getId());
                    inventory.openSession(storage.getId());
                    try {
                        // Explicit versioned tombstones are required by the inventory concurrency contract.
                        var current = inventory.listItems(storage.getId(), UserRole.ADMIN,
                                Map.of("showZeroStock", true, "size", 1000));
                        inventory.conductInventory(storage.getId(), UserRole.ADMIN,
                                com.erp.models.request.InventoryRequest.builder()
                                        .knownResourceIds(current.stream().map(i -> i.getResource().getId()).toList())
                                        .resources(current.stream().map(i -> com.erp.models.request.ResourceUsageRequest.builder()
                                                .resourceId(i.getResource().getId()).version(i.getVersion())
                                                .amount(java.math.BigDecimal.ZERO).removed(true).build()).toList())
                                        .comment(marker + " cleanup").build());
                    } finally { inventory.closeSession(storage.getId()); }
                    assertThat(inventory.listItems(storage.getId(), UserRole.ADMIN,
                            Map.of("showZeroStock", true, "size", 1000))).isEmpty();
                });
            }
            attempt(failures, () -> assertThat(resources.deactivate(UserRole.ADMIN, resource.getId())
                    .statusCode()).as("Archive owned resource").isIn(200, 204));
        }
        attempt(failures, () -> api.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER));
        attempt(failures, users::deactivateTrackedUsers);
        attempt(failures, () -> TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages));
        attempt(failures, profiles::cleanup);
        Allure.addAttachment("Retained immutable visibility-test history",
                "Finished internal transfers cannot be deleted through the API. Owned IDs: "
                        + owned.stream().map(RelocationResponse::getId).toList());
        if (!failures.isEmpty()) {
            AssertionError error = new AssertionError("Visibility fixture cleanup failures");
            failures.forEach(error::addSuppressed);
            throw error;
        }
    }

    private void attempt(List<Throwable> failures, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError error) { failures.add(error); }
    }
}
