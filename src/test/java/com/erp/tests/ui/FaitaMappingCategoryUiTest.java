package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.FaitaExpenseMappingFixture.Kind;
import com.erp.fixtures.FaitaMappingCategoryFixture;
import com.erp.pages.FaitaMappingCategoryPage;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.fasterxml.jackson.databind.*;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Integration") @Feature("Словники Файти — категорії у формі співставлення")
public class FaitaMappingCategoryUiTest extends BaseUITest {
    private FaitaMappingCategoryFixture fixture;
    private final ObjectMapper json = new ObjectMapper();

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void authenticateAdmin() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupOwnedCatalog() {
        if (fixture != null) { try { fixture.close(); } finally { fixture = null; } }
    }

    @Step("Перевірити default, зміну категорії, AND із назвою та скасування: {kind}, edit={edit}")
    private void verify(Kind kind, boolean edit, String testId, boolean keyboard) throws Exception {
        var dictionary = new FaitaMappingCategoryPage(page);
        dictionary.open().tab(kind);
        var endpoint = kind == Kind.AMMO ? ApiEndpointDefinition.FAITA_MAPPING_AMMO_GET
                : ApiEndpointDefinition.FAITA_MAPPING_INITIATORS_GET;
        var parameters = new LinkedHashMap<String, Object>(Map.of("page", 0, "size", 30, "sort", "name,asc"));
        var before = apiExecutor.executeWithQueryParams(endpoint, UserRole.ADMIN, parameters);
        assertThat(before.statusCode()).isEqualTo(200);
        JsonNode snapshot = json.readTree(before.asByteArray()).path("content");
        if (edit) {
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(dictionary.dataRows().first()).isVisible();
            dictionary.openEdit(0);
        } else {
            dictionary.unmatched(true);
            Locator button = dictionary.dataRows().first().getByRole(AriaRole.BUTTON,
                    new Locator.GetByRoleOptions().setName("Співставити").setExact(true));
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(button).isVisible();
            button.click();
        }
        String defaultName = kind == Kind.AMMO ? "Боєприпас" : "Ініціатори";
        String otherName = kind == Kind.AMMO ? "Ініціатори" : "Боєприпас";
        attachScreenshot(testId + " — початкова форма співставлення");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(dictionary.categories()).isVisible();
        if (!keyboard) {
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(dictionary.categories().locator("[data-slot='combobox-chip']"))
                    .hasText(new String[]{defaultName});
        } else {
            // This independent case covers explicit filtering, not defaults (asserted by mouse cases).
            dictionary.selectCategories(List.of(defaultName), true);
        }
        fixture = new FaitaMappingCategoryFixture(testContext, apiExecutor);
        fixture.prepare();
        dictionary.searchAndExpect(fixture, List.of(defaultName), fixture.marker, false, testId);
        dictionary.selectCategories(List.of(otherName), keyboard);
        dictionary.searchAndExpect(fixture, List.of(otherName), fixture.marker, false, testId);
        dictionary.searchAndExpect(fixture, List.of(otherName), fixture.marker + "-missing", true, testId);
        dictionary.selectCategories(List.of(defaultName, otherName), keyboard);
        dictionary.searchAndExpect(fixture, List.of(defaultName, otherName), fixture.marker, false, testId);
        dictionary.selectCategories(List.of(), keyboard);
        dictionary.searchAndExpect(fixture, List.of(), fixture.marker, false, testId);
        dictionary.cancelCreation();
        var after = apiExecutor.executeWithQueryParams(endpoint, UserRole.ADMIN, parameters);
        assertThat(after.statusCode()).isEqualTo(200);
        assertThat(json.readTree(after.asByteArray()).path("content")).as("Cancellation preserves visible aliases and siblings")
                .isEqualTo(snapshot);
        fixture.assertUnchanged();
        // Reopening the same form restores its tab-specific default, independent of previous filter state.
        if (edit) dictionary.openEdit(0);
        else dictionary.dataRows().first().getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Співставити").setExact(true)).click();
        if (!keyboard) com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                dictionary.categories().locator("[data-slot='combobox-chip']")).hasText(new String[]{defaultName});
        attachScreenshot(testId + " — повторне відкриття з початковою категорією");
        dictionary.cancelCreation();
    }

    @Test @TestCaseId("TC-FMAP-UI-020")
    public void ammoCreateCategoryFilter() throws Exception { verify(Kind.AMMO, false, "TC-FMAP-UI-020", false); }
    @Test @TestCaseId("TC-FMAP-UI-021")
    public void initiatorCreateCategoryFilter() throws Exception { verify(Kind.INITIATORS, false, "TC-FMAP-UI-021", false); }
    @Test @TestCaseId("TC-FMAP-UI-022")
    public void ammoEditCategoryFilter() throws Exception { verify(Kind.AMMO, true, "TC-FMAP-UI-022", false); }
    @Test @TestCaseId("TC-FMAP-UI-023")
    public void initiatorEditCategoryFilter() throws Exception { verify(Kind.INITIATORS, true, "TC-FMAP-UI-023", false); }

    @Test @TestCaseId("TC-FMAP-UI-024")
    @Description("Незалежна клавіатурна перевірка фільтрації в обох формах. Mouse-сценарії залишаються FAIL на дефекті накладання popup.")
    public void ammoKeyboardCategoryFilterBothForms() throws Exception {
        verify(Kind.AMMO, false, "TC-FMAP-UI-024", true);
        cleanupOwnedCatalog();
        verify(Kind.AMMO, true, "TC-FMAP-UI-024", true);
    }

    @Test @TestCaseId("TC-FMAP-UI-025")
    @Description("Незалежна клавіатурна перевірка фільтрації в обох формах. Mouse-сценарії залишаються FAIL на дефекті накладання popup.")
    public void initiatorKeyboardCategoryFilterBothForms() throws Exception {
        verify(Kind.INITIATORS, false, "TC-FMAP-UI-025", true);
        cleanupOwnedCatalog();
        verify(Kind.INITIATORS, true, "TC-FMAP-UI-025", true);
    }
}
