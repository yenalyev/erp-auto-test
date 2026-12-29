package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.data.factories.user.UserDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.enums.UserRole;
import com.erp.utils.config.ConfigProvider;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.*;
import com.erp.models.request.AccessGrantRequest;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.helpers.PollUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.Consumer;

import static com.erp.api.endpoints.ApiEndpointDefinition.NOTIFICATION_SUBSCRIPTION_GET_PAGE;
import static com.erp.api.endpoints.ApiEndpointDefinition.ACCESS_POST_USER_GRANTS;
import static org.assertj.core.api.Assertions.assertThat;

/** Isolated locations and new accounts; never creates a notification subscription. */
public class ServiceAutoSubscriptionFixture extends BaseFixture {
    public static final String SUBSYSTEM = "equipment_service_request";
    public static final String SERVICE_MANAGER_ROLE = "Менеджер служби";
    public static final Set<String> SERVICE_CODES = Set.of(
            "equipment_service_request_created", "equipment_service_request_cancelled",
            "equipment_service_request_accepted", "equipment_service_request_rejected",
            "equipment_service_request_comment", "equipment_service_request_comment_location");
    public final StorageFixture storages;
    public final UserFixture users;
    public final AccessFixture access;
    public final NotificationFixture notifications;
    public StorageResponse parent, serviceA, serviceB, physical;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<String> actors = new ArrayList<>();
    private final Set<UserRole> bindings = new LinkedHashSet<>();
    private final Map<UserRole, List<NotificationSubscriptionResponse>> firstLoginSnapshots = new EnumMap<>(UserRole.class);

    public ServiceAutoSubscriptionFixture(TestContext context, ApiExecutor api) {
        super(context, api);
        storages = new StorageFixture(context, api);
        users = new UserFixture(context, api);
        access = new AccessFixture(context, api);
        notifications = new NotificationFixture(context, api);
    }

    @Step("Arrange owned parent, two services and a physical control location")
    public void prepare() {
        parent = storages.createRootStorage("auto-sub-parent"); locations.add(parent);
        serviceA = service("auto-sub-A");
        serviceB = service("auto-sub-B");
        physical = storages.createChildStorage(parent.getId(), "auto-sub-control"); locations.add(physical);
    }

    private StorageResponse service(String prefix) {
        var result = storages.createStorage(StorageDataFactory.childStorage(parent.getId(), prefix)
                .features(Set.of(LocationFeature.SERVICE, LocationFeature.EQUIPMENT, LocationFeature.RELOCATIONS)).build());
        locations.add(result);
        return result;
    }

    @Step("Grant named role {roleName} on owned location {locationId}")
    public void grant(String userId, String roleName, Long locationId) {
        assertThat(locations).extracting(StorageResponse::getId).contains(locationId);
        access.ensureGrants(userId, List.of(roleName), List.of(), GrantScopeKind.LOCATION, locationId);
        var grants = access.grants(userId, false);
        assertThat(grants).anySatisfy(g -> {
            assertThat(g.getRole().getName()).isEqualTo(roleName);
            assertThat(g.getScopeKind()).isEqualTo(GrantScopeKind.LOCATION);
            assertThat(g.getStorage().getId()).isEqualTo(locationId);
            assertThat(g.getPermissionKey()).isNull();
        });
        evidence("Owned grants", grants);
    }

    @Step("Create login-capable owned user and bind API session")
    public UserFixture.BusinessActor loginCapableProfile(PlaywrightSessionProvider browser, UserRole slot) {
        var actor = users.createPermissionActor(browser, List.of(), List.of());
        actors.add(actor.userId());
        bind(actor, slot);
        return actor;
    }

    @Step("Create profile, assign named roles on owned services, then perform first browser login")
    public UserFixture.BusinessActor createBeforeFirstLogin(PlaywrightSessionProvider browser, UserRole slot,
                                                            Map<Long, List<String>> rolesByLocation) {
        return createBeforeFirstLogin(browser, slot, rolesByLocation, created -> { });
    }

    public UserFixture.BusinessActor createBeforeFirstLogin(PlaywrightSessionProvider browser, UserRole slot,
                                                            Map<Long, List<String>> rolesByLocation,
                                                            Consumer<UserModelResponse> beforeLogin) {
        return createBeforeFirstLogin(browser, slot, rolesByLocation, beforeLogin, false);
    }

    public UserFixture.BusinessActor createAndCaptureFirstLogin(PlaywrightSessionProvider browser, UserRole slot,
                                                                Map<Long, List<String>> rolesByLocation) {
        return createBeforeFirstLogin(browser, slot, rolesByLocation, created -> { }, true);
    }

    private UserFixture.BusinessActor createBeforeFirstLogin(PlaywrightSessionProvider browser, UserRole slot,
                                                              Map<Long, List<String>> rolesByLocation,
                                                              Consumer<UserModelResponse> beforeLogin, boolean captureFirstLogin) {
        String suffix = UUID.randomUUID().toString();
        String password = "Auto1!" + UUID.randomUUID();
        // Local Keycloak requires profile completion for generated accounts.
        String prefix = ConfigProvider.isIsolatedLocalWorker() ? "autotest-auto-sub-" : "auto-sub-";
        var request = UserDataFactory.testProfile(prefix + suffix).build();
        var user = users.createLoginCapableTestUser(request, browser, password, created -> {
            actors.add(created.getId());
            rolesByLocation.forEach((id, names) -> names.forEach(name -> grant(created.getId(), name, id)));
            evidence("Before first login", Map.of("userId", created.getId(), "webPushRecipientPresent",
                    notifications.findWebPushByCaption(UserRole.ADMIN, created.getUsername()) != null));
            beforeLogin.accept(created);
        });
        var actor = new UserFixture.BusinessActor(user.getId(), user.getUsername(), password, null,
                List.copyOf(rolesByLocation.keySet()));
        if (captureFirstLogin) {
            var recipient = PollUtils.waitUntil(() -> notifications.findWebPushByCaption(UserRole.ADMIN, user.getUsername()),
                    Objects::nonNull, 20_000, "WEB_PUSH recipient after first login, before any API binding login");
            long until = System.nanoTime() + TimeUnit.SECONDS.toNanos(12);
            List<NotificationSubscriptionResponse> rows;
            do {
                rows = ownedSubscriptions(recipient).stream().filter(s -> s.getTemplateCode().startsWith(SUBSYSTEM)).toList();
                if (rows.size() == SERVICE_CODES.size()) break;
                try { Thread.sleep(300); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new IllegalStateException(e); }
            } while (System.nanoTime() < until);
            firstLoginSnapshots.put(slot, rows);
            evidence("Persisted subscriptions immediately after first login before API session binding " + slot, rows);
        }
        bind(actor, slot);
        return actor;
    }

    public List<NotificationSubscriptionResponse> firstLoginSubscriptions(UserRole slot) {
        return Objects.requireNonNull(firstLoginSnapshots.get(slot), "First-login persisted snapshot must be captured");
    }

    public void bind(UserFixture.BusinessActor actor, UserRole slot) {
        bindings.add(slot);
        apiExecutor.setSessionForRole(slot, actor.username(), actor.password());
    }

    @Step("Read persisted personal subscriptions as {slot}")
    public UserNotificationConfigResponse configuration(UserRole slot) {
        var result = notifications.getMyConfiguration(slot);
        evidence("Personal notification configuration " + slot, result);
        return result;
    }

    public UserNotificationConfigResponse recipientReady(UserRole slot) {
        return PollUtils.waitUntil(() -> notifications.getMyConfiguration(slot),
                c -> c.getRecipients().stream().anyMatch(r -> "WEB_PUSH".equals(r.type())),
                20_000, "New account WEB_PUSH recipient");
    }

    public List<NotificationUserSubscriptionResponse> serviceSubscriptions(UserNotificationConfigResponse config) {
        return config.getSubscriptions().stream().filter(s -> s.getTemplateCode().startsWith(SUBSYSTEM)).toList();
    }

    @Step("Wait bounded time for automatic service subscriptions; return actual state for expected-behavior assertions")
    public UserNotificationConfigResponse awaitServiceSubscriptions(UserRole slot, Set<Long> expectedLocations) {
        long until = System.nanoTime() + TimeUnit.SECONDS.toNanos(12);
        UserNotificationConfigResponse last;
        do {
            last = notifications.getMyConfiguration(slot);
            var subs = serviceSubscriptions(last);
            if (subs.size() == SERVICE_CODES.size()
                    && subs.stream().map(NotificationUserSubscriptionResponse::getTemplateCode).collect(java.util.stream.Collectors.toSet()).equals(SERVICE_CODES)
                    && subs.stream().allMatch(s -> new HashSet<>(s.getStorages().stream().map(SimpleEntityResponse::getId).toList()).equals(expectedLocations))) break;
            try { Thread.sleep(300); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new IllegalStateException(e); }
        } while (System.nanoTime() < until);
        evidence("Automatic service subscriptions actual state " + slot, last);
        return last;
    }

    @Step("Repeat real browser login for the same newly created account")
    public void loginAgain(UserRole slot) {
        apiExecutor.evictSessionForRole(slot);
        apiExecutor.sessionCookies(slot);
    }

    @Step("Concurrent compatible role grants to two owned services for the same user")
    public void concurrentServiceHeadGrants(String userId) {
        var role = access.roleByName(SERVICE_MANAGER_ROLE);
        apiExecutor.sessionCookies(UserRole.ADMIN);
        var ready = new CountDownLatch(2);
        var start = new CountDownLatch(1);
        var pool = Executors.newFixedThreadPool(2);
        var jobs = new ArrayList<Future<Map<String, Object>>>();
        try {
            for (var service : List.of(serviceA, serviceB)) jobs.add(pool.submit(() -> {
                var body = AccessGrantRequest.builder().roleIds(List.of(role.getId())).permissionKeys(List.of())
                        .scopeKind(GrantScopeKind.LOCATION).storageId(service.getId()).comment("Owned auto-sub concurrent grant").build();
                ready.countDown();
                if (!start.await(10, TimeUnit.SECONDS)) throw new IllegalStateException("Grant start barrier timed out");
                long began = System.nanoTime();
                var response = apiExecutor.execute(ACCESS_POST_USER_GRANTS, UserRole.ADMIN, body, userId);
                long ended = System.nanoTime();
                return Map.<String, Object>of("storageId", service.getId(), "startedNs", began, "finishedNs", ended,
                        "status", response.statusCode(), "body", response.asString());
            }));
            assertThat(ready.await(10, TimeUnit.SECONDS)).isTrue();
            start.countDown();
            var results = new ArrayList<Map<String, Object>>();
            for (var job : jobs) results.add(job.get(45, TimeUnit.SECONDS));
            evidence("Concurrent role grant timings and responses", results);
            assertThat(results).allSatisfy(r -> assertThat(r.get("status")).isEqualTo(200));
            assertThat(Math.max((Long) results.get(0).get("startedNs"), (Long) results.get(1).get("startedNs")))
                    .as("Actual client HTTP intervals must overlap")
                    .isLessThan(Math.min((Long) results.get(0).get("finishedNs"), (Long) results.get(1).get("finishedNs")));
            assertThat(access.grants(userId, false)).hasSize(2).allSatisfy(g -> {
                assertThat(g.getRole().getName()).isEqualTo(SERVICE_MANAGER_ROLE);
                assertThat(g.getPermissionKey()).isNull();
            });
        } catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new IllegalStateException(e); }
        catch (ExecutionException | TimeoutException e) { throw new IllegalStateException(e); }
        finally { start.countDown(); pool.shutdownNow(); }
    }

    public static void evidence(String name, Object value) {
        try { Allure.addAttachment(name, "application/json", new ObjectMapper().writeValueAsString(value), ".json"); }
        catch (JsonProcessingException e) { throw new IllegalStateException(e); }
    }

    @Step("Cleanup owned users and locations; verify every deactivation with GET")
    public void cleanup() {
        List<Throwable> failures = new ArrayList<>();
        try {
            for (var recipient : notifications.getAllRecipients(UserRole.ADMIN)) {
                if (!actors.contains(recipient.getUserId())) continue;
                for (var subscription : ownedSubscriptions(recipient)) {
                    notifications.deleteSubscription(UserRole.ADMIN, recipient.getId(), subscription.getTemplateCode());
                }
                assertThat(ownedSubscriptions(recipient)).isEmpty();
                notifications.disableRecipient(UserRole.ADMIN, recipient.getId());
                assertThat(notifications.getRecipientById(UserRole.ADMIN, recipient.getId()).getState()).isEqualTo("DISABLED");
            }
        } catch (Throwable e) { failures.add(e); }
        try { users.deactivateTrackedUsers(); } catch (Throwable e) { failures.add(e); }
        for (var id : actors) {
            try { assertThat(users.getUser(UserRole.ADMIN, id).isEnabled()).as("Disabled owned user %s", id).isFalse(); }
            catch (Throwable e) { failures.add(e); }
        }
        try { storages.deactivateTrackedStorages(UserRole.ADMIN); } catch (Throwable e) { failures.add(e); }
        for (var location : locations) {
            try { assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).as("Archived owned location %s", location.getId()).isFalse(); }
            catch (Throwable e) { failures.add(e); }
        }
        bindings.forEach(apiExecutor::restoreDefaultSessionForRole);
        evidence("Owned cleanup readback", Map.of("users", actors, "locations", locations.stream().map(StorageResponse::getId).toList(), "failures", failures.stream().map(Throwable::toString).toList()));
        if (!failures.isEmpty()) {
            var failure = new AssertionError("Owned artifact cleanup failed"); failures.forEach(failure::addSuppressed); throw failure;
        }
    }

    private List<NotificationSubscriptionResponse> ownedSubscriptions(NotificationRecipientResponse recipient) {
        var response = apiExecutor.executeWithQueryParams(NOTIFICATION_SUBSCRIPTION_GET_PAGE, UserRole.ADMIN,
                Map.of("recipientName", recipient.getCaption(), "page", 0, "size", 200));
        validateSuccess(response, "Read owned subscriptions for cleanup");
        var page = response.as(PagedNotificationSubscriptionResponse.class);
        return page.getContent().stream().filter(s -> recipient.getId().equals(s.getRecipientId())).toList();
    }

    @Step("Independent ADMIN readback of the owned WEB_PUSH subscriptions")
    public List<NotificationSubscriptionResponse> administrativeSubscriptions(UserRole slot) {
        var config = notifications.getMyConfiguration(slot);
        var id = config.getRecipients().stream().filter(r -> "WEB_PUSH".equals(r.type()))
                .map(UserNotificationConfigResponse.Recipient::recipientId).findFirst().orElseThrow();
        var recipient = notifications.getRecipientById(UserRole.ADMIN, id);
        assertThat(actors).contains(recipient.getUserId());
        var rows = ownedSubscriptions(recipient).stream().filter(s -> s.getTemplateCode().startsWith(SUBSYSTEM)).toList();
        evidence("ADMIN owned WEB_PUSH service subscription readback", rows);
        return rows;
    }
}
