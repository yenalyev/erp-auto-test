package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import static org.assertj.core.api.Assertions.assertThat;

/** CPMA-1066 controls, separate from the legacy free-text/status form helpers. */
public class NonSeriesTransferPage extends BasePage {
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

    @Step("Увімкнути Перемістити несерійні вироби у справжній формі видачі")
    public RelocationCreateOutputPage openTransfer(String product, String recipient, String batch) {
        page.navigate(ConfigProvider.getBaseUrl() + RelocationCreateOutputPage.PATH);
        var form = new RelocationCreateOutputPage(page).waitForLoaded();
        page.getByLabel("Перемістити несерійні вироби").check();
        form.selectRecipientByLabel(recipient).selectOutputResourceByName(product).fillOutputQuantity("4");
        form.waitForAvailableBatchesToggle(0);
        if (!form.isAvailableBatchesExpanded(0)) form.toggleAvailableBatches(0);
        form.waitForAvailableBatchChips(0).selectAvailableBatch(0, batch)
                .fillSelectedBatchAmount(batch, "4").fillInvoiceIssuerDefaults();
        return form;
    }
}
