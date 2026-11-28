package com.erp.pages;

import com.erp.utils.helpers.UiDownloadAssertions;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.concurrent.atomic.AtomicReference;
import static org.assertj.core.api.Assertions.assertThat;

public class LogisticsExportPage extends BasePage {
    public LogisticsExportPage(Page page) { super(page); }

    @Step("Відкрити Логістику")
    public LogisticsExportPage open() {
        navigateTo(ConfigProvider.getBaseUrl() + "/logistics", "Логістика");
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Журнал переміщень")).waitFor();
        return this;
    }

    public LogisticsExportPage openHistory() {
        page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Історія переміщень")).click();
        return this;
    }

    @Step("Завантажити Excel через Логістику")
    public byte[] downloadWorkbook() throws IOException {
        var captured = new AtomicReference<com.microsoft.playwright.Response>();
        var download = page.waitForDownload(new Page.WaitForDownloadOptions().setTimeout(120_000),
                () -> captured.set(page.waitForResponse(r -> java.net.URI.create(r.url()).getPath().endsWith("/api/v1/relocations/export"),
                        () -> page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Експорт").setExact(true)).click())));
        var response = captured.get();
        assertThat(response.status()).isEqualTo(200);
        assertThat(response.request().method()).isEqualTo("GET");
        var today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
        assertThat(java.net.URI.create(response.url()).getQuery().split("&"))
                .contains("startDate=" + today, "endDate=" + today, "include_batches=false");
        UiDownloadAssertions.assertXlsxSuggestedName(download.suggestedFilename());
        byte[] bytes = Files.readAllBytes(download.path());
        Allure.addAttachment("TC-REL-XLS-009 — Excel Логістики", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(bytes), "xlsx");
        return bytes;
    }
}
