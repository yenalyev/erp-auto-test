package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.EquipmentResponse;
import com.erp.models.access.GrantScopeKind;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Reuses the quantity fixture's owned locations and GET-verified receipt/model cleanup. */
public class EquipmentBulkEditFixture extends BaseFixture {
    public final EquipmentQuantityFixture data;
    private final UserFixture users;
    private final AccessFixture access;
    private final List<String> actors = new ArrayList<>();

    public EquipmentBulkEditFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        data = new EquipmentQuantityFixture(context, executor);
        users = new UserFixture(context, executor);
        access = new AccessFixture(context, executor);
    }

    public void prepare() { data.prepare(); }

    @Step("Створити {count} власних одиниць {suffix} з джерелом {provider}")
    public List<Long> create(String suffix, int count, EquipmentProvider provider, boolean controlLocation) {
        var request = data.item(suffix).count(count).provider(provider).build();
        var location = controlLocation ? data.controlId : data.targetId;
        var ids = data.assertCreated(data.create(data.request(location, request)), request, location, count)
                .stream().map(EquipmentResponse::getId).toList();
        for (Long id : ids) assertThat(read(id).get("provider")).isEqualTo(provider.name());
        return ids;
    }

    @Step("PUT джерела постачання для {ids}")
    public Response update(List<Long> ids, String provider, UserRole role) {
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("ids", ids); payload.put("provider", provider);
        var response = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_UPDATE_PROVIDER, role, payload);
        Allure.addAttachment("Bulk provider HTTP", "application/json", response.asString(), ".json");
        return response;
    }

    @Step("GET повного snapshot одиниці {id}")
    public Map<String, Object> read(Long id) {
        var response = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, id);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        return new LinkedHashMap<>(response.jsonPath().getMap("$"));
    }

    public Map<Long, Map<String, Object>> snapshots(Collection<Long> ids) {
        Map<Long, Map<String, Object>> result = new LinkedHashMap<>();
        ids.forEach(id -> result.put(id, read(id))); return result;
    }

    @Step("Повторним GET перевірити точну зміну лише provider")
    public void assertProviderOnly(Map<Long, Map<String, Object>> before, String provider) {
        before.forEach((id, old) -> {
            var after = read(id);
            assertThat(after.get("provider")).isEqualTo(provider);
            var expected = new LinkedHashMap<>(old); expected.put("provider", provider);
            // Persistence metadata may advance; every business field must stay unchanged.
            for (String metadata : List.of("version", "updatedAt")) { after.remove(metadata); expected.remove(metadata); }
            assertThat(after).isEqualTo(expected);
        });
    }

    public void assertUnchanged(Map<Long, Map<String, Object>> before) {
        before.forEach((id, old) -> assertThat(read(id)).as("Unchanged equipment %s", id).isEqualTo(old));
    }

    @Step("Створити scoped актора без редагування контрольної локації")
    public UserRole bindActor(PlaywrightSessionProvider playwright, boolean editor) {
        var actor = users.createPermissionActor(playwright, List.of(), List.of());
        actors.add(actor.userId());
        access.ensureGrants(actor.userId(), List.of(), List.of("equipment.read", "location.read"),
                GrantScopeKind.LOCATION, data.targetId);
        access.ensureGrants(actor.userId(), List.of(), List.of("equipment.read"),
                GrantScopeKind.LOCATION, data.controlId);
        if (editor) access.ensureGrants(actor.userId(), List.of(), List.of("equipment.update"),
                GrantScopeKind.LOCATION, data.targetId);
        assertThat(access.hasEffectivePermission(actor.userId(), "equipment.update", data.targetId)).isEqualTo(editor);
        assertThat(access.hasEffectivePermission(actor.userId(), "equipment.update", data.controlId)).isFalse();
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, actor.username(), actor.password());
        apiExecutor.sessionCookies(UserRole.DYNAMIC_LOCATION_OWNER);
        return UserRole.DYNAMIC_LOCATION_OWNER;
    }

    @Step("Cleanup власних акторів, одиниць, моделей і локацій з GET")
    public void cleanup() {
        try {
            apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER);
            users.deactivateTrackedUsers();
            for (var id : actors) assertThat(users.getUser(UserRole.ADMIN, id).isEnabled()).isFalse();
        } finally { data.cleanup(); }
    }
}
