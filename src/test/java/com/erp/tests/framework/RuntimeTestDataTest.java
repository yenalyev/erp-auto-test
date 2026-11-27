package com.erp.tests.framework;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.enums.LocationFeature;
import com.erp.enums.MilUnitType;
import com.erp.enums.StorageRelation;
import com.erp.enums.UserRole;
import com.erp.fixtures.RuntimeIdentityFixture;
import com.erp.fixtures.TestArtifactRegistry;
import com.erp.models.request.StorageRequest;
import com.erp.utils.auth.AuthService;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.config.RuntimeTestData;
import io.restassured.builder.ResponseBuilder;
import io.restassured.http.Method;
import io.restassured.response.Response;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import static com.erp.utils.config.RuntimeTestData.Location.*;
import static org.assertj.core.api.Assertions.*;

public class RuntimeTestDataTest {
    @AfterMethod(alwaysRun = true)
    public void reset() { RuntimeTestData.reset(); }

    @Test
    public void legacyOverridesCannotSelectStandUsersOrLocations() {
        try (var properties = new FrameworkProperties(Map.of(
                "user.owner1.username", "forbidden-existing-user", "owner1.storage.id", "999999",
                "auth.username", "forbidden-existing-user", "auth.password", "forbidden-password"))) {
            var provisioner = new GeneratedData();
            RuntimeTestData.initialize(provisioner);
            assertThat(ConfigProvider.getAuthUsername()).isEqualTo(ConfigProvider.getAdminUsername());
            assertThat(ConfigProvider.getAuthPassword()).isEqualTo(ConfigProvider.getAdminPassword());
            assertThat(UserRole.PRIMARY_LOCATION_OWNER.getUsername()).startsWith("generated-")
                    .isEqualTo(RuntimeTestData.user(UserRole.PRIMARY_LOCATION_OWNER).username());
            assertThat(ConfigProvider.getPrimaryTestLocationId()).isNotEqualTo(999999);
            assertThat(UserRole.PRIMARY_LOCATION_OWNER.getStoreId()).isEqualTo("" + ConfigProvider.getPrimaryTestLocationId());
            assertThat(provisioner.users.get()).isEqualTo(1);
            assertThat(provisioner.locations.get()).isEqualTo(1);
        }
    }

    @Test
    public void packagedProfilesContainOnlyAdminApplicationCredentials() throws Exception {
        for (String profile : List.of("default", "dev", "staging", "local")) {
            var properties = new java.util.Properties();
            try (var input = getClass().getClassLoader().getResourceAsStream("config/" + profile + ".properties")) {
                assertThat(input).isNotNull();
                properties.load(new java.io.InputStreamReader(input, java.nio.charset.StandardCharsets.UTF_8));
            }
            assertThat(properties.stringPropertyNames()).noneMatch(key ->
                    key.startsWith("user.") && !key.startsWith("user.admin.")
                    || key.matches("(?:owner[123]|unit|location-mixed\\.ro2)\\.storage\\.id")
                    || key.startsWith("order.gathering.") || key.startsWith("order.requester.")
                    || key.equals("order.availability.root.storage.id") || key.equals("auth.username")
                    || key.equals("auth.password"));
        }
    }

    @Test
    public void missingSetupFailsBeforeAnyStandFallback() {
        assertThatThrownBy(ConfigProvider::getPrimaryTestLocationId).isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("admin-backed fixture");
        assertThatThrownBy(UserRole.PRIMARY_LOCATION_OWNER::getUsername).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(UserRole.ORDER_ADMIN::getUsername).isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Bind an ephemeral actor");
        assertThat(UserRole.ANONYMOUS.getUsername()).isEmpty();
        assertThat(ConfigProvider.getIncorrectStorageId()).isNegative();
    }

    @Test
    public void repeatedAndConcurrentAccessCreatesOneIdentityPerSlot() throws Exception {
        var provisioner = new GeneratedData();
        RuntimeTestData.initialize(provisioner);
        try (var workers = Executors.newFixedThreadPool(4)) {
            var tasks = java.util.stream.IntStream.range(0, 20)
                    .<java.util.concurrent.Callable<String>>mapToObj(i -> () ->
                            UserRole.SECONDARY_LOCATION_OWNER.getUsername() + ConfigProvider.getSecondaryTestLocationId()).toList();
            var results = workers.invokeAll(tasks);
            var identities = new java.util.HashSet<String>();
            for (var result : results) identities.add(result.get());
            assertThat(identities).hasSize(1);
        }
        assertThat(provisioner.users.get()).isEqualTo(1);
        assertThat(provisioner.locations.get()).isEqualTo(1);
        assertThat(provisioner.password.toString()).doesNotContain(provisioner.password.password());
    }

    @Test
    public void newSuiteDoesNotReusePreviousUsersOrLocationIds() {
        var provisioner = new GeneratedData();
        RuntimeTestData.initialize(provisioner);
        String username = UserRole.PRIMARY_LOCATION_OWNER.getUsername();
        long id = ConfigProvider.getPrimaryTestLocationId();
        RuntimeTestData.reset();
        RuntimeTestData.initialize(provisioner);
        assertThat(UserRole.PRIMARY_LOCATION_OWNER.getUsername()).isNotEqualTo(username);
        assertThat(ConfigProvider.getPrimaryTestLocationId()).isNotEqualTo(id);
    }

    @Test
    public void failedCreationIsNotCachedAsAUsableIdentity() {
        AtomicInteger attempts = new AtomicInteger();
        RuntimeTestData.initialize(new GeneratedData() {
            @Override public long createLocation(RuntimeTestData.Location location) {
                if (attempts.incrementAndGet() == 1) throw new IllegalStateException("create failed");
                return super.createLocation(location);
            }
        });
        assertThatThrownBy(ConfigProvider::getPrimaryTestLocationId).hasMessage("create failed");
        assertThat(ConfigProvider.getPrimaryTestLocationId()).isPositive();
        assertThat(attempts.get()).isEqualTo(2);
    }

    @Test
    public void locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation() {
        AtomicLong ids = new AtomicLong(8000);
        List<StorageRequest> requests = new ArrayList<>();
        List<Long> archived = new ArrayList<>();
        ApiExecutor api = new ApiExecutor(new SessionClient(), null) {
            @Override public Response execute(ApiEndpointDefinition endpoint, UserRole role,
                                               Object body, Object... pathParams) {
                assertThat(role).isEqualTo(UserRole.ADMIN);
                if (endpoint == ApiEndpointDefinition.APP_CONFIG_GET_ALL) {
                    return response(200, """
                            [{"name":"cukrarnia_storage","username":null,"value":[{"name":"storageId","values":["61001"]}]},
                             {"name":"order_availability_root_storage","username":null,"value":[{"name":"storageId","values":["61002"]}]}]
                            """);
                }
                if (endpoint == ApiEndpointDefinition.STORAGE_DELETE_DEACTIVATE) {
                    archived.add(Long.parseLong(pathParams[0].toString()));
                    return response(200, "{}");
                }
                assertThat(endpoint).isEqualTo(ApiEndpointDefinition.STORAGE_POST_CREATE);
                requests.add((StorageRequest) body);
                var response = response(200, "{\"id\":" + ids.incrementAndGet()
                        + ",\"name\":\"generated\"}");
                getArtifactRegistry().observeCreation(endpoint, response);
                return response;
            }

            @Override public Response executeWithQueryParams(ApiEndpointDefinition endpoint, UserRole role,
                                                              Map<String, ?> queryParams, Object... pathParams) {
                assertThat(endpoint).isEqualTo(ApiEndpointDefinition.STORAGE_INVENTORY_GET);
                assertThat(role).isEqualTo(UserRole.ADMIN);
                return response(200, """
                        {"content":[],"totalElements":0,"totalPages":0,"size":1000,"number":0}
                        """);
            }
        };
        var fixture = new RuntimeIdentityFixture(api, null);
        RuntimeTestData.initialize(fixture);
        assertThat(ConfigProvider.getPrimaryTestLocationId()).isEqualTo(8001);
        assertThat(ConfigProvider.getOrderRequesterStorageId()).isEqualTo(8002);
        assertThat(ConfigProvider.getOrderGatheringStorageId()).isEqualTo(8004);
        assertThat(RelocationStockSeeder.resolveSupplierStorageId()).isEqualTo(8005);
        assertThat(RelocationStockSeeder.resolveSupplierStorageId()).isEqualTo(8005);
        assertThat(requests).hasSize(5);
        assertThat(requests.get(0).getName()).startsWith("autotest-");
        assertThat(requests.get(0).getParentId()).isEqualTo(61001);
        assertThat(requests.get(1).getMilUnitType()).isEqualTo(MilUnitType.BATALION);
        assertThat(requests.get(1).getFeatures()).contains(LocationFeature.ORDERS, LocationFeature.CREWS);
        assertThat(requests.get(2).getParentId()).isEqualTo(8002);
        assertThat(requests.get(3).isOrderHub()).isTrue();
        assertThat(requests.get(3).getParentId()).isEqualTo(61002);
        assertThat(requests.get(4).getRelation()).isEqualTo(StorageRelation.EXTERNAL);
        assertThat(requests.get(4).getFeatures())
                .containsExactlyInAnyOrder(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT);
        assertThat(api.getArtifactRegistry().pendingIds(TestArtifactRegistry.Kind.STORAGE)).hasSize(5);
        fixture.cleanup();
        assertThat(archived).containsExactlyInAnyOrder(8001L, 8002L, 8003L, 8004L, 8005L)
                .containsSubsequence(8003L, 8002L);
        assertThat(api.getArtifactRegistry().pendingIds(TestArtifactRegistry.Kind.STORAGE)).isEmpty();
    }

    @Test
    public void explicitActorBindingSurvives401WithoutProvisioningDefaultUsers() {
        List<String> logins = new ArrayList<>();
        var auth = new AuthService("http://localhost") {
            @Override public Map<String, String> getSessionForUser(String username, String password) {
                logins.add(username);
                return Map.of("JSESSIONID", UUID.randomUUID().toString());
            }
        };
        AtomicInteger calls = new AtomicInteger();
        var client = new SessionClient() {
            @Override public Response executeWithCookies(Method method, String path, Object body,
                                                          Map<String, String> cookies) {
                return response(calls.incrementAndGet() == 1 ? 401 : 200, "{}");
            }
        };
        var api = new ApiExecutor(client, auth);
        api.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, "created-actor", "generated-password");
        assertThat(api.usernameForRole(UserRole.DYNAMIC_LOCATION_OWNER)).isEqualTo("created-actor");
        assertThat(api.sessionCookies(UserRole.DYNAMIC_LOCATION_OWNER)).containsKey("JSESSIONID");
        assertThat(api.execute(ApiEndpointDefinition.USER_GET_ME, UserRole.DYNAMIC_LOCATION_OWNER).statusCode())
                .isEqualTo(200);
        assertThat(logins).containsExactly("created-actor", "created-actor");
        api.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER);
        assertThatThrownBy(() -> api.execute(ApiEndpointDefinition.USER_GET_ME, UserRole.DYNAMIC_LOCATION_OWNER))
                .hasMessageContaining("Bind an ephemeral actor");
    }

    private static Response response(int status, String body) {
        return new ResponseBuilder().setStatusCode(status).setContentType("application/json").setBody(body).build();
    }

    private static class GeneratedData implements RuntimeTestData.Provisioner {
        final AtomicInteger users = new AtomicInteger();
        final AtomicInteger locations = new AtomicInteger();
        RuntimeTestData.Credentials password;
        @Override public long createLocation(RuntimeTestData.Location location) {
            return 10000L + locations.incrementAndGet();
        }
        @Override public RuntimeTestData.Credentials createUser(UserRole role) {
            users.incrementAndGet();
            password = new RuntimeTestData.Credentials("generated-" + UUID.randomUUID(), UUID.randomUUID().toString());
            return password;
        }
    }
}
