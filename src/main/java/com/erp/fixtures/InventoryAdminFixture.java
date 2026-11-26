package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.response.InventoryProcessResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Own requests in independent branches; shared inventory is never changed. */
public class InventoryAdminFixture extends BaseFixture {
    private final StorageFixture storages;
    private final InventoryFixture inventory;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<InventoryProcessResponse> processes = new ArrayList<>();

    public InventoryAdminFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        storages = new StorageFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
    }

    public void prepare() {
        recoverPreviousRun();
        StorageResponse a = create(null, "inv-admin-a");
        StorageResponse b = create(a.getId(), "inv-admin-child");
        StorageResponse c = create(null, "inv-admin-other");
        StorageResponse opened = create(null, "inv-admin-open");
        StorageResponse rejected = create(null, "inv-admin-rejected");
        for (StorageResponse storage : List.of(a, b, c, opened, rejected)) {
            processes.add(inventory.requestInventory(storage.getId(), UserRole.ADMIN,
                    "Контрольний запит " + storage.getName()));
        }
        inventory.approveInventory(opened.getId(), UserRole.ADMIN, "Контроль OPEN");
        inventory.rejectInventory(rejected.getId(), UserRole.ADMIN, "Контроль REJECTED");
    }

    /** Explicit IDs and run evidence only; never sweep locations belonging to other tests. */
    private void recoverPreviousRun() {
        String path = System.getProperty("inventory.admin.recovery");
        if (path == null || path.isBlank()) return;
        try {
            var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            var manifest = mapper.readTree(new java.io.File(path));
            assertThat(System.getProperty("env", "dev")).isEqualTo("dev");
            assertThat(manifest.path("environment").asText()).isEqualTo("dev");
            List<StorageResponse> owned = new ArrayList<>();
            // Validate every explicit object before the first write.
            for (var entry : manifest.path("locations")) {
                StorageResponse location = storages.getById(UserRole.ADMIN, entry.path("id").asLong());
                assertThat(location.getName()).startsWith(entry.path("namePrefix").asText());
                assertThat(inventory.listItems(location.getId(), UserRole.ADMIN)).isEmpty();
                assertThat(inventory.getInventoryState(location.getId(), UserRole.ADMIN).getState())
                        .isIn("CLOSED", "REJECTED");
                owned.add(location);
            }
            for (StorageResponse location : owned.reversed()) {
                if (Boolean.TRUE.equals(location.getActive())) {
                    assertThat(storages.deactivate(UserRole.ADMIN, location.getId()).statusCode()).isEqualTo(200);
                }
                assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
            }
            mapper.writerWithDefaultPrettyPrinter().writeValue(
                    new java.io.File(path + ".verified.json"), Map.of("environment", "dev",
                            "locationsVerifiedArchived", owned.stream().map(StorageResponse::getId).toList(),
                            "result", "SUCCESS"));
        } catch (java.io.IOException error) {
            throw new IllegalStateException("Inventory admin recovery failed", error);
        }
    }

    private StorageResponse create(Long parentId, String prefix) {
        var request = StorageDataFactory.childStorage(parentId == null ? 1L : parentId, prefix).build();
        // Independent roots make accidental parent filtering observable.
        request.setParentId(parentId);
        StorageResponse storage = storages.createStorage(request);
        locations.add(storage);
        return storage;
    }

    public List<InventoryProcessResponse> requested() { return List.copyOf(processes.subList(0, 3)); }
    public List<StorageResponse> locations() { return List.copyOf(locations); }

    /** Follow every page, also exercising page boundaries on populated dev. */
    public List<InventoryProcessResponse> requested(UserRole role, Long parentId, int pageSize) {
        List<InventoryProcessResponse> result = new ArrayList<>();
        for (int index = 0; index < 10000; index++) {
            Map<String, Object> query = new LinkedHashMap<>(Map.of(
                    "states", "REQUESTED", "page", index, "size", pageSize, "sort", "id,asc"));
            if (parentId != null) query.put("parentStorageId", parentId);
            Response response = apiExecutor.executeWithQueryParams(
                    ApiEndpointDefinition.STORAGE_INVENTORY_PROCESSES_GET, role, query);
            assertThat(response.statusCode()).as("Requested inventory page %s", index).isEqualTo(200);
            List<InventoryProcessResponse> content = response.jsonPath().getList("content", InventoryProcessResponse.class);
            assertThat(content).isNotNull();
            assertThat(content).allSatisfy(row -> assertThat(row.getState()).isEqualTo("REQUESTED"));
            result.addAll(content);
            int totalPages = response.jsonPath().getInt("page.totalPages");
            if (index + 1 >= totalPages) {
                assertThat(result).extracting(InventoryProcessResponse::getId).doesNotHaveDuplicates();
                assertThat(result.size()).isEqualTo(response.jsonPath().getInt("page.totalElements"));
                return result;
            }
            assertThat(content).as("Non-final page must contain rows").isNotEmpty();
        }
        throw new AssertionError("Inventory pagination did not terminate");
    }

    public void assertUnchanged() {
        for (int i = 0; i < locations.size(); i++) {
            String expected = i < 3 ? "REQUESTED" : i == 3 ? "OPEN" : "REJECTED";
            assertThat(inventory.getInventoryState(locations.get(i).getId(), UserRole.ADMIN).getState())
                    .as("Read-only checks preserve process at %s", locations.get(i).getId()).isEqualTo(expected);
            assertThat(inventory.listItems(locations.get(i).getId(), UserRole.ADMIN)).isEmpty();
        }
    }

    public void cleanup() {
        List<Throwable> errors = new ArrayList<>();
        for (StorageResponse location : locations) {
            try { inventory.ensureClosed(location.getId()); }
            catch (Throwable error) { errors.add(error); }
        }
        // Children must be archived before parents: the product rejects active descendants.
        for (StorageResponse location : locations.reversed()) {
            try {
                assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId()))
                        .as("Archive own location %s", location.getId()).isTrue();
                storages.untrackForCleanup(location.getId());
            } catch (Throwable error) { errors.add(error); }
        }
        for (StorageResponse location : locations) {
            try {
                assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive())
                        .as("Own location archived: %s", location.getId()).isFalse();
            } catch (Throwable error) { errors.add(error); }
        }
        if (!errors.isEmpty()) {
            AssertionError failure = new AssertionError("Inventory admin fixture cleanup failed");
            errors.forEach(failure::addSuppressed);
            throw failure;
        }
    }
}
