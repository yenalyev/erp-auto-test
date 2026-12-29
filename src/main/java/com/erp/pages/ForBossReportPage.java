package com.erp.pages;

import com.erp.utils.helpers.UiDownloadAssertions;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import io.qameta.allure.Allure;
import com.erp.api.clients.HttpSecretRedactor;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

import static org.assertj.core.api.Assertions.assertThat;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;

public class ForBossReportPage extends BasePage {
    public ForBossReportPage(Page page) { super(page); }

    @Step("Адмін відкриває «Звіт для Шефа» за поточний місяць")
    public ForBossReportPage open(String month) {
        Set<String> remaining = new HashSet<>();
        java.util.List.of(FOR_BOSS_TOTALS_GET, FOR_BOSS_AMMO_GET, FOR_BOSS_INITIATORS_GET,
                FOR_BOSS_UNITS_GET, FOR_BOSS_KIND_GET).forEach(endpoint -> remaining.add(endpoint.getPathTemplate()));
        Consumer<Response> listener = response -> {
            java.net.URI uri = java.net.URI.create(response.url());
            if (uri.getQuery() == null || !uri.getQuery().contains(month)) return;
            String path = uri.getPath();
            String endpoint = remaining.stream().filter(path::endsWith).findFirst().orElse(null);
            if (endpoint != null) {
                assertThat(response.status()).as("UI report request %s", path).isEqualTo(200);
                remaining.remove(endpoint);
            }
        };
        page.onResponse(listener);
        try {
            navigateTo(ConfigProvider.getBaseUrl() + "/analytics/zvit-dlia-shefa", "Звіт для Шефа");
            Locator selector = page.getByTestId("for-boss-months-select");
            selector.click();
            page.getByTestId("for-boss-months-option-" + month).waitFor();
            if (selector.innerText().contains("Всі місяці")) {
                page.getByTestId("for-boss-months-option-all").click();
            } else {
                Locator chips = page.locator("[data-testid^='for-boss-months-remove-']");
                while (chips.count() > 0) chips.first().click();
            }
            page.getByTestId("for-boss-months-option-" + month).click();
            page.keyboard().press("Escape");
            page.getByTestId("for-boss-months-remove-" + month).waitFor();
            page.waitForCondition(remaining::isEmpty);
            page.getByTestId("for-boss-totals-amunitionAmount").waitFor();
        } finally { page.offResponse(listener); }
        return this;
    }

    public BigDecimal total(String field) {
        return amount(page.getByTestId("for-boss-totals-" + field).locator("p").last());
    }

    public BigDecimal ammunitionGroup(String group) {
        return amount(page.getByTestId("for-boss-category-row-" + group).locator("td").last());
    }

    public BigDecimal initiatorGroup(String group) {
        return amount(page.getByTestId("for-boss-initiators-row-" + group).locator("td").last());
    }

    public BigDecimal kindAmount(String kind) {
        Locator row = page.getByTestId("for-boss-kind-row-" + kind);
        Locator section = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Видача БЧ за типом дії").setExact(true)).locator("..");
        section.locator("table").waitFor();
        Locator next = section.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Наступна сторінка").setExact(true));
        while (row.count() == 0 && next.count() > 0 && next.isEnabled()) next.click();
        return amount(row.locator("td").last());
    }

    private BigDecimal amount(Locator locator) {
        locator.waitFor();
        String text = locator.innerText().replaceAll("[\\s\\p{Z}]", "").replace(',', '.');
        return new BigDecimal(text);
    }

    @Step("Адмін завантажує Excel зі сторінки звіту")
    public byte[] downloadExcel() throws IOException {
        var download = page.waitForDownload(() -> {
            Response response = page.waitForResponse(r -> java.net.URI.create(r.url()).getPath()
                            .endsWith(FOR_BOSS_EXPORT_GET.getPathTemplate()),
                    () -> page.getByTestId("for-boss-export").click());
            Allure.addAttachment("Boss Excel export HTTP status", response.status() + " " + response.url());
            if (response.status() != 200) {
                Allure.addAttachment("Boss Excel export error", HttpSecretRedactor.redact(response.text()));
            }
            assertThat(response.status()).as("UI Excel export HTTP status: %s", response.url()).isEqualTo(200);
        });
        UiDownloadAssertions.assertXlsxSuggestedName(download.suggestedFilename());
        assertThat(download.failure()).isNull();
        return Files.readAllBytes(download.path());
    }
}
