package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Selectors verified against Forgejo frontend develop, 24.11.2026. */
public class EntityChangeRequestPage extends BasePage {
    private final String prefix;

    public EntityChangeRequestPage(Page page, boolean resource) {
        super(page);
        prefix = resource ? "resource-request" : "tech-map-request";
    }

    public EntityChangeRequestPage open(long id) {
        String route = prefix.equals("resource-request") ? "/resource-requests/" : "/tech-map-requests/";
        navigateTo(ConfigProvider.getBaseUrl() + route + id, "Деталі запиту");
        page.getByTestId(prefix + "-reason").waitFor();
        return this;
    }

    public void assertComparison(String reason, String before, String after, String author) {
        assertThat(page.getByTestId(prefix + "-reason")).hasText(reason);
        assertThat(page.getByTestId(prefix + "-changes")).containsText(before);
        assertThat(page.getByTestId(prefix + "-changes")).containsText(after);
        assertThat(page.getByText(author, new Page.GetByTextOptions().setExact(true)).first()).isVisible();
    }

    public void openRejection() { page.getByTestId(prefix + "-reject").click(); }

    public void attemptEmptyRejection() {
        var submit = page.getByTestId(prefix + "-reject-submit");
        if (submit.isEnabled()) submit.click();
        assertThat(page.getByTestId(prefix + "-reject-dialog")).isVisible();
    }

    public Response reject(String reason, String endpointPath) {
        page.getByTestId(prefix + "-reject-comment").fill(reason);
        Response response = page.waitForResponse(r -> r.request().method().equals("POST")
                        && r.url().endsWith(endpointPath),
                () -> page.getByTestId(prefix + "-reject-submit").click());
        assertThat(page.getByTestId(prefix + "-decision-comment")).containsText(reason);
        assertThat(page.getByRole(AriaRole.DIALOG)).hasCount(0);
        return response;
    }
}
