package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Uses the journal controls and the browser download, without assuming an export API. */
public class DisassembleExcelExportPage extends BasePage {
    public DisassembleExcelExportPage(Page page) { super(page); }

    @Step("Відкрити Виробництво та вибрати тип робіт Розбір")
    public DisassembleExcelExportPage open() {
        openProduction();
        var type = page.locator("label").filter(new Locator.FilterOptions().setHasText("Тип робіт"))
                .locator("xpath=following-sibling::button[1]").first();
        assertThat(type).isVisible();
        type.click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Розбір").setExact(true)).click();
        assertThat(type).hasText("Розбір");
        return this;
    }

    @Step("Відкрити журнал Виробництво")
    public DisassembleExcelExportPage openProduction() {
        page.navigate(ConfigProvider.getBaseUrl() + "/production");
        return this;
    }

    @Step("Відфільтрувати журнал розбору за ресурсом {resource}")
    public DisassembleExcelExportPage search(String resource, String expectedBatch) {
        return search(resource, expectedBatch, "disassemble");
    }

    @Step("Застосувати пошук продукту {resource} у журналі {journal}")
    public DisassembleExcelExportPage search(String resource, String expectedBatch, String journal) {
        var response = page.waitForResponse(r -> {
                    var uri = java.net.URI.create(r.url());
                    return uri.getPath().endsWith("/api/v1/" + journal) && "GET".equals(r.request().method())
                            && uri.getRawQuery() != null
                            && java.util.Arrays.stream(uri.getRawQuery().split("&"))
                            .map(p -> java.net.URLDecoder.decode(p, java.nio.charset.StandardCharsets.UTF_8))
                            .anyMatch(p -> p.equals("product=" + resource));
                },
                () -> page.getByPlaceholder("Пошук...").fill(resource));
        org.assertj.core.api.Assertions.assertThat(response.status()).as("Journal search response").isEqualTo(200);
        assertThat(page.locator("tbody tr").filter(new Locator.FilterOptions().setHasText(expectedBatch)))
                .hasCount(1);
        assertThat(page.locator("tbody tr").filter(new Locator.FilterOptions().setHasNotText(resource)))
                .hasCount(0);
        return this;
    }

    @Step("Перевірити доступність експорту Розбору в Excel")
    public void expectExportAvailable() {
        assertThat(exportButton()).isVisible();
        assertThat(exportButton()).isEnabled();
    }

    public Locator exportButton() {
        return page.getByTestId("production-export-excel");
    }

    public byte[] download() throws Exception { return DefectExcelExportPage.downloadWorkbook(page); }
}
