package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.UserRole;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.StorageRegionResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Owns only dynamically created locations and regions, with readback after cleanup. */
public class StorageRegionArchiveFixture extends BaseFixture {
    public final StorageFixture storages;
    public final StorageRegionFixture regions;
    private final List<Long> storageIds = new ArrayList<>();
    private final List<Long> regionIds = new ArrayList<>();

    public StorageRegionArchiveFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        storages = new StorageFixture(context, executor);
        regions = new StorageRegionFixture(context, executor);
    }

    public record Scenario(StorageResponse target, StorageResponse control, StorageResponse parent,
                           long firstRegion, long secondRegion) { }

    public record RecipientScenario(StorageResponse target, StorageResponse control,
                                    List<StorageRegionResponse> recipientRegions,
                                    StorageRegionResponse controlRegion) { }

    @Step("Arrange: лише RECIPIENT у FULL_ACCESS/REGIONS і незалежна контрольна локація")
    public RecipientScenario recipientScenario() {
        var target = root("recipient-only-");
        var control = root("recipient-control-");
        var own = List.of(
                regions.getById(UserRole.ADMIN, region(target, StorageAccessMode.FULL_ACCESS)),
                regions.getById(UserRole.ADMIN, region(target, StorageAccessMode.REGIONS)));
        var other = regions.getById(UserRole.ADMIN, region(control, StorageAccessMode.FULL_ACCESS));
        var scenario = new RecipientScenario(target, control, own, other);
        assertRecipientScenarioUnchanged(scenario);
        return scenario;
    }

    @Step("GET: одержувачі збережені, MEMBER/LOCATION відсутні, контроль незмінний")
    public void assertRecipientScenarioUnchanged(RecipientScenario scenario) {
        var all = new ArrayList<>(scenario.recipientRegions());
        all.add(scenario.controlRegion());
        for (var before : all) {
            var after = regions.getById(UserRole.ADMIN, before.getId());
            assertThat(after).usingRecursiveComparison().isEqualTo(before);
            assertThat(regions.getRegionMembers(UserRole.ADMIN, before.getId())).isEmpty();
            assertThat(regions.getRegionLocations(UserRole.ADMIN, before.getId())).isEmpty();
        }
        assertThat(storages.getById(UserRole.ADMIN, scenario.control().getId()))
                .usingRecursiveComparison().isEqualTo(scenario.control());
    }

    public StorageResponse root(String prefix) {
        StorageResponse result = storages.createRootStorage("ra-" + prefix);
        storageIds.add(result.getId());
        storages.awaitHierarchyRegistration(UserRole.ADMIN, result.getId());
        return result;
    }

    public StorageResponse child(long parent, String kind) {
        StorageResponse result = switch (kind) {
            case "crew" -> storages.createCrewStorage(parent, "ra-crew-");
            case "fly" -> storages.createFlyPointStorage(parent, "ra-fly-");
            default -> storages.createChildStorage(parent, "ra-child-");
        };
        storageIds.add(result.getId());
        storages.awaitHierarchyRegistration(UserRole.ADMIN, result.getId());
        return result;
    }

    @Step("Arrange: власні локації та два регіони, MEMBER+LOCATION і MEMBER")
    public Scenario scenario(String kind) {
        StorageResponse parent = root("parent-");
        StorageResponse target = kind.equals("root") ? root("target-") : child(parent.getId(), kind);
        StorageResponse control = root("control-");
        long first = region(control, StorageAccessMode.FULL_ACCESS);
        long second = region(control, StorageAccessMode.REGIONS);
        regions.addRegionMembers(first, target.getId(), control.getId());
        regions.addRegionLocations(first, target.getId(), control.getId());
        regions.addRegionMembers(second, target.getId());
        return new Scenario(target, control, parent, first, second);
    }

    public long region(StorageResponse recipient, StorageAccessMode mode) {
        long id = regions.createRegion(recipient, mode, "ra-region-").getId();
        regionIds.add(id);
        return id;
    }

    @Step("GET усі регіони локації {id}, page={page}, size={size}")
    public Response memberships(UserRole role, long id, int page, int size) {
        Response response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.STORAGE_GET_REGION_MEMBERSHIPS,
                role, Map.of("page", page, "size", size), id);
        Allure.addAttachment("Location " + id + " regions page=" + page + " size=" + size,
                "application/json", response.asString());
        return response;
    }

    public List<Map<String, Object>> memberships(long id) {
        Response response = memberships(UserRole.ADMIN, id, 0, 500);
        assertThat(response.statusCode()).as("GET location region memberships").isEqualTo(200);
        return response.jsonPath().getList("content");
    }

    @Step("DELETE archive location {id}, scope={scope}, role={role}")
    public Response archive(UserRole role, long id, String scope) {
        return apiExecutor.executeWithQueryParams(ApiEndpointDefinition.STORAGE_DELETE_DEACTIVATE,
                role, scope == null ? Map.of() : Map.of("regionUnenrollmentScope", scope), id);
    }

    public void assertActive(long id, boolean active) {
        assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isEqualTo(active);
    }

    @Step("GET: контрольна локація та її зв’язки не змінені")
    public void assertControl(Scenario s) {
        assertActive(s.control().getId(), true);
        assertThat(regions.getById(UserRole.ADMIN, s.firstRegion()).getRecipientStorage().getId())
                .isEqualTo(s.control().getId());
        assertThat(regions.getRegionMembers(UserRole.ADMIN, s.firstRegion()))
                .anyMatch(x -> x.getStorageId().equals(s.control().getId()));
        assertThat(regions.getRegionLocations(UserRole.ADMIN, s.firstRegion()))
                .anyMatch(x -> x.getStorageId().equals(s.control().getId()));
    }

    @Step("Cleanup власних даних з повторними GET локацій і регіонів")
    public void cleanup() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages);
        for (long id : regionIds) {
            Response response = apiExecutor.execute(ApiEndpointDefinition.STORAGE_REGION_GET_BY_ID,
                    UserRole.ADMIN, null, id);
            assertThat(response.statusCode()).as("Cleanup region %s", id).isEqualTo(404);
        }
        for (long id : storageIds) assertActive(id, false);
        Allure.addAttachment("Cleanup verified IDs", "text/plain",
                "Archived locations=" + storageIds + "; deleted regions=" + regionIds);
        storageIds.clear();
        regionIds.clear();
    }
}
