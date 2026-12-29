package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.FlatCategoryFilterFixture;
import com.erp.pages.FlatCategoryFilterPage;
import io.qameta.allure.*;
import org.testng.annotations.*;

@Epic("Shared filters")
@Feature("Ієрархія категорій у спільних фільтрах")
@Severity(SeverityLevel.NORMAL)
public class FlatCategoryFiltersUiTest extends BaseUITest {
    private FlatCategoryFilterFixture data;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new FlatCategoryFilterFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.storage.getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupCategories() { if (data != null) data.cleanup(); }

    @AfterMethod(alwaysRun = true)
    public void assertCategoryIsolation() { if (data != null && data.sibling != null) data.assertUnchanged(); }

    @DataProvider public Object[][] tabs() {
        return new Object[][]{{"active"}, {"sent"}, {"received"}, {"lost"}};
    }

    private void hierarchy(String screen, String testId) {
        new FlatCategoryFilterPage(page, screen).open().assertHierarchy(data, testId);
    }
    private void selection(String screen, String testId) {
        new FlatCategoryFilterPage(page, screen).open().assertSelection(data, testId);
    }

    @Test @TestCaseId("TC-CAT-FLAT-UI-001")
    public void resourcesShowHierarchy() { hierarchy("resources", "TC-CAT-FLAT-UI-001"); }

    @Test @TestCaseId("TC-CAT-FLAT-UI-002")
    public void techMapsShowHierarchy() { hierarchy("technological-maps", "TC-CAT-FLAT-UI-002"); }

    @Test @TestCaseId("TC-CAT-FLAT-UI-003")
    public void productionShowsHierarchy() { hierarchy("production", "TC-CAT-FLAT-UI-003"); }

    @Test(dataProvider = "tabs") @TestCaseId("TC-CAT-FLAT-UI-004")
    public void relocationsShowHierarchy(String tab) { hierarchy("relocations:" + tab, "TC-CAT-FLAT-UI-004"); }

    @Test @TestCaseId("TC-CAT-FLAT-UI-005")
    public void resourceSelection() { selection("resources", "TC-CAT-FLAT-UI-005"); }

    @Test @TestCaseId("TC-CAT-FLAT-UI-006")
    @Description("Реальний UI вибирає root; список має включати виходи root,child,grandchild. Після окремого child лише child,grandchild; сторонні виходи відсутні. Перевіряється результат незалежно від місця розгортання піддерева.")
    public void techMapSelection() { selection("technological-maps", "TC-CAT-FLAT-UI-006"); }

    @Test @TestCaseId("TC-CAT-FLAT-UI-007")
    public void productionSelection() { selection("production", "TC-CAT-FLAT-UI-007"); }

    @Test(dataProvider = "tabs") @TestCaseId("TC-CAT-FLAT-UI-008")
    public void relocationSelection(String tab) { selection("relocations:" + tab, "TC-CAT-FLAT-UI-008"); }
}
