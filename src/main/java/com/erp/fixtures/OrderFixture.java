package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.order.OrderDataFactory;
import com.erp.data.factories.user.UserDataFactory;
import com.erp.enums.BookingState;
import com.erp.enums.BusinessRole;
import com.erp.enums.LocationFeature;
import com.erp.enums.UserRole;
import com.erp.models.request.BookingRequest;
import com.erp.models.request.GatheringStorageRequest;
import com.erp.models.request.OrderCommentRequest;
import com.erp.models.request.OrderRequest;
import com.erp.models.request.PreparedRequest;
import com.erp.models.request.RelocationOutputRequest;
import com.erp.models.response.BookingResponse;
import com.erp.models.response.EffectivePermissionResponse;
import com.erp.models.response.OrderAvailabilityResponse;
import com.erp.models.response.OrderCommentResponse;
import com.erp.models.response.OrderResponse;
import com.erp.models.response.PagedOrderResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.SimpleEntityResponse;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.UserMeResponse;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.config.LocalFixtureEnvironment;
import com.erp.utils.helpers.DatabaseHelper;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.SkipException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
public class OrderFixture extends BaseFixture {

    private static final double DEFAULT_SEED_STOCK = 200.0;

    private final RelocationFixture relocationFixture;
    private Consumer<Long> createdOrderRegistrar;

    public OrderFixture(TestContext testContext, ApiExecutor apiExecutor) {
        super(testContext, apiExecutor);
        this.relocationFixture = new RelocationFixture(testContext, apiExecutor);
    }

    public OrderFixture withCreatedOrderRegistrar(Consumer<Long> registrar) {
        this.createdOrderRegistrar = registrar;
        return this;
    }

    public RelocationFixture relocation() {
        return relocationFixture;
    }

    @Step("Перевірити права автора замовлення на локації {storageId}")
    public void assertAuthorAccess(String userId, long storageId) {
        var granted = new AccessFixture(testContext, apiExecutor).effective(userId, storageId).stream()
                .filter(EffectivePermissionResponse::isGranted)
                .map(EffectivePermissionResponse::getKey)
                .toList();
        assertThat(granted)
                .as("Права керівника локації як автора замовлення")
                .contains("order.create", "order.update")
                .doesNotContain("order.manage");
    }

    public void withUsernameOnlyCommentAuthor(PlaywrightSessionProvider playwright, UserRole role, long storageId,
                                              Consumer<String> scenario) {
        UserFixture users = new UserFixture(testContext, apiExecutor);
        try {
            var storage = new StorageFixture(testContext, apiExecutor).getById(UserRole.ADMIN, storageId);
            UserFixture.BusinessActor actor;
            var locations = List.of(storage);
            if (ConfigProvider.isIsolatedLocalWorker()) {
                // The profile bootstrap fills the synthetic email once, before the first API login.
                actor = users.createBusinessActorWithoutName(playwright, BusinessRole.BUSINESS_UNIT_OWNER, locations);
            } else {
                actor = users.createBusinessActor(playwright, BusinessRole.BUSINESS_UNIT_OWNER, locations);
                var profile = users.getUser(UserRole.ADMIN, actor.userId());
                users.updateUser(UserRole.ADMIN, actor.userId(),
                        UserDataFactory.fromExisting(profile).toBuilder().firstName(null).lastName(null).build());
            }
            var profile = users.getUser(UserRole.ADMIN, actor.userId());
            assertThat(profile.getFirstName() == null || profile.getFirstName().isBlank()).isTrue();
            assertThat(profile.getLastName() == null || profile.getLastName().isBlank()).isTrue();
            // Names in the OIDC principal are captured at login.
            apiExecutor.setSessionForRole(role, actor.username(), actor.password());
            var sessionUser = users.getMe(role);
            assertThat(sessionUser.getUsername()).isEqualTo(actor.username());
            assertThat(sessionUser.getName() == null || sessionUser.getName().isBlank())
                    .as("Session must expose the missing name before testing the comment fallback")
                    .isTrue();
            scenario.accept(actor.username());
        } finally {
            apiExecutor.restoreDefaultSessionForRole(role);
            users.deactivateTrackedUsers();
        }
    }

    @Step("FIXTURE: Підготовка середовища для тестів замовлень")
    public void prepareContext() {
        if (testContext.get(ContextKey.ORDER_RESOURCE_ID) != null) {
            return;
        }
        fetchSharedUnit(3);
        fetchSharedResourceCategory();

        Long requesterStorage = resolveRequesterUnitStorageId();
        UserFixture userFixture = new UserFixture(testContext, apiExecutor);
        userFixture.ensureExistingUserIsUnitOwner(UserRole.UNIT_ANALYST.getUsername(), requesterStorage);
        UserMeResponse requester = userFixture.getMe(UserRole.UNIT_ANALYST);
        if (!requester.hasOrderCreateOn(requesterStorage)) {
            throw new IllegalStateException(
                    "Order requester '" + requester.getUsername() + "' must have effective order.create "
                            + "at storage " + requesterStorage + "; grants=" + requester.getGrants()
                            + ", orderPermissions=" + requester.getPermissions().stream()
                            .filter(permission -> permission.startsWith("order::"))
                            .toList());
        }
        List<ResourceResponse> resources = loadRequesterVisibleResources(requesterStorage);
        if (resources.isEmpty()) {
            throw new IllegalStateException(
                    "No resources in requester UNIT " + requesterStorage + " grant. "
                            + "Cannot seed orders for the generated requester.");
        }
        Long resourceId = resources.getFirst().getId();
        testContext.set(ContextKey.SHARED_AVAILABLE_RESOURCES, resources);
        testContext.set(ContextKey.SHARED_RESOURCE_ID, resourceId);
        testContext.set(ContextKey.SHARED_RESOURCE, resources.getFirst());

        Long gatheringStorage = ConfigProvider.getOrderGatheringStorageId();
        testContext.set(ContextKey.ORDER_REQUESTER_STORAGE_ID, requesterStorage);
        testContext.set(ContextKey.ORDER_GATHERING_STORAGE_ID, gatheringStorage);
        testContext.set(ContextKey.PRIMARY_TEST_LOCATION_ID, ConfigProvider.getPrimaryTestLocationId());
        testContext.set(ContextKey.SECONDARY_TEST_LOCATION_ID, ConfigProvider.getSecondaryTestLocationId());

        testContext.set(ContextKey.ORDER_RESOURCE_ID, resourceId);

        new StorageFixture(testContext, apiExecutor).ensureOrderHub(UserRole.ADMIN, gatheringStorage);
        relocationFixture.ensureStock(gatheringStorage, resourceId, DEFAULT_SEED_STOCK);
        log.info("Order fixture ready: requester={}, gathering={}, resource={} ({} visible)",
                requesterStorage, gatheringStorage, resourceId, resources.size());
    }

    /** First resources the requester UNIT can pick (same grant as order line validation). */
    private List<ResourceResponse> loadRequesterVisibleResources(Long requesterStorageId) {
        ResourceFixture resourceFixture = new ResourceFixture(testContext, apiExecutor);
        try {
            List<ResourceResponse> asRequester = resourceFixture.getPageForStorage(
                    UserRole.UNIT_ANALYST, requesterStorageId, null, true, null);
            if (!asRequester.isEmpty()) {
                return new ArrayList<>(asRequester);
            }
        } catch (RuntimeException e) {
            log.warn("Resource list as requester for UNIT {} failed: {}", requesterStorageId, e.getMessage());
        }
        List<ResourceResponse> visible = resourceFixture.getPageForStorage(
                UserRole.ADMIN, requesterStorageId, null, true, null);
        if (!visible.isEmpty()) return new ArrayList<>(visible);
        List<ResourceResponse> catalog = resourceFixture.getPage(UserRole.ADMIN, true, null);
        if (catalog.isEmpty()) {
            throw new IllegalStateException("No active catalog resource available for a fresh requester location");
        }
        ResourceResponse resource = catalog.getFirst();
        relocationFixture.seedExactStock(requesterStorageId, resource.getId(), 1.0);
        new InventoryFixture(testContext, apiExecutor).resetResourceStock(
                requesterStorageId, resource.getId(), 0.0, UserRole.ADMIN);
        return new ArrayList<>(List.of(resource));
    }

    public static boolean canChangeAvailabilityRoot(DatabaseHelper dbHelper) {
        return dbHelper != null && ConfigProvider.useDatabase()
                && (LocalFixtureEnvironment.isIsolatedLocal() || Boolean.getBoolean("order.availability.isolated-erp"));
    }

    @Step("Перевірити доступність замовлення без налаштованого кореня на ізольованій ERP")
    public void withoutAvailabilityRootConfig(DatabaseHelper dbHelper, Runnable checks) {
        if (!canChangeAvailabilityRoot(dbHelper)) {
            throw new SkipException("TC-ORD-052 requires an isolated ERP and JDBC "
                    + "(-Dorder.availability.isolated-erp=true -Duse.database=true)");
        }
        Connection connection = dbHelper.getConnection();
        AvailabilityRoot original = readAvailabilityRoot(connection);
        if (original == null) {
            checks.run();
            return;
        }

        boolean removed = false;
        Throwable failure = null;
        try {
            try (PreparedStatement delete = connection.prepareStatement("""
                    DELETE FROM app_config
                    WHERE id = ? AND name = 'order_availability_root_storage' AND username IS NULL
                    """)) {
                delete.setLong(1, original.id());
                removed = delete.executeUpdate() == 1;
                if (!removed) {
                    throw new IllegalStateException("Order availability root changed during test setup");
                }
            }
            checks.run();
        } catch (SQLException e) {
            var error = new IllegalStateException("Could not remove the isolated ERP availability root", e);
            failure = error;
            throw error;
        } catch (RuntimeException | Error e) {
            failure = e;
            throw e;
        } finally {
            if (removed) {
                try {
                    restoreAvailabilityRoot(connection, original);
                } catch (SQLException e) {
                    var error = new IllegalStateException("Could not restore the isolated ERP availability root", e);
                    if (failure == null) {
                        throw error;
                    }
                    failure.addSuppressed(error);
                }
            }
        }
    }

    private AvailabilityRoot readAvailabilityRoot(Connection connection) {
        try {
            if (!connection.getAutoCommit()) {
                throw new IllegalStateException("Availability root experiment requires an auto-commit JDBC connection");
            }
            try (PreparedStatement query = connection.prepareStatement("""
                    SELECT id, value::text FROM app_config
                    WHERE name = 'order_availability_root_storage' AND username IS NULL
                    """); ResultSet rows = query.executeQuery()) {
                if (!rows.next()) return null;
                var original = new AvailabilityRoot(rows.getLong("id"), rows.getString("value"));
                if (rows.next()) {
                    throw new IllegalStateException("More than one global order availability root is configured");
                }
                return original;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not read the isolated ERP availability root", e);
        }
    }

    private void restoreAvailabilityRoot(Connection connection, AvailabilityRoot original) throws SQLException {
        try (PreparedStatement insert = connection.prepareStatement("""
                INSERT INTO app_config (id, name, value, username)
                VALUES (?, 'order_availability_root_storage', ?::jsonb, NULL)
                """)) {
            insert.setLong(1, original.id());
            insert.setString(2, original.value());
            insert.executeUpdate();
        }
    }

    private record AvailabilityRoot(long id, String value) {
    }

    @Step("API: POST create order")
    public OrderResponse createOrder(UserRole role, OrderRequest request) {
        Response response = apiExecutor.execute(ApiEndpointDefinition.ORDER_POST_CREATE, role, request);
        validateSuccess(response, "Create order");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_POST_CREATE);
        OrderResponse order = response.as(OrderResponse.class);
        trackOrder(order.getId());
        return order;
    }

    @Step("API: POST create order (requester storage + single line)")
    public OrderResponse createOrder(UserRole role, Long storageId, Long resourceId, double quantity) {
        return createOrder(role, OrderDataFactory.buildOrderRequest(storageId, resourceId, quantity));
    }

    @Step("API: POST create order from shared context")
    public OrderResponse createOrder(UserRole role) {
        Long storageId = requireRequesterStorageId();
        Long resourceId = requireResourceId();
        return createOrder(role, storageId, resourceId, 5.0);
    }

    @Step("API: PUT take order {orderId} to work")
    public OrderResponse takeToWork(UserRole role, Long orderId, Long requesterStorageId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_PUT_TAKE_TO_WORK,
                role,
                null,
                orderId,
                requesterStorageId);
        validateSuccess(response, "Take order to work");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_PUT_TAKE_TO_WORK);
        return response.as(OrderResponse.class);
    }

    @Step("API: GET gathering location candidates for order {orderId}")
    public List<SimpleEntityResponse> getGatheringLocations(UserRole role, Long orderId, Long requesterStorageId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_GET_GATHERING_LOCATIONS,
                role,
                null,
                orderId,
                requesterStorageId);
        validateSuccess(response, "Get gathering locations");
        List<SimpleEntityResponse> locations = response.jsonPath().getList("", SimpleEntityResponse.class);
        return locations == null ? List.of() : locations;
    }

    @Step("Знайти створену для тесту локацію збору замовлення {orderId}")
    public Long resolveGatheringStorageId(UserRole manager, Long orderId, Long requesterStorageId) {
        List<Long> candidateIds = getGatheringLocations(manager, orderId, requesterStorageId).stream()
                .map(SimpleEntityResponse::getId)
                .toList();
        Long expectedId = testContext.get(ContextKey.ORDER_GATHERING_STORAGE_ID);
        if (expectedId == null) {
            expectedId = ConfigProvider.getOrderGatheringStorageId();
        }
        if (expectedId.equals(requesterStorageId) || !candidateIds.contains(expectedId)) {
            throw new IllegalStateException("Created gathering location " + expectedId + " is unavailable for order "
                    + orderId + "; requester=" + requesterStorageId + "; candidates=" + candidateIds);
        }
        return expectedId;
    }

    @Step("API: PUT set gathering storage for order {orderId}")
    public OrderResponse setGathering(UserRole role,
                                      Long orderId,
                                      Long requesterStorageId,
                                      Long gatheringStorageId) {
        GatheringStorageRequest request = OrderDataFactory.buildGatheringStorageRequest(gatheringStorageId);
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_PUT_GATHERING_STORAGE,
                role,
                request,
                orderId,
                requesterStorageId);
        validateSuccess(response, "Set order gathering storage");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_PUT_GATHERING_STORAGE);
        testContext.set(ContextKey.ORDER_GATHERING_STORAGE_ID, gatheringStorageId);
        return response.as(OrderResponse.class);
    }

    @Step("API: POST book resource for order {orderId}")
    public BookingResponse book(UserRole role,
                                Long orderId,
                                Long requesterStorageId,
                                BookingRequest request) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_POST_BOOKING,
                role,
                request,
                orderId,
                requesterStorageId);
        validateSuccess(response, "Book order resource");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_POST_BOOKING);
        BookingResponse booking = response.as(BookingResponse.class);
        testContext.set(ContextKey.ORDER_BOOKING_ID, booking.getId());
        return booking;
    }

    @Step("API: POST book resource for order {orderId}")
    public BookingResponse book(UserRole role,
                                Long orderId,
                                Long requesterStorageId,
                                Long resourceId,
                                double amount) {
        return book(role, orderId, requesterStorageId,
                OrderDataFactory.buildBookingRequest(resourceId, amount));
    }

    @Step("API: DELETE release booking {bookingId} for order {orderId}")
    public void releaseBooking(UserRole role,
                               Long orderId,
                               Long bookingId,
                               Long requesterStorageId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_DELETE_BOOKING,
                role,
                null,
                orderId,
                bookingId,
                requesterStorageId);
        validateSuccess(response, "Release order booking");
    }

    @Step("API: PUT set prepared={prepared} for booking {bookingId}")
    public BookingResponse setPrepared(UserRole role,
                                       Long orderId,
                                       Long bookingId,
                                       boolean prepared) {
        PreparedRequest request = OrderDataFactory.buildPreparedRequest(prepared);
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_PUT_BOOKING_PREPARED,
                role,
                request,
                orderId,
                bookingId);
        validateSuccess(response, "Set booking prepared");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_PUT_BOOKING_PREPARED);
        return response.as(BookingResponse.class);
    }

    @Step("API: PUT set prepared={prepared} for all bookings")
    public List<BookingResponse> setAllPrepared(UserRole role, Long orderId, boolean prepared) {
        PreparedRequest request = OrderDataFactory.buildPreparedRequest(prepared);
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_PUT_BOOKINGS_PREPARED,
                role,
                request,
                orderId);
        validateSuccess(response, "Set all bookings prepared");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_PUT_BOOKINGS_PREPARED);
        return response.jsonPath().getList("", BookingResponse.class);
    }

    @Step("API: PUT mark order {orderId} ready to deliver")
    public OrderResponse markReadyToDeliver(UserRole role, Long orderId, Long requesterStorageId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_PUT_READY_TO_DELIVER,
                role,
                null,
                orderId,
                requesterStorageId);
        validateSuccess(response, "Mark order ready to deliver");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_PUT_READY_TO_DELIVER);
        return response.as(OrderResponse.class);
    }

    @Step("API: PUT mark order {orderId} done")
    public OrderResponse markDone(UserRole role, Long orderId, Long requesterStorageId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_PUT_MARK_DONE,
                role,
                OrderDataFactory.buildCommentRequest("Завершення тестового замовлення"),
                orderId,
                requesterStorageId);
        validateSuccess(response, "Mark order done");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_PUT_MARK_DONE);
        return response.as(OrderResponse.class);
    }

    @Step("API: PUT cancel order {orderId}")
    public OrderResponse cancel(UserRole role, Long orderId, Long requesterStorageId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_PUT_CANCEL,
                role,
                OrderDataFactory.buildCommentRequest("Скасування тестового замовлення"),
                orderId,
                requesterStorageId);
        validateSuccess(response, "Cancel order");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_PUT_CANCEL);
        return response.as(OrderResponse.class);
    }

    /**
     * Cancels this suite's open orders on the given storages so ACTIVE booking holds
     * do not pollute shared gathering stock between tests.
     */
    @Step("Clear IN_PROGRESS/READY_TO_DELIVER orders (release holds) on storages {storageIds}")
    public void clearInProgressOrders(UserRole manager, Long... storageIds) {
        if (storageIds == null) {
            return;
        }
        for (Long storageId : storageIds) {
            if (storageId == null) {
                continue;
            }
            int pageNumber = 0;
            int scanPage = 0;
            int cancelledOnStorage = 0;
            while (pageNumber < 20) {
                int cancelledBeforePage = cancelledOnStorage;
                Response response = apiExecutor.executeWithQueryParams(
                        ApiEndpointDefinition.ORDER_GET_PAGE,
                        manager,
                        Map.of(
                                "storageIds", storageId,
                                "states", List.of("IN_PROGRESS", "READY_TO_DELIVER"),
                                "page", scanPage,
                                "size", 100));
                if (response.statusCode() != 200) {
                    log.warn("Skip hold cleanup for storage {}: GET orders status={}",
                            storageId, response.statusCode());
                    break;
                }
                PagedOrderResponse page = response.as(PagedOrderResponse.class);
                List<OrderResponse> content = page.getContent() == null ? List.of() : page.getContent();
                if (content.isEmpty()) {
                    break;
                }
                for (OrderResponse order : content) {
                    if (!apiExecutor.getArtifactRegistry().owns(TestArtifactRegistry.Kind.ORDER, order.getId())) {
                        continue;
                    }
                    Long cancelStorageId = order.getStorage() != null && order.getStorage().getId() != null
                            ? order.getStorage().getId()
                            : storageId;
                    releaseActiveBookingsQuietly(manager, order.getId(), cancelStorageId);
                    try {
                        Response cancelResponse = apiExecutor.execute(
                                ApiEndpointDefinition.ORDER_PUT_CANCEL,
                                manager,
                                OrderDataFactory.buildCommentRequest("Прибирання тестового замовлення"),
                                order.getId(),
                                cancelStorageId);
                        if (cancelResponse.statusCode() >= 400) {
                            log.warn("Could not cancel order {} on storage {}: status={} body={}",
                                    order.getId(), cancelStorageId, cancelResponse.statusCode(),
                                    cancelResponse.body().asString());
                        } else {
                            cancelledOnStorage++;
                            log.info("Cancelled open order {} (state={}, storage={}) to clear holds",
                                    order.getId(), order.getState(), cancelStorageId);
                        }
                    } catch (Exception e) {
                        log.warn("Could not cancel order {}: {}", order.getId(), e.getMessage());
                    }
                }
                if (cancelledOnStorage == cancelledBeforePage) {
                    log.debug("No owned orders cancelled on storage {} ({} entries); advancing page",
                            storageId, content.size());
                    scanPage++;
                }
                if (content.size() < 100) {
                    break;
                }
                pageNumber++;
                if (cancelledOnStorage > 500) {
                    log.warn("Stop hold cleanup for storage {} after {} cancels", storageId, cancelledOnStorage);
                    break;
                }
            }
        }
    }

    private void releaseActiveBookingsQuietly(UserRole manager, Long orderId, Long requesterStorageId) {
        try {
            Response response = apiExecutor.execute(
                    ApiEndpointDefinition.ORDER_GET_BOOKINGS, manager, null, orderId);
            if (response.statusCode() != 200) {
                return;
            }
            List<BookingResponse> bookings = response.jsonPath().getList("", BookingResponse.class);
            if (bookings == null) {
                return;
            }
            for (BookingResponse booking : bookings) {
                if (booking.getId() == null || booking.getState() != BookingState.ACTIVE) {
                    continue;
                }
                apiExecutor.execute(
                        ApiEndpointDefinition.ORDER_DELETE_BOOKING,
                        manager,
                        null,
                        orderId,
                        booking.getId(),
                        requesterStorageId);
            }
        } catch (Exception e) {
            log.debug("Could not release bookings for order {}: {}", orderId, e.getMessage());
        }
    }

    @Step("API: POST ship order {orderId} via relocation send")
    public RelocationResponse shipOrder(UserRole role,
                                        Long orderId,
                                        Long gatheringStorageId,
                                        Long requesterStorageId,
                                        Long resourceId,
                                        double amount) {
        RelocationOutputRequest request = OrderDataFactory.buildShipRequest(
                orderId, gatheringStorageId, requesterStorageId, resourceId, amount);
        Response response = apiExecutor.execute(ApiEndpointDefinition.RELOCATION_POST_SEND, role, request);
        validateSuccess(response, "Ship order via relocation send");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RELOCATION_POST_SEND);
        return response.as(RelocationResponse.class);
    }

    @Step("API: GET order {orderId}")
    public OrderResponse getById(UserRole role, Long orderId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_GET_BY_ID, role, null, orderId);
        validateSuccess(response, "Get order by id");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_GET_BY_ID);
        return response.as(OrderResponse.class);
    }

    @Step("API: GET orders page for storage {storageId}")
    public PagedOrderResponse getPage(UserRole role, Long storageId) {
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.ORDER_GET_PAGE,
                role,
                Map.of("storageIds", storageId, "page", 0, "size", 50));
        validateSuccess(response, "Get orders page");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_GET_PAGE);
        return response.as(PagedOrderResponse.class);
    }

    @Step("API: POST add comment to order {orderId}")
    public OrderCommentResponse addComment(UserRole role, Long orderId, String text) {
        OrderCommentRequest request = OrderDataFactory.buildCommentRequest(text);
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_POST_COMMENT, role, request, orderId);
        validateSuccess(response, "Add order comment");
        return response.as(OrderCommentResponse.class);
    }

    @Step("API: PUT update order {orderId}")
    public OrderResponse updateOrder(UserRole role, Long orderId, OrderRequest request) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_PUT_UPDATE, role, request, orderId);
        validateSuccess(response, "Update order");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.ORDER_PUT_UPDATE);
        return response.as(OrderResponse.class);
    }

    @Step("API: GET bookings for order {orderId}")
    public List<BookingResponse> getBookings(UserRole role, Long orderId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_GET_BOOKINGS, role, null, orderId);
        validateSuccess(response, "Get order bookings");
        List<BookingResponse> bookings = response.jsonPath().getList("", BookingResponse.class);
        return bookings == null ? List.of() : bookings;
    }

    @Step("API: GET availability for order {orderId}")
    public List<OrderAvailabilityResponse> getAvailability(UserRole role,
                                                         Long orderId,
                                                         Long requesterStorageId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_GET_AVAILABILITY,
                role,
                null,
                orderId,
                requesterStorageId);
        validateSuccess(response, "Get order availability");
        List<OrderAvailabilityResponse> availability = response.jsonPath().getList("", OrderAvailabilityResponse.class);
        return availability == null ? List.of() : availability;
    }

    @Step("API: GET comments for order {orderId}")
    public List<OrderCommentResponse> getComments(UserRole role, Long orderId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_GET_COMMENTS, role, null, orderId);
        validateSuccess(response, "Get order comments");
        List<OrderCommentResponse> comments = response.jsonPath().getList("", OrderCommentResponse.class);
        return comments == null ? List.of() : comments;
    }

    @Step("API: POST mark comments read for order {orderId}")
    public void markCommentsRead(UserRole role, Long orderId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_POST_COMMENTS_READ, role, null, orderId);
        validateSuccess(response, "Mark order comments read");
    }

    /**
     * Create as {@code requester}, then Admin manages lifecycle: take-to-work + set gathering.
     * Product model: Owner has create/update; only Administrator has {@code order::manage}.
     */
    @Step("Prepare IN_PROGRESS order with gathering (requester creates, ADMIN manages)")
    public OrderResponse prepareInProgressWithGathering(UserRole requester) {
        return prepareInProgressWithGathering(requester, UserRole.ADMIN);
    }

    @Step("Prepare IN_PROGRESS order with gathering (requester={requester}, manager={manager})")
    public OrderResponse prepareInProgressWithGathering(UserRole requester, UserRole manager) {
        return prepareInProgressWithGathering(requester, manager, 5.0);
    }

    @Step("Prepare IN_PROGRESS order qty={quantity} with gathering (requester={requester}, manager={manager})")
    public OrderResponse prepareInProgressWithGathering(UserRole requester,
                                                        UserRole manager,
                                                        double quantity) {
        Long requesterId = requireRequesterStorageId();
        Long resourceId = requireResourceId();
        OrderResponse order = createOrder(requester, requesterId, resourceId, quantity);
        order = takeToWork(manager, order.getId(), requesterId);
        Long gatheringId = resolveGatheringStorageId(manager, order.getId(), requesterId);
        relocationFixture.ensureStock(gatheringId, resourceId, DEFAULT_SEED_STOCK);
        return setGathering(manager, order.getId(), requesterId, gatheringId);
    }

    private void trackOrder(Long orderId) {
        if (orderId == null) {
            return;
        }
        testContext.set(ContextKey.ORDER_ID, orderId);
        testContext.set(ContextKey.SHARED_ORDER_ID, orderId);
        if (createdOrderRegistrar != null) {
            createdOrderRegistrar.accept(orderId);
        }
    }

    /**
     * Requester is a suite-owned location created through the admin API.
     */
    @Step("Resolve requester UNIT (підрозділ) for orders")
    public Long resolveRequesterUnitStorageId() {
        return requireUnitStorageId(new StorageFixture(testContext, apiExecutor),
                ConfigProvider.getOrderRequesterStorageId());
    }

    private static boolean supportsOrders(StorageResponse storage) {
        return storage.getFeatures() != null && storage.getFeatures().contains(LocationFeature.ORDERS);
    }

    private Long requireUnitStorageId(StorageFixture storageFixture, Long storageId) {
        StorageResponse current = storageFixture.getById(UserRole.ADMIN, storageId);
        for (int depth = 0; depth < 8 && current != null; depth++) {
            if (supportsOrders(current)) {
                log.info("Order requester UNIT id={} name={}", current.getId(), current.getName());
                return current.getId();
            }
            if (current.getParent() == null || current.getParent().getId() == null) {
                break;
            }
            current = storageFixture.getById(UserRole.ADMIN, current.getParent().getId());
        }
        throw new IllegalStateException(
                "Order requester must be a UNIT (підрозділ); storage " + storageId
                        + " has no ORDERS capability on itself or its parents.");
    }

    private Long requireRequesterStorageId() {
        Long storageId = testContext.get(ContextKey.ORDER_REQUESTER_STORAGE_ID);
        if (storageId == null) {
            storageId = testContext.get(ContextKey.PRIMARY_TEST_LOCATION_ID);
        }
        if (storageId == null) {
            throw new IllegalStateException("Requester storage id is not set in test context");
        }
        return storageId;
    }

    private Long requireResourceId() {
        Long resourceId = testContext.get(ContextKey.ORDER_RESOURCE_ID);
        if (resourceId == null) {
            resourceId = testContext.get(ContextKey.SHARED_RESOURCE_ID);
        }
        if (resourceId == null) {
            throw new IllegalStateException("Order resource id is not set in test context");
        }
        return resourceId;
    }
}
