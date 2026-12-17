package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.PollUtils;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Complete run-owned hierarchy; no configured location IDs. */
public class StorageProviderFixture {
    public StorageResponse parent, target, control;
    public final StorageFixture storages;
    private final StorageRegionFixture regions;
    private final ApiExecutor api;
    private final List<Long> ids = new ArrayList<>();
    private Map<String, Object> controlBefore, parentBefore;

    public StorageProviderFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        storages = new StorageFixture(context, api);
        regions = new StorageRegionFixture(context, api);
    }

    @Step("Arrange: власні parent/target/control без джерела постачання")
    public void prepare() {
        parent = owned(storages.createRootStorage("loc-provider-parent"));
        target = owned(storages.createChildStorage(parent.getId(), "loc-provider-target"));
        control = owned(storages.createChildStorage(parent.getId(), "loc-provider-control"));
        // StorageFacade.milInfo is hydrated by StorageHierarchyHolder's asynchronous create event.
        // Establish the read model before taking exact unchanged-state snapshots.
        awaitHierarchy(target.getId());
        controlBefore = awaitHierarchy(control.getId()); parentBefore = awaitHierarchy(parent.getId());
        Allure.addAttachment("Owned provider locations", ids.toString());
    }

    private StorageResponse owned(StorageResponse s) { ids.add(s.getId()); return s; }

    @Step("Arrange: дочекатися асинхронного hierarchy view локації {id}")
    private Map<String, Object> awaitHierarchy(long id) {
        return PollUtils.waitUntil(() -> raw(id), state -> state.get("milInfo") instanceof Map<?, ?> view
                && view.get("id") instanceof Number n && n.longValue() == id,
                30_000, "Storage hierarchy view " + id);
    }

    /** Successful raw POSTs use the same archive and readback lifecycle as fixture POSTs. */
    public void trackCreated(StorageResponse s) {
        storages.trackForCleanup(s.getId());
        owned(s);
    }

    public StorageResponse create(String provider) {
        return owned(storages.createStorage(StorageDataFactory.childStorage(parent.getId(), "loc-provider-create")
                .provider(provider).build()));
    }

    @Step("GET persisted location {id}")
    public Map<String, Object> raw(long id) {
        Response r = api.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID, UserRole.ADMIN, null, id);
        assertThat(r.statusCode()).isEqualTo(200);
        return r.jsonPath().getMap("");
    }

    /** Mirrors the current frontend's full PUT, retaining document flags and unrelated fields. */
    public Map<String, Object> payload(long id) { return payloadFrom(raw(id)); }

    public static Map<String, Object> payloadFrom(Map<String, Object> snapshot) {
        Map<String, Object> body = new LinkedHashMap<>();
        for (String key : List.of("name", "alias", "kind", "features", "milUnitType", "milUnitNumber",
                "identifierNumber", "relation", "accessMode", "nameForInvoices", "provider",
                "docsTracking", "docsTrackingFrom", "docsWriteOffUncovered")) {
            if (snapshot.containsKey(key)) body.put(key, snapshot.get(key));
        }
        Object parent = snapshot.get("parent");
        body.put("parentId", parent instanceof Map<?, ?> m ? m.get("id") : null);
        // Legacy deployments still accept these fields; only replay them if present in GET.
        for (String key : List.of("orderHub", "productionGroup"))
            if (snapshot.containsKey(key)) body.put(key, snapshot.get(key));
        return body;
    }

    @Step("PUT location {id} as {role}")
    public Response update(long id, UserRole role, Map<String, Object> body) {
        return api.execute(ApiEndpointDefinition.STORAGE_PUT_UPDATE, role, body, id);
    }

    public void set(long id, String provider) {
        var body = payload(id); body.put("provider", provider);
        assertThat(update(id, UserRole.ADMIN, body).statusCode()).isEqualTo(200);
        assertThat(raw(id).get("provider")).isEqualTo(provider);
    }

    @Step("Assert: parent та control незмінні")
    public void assertIsolation() {
        assertThat(raw(control.getId())).isEqualTo(controlBefore);
        assertThat(raw(parent.getId())).isEqualTo(parentBefore);
    }

    @Step("Cleanup provider: архівація власних ID і повторний GET")
    public void cleanup() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages);
        for (long id : ids) {
            assertThat(raw(id).get("active")).as("Cleanup location %s", id).isEqualTo(false);
            Allure.addAttachment("Cleanup provider location " + id, "active=false");
        }
    }
}
