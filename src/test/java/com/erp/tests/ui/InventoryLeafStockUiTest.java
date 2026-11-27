package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.InventoryLeafStockFixture;
import com.erp.pages.UnitManagementPage;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-WMS-007 — leaf location stock")
public class InventoryLeafStockUiTest extends BaseUITest {
    private InventoryLeafStockFixture data;

    private UnitManagementPage arrange() {
        data = new InventoryLeafStockFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.target.getId());
        return new UnitManagementPage(page).openForStorage(data.target.getId())
                .waitForResourceInTable(data.resource.getName());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupLeafStock() {
        try { if (data != null) data.cleanup(); }
        finally { data = null; }
    }

    @Test
    @TestCaseId("TC-INV-LEAF-UI-001")
    @Story("Leaf: one quantity and working batch detail")
    @Description("Real /inventory hierarchy GET for an isolated leaf. Only Всього remains; its button opens the seeded batch. Control stock 99 must not appear or change.")
    public void leafShowsOneQuantityAndBatches() {
        var stock = arrange();
        Allure.step("Verify positive quantity and batch popup", () -> {
            assertThat(stock.getResourceTotalAmount(data.resource.getName())).isEqualTo(7.25);
            stock.clickResourceAmountLink(data.resource.getName()).waitForBatchNumber(data.batch);
            assertThat(stock.getVisibleBatchNumbers()).containsExactly(data.batch);
            stock.attachScreenshot("TC-INV-LEAF-UI-001 — leaf batch detail");
            stock.closeBatchDialog();
        });
        data.assertUnchanged();
        stock.attachScreenshot("TC-INV-LEAF-UI-001 — one quantity on leaf");
        assertThat(stock.getLocationColumnHeaders()).as("Leaf must not repeat Всього in a location column").isEmpty();
    }

    @Test
    @TestCaseId("TC-INV-LEAF-UI-002")
    @Story("Leaf: zero stock after filtering")
    @Description("Persist zero via inventory, reopen the same leaf, enable Показувати нульові залишки and search by the unique resource name. Zero is displayed only once.")
    public void zeroLeafDoesNotDuplicateQuantity() {
        var stock = arrange();
        data.makeZero();
        stock.refreshInventoryTable().setShowZeroStock(true)
                .searchAndWaitForResource(data.resource.getName(), data.resource.getName());
        assertThat(stock.getResourceTotalAmount(data.resource.getName())).isZero();
        data.assertUnchanged();
        stock.attachScreenshot("TC-INV-LEAF-UI-002 — zero leaf after search");
        assertThat(stock.getLocationColumnHeaders()).as("Zero stock must not restore redundant location column").isEmpty();
    }

    @Test
    @TestCaseId("TC-INV-LEAF-UI-003")
    @Story("A child without stock still makes this a parent")
    @Description("Create an empty child, reload the selected parent. Its own column must remain even when total equals own stock; child existence, rather than equality of amounts, determines leaf behavior.")
    public void emptyChildPreservesParentBreakdown() {
        var stock = arrange();
        data.addChild(0);
        stock.refreshInventoryTable().waitForResourceInTable(data.resource.getName());
        assertThat(stock.getResourceTotalAmount(data.resource.getName())).isEqualTo(7.25);
        data.assertUnchanged();
        stock.attachScreenshot("TC-INV-LEAF-UI-003 — parent with empty child");
        assertThat(stock.getLocationColumnHeaders()).anyMatch(h -> h.contains(data.target.getName()));
    }

    @Test
    @TestCaseId("TC-INV-LEAF-UI-004")
    @Story("Parent stock and transition back to leaf")
    @Description("Arrange target 7.25 and child 3.5; reload gives total 10.75 and both location columns. Archive that owned child, reload the same parent: total 7.25 and no duplicated location column.")
    public void parentBreakdownThenArchivedChildReturnsToLeaf() {
        var stock = arrange();
        var child = data.addChild(3.5);
        stock.refreshInventoryTable().waitForResourceInTable(data.resource.getName());
        assertThat(stock.getResourceTotalAmount(data.resource.getName())).isEqualTo(10.75);
        assertThat(stock.getLocationColumnHeaders())
                .anyMatch(h -> h.contains(data.target.getName()))
                .anyMatch(h -> h.contains(child.getName()));
        assertThat(stock.getResourceLocationAmount(data.resource.getName(), data.target.getName())).isEqualTo(7.25);
        assertThat(stock.getResourceLocationAmount(data.resource.getName(), child.getName())).isEqualTo(3.5);
        data.assertUnchanged();
        stock.attachScreenshot("TC-INV-LEAF-UI-004 — parent breakdown");
        data.archiveChild(child);
        stock.refreshInventoryTable().waitForResourceInTable(data.resource.getName());
        assertThat(stock.getResourceTotalAmount(data.resource.getName())).isEqualTo(7.25);
        stock.attachScreenshot("TC-INV-LEAF-UI-004 — leaf after archiving child");
        assertThat(stock.getLocationColumnHeaders()).isEmpty();
    }
}
