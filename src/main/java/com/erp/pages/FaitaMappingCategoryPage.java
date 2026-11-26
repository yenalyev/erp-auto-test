package com.erp.pages;

import com.erp.fixtures.FaitaMappingCategoryFixture;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.fasterxml.jackson.databind.*;
import io.qameta.allure.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Real category and resource controls in the shared create/edit form. */
public class FaitaMappingCategoryPage extends FaitaExpenseMappingPage {
    private final ObjectMapper json = new ObjectMapper();
    public FaitaMappingCategoryPage(Page page) { super(page); }
    private Locator dialog() { return page.getByRole(AriaRole.DIALOG); }
    public Locator categories() {
        return dialog().locator("label").filter(new Locator.FilterOptions().setHasText("Категорія")).locator("..");
    }

    @Step("Обрати категорії {names} через UI")
    public void selectCategories(List<String> names, boolean keyboard) {
        Locator field = categories();
        Locator removes = field.locator("[data-slot='combobox-chip-remove']");
        while (removes.count() > 0) removes.first().click();
        Locator input = field.locator("input[role='combobox']");
        for (String name : names) {
            input.click();
            if (!"true".equals(input.getAttribute("aria-expanded"))) input.press("ArrowDown");
            input.fill("");
            input.pressSequentially(name, new Locator.PressSequentiallyOptions().setDelay(15));
            Locator option = page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(name).setExact(true));
            try { com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(option).isVisible(); }
            catch (AssertionError error) {
                Allure.addAttachment("Category popup accessibility evidence", String.valueOf(page.locator("[data-slot='combobox-content']")
                        .evaluateAll("els => els.map(el => ({html:el.outerHTML,ariaHiddenAncestor:!!el.closest('[aria-hidden=true]'),inertAncestor:!!el.closest('[inert],[data-base-ui-inert]')}))")));
                attachScreenshot("Category popup after successive search");
                throw error;
            }
            if (keyboard) {
                input.press("ArrowDown");
                input.press("Enter");
            } else {
                try { option.click(new Locator.ClickOptions().setTimeout(5000)); }
                catch (TimeoutError error) {
                    throw new AssertionError("Visible category cannot be selected by mouse; inspect pointer interception in Playwright call log", error);
                }
            }
            input.fill("");
        }
        // Enter can already close Base UI's popup; Escape would then close the parent Radix dialog.
        dialog().locator("label").filter(new Locator.FilterOptions().setHasText("Категорія")).click();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(dialog()).isVisible();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(field.locator("[data-slot='combobox-chip']"))
                .hasCount(names.size());
        assertThat(field.locator("[data-slot='combobox-chip']").allTextContents().stream().map(String::trim).toList())
                .containsExactlyInAnyOrderElementsOf(names);
    }

    private static Map<String, List<String>> query(String url) {
        Map<String, List<String>> result = new HashMap<>();
        String raw = URI.create(url).getRawQuery();
        if (raw != null) for (String part : raw.split("&")) {
            String[] pair = part.split("=", 2);
            result.computeIfAbsent(URLDecoder.decode(pair[0], StandardCharsets.UTF_8), k -> new ArrayList<>())
                    .add(pair.length == 2 ? URLDecoder.decode(pair[1], StandardCharsets.UTF_8) : "");
        }
        return result;
    }

    @Step("Перевірити реальний UI-пошук ресурсу: категорії {names}, запит {search}")
    public void searchAndExpect(FaitaMappingCategoryFixture fixture, List<String> names, String search, boolean missing, String testId) throws Exception {
        dialog().locator("button[role='combobox']").click();
        // Closing a popup retains its query. Trigger a fresh search even when only category changed.
        page.getByPlaceholder("Пошук...", new Page.GetByPlaceholderOptions().setExact(true)).fill("");
        Response response = page.waitForResponse(r -> URI.create(r.url()).getPath().endsWith("/api/v1/resources/autocomplete")
                        && query(r.url()).getOrDefault("search", List.of()).equals(List.of(search)),
                () -> page.getByPlaceholder("Пошук...", new Page.GetByPlaceholderOptions().setExact(true)).fill(search));
        response.finished();
        assertThat(response.status()).isEqualTo(200);
        List<String> sentCategories = query(response.url()).entrySet().stream()
                .filter(e -> e.getKey().equals("categoryIds") || e.getKey().equals("categoryIds[]"))
                .flatMap(e -> e.getValue().stream()).flatMap(v -> Arrays.stream(v.split(","))).toList();
        assertThat(sentCategories).containsExactlyInAnyOrderElementsOf(names.stream()
                .map(n -> fixture.categories.get(n).getId().toString()).toList());
        JsonNode body = json.readTree(response.body());
        JsonNode items = body.isArray() ? body : body.path("content");
        List<Long> ids = new ArrayList<>();
        items.forEach(item -> ids.add(item.path("id").asLong()));
        List<String> expectedNames = missing ? List.of() : names.isEmpty()
                ? List.copyOf(fixture.resources.keySet()) : names;
        assertThat(ids).containsExactlyInAnyOrderElementsOf(expectedNames.stream()
                .map(n -> fixture.resources.get(n).getId()).toList());
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByRole(AriaRole.OPTION))
                .hasCount(expectedNames.size());
        for (String name : expectedNames) com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                page.getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions()
                        .setHasText(fixture.resources.get(name).getName()))).hasCount(1);
        Allure.addAttachment(testId + " — search evidence", "application/json", json.writeValueAsString(Map.of(
                "request", response.url(), "response", body, "expectedResourceIds", expectedNames.stream()
                        .map(n -> fixture.resources.get(n).getId()).toList())));
        attachScreenshot(testId + " — категорії " + names + "; результати " + expectedNames.size());
        page.getByPlaceholder("Пошук...", new Page.GetByPlaceholderOptions().setExact(true)).press("Escape");
    }

}
