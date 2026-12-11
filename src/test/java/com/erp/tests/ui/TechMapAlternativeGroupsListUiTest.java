package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapMultiOutputFixture;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.TechnologicalMapsListPage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.List;

import static com.erp.data.factories.tech_map.TechnologicalMapDataFactory.alternativeGroup;
import static com.erp.data.factories.tech_map.TechnologicalMapDataFactory.alternativeResource;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Feature("REQ-MFG-001-ALT")
public class TechMapAlternativeGroupsListUiTest extends BaseUITest {
    private static final String CASE_ID = "TC-UI-TM-ALT-005";
    private TechMapMultiOutputFixture data;

    @Test
    @TestCaseId(CASE_ID)
    @Issue("CPMA-1249")
    @Description("На обох брейкпойнтах Сировина містить звичайний ресурс і групу з варіантами під її назвою. "
            + "Окремої колонки Взаємозамінні немає. Сусідній рядок показує лише власну сировину.")
    public void showsAlternativeGroupsInIngredientsAtBothBreakpoints() {
        data = new TechMapMultiOutputFixture(testContext, apiExecutor);
        data.prepare();
        String groupName = "Клей " + data.marker;
        var request = data.mapRequest("with-alternatives", data.raw,
                        List.of(new ResourceUsageRequest(data.bridge.getId(), 1.0)))
                .toBuilder().groups(List.of(alternativeGroup(groupName,
                        alternativeResource(data.first.getId(), 2.0, true),
                        alternativeResource(data.second.getId(), 3.5, false)))).build();
        var card = data.create(request);
        long storageId = data.location.getId();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, storageId);

        SoftAssertions.assertSoftly(checks -> {
            verifyListAtWidth(1600, card.getId(), groupName, checks);
            verifyListAtWidth(1482, card.getId(), groupName, checks);
        });
    }

    @Step("Перевірити сировину й альтернативи у списку техкарт на ширині {width} px")
    private void verifyListAtWidth(int width, long cardId, String groupName, SoftAssertions checks) {
        page.setViewportSize(width, 1000);
        var list = new TechnologicalMapsListPage(page).openForStorage(data.location.getId());
        list.filterByName(data.marker);
        assertThat(page.getByTestId("technological-map-row-" + cardId)).isVisible();
        assertThat(page.getByTestId("technological-map-row-" + data.sibling.getId())).isVisible();
        list.attachScreenshot(CASE_ID + " — список техкарт, " + width + " px");

        var removedHeader = page.getByRole(AriaRole.COLUMNHEADER,
                new Page.GetByRoleOptions().setName("Взаємозамінні").setExact(true));
        checks.assertThat(removedHeader.count()).as("Колонка «Взаємозамінні» на %s px", width).isZero();

        var ingredients = list.ingredientCell(cardId);
        var group = ingredients.getByRole(AriaRole.LISTITEM).filter(new Locator.FilterOptions()
                .setHas(page.getByText(groupName, new Page.GetByTextOptions().setExact(true))));
        checks.assertThat(ingredients.getByText(data.raw.getName().trim(), new Locator.GetByTextOptions()
                .setExact(true)).isVisible()).as("Звичайна сировина на %s px", width).isTrue();
        checks.assertThat(group.count()).as("Група всередині «Сировина» на %s px", width).isEqualTo(1);
        checks.assertThat(group.getByRole(AriaRole.LIST).getByRole(AriaRole.LISTITEM).all().stream()
                .filter(Locator::isVisible).map(Locator::innerText).map(String::strip)
                .map(text -> text.replaceAll("\\s+", " ")).toList())
                .as("Варіанти з нормами під назвою групи на %s px", width)
                .containsExactlyInAnyOrder(optionLabel(data.first, "2") + " ★", optionLabel(data.second, "3.5"));

        checks.assertThat(list.ingredientCell(data.sibling.getId()).innerText().replaceAll("\\s+", " ").strip())
                .as("Сировина сусідньої карти без груп на %s px", width)
                .isEqualTo(optionLabel(data.unused, "1"));
    }

    private static String optionLabel(ResourceResponse resource, String amount) {
        return resource.getName().trim() + " " + amount + " " + resource.getUnit().getShortName();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        if (data != null) {
            data.cleanup();
            data = null;
        }
    }
}
