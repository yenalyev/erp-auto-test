package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.fixtures.BattalionLocationFilterFixture;
import com.erp.pages.*;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory") @Feature("CPMA-5879 — battalion location filter")
public class BattalionLocationFilterUiTest extends BaseUITest {
    private BattalionLocationFilterFixture data;

    @BeforeClass(alwaysRun = true)
    public void prepareFilter() {
        data = new BattalionLocationFilterFixture(testContext, apiExecutor);
        data.prepare();
        data.bindActor(data.users.createBusinessActor(getPlaywrightSessionProvider(),
                BusinessRole.BUSINESS_UNIT_OWNER, List.of(data.battalion)));
    }

    @AfterClass(alwaysRun = true)
    public void cleanupFilter() { if (data != null) data.cleanup(); }

    private UnitManagementPage openStock() {
        injectSessionCookies(cachedSessionCookies(BattalionLocationFilterFixture.ACTOR), sessionCookieDomain());
        injectWorkspaceView(data.actor.username(), data.battalion.getId());
        page.setViewportSize(1600, 1000);
        return new UnitManagementPage(page).open().searchAndWaitForResource(data.resource.getName(), data.resource.getName());
    }

    private void amount(UnitManagementPage stock, double expected) {
        try { page.waitForCondition(() -> {
            try { return stock.getResourceTotalAmount(data.resource.getName()) == expected; }
            catch (RuntimeException loading) { return false; }
        }); } catch (com.microsoft.playwright.TimeoutError timeout) {
            stock.attachScreenshot("Expected filtered amount " + expected + " — actual state");
        }
        assertThat(stock.getResourceTotalAmount(data.resource.getName())).isEqualTo(expected);
    }

    @Test @TestCaseId("TC-BAT-FILTER-UI-001")
    @Description("Non-admin battalion actor opens real Locations options, selects point A then point B and warehouse, checks exact displayed quantities and search intersection.")
    public void flyPointsCanBeSelectedAndComparedWithWarehouse() {
        var stock = openStock();
        var filter = new BattalionLocationFilterPage(page);
        var options = filter.options("");
        filter.attachScreenshot("TC-BAT-FILTER-UI-001 — available locations");
        assertThat(options).anyMatch(s -> s.contains(data.pointA.getName()))
                .anyMatch(s -> s.contains(data.pointB.getName())).anyMatch(s -> s.contains(data.warehouse.getName()));
        filter.select(data.pointA.getName());
        amount(stock, 7);
        assertThat(stock.getLocationColumnHeaders()).noneMatch(h -> h.contains(data.pointB.getName()) || h.contains(data.warehouse.getName()));
        stock.attachScreenshot("TC-BAT-FILTER-UI-001 — single point 7");
        filter.select(data.pointB.getName()).select(data.warehouse.getName());
        amount(stock, 31);
        assertThat(stock.getResourceLocationAmount(data.resource.getName(), data.pointA.getName())).isEqualTo(7);
        assertThat(stock.getResourceLocationAmount(data.resource.getName(), data.pointB.getName())).isEqualTo(13);
        assertThat(stock.getResourceLocationAmount(data.resource.getName(), data.warehouse.getName())).isEqualTo(11);
        stock.attachScreenshot("TC-BAT-FILTER-UI-001 — comparison 7 + 13 + 11");
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-BAT-FILTER-UI-002")
    @Description("Real point selection and clear restore the battalion view; outsider point absent from the filter; all stock stays unchanged.")
    public void removingSelectionRestoresBattalionAndOutsiderIsAbsent() {
        var stock = openStock();
        double baseline = stock.getResourceTotalAmount(data.resource.getName());
        var filter = new BattalionLocationFilterPage(page);
        assertThat(filter.options("")).noneMatch(s -> s.contains(data.outsider.getName()));
        filter.select(data.pointB.getName());
        amount(stock, 13);
        stock.attachScreenshot("TC-BAT-FILTER-UI-002 — point selected");
        filter.clear();
        stock.searchAndWaitForResource(data.resource.getName(), data.resource.getName());
        amount(stock, baseline);
        assertThat(stock.getLocationColumnHeaders()).anyMatch(h -> h.contains(data.warehouse.getName()));
        stock.attachScreenshot("TC-BAT-FILTER-UI-002 — battalion restored");
        data.assertUnchanged();
    }
}
