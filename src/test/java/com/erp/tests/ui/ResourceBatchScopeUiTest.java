package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceBatchScopeFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.ResourcesListPage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Resources")
@Feature("Batch accounting scope in a location hierarchy")
public class ResourceBatchScopeUiTest extends BaseUITest {
    private static final String WITH_CHILDREN = "Застосувати до цієї і всіх дочірніх локацій";
    private static final String ONLY_THIS = "Застосувати лише для цієї локації";
    private ResourceBatchScopeFixture fixture;
    private ResourceBatchScopeFixture.Hierarchy locations;
    private ResourceResponse resource;

    @BeforeMethod(alwaysRun = true)
    public void createBatchScopeData() {
        fixture = new ResourceBatchScopeFixture(testContext, apiExecutor);
        locations = fixture.createHierarchy();
        resource = fixture.createResource();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupBatchScopeData() {
        if (fixture != null) {
            fixture.cleanup();
            fixture = null;
        }
    }

    @Test
    @TestCaseId("TC-MIB-SCOPE-UI-001")
    public void modalDefaultsToCascadeForBothSwitchDirections() {
        var list = openResources(locations.parent());
        openAndCheckDialog(list, true, "TC-MIB-SCOPE-UI-001 — enabling");
        assertThat(list.manualBatchSwitch(resource.getId())).hasAttribute("aria-checked", "false");
        confirm(list, locations.parent(), true, true);
        assertPersisted(locations.child(), true);
        assertPersisted(locations.grandchild(), true);

        openAndCheckDialog(list, false, "TC-MIB-SCOPE-UI-001 — disabling");
        list.batchScopeDialog().getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Скасувати").setExact(true)).click();
        assertThat(list.batchScopeDialog()).isHidden();
        assertThat(list.manualBatchSwitch(resource.getId())).hasAttribute("aria-checked", "true");
        assertPersisted(locations.parent(), true);
        assertPersisted(locations.child(), true);
        assertPersisted(locations.grandchild(), true);

        openAndCheckDialog(list, false, "TC-MIB-SCOPE-UI-001 — reopened after cancel");
        confirm(list, locations.parent(), false, true);
        assertPersisted(locations.child(), false);
        assertPersisted(locations.grandchild(), false);
    }

    @Test
    @TestCaseId("TC-MIB-SCOPE-UI-002")
    public void onlyThisLocationPersistsAndLeavesChildrenIndependent() {
        fixture.set(locations.child(), resource.getId(), true, false);
        var list = openResources(locations.parent());
        for (boolean enabled : new boolean[]{true, false}) {
            openAndCheckDialog(list, enabled, "TC-MIB-SCOPE-UI-002 — default before changing scope");
            radio(list.batchScopeDialog(), ONLY_THIS).click();
            assertThat(radio(list.batchScopeDialog(), ONLY_THIS)).hasAttribute("aria-checked", "true");
            list.attachScreenshot("TC-MIB-SCOPE-UI-002 — only the selected location");
            confirm(list, locations.parent(), enabled, false);
            assertPersisted(locations.child(), true);
            assertPersisted(locations.grandchild(), false);
        }
    }

    @Test
    @TestCaseId("TC-MIB-SCOPE-UI-003")
    public void nonProducingParentConfirmsCascadeWithoutScopeChoice() {
        long nonProducingChild = fixture.createNonProducingChild(locations.root());
        var list = openResources(locations.root());

        for (boolean enabled : new boolean[]{true, false}) {
            Allure.step("Verify confirmation for a parent without production", () -> {
                Locator dialog = openBatchScopeDialog(list, enabled);
                assertThat(dialog.getByRole(AriaRole.RADIO)).hasCount(0);
                assertThat(dialog.getByText("Налаштування застосується до всіх дочірніх виробничих локацій.",
                        new Locator.GetByTextOptions().setExact(false))).isVisible();
                list.attachScreenshot("TC-MIB-SCOPE-UI-003 — " + (enabled ? "enable" : "disable") + " on descendants");
            });
            confirm(list, locations.root(), enabled, true);
            for (long descendant : locations.producingLocations()) {
                assertPersisted(descendant, enabled);
            }
            assertPersisted(nonProducingChild, false);
        }
    }

    private ResourcesListPage openResources(long location) {
        var list = new ResourcesListPage(page).open();
        var sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        String name = fixture.locationName(location);
        Allure.step("Select the parent in the workspace sidebar", () -> sidebar.selectWorkspaceByName(name));
        org.assertj.core.api.Assertions.assertThat(sidebar.getSelectedLocationName()).contains(name);
        return list.searchAndWait(resource.getName(), location);
    }

    private void openAndCheckDialog(ResourcesListPage list, boolean enabled, String screenshot) {
        Allure.step("Toggle batch accounting and verify the available scopes", () -> {
            Locator dialog = openBatchScopeDialog(list, enabled);
            list.attachScreenshot(screenshot);
            assertThat(dialog.getByRole(AriaRole.RADIO)).hasCount(2);
            assertThat(radio(dialog, WITH_CHILDREN)).hasAttribute("aria-checked", "true");
            assertThat(radio(dialog, ONLY_THIS)).hasAttribute("aria-checked", "false");
        });
    }

    private Locator openBatchScopeDialog(ResourcesListPage list, boolean enabled) {
        Locator toggle = list.manualBatchSwitch(resource.getId());
        assertThat(toggle).hasAttribute("aria-checked", Boolean.toString(!enabled));
        toggle.click();
        Locator dialog = list.batchScopeDialog();
        String title = enabled ? "Увімкнути попартійний облік" : "Вимкнути попартійний облік";
        assertThat(dialog.getByRole(AriaRole.HEADING,
                new Locator.GetByRoleOptions().setName(title).setExact(true))).isVisible();
        return dialog;
    }

    private void confirm(ResourcesListPage list, long location, boolean enabled, boolean includeChildren) {
        Allure.step("Confirm the selection and verify what the browser saved", () -> {
            var response = list.confirmBatchScope(location, resource.getId());
            var body = JsonPath.from(response.request().postData());
            org.assertj.core.api.Assertions.assertThat(response.status()).isBetween(200, 299);
            org.assertj.core.api.Assertions.assertThat(body.getMap("$"))
                    .containsEntry("enabled", enabled).containsEntry("includeChildren", includeChildren);
            assertThat(list.batchScopeDialog()).isHidden();
            assertThat(list.manualBatchSwitch(resource.getId())).hasAttribute("aria-checked", Boolean.toString(enabled));
            assertPersisted(location, enabled);
        });
    }

    private void assertPersisted(long location, boolean enabled) {
        org.assertj.core.api.Assertions.assertThat(fixture.selected(location).contains(resource.getId()))
                .as("Persisted batch accounting for resource %s at location %s", resource.getId(), location)
                .isEqualTo(enabled);
    }

    private Locator radio(Locator dialog, String label) {
        return dialog.getByRole(AriaRole.RADIO, new Locator.GetByRoleOptions().setName(label).setExact(true));
    }
}
