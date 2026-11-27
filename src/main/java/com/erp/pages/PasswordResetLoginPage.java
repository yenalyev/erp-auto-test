package com.erp.pages;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

/** Fresh browser context on every attempt; passwords are never Allure step parameters. */
public final class PasswordResetLoginPage extends BasePage implements AutoCloseable {
    public enum Outcome { CHANGE_REQUIRED, REJECTED, AUTHENTICATED }
    private final BrowserContext context;

    public PasswordResetLoginPage(Browser browser) {
        this(browser.newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true)));
    }

    private PasswordResetLoginPage(BrowserContext context) {
        super(context.newPage());
        this.context = context;
        page.setDefaultTimeout(ConfigProvider.getUiTimeoutSeconds() * 1000);
    }

    public Outcome login(String username, String password) {
        page.navigate(ConfigProvider.getBackendUrl() + "/login?redirectUri="
                        + URLEncoder.encode(ConfigProvider.getBaseUrl(), StandardCharsets.UTF_8),
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
        page.locator("#username").fill(username);
        page.locator("#password").fill(password);
        page.locator("#kc-login").click();
        page.waitForCondition(() -> changeRequired() || rejected() || authenticated());
        if (changeRequired()) return Outcome.CHANGE_REQUIRED;
        return rejected() ? Outcome.REJECTED : Outcome.AUTHENTICATED;
    }

    private boolean changeRequired() { return page.locator("#password-new").isVisible(); }
    private boolean rejected() {
        return page.locator("#username").isVisible()
                && page.locator("#input-error, #kc-error-message, .kc-feedback-text, .pf-c-alert__title")
                .all().stream().anyMatch(Locator::isVisible);
    }
    private boolean authenticated() {
        return page.url().startsWith(ConfigProvider.getBaseUrl())
                && !page.url().contains("/login") && !page.locator("#username").isVisible();
    }

    public void assertNoErpSession() {
        APIResponse response = context.request().get(ConfigProvider.getBackendUrl()
                + ApiEndpointDefinition.USER_GET_ME.getPath());
        try { assertThat(response.status()).as("ERP unavailable before mandatory password change").isEqualTo(401); }
        finally { response.dispose(); }
    }

    public void changePassword(String password, String confirmation) {
        page.locator("#password-new").fill(password);
        page.locator("#password-confirm").fill(confirmation);
        page.locator("#kc-form-buttons input[type='submit'], #kc-form-buttons button[type='submit'], button[type='submit']")
                .first().click();
    }

    public void assertMismatchRejected() {
        page.locator("#password-new").waitFor();
        assertThat(page.locator("#input-error, #input-error-password-confirm, .kc-feedback-text, .pf-c-alert__title")
                .all().stream().anyMatch(Locator::isVisible)).as("Password mismatch has visible validation").isTrue();
        assertNoErpSession();
    }

    public void assertAuthenticatedAs(String username) {
        page.waitForCondition(this::authenticated);
        APIResponse response = context.request().get(ConfigProvider.getBackendUrl()
                + ApiEndpointDefinition.USER_GET_ME.getPath());
        try {
            assertThat(response.status()).isEqualTo(200);
            assertThat(new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.text()).path("username").asText())
                    .as("Authenticated target user").isEqualTo(username);
        } catch (java.io.IOException e) { throw new IllegalStateException("Invalid /users/me JSON", e); }
        finally { response.dispose(); }
    }

    @Override public void close() { context.close(); }
}
