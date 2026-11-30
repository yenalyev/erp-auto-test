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
    private static final String CATEGORY_PICKER_ID = "category-multi-select";
    private final ObjectMapper json = new ObjectMapper();
    public FaitaMappingCategoryPage(Page page) { super(page); }
    private Locator dialog() {
        return page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName(
                java.util.regex.Pattern.compile("^(Співставлення з ресурсом|Редагування співставлення)$")));
    }

    private Locator categoryPicker() {
        return dialog().getByTestId(CATEGORY_PICKER_ID);
    }

    private Locator selectedCategories() {
        return categoryPicker().locator("[data-slot='combobox-chip']");
    }

    public void expectSelectedCategories(List<String> names) {
        Locator chips = selectedCategories();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(categoryPicker()).isVisible();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(chips).hasCount(names.size());
        assertThat(chips.allTextContents().stream().map(String::trim).toList())
                .containsExactlyInAnyOrderElementsOf(names);
    }

    @Step("Обрати категорії {names} через UI")
    public void selectCategories(FaitaMappingCategoryFixture fixture, List<String> names, boolean keyboard) {
        Locator field = categoryPicker();
        Locator input = field.getByTestId(CATEGORY_PICKER_ID + "-input");
        Locator chips = selectedCategories();
        Locator removes = field.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Прибрати").setExact(true));
        if (keyboard) input.press("ArrowDown");
        else input.click();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(field).hasAttribute("aria-expanded", "true");
        input.fill("");
        for (int remaining = chips.count(); remaining > 0; remaining--) {
            if (keyboard) input.press("Backspace");
            else removes.first().click();
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(chips).hasCount(remaining - 1);
        }
        for (String name : names) {
            if (keyboard) input.pressSequentially(name, new Locator.PressSequentiallyOptions().setDelay(15));
            else input.fill(name);
            Locator option = page.getByTestId(CATEGORY_PICKER_ID + "-item-" + fixture.categories.get(name).getId());
            try { com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(option).isVisible(); }
            catch (AssertionError error) {
                Allure.addAttachment("Category popup accessibility evidence", String.valueOf(page.locator("[data-slot='popover-content']")
                        .evaluateAll("els => els.map(el => ({html:el.outerHTML,ariaHiddenAncestor:!!el.closest('[aria-hidden=true]'),inertAncestor:!!el.closest('[inert],[data-base-ui-inert]')}))")));
                attachScreenshot("Category popup after successive search");
                throw error;
            }
            if (keyboard) {
                option.press("Enter");
            } else {
                try { option.click(new Locator.ClickOptions().setTimeout(5000)); }
                catch (TimeoutError error) {
                    throw new AssertionError("Visible category cannot be selected by mouse; inspect pointer interception in Playwright call log", error);
                }
            }
            input.fill("");
        }
        if ("true".equals(field.getAttribute("aria-expanded"))) input.press("Escape");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(dialog()).isVisible();
        expectSelectedCategories(names);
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
