package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ProductWeightFixture;
import com.erp.pages.ProductWeightPage;
import io.qameta.allure.*;
import org.testng.annotations.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Ресурси та залишки")
@Feature("Вага виробів")
public class ProductWeightUiTest extends BaseUITest {
    private ProductWeightFixture data;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    private void arrange(String property) {
        data = new ProductWeightFixture(testContext, apiExecutor);
        data.arrange(property);
        injectWorkspaceView(UserRole.ADMIN, data.storageId);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupWeightData() { if (data != null) { try { data.cleanup(); } finally { data = null; } } }

    @Test @TestCaseId("TC-RES-WEIGHT-UI-001")
    @Description("ADMIN: реальні ресурси та залишки; PRODUCTION output 1480–1500 г, property=777. "
            + "Властивості містять Вага: 1490 г, без дубля Вага, г; під назвою залишків 1490 г, "
            + "не 4470 для stock=3. Після reload значення збережено; sibling/input та кількості незмінні.")
    public void techMapWeightIsVisibleInResourcesAndInventory() {
        arrange("777");
        data.map("1480", "1500");
        data.stock();
        var ui = new ProductWeightPage(page).resources(data.storageId, data.product.getName());
        ui.attachScreenshot("TC-RES-WEIGHT-UI-001 — Властивості ресурсу");
        ui.expectResourceWeight(data.product.getId(), data.product.getName(), 1490);
        ui.inventory(data.product.getName());
        ui.attachScreenshot("TC-RES-WEIGHT-UI-001 — вага під назвою залишків");
        ui.expectInventoryWeight(data.product.getId(), data.product.getName(), 1490);
        page.reload();
        ui.expectInventoryWeight(data.product.getId(), data.product.getName(), 1490);
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-RES-WEIGHT-UI-002")
    @Description("PRODUCTION без weightSpec, property=777: Властивості ресурсу зберігають Вага, г: 777; "
            + "залишки показують 777 г. Контрольний sibling=888 г; input без ваги не отримує рядка ваги.")
    public void propertyFallbackAndMissingWeightRenderCorrectly() {
        arrange("777");
        data.map(null, null);
        data.stock();
        var ui = new ProductWeightPage(page).resources(data.storageId, data.product.getName());
        ui.attachScreenshot("TC-RES-WEIGHT-UI-002 — fallback у Властивостях");
        assertThat(ui.properties(data.product.getName())).containsText("Вага, г: 777");
        assertThat(ui.resourceWeight(data.product.getId())).hasCount(0);
        ui.inventory(data.product.getName());
        ui.attachScreenshot("TC-RES-WEIGHT-UI-002 — fallback та сусідні ресурси в залишках");
        ui.expectInventoryWeight(data.product.getId(), data.product.getName(), 777);
        ui.expectInventoryWeight(data.control.getId(), data.control.getName(), 888);
        assertThat(ui.row(data.input.getName())).isVisible();
        assertThat(ui.inventoryWeight(data.input.getId())).hasCount(0);
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-RES-WEIGHT-UI-003")
    @Description("Погоджене правило: остання карта із вагою. Зберегти карту 1480–1500, потім новішу без ваги. "
            + "Відкрити Ресурси та Залишки реальними UI-переходами: 1490 г, попри property=777; незалежний sibling незмінний.")
    public void newerWeightlessMapKeepsEarlierWeightOnBothPages() {
        arrange("777");
        data.map("1480", "1500");
        data.map(null, null);
        data.stock();
        var ui = new ProductWeightPage(page).resources(data.storageId, data.product.getName());
        ui.attachScreenshot("TC-RES-WEIGHT-UI-003 — остання карта із вагою в Ресурсах");
        ui.expectResourceWeight(data.product.getId(), data.product.getName(), 1490);
        ui.inventory(data.product.getName());
        ui.attachScreenshot("TC-RES-WEIGHT-UI-003 — остання карта із вагою в Залишках");
        ui.expectInventoryWeight(data.product.getId(), data.product.getName(), 1490);
        data.assertUnchanged();
    }
}
