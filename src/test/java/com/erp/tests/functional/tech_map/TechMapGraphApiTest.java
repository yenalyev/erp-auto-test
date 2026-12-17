package com.erp.tests.functional.tech_map;

import com.erp.annotations.TestCaseId;
import com.erp.models.access.GrantScopeKind;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapGraphFixture;
import com.erp.models.response.ResourceUsageResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Technological Maps")
@Feature("REQ-MFG-GRAPH")
public class TechMapGraphApiTest extends BaseFunctionalTest {
    private TechMapGraphFixture data;

    @BeforeClass(alwaysRun = true)
    public void seedGraph() { data = new TechMapGraphFixture(testContext, apiExecutor); data.prepare(); }

    @AfterClass(alwaysRun = true)
    public void cleanupGraph() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-TM-GRAPH-API-001")
    @Description("Реальний getChain(id): GET /technological-maps/{id}/chain без body. A→B→C→raw; незалежна карта виключена; повторний GET карт і версій підтверджує незмінність.")
    public void recursiveChainExcludesUnrelatedMaps() {
        var chain = data.chain(UserRole.ADMIN, data.root.getId());
        assertThat(chain.getElements()).extracting(TechnologicalMapResponse::getId)
                .containsExactlyInAnyOrder(data.root.getId(), data.middle.getId(), data.bottom.getId());
        assertThat(chain.getElements()).usingRecursiveFieldByFieldElementComparator()
                .containsExactlyInAnyOrder(data.root, data.middle, data.bottom);
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-TM-GRAPH-API-002")
    @Description("Default складова B альтернативної групи має B→C→raw. Chain повинен розгорнути її також. Відомий ризик: SQL chain обходить лише input_resource_usage, ігноруючи групи.")
    public void defaultAlternativeExpandsItsRecipe() {
        try {
            var chain = data.chain(UserRole.ADMIN, data.grouped.getId());
            Allure.addAttachment("TC-TM-GRAPH-API-002 — returned recipe IDs", "text/plain",
                    chain.getElements().stream().map(map -> map.getId() + ": " + map.getName())
                            .collect(java.util.stream.Collectors.joining("\n")));
            assertThat(chain.getElements()).extracting(TechnologicalMapResponse::getId)
                    .containsExactlyInAnyOrder(data.grouped.getId(), data.middle.getId(), data.bottom.getId());
        } finally {
            data.assertUnchanged();
        }
    }

    @Test @TestCaseId("TC-TM-GRAPH-API-005")
    @Description("CPMA-1237: GET /technological-maps/{id}/chain без body повертає обидва виходи з окремими нормами, спільний вхід і вкладені рецепти. Повторний GET перевіряє незмінність карт і версій.")
    public void multiOutputChainPreservesBothOutputsAndRecipe() {
        var map = data.createMultiOutputGraph(2);
        try {
            var chain = data.chain(UserRole.ADMIN, map.getId());
            Allure.step("Звірити точний склад chain із власними картами", () -> {
                assertThat(chain.getElements()).usingRecursiveFieldByFieldElementComparator()
                        .containsExactlyInAnyOrder(map, data.middle, data.bottom);
                var selected = chain.getElements().stream()
                        .filter(element -> element.getId().equals(map.getId())).findFirst().orElseThrow();
                assertThat(selected.getOutput()).extracting(ResourceUsageResponse::getAmount)
                        .containsExactlyInAnyOrder(2.0, 3.0);
            });
        } finally {
            data.assertUnchanged();
        }
    }

    @Test @TestCaseId("TC-TM-GRAPH-API-003")
    public void actorWithoutReadPermissionIsForbidden() {
        var actor = data.users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        data.trackActor(actor);
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR, actor.username(), actor.password());
        assertThat(data.access.hasEffectivePermission(actor.userId(), "tech-map.read", data.location.getId())).isFalse();
        var response = data.chainRaw(UserRole.DYNAMIC_GLOBAL_ACTOR, data.root.getId());
        assertThat(response.statusCode()).isEqualTo(403);
        assertThat(response.asString()).doesNotContain(data.root.getName(), data.raw.getName());
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-TM-GRAPH-API-004")
    public void scopedReaderCannotReadForeignRecipe() {
        var actor = data.users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        data.trackActor(actor);
        data.access.ensureGrants(actor.userId(), List.of(), List.of("tech-map.read"),
                GrantScopeKind.LOCATION, data.location.getId());
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR, actor.username(), actor.password());
        assertThat(data.access.hasEffectivePermission(actor.userId(), "tech-map.read", data.location.getId())).isTrue();
        assertThat(data.access.hasEffectivePermission(actor.userId(), "tech-map.read", data.control.getId())).isFalse();
        var chain = data.chain(UserRole.DYNAMIC_GLOBAL_ACTOR, data.root.getId());
        assertThat(chain.getElements()).extracting(TechnologicalMapResponse::getId)
                .containsExactlyInAnyOrder(data.root.getId(), data.middle.getId());
        data.assertUnchanged();
    }
}
