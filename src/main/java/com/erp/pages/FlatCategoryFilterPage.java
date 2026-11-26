package com.erp.pages;

import com.erp.fixtures.FlatCategoryFilterFixture;
import com.erp.models.response.ResourceCategoryResponse;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Real shared selectors, no response interception. Geometry is the visual contract. */
public class FlatCategoryFilterPage extends BasePage {
    private final String screen;
    private final Map<Long, String> selected = new LinkedHashMap<>();
    public FlatCategoryFilterPage(Page page, String screen) { super(page); this.screen = screen; }

    @Step("Відкрити сторінку та селектор категорій")
    public FlatCategoryFilterPage open() {
        if (screen.startsWith("relocations:")) new RelocationFiltersPage(page).open(screen.split(":")[1]);
        else {
            page.navigate(ConfigProvider.getBaseUrl() + "/" + screen);
            page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
        }
        trigger().waitFor();
        trigger().click();
        return this;
    }

    private String testId() {
        return switch (screen) {
            case "resources" -> "resources-category-filter";
            case "technological-maps" -> "technological-maps-filter-categories";
            case "production" -> "production-category-filter";
            default -> "relocation-list-category-filter";
        };
    }
    private Locator field() { return page.getByTestId(testId()); }
    private Locator trigger() { return field().locator("input"); }

    private Locator popup() { return page.locator("[data-slot='combobox-content']").last(); }
    private Locator option(ResourceCategoryResponse c) {
        return page.getByTestId(testId() + "-item-" + c.getId());
    }

    @Step("Порівняти відступи кореневої, дочірньої та категорії третього рівня")
    public void assertFlat(FlatCategoryFilterFixture data, String testId) {
        List<Map<String, Object>> geometry = new ArrayList<>();
        SoftAssertions softly = new SoftAssertions();
        trigger().fill(data.marker);
        for (var c : List.of(data.root, data.child, data.grandchild, data.sibling)) {
            Locator row = option(c);
            row.waitFor();
            row.scrollIntoViewIfNeeded();
            @SuppressWarnings("unchecked")
            Map<String, Object> measure = (Map<String, Object>) row.evaluate("el => {"
                    + "const walker=document.createTreeWalker(el,NodeFilter.SHOW_TEXT); let n;"
                    + "while(n=walker.nextNode()){if(n.textContent.trim()){const r=document.createRange();"
                    + "r.selectNodeContents(n); return {name:el.textContent.trim(),left:r.getBoundingClientRect().left,"
                    + "padding:getComputedStyle(el).paddingLeft,tree:!!el.closest('[role=tree],[role=group]')};}}}");
            geometry.add(measure);
            softly.assertThat(measure.get("tree")).as("No tree/group for %s", c.getName()).isEqualTo(false);
        }
        option(data.root).scrollIntoViewIfNeeded();
        attachScreenshot(testId + " — " + screen + " — category hierarchy");
        Allure.addAttachment(testId + " geometry " + screen, geometry.toString());
        double baseline = ((Number) geometry.getFirst().get("left")).doubleValue();
        for (var measure : geometry) {
            softly.assertThat(((Number) measure.get("left")).doubleValue())
                    .as("Flat text x-coordinate: %s", measure.get("name")).isCloseTo(baseline,
                            org.assertj.core.data.Offset.offset(1.0));
            softly.assertThat(measure.get("padding")).as("Flat padding: %s", measure.get("name"))
                    .isEqualTo(geometry.getFirst().get("padding"));
        }
        softly.assertAll();
    }

    @Step("Перевірити збережений вибір піддерева, окремий вибір дитини та скидання")
    public void assertSelection(FlatCategoryFilterFixture data, String testId) {
        closePopup();
        if (screen.equals("resources")) page.getByPlaceholder("Пошук по назві...").fill(data.marker);
        if (screen.equals("technological-maps")) page.getByPlaceholder("Введіть назву техкарти...").fill(data.marker);
        if (screen.equals("production")) page.getByPlaceholder("Пошук...", new Page.GetByPlaceholderOptions().setExact(true)).fill(data.marker);
        ensureOpen();
        trigger().fill(data.marker);
        select(data.root);
        assertProducts(data, Set.of(0, 1, 2));
        attachScreenshot(testId + " — " + screen + " — parent selection");
        ensureOpen();
        trigger().fill(data.marker);
        select(data.sibling);
        assertProducts(data, Set.of(0, 1, 2, 3));
        clear();
        ensureOpen();
        trigger().fill(data.marker);
        select(data.child);
        assertProducts(data, Set.of(1, 2));
        attachScreenshot(testId + " — " + screen + " — child subtree and isolation");
        clear();
        assertProducts(data, Set.of(0, 1, 2, 3));
    }

    private void assertProducts(FlatCategoryFilterFixture data, Set<Integer> expected) {
        closePopup();
        if (screen.startsWith("relocations:")) {
            Locator expand = page.getByRole(AriaRole.TABPANEL).getByRole(AriaRole.BUTTON,
                    new Locator.GetByRoleOptions().setName("Показати подробиці").setExact(true));
            for (int i = 0; i < 20 && expand.count() > 0; i++) expand.first().click();
        }
        for (int i = 0; i < data.products.size(); i++) {
            var text = screen.startsWith("relocations:")
                    ? page.locator("[role='tabpanel'] tbody tr").filter(new Locator.FilterOptions().setHasText(data.products.get(i).getName()))
                    : page.getByText(data.products.get(i).getName(), new Page.GetByTextOptions().setExact(true));
            if (expected.contains(i)) com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(text.first()).isVisible();
            else com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(text).hasCount(0);
        }
    }

    private void closePopup() {
        // Escape on a closed Base UI combobox clears its values; click outside instead.
        page.getByText("Робочий простір", new Page.GetByTextOptions().setExact(true)).click();
    }

    private void ensureOpen() {
        trigger().click();
        if (!"true".equals(trigger().getAttribute("aria-expanded"))) trigger().press("ArrowDown");
    }
    private void select(ResourceCategoryResponse category) {
        selected.put(category.getId(), category.getName());
        request(() -> option(category).click(), new ArrayList<>(selected.keySet()));
    }
    private void clear() {
        closePopup();
        trigger().fill("");
        while (!selected.isEmpty()) {
            Locator chip = field().locator("[data-slot='combobox-chip']").first();
            String name = chip.innerText().trim();
            Long id = selected.entrySet().stream().filter(e -> name.equals(e.getValue())).map(Map.Entry::getKey)
                    .findFirst().orElseThrow(() -> new AssertionError("Unexpected selected chip " + name));
            selected.remove(id);
            request(() -> chip.locator("[data-slot='combobox-chip-remove']").click(), new ArrayList<>(selected.keySet()));
        }
        assertThat(field().locator("[data-slot='combobox-chip']").count()).as("Reset clears category chips").isZero();
    }

    private void request(Runnable action, List<Long> ids) {
        String path = screen.equals("technological-maps") ? "/api/v1/technological-maps" : screen.equals("resources")
                ? "/api/v1/resources" : screen.equals("production") ? "/api/v1/productions" : "/api/v1/relocations";
        Response response = page.waitForResponse(r -> "GET".equals(r.request().method())
                && URI.create(r.url()).getPath().equals("/server" + path)
                && new HashSet<>(categoryParameters(r.url())).equals(new HashSet<>(ids)), action);
        assertThat(response.status()).as("Filtered list status").isEqualTo(200);
        response.finished();
        Allure.addAttachment("Filtered GET " + screen, response.url());
    }

    private List<Long> categoryParameters(String url) {
        String raw = URI.create(url).getRawQuery();
        if (raw == null) return List.of();
        List<Long> values = new ArrayList<>();
        for (String part : raw.split("&")) {
            String[] kv = part.split("=", 2);
            String key = URLDecoder.decode(kv[0], StandardCharsets.UTF_8).replace("[]", "");
            if (List.of("category", "categoryId", "categoryIds").contains(key) && kv.length == 2)
                for (String value : URLDecoder.decode(kv[1], StandardCharsets.UTF_8).split(","))
                    if (!value.isBlank()) values.add(Long.valueOf(value));
        }
        return values;
    }
}
