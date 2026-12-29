package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.enums.UserRole;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.AccessRoleResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Named user-role assignment only: no direct logistics-request.create grant. */
public class TransportRequestRoleFixture extends TransportRequestFixture {
    public static final String ROLE_NAME = "Комірник: заявки на транспорт";
    public final UserRole allowed = UserRole.DYNAMIC_LOCATION_OWNER;
    public final UserRole denied = UserRole.DYNAMIC_GLOBAL_ACTOR;
    private final UserFixture actors;
    private final AccessFixture access;
    private final Map<UserRole, String> actorIds = new LinkedHashMap<>();
    private final Set<UserRole> bound = new HashSet<>();
    public AccessRoleResponse role;

    public TransportRequestRoleFixture(TestContext context, ApiExecutor api) {
        super(context, api);
        actors = new UserFixture(context, api); access = new AccessFixture(context, api);
    }
    @Step("Prepare equal location owners, assign exactly the named transport role to one")
    public void prepare(PlaywrightSessionProvider browser) {
        super.prepare();
        role = actors.transportRequestRole();
        Allure.addAttachment("Transport role catalog", TransportRequestVisibilityFixture.json(role));
        assertThat(role.getName()).isEqualTo(ROLE_NAME);
        assertThat(role.getPermissionKeys()).contains("logistics-request.create");
        for (var slot : List.of(allowed, denied)) {
            // The picker lists accessible locations. Keep the same two endpoints for both
            // actors so the named transport role is the only difference between them.
            var user = actors.createMultiLocationOwner(browser, List.of(from, to));
            actorIds.put(slot, user.userId()); manifest();
            if (slot == allowed) access.ensureGrants(user.userId(), List.of(ROLE_NAME), List.of(), GrantScopeKind.ALL, null);
            apiExecutor.setSessionForRole(slot, user.username(), user.password()); bound.add(slot);
        }
        assertRole(allowed, true); assertRole(denied, false);
    }
    private void manifest() {
        Allure.addAttachment("Transport role owned manifest", TransportRequestVisibilityFixture.json(Map.of(
                "marker", marker, "actors", actorIds.values(), "locations", List.of(from.getId(), to.getId(), control.getId(), external.getId()),
                "resource", resource.getId(), "requests", requestIds)));
    }
    @Step("Verify named role and canonical create permission for {actor}: {expected}")
    public void assertRole(UserRole actor, boolean expected) {
        var grants = access.grants(actorIds.get(actor), false);
        assertThat(grants.stream().anyMatch(g -> g.getRole() != null && role.getId().equals(g.getRole().getId()))).isEqualTo(expected);
        assertThat(grants.stream().noneMatch(g -> "logistics-request.create".equals(g.getPermissionKey()))).isTrue();
        assertThat(access.hasEffectivePermission(actorIds.get(actor), "logistics-request.create", null)).isEqualTo(expected);
        Allure.addAttachment("Transport role actor grants", TransportRequestVisibilityFixture.json(grants));
    }
    @Step("Assign/revoke only the named role on positive actor: {enabled}")
    public void setRole(boolean enabled) {
        if (enabled) access.ensureGrants(actorIds.get(allowed), List.of(ROLE_NAME), List.of(), GrantScopeKind.ALL, null);
        else for (var grant : access.grants(actorIds.get(allowed), false)) {
            if (grant.getRole() != null && role.getId().equals(grant.getRole().getId())) access.revoke(grant.getId(), "Owned transport-role test");
        }
        assertRole(allowed, enabled); assertRole(denied, false);
    }
    @Step("Snapshot every request from the owned source location")
    public Map<Long, Map<String, Object>> requests() {
        var r = query(LOGISTICS_LIST, UserRole.ADMIN, Map.of("fromStorageId", from.getId(), "size", 500)); ok(r);
        var result = new LinkedHashMap<Long, Map<String, Object>>();
        for (var row : r.jsonPath().getList("content", Map.class)) {
            long id = id(row); result.put(id, read(id));
        }
        return result;
    }
    @Step("Replay complete valid transport payload as {actor}; require 403 and zero inserted/changed requests")
    public void assertCannotCreate(UserRole actor, Map<String, Object> payload) {
        var before = requests(); var stock = stockSnapshot();
        var r = call(LOGISTICS_CREATE, actor, payload);
        if (r.statusCode() == 200) requestIds.add(r.jsonPath().getLong("id"));
        assertThat(r.statusCode()).as(r.asString()).isEqualTo(403);
        assertThat(requests()).isEqualTo(before); assertThat(stockSnapshot()).isEqualTo(stock);
    }
    @Step("Create request through named role, read it back and prove neighbouring requests/stock unchanged")
    public Map<String, Object> createAsKeeper(Map<String, Object> payload) {
        var before = requests(); var stock = stockSnapshot();
        var saved = create(payload, allowed); verifySaved(id(saved), allowed);
        var after = requests(); assertThat(after.remove(id(saved))).isNotNull();
        assertThat(after).isEqualTo(before); assertThat(stockSnapshot()).isEqualTo(stock); manifest();
        return saved;
    }
    public void verifySaved(long id, UserRole actor) {
        var saved = read(id, actor);
        assertThat(saved.get("createdBy")).isEqualTo(apiExecutor.usernameForRole(actor));
        assertThat(saved.get("status")).isEqualTo("NEW");
        assertThat(((Number) saved.get("fromStorageId")).longValue()).isEqualTo(from.getId());
        assertThat(((Number) saved.get("toStorageId")).longValue()).isEqualTo(to.getId());
        assertThat((List<?>) saved.get("cargo")).hasSize(1);
    }
    @Step("Cleanup named-role actors and all owned transport data; repeat GET verification")
    @Override public void cleanup() {
        var errors = new ArrayList<Throwable>();
        for (var slot : bound) attempt(errors, () -> apiExecutor.restoreDefaultSessionForRole(slot));
        attempt(errors, actors::deactivateTrackedUsers);
        for (var id : actorIds.values()) attempt(errors, () -> assertThat(actors.getUser(UserRole.ADMIN, id).isEnabled()).isFalse());
        attempt(errors, super::cleanup);
        Allure.addAttachment("Transport role cleanup verified", TransportRequestVisibilityFixture.json(Map.of(
                "errors", errors.stream().map(Throwable::toString).toList(), "actors", actorIds.values(), "requests", requestIds,
                "locations", from == null ? List.of() : List.of(from.getId(), to.getId(), control.getId(), external.getId()))));
        if (!errors.isEmpty()) { var failure = new AssertionError("Named transport role cleanup failed"); errors.forEach(failure::addSuppressed); throw failure; }
    }
    private static void attempt(List<Throwable> errors, Runnable action) { try { action.run(); } catch (Throwable e) { errors.add(e); } }
}
