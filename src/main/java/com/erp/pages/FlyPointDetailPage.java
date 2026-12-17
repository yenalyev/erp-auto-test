package com.erp.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

import java.net.URI;

/** Детальна сторінка точки вильоту {@code /fly-points/{id}}. */
public class FlyPointDetailPage extends BasePage {

    public static final String STOCKS_TAB = "Залишки";
    public static final String INCOMING_TAB = "Надходження";
    public static final String USAGE_TAB = "Використання";
    public static final String HISTORY_TAB = "Історія операцій";

    public FlyPointDetailPage(Page page) {
        super(page);
    }

    public FlyPointDetailPage waitForLoaded() {
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions()
                        .setName("Точка вильоту")
                        .setExact(false))
                .first()
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        tab(STOCKS_TAB).waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public String heading() {
        return page.locator("h1").first().innerText().trim();
    }

    public FlyPointDetailPage waitForHeading(String flyPointName) {
        String expected = "Точка вильоту " + flyPointName;
        page.waitForCondition(() -> expected.equals(heading()),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isTabVisible(String label) {
        Locator tab = tab(label);
        return tab.count() > 0 && tab.first().isVisible();
    }

    public boolean isTabSelected(String label) {
        Locator tab = tab(label).first();
        return "active".equalsIgnoreCase(tab.getAttribute("data-state"))
                || "true".equalsIgnoreCase(tab.getAttribute("aria-selected"));
    }

    public FlyPointDetailPage openTab(String label) {
        Locator target = tab(label);
        target.click();
        PlaywrightAssertions.assertThat(target).hasAttribute("aria-selected", "true");
        return this;
    }

    public FlyPointDetailPage openStocks(long flyPointId) {
        openTab(STOCKS_TAB);
        page.waitForURL(url -> {
                    URI current = URI.create(url);
                    return current.getPath().equals("/fly-points/" + flyPointId)
                            && "tab=stocks".equals(current.getQuery());
                },
                new Page.WaitForURLOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    private Locator tab(String label) {
        return page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions()
                .setName(label)
                .setExact(true)).first();
    }
}
