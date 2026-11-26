package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.UserRole;
import com.erp.fixtures.StorageRegionArchiveFixture;
import com.erp.fixtures.UserFixture;
import com.erp.fixtures.AccessFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.pages.StorageRegionArchivePage;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Master Data") @Feature("Location region archive")
public class StorageRegionArchiveUiTest extends BaseUITest {
    private StorageRegionArchiveFixture fixture;
    private UserFixture users;
    @BeforeMethod(alwaysRun = true)
    public void arrangeRegionArchiveUi() {
        fixture = new StorageRegionArchiveFixture(testContext, apiExecutor);
        users = new UserFixture(testContext, apiExecutor);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectAllLocationsView(UserRole.ADMIN);
    }
    @AfterMethod(alwaysRun = true)
    public void cleanupRegionArchiveUi() {
        try { if (fixture != null) fixture.cleanup(); }
        finally { if (users != null) users.deactivateTrackedUsers(); }
    }

    @Test @TestCaseId("TC-LRA-UI-001")
    public void cardShowsMergedRolesModeAndNavigableRegion() {
        var s = fixture.scenario("root");
        long third = fixture.region(s.target(), StorageAccessMode.FULL_ACCESS);
        fixture.regions.addRegionMembers(third, s.target().getId());
        fixture.regions.addRegionLocations(third, s.target().getId());
        var view = new StorageRegionArchivePage(page).open(s.target().getId());
        view.assertRegion(s.firstRegion(), "Повний доступ", "Учасник", "Локація");
        view.assertRegion(s.secondRegion(), "Регіони", "Учасник");
        view.assertRegion(third, "Повний доступ", "Учасник", "Локація", "Одержувач");
        view.attachScreenshot("TC-LRA-UI-001 — усі ролі й режими");
        view.card().getByTestId("storage-regions-row-" + third + "-link").click();
        page.waitForURL("**/storage-regions/" + third);
        assertThat(page.locator("h1")).containsText(fixture.regions.getById(UserRole.ADMIN, third).getName());
    }

    @Test @TestCaseId("TC-LRA-UI-002")
    public void emptyAndArchivedCardsKeepRegionSection() {
        var empty = fixture.root("ui-empty-");
        var view = new StorageRegionArchivePage(page).open(empty.getId());
        assertThat(view.card()).containsText("Локація не входить до жодного регіону");
        view.attachScreenshot("TC-LRA-UI-002 — порожній список");
        var s = fixture.scenario("root");
        assertThat(fixture.archive(UserRole.ADMIN, s.target().getId(), "KEEP_ALL").statusCode()).isEqualTo(200);
        view.open(s.target().getId());
        assertThat(page.getByTestId("storage-view-archived")).isVisible();
        view.assertRegion(s.firstRegion(), "Повний доступ", "Учасник", "Локація");
        view.assertRegion(s.secondRegion(), "Регіони", "Учасник");
        view.attachScreenshot("TC-LRA-UI-002 — архівована локація");
    }

    @DataProvider public Object[][] entries() {
        return new Object[][]{{"card"}, {"list"}, {"hierarchy"}, {"fly"}, {"crew"}};
    }
    @Test(dataProvider = "entries") @TestCaseId("TC-LRA-UI-003")
    public void everyManualEntryShowsRegionsAndCancelDoesNotMutate(String entry) {
        StorageRegionArchiveFixture.Scenario s;
        if (entry.equals("crew")) {
            var parent = fixture.root("crew-parent-");
            var fly = fixture.child(parent.getId(), "fly");
            var crew = fixture.child(fly.getId(), "crew");
            var control = fixture.root("crew-control-");
            long first = fixture.region(control, StorageAccessMode.FULL_ACCESS);
            long second = fixture.region(control, StorageAccessMode.REGIONS);
            fixture.regions.addRegionMembers(first, crew.getId(), control.getId());
            fixture.regions.addRegionLocations(first, crew.getId(), control.getId());
            fixture.regions.addRegionMembers(second, crew.getId());
            s = new StorageRegionArchiveFixture.Scenario(crew, control, fly, first, second);
        } else s = fixture.scenario(entry.equals("fly") ? "fly" : "root");
        var before = fixture.memberships(s.target().getId());
        var view = new StorageRegionArchivePage(page);
        view.openArchive(s, entry);
        assertThat(view.dialog().getByTestId("storage-archive-region-" + s.firstRegion())).containsText("Учасник");
        assertThat(view.dialog().getByTestId("storage-archive-region-" + s.firstRegion())).containsText("Локація");
        assertThat(view.dialog().getByTestId("storage-archive-region-" + s.secondRegion())).containsText("Учасник");
        view.attachScreenshot("TC-LRA-UI-003 — " + entry + " регіони перед архівуванням");
        view.cancel();
        fixture.assertActive(s.target().getId(), true);
        assertThat(fixture.memberships(s.target().getId())).containsExactlyInAnyOrderElementsOf(before);
        fixture.assertControl(s);
    }

    @DataProvider public Object[][] scopes() { return new Object[][]{{"KEEP_ALL"}, {"UNENROLL_ALL"}}; }
    @Test(dataProvider = "scopes") @TestCaseId("TC-LRA-UI-004")
    public void bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks(String scope) {
        var s = fixture.scenario("root");
        var before = fixture.memberships(s.target().getId());
        var view = new StorageRegionArchivePage(page);
        view.openArchive(s, "card");
        view.attachScreenshot("TC-LRA-UI-004 — " + scope);
        view.submit(s.target().getId(), scope);
        fixture.assertActive(s.target().getId(), false);
        if (scope.equals("UNENROLL_ALL")) assertThat(fixture.memberships(s.target().getId())).isEmpty();
        else assertThat(fixture.memberships(s.target().getId())).containsExactlyInAnyOrderElementsOf(before);
        view.open(s.target().getId());
        page.getByTestId("storage-view-unarchive").click();
        page.getByTestId("storage-unarchive-confirm").click();
        assertThat(page.getByTestId("storage-view-archive")).isVisible();
        fixture.assertActive(s.target().getId(), true);
        if (scope.equals("UNENROLL_ALL")) assertThat(fixture.memberships(s.target().getId())).isEmpty();
        else assertThat(fixture.memberships(s.target().getId())).containsExactlyInAnyOrderElementsOf(before);
        fixture.assertControl(s);
    }

    @Test @TestCaseId("TC-LRA-UI-005")
    @Description("Уточнення користувача 24.11.2026: поточний діалог залишаємо як є. Перевіряємо погоджені тексти, радіовибір, KEEP_ALL за замовчуванням і незмінність даних до підтвердження. Попередній FAIL за старим контрактом лишається в історії.")
    public void archiveDialogUsesAgreedQuestionAndActionLabels() {
        var s = fixture.scenario("root");
        var before = fixture.memberships(s.target().getId());
        var view = new StorageRegionArchivePage(page);
        view.openArchive(s, "card");
        for (String text : List.of("Архівувати локацію?",
                "Локація стане неактивною. Оберіть, що зробити з її регіонами.",
                "Залишити в регіонах", "Виключити з усіх регіонів"))
            assertThat(view.dialog()).containsText(text);
        var keep = view.dialog().getByTestId("storage-archive-scope-keep");
        var unenroll = view.dialog().getByTestId("storage-archive-scope-unenroll");
        assertThat(keep).hasAttribute("aria-checked", "true");
        assertThat(unenroll).hasAttribute("aria-checked", "false");
        assertThat(view.dialog().getByTestId("storage-archive-submit")).hasCount(1);
        assertThat(view.dialog().getByTestId("storage-archive-submit")).hasText("Архівувати");
        assertThat(view.dialog().getByTestId("storage-archive-cancel")).hasText("Скасувати");
        view.attachScreenshot("TC-LRA-UI-005 — погоджений діалог, KEEP_ALL за замовчуванням");
        unenroll.click();
        assertThat(unenroll).hasAttribute("aria-checked", "true");
        assertThat(keep).hasAttribute("aria-checked", "false");
        view.attachScreenshot("TC-LRA-UI-005 — погоджений вибір UNENROLL_ALL");
        fixture.assertActive(s.target().getId(), true);
        assertThat(fixture.memberships(s.target().getId())).containsExactlyInAnyOrderElementsOf(before);
        keep.click();
        assertThat(keep).hasAttribute("aria-checked", "true");
        view.cancel();
        fixture.assertActive(s.target().getId(), true);
        assertThat(fixture.memberships(s.target().getId())).containsExactlyInAnyOrderElementsOf(before);
        fixture.assertControl(s);
    }

    @Test @TestCaseId("TC-LRA-UI-007")
    @Description("Два POST regions з FULL_ACCESS/REGIONS та recipientStorage=target, без MEMBER/LOCATION. Реальна UI картка, обидві назви-посилання, режим і тільки Одержувач, клік обох посилань. Відомий дефект: GET повертає content=[] і картка порожня.")
    public void recipientOnlyRegionIsVisibleInCard() {
        var scenario = fixture.recipientScenario();
        var view = new StorageRegionArchivePage(page);
        var beforeTarget = fixture.storages.getById(UserRole.ADMIN, scenario.target().getId());
        try {
            for (var region : scenario.recipientRegions()) {
                var response = page.waitForResponse(r -> r.request().method().equals("GET")
                                && r.url().contains("/storages/" + scenario.target().getId() + "/regions?"),
                        () -> view.open(scenario.target().getId()));
                assertThat(response.status()).isEqualTo(200);
                Allure.addAttachment("TC-LRA-UI-007 — browser regions response", "application/json", response.text());
                view.attachScreenshot("TC-LRA-UI-007 — FULL_ACCESS і REGIONS, лише одержувач");
                for (var expected : scenario.recipientRegions()) {
                    view.assertRecipientRegion(expected.getId(), expected.getName(),
                            expected.getAccessMode().equals("FULL_ACCESS") ? "Повний доступ" : "Регіони");
                }
                assertThat(view.card().getByTestId("storage-regions-row-" + scenario.controlRegion().getId() + "-link"))
                        .hasCount(0);
                view.openRegion(region.getId(), region.getName());
                view.attachScreenshot("TC-LRA-UI-007 — перехід на " + region.getAccessMode());
            }
        } finally {
            fixture.assertRecipientScenarioUnchanged(scenario);
            assertThat(fixture.storages.getById(UserRole.ADMIN, scenario.target().getId()))
                    .usingRecursiveComparison().isEqualTo(beforeTarget);
        }
    }

    @Test @TestCaseId("TC-LRA-UI-006")
    public void readerSeesRegionsWithoutMutationActions() {
        var s = fixture.scenario("root");
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of("locations.view"));
        var access = new AccessFixture(testContext, apiExecutor);
        access.ensureGrants(actor.userId(), List.of(), List.of("location.read"), GrantScopeKind.LOCATION, s.target().getId());
        assertThat(access.hasEffectivePermission(actor.userId(), "location.read", s.target().getId())).isTrue();
        assertThat(access.hasEffectivePermission(actor.userId(), "locations.manage", null)).isFalse();
        browserContext.clearCookies();
        injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()), sessionCookieDomain());
        injectWorkspaceView(actor.username(), s.target().getId());
        var view = new StorageRegionArchivePage(page).open(s.target().getId());
        view.assertRegion(s.firstRegion(), "Повний доступ", "Учасник", "Локація");
        assertThat(page.getByTestId("storage-view-archive")).hasCount(0);
        assertThat(page.getByTestId("storage-regions-add")).hasCount(0);
        view.card().getByTestId("storage-regions-row-" + s.firstRegion() + "-menu").click();
        assertThat(page.getByTestId("storage-regions-row-" + s.firstRegion() + "-remove-member")).hasCount(0);
        assertThat(page.getByTestId("storage-regions-row-" + s.firstRegion() + "-remove-location")).hasCount(0);
        view.attachScreenshot("TC-LRA-UI-006 — читач без дій зміни");
        fixture.assertActive(s.target().getId(), true);
    }
}
