package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Own hierarchy and resources; filtering never needs stock or availability-root configuration. */
public class OrderFiltersFixture extends BaseFixture {
    public final String marker = "order-filters-" + UUID.randomUUID();
    public final OrderFixture orders;
    private final ApiExecutor api;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final UserFixture users;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> catalog = new ArrayList<>();
    private final List<OrderResponse> created = new ArrayList<>();
    private UserFixture.BusinessActor reader;
    public StorageResponse root, battalion, child, sibling, grandchild, other;
    public ResourceResponse target, control;
    public OrderResponse parentOrder, childOrder, siblingOrder, grandchildOrder, controlOrder, otherOrder;
    public static final UserRole READER = UserRole.DYNAMIC_GLOBAL_ACTOR;

    public OrderFiltersFixture(TestContext context, ApiExecutor api) {
        super(context, api); this.api = api;
        orders = new OrderFixture(context, api);
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        users = new UserFixture(context, api);
        orders.withCreatedOrderRegistrar(id -> {
            // Register immediately, including a later GET/arrange failure.
            OrderResponse owned = new OrderResponse(); owned.setId(id); created.add(owned);
        });
    }

    private StorageResponse own(StorageResponse location) { locations.add(location); return location; }
    private StorageResponse location(Long parent, String suffix, MilUnitType militaryType) {
        return own(storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(marker + suffix))
                .parentId(parent).kind(StorageKind.LOCATION).milUnitType(militaryType)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.ORDERS))
                .relation(StorageRelation.INTERNAL).accessMode(StorageAccessMode.FULL_ACCESS).build()));
    }

    @Step("Arrange: власний parent, батальйон, child, grandchild, контрольний батальйон і два ресурси")
    public void prepare(PlaywrightSessionProvider provider) {
        root = own(storages.createRootStorage(marker + "-root-"));
        battalion = location(root.getId(), "-battalion-", MilUnitType.BATALION);
        child = location(battalion.getId(), "-child-", null);
        sibling = location(battalion.getId(), "-sibling-", null);
        grandchild = location(child.getId(), "-grandchild-", null);
        other = location(root.getId(), "-other-battalion-", MilUnitType.BATALION);
        resources.fetchSharedUnit(1); resources.fetchSharedResourceCategory();
        target = resources.createUniqueResource(marker + "-Ціль-"); catalog.add(target);
        control = resources.createUniqueResource(marker + "-Контроль-"); catalog.add(control);
        parentOrder = orders.createOrder(UserRole.ADMIN, battalion.getId(), target.getId(), 2);
        childOrder = orders.createOrder(UserRole.ADMIN, child.getId(), target.getId(), 3);
        siblingOrder = orders.createOrder(UserRole.ADMIN, sibling.getId(), target.getId(), 7);
        grandchildOrder = orders.createOrder(UserRole.ADMIN, grandchild.getId(), target.getId(), 4);
        controlOrder = orders.createOrder(UserRole.ADMIN, child.getId(), control.getId(), 5);
        otherOrder = orders.createOrder(UserRole.ADMIN, other.getId(), target.getId(), 6);
        reader = users.createBusinessActor(provider, BusinessRole.BUSINESS_UNIT_OWNER, List.of(battalion));
        api.setSessionForRole(READER, reader.username(), reader.password());
    }

    public List<Long> subtree() { return List.of(battalion.getId(), child.getId(), sibling.getId(), grandchild.getId()); }
    public List<Long> targetOrders() { return List.of(parentOrder.getId(), childOrder.getId(), siblingOrder.getId(), grandchildOrder.getId()); }
    public List<Long> allOrders() { return List.of(parentOrder.getId(), childOrder.getId(), siblingOrder.getId(), grandchildOrder.getId(), controlOrder.getId(), otherOrder.getId()); }

    @Step("API GET orders: перевірити точну вибірку")
    public List<Long> query(UserRole role, Collection<Long> scope, String search) {
        Map<String,Object> params = new LinkedHashMap<>();
        params.put("storageIds", scope); params.put("page", 0); params.put("size", 100);
        if (search != null) params.put("resourceSearch", search);
        var response = api.executeWithQueryParams(ApiEndpointDefinition.ORDER_GET_PAGE, role, params);
        assertThat(response.statusCode()).isEqualTo(200);
        return response.as(PagedOrderResponse.class).getContent().stream().map(OrderResponse::getId).toList();
    }

    @Step("Cleanup лише власних orders/users/resources/locations; повторний GET підтверджує архівацію")
    public void cleanup() {
        SoftAssertions softly = new SoftAssertions();
        for (var order : created) softly.check(() -> {
            var before = orders.getById(UserRole.ADMIN, order.getId());
            if (before.getState() != OrderState.CANCELLED) orders.cancel(UserRole.ADMIN, before.getId(), before.getStorage().getId());
            assertThat(orders.getById(UserRole.ADMIN, order.getId()).getState()).isEqualTo(OrderState.CANCELLED);
        });
        softly.check(users::deactivateTrackedUsers);
        if (reader != null) softly.check(() -> assertThat(users.getUser(UserRole.ADMIN, reader.userId()).isEnabled()).isFalse());
        api.restoreDefaultSessionForRole(READER);
        for (var resource : catalog) softly.check(() -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200,299);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        });
        for (var location : locations.reversed()) softly.check(() -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
            storages.untrackForCleanup(location.getId());
        });
        softly.assertAll();
    }
}
