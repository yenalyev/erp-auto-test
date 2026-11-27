package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.*;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Isolated two-location route; no configured locations or stock seeding helpers. */
public class BatchInspectorAccessFixture extends BaseFixture {
    public final StorageFixture storages;
    public final UserFixture users;
    public final AccessFixture access;
    public final InventoryFixture inventory;
    private final ResourceFixture resources;
    private final RelocationFixture relocations;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<RelocationResponse> movements = new ArrayList<>();
    private final List<UserFixture.BusinessActor> actors = new ArrayList<>();
    private final Map<BusinessRole, UserFixture.BusinessActor> readers = new EnumMap<>(BusinessRole.class);
    public StorageResponse origin;
    public StorageResponse destination;
    public ResourceResponse resource;
    public UserFixture.BusinessActor owner;
    public String batchName;
    private List<BatchInspectionResponse> baseline;
    private boolean finalizedTransfer;

    public BatchInspectorAccessFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        storages = new StorageFixture(context, executor);
        users = new UserFixture(context, executor);
        access = new AccessFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        relocations = new RelocationFixture(context, executor);
    }

    @Step("Ізольована партія: 11 одиниць, переміщення 4 між власними тестовими локаціями")
    public void prepare(PlaywrightSessionProvider playwright) {
        origin = storages.createRootStorage("batch-access-origin");
        locations.add(origin);
        destination = storages.createRootStorage("batch-access-control");
        locations.add(destination);
        StorageResponse supplier = storages.createStorage(StorageRequest.builder()
                .name(com.erp.data.factories.storage.StorageDataFactory.uniqueName("batch-access-supplier"))
                .kind(StorageKind.LOCATION).relation(StorageRelation.EXTERNAL)
                .features(java.util.Set.of(LocationFeature.RELOCATIONS))
                .accessMode(StorageAccessMode.FULL_ACCESS).build());
        locations.add(supplier);
        testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, supplier.getId());
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        resource = resources.createUniqueResource("batch-access");
        batchName = "BATCH-ACCESS-" + java.util.UUID.randomUUID();
        movements.add(relocations.createExternalReceive(UserRole.ADMIN,
                origin.getId(), resource.getId(), 11, batchName));
        RelocationResponse moved = relocations.createSendWithBatch(UserRole.ADMIN,
                origin.getId(), destination.getId(), resource.getId(), 4, batchName, false);
        movements.add(moved);
        relocations.resolve(UserRole.ADMIN, moved.getId(), destination.getId(), RelocationState.FINISHED);
        finalizedTransfer = true;
        baseline = inventory.inspectBatch(batchName, UserRole.ADMIN);
        assertThat(baseline).singleElement().satisfies(batch -> {
            assertThat(batch.getResource().getId()).isEqualTo(resource.getId());
            assertThat(batch.getStock()).hasSize(2);
            assertThat(batch.getStock()).anySatisfy(stock -> {
                assertThat(stock.getStorage().getId()).isEqualTo(origin.getId());
                assertThat(stock.getAmount()).isEqualByComparingTo("7");
            }).anySatisfy(stock -> {
                assertThat(stock.getStorage().getId()).isEqualTo(destination.getId());
                assertThat(stock.getAmount()).isEqualByComparingTo("4");
            });
            assertThat(batch.getMovements()).hasSize(2);
        });
        readers.put(BusinessRole.QUALITY_DEPARTMENT, track(users.createGlobalBusinessActorWithSystemRoles(
                playwright, BusinessRole.QUALITY_DEPARTMENT)));
        // Assign the real location-scoped Accountant role only on origin; destination is a control.
        readers.put(BusinessRole.ACCOUNTANT, track(users.createLowPrivilegeBusinessActor(
                playwright, BusinessRole.ACCOUNTANT, List.of(origin))));
        owner = track(users.createBusinessActor(playwright, BusinessRole.BUSINESS_UNIT_OWNER, List.of(origin)));
    }

    private UserFixture.BusinessActor track(UserFixture.BusinessActor actor) {
        actors.add(actor);
        return actor;
    }

    public UserFixture.BusinessActor actor(BusinessRole role) { return readers.get(role); }

    public void bind(UserFixture.BusinessActor actor) {
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR, actor.username(), actor.password());
    }

    @Step("Порівняти повний контракт з Admin та перевірити незмінність партії")
    public void assertFullRead(UserRole role) {
        assertThat(inventory.inspectBatch(batchName, role)).usingRecursiveComparison().isEqualTo(baseline);
        assertThat(inventory.inspectBatch(batchName, UserRole.ADMIN)).usingRecursiveComparison().isEqualTo(baseline);
    }

    @Step("Прибрати створені рухи, користувачів і локації; перевірити повторним GET")
    public void cleanup() {
        List<Throwable> failures = new ArrayList<>();
        for (var actor : actors) {
            attempt(failures, () -> access.revokeAll(actor.userId()));
        }
        attempt(failures, users::deactivateTrackedUsers);
        for (var actor : actors) attempt(failures, () -> {
            assertThat(users.getUser(UserRole.ADMIN, actor.userId()).isEnabled()).isFalse();
            assertThat(access.grants(actor.userId(), false)).isEmpty();
        });
        // Finalized internal relocations are immutable. Preserve their audit history on archived
        // test locations; tracked storage cleanup clears all physical stock before archiving.
        if (!finalizedTransfer) for (int i = movements.size() - 1; i >= 0; i--) {
            var movement = movements.get(i);
            attempt(failures, () -> relocations.deleteRelocation(UserRole.ADMIN, movement.getId(), origin.getId()));
        }
        if (resource != null) for (var location : locations) attempt(failures, () -> {
            inventory.removeResourceFromStorage(location.getId(), resource.getId(), UserRole.ADMIN);
            assertThat(inventory.listItems(location.getId(), UserRole.ADMIN))
                    .noneSatisfy(item -> assertThat(item.getResource().getId()).isEqualTo(resource.getId()));
        });
        attempt(failures, () -> TestArtifactCleanup.cleanupRegionsAndStorages(
                new StorageRegionFixture(testContext, apiExecutor), storages));
        for (var location : locations) attempt(failures, () ->
                assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse());
        if (batchName != null && !movements.isEmpty()) attempt(failures, () ->
                assertThat(inventory.inspectBatch(batchName, UserRole.ADMIN)).allSatisfy(batch ->
                        assertThat(batch.getStock()).isEmpty()));
        if (resource != null) attempt(failures, () -> {
            var response = resources.deactivate(UserRole.ADMIN, resource.getId());
            assertThat(response.statusCode()).as("Deactivate resource: %s", response.asString()).isBetween(200, 299);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        });
        apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR);
        assertThat(failures).as("Cleanup failures: %s", failures).isEmpty();
    }

    private static void attempt(List<Throwable> failures, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError e) { failures.add(e); }
    }
}
