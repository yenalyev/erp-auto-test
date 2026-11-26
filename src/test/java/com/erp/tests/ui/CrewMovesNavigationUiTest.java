package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.enums.LocationFeature;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.models.response.StorageResponse;
import com.erp.pages.CrewMovesPage;
import com.erp.pages.components.DateRangePickerComponent;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Read-only check of the deployed UI; no history is seeded or acknowledged. */
@Epic("Crews")
@Feature("Crew movement history")
public class CrewMovesNavigationUiTest extends BaseUITest {
    @Test @TestCaseId("TC-CMOV-UI-008")
    @Description("Read-only deployed UI: tab route, crew/point inputs, period picker and default only-unprocessed checkbox are available without JDBC or modifying existing events.")
    public void deployedMovementTabHasRequiredFilters() {
        var available = apiExecutor.execute(ApiEndpointDefinition.STORAGE_GET_MY_UNITS, UserRole.ADMIN);
        org.assertj.core.api.Assertions.assertThat(available.statusCode()).isEqualTo(200);
        var workspace = available.jsonPath().getList("", StorageResponse.class).stream()
                .filter(s -> s.getFeatures() != null && s.getFeatures().contains(LocationFeature.CREWS))
                .findFirst().orElseThrow(() -> new IllegalStateException("No selectable workspace with CREWS capability"));
        injectSessionCookies(authService.getSessionForUser(UserRole.ADMIN.getUsername(), UserRole.ADMIN.getPassword()), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, workspace.getId());
        var history = new CrewMovesPage(page).openViaTab();
        assertThat(page.getByTestId("crew-moves-filter-crew-name")).isVisible();
        assertThat(page.getByTestId("crew-moves-filter-fly-point-name")).isVisible();
        assertThat(page.getByTestId("crew-moves-filter-only-unprocessed")).isChecked();
        org.assertj.core.api.Assertions.assertThat(new DateRangePickerComponent(page, 5000).isVisible()).isTrue();
        history.attachScreenshot("TC-CMOV-UI-008 — deployed movement tab and filters");
    }
}
