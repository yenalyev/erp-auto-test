package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.EntityChangeRequestFixture;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.EntityChangeRequestPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.lang.reflect.Method;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Catalog")
@Feature("REQ-ENTITY-CHANGE — Екран порівняння та рішення")
public class EntityChangeRequestUiTest extends BaseUITest {
    private EntityChangeRequestFixture data;

    @BeforeMethod(alwaysRun = true)
    public void arrange(Method method) {
        data = new EntityChangeRequestFixture(testContext, apiExecutor, method.getName().startsWith("resource"));
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() { if (data != null) data.cleanup(); }

    @Test(groups = "resource-request-row") @TestCaseId("TC-ECR-RES-UI-001")
    public void resourceComparisonAndRejection() { comparisonAndRejection("TC-ECR-RES-UI-001"); }

    @Test @TestCaseId("TC-ECR-TM-UI-001")
    public void techMapComparisonAndRejection() { comparisonAndRejection("TC-ECR-TM-UI-001"); }

    @Step("Порівняння, обов’язкова причина відмови та збереження рішення через UI")
    private void comparisonAndRejection(String testId) {
        long id = data.create(true);
        var request = data.read(id);
        page.navigate(ConfigProvider.getBaseUrl() + "/resources");
        new AppSidebarPage(page).waitForSidebarLoaded().selectWorkspaceByName(data.location.getName());
        var detail = new EntityChangeRequestPage(page, data.resource).open(id);
        detail.assertComparison(data.marker + " reason", data.sourceName(),
                request.jsonPath().getString("proposed.name"), request.jsonPath().getString("authorName"));
        detail.attachScreenshot(testId + " — автор, причина та порівняння");
        detail.openRejection();
        detail.attemptEmptyRejection();
        assertThat(data.read(id).jsonPath().getString("status")).isEqualTo("NEW");
        detail.attachScreenshot(testId + " — порожня причина не завершує запит");
        String reason = data.marker + " UI відмова";
        assertThat(detail.reject(reason, data.endpoint("REJECT").getPath(id)).status()).isEqualTo(200);
        page.reload();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                page.getByTestId((data.resource ? "resource" : "tech-map") + "-request-decision-comment")).containsText(reason);
        detail.attachScreenshot(testId + " — рішення після reload");
        var after = data.read(id);
        assertThat(after.jsonPath().getString("status")).isEqualTo("REJECTED");
        assertThat(after.jsonPath().getString("decisionComment")).isEqualTo(reason);
        data.assertSourceFieldsUnchanged();
        data.assertSiblingUnchanged();
    }
}
