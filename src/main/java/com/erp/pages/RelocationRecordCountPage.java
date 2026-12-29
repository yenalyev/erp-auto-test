package com.erp.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Assertions for the count in the real journal, scoped to its selected tab. */
public class RelocationRecordCountPage extends BasePage {
    public RelocationRecordCountPage(Page page) { super(page); }

    private Locator panel() { return page.getByRole(AriaRole.TABPANEL); }

    public Locator count() {
        return panel().getByText(Pattern.compile("^Записів:\\s*$")).locator("..");
    }

    @Step("UI: Записів дорівнює {expected} для всієї вибірки")
    public void expectCount(int expected) {
        assertThat(count()).isVisible();
        assertThat(count()).hasText(Pattern.compile("^Записів:\\s*" + expected + "\\s*$"));
        if (expected > 0) assertThat(panel().getByText("Всього:", new Locator.GetByTextOptions().setExact(true))).isVisible();
    }

    @Step("UI: змінити розмір сторінки на {size}")
    public void pageSize(int size) {
        panel().getByText("Показувати по:", new Locator.GetByTextOptions().setExact(true))
                .locator("..").getByRole(AriaRole.COMBOBOX).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(String.valueOf(size)).setExact(true)).click();
    }

    public void next() { panel().getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Наступна сторінка").setExact(true)).click(); }

    public void expectRows(String marker, int expected) {
        assertThat(panel().locator("tbody tr").filter(new Locator.FilterOptions().setHasText(marker))).hasCount(expected);
    }

    public void evidence(String name) {
        try {
            Path directory = Path.of(System.getProperty("record.count.evidence.dir", "target/relocation-record-count-evidence"));
            Files.createDirectories(directory);
            page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(directory.resolve(name + ".png")));
            attachScreenshot(name);
        } catch (java.io.IOException error) { throw new IllegalStateException(error); }
    }
}
