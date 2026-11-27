package com.erp.tests.functional.storage;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.response.ResourceResponse;
import com.erp.models.access.GrantScopeKind;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.*;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Master Data") @Feature("Location region archive")
public class StorageRegionArchiveTest extends BaseFunctionalTest {
    private StorageRegionArchiveFixture fixture;
    private UserFixture users;
    private ResourceFixture resources;
    private ResourceResponse resource;

    @BeforeMethod(alwaysRun = true)
    public void arrangeFixtures() {
        fixture = new StorageRegionArchiveFixture(testContext, apiExecutor);
        users = new UserFixture(testContext, apiExecutor);
        resources = new ResourceFixture(testContext, apiExecutor);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupRegionArchive() {
        try {
            if (fixture != null) fixture.cleanup();
        } finally {
            if (resource != null) {
                assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200);
                resource = null;
            }
            if (users != null) users.deactivateTrackedUsers();
            apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR);
        }
    }

    @Test @TestCaseId("TC-LRA-API-001")
    @Description("Картка: усі три ролі, дедуплікація, обидва режими, пагінація, відсутність сторонніх регіонів.")
    public void allRolesAreDeduplicatedAndPaginated() {
        var s = fixture.scenario("root");
        long recipientRegion = fixture.region(s.target(), StorageAccessMode.FULL_ACCESS);
        fixture.regions.addRegionMembers(recipientRegion, s.target().getId());
        fixture.regions.addRegionLocations(recipientRegion, s.target().getId());
        fixture.region(s.control(), StorageAccessMode.FULL_ACCESS); // unrelated negative control
        var rows = fixture.memberships(s.target().getId());
        assertThat(rows).hasSize(3);
        var triple = rows.stream().filter(r -> ((Number)r.get("regionId")).longValue() == recipientRegion).findFirst().orElseThrow();
        assertThat((List<String>)triple.get("roles")).containsExactlyInAnyOrder("MEMBER", "LOCATION", "RECIPIENT");
        assertThat(rows).extracting(r -> r.get("accessMode")).contains("FULL_ACCESS", "REGIONS");
        Set<Long> paged = new HashSet<>();
        for (int page = 0; page < 3; page++) {
            var response = fixture.memberships(UserRole.ADMIN, s.target().getId(), page, 1);
            assertThat(response.statusCode()).isEqualTo(200);
            assertThat(response.jsonPath().getList("content")).hasSize(1);
            paged.add(response.jsonPath().getLong("content[0].regionId"));
        }
        assertThat(paged).containsExactlyInAnyOrder(s.firstRegion(), s.secondRegion(), recipientRegion);
        fixture.assertControl(s);
    }

    @Test @TestCaseId("TC-LRA-API-002")
    @Description("Реальний DELETE ?regionUnenrollmentScope=UNENROLL_ALL; повторні GET обох регіонів, історії та unarchive.")
    public void unenrollAllIsPersistedAuditedAndNotRestored() {
        var s = fixture.scenario("root");
        assertThat(fixture.archive(UserRole.ADMIN, s.target().getId(), "UNENROLL_ALL").statusCode()).isEqualTo(200);
        fixture.assertActive(s.target().getId(), false);
        assertThat(fixture.memberships(s.target().getId())).isEmpty();
        for (long region : List.of(s.firstRegion(), s.secondRegion())) {
            assertThat(fixture.regions.getRegionMembers(UserRole.ADMIN, region))
                    .noneMatch(x -> x.getStorageId().equals(s.target().getId()));
            assertThat(fixture.regions.getRegionLocations(UserRole.ADMIN, region))
                    .noneMatch(x -> x.getStorageId().equals(s.target().getId()));
            var history = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.STORAGE_REGION_GET_ENROLLMENT_HISTORY,
                    UserRole.ADMIN, Map.of("page", 0, "size", 100), region);
            assertThat(history.statusCode()).isEqualTo(200);
            Allure.addAttachment("Region " + region + " history", "application/json", history.asString());
            assertThat(history.asString()).contains("STORAGE_ARCHIVED", s.target().getName());
        }
        assertThat(apiExecutor.execute(ApiEndpointDefinition.STORAGE_PUT_UNARCHIVE,
                UserRole.ADMIN, null, s.target().getId()).statusCode()).isEqualTo(200);
        fixture.assertActive(s.target().getId(), true);
        assertThat(fixture.memberships(s.target().getId())).isEmpty();
        fixture.assertControl(s);
    }

    @DataProvider public Object[][] keepScopes() { return new Object[][]{{"KEEP_ALL"}, {null}}; }
    @Test(dataProvider = "keepScopes") @TestCaseId("TC-LRA-API-003")
    public void explicitAndDefaultKeepPreserveArchivedMemberships(String scope) {
        var s = fixture.scenario("root");
        var before = fixture.memberships(s.target().getId());
        assertThat(fixture.archive(UserRole.ADMIN, s.target().getId(), scope).statusCode()).isEqualTo(200);
        fixture.assertActive(s.target().getId(), false);
        assertThat(fixture.memberships(s.target().getId())).containsExactlyInAnyOrderElementsOf(before);
        fixture.assertControl(s);
    }

    @Test @TestCaseId("TC-LRA-API-004")
    public void activeChildBlocksArchiveWithoutChangingRegions() {
        var s = fixture.scenario("root");
        var child = fixture.child(s.target().getId(), "storage");
        var before = fixture.memberships(s.target().getId());
        var response = fixture.archive(UserRole.ADMIN, s.target().getId(), "UNENROLL_ALL");
        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(response.asString()).contains("Видалення не можливе - існують активні дочірні локації");
        fixture.assertActive(s.target().getId(), true);
        fixture.assertActive(child.getId(), true);
        assertThat(fixture.memberships(s.target().getId())).containsExactlyInAnyOrderElementsOf(before);
        fixture.assertControl(s);
    }

    @Test @TestCaseId("TC-LRA-API-005")
    public void stockBlocksArchiveWithoutChangingRegions() {
        var s = fixture.scenario("root");
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        resource = resources.createUniqueResource("ra-stock-");
        InventoryFixture inventory = new InventoryFixture(testContext, apiExecutor);
        inventory.resetResourceStock(s.target().getId(), resource.getId(), 3, UserRole.ADMIN);
        var before = fixture.memberships(s.target().getId());
        var stock = inventory.listItems(s.target().getId(), UserRole.ADMIN);
        var response = fixture.archive(UserRole.ADMIN, s.target().getId(), "UNENROLL_ALL");
        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(response.asString()).contains("Видалення не можливе через наявні не нульові залишки ресурсів:", resource.getName());
        fixture.assertActive(s.target().getId(), true);
        assertThat(fixture.memberships(s.target().getId())).containsExactlyInAnyOrderElementsOf(before);
        assertThat(inventory.listItems(s.target().getId(), UserRole.ADMIN)).usingRecursiveComparison().isEqualTo(stock);
        fixture.assertControl(s);
    }

    @Test @TestCaseId("TC-LRA-API-006")
    public void readerCanReadButCannotArchiveOrUnenroll() {
        var s = fixture.scenario("root");
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of("locations.view"));
        AccessFixture access = new AccessFixture(testContext, apiExecutor);
        access.ensureGrants(actor.userId(), List.of(), List.of("location.read"), GrantScopeKind.LOCATION, s.target().getId());
        assertThat(access.hasEffectivePermission(actor.userId(), "locations.view", null)).isTrue();
        assertThat(access.hasEffectivePermission(actor.userId(), "location.read", s.target().getId())).isTrue();
        assertThat(access.hasEffectivePermission(actor.userId(), "locations.manage", null)).isFalse();
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR, actor.username(), actor.password());
        assertThat(apiExecutor.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID,
                UserRole.DYNAMIC_GLOBAL_ACTOR, null, s.target().getId()).statusCode())
                .as("Precondition: actor can view this location card").isEqualTo(200);
        var before = fixture.memberships(s.target().getId());
        var read = fixture.memberships(UserRole.DYNAMIC_GLOBAL_ACTOR, s.target().getId(), 0, 500);
        assertThat(read.statusCode()).isEqualTo(200);
        assertThat(read.jsonPath().getList("content")).containsExactlyInAnyOrderElementsOf(before);
        for (String scope : List.of("KEEP_ALL", "UNENROLL_ALL")) {
            assertThat(fixture.archive(UserRole.DYNAMIC_GLOBAL_ACTOR, s.target().getId(), scope).statusCode()).isEqualTo(403);
        }
        var remove = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.STORAGE_REGION_DELETE_MEMBERS,
                UserRole.DYNAMIC_GLOBAL_ACTOR, Map.of("members", s.target().getId()), s.firstRegion());
        assertThat(remove.statusCode()).isEqualTo(403);
        var removeLocation = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.STORAGE_REGION_DELETE_LOCATIONS,
                UserRole.DYNAMIC_GLOBAL_ACTOR, Map.of("locations", s.target().getId()), s.firstRegion());
        assertThat(removeLocation.statusCode()).isEqualTo(403);
        fixture.assertActive(s.target().getId(), true);
        assertThat(fixture.memberships(s.target().getId())).containsExactlyInAnyOrderElementsOf(before);
        fixture.assertControl(s);
    }

    @Test @TestCaseId("TC-LRA-API-007")
    public void noRegionsArchivesNormally() {
        var target = fixture.root("empty-");
        assertThat(fixture.memberships(target.getId())).isEmpty();
        assertThat(fixture.archive(UserRole.ADMIN, target.getId(), null).statusCode()).isEqualTo(200);
        fixture.assertActive(target.getId(), false);
        assertThat(fixture.memberships(target.getId())).isEmpty();
    }

    @Test @TestCaseId("TC-LRA-API-009")
    @Description("Реальний GET /storages/{id}/regions?page=0&size=500 та size=1. Два POST regions з name/accessMode/recipientStorage, без додавання MEMBER/LOCATION. Очікуємо точні назви/режими й тільки RECIPIENT, totalElements=2; KEEP_ALL зберігає список. Відомий дефект: API повертає content=[] замість обох регіонів. Soft assertions дозволяють перевірити обидва стани, не приховуючи FAIL.")
    public void recipientOnlyRegionsAreListedBeforeAndAfterArchive() {
        var scenario = fixture.recipientScenario();
        long target = scenario.target().getId();
        var soft = new org.assertj.core.api.SoftAssertions();
        List<Map<String, Object>> expected = scenario.recipientRegions().stream()
                .map(r -> Map.<String, Object>of("regionId", r.getId(), "name", r.getName(),
                        "accessMode", r.getAccessMode(), "roles", List.of("RECIPIENT"))).toList();
        for (boolean archived : List.of(false, true)) {
            var response = fixture.memberships(UserRole.ADMIN, target, 0, 500);
            assertThat(response.statusCode()).isEqualTo(200);
            List<Map<String, Object>> rows = response.jsonPath().getList("content");
            // JSON small integers deserialize as Integer; compare the numeric value consistently.
            rows.forEach(r -> r.put("regionId", ((Number) r.get("regionId")).longValue()));
            soft.assertThat(rows).as("Only recipient regions; archived=%s", archived)
                    .containsExactlyInAnyOrderElementsOf(expected);
            soft.assertThat(response.jsonPath().getInt("page.totalElements"))
                    .as("Recipient count; archived=%s", archived).isEqualTo(2);
            Set<Long> paged = new HashSet<>();
            for (int page = 0; page < 2; page++) {
                var small = fixture.memberships(UserRole.ADMIN, target, page, 1);
                assertThat(small.statusCode()).isEqualTo(200);
                List<Number> ids = small.jsonPath().getList("content.regionId");
                soft.assertThat(ids).as("Page %s; archived=%s", page, archived).hasSize(1);
                soft.assertThat(small.jsonPath().getInt("page.totalElements")).isEqualTo(2);
                ids.forEach(id -> paged.add(id.longValue()));
            }
            soft.assertThat(paged).containsExactlyInAnyOrderElementsOf(
                    scenario.recipientRegions().stream().map(r -> r.getId()).toList());
            soft.assertThat(fixture.memberships(scenario.control().getId()))
                    .extracting(r -> ((Number) r.get("regionId")).longValue())
                    .containsExactly(scenario.controlRegion().getId());
            fixture.assertRecipientScenarioUnchanged(scenario);
            if (!archived) {
                assertThat(fixture.archive(UserRole.ADMIN, target, "KEEP_ALL").statusCode()).isEqualTo(200);
                fixture.assertActive(target, false);
            }
        }
        soft.assertAll();
    }

    @Test @TestCaseId("TC-LRA-API-008")
    @Description("Одночасні сумісні UNENROLL_ALL для двох учасників спільних регіонів. Barrier; перевірка перекриття клієнтських запитів, GET обох локацій і незалежного контролю.")
    public void concurrentArchivesDoNotLoseUnrelatedMemberships() throws Exception {
        var s = fixture.scenario("root");
        var second = fixture.root("parallel-");
        fixture.regions.addRegionMembers(s.firstRegion(), second.getId());
        fixture.regions.addRegionLocations(s.firstRegion(), second.getId());
        fixture.memberships(s.target().getId()); // warm session before barrier
        CyclicBarrier barrier = new CyclicBarrier(2);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        record Attempt(long start, long end, int status) { }
        try {
            List<Future<Attempt>> futures = new ArrayList<>();
            for (long id : List.of(s.target().getId(), second.getId())) futures.add(pool.submit(() -> {
                barrier.await(15, TimeUnit.SECONDS);
                long start = System.nanoTime();
                int status = fixture.archive(UserRole.ADMIN, id, "UNENROLL_ALL").statusCode();
                return new Attempt(start, System.nanoTime(), status);
            }));
            Attempt a = futures.get(0).get(60, TimeUnit.SECONDS), b = futures.get(1).get(60, TimeUnit.SECONDS);
            Allure.addAttachment("Concurrent client intervals", a + "\n" + b);
            assertThat(Math.max(a.start(), b.start())).isLessThan(Math.min(a.end(), b.end()));
            assertThat(List.of(a.status(), b.status())).containsOnly(200);
            for (long id : List.of(s.target().getId(), second.getId())) {
                fixture.assertActive(id, false);
                assertThat(fixture.memberships(id)).isEmpty();
            }
            fixture.assertControl(s);
        } finally { pool.shutdownNow(); }
    }
}
