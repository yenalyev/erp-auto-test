package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.TransportRequestRoleFixture;
import com.erp.pages.*;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Логістика") @Feature("Комірник: заявки на транспорт")
public class TransportRequestRoleTest extends BaseUITest {
    private TransportRequestRoleFixture f;
    private TransportRequestsPage ui;
    @BeforeClass(alwaysRun = true) public void arrangeRoles() { f = new TransportRequestRoleFixture(testContext, apiExecutor); f.prepare(getPlaywrightSessionProvider()); }
    @AfterClass(alwaysRun = true) public void cleanupRoles() { if (f != null) f.cleanup(); }
    @BeforeMethod(alwaysRun = true) public void rolePage() { ui = new TransportRequestsPage(page); }
    private void home(UserRole actor) {
        browserContext.clearCookies(); injectSessionCookies(cachedSessionCookies(actor), sessionCookieDomain());
        injectWorkspaceView(actor, f.from.getId()); page.navigate(ConfigProvider.getBaseUrl() + "/");
        // A single-location owner has no workspace combobox; the owned location is implicit.
        new AppSidebarPage(page).waitForSidebarLoaded();
        // Wait for the root route's initial redirect before clicking another sidebar route.
        page.waitForURL(ConfigProvider.getBaseUrl() + "/relocations");
    }
    private Locator mine() { return page.locator("[data-sidebar='sidebar'] a[href='/logistics/my-requests']"); }
    private void openForm() {
        home(f.allowed); assertThat(mine()).isVisible(); mine().click();
        page.waitForURL(ConfigProvider.getBaseUrl() + "/logistics/my-requests");
        ui.testId("logistics-my-create").click(); assertThat(ui.testId("logistics-form-submit")).isVisible(); ui.basic(f);
    }

    @Test(priority = 1) @TestCaseId("TC-TR-ROLE-UI-001")
    @Description("Уточнений контракт: саме роль користувача Комірник: заявки на транспорт, без прямого permission grant. Повний клієнтський payload from/to/loadingDate/loadingTime/cargo/comment; POST та GET власної заявки. Сусідні заявки, залишки й переміщення незмінні. Legacy TC ID збережено.")
    public void namedRoleCreatesRequestViaApi() {
        home(f.allowed); ui.attachScreenshot("TC-TR-ROLE-UI-001 — keeper with named role");
        f.assertRole(f.allowed, true); f.createAsKeeper(f.body());
    }
    @Test(priority = 2) @TestCaseId("TC-TR-ROLE-UI-002")
    @Description("Ідентичний керівник тієї самої локації RELOCATIONS, але без транспортної ролі та без альтернативного create grant. Той самий повний валідний POST має дати 403 без нових/змінених заявок та без stock effects.")
    public void keeperWithoutRoleCannotCreateViaApi() {
        home(f.denied); ui.attachScreenshot("TC-TR-ROLE-UI-002 — keeper without role");
        f.assertRole(f.denied, false); f.assertCannotCreate(f.denied, f.body());
    }
    @Test(priority = 3) @TestCaseId("TC-TR-ROLE-UI-003")
    @Description("Arrange створена заявка і збережений payload; відкликати лише названу роль; replay того самого POST у тій самій API-сесії →403, існуючі заявки незмінні; повернути роль →POST знову200. Контрольний комірник лишається без ролі.")
    public void revocationAndRestorationControlApiCreation() {
        var payload = f.body(); f.createAsKeeper(payload); f.setRole(false);
        try {
            home(f.allowed); ui.attachScreenshot("TC-TR-ROLE-UI-003 — role revoked");
            f.assertCannotCreate(f.allowed, payload);
        } finally { f.setRole(true); }
        f.createAsKeeper(payload); f.assertCannotCreate(f.denied, payload);
    }
    @Test(priority = 4) @TestCaseId("TC-TR-ROLE-UI-004")
    @Description("Названа роль користувача; реальний sidebar→Мої заявки→Створити, вибір власних from/to, календар/час, ресурс та600шт, submit. GET перевіряє автора, NEW, from/to/cargo; сусідні заявки та залишки незмінні.")
    public void namedRoleCreatesRequestThroughUi() {
        var before = f.requests(); var stock = f.stockSnapshot(); openForm();
        ui.attachScreenshot("TC-TR-ROLE-UI-004 — valid keeper request");
        long id = ui.submit(f); f.verifySaved(id, f.allowed);
        var after = f.requests(); org.assertj.core.api.Assertions.assertThat(after.remove(id)).isNotNull();
        org.assertj.core.api.Assertions.assertThat(after).isEqualTo(before);
        org.assertj.core.api.Assertions.assertThat(f.stockSnapshot()).isEqualTo(stock);
        ui.attachScreenshot("TC-TR-ROLE-UI-004 — saved keeper request");
    }
    @Test(priority = 5) @TestCaseId("TC-TR-ROLE-UI-005")
    @Description("Без ролі: пункт Мої заявки приховано; прямий URL створення не дає активного submit. API окремо відмовляє тому самому повному валідному payload. Локація має RELOCATIONS, тому ця функція не підмінює користувацьку роль.")
    public void keeperWithoutRoleCannotOpenCreateUi() {
        home(f.denied); ui.attachScreenshot("TC-TR-ROLE-UI-005 — no transport menu"); assertThat(mine()).not().isVisible();
        page.navigate(ConfigProvider.getBaseUrl() + "/logistics/my-requests/create");
        assertThat(page.getByText("У вас немає прав для перегляду цієї сторінки.",
                new com.microsoft.playwright.Page.GetByTextOptions().setExact(true))).isVisible();
        ui.attachScreenshot("TC-TR-ROLE-UI-005 — direct create URL denied");
        org.assertj.core.api.Assertions.assertThat(ui.testId("logistics-form-submit").isVisible()
                && ui.testId("logistics-form-submit").isEnabled()).isFalse();
        f.assertCannotCreate(f.denied, f.body());
    }
    @Test(priority = 6) @TestCaseId("TC-TR-ROLE-UI-006")
    @Description("Заповнити реальну форму з роллю, відкликати лише роль через ADMIN, натиснути submit уже відкритої форми. POST має403, нуль insert/оновлень, UI показує помилку; reload прибирає транспортне меню. Відновити власну роль у finally.")
    public void revokedRoleCannotSubmitAlreadyOpenedForm() {
        openForm(); var before = f.requests(); var stock = f.stockSnapshot();
        f.setRole(false);
        try {
            var response = page.waitForResponse(r -> r.url().endsWith(LOGISTICS_CREATE.getPath()) && r.request().method().equals("POST"),
                    () -> ui.testId("logistics-form-submit").click());
            if (response.status() == 200) {
                try { f.requestIds.add(new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.text()).get("id").asLong()); }
                catch (java.io.IOException e) { throw new IllegalStateException(e); }
            }
            ui.attachScreenshot("TC-TR-ROLE-UI-006 — submit after role revocation");
            org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isEqualTo(403);
            assertThat(ui.testId("logistics-form-error")).isVisible();
            org.assertj.core.api.Assertions.assertThat(f.requests()).isEqualTo(before);
            org.assertj.core.api.Assertions.assertThat(f.stockSnapshot()).isEqualTo(stock);
            page.reload(); new AppSidebarPage(page).waitForSidebarLoaded(); assertThat(mine()).not().isVisible();
        } finally { f.setRole(true); }
    }
}
