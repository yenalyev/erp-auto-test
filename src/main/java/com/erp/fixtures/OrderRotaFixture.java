package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.order.OrderDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Own parent, two battalions, catalog resource and actor; no configured location IDs. */
public class OrderRotaFixture extends BaseFixture {
    public static final UserRole AUTHOR = UserRole.DYNAMIC_GLOBAL_ACTOR;
    public final String marker = "order-rota-" + UUID.randomUUID();
    public final OrderFixture orders;
    private final ApiExecutor api;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final UserFixture users;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final Set<Long> created = new LinkedHashSet<>();
    public StorageResponse a, b;
    public ResourceResponse resource;
    public UserFixture.BusinessActor author;

    public OrderRotaFixture(TestContext context, ApiExecutor api) {
        super(context, api); this.api = api;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        users = new UserFixture(context, api);
        orders = new OrderFixture(context, api).withCreatedOrderRegistrar(this::track);
    }

    @Step("Arrange: власна ієрархія двох батальйонів, ресурс та scoped актор A")
    public void prepare(PlaywrightSessionProvider provider) {
        var root = storages.createRootStorage(marker + "-root-"); locations.add(root);
        a = battalion(root.getId(), "-a-"); b = battalion(root.getId(), "-b-");
        resources.fetchSharedUnit(1); resources.fetchSharedResourceCategory();
        resource = resources.createUniqueResource(marker);
        // Zero rows expose the resource in the real UI selector without changing stock.
        var inventory = new InventoryFixture(testContext, api);
        for (var storage : List.of(a, b)) inventory.resetResourceStock(storage.getId(), resource.getId(), 0, UserRole.ADMIN);
        author = users.createBusinessActor(provider, BusinessRole.BUSINESS_UNIT_OWNER, List.of(a));
        api.setSessionForRole(AUTHOR, author.username(), author.password());
    }

    private StorageResponse battalion(Long parent, String suffix) {
        var value = storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(marker + suffix)).parentId(parent)
                .kind(StorageKind.LOCATION).milUnitType(MilUnitType.BATALION)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.ORDERS))
                .relation(StorageRelation.INTERNAL).accessMode(StorageAccessMode.FULL_ACCESS).build());
        locations.add(value); return value;
    }
    public void track(Long id) { if (id != null) created.add(id); }
    public OrderRequest request(Long storage, String rota) {
        return OrderDataFactory.buildOrderRequest(storage, resource.getId(), 2).toBuilder().rota(rota).build();
    }
    public OrderResponse create(Long storage, String rota) { return orders.createOrder(UserRole.ADMIN, request(storage, rota)); }
    public OrderResponse get(Long id) { return orders.getById(UserRole.ADMIN, id); }
    public List<Long> ids(Long storage) {
        var response = api.executeWithQueryParams(ApiEndpointDefinition.ORDER_GET_PAGE, UserRole.ADMIN,
                Map.of("storageIds", List.of(storage), "size", 100));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.as(PagedOrderResponse.class).getContent().stream().map(OrderResponse::getId).toList();
    }
    @Step("Cleanup: лише власні ID; GET підтверджує скасування й архівацію")
    public void cleanup() {
        var softly = new SoftAssertions();
        for (Long id : created) softly.check(() -> {
            var value = get(id);
            if (value.getState() != OrderState.CANCELLED) orders.cancel(UserRole.ADMIN, id, value.getStorage().getId());
            assertThat(get(id).getState()).isEqualTo(OrderState.CANCELLED);
        });
        softly.check(users::deactivateTrackedUsers);
        if (author != null) softly.check(() -> assertThat(users.getUser(UserRole.ADMIN, author.userId()).isEnabled()).isFalse());
        api.restoreDefaultSessionForRole(AUTHOR);
        // Archive locations before the resource so zero inventory rows remain resolvable.
        for (var value : locations.reversed()) softly.check(() -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, value.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, value.getId()).getActive()).isFalse();
            storages.untrackForCleanup(value.getId());
        });
        if (resource != null) softly.check(() -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200, 299);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        });
        softly.assertAll();
    }
}
