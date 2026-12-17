package com.erp.tests.functional.resource;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceBatchScopeFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.request.ResourceBatchSelectionRequest;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Resources")
@Feature("Batch accounting scope in a location hierarchy")
public class ResourceBatchScopeApiTest extends BaseFunctionalTest {
    private ResourceBatchScopeFixture fixture;
    private ResourceBatchScopeFixture.Hierarchy locations;
    private long resource;

    @BeforeMethod(alwaysRun = true)
    public void createBatchScopeData() {
        fixture = new ResourceBatchScopeFixture(testContext, apiExecutor);
        locations = fixture.createHierarchy();
        resource = fixture.createResource().getId();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupBatchScopeData() {
        if (fixture != null) {
            fixture.cleanup();
            fixture = null;
        }
    }

    @Test
    @TestCaseId("TC-MIB-SCOPE-API-001")
    public void cascadeSetsAndClearsNestedLocationsOnly() {
        long crew = fixture.createCrew(locations.parent());
        long flyPoint = fixture.createFlyPoint(locations.parent());
        long control = fixture.createControl(locations.root()).getId();
        long otherResource = fixture.createResource().getId();
        fixture.set(control, resource, true, false);
        fixture.set(locations.child(), otherResource, true, false);

        for (boolean enabled : List.of(true, false)) {
            fixture.set(locations.parent(), resource, enabled, true);
            assertThat(enabledLocations(locations.producingLocations()))
                    .containsExactlyInAnyOrderElementsOf(enabled ? locations.producingLocations() : List.of());
            assertThat(fixture.selected(crew)).as("Crew %s", crew).doesNotContain(resource);
            assertThat(fixture.selected(flyPoint)).as("Fly point %s", flyPoint).doesNotContain(resource);
            assertThat(fixture.selected(control)).as("Location outside the subtree %s", control).contains(resource);
            assertThat(fixture.selected(locations.child())).as("Other resource at child").contains(otherResource);
        }
    }

    @Test
    @TestCaseId("TC-MIB-SCOPE-API-002")
    public void onlyThisLocationPreservesMixedDescendantSettings() {
        fixture.set(locations.child(), resource, true, false);

        fixture.set(locations.parent(), resource, true, false);
        assertThat(enabledLocations(locations.producingLocations()))
                .containsExactlyInAnyOrder(locations.parent(), locations.child());

        fixture.set(locations.parent(), resource, false, false);
        assertThat(enabledLocations(locations.producingLocations())).containsExactly(locations.child());
    }

    @Test
    @TestCaseId("TC-MIB-SCOPE-API-003")
    public void cascadeLeavesNonProducingChildInFifo() {
        long nonProducing = fixture.createNonProducingChild(locations.parent());
        var subtree = List.of(locations.parent(), locations.child(), locations.grandchild(), nonProducing);
        assertThat(enabledLocations(subtree)).isEmpty();

        for (boolean enabled : List.of(true, false)) {
            fixture.set(locations.parent(), resource, enabled, true);
            assertThat(enabledLocations(subtree)).as("Enabled locations with cascade enabled=%s", enabled)
                    .containsExactlyInAnyOrderElementsOf(enabled ? locations.producingLocations() : List.of());
        }
    }

    @Test
    @TestCaseId("TC-MIB-SCOPE-API-004")
    public void locationHeadCanCascadeOnlyWithinAssignedBranch() {
        var control = fixture.createControl(locations.root());
        long controlChild = fixture.createProducingChild(control.getId());
        var users = new UserFixture(testContext, apiExecutor);
        UserRole scopedRole = UserRole.DYNAMIC_LOCATION_OWNER;
        UserFixture.BusinessActor actor = null;
        try {
            actor = users.createBusinessActor(getPlaywrightSessionProvider(),
                    BusinessRole.BUSINESS_UNIT_OWNER, List.of(control));
            apiExecutor.setSessionForRole(scopedRole, actor.username(), actor.password());
            var enable = new ResourceBatchSelectionRequest(true, true);

            var denied = fixture.update(scopedRole, locations.parent(), resource, enable);
            assertThat(denied.statusCode()).as("Cascading on a foreign branch").isEqualTo(403);
            assertThat(enabledLocations(locations.producingLocations())).isEmpty();

            var allowed = fixture.update(scopedRole, control.getId(), resource, enable);
            assertThat(allowed.statusCode()).as("Cascade on the assigned branch: %s", allowed.asString())
                    .isBetween(200, 299);
            assertThat(fixture.selected(control.getId())).contains(resource);
            assertThat(fixture.selected(controlChild)).contains(resource);
            assertThat(enabledLocations(locations.producingLocations())).isEmpty();
        } finally {
            apiExecutor.restoreDefaultSessionForRole(scopedRole);
            users.deactivateTrackedUsers();
            if (actor != null) {
                assertThat(users.getUser(UserRole.ADMIN, actor.userId()).isEnabled()).isFalse();
            }
        }
    }

    @Test
    @TestCaseId("TC-MIB-SCOPE-API-005")
    public void concurrentCascadesKeepAConsistentSubtree() throws Exception {
        apiExecutor.sessionCookies(UserRole.ADMIN);
        List<Long> subtree = locations.producingLocations();
        long control = fixture.createControl(locations.root()).getId();
        fixture.set(control, resource, true, false);

        var compatible = runTogether(true, true);
        assertThat(compatible).allSatisfy(result -> assertThat(result.status()).isBetween(200, 299));
        assertThat(enabledLocations(subtree)).containsExactlyInAnyOrderElementsOf(subtree);

        for (int attempt = 0; attempt < 3; attempt++) {
            fixture.set(locations.parent(), resource, false, true);
            fixture.set(locations.child(), resource, true, false);
            assertThat(enabledLocations(subtree)).containsExactly(locations.child());

            var opposed = runTogether(true, false);
            assertThat(opposed).allSatisfy(result -> assertThat(result.status()).isBetween(200, 299));
            assertThat(enabledLocations(subtree)).as("Enabled locations after concurrent cascade %s", opposed)
                    .isIn(Set.of(), Set.copyOf(subtree));
            assertThat(fixture.selected(control)).contains(resource);
        }
    }

    private Set<Long> enabledLocations(List<Long> storageIds) {
        var enabled = storageIds.stream().filter(id -> fixture.selected(id).contains(resource))
                .collect(Collectors.toSet());
        Allure.addAttachment("Batch selection read-back", "Locations " + storageIds + ", enabled " + enabled);
        return enabled;
    }

    private List<TimedResult> runTogether(boolean firstEnabled, boolean secondEnabled) throws Exception {
        var start = new CyclicBarrier(2);
        try (var executor = Executors.newFixedThreadPool(2)) {
            var first = executor.submit(() -> timedUpdate(start, firstEnabled));
            var second = executor.submit(() -> timedUpdate(start, secondEnabled));
            var a = first.get(60, TimeUnit.SECONDS);
            var b = second.get(60, TimeUnit.SECONDS);
            Allure.addAttachment("Concurrent HTTP requests", List.of(a, b).toString());
            assertThat(Math.max(a.started(), b.started())).as("Client HTTP request overlap")
                    .isLessThan(Math.min(a.finished(), b.finished()));
            return List.of(a, b);
        }
    }

    private TimedResult timedUpdate(CyclicBarrier start, boolean enabled) throws Exception {
        var request = new ResourceBatchSelectionRequest(enabled, true);
        start.await(10, TimeUnit.SECONDS);
        long started = System.nanoTime();
        var response = fixture.update(UserRole.ADMIN, locations.parent(), resource, request);
        return new TimedResult(enabled, started, System.nanoTime(), response.statusCode());
    }

    private record TimedResult(boolean enabled, long started, long finished, int status) {}
}
