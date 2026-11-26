package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.EntityChangeRequestFixture;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.ResourceRequestListPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import org.testng.annotations.*;

import static com.erp.fixtures.EntityChangeRequestFixture.success;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Catalog")
@Feature("REQ-ENTITY-CHANGE — Клікабельний рядок запиту на ресурси")
public class ResourceRequestRowUiTest extends BaseUITest {
    private EntityChangeRequestFixture data;

    @BeforeMethod(alwaysRun = true)
    public void arrange() {
        data = new EntityChangeRequestFixture(testContext, apiExecutor, true);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        page.navigate(ConfigProvider.getBaseUrl() + "/resources");
        new AppSidebarPage(page).waitForSidebarLoaded().selectWorkspaceByName(data.location.getName());
        page.setDefaultTimeout(10_000);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() { if (data != null) data.cleanup(); }

    @DataProvider public Object[][] requestTypes() { return new Object[][]{{false}, {true}}; }
    @DataProvider public Object[][] closedStatuses() {
        return new Object[][]{{"CANCELLED"}, {"REJECTED"}, {"APPLIED"}};
    }

    @Test(dataProvider = "requestTypes", groups = "resource-request-row") @TestCaseId("TC-ECR-RES-UI-002")
    @Description("AC-11. CREATE і UPDATE: справжні кліки в усі комірки та padding рядка; GET деталей саме вибраного ID; незмінність запиту/каталогу.")
    public void resourceOpenRequestWholeRowOpensDetails(boolean update) {
        checkWholeRow(data.create(update), false, "TC-ECR-RES-UI-002");
    }

    @Test(dataProvider = "closedStatuses", groups = "resource-request-row") @TestCaseId("TC-ECR-RES-UI-003")
    @Description("AC-11. CANCELLED, REJECTED, APPLIED: усі комірки, включно з рішенням, та padding відкривають перегляд без зміни даних.")
    public void resourceClosedRequestWholeRowOpensDetails(String status) {
        long id = data.create(true);
        if ("CANCELLED".equals(status)) success(apiExecutor.execute(data.endpoint("CANCEL"), UserRole.ADMIN, null, id));
        else success(data.decide(id, "APPLIED".equals(status), data.marker + " decision"));
        assertThat(data.read(id).jsonPath().getString("status")).isEqualTo(status);
        checkWholeRow(id, true, "TC-ECR-RES-UI-003");
    }

    @Step("Перевірити кожну комірку та вільні краї рядка")
    private void checkWholeRow(long id, boolean closed, String testId) {
        var before = data.read(id).jsonPath().getMap("");
        var sourceBefore = data.rawEntity(data.sourceId()).jsonPath().getMap("");
        var view = new ResourceRequestListPage(page).open(closed);
        int cells = view.cellCount(id);
        assertThat(cells).as("Усі очікувані колонки списку").isEqualTo(closed ? 8 : 7);
        view.attachScreenshot(testId + " — рядок перед кліками #" + id);
        for (int column = 0; column < cells; column++) {
            assertThat(view.clickCell(id, column, false).status()).isEqualTo(200);
            view.assertDetails(id, before.get("reason").toString(), data.read(id).jsonPath().getString("proposed.name"));
            view.attachScreenshot(testId + " — перегляд після кліку комірки " + column + " #" + id);
            view.backToList(id);
        }
        // The resource cell has a link: its padding proves the surrounding row is clickable too.
        for (int column : new int[]{0, 2, cells - 1}) {
            assertThat(view.clickCell(id, column, true).status()).isEqualTo(200);
            view.assertDetails(id, before.get("reason").toString(), data.read(id).jsonPath().getString("proposed.name"));
            view.attachScreenshot(testId + " — padding комірки " + column + " #" + id);
            view.backToList(id);
        }
        assertThat(data.read(id).jsonPath().getMap("")).isEqualTo(before);
        assertThat(data.rawEntity(data.sourceId()).jsonPath().getMap("")).isEqualTo(sourceBefore);
        data.assertSiblingUnchanged();
    }

    @Test(groups = "resource-request-row") @TestCaseId("TC-ECR-RES-UI-004")
    @Description("AC-11. Два власні сусідні запити CREATE/UPDATE: клік поза посиланням відкриває правильний ID; посилання ресурсу працює; обидва snapshots незмінні.")
    public void resourceRowSelectsCorrectRequestAndLinkStillWorks() {
        long first = data.create(false);
        long second = data.create(true);
        var firstBefore = data.read(first).jsonPath().getMap("");
        var secondBefore = data.read(second).jsonPath().getMap("");
        var view = new ResourceRequestListPage(page).open(false);
        for (long id : new long[]{first, second, first}) {
            var request = data.read(id);
            assertThat(view.clickCell(id, 3, false).status()).isEqualTo(200);
            view.assertDetails(id, request.jsonPath().getString("reason"), request.jsonPath().getString("proposed.name"));
            view.attachScreenshot("TC-ECR-RES-UI-004 — вибраний запит #" + id);
            view.backToList(id);
        }
        assertThat(view.clickResourceLink(second).status()).isEqualTo(200);
        view.assertDetails(second, secondBefore.get("reason").toString(), data.read(second).jsonPath().getString("proposed.name"));
        view.attachScreenshot("TC-ECR-RES-UI-004 — чинне посилання ресурсу");
        assertThat(data.read(first).jsonPath().getMap("")).isEqualTo(firstBefore);
        assertThat(data.read(second).jsonPath().getMap("")).isEqualTo(secondBefore);
        data.assertSourceFieldsUnchanged();
        data.assertSiblingUnchanged();
    }
}
