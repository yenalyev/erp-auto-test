package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.InventorySortingFixture;
import com.erp.pages.UnitManagementPage;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-WMS-007 — sorting")
public class InventorySortingUiTest extends BaseUITest {
    private InventorySortingFixture data;

    @BeforeClass(alwaysRun = true)
    public void prepareSorting() {
        data = new InventorySortingFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupSorting() { if (data != null) data.cleanup(); }

    private UnitManagementPage openStock() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.target.getId());
        return new UnitManagementPage(page).openForStorage(data.target.getId())
                .waitForResourceInTable(data.names().getFirst()).waitForInventoryTableSettled();
    }

    @Test
    @TestCaseId("TC-INV-SORT-UI-001")
    @Story("AC-15 — default alerts first, then Resource A–Z within groups")
    @Description("User clarification: alerts affect default sorting only. B/Y have zero-stock alerts; N/Z are below limit; A/M have no alert. Default B/Y, N/Z, A/M with A-Z inside each group; zero alerts remain visible with showZeroStock=false.")
    public void defaultResourceAscending() {
        var stock = openStock();
        stock.attachScreenshot("TC-INV-SORT-UI-001 — default zero/low alerts and A-Z within groups");
        data.assertUnchanged();
        Allure.step("Default alerts have priority; each group remains A–Z", () -> {
            assertThat(stock.getOrderedResourceNames()).containsExactlyElementsOf(data.defaultOrder());
            assertThat(stock.hasResourceStatusText(data.names().get(3), UnitManagementPage.BADGE_ABSENT)).isTrue();
            assertThat(stock.hasResourceStatusText(data.names().get(5), UnitManagementPage.BADGE_ABSENT)).isTrue();
            assertThat(stock.hasResourceStatusText(data.names().get(2), UnitManagementPage.BADGE_BELOW_NORM)).isTrue();
            assertThat(stock.hasResourceStatusText(data.names().get(4), UnitManagementPage.BADGE_BELOW_NORM)).isTrue();
        });
    }

    @Test
    @TestCaseId("TC-INV-SORT-UI-002")
    @Story("AC-14 — Resource both directions")
    public void resourceBothDirections() {
        var stock = openStock();
        selectDirection(stock, "name", "asc");
        assertOrder(stock, "TC-INV-SORT-UI-002 — Resource ASC ignores alert priority", data.alphabeticalNames());
        selectDirection(stock, "name", "desc");
        assertOrder(stock, "TC-INV-SORT-UI-002 — Resource DESC ignores alert priority", data.alphabeticalNames().reversed());
        data.assertUnchanged();
    }

    @Test
    @TestCaseId("TC-INV-SORT-UI-003")
    @Story("AC-16 — first Total click DESC")
    @Description("One real click on Всього after fresh navigation: total,desc and UI 100/10/4/2.5/0/0; alert groups no longer have priority. Known frontend initializes the field with ASC. Equal totals have no prescribed tie-breaker.")
    public void firstTotalClickDescending() {
        var stock = openStock();
        String request = stock.clickInventorySort("total");
        stock.attachScreenshot("TC-INV-SORT-UI-003 — first Total click");
        data.assertUnchanged();
        Allure.step("First Total click must descend", () -> {
            org.assertj.core.api.SoftAssertions softly = new org.assertj.core.api.SoftAssertions();
            softly.assertThat(request).contains("total,desc");
            softly.assertThat(visibleAmounts(stock)).containsExactlyElementsOf(data.amountsAscending().reversed());
            softly.assertAll();
        });
    }

    @Test
    @TestCaseId("TC-INV-SORT-UI-004")
    @Story("AC-14 — numeric Total sorting and search regression")
    public void totalBothDirectionsAndSearch() {
        var stock = openStock();
        selectDirection(stock, "total", "asc");
        assertAmounts(stock, "TC-INV-SORT-UI-004 — numeric ASC ignores alert priority", data.amountsAscending());
        selectDirection(stock, "total", "desc");
        assertAmounts(stock, "TC-INV-SORT-UI-004 — numeric DESC ignores alert priority", data.amountsAscending().reversed());
        stock.searchAndWaitForResource("M-" + data.marker, data.names().get(1)).waitForInventoryTableSettled();
        assertOrder(stock, "TC-INV-SORT-UI-004 — search preserves matching resource", List.of(data.names().get(1)));
        assertThat(stock.getResourceTotalAmount(data.names().get(1))).isEqualTo(100);
        stock.search("").waitForResourceInTable(data.names().getFirst()).waitForInventoryTableSettled();
        assertAmounts(stock, "TC-INV-SORT-UI-004 — clearing search preserves DESC", data.amountsAscending().reversed());
        data.assertUnchanged();
    }

    private List<Double> visibleAmounts(UnitManagementPage stock) {
        assertThat(stock.getOrderedResourceNames()).containsExactlyInAnyOrderElementsOf(data.names());
        return stock.getOrderedResourceNames().stream().map(stock::getResourceTotalAmount).toList();
    }

    private void assertAmounts(UnitManagementPage stock, String label, List<Double> expected) {
        Allure.step(label, () -> {
            stock.attachScreenshot(label);
            assertThat(visibleAmounts(stock)).containsExactlyElementsOf(expected);
        });
    }

    /** AC-14 does not prescribe the complete click cycle; AC-16 separately asserts the first click. */
    private void selectDirection(UnitManagementPage stock, String field, String direction) {
        for (int i = 0; i < 3; i++) {
            if (stock.clickInventorySort(field).contains(field + "," + direction)) return;
        }
        throw new AssertionError("Cannot select " + field + "," + direction + " with header clicks");
    }

    private void assertOrder(UnitManagementPage stock, String label, List<String> expected) {
        Allure.step(label, () -> {
            stock.attachScreenshot(label);
            assertThat(stock.getOrderedResourceNames()).containsExactlyElementsOf(expected);
        });
    }
}
