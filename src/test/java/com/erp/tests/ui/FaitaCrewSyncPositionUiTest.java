package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.WaitUntilState;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import java.net.URI;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

/** Read-only check that the raw journal position has its own write-off column. */
@Epic("Integration")
@Feature("FAITA crew sync and write-off")
public class FaitaCrewSyncPositionUiTest extends BaseUITest {

    @TestCaseId("TC-FAITA-SYNC-POS-UI-001")
    @Description("The write-off journal displays a distinct Позиція з ЖБД column")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void writeOffJournalShowsJournalPositionColumn() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectAllLocationsView(UserRole.ADMIN);
        String url = ConfigProvider.getBaseUrl() + "/fly-points?view=write-off";
        Response writeOffs = page.waitForResponse(
                response -> "GET".equals(response.request().method())
                        && URI.create(response.url()).getPath().endsWith("/api/v1/storages/inventory/write-off"),
                () -> page.navigate(url, new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED)));
        assertThat(writeOffs.status()).as("FAITA write-off journal response").isEqualTo(200);
        assertThat(JsonPath.from(writeOffs.text()).getList("content"))
                .as("The journal needs a write-off in the selected period to render its table").isNotEmpty();
        page.waitForURL(url);
        PlaywrightAssertions.assertThat(page.getByTestId("fly-points-tab-write-off"))
                .hasAttribute("aria-selected", "true");
        Locator source = page.locator("thead th")
                .filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Джерело$")));
        Locator journal = page.locator("table").filter(new Locator.FilterOptions().setHas(source));
        PlaywrightAssertions.assertThat(journal).isVisible();
        assertThat(journal.locator("thead th").filter(new Locator.FilterOptions()
                .setHasText(Pattern.compile("^Позиція з ЖБД$"))).isVisible())
                .as("The FAITA write-off table displays a separate «Позиція з ЖБД» header").isTrue();
    }
}
