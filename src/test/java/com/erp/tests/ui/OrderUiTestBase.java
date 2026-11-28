package com.erp.tests.ui;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.BookingState;
import com.erp.enums.BusinessRole;
import com.erp.enums.LocationProfile;
import com.erp.enums.OrderState;
import com.erp.enums.UserRole;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.LocationProfileFixture;
import com.erp.fixtures.OrderFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.TestArtifactRegistry;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.BookingResponse;
import com.erp.models.response.OrderResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.UserMeResponse;
import com.erp.test_context.ContextKey;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.PollUtils;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
abstract class OrderUiTestBase extends BaseUITest {

    /** Fresh location head on the dynamically created requester location. */
    protected static final UserRole REQUESTER = UserRole.UNIT_ANALYST;
    /** Owner of a test location outside the requester and gathering scopes. */
    protected static final UserRole OUTSIDER = UserRole.PRIMARY_LOCATION_OWNER;
    /** System admin for cross-module arrange steps. */
    protected static final UserRole MANAGER = UserRole.ADMIN;
    /** Fresh location head on the dynamically created gathering STORAGE. */
    protected static final UserRole GATHERER = UserRole.ORDER_GATHERER;
    protected static final double DEFAULT_SEED_STOCK = 200.0;
    private static final double DEFAULT_ORDER_QTY = 5.0;

    protected OrderFixture orderFixture;
    protected RelocationFixture relocationFixture;
    protected StorageFixture storageFixture;
    protected InventoryFixture inventoryFixture;

    protected long requesterStorageId;
    protected long gatheringStorageId;
    protected Long resourceId;
    protected String resourceName;
    protected List<ResourceResponse> sharedResources;
    protected String requesterStorageName;
    protected String gatheringStorageName;
    private Long primaryGatheringStorageId;
    private LocationProfileFixture locationProfiles;
    private UserFixture userFixture;
    private UserFixture.BusinessActor requesterActor;
    private UserFixture.BusinessActor gathererActor;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        orderFixture = new OrderFixture(testContext, apiExecutor);
        relocationFixture = orderFixture.relocation();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        locationProfiles = new LocationProfileFixture(testContext, apiExecutor);
        userFixture = new UserFixture(testContext, apiExecutor);
        long availabilityRootId = ConfigProvider.getOrderAvailabilityRootStorageId();
        if (availabilityRootId <= 0) {
            throw new IllegalStateException("Dynamic order gathering needs order.availability.root.storage.id");
        }
        StorageResponse createdRequester = locationProfiles.create(LocationProfile.BATTALION_UNIT, 1)
                .locations().getFirst();
        StorageResponse createdGathering = storageFixture.createOrderHubStorage(
                availabilityRootId, "ord-ui-gathering-");
        StorageResponse requester = storageFixture.getById(UserRole.ADMIN, createdRequester.getId());
        StorageResponse gathering = storageFixture.getById(UserRole.ADMIN, createdGathering.getId());
        requesterStorageId = requester.getId();
        gatheringStorageId = gathering.getId();
        primaryGatheringStorageId = gatheringStorageId;
        requesterStorageName = requester.getName();
        gatheringStorageName = gathering.getName();

        ResourceFixture resources = new ResourceFixture(testContext, apiExecutor);
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        sharedResources = resources.getPage(UserRole.ADMIN, true, null).stream()
                .filter(candidate -> candidate.getId() != null && candidate.getId() > 0
                        && candidate.getName() != null && !candidate.getName().isBlank()
                        && candidate.getUnit() != null && candidate.getCategory() != null)
                .limit(requiredResourceCount())
                .toList();
        if (sharedResources.size() < requiredResourceCount()) {
            throw new IllegalStateException("Need " + requiredResourceCount()
                    + " active catalog resources for UI order fixture, found " + sharedResources.size());
        }
        ResourceResponse resource = sharedResources.getFirst();
        resourceId = resource.getId();
        resourceName = resource.getName();
        for (ResourceResponse availableResource : sharedResources) {
            seedSelectableRequesterResource(availableResource.getId());
        }
        testContext.set(ContextKey.ORDER_REQUESTER_STORAGE_ID, requesterStorageId);
        testContext.set(ContextKey.ORDER_GATHERING_STORAGE_ID, gatheringStorageId);
        testContext.set(ContextKey.ORDER_RESOURCE_ID, resourceId);
        testContext.set(ContextKey.SHARED_AVAILABLE_RESOURCES, sharedResources);
        testContext.set(ContextKey.SHARED_RESOURCE_ID, resourceId);
        testContext.set(ContextKey.SHARED_RESOURCE, resource);

        requesterActor = userFixture.createBusinessActor(
                getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER, List.of(requester));
        apiExecutor.setSessionForRole(REQUESTER, requesterActor.username(), requesterActor.password());
        orderFixture.assertAuthorAccess(requesterActor.userId(), requesterStorageId);
        gathererActor = userFixture.createBusinessActor(
                getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER, List.of(gathering));
        apiExecutor.setSessionForRole(GATHERER, gathererActor.username(), gathererActor.password());
        UserMeResponse requesterMe = userFixture.getMe(REQUESTER);
        assertThat(requesterMe.hasOrderCreateOn(requesterStorageId)).isTrue();
        assertThat(resources.getPageForStorage(REQUESTER, requesterStorageId, resourceName))
                .extracting(ResourceResponse::getId).contains(resourceId);
        UserMeResponse gathererMe = userFixture.getMe(GATHERER);
        assertThat(gathererMe.getGrants().stream()
                .filter(grant -> grant.getStorage() != null
                        && gatheringStorageId == grant.getStorage().getId())
                .map(grant -> grant.getName()).toList())
                .containsExactly("Керівник локації");
    }

    /** Most UI order classes need one catalog resource; multi-line cases override this. */
    protected int requiredResourceCount() {
        return 1;
    }

    @AfterClass(alwaysRun = true)
    public void cleanupDynamicOrderUiContext() {
        if (TestArtifactCleanup.shouldSkipApiCleanup()) {
            log.info("Skipping dynamic order UI context cleanup because API cleanup is disabled");
            return;
        }
        cleanupCreatedOrders();
        apiExecutor.restoreDefaultSessionForRole(REQUESTER);
        apiExecutor.restoreDefaultSessionForRole(GATHERER);
        if (userFixture != null) {
            userFixture.deactivateTrackedUsers();
        }
        if (storageFixture != null && primaryGatheringStorageId != null
                && !storageFixture.archiveStorage(UserRole.ADMIN, primaryGatheringStorageId)) {
            log.warn("Could not archive dynamic UI gathering STORAGE {}", primaryGatheringStorageId);
        }
        if (locationProfiles != null) {
            locationProfiles.cleanup();
        }
    }

    private void cleanupCreatedOrders() {
        if (orderFixture == null || requesterStorageId == 0) {
            return;
        }
        for (Long orderId : apiExecutor.getArtifactRegistry().pendingIds(TestArtifactRegistry.Kind.ORDER)) {
            try {
                Response response = apiExecutor.execute(
                        ApiEndpointDefinition.ORDER_GET_BY_ID, MANAGER, null, orderId);
                if (response.statusCode() != 200) {
                    continue;
                }
                OrderResponse order = response.as(OrderResponse.class);
                if (order.getStorage() == null
                        || requesterStorageId != order.getStorage().getId()
                        || order.getState() == OrderState.DONE
                        || order.getState() == OrderState.CANCELLED) {
                    continue;
                }
                for (BookingResponse booking : orderFixture.getBookings(MANAGER, orderId)) {
                    if (booking.getId() != null && booking.getState() == BookingState.ACTIVE) {
                        orderFixture.releaseBooking(MANAGER, orderId, booking.getId(), requesterStorageId);
                    }
                }
                orderFixture.cancel(MANAGER, orderId, requesterStorageId);
            } catch (RuntimeException e) {
                log.warn("Could not clean dynamic UI order {}: {}", orderId, e.getMessage());
            }
        }
    }

    @BeforeMethod
    public void ensureGatheringStock() {
        requireOrderUiContext();
        gatheringStorageId = primaryGatheringStorageId;
        testContext.set(ContextKey.ORDER_GATHERING_STORAGE_ID, primaryGatheringStorageId);
        orderFixture.clearInProgressOrders(MANAGER, gatheringStorageId, requesterStorageId);
        ensureStockFloor(gatheringStorageId, resourceId, DEFAULT_SEED_STOCK);
    }

    protected void seedSelectableRequesterResource(long testedResourceId) {
        inventoryFixture.resetResourceStock(requesterStorageId, testedResourceId, 0.0, MANAGER);
        assertThat(inventoryFixture.findItemIncludingZero(requesterStorageId, testedResourceId, MANAGER))
                .as("Persisted zero stock on requester for resource %s", testedResourceId)
                .isNotNull()
                .satisfies(item -> assertThat(item.getAmount()).isZero());
    }

    protected void ensureStockFloor(long storageId, long testedResourceId, double floor) {
        if (inventoryFixture.getResourceStock(storageId, testedResourceId, MANAGER) < floor) {
            inventoryFixture.resetResourceStock(storageId, testedResourceId, floor, MANAGER);
            PollUtils.waitUntilTrue(
                    () -> inventoryFixture.getResourceStock(storageId, testedResourceId, MANAGER) >= floor,
                    15_000, "Stock floor for owned order location " + storageId + " resource " + testedResourceId);
        }
    }

    protected void injectRoleSession(UserRole role, long selectedStorageId) {
        injectRoleSession(role, Long.valueOf(selectedStorageId));
    }

    protected void injectRoleSession(UserRole role, Long selectedStorageId) {
        requireOrderUiContext();
        Map<String, String> cookies = orderRoleSession(role);
        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];
        injectSessionCookies(cookies, domain);
        injectWorkspaceView(orderRoleUsername(role),
                selectedStorageId == null ? "all" : selectedStorageId);
    }

    protected Map<String, String> orderRoleSession(UserRole role) {
        requireOrderUiContext();
        return cachedSessionCookies(role);
    }

    protected String orderRoleUsername(UserRole role) {
        return apiExecutor.usernameForRole(role);
    }

    protected void requireOrderUiContext() {
        if (primaryGatheringStorageId == null || requesterStorageId <= 0 || resourceId == null
                || requesterActor == null || gathererActor == null) {
            throw new SkipException("Dynamic order UI context was not created; see @BeforeClass failure");
        }
    }

    protected void reopenPageWithSession(UserRole role, long selectedStorageId) {
        reopenPageWithSession(role, Long.valueOf(selectedStorageId));
    }

    protected void reopenPageWithSession(UserRole role, Long selectedStorageId) {
        if (page != null) {
            try {
                page.close();
            } catch (Exception e) {
                log.debug("Could not close page before session reinject: {}", e.getMessage());
            }
        }
        injectRoleSession(role, selectedStorageId);
        page = browserContext.newPage();
        int timeoutMs = ConfigProvider.getUiTimeoutSeconds() * 1000;
        page.setDefaultTimeout(timeoutMs);
        page.setDefaultNavigationTimeout(timeoutMs);
    }

    /** Dynamic requester location-head session — create / view own orders. */
    protected void loginAsOwner() {
        reopenPageWithSession(REQUESTER, requesterStorageId);
    }

    /** Admin session on requester storage — manage lifecycle (take-to-work, booking, send). */
    protected void loginAsAdmin() {
        reopenPageWithSession(MANAGER, requesterStorageId);
    }

    /** Admin session in «Всі локації» workspace. */
    protected void loginAsAdminAllLocations() {
        reopenPageWithSession(MANAGER, null);
    }

    /** Fresh location head on the assigned gathering storage. */
    protected void loginAsGatherer() {
        reopenPageWithSession(GATHERER, gatheringStorageId);
    }

    /** Reopen the browser with a dynamically created actor instead of an enum-backed account. */
    protected void loginAsActor(UserFixture.BusinessActor actor, long selectedStorageId) {
        if (page != null) {
            try {
                page.close();
            } catch (Exception e) {
                log.debug("Could not close page before actor reinject: {}", e.getMessage());
            }
        }
        Map<String, String> cookies = authService.getSessionForUser(actor.username(), actor.password());
        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];
        injectSessionCookies(cookies, domain);
        injectWorkspaceView(actor.username(), selectedStorageId);
        page = browserContext.newPage();
        int timeoutMs = ConfigProvider.getUiTimeoutSeconds() * 1000;
        page.setDefaultTimeout(timeoutMs);
        page.setDefaultNavigationTimeout(timeoutMs);
    }

    protected void syncGatheringFromContext() {
        Long resolved = testContext.get(ContextKey.ORDER_GATHERING_STORAGE_ID);
        if (resolved == null || resolved == gatheringStorageId) {
            return;
        }
        gatheringStorageId = resolved;
        gatheringStorageName = storageFixture.getNames(UserRole.ADMIN, true, null, gatheringStorageId)
                .getFirst()
                .getName();
        ensureStockFloor(gatheringStorageId, resourceId, DEFAULT_SEED_STOCK);
    }

    protected OrderResponse prepareManagedInProgressUi() {
        return prepareManagedInProgressUi(DEFAULT_ORDER_QTY);
    }

    protected OrderResponse prepareManagedInProgressUi(double quantity) {
        OrderResponse order = orderFixture.createOrder(REQUESTER, requesterStorageId, resourceId, quantity);
        order = orderFixture.takeToWork(MANAGER, order.getId(), requesterStorageId);
        Long gathering = orderFixture.resolveGatheringStorageId(MANAGER, order.getId(), requesterStorageId);
        OrderResponse prepared = orderFixture.setGathering(MANAGER, order.getId(), requesterStorageId, gathering);
        syncGatheringFromContext();
        return prepared;
    }
}
