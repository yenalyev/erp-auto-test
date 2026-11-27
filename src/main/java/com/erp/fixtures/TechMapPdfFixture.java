package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.enums.StorageTechnologicalMapMode;
import com.erp.models.response.StorageTechnologicalMapModeResponse;
import com.erp.models.response.TechMapAttachmentResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.config.ConfigProvider;
import io.restassured.response.Response;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Owns only maps, attachments and users created by this fixture. */
public class TechMapPdfFixture {
    public static final String MANAGE = "tech-map-attachment.manage";
    /** Canonical grant expands to tech-map-list::read and tech-map::view. */
    public static final String READ = "tech-map.read";
    public static final String QUALITY = "Відділ якості";
    public static final Set<String> QUALITY_KEYS = Set.of(MANAGE, "analytics.read",
            "unit-analytics.read", "dashboard_for_boss.read");
    public final TechnologicalMapFixture maps;
    public final UserFixture users;
    public final AccessFixture access;
    private final ApiExecutor api;
    private final Set<Long> mapIds = new LinkedHashSet<>();
    private final Set<String> attachmentIds = new LinkedHashSet<>();
    private StorageTechnologicalMapMode originalMode;
    public final long storageId = ConfigProvider.getPrimaryTestLocationId();

    public TechMapPdfFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        maps = new TechnologicalMapFixture(context, api);
        users = new UserFixture(context, api);
        access = new AccessFixture(context, api);
    }

    public TechnologicalMapResponse createMap() {
        if (originalMode == null) {
            var mode = api.execute(ApiEndpointDefinition.TECH_MAP_MODE_GET, UserRole.ADMIN,
                    String.valueOf(storageId));
            assertThat(mode.statusCode()).as("Capture original tech map mode").isEqualTo(200);
            originalMode = mode.as(StorageTechnologicalMapModeResponse.class).getMode();
        }
        maps.prepareContext();
        var map = maps.createTechMapWithRequest(UserRole.ADMIN,
                maps.buildPrimaryLocationCreateRequest().toBuilder()
                        .name("PDF-" + UUID.randomUUID()).build());
        trackMap(map);
        return map;
    }

    public void trackMap(TechnologicalMapResponse map) { mapIds.add(map.getId()); }

    public Response upload(UserRole role, String groupId, byte[] bytes, String filename, String mime) {
        Map<String, Object> request = new LinkedHashMap<>();
        request.put("technologicalMapGroupId", groupId);
        request.put("comment", "PDF automated check");
        Response response = api.executeTechMapAttachmentUpload(role, request, bytes, filename, mime);
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            trackAttachment(response.as(TechMapAttachmentResponse.class).getId());
        }
        return response;
    }

    public void trackAttachment(String id) {
        assertThat(id).as("Created attachment id").isNotBlank();
        attachmentIds.add(id);
    }

    public TechMapAttachmentResponse attach(TechnologicalMapResponse map, byte[] bytes) {
        return attach(UserRole.ADMIN, map, bytes);
    }

    public TechMapAttachmentResponse attach(UserRole role, TechnologicalMapResponse map, byte[] bytes) {
        var response = upload(role, map.getGroupId(), bytes, "tech-map.pdf", "application/pdf");
        assertThat(response.statusCode()).as("Upload PDF").isEqualTo(200);
        return response.as(TechMapAttachmentResponse.class);
    }

    public List<TechMapAttachmentResponse> list(UserRole role, String groupId) {
        var response = api.execute(ApiEndpointDefinition.TECH_MAP_ATTACHMENT_LIST, role, groupId);
        assertThat(response.statusCode()).as("List group attachments").isEqualTo(200);
        return response.jsonPath().getList("", TechMapAttachmentResponse.class);
    }

    public Response download(UserRole role, String id) {
        return api.execute(ApiEndpointDefinition.TECH_MAP_ATTACHMENT_FILE, role, id);
    }

    public UserFixture.BusinessActor actor(PlaywrightSessionProvider playwright,
                                            List<String> roles, List<String> permissions) {
        var actor = users.createPermissionActor(playwright, roles, permissions);
        api.setSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR, actor.username(), actor.password());
        return actor;
    }

    public void cleanup() {
        List<Throwable> errors = new ArrayList<>();
        for (String id : attachmentIds) attempt(errors, () -> {
            var response = api.execute(ApiEndpointDefinition.TECH_MAP_ATTACHMENT_DELETE,
                    UserRole.ADMIN, null, id);
            assertThat(response.statusCode()).as("Cleanup owned attachment %s", id).isIn(200, 204, 404);
        });
        attachmentIds.clear();
        for (Long id : mapIds) attempt(errors, () -> assertThat(
                maps.deactivateTechMap(UserRole.ADMIN, id, storageId).statusCode()).isIn(200, 204, 404));
        mapIds.clear();
        if (originalMode != null) {
            attempt(errors, () -> maps.setMode(storageId, originalMode));
            originalMode = null;
        }
        attempt(errors, () -> api.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR));
        attempt(errors, users::deactivateTrackedUsers);
        assertThat(errors).as("PDF fixture cleanup failures").isEmpty();
    }

    private static void attempt(List<Throwable> errors, Runnable action) {
        try { action.run(); } catch (Throwable failure) { errors.add(failure); }
    }
}
