package com.erp.pages;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Selectors follow the real form shared with resource issuance. No network mocking. */
public class LowValueWriteOffPage {
    public static final String HISTORY = "/inventory/low-value-write-offs";
    public static final String FORM = "/inventory/low-value-write-off";
    private final Page page;
    public LowValueWriteOffPage(Page page) { this.page = page; }

    public void open(String path) { page.navigate(ConfigProvider.getBaseUrl() + path); }
    public Locator submit() { return page.getByTestId("low-value-write-off-submit"); }
    public Locator row(long id) { return page.getByTestId("low-value-write-off-row-" + id); }
    public Locator search() { return page.getByTestId("low-value-write-off-filter-resource-name"); }
    public Locator reason() {
        return page.getByTestId("low-value-write-off-reason");
    }
    public Locator notes() { return page.getByLabel("Примітки", new Page.GetByLabelOptions().setExact(true)); }

    public void assertRemovedPartyFields() {
        for (String name : List.of("sendingPersonName", "sendingPersonRank", "receivingPersonName", "receivingPersonRank"))
            assertThat(page.locator("input[name='" + name + "']")).hasCount(0);
        assertThat(page.locator("label").filter(new Locator.FilterOptions().setHasText(
                java.util.regex.Pattern.compile("^(Видав|Прийняв|Звання(?: \\(хто (?:видав|прийняв)\\))?)\\s*\\*?$")))).hasCount(0);
    }

    public void selectResource(String name) {
        Locator input = page.getByPlaceholder("Оберіть ресурс...").last();
        input.fill(name);
        Response batches = page.waitForResponse(r -> r.url().contains("/batches") && r.request().method().equals("GET"),
                () -> page.getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(name)).first().click());
        assertThat(batches.status()).isEqualTo(200);
        page.waitForCondition(() -> input.inputValue().startsWith(name));
        // Populated FIFO batch choices also make the aggregate amount read-only. Select one explicitly.
        if (!io.restassured.path.json.JsonPath.from(batches.text()).getList("").isEmpty()) {
            page.locator("button").filter(new Locator.FilterOptions()
                    .setHasText(java.util.regex.Pattern.compile("^.*\\(\\d+(?:\\.\\d+)?\\)$")))
                    .filter(new Locator.FilterOptions().setHasNotText("Доступні партії")).first().click();
        }
    }

    public void amount(String value) {
        // A FIFO resource offers one aggregate batch. The total stays read-only once it is selected.
        Locator fields = page.getByPlaceholder("Кількість");
        for (int i = 0; i < fields.count(); i++) {
            if (fields.nth(i).isEnabled()) { fields.nth(i).fill(value); return; }
        }
        throw new AssertionError("No editable quantity in the shared issuance form");
    }

    public long save(long storage, com.erp.fixtures.LowValueWriteOffFixture fixture) {
        Response response = page.waitForResponse(r -> r.url().contains("/low-value-resources/write-off")
                && r.request().method().equals("POST"), () -> submit().click());
        // Track before any assertions, also if the browser failed to navigate after a successful save.
        if (response.ok()) {
            long id = io.restassured.path.json.JsonPath.from(response.text()).getLong("id");
            fixture.track(id, storage);
        }
        assertThat(response.status()).as("UI POST: %s", response.text()).isEqualTo(200);
        return io.restassured.path.json.JsonPath.from(response.text()).getLong("id");
    }

    public static String url(Response r) { return URLDecoder.decode(r.url(), StandardCharsets.UTF_8); }
    public static boolean listResponse(Response r) {
        return r.request().method().equals("GET")
                && URI.create(r.url()).getPath().endsWith(ApiEndpointDefinition.LOW_VALUE_WRITE_OFF_LIST.getPath());
    }
    public Response search(String name) {
        Response response = page.waitForResponse(r -> listResponse(r) && url(r).contains("resourceName=" + name),
                () -> search().fill(name));
        assertThat(response.status()).isEqualTo(200);
        return response;
    }
    @Step("Перевірити, що в основній області журналу немає поля «Локації»")
    public void assertNoLocationDropdown() {
        Locator content = page.getByRole(AriaRole.MAIN);
        assertThat(content.getByText("Локації", new Locator.GetByTextOptions().setExact(true))).hasCount(0);
    }

    @Step("Вибрати в робочому просторі локацію {name} та дочекатися оновлення журналу")
    public void selectWorkspace(long id, String name) {
        var sidebar = new AppSidebarPage(page);
        var parent = java.util.regex.Pattern.compile("[?&]parentStorageId=" + id + "(?:&|$)");
        Response response = page.waitForResponse(r -> listResponse(r)
                        && parent.matcher(r.url()).find(),
                () -> sidebar.selectWorkspaceByName(name));
        assertThat(response.status()).isEqualTo(200);
        assertThat(sidebar.getSelectedLocationName()).contains(name);
    }
}
