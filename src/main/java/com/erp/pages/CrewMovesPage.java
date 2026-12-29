package com.erp.pages;

import com.erp.pages.components.DateRangePickerComponent;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Map;
import java.util.Arrays;
import java.util.stream.Collectors;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class CrewMovesPage extends BasePage {
    public static final String PATH = "/fly-points?view=crew-moves";
    public CrewMovesPage(Page page) { super(page); }

    public CrewMovesPage open() {
        loadedAfter(() -> navigateTo(ConfigProvider.getBaseUrl() + PATH, "Переміщення екіпажів"), "");
        assertThat(page.getByTestId("fly-points-tab-crew-moves")).hasAttribute("data-state", "active");
        return this;
    }
    public CrewMovesPage openViaTab() {
        navigateTo(ConfigProvider.getBaseUrl() + "/fly-points", "Точки вильоту");
        loadedAfter(() -> page.getByTestId("fly-points-tab-crew-moves").click(), "");
        assertThat(page.getByTestId("fly-points-tab-crew-moves")).hasAttribute("data-state", "active");
        return this;
    }
    private void loadedAfter(Runnable action, String query) {
        var response = page.waitForResponse(r -> r.url().contains("/api/v1/crews/moves?")
                        && URLDecoder.decode(r.url(), StandardCharsets.UTF_8).contains(query), action);
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        assertThat(page.getByText("Завантаження...", new Page.GetByTextOptions().setExact(true))).hasCount(0);
    }
    public CrewMovesPage crew(String value) {
        nameFilter("crewName", "crew-moves-filter-crew-name", value);
        return this;
    }
    public CrewMovesPage point(String value) {
        nameFilter("flyPointName", "crew-moves-filter-fly-point-name", value);
        return this;
    }
    private void nameFilter(String key, String testId, String value) {
        var response = page.waitForResponse(r -> r.url().contains("/api/v1/crews/moves?")
                        && value.equals(query(r.url()).getOrDefault(key, "")),
                () -> page.getByTestId(testId).fill(value));
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        assertThat(page.getByText("Завантаження...", new Page.GetByTextOptions().setExact(true))).hasCount(0);
    }
    public CrewMovesPage period(LocalDate from, LocalDate to) {
        if (from == null && to == null && new DateRangePickerComponent(page, uiTimeoutMs()).isCleared()) return this;
        var response = page.waitForResponse(r -> {
            if (!r.url().contains("/api/v1/crews/moves?")) return false;
            var query = query(r.url());
            return (from == null ? !query.containsKey("fromDate") : from.toString().equals(query.get("fromDate")))
                    && (to == null ? !query.containsKey("toDate") : to.toString().equals(query.get("toDate")));
        }, () -> {
            var picker = new DateRangePickerComponent(page, uiTimeoutMs());
            if (!picker.isCleared()) picker.clear();
            if (from != null || to != null) {
                // Current DEV has two single-date draft calendars and an explicit Apply.
                picker.open();
                selectCalendarDate(0, from);
                selectCalendarDate(1, to);
                page.getByTestId("crew-moves-filter-period-apply").click();
            }
        });
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        assertThat(page.getByText("Завантаження...", new Page.GetByTextOptions().setExact(true))).hasCount(0);
        return this;
    }
    private void selectCalendarDate(int index, LocalDate date) {
        if (date == null) return;
        Locator calendar = page.locator("[data-radix-popper-content-wrapper] [data-slot='calendar']").nth(index);
        String year = String.valueOf(date.getYear());
        String month = String.valueOf(date.getMonthValue() - 1);
        // Avoid redundant change events on these controlled calendar dropdowns.
        if (!year.equals(calendar.locator("select").nth(1).inputValue()))
            calendar.locator("select").nth(1).selectOption(year);
        assertThat(calendar.locator("select").nth(1)).hasValue(year);
        if (!month.equals(calendar.locator("select").nth(0).inputValue()))
            calendar.locator("select").nth(0).selectOption(month);
        assertThat(calendar.locator("select").nth(0)).hasValue(month);
        String day = date.format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy"));
        String unpadded = date.getDayOfMonth() + "." + date.getMonthValue() + "." + date.getYear();
        calendar.locator("button[data-day='" + day + "'],button[data-day='" + unpadded + "']").first().click();
    }
    public CrewMovesPage rejectReversedPeriod(LocalDate from, LocalDate to) {
        var picker = new DateRangePickerComponent(page, uiTimeoutMs());
        String committed = picker.getTriggerText();
        picker.open();
        selectCalendarDate(0, from);
        selectCalendarDate(1, to);
        assertThat(page.getByTestId("crew-moves-filter-period-apply")).isDisabled();
        assertThat(page.getByText("Дата початку не може бути пізніше дати кінця", new Page.GetByTextOptions().setExact(true))).isVisible();
        attachScreenshot("TC-CMOV-UI-013 — reversed draft cannot be applied");
        page.keyboard().press("Escape");
        assertThat(page.locator("[data-radix-popper-content-wrapper] [data-slot='calendar']")).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(picker.getTriggerText()).isEqualTo(committed);
        return this;
    }
    public CrewMovesPage page(int number) {
        loadedAfter(() -> page.getByTestId(number == 1 ? "crew-moves-page-next" : "crew-moves-page-prev").click(), "page=" + number);
        return this;
    }
    public CrewMovesPage cancelForm() {
        Locator cancel = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Скасувати").setExact(true))
                .or(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Скасувати").setExact(true))).first();
        loadedAfter(cancel::click, "");
        assertThat(page.getByTestId("fly-points-tab-crew-moves")).hasAttribute("data-state", "active");
        return this;
    }
    public void assertReturnToHistory() {
        org.assertj.core.api.Assertions.assertThat(query(page.url()).get("returnTo")).isEqualTo(PATH);
    }
    private static Map<String, String> query(String url) {
        String raw = java.net.URI.create(url).getRawQuery();
        if (raw == null) return Map.of();
        return Arrays.stream(raw.split("&")).map(p -> p.split("=", 2)).collect(Collectors.toMap(
                p -> URLDecoder.decode(p[0], StandardCharsets.UTF_8),
                p -> p.length == 2 ? URLDecoder.decode(p[1], StandardCharsets.UTF_8) : "", (a, b) -> b));
    }
    public CrewMovesPage showAll() {
        loadedAfter(() -> page.getByTestId("crew-moves-filter-only-unprocessed").uncheck(), "");
        return this;
    }
    public CrewMovesPage ignore(int row) {
        var response = page.waitForResponse(r -> r.url().contains("/managed-until")
                        && "PUT".equals(r.request().method()),
                () -> loadedAfter(() -> page.getByTestId("crew-moves-row-" + row + "-ignore").click(), ""));
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        return this;
    }
    public Locator rows() { return page.locator("[data-testid^='crew-moves-row-']:not(button)"); }
    public Locator badge() { return page.getByTestId("fly-points-crew-moves-unprocessed-count"); }
    public Locator action(int row, String suffix) { return page.getByTestId("crew-moves-row-" + row + "-" + suffix); }
    public Locator sidebarLink() { return page.locator("[data-sidebar='sidebar'] a[href='/fly-points']"); }
    /** Numeric badge only; the label itself must never satisfy a count assertion. */
    public String sidebarCount() {
        return sidebarLink().locator("span").allTextContents().stream().map(String::trim)
                .filter(s -> s.matches("\\d+")).findFirst().orElse("");
    }
    public void relocate(int row) { action(row, "relocate").click(); }
    public void incident(int row) { action(row, "create-incident").click(); }
}
