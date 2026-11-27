package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.enums.BusinessRole;
import com.erp.enums.StorageKind;
import com.erp.enums.UserRole;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Disposable non-admin analytics reader with one owner subtree; shared users remain unchanged. */
public class UnitAnalyticsActorFixture extends BaseFixture {
    private static final ObjectMapper JSON = new ObjectMapper();
    private final UserFixture users;
    private final AccessFixture access;
    private final StorageFixture storages;
    private final PlaywrightSessionProvider playwright;
    private final Map<Long, StorageResponse> hierarchy = new HashMap<>();
    private final Map<Long, String> allowedLocations = new LinkedHashMap<>();
    private UserFixture.BusinessActor actor;
    private Long rootId;
    private String sharedUserId;
    private JsonNode sharedGrants;
    private boolean bound;

    public UnitAnalyticsActorFixture(TestContext context, ApiExecutor api, PlaywrightSessionProvider playwright) {
        super(context, api);
        this.playwright = playwright;
        users = new UserFixture(context, api);
        access = new AccessFixture(context, api);
        storages = new StorageFixture(context, api);
    }

    @Step("Prepare isolated analytics reader with exactly one owner subtree")
    public void prepare() {
        if (actor != null) return;
        var original = users.findUserByUsername(UserRole.UNIT_ANALYST.getUsername()).orElseThrow();
        sharedUserId = original.getId();
        sharedGrants = grantSnapshot(sharedUserId);
        var originalMe = users.getMe(UserRole.UNIT_ANALYST);
        StorageResponse root = originalMe.getGrants().stream().filter(grant -> grant.getStorage() != null)
                .map(grant -> storage(grant.getStorage().getId()))
                .filter(unit -> "BATALION".equals(unit.getMilUnitType()))
                .findFirst().orElseThrow(() -> new AssertionError("No owner battalion in UNIT_ANALYST grants"));
        rootId = root.getId();
        actor = users.createBusinessActor(playwright, BusinessRole.BUSINESS_UNIT_OWNER, List.of(root));
        access.revokeAll(actor.userId());
        access.ensureGrants(actor.userId(), List.of("Керівник локації"), List.of(), GrantScopeKind.SUBTREE, rootId);
        access.ensureGrants(actor.userId(), List.of(), List.of("unit-analytics.read"), GrantScopeKind.ALL, null);
        apiExecutor.setSessionForRole(UserRole.UNIT_ANALYST, actor.username(), actor.password());
        bound = true;
        var me = users.getMe(UserRole.UNIT_ANALYST);
        assertThat(me.getIsAdmin()).as("Ізольований актор не є адміністратором").isFalse();
        assertThat(me.getPermissions()).anyMatch(permission -> permission.startsWith("unit-analytics::") && permission.endsWith("::read"));
        assertThat(me.getPermissions()).anyMatch(permission -> permission.startsWith("unit-analytics::") && permission.endsWith("::view"));
        assertThat(me.getAllowedStorageIds()).as("Є дозволені локації для UI").contains(rootId).hasSizeGreaterThan(1);
        for (long id : me.getAllowedStorageIds()) {
            assertThat(isInOwnerTree(id)).as("Allowed storage %s belongs to owner subtree %s", id, rootId).isTrue();
            var unit = storage(id);
            if (unit.getKind() == StorageKind.LOCATION) allowedLocations.put(id, unit.getName());
        }
        assertThat(allowedLocations).containsKey(rootId);
        Allure.addAttachment("Isolated unit analytics actor", "application/json", JSON.valueToTree(Map.of(
                "userId", actor.userId(), "isAdmin", false, "rootId", rootId,
                "allowedLocations", allowedLocations, "grants", access.grants(actor.userId(), false))).toPrettyString(), ".json");
    }

    private StorageResponse storage(long id) {
        return hierarchy.computeIfAbsent(id, key -> storages.getById(UserRole.ADMIN, key));
    }

    private boolean isInOwnerTree(long id) {
        Set<Long> visited = new HashSet<>();
        Long current = id;
        while (current != null && visited.add(current)) {
            if (current.equals(rootId)) return true;
            var parent = storage(current).getParent();
            current = parent == null ? null : parent.getId();
        }
        return false;
    }

    public List<String> allowedLocationNames() {
        assertThat(allowedLocations).isNotEmpty();
        return List.copyOf(allowedLocations.values());
    }

    @Step("Find an unrelated battalion outside the actor scope")
    public String outsiderBattalionName() {
        var unit = storages.createStorage(com.erp.models.request.StorageRequest.builder()
                .name(com.erp.data.factories.storage.StorageDataFactory.uniqueName("autotest-чужий-батальйон"))
                .kind(StorageKind.LOCATION).milUnitType(com.erp.enums.MilUnitType.BATALION)
                .features(Set.of(com.erp.enums.LocationFeature.RELOCATIONS, com.erp.enums.LocationFeature.ORDERS))
                .relation(com.erp.enums.StorageRelation.INTERNAL)
                .accessMode(com.erp.enums.StorageAccessMode.FULL_ACCESS).build());
        assertThat(users.getMe(UserRole.UNIT_ANALYST).getAllowedStorageIds()).doesNotContain(unit.getId());
        Allure.addAttachment("Outsider battalion", "id=" + unit.getId() + "; name=" + unit.getName());
        return unit.getName();
    }

    public UserFixture.BusinessActor actor() { prepare(); return actor; }
    public long rootId() { return rootId; }

    private JsonNode grantSnapshot(String userId) {
        return JSON.valueToTree(access.grants(userId, false).stream()
                .sorted(Comparator.comparing(com.erp.models.response.AccessGrantResponse::getId)).toList());
    }

    @Step("Restore role binding, revoke own actor grants, deactivate and verify cleanup")
    public void cleanup() {
        try {
            if (bound) apiExecutor.restoreDefaultSessionForRole(UserRole.UNIT_ANALYST);
        } finally {
            users.deactivateTrackedUsers();
            if (!TestArtifactCleanup.shouldSkipApiCleanup()) storages.deactivateTrackedStorages(UserRole.ADMIN);
        }
        if (actor != null) {
            assertThat(users.getUser(UserRole.ADMIN, actor.userId()).isEnabled()).isFalse();
            assertThat(access.grants(actor.userId(), false)).isEmpty();
            Allure.addAttachment("Analytics actor cleanup", "userId=" + actor.userId() + "; enabled=false; active grants=0");
        }
        if (sharedUserId != null) {
            assertThat(grantSnapshot(sharedUserId)).as("Спільний UNIT_ANALYST не змінено").isEqualTo(sharedGrants);
            Allure.addAttachment("Shared UNIT_ANALYST unchanged", "Shared grant snapshot is identical before and after the run.");
        }
    }
}
