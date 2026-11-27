package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.UserRole;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

/** Owns dynamic locations and resources; no configured owner workspace is used. */
public class RegionArchiveMarkingFixture extends BaseFixture {
    private final StorageRegionArchiveFixture locations;
    private final ResourceFixture resources;
    private final List<Long> resourceIds = new ArrayList<>();
    public RegionArchiveMarkingFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        locations = new StorageRegionArchiveFixture(context, executor);
        resources = new ResourceFixture(context, executor);
    }
    public record Scenario(long region, String type, long target, String targetName,
                           long control, String controlName) { }

    @Step("Arrange: власний регіон {type}, дві активні сутності")
    public Scenario arrange(String type) {
        var recipient = locations.root("mark-recipient-");
        boolean resource = type.equals("resources");
        long region = locations.region(recipient, resource ? StorageAccessMode.RESOURCES : StorageAccessMode.FULL_ACCESS);
        long target, control;
        String targetName, controlName;
        if (resource) {
            resources.fetchSharedUnit(0);
            resources.fetchSharedResourceCategory();
            var a = resources.createUniqueResource("ram-target-"); resourceIds.add(a.getId());
            var b = resources.createUniqueResource("ram-control-"); resourceIds.add(b.getId());
            target = a.getId(); targetName = a.getName(); control = b.getId(); controlName = b.getName();
            locations.regions.addRegionResources(region, target, control);
        } else {
            var a = locations.root("mark-target-"); var b = locations.root("mark-control-");
            target = a.getId(); targetName = a.getName(); control = b.getId(); controlName = b.getName();
            if (type.equals("members")) locations.regions.addRegionMembers(region, target, control);
            else locations.regions.addRegionLocations(region, target, control);
        }
        var s = new Scenario(region, type, target, targetName, control, controlName);
        assertActive(s, target, true); assertActive(s, control, true);
        assertThat(ids(s)).containsExactlyInAnyOrder(target, control);
        return s;
    }

    @Step("API: active={active}, повторний GET та контроль незмінності")
    public void setActive(Scenario s, boolean active) {
        var before = rows(s);
        var response = s.type().equals("resources")
                ? active ? resources.unarchive(UserRole.ADMIN, s.target()) : resources.deactivate(UserRole.ADMIN, s.target())
                : active ? apiExecutor.execute(ApiEndpointDefinition.STORAGE_PUT_UNARCHIVE, UserRole.ADMIN, null, s.target())
                : locations.archive(UserRole.ADMIN, s.target(), "KEEP_ALL");
        assertThat(response.statusCode()).isEqualTo(200);
        assertActive(s, s.target(), active); assertActive(s, s.control(), true);
        var after = rows(s);
        assertThat(ids(s)).containsExactlyInAnyOrder(s.target(), s.control());
        String key = s.type().equals("resources") ? "resourceId" : "storageId";
        assertThat(after.stream().filter(x -> ((Number)x.get(key)).longValue()==s.control()).toList())
                .isEqualTo(before.stream().filter(x -> ((Number)x.get(key)).longValue()==s.control()).toList());
        Allure.addAttachment("RAM region rows active=" + active, "text/plain", after.toString());
    }
    public void assertActive(Scenario s, long id, boolean active) {
        Boolean actual = s.type().equals("resources") ? resources.getById(UserRole.ADMIN, id).getActive()
                : locations.storages.getById(UserRole.ADMIN, id).getActive();
        Allure.addAttachment("RAM entity state", "text/plain",
                "type=" + s.type() + "; id=" + id + "; expectedActive=" + active + "; actualActive=" + actual);
        assertThat(actual).as("%s %s active", s.type(), id).isEqualTo(active);
    }
    @Step("GET склад регіону {s.type}")
    public List<Map<String, Object>> rows(Scenario s) {
        var endpoint = switch (s.type()) {
            case "locations" -> ApiEndpointDefinition.STORAGE_REGION_GET_LOCATIONS;
            case "members" -> ApiEndpointDefinition.STORAGE_REGION_GET_MEMBERS;
            case "resources" -> ApiEndpointDefinition.STORAGE_REGION_GET_RESOURCES;
            default -> throw new IllegalArgumentException(s.type());
        };
        var response = apiExecutor.executeWithQueryParams(endpoint, UserRole.ADMIN, Map.of("page", 0, "size", 25), s.region());
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("content");
    }
    public List<Long> ids(Scenario s) {
        String key = s.type().equals("resources") ? "resourceId" : "storageId";
        return rows(s).stream().map(x -> ((Number)x.get(key)).longValue()).toList();
    }
    @Step("Cleanup власних даних з GET readback")
    public void cleanup() {
        try { locations.cleanup(); }
        finally {
            for (long id : resourceIds) {
                if (Boolean.TRUE.equals(resources.getById(UserRole.ADMIN, id).getActive()))
                    assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
                assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
            }
            Allure.addAttachment("RAM cleanup resources verified", "text/plain", resourceIds.toString());
            resourceIds.clear();
        }
    }
}
