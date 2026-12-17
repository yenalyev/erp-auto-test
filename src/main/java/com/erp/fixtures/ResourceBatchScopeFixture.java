package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.models.request.ResourceBatchSelectionRequest;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.assertj.core.api.SoftAssertions;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ResourceBatchScopeFixture extends BaseFixture {
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final List<Long> locationIds = new ArrayList<>();
    private final List<Long> resourceIds = new ArrayList<>();

    public ResourceBatchScopeFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
    }

    @Step("Create an isolated parent and nested locations for batch accounting")
    public Hierarchy createHierarchy() {
        long root = track(storages.createRootStorage("batch-scope-root"));
        long parent = track(storages.createProductionStorage(root, "batch-scope-parent"));
        long child = track(storages.createProductionStorage(parent, "batch-scope-child"));
        long grandchild = track(storages.createProductionStorage(child, "batch-scope-grandchild"));
        return new Hierarchy(root, parent, child, grandchild);
    }

    public long createNonProducingChild(long parent) {
        return track(storages.createChildStorage(parent, "batch-scope-nonproducing"));
    }

    public long createProducingChild(long parent) {
        return track(storages.createProductionStorage(parent, "batch-scope-child"));
    }

    public String locationName(long location) {
        return storages.getById(UserRole.ADMIN, location).getName();
    }

    public long createCrew(long parent) {
        return track(storages.createCrewStorage(parent, "batch-scope-crew"));
    }

    public long createFlyPoint(long parent) {
        return track(storages.createFlyPointStorage(parent, "batch-scope-fly-point"));
    }

    public StorageResponse createControl(long root) {
        var control = storages.createProductionStorage(root, "batch-scope-control");
        track(control);
        return control;
    }

    private long track(StorageResponse storage) {
        locationIds.add(storage.getId());
        return storage.getId();
    }

    public ResourceResponse createResource() {
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        var resource = resources.createUniqueResource("batch-scope-resource");
        resourceIds.add(resource.getId());
        return resource;
    }

    public Response update(UserRole role, long location, long resource, ResourceBatchSelectionRequest request) {
        return apiExecutor.execute(ApiEndpointDefinition.RESOURCE_BATCH_SELECTION_PUT, role, request, location, resource);
    }

    @Step("Set resource {resource} at location {location}: enabled={enabled}, includeChildren={includeChildren}")
    public void set(long location, long resource, boolean enabled, boolean includeChildren) {
        var response = update(UserRole.ADMIN, location, resource, new ResourceBatchSelectionRequest(enabled, includeChildren));
        assertThat(response.statusCode()).as("Update batch selection: %s", response.asString()).isBetween(200, 299);
    }

    @Step("Read persisted batch selection IDs at location {location}")
    public List<Long> selected(long location) {
        var response = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_BATCH_SELECTION_GET, UserRole.ADMIN,
                (Object) null, location);
        assertThat(response.statusCode()).as("Read batch selection at %s: %s", location, response.asString())
                .isEqualTo(200);
        return response.jsonPath().getList("$", Long.class);
    }

    @Step("Archive the test resources and locations and verify their active flags")
    public void cleanup() {
        storages.deactivateTrackedStorages(UserRole.ADMIN);
        SoftAssertions.assertSoftly(softly -> {
            for (long id : locationIds) {
                softly.assertThat(storages.getById(UserRole.ADMIN, id).getActive())
                        .as("Archived test location %s", id).isFalse();
            }
            for (long id : resourceIds) {
                var response = resources.deactivate(UserRole.ADMIN, id);
                softly.assertThat(response.statusCode()).as("Archive test resource %s: %s", id, response.asString())
                        .isBetween(200, 299);
                softly.assertThat(resources.getById(UserRole.ADMIN, id).getActive())
                        .as("Archived test resource %s", id).isFalse();
            }
        });
    }

    public record Hierarchy(long root, long parent, long child, long grandchild) {
        public List<Long> producingLocations() {
            return List.of(parent, child, grandchild);
        }
    }
}
