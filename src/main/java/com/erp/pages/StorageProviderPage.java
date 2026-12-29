package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class StorageProviderPage extends BasePage {
    public StorageProviderPage(Page page) { super(page); }

    @Step("UI: редагування джерела локації {id}")
    public StorageProviderPage open(long id) {
        navigateTo(ConfigProvider.getBaseUrl() + "/storage/update/" + id, "Редагування локації");
        providerField();
        return this;
    }

    private Locator providerField() {
        // Both opening and reloading the form first render a spinner while the storage is fetched.
        Locator field = page.getByTestId("storage-provider");
        field.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return field;
    }

    @Step("UI: обрати джерело {provider}")
    public void choose(String provider) {
        page.getByTestId("storage-provider").click();
        page.getByTestId("storage-provider-" + provider.toLowerCase(java.util.Locale.ROOT)).click();
    }

    @Step("UI: очистити джерело")
    public void clear() {
        // Radix Select.Icon marks this visually present subtree aria-hidden.
        // Locate its explicit label directly; click still enforces visibility/actionability.
        page.getByTestId("storage-provider").locator("[aria-label='Clear']").click();
    }

    public void expectValue(String label) { assertThat(providerField()).containsText(label); }

    @Step("UI: зберегти локацію {id}")
    public void save(long id) {
        var response = page.waitForResponse(r -> r.request().method().equals("PUT")
                && r.url().endsWith("/api/v1/storages/" + id), () -> page.getByTestId("storage-form-submit").click());
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        page.waitForURL(url -> !url.contains("/storage/update/"));
    }

    @Step("UI: скасувати редагування")
    public void cancel() {
        page.getByTestId("storage-form-cancel").click();
        page.waitForURL(url -> !url.contains("/storage/update/"));
    }
}
