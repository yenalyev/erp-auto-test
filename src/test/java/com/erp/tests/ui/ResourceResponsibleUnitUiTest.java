package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceResponsibleUnitFixture;
import com.erp.pages.ResourceEditPage;
import com.erp.pages.ResourcesListPage;
import io.qameta.allure.*;
import org.testng.annotations.*;

import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Master Data") @Feature("Ресурси — відповідальна служба")
public class ResourceResponsibleUnitUiTest extends BaseUITest {
    private ResourceResponsibleUnitFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareServices() {
        data = new ResourceResponsibleUnitFixture(testContext, apiExecutor); data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.scope.getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupServices() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-RES-SERVICE-UI-001")
    @Description("ADMIN: реальний select → Зберегти → повторний GET → reopen/reload → скинути Без служби. Повний UI payload, сусід незмінний.")
    public void adminEditsAndClearsServiceWithReload() {
        var edit = new ResourceEditPage(page).open(data.target.getId(), data.scope.getId());
        assertThat(edit.responsibleUnit()).containsText("Без служби");
        edit.selectResponsibleUnit("SZU");
        attachScreenshot("TC-RES-SERVICE-UI-001 — обрано СЗУ");
        edit.saveAndReturnToList();
        assertThat(data.raw(data.target.getId()).get("responsibleUnit")).isEqualTo("SZU");
        edit.open(data.target.getId(), data.scope.getId());
        assertThat(edit.responsibleUnit()).containsText("СЗУ");
        page.reload(); edit.waitForLoaded();
        assertThat(edit.responsibleUnit()).containsText("СЗУ");
        attachScreenshot("TC-RES-SERVICE-UI-001 — СЗУ після reload");
        edit.selectResponsibleUnit("NONE").saveAndReturnToList();
        assertThat(data.raw(data.target.getId()).get("responsibleUnit")).isEqualTo("NONE");
        edit.open(data.target.getId(), data.scope.getId());
        assertThat(edit.responsibleUnit()).containsText("Без служби");
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-RES-SERVICE-UI-002")
    public void dictionaryFilterAndReloadPreserveServiceAndVisibility() {
        data.set(data.target.getId(), "SZU"); data.set(data.hidden.getId(), "SZU");
        page.setViewportSize(1600, 1000);
        var list = new ResourcesListPage(page).open(data.scope.getId()).searchAndWait(data.marker);
        chooseFilter("SZU");
        assertThat(list.resourceRow(data.target.getName())).isVisible();
        assertThat(list.resourceRow(data.target.getName())).containsText("СЗУ");
        assertThat(list.resourceRow(data.sibling.getName())).hasCount(0);
        assertThat(list.resourceRow(data.hidden.getName())).hasCount(0);
        attachScreenshot("TC-RES-SERVICE-UI-002 — фільтр СЗУ");
        page.reload(); list.waitForLoaded();
        assertThat(page.getByTestId("resources-responsible-unit-filter")).containsText("СЗУ");
        assertThat(list.resourceRow(data.target.getName())).isVisible();
        chooseFilter("NONE");
        assertThat(list.resourceRow(data.sibling.getName())).isVisible();
        assertThat(list.resourceRow(data.target.getName())).hasCount(0);
        chooseFilter("all");
        assertThat(list.resourceRow(data.target.getName())).isVisible();
        assertThat(list.resourceRow(data.sibling.getName())).isVisible();
        assertThat(list.resourceRow(data.hidden.getName())).hasCount(0);
        attachScreenshot("TC-RES-SERVICE-UI-002 — усі служби без витоку hidden");
        data.assertSiblingUnchanged();
    }

    private void chooseFilter(String value) {
        page.getByTestId("resources-responsible-unit-filter").click();
        var response = page.waitForResponse(r -> r.url().contains("/api/v1/resources?")
                        && ("all".equals(value) ? !r.url().contains("responsibleUnit=") : r.url().contains("responsibleUnit=" + value)),
                () -> page.getByTestId("resources-responsible-unit-filter-option-" + value).click());
        assertThat(response.status()).isEqualTo(200);
    }
}
