package com.erp.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import java.util.List;

public class ProductionResponsivePage extends BasePage {
    public ProductionResponsivePage(Page page) {
        super(page);
    }

    @Step("Обрати тип робіт «Розбір» у журналі")
    public void selectDisassemble() {
        page.getByText("Тип робіт", new Page.GetByTextOptions().setExact(true))
                .locator("xpath=following-sibling::button[1]").click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Розбір").setExact(true)).click();
    }

    public Locator record(String prefix, long id, String recordText) {
        return page.getByTestId(prefix + "-row-" + id)
                .or(page.locator("main tbody tr").filter(new Locator.FilterOptions().setHasText(recordText)));
    }

    @Step("Змінити ширину вікна на {width} CSS px та дочекатися перерахунку макета")
    public void resize(int width) {
        page.setViewportSize(width, 900);
        page.evaluate("""
                () => new Promise(resolve => requestAnimationFrame(() =>
                    requestAnimationFrame(() => requestAnimationFrame(resolve))))
                """);
    }

    @SuppressWarnings("unchecked")
    public List<String> headers(Locator row) {
        return (List<String>) row.evaluate("""
                row => Array.from(row.closest('table')?.tHead?.querySelectorAll('th') ?? [],
                    header => header.innerText.trim().replace(/\\s+/g, ' '))
                """);
    }

    public Locator editLink(Locator row) {
        return row.getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Редагувати").setExact(true));
    }

    public Locator deleteButton(Locator row) {
        return row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Видалити").setExact(true));
    }

    @SuppressWarnings("unchecked")
    public List<String> horizontalOverflow(Locator row) {
        return (List<String>) row.evaluate("""
                row => {
                    const main = row.closest('main');
                    const documentWidth = document.documentElement.clientWidth;
                    const failures = [];
                    for (let node = row; node; node = node.parentElement) {
                        if (node.clientWidth && node.scrollWidth > node.clientWidth + 1) {
                            const role = node.dataset.slot || node.tagName;
                            failures.push(`${role}: scrollWidth=${node.scrollWidth}, clientWidth=${node.clientWidth}`);
                        }
                    }
                    for (const node of main.querySelectorAll('button, a[href], input, select, table')) {
                        // The shared, independently scrollable PageTabs strip is measured separately.
                        if (node.closest('[role="tablist"]')) continue;
                        if (node.closest('tbody') && !row.contains(node)) continue;
                        const bounds = node.getBoundingClientRect();
                        if (!bounds.width || !bounds.height) continue;
                        let left = 0;
                        let right = documentWidth;
                        for (let ancestor = node.parentElement; ancestor; ancestor = ancestor.parentElement) {
                            if (getComputedStyle(ancestor).overflowX === 'visible') continue;
                            const clip = ancestor.getBoundingClientRect();
                            left = Math.max(left, clip.left + ancestor.clientLeft);
                            right = Math.min(right, clip.left + ancestor.clientLeft + ancestor.clientWidth);
                        }
                        const style = getComputedStyle(node);
                        const contentLeft = bounds.left + parseFloat(style.paddingLeft);
                        const contentRight = bounds.right - parseFloat(style.paddingRight);
                        if (contentLeft < left - 1 || contentRight > right + 1) {
                            const label = node.getAttribute('aria-label') || node.innerText || node.getAttribute('placeholder');
                            failures.push(`${node.tagName} ${label || ''}: right=${Math.round(bounds.right)}, limit=${Math.round(right)}, left=${Math.round(bounds.left)}, limit=${Math.round(left)}`);
                        }
                    }
                    return failures;
                }
                """);
    }

    public String navigationScrollWidth() {
        return (String) page.getByRole(AriaRole.TABLIST).evaluate("""
                tabs => {
                    const strip = tabs.parentElement;
                    return `scrollWidth=${strip.scrollWidth}, clientWidth=${strip.clientWidth}, overflow-x=${getComputedStyle(strip).overflowX}`;
                }
                """);
    }
}
