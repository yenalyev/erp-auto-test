package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Only owned locations/resources; no configured owner storage or supplier dependencies. */
public class BattalionLocationFilterFixture {
    public static final UserRole ACTOR = UserRole.CREW_READ;
    public final StorageFixture storages;
    public final InventoryFixture inventory;
    public final UserFixture users;
    public final AccessFixture access;
    private final ResourceFixture resources;
    private final ApiExecutor executor;
    private final List<StorageResponse> owned = new ArrayList<>();
    private final Map<Long, Double> amounts = new LinkedHashMap<>();
    public StorageResponse root, battalion, warehouse, pointA, pointB, outsider;
    public ResourceResponse resource;
    public UserFixture.BusinessActor actor;

    public BattalionLocationFilterFixture(TestContext context, ApiExecutor executor) {
        this.executor = executor;
        storages = new StorageFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        users = new UserFixture(context, executor);
        access = new AccessFixture(context, executor);
    }

    @Step("Arrange owned battalion, warehouse 11, points 7/13 and outsider 97 as ADMIN")
    public void prepare() {
        root = track(storages.createRootStorage("bat-filter-root-"));
        battalion = track(storages.createStorage(StorageDataFactory.unitStorage(root.getId(), "bat-filter-unit-")
                .milUnitType(MilUnitType.BATALION).build()));
        warehouse = track(storages.createChildStorage(battalion.getId(), "bat-filter-warehouse-"));
        pointA = track(storages.createFlyPointStorage(battalion.getId(), "bat-filter-point-a-"));
        pointB = track(storages.createFlyPointStorage(battalion.getId(), "bat-filter-point-b-"));
        outsider = track(storages.createFlyPointStorage(root.getId(), "bat-filter-outsider-"));
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        resource = resources.createUniqueResource("bat-filter-resource-");
        seed(warehouse, 11); seed(pointA, 7); seed(pointB, 13); seed(outsider, 97);
    }

    private StorageResponse track(StorageResponse value) {
        owned.add(value);
        Allure.addAttachment("Owned location " + value.getId(), value.getName());
        return value;
    }

    private void seed(StorageResponse location, double amount) {
        amounts.put(location.getId(), amount);
        inventory.openSession(location.getId());
        try {
            inventory.conductInventory(location.getId(), UserRole.ADMIN,
                    InventoryDataFactory.seedAmounts(Map.of(resource.getId(), amount)));
        } finally { inventory.ensureClosed(location.getId()); }
    }

    @Step("Bind battalion actor with subtree access only on the owned battalion")
    public void bindActor(UserFixture.BusinessActor value) {
        actor = value;
        access.revokeAll(actor.userId());
        access.ensureGrants(actor.userId(), List.of(UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME),
                List.of(), GrantScopeKind.SUBTREE, battalion.getId());
        executor.setSessionForRole(ACTOR, actor.username(), actor.password());
        var me = executor.execute(ApiEndpointDefinition.USER_GET_ME, ACTOR);
        assertThat(me.statusCode()).isEqualTo(200);
        assertThat(me.jsonPath().getBoolean("isAdmin")).isFalse();
    }

    @Step("Read selected stock and assert exact resource, location IDs and quantities")
    public void assertSelection(Map<Long, Double> expected) {
        var response = executor.executeWithQueryParams(ApiEndpointDefinition.STORAGE_INVENTORY_MULTI_GET,
                ACTOR, Map.of("locations", expected.keySet(), "resourceIds", resource.getId(), "size", 50));
        assertThat(response.statusCode()).isEqualTo(200);
        Allure.addAttachment("Filtered stock", "application/json", response.asString(), ".json");
        List<MultiLocationStorageItemResponse> rows = response.jsonPath().getList("content", MultiLocationStorageItemResponse.class);
        assertThat(rows).hasSize(1);
        assertThat(rows.getFirst().getResource().getId()).isEqualTo(resource.getId());
        Map<Long, Double> actual = new LinkedHashMap<>();
        rows.getFirst().getLocations().forEach(item -> actual.put(item.getStorage().getId(), item.getAmount()));
        assertThat(actual).containsExactlyInAnyOrderEntriesOf(expected);
    }

    @Step("Verify all point, warehouse and control stock remains unchanged")
    public void assertUnchanged() {
        amounts.forEach((id, amount) -> assertThat(inventory.getResourceStock(id, resource.getId(), UserRole.ADMIN))
                .as("Unchanged stock at %s", id).isEqualTo(amount));
    }

    @Step("Cleanup owned actor, stock, locations and resource; verify repeated GET")
    public void cleanup() {
        executor.restoreDefaultSessionForRole(ACTOR);
        SoftAssertions softly = new SoftAssertions();
        if (actor != null) softly.check(() -> {
            users.deactivateUser(UserRole.ADMIN, actor.userId());
            assertThat(users.getUser(UserRole.ADMIN, actor.userId()).isEnabled()).isFalse();
            assertThat(access.grants(actor.userId(), false)).isEmpty();
            actor = null;
        });
        softly.check(users::deactivateTrackedUsers);
        for (var location : new ArrayList<>(owned).reversed()) softly.check(() -> {
            if (resource != null && amounts.containsKey(location.getId()))
                inventory.removeResourceFromStorage(location.getId(), resource.getId(), UserRole.ADMIN);
            assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
            Allure.addAttachment("Cleanup " + location.getId(), "active=false");
            storages.untrackForCleanup(location.getId());
            owned.remove(location);
        });
        if (resource != null) softly.check(() -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
            resource = null;
        });
        softly.assertAll();
    }
}
