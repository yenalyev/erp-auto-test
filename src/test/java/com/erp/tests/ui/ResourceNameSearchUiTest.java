package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceNameSearchFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.ResourcesListPage;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Master Data")
@Feature("Resources — пошук за назвою")
public class ResourceNameSearchUiTest extends BaseUITest {
    private ResourceNameSearchFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareSearch() {
        data = new ResourceNameSearchFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.storageId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupSearch() { if (data != null) data.cleanup(); }

    @DataProvider(name = "queries")
    public Object[][] queries() {
        return new Object[][] {
                {"Кришка ОЯБ-125 3,0мм"}, {"Кришка ОЯБ-125 3,0 мм"},
                {"Кришка ОЯБ-125"}, {"кришка ояб-125"}, {"КРИШКА ОЯБ-125"},
                {"ОЯБ-125"}, {"125"}, {"3,0мм"}, {"нарізаною різьбою"}
        };
    }

    @Test(dataProvider = "queries")
    @TestCaseId("TC-RES-NSEARCH-UI-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Словник ресурсів: реальне поле пошуку → GET resources?name=<query>&storageId=<dynamic>. "
            + "Перевірити точний запит користувача, варіант з пробілом, регістр, дефіс, номер і різьбу. "
            + "Назви з буквальним збігом обов'язково присутні в API та UI. Нормалізація пробілів не вимагається.")
    public void dictionaryFindsLiteralNameVariants(String query) {
        Allure.parameter("query", query);
        var dictionary = new ResourcesListPage(page).open();
        dictionary.searchAndWait(query, data.storageId());
        dictionary.attachScreenshot("TC-RES-NSEARCH-UI-001 — " + query);
        List<ResourceResponse> expected = data.expected(query);
        assertThat(expected).as("Fixture must contain a literal match").isNotEmpty();
        var apiNames = data.search(query).stream().map(ResourceResponse::getName).toList();
        Allure.addAttachment("API matching names", String.join("\n", apiNames));
        assertThat(apiNames).containsAll(expected.stream().map(ResourceResponse::getName).toList());
        for (var resource : expected) {
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                    dictionary.resourceRow(resource.getName())).isVisible();
        }
        assertThat(dictionary.getVisibleResourceNames()).doesNotContain(data.owned().get(2).getName());
        data.assertUnchanged();
    }

    @Test
    @TestCaseId("TC-RES-NSEARCH-UI-002")
    @Description("Зміна тексту пошуку: відсутній унікальний запит → порожній результат; "
            + "новий запит за маркером → усі три ресурси без застарілого результату.")
    public void changingQueryReplacesEmptyResult() {
        var dictionary = new ResourcesListPage(page).open();
        dictionary.searchAndWait(data.marker + "-missing", data.storageId());
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                page.getByText("Ресурсів не знайдено")).isVisible();
        dictionary.attachScreenshot("TC-RES-NSEARCH-UI-002 — порожній результат");
        assertThat(data.search(data.marker + "-missing")).isEmpty();
        dictionary.searchAndWait(data.marker, data.storageId());
        for (var resource : data.owned()) {
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                    dictionary.resourceRow(resource.getName())).isVisible();
        }
        dictionary.attachScreenshot("TC-RES-NSEARCH-UI-002 — результати нового запиту");
        data.assertUnchanged();
    }
}
