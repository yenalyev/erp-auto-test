package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import static org.assertj.core.api.Assertions.assertThat;

/** CPMA-1066 controls, separate from the legacy free-text/status form helpers. */
public class NonSeriesTransferPage extends BasePage {
    private static final String NON_SERIES_BADGE = "несерійний виріб";

    public NonSeriesTransferPage(Page page) { super(page); }

    @Step("Відкрити створення несерійного виробу та обрати існуючий ресурс")
    public NonSeriesTransferPage createExisting(String product) {
        page.navigate(ConfigProvider.getBaseUrl() + NonSeriesProductionListPage.PATH_CREATE);
        page.getByText("Оберіть несерійний виріб...", new Page.GetByTextOptions().setExact(true)).click();
        page.getByPlaceholder("Пошук...", new Page.GetByPlaceholderOptions().setExact(true)).fill(product);
        page.getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(product)).click();
        page.locator("input[type='number']").first().fill("2");
        return this;
    }

    public void assertNoStatusControl() {
        assertThat(page.getByText("Статус", new Page.GetByTextOptions().setExact(true)).count()).isZero();
        assertThat(page.getByText("В роботі", new Page.GetByTextOptions().setExact(true)).count()).isZero();
        assertThat(page.getByText("Завершено", new Page.GetByTextOptions().setExact(true)).count()).isZero();
    }

    public Response save() {
        return page.waitForResponse(r -> r.url().endsWith("/api/v1/non-series-production") && "POST".equals(r.request().method()),
                () -> page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти виріб")).click());
    }

    @Step("Відкрити видачу й вибрати несерійний виріб і його партію у спільному списку ресурсів")
    public RelocationCreateOutputPage openTransfer(String product, String raw, String recipient, String batch) {
        page.navigate(ConfigProvider.getBaseUrl() + RelocationCreateOutputPage.PATH);
        var form = new RelocationCreateOutputPage(page).waitForLoaded();
        form.selectRecipientByLabel(recipient);
        inspectRegularTransferOption(raw);
        selectNonSeriesTransferOption(product);
        form.waitForAvailableBatchesToggle(0);
        if (!form.isAvailableBatchesExpanded(0)) form.toggleAvailableBatches(0);
        form.waitForAvailableBatchChips(0).selectAvailableBatch(0, batch)
                .fillSelectedBatchAmount(batch, "4").fillInvoiceIssuerDefaults();
        return form;
    }

    public void inspectRegularTransferOption(String resource) {
        var option = searchTransferOption(resource);
        PlaywrightAssertions.assertThat(option).isVisible();
        PlaywrightAssertions.assertThat(option).not().containsText(NON_SERIES_BADGE);
        closeTransferOptions(option);
    }

    public void selectNonSeriesTransferOption(String product) {
        nonSeriesTransferOption(product).click();
        selectedTransferLabel(product);
    }

    public void inspectNonSeriesTransferOption(String product) {
        closeTransferOptions(nonSeriesTransferOption(product));
    }

    public String selectedTransferLabel(String product) {
        Locator selected = transferResourceInput();
        page.waitForCondition(() -> selected.inputValue().contains(product));
        return selected.inputValue();
    }

    public Locator transferBatchAmount(String batch) {
        return page.getByText("Партія: " + batch, new Page.GetByTextOptions().setExact(true))
                .locator("xpath=..").locator("input[type='number']");
    }

    private Locator nonSeriesTransferOption(String product) {
        var option = searchTransferOption(product);
        PlaywrightAssertions.assertThat(option).containsText(NON_SERIES_BADGE);
        return option;
    }

    private void closeTransferOptions(Locator inspectedOption) {
        transferResourceInput().press("Escape");
        PlaywrightAssertions.assertThat(inspectedOption).not().isVisible();
    }

    private Locator searchTransferOption(String resource) {
        Locator input = transferResourceInput();
        input.click();
        input.fill(resource);
        return page.locator("[data-slot='combobox-item']:visible")
                .filter(new Locator.FilterOptions().setHasText(resource));
    }

    private Locator transferResourceInput() {
        return page.getByPlaceholder("Оберіть ресурс...", new Page.GetByPlaceholderOptions().setExact(true)).first();
    }
}
