package com.erp.pages;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.FilePayload;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** PDF controls on the tech-map versions screen; selectors follow the current frontend. */
public class TechMapPdfPage extends BasePage {
    public TechMapPdfPage(Page page) { super(page); }

    public TechMapPdfPage open(String groupId) {
        page.navigate(ConfigProvider.getBaseUrl() + "/technological-maps/versions/" + groupId);
        assertThat(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions()
                .setName(java.util.regex.Pattern.compile("Історія версій:")))).isVisible();
        // Wait for the request even for read-only users whose empty section is intentionally hidden.
        page.waitForCondition(() -> !page.getByText("Завантаження версій...", new Page.GetByTextOptions()
                .setExact(true)).isVisible());
        return this;
    }

    public Locator addButton() { return page.getByTestId("technological-map-attachment-add"); }
    public Locator filenameLink(String id) { return page.getByTestId("technological-map-attachment-" + id + "-open"); }
    public Locator downloadLink(String id) { return page.getByTestId("technological-map-attachment-" + id + "-download"); }
    public Locator editButton(String id) { return page.getByTestId("technological-map-attachment-" + id + "-edit"); }
    public Locator deleteButton(String id) { return page.getByTestId("technological-map-attachment-" + id + "-delete"); }

    public void choosePdf(byte[] content, String name) {
        addButton().click();
        page.getByTestId("technological-map-attachment-add-file")
                .setInputFiles(new FilePayload(name, "application/pdf", content));
        page.getByTestId("technological-map-attachment-add-comment").fill("PDF UI check");
    }

    public Response submitPdf() {
        Response response = page.waitForResponse(r -> r.request().method().equals("POST")
                        && java.net.URI.create(r.url()).getPath().endsWith(
                                ApiEndpointDefinition.TECH_MAP_ATTACHMENT_CREATE.getPath()),
                () -> page.getByTestId("technological-map-attachment-add-submit").click());
        return response;
    }

    public void cancel() { page.getByTestId("technological-map-attachment-add-cancel").click(); }
    public Download download(String id) { return page.waitForDownload(() -> downloadLink(id).click()); }
}
