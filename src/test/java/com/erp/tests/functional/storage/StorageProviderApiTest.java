package com.erp.tests.functional.storage;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.StorageResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.*;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Master Data") @Feature("Локації — джерело постачання")
public class StorageProviderApiTest extends BaseFunctionalTest {
    private StorageProviderFixture data;
    private UserFixture users;
    private boolean readerBound;

    @BeforeMethod(alwaysRun = true)
    public void arrangeProvider() {
        data = new StorageProviderFixture(testContext, apiExecutor);
        users = new UserFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupProvider() {
        try {
            if (readerBound) { apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR); readerBound = false; }
            if (users != null) users.deactivateTrackedUsers();
        } finally { if (data != null) data.cleanup(); }
    }

    @Test @TestCaseId("TC-LOC-PROVIDER-API-001")
    @Description("POST без provider, з null, GOVERNMENT і ARSENAL. Повторні GET і filtered list; власний parent/control незмінні.")
    public void optionalCreateAndRead() {
        assertThat(data.raw(data.target.getId()).get("provider")).isNull();
        // The fixture POST serializes null as configured by the shared client. Explicitly omit it here.
        var omittedBody = data.payload(data.target.getId());
        omittedBody.put("name", StorageDataFactory.uniqueName("loc-provider-omitted")); omittedBody.remove("provider");
        var omitted = apiExecutor.execute(ApiEndpointDefinition.STORAGE_POST_CREATE, UserRole.ADMIN, omittedBody);
        assertThat(omitted.statusCode()).isEqualTo(200);
        long omittedId = omitted.jsonPath().getLong("id"); data.trackCreated(omitted.as(StorageResponse.class));
        assertThat(data.raw(omittedId).get("provider")).isNull();
        for (String provider : Arrays.asList(null, "GOVERNMENT", "ARSENAL")) {
            StorageResponse created = data.create(provider);
            assertThat(data.raw(created.getId()).get("provider")).isEqualTo(provider);
            var list = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.STORAGE_GET_ALL, UserRole.ADMIN,
                    Map.of("name", created.getName(), "isActive", true, "size", 100));
            assertThat(list.statusCode()).isEqualTo(200);
            SchemaRegistry.validateIfSuccess(list, ApiEndpointDefinition.STORAGE_GET_ALL);
            List<Map<String, Object>> rows = list.jsonPath().getList("content");
            assertThat(rows).filteredOn(r -> ((Number) r.get("id")).longValue() == created.getId())
                    .singleElement().satisfies(r -> assertThat(r.get("provider")).isEqualTo(provider));
        }
        data.assertIsolation();
    }

    @Test @TestCaseId("TC-LOC-PROVIDER-API-002")
    @Description("Повний UI PUT зі snapshot: GOVERNMENT → ARSENAL → null. Потім звичайний rename через fromExisting, що має зберігати provider.")
    public void updateClearAndPreserveMetadata() {
        long id = data.target.getId(); var before = data.payload(id); before.remove("provider");
        for (String provider : Arrays.asList("GOVERNMENT", "ARSENAL", null)) {
            data.set(id, provider);
            var after = data.payload(id); after.remove("provider");
            assertThat(after).isEqualTo(before);
        }
        data.set(id, "GOVERNMENT");
        var snapshot = data.storages.getById(UserRole.ADMIN, id);
        var body = StorageDataFactory.fromExisting(snapshot).alias("provider-rename").build();
        assertThat(body.getProvider()).isEqualTo("GOVERNMENT");
        assertThat(data.storages.update(UserRole.ADMIN, id, body).statusCode()).isEqualTo(200);
        assertThat(data.raw(id)).containsEntry("provider", "GOVERNMENT").containsEntry("alias", "provider-rename");
        var unchanged = data.payload(id); unchanged.remove("provider"); unchanged.remove("alias"); before.remove("alias");
        assertThat(unchanged).isEqualTo(before);
        data.assertIsolation();
    }

    @Test @TestCaseId("TC-LOC-PROVIDER-API-003")
    public void unknownProviderCannotMutate() {
        long id = data.target.getId(); data.set(id, "GOVERNMENT"); var before = data.raw(id);
        for (String invalid : List.of("UNKNOWN_PROVIDER", "government")) {
            var body = data.payload(id); body.put("provider", invalid);
            assertThat(data.update(id, UserRole.ADMIN, body).statusCode()).isEqualTo(400);
            assertThat(data.raw(id)).isEqualTo(before);
            data.assertIsolation();
        }
    }

    @Test @TestCaseId("TC-LOC-PROVIDER-API-004")
    public void readerAndAnonymousCannotEdit() {
        long id = data.target.getId(); data.set(id, "GOVERNMENT");
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of("locations.view"));
        AccessFixture access = new AccessFixture(testContext, apiExecutor);
        access.ensureGrants(actor.userId(), List.of(), List.of("location.read"), GrantScopeKind.LOCATION, id);
        assertThat(access.hasEffectivePermission(actor.userId(), "location.read", id)).isTrue();
        assertThat(access.hasEffectivePermission(actor.userId(), "locations.manage", null)).isFalse();
        readerBound = true;
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR, actor.username(), actor.password());
        assertThat(apiExecutor.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID, UserRole.DYNAMIC_GLOBAL_ACTOR, null, id).statusCode()).isEqualTo(200);
        var before = data.raw(id); var body = data.payload(id); body.put("provider", "ARSENAL");
        assertThat(data.update(id, UserRole.DYNAMIC_GLOBAL_ACTOR, body).statusCode()).isEqualTo(403);
        assertThat(data.raw(id)).isEqualTo(before);
        assertThat(data.update(id, UserRole.ANONYMOUS, body).statusCode()).isIn(401, 403);
        assertThat(data.raw(id)).isEqualTo(before);
        data.assertIsolation();
    }

    @Test @TestCaseId("TC-LOC-PROVIDER-API-005")
    public void archiveAndUnarchivePreserveProvider() {
        long id = data.target.getId(); data.set(id, "GOVERNMENT"); var before = data.payload(id);
        assertThat(data.storages.deactivate(UserRole.ADMIN, id).statusCode()).isIn(200, 204);
        assertThat(data.raw(id)).containsEntry("active", false).containsEntry("provider", "GOVERNMENT");
        assertThat(data.payload(id)).isEqualTo(before);
        assertThat(data.storages.unarchive(UserRole.ADMIN, id).statusCode()).isIn(200, 204);
        assertThat(data.raw(id)).containsEntry("active", true).containsEntry("provider", "GOVERNMENT");
        assertThat(data.payload(id)).isEqualTo(before);
        // Re-register because the registry may consider the successful archive settled.
        data.storages.trackForCleanup(id);
        data.assertIsolation();
    }

    @Test @TestCaseId("TC-LOC-PROVIDER-API-006")
    @Description("Два повні PUT зі спільного snapshot через barrier. Доведене клієнтське перекриття; атомарна пара provider/alias, ізоляція; не доказ overlap транзакцій БД.")
    public void concurrentSavesPersistWholePayload() throws Exception {
        long id = data.target.getId(); var a = data.payload(id); var b = new LinkedHashMap<>(a);
        a.put("provider", "GOVERNMENT"); a.put("alias", "provider-A");
        b.put("provider", "ARSENAL"); b.put("alias", "provider-B");
        apiExecutor.sessionCookies(UserRole.ADMIN);
        var barrier = new CyclicBarrier(2);
        List<Map<String, Object>> successful = new ArrayList<>();
        try (var pool = Executors.newFixedThreadPool(2)) {
            var first = pool.submit(() -> concurrentPut(id, a, barrier));
            var second = pool.submit(() -> concurrentPut(id, b, barrier));
            long[] ta = first.get(60, TimeUnit.SECONDS), tb = second.get(60, TimeUnit.SECONDS);
            Allure.addAttachment("Concurrent provider intervals nanoTime/status", Arrays.toString(ta) + " / " + Arrays.toString(tb));
            assertThat(Math.max(ta[0], tb[0])).isLessThan(Math.min(ta[1], tb[1]));
            if (ta[2] == 200) successful.add(a);
            if (tb[2] == 200) successful.add(b);
        }
        assertThat(successful).isNotEmpty();
        assertThat(data.payload(id)).isIn(successful);
        data.assertIsolation();
    }

    private long[] concurrentPut(long id, Map<String, Object> body, CyclicBarrier barrier) throws Exception {
        barrier.await(15, TimeUnit.SECONDS); long start = System.nanoTime();
        var r = data.update(id, UserRole.ADMIN, body); long end = System.nanoTime();
        assertThat(r.statusCode()).isIn(200, 409);
        return new long[]{start, end, r.statusCode()};
    }
}
