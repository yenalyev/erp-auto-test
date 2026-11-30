package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.UiDownloadAssertions;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.regex.Pattern;

/** The global, read-only relocation journal at {@code /logistics}. */
public class LogisticsPage extends BasePage {

    public static final String PATH = "/logistics";
    public static final String ACTIVE_TABLE_ID = "logistics-relocations-active";
    public static final String HISTORY_TABLE_ID = "logistics-relocations-history";

    private static final Pattern RELOCATION_ROW = Pattern.compile("^relocation-row-\\d+$");

    public LogisticsPage(Page page) {
        super(page);
    }

    public LogisticsPage open() {
        navigateTo(ConfigProvider.getBaseUrl() + PATH, "Логістика");
        return waitForLoaded();
    }

    public LogisticsPage waitForLoaded() {
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Журнал переміщень"))
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE).setTimeout(uiTimeoutMs()));
        page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("В дорозі"))
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE).setTimeout(uiTimeoutMs()));
        return waitForTable();
    }

    public LogisticsPage waitForTable() {
        Locator error = journalMessage("Не вдалося завантажити дані");
        journalRows().or(journalMessage("Немає записів")).or(error).first()
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        if (error.isVisible()) {
            throw new AssertionError("Logistics journal could not load at " + page.url());
        }
        return this;
    }

    public LogisticsPage openHistory() {
        return openTab("Історія переміщень");
    }

    public LogisticsPage openActive() {
        return openTab("В дорозі");
    }

    private LogisticsPage openTab(String label) {
        Locator tab = page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(label).setExact(true));
        tab.click();
        PlaywrightAssertions.assertThat(tab).hasAttribute("aria-selected", "true");
        return waitForTable();
    }

    public boolean hasTab(String label) {
        Locator tab = page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(label));
        return tab.count() > 0 && tab.isVisible();
    }

    public LogisticsPage selectLocation(String label, String locationName) {
        Locator control = locationControl(label);
        control.click();
        Locator menu = page.locator("[id='" + control.getAttribute("aria-controls") + "']");
        menu.getByPlaceholder("Пошук...").fill(locationName);
        menu
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions()
                        .setName(locationName).setExact(true)).click();
        page.keyboard().press("Escape");
        return waitForTable();
    }

    public String selectedLocation(String label) {
        return locationControl(label).innerText().trim();
    }

    public LogisticsPage selectProduct(String name) {
        page.locator("label").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Виріб$")))
                .locator("..").getByRole(AriaRole.COMBOBOX).click();
        Locator popup = page.locator("[data-radix-popper-content-wrapper] [data-state='open']")
                .filter(new Locator.FilterOptions().setHas(page.locator("[cmdk-input]")));
        popup.getByPlaceholder("Пошук...").fill(name);
        popup.getByRole(AriaRole.OPTION, new Locator.GetByRoleOptions().setName(name).setExact(true)).click();
        page.keyboard().press("Escape");
        return waitForTable();
    }

    public LogisticsPage clearFilters() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Очистити"))
                .click();
        return waitForTable();
    }

    public LogisticsPage sortBy(String header) {
        headers().getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(header).setExact(true))
                .click();
        return waitForTable();
    }

    public List<String> rowTexts() {
        return journalRows().allInnerTexts();
    }

    public boolean hasRowContaining(String text) {
        return rowTexts().stream().anyMatch(row -> row.contains(text));
    }

    public boolean hasHeader(String label) {
        return headers().allInnerTexts().stream()
                .map(String::trim)
                .anyMatch(label::equals);
    }

    private Locator activePanel() {
        return page.locator("[role='tabpanel']:visible");
    }

    private Locator journalRows() {
        return activePanel().getByTestId(RELOCATION_ROW).and(page.locator(":visible"));
    }

    private Locator journalMessage(String text) {
        return activePanel().getByText(text, new Locator.GetByTextOptions().setExact(true))
                .and(page.locator(":visible"));
    }

    private Locator headers() {
        return activePanel().locator("table:visible thead th");
    }

    public LogisticsPage setColumnVisible(String label, boolean visible) {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Колонки")).click();
        Locator item = page.getByRole(AriaRole.MENUITEMCHECKBOX,
                new Page.GetByRoleOptions().setName(label).setExact(true));
        boolean checked = "true".equals(item.getAttribute("aria-checked"));
        if (checked != visible) {
            item.click();
        }
        page.keyboard().press("Escape");
        return this;
    }

    public ExportedFile export() {
        Download download = page.waitForDownload(
                new Page.WaitForDownloadOptions().setTimeout(120_000),
                () -> page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Експорт").setExact(true)).click());
        try {
            long size = Files.size(download.path());
            UiDownloadAssertions.assertNonEmptyXlsx(download.path(), size, "Logistics journal export");
            return new ExportedFile(download.suggestedFilename(), size);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read logistics export", e);
        }
    }

    private Locator locationControl(String label) {
        String currentLabel = switch (label) {
            case "Відправник" -> "Від кого";
            case "Отримувач" -> "Кому";
            default -> label;
        };
        return page.locator("div.space-y-1\\.5")
                .filter(new Locator.FilterOptions().setHas(
                        page.locator("label").getByText(currentLabel, new Locator.GetByTextOptions().setExact(true))))
                .getByRole(AriaRole.COMBOBOX);
    }

    public record ExportedFile(String filename, long sizeBytes) {}
}
