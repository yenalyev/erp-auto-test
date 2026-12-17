package com.erp.pages;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;
import io.qameta.allure.Allure;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.ByteArrayInputStream;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static org.assertj.core.api.Assertions.assertThat;

/** Browser OAuth and Keycloak application initiated CONFIGURE_TOTP. Secrets stay in memory. */
public final class MfaLoginPage extends BasePage implements AutoCloseable {
    private static final Map<String, Long> USED_CODE_STEPS = new ConcurrentHashMap<>();
    private final BrowserContext context;

    public MfaLoginPage(Browser browser) {
        this(browser.newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true)));
    }

    private MfaLoginPage(BrowserContext context) {
        super(context.newPage());
        this.context = context;
        page.setDefaultTimeout(ConfigProvider.getUiTimeoutSeconds() * 1000);
    }

    public void login(String username, String password, boolean configure) {
        page.navigate(ConfigProvider.getBackendUrl() + "/login?redirectUri="
                        + URLEncoder.encode(ConfigProvider.getBaseUrl(), StandardCharsets.UTF_8),
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
        page.locator("#username").waitFor();
        if (configure) {
            page.navigate(page.url() + "&kc_action=CONFIGURE_TOTP");
        }
        page.locator("#username").fill(username);
        page.locator("#password").fill(password);
        page.locator("#kc-login").click();
        page.waitForCondition(() -> configurationRequired() || otpRequired() || authenticated());
    }

    public boolean configurationRequired() { return page.locator("input[name='totpSecret']").count() > 0; }
    public boolean otpRequired() { return page.locator("#otp").isVisible(); }
    private boolean authenticated() {
        return page.url().startsWith(ConfigProvider.getBaseUrl())
                && !page.url().contains("/login") && !page.locator("#username").isVisible();
    }

    public String enrollmentSecret() {
        assertThat(configurationRequired()).as("Keycloak requires authenticator setup").isTrue();
        // totpSecret hidden input contains Keycloak's raw secret, not its Base32 representation.
        if (!page.locator("#kc-totp-secret-key").isVisible()) page.locator("#mode-manual").click();
        page.locator("#kc-totp-secret-key").waitFor();
        return page.locator("#kc-totp-secret-key").innerText().replaceAll("\\s+", "");
    }

    public void submitEnrollment(String secret) {
        page.locator("#totp").fill(freshCode(secret));
        if (page.locator("#userLabel").isVisible()) page.locator("#userLabel").fill("autotest-reset-2fa");
        page.locator("#saveTOTP, form input[type='submit'], form button[type='submit']")
                .first().click();
    }

    public void submitOtp(String secret) {
        page.locator("#otp").fill(freshCode(secret));
        page.locator("#kc-login").click();
    }

    public void assertOtpRejected() {
        page.waitForCondition(() -> page.locator("#input-error-otp-code, #input-error, .kc-feedback-text, .pf-c-alert__title")
                .all().stream().anyMatch(Locator::isVisible));
        assertThat(otpRequired()).isTrue();
        assertNoErpSession();
    }

    public void assertNoErpSession() {
        APIResponse response = context.request().get(ConfigProvider.getBackendUrl()
                + ApiEndpointDefinition.USER_GET_ME.getPath());
        try { assertThat(response.status()).as("ERP inaccessible before 2FA completion").isEqualTo(401); }
        finally { response.dispose(); }
    }

    public void assertAuthenticatedAs(String username) {
        try { page.waitForCondition(this::authenticated); }
        catch (PlaywrightException failure) {
            attachScreenshot("Authenticator login did not complete — secrets masked");
            throw failure;
        }
        APIResponse response = context.request().get(ConfigProvider.getBackendUrl()
                + ApiEndpointDefinition.USER_GET_ME.getPath());
        try {
            assertThat(response.status()).isEqualTo(200);
            assertThat(new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.text()).path("username").asText())
                    .isEqualTo(username);
        } catch (java.io.IOException e) { throw new IllegalStateException("Invalid /users/me JSON", e); }
        finally { response.dispose(); }
    }

    /** Mask secret, QR and current codes before any enrollment screenshot is attached. */
    @Override public void attachScreenshot(String name) {
        byte[] bytes = page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setMask(List.of(
                page.locator("#kc-totp-secret-key, #kc-totp-secret-qr-code, input[name='totpSecret'], #totp, #otp, #password"))));
        Allure.addAttachment(name, "image/png", new ByteArrayInputStream(bytes), "png");
    }

    private String freshCode(String secret) {
        Long previous = USED_CODE_STEPS.get(secret);
        if (previous != null && previous == Instant.now().getEpochSecond() / 30) {
            // Keycloak rejects replay of an already consumed OTP, including the enrollment code.
            // Wait for a new time step rather than interpreting an invalid replay as an ERP defect.
            page.waitForCondition(() -> Instant.now().getEpochSecond() / 30 > previous,
                    new Page.WaitForConditionOptions().setTimeout(35_000));
        }
        long step = Instant.now().getEpochSecond() / 30;
        USED_CODE_STEPS.put(secret, step);
        return code(secret, step);
    }

    public static void clearUsedCodeState() { USED_CODE_STEPS.clear(); }

    private static String code(String secret, long step) {
        try {
            String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567";
            var output = new java.io.ByteArrayOutputStream();
            int bits = 0, value = 0;
            for (char character : secret.toUpperCase(Locale.ROOT).replace("=", "").toCharArray()) {
                int digit = alphabet.indexOf(character);
                if (digit < 0) throw new IllegalArgumentException("Invalid authenticator secret encoding");
                value = (value << 5) | digit;
                bits += 5;
                if (bits >= 8) { bits -= 8; output.write((value >> bits) & 255); }
            }
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(output.toByteArray(), "HmacSHA1"));
            byte[] hash = mac.doFinal(ByteBuffer.allocate(8).putLong(step).array());
            int offset = hash[hash.length - 1] & 15;
            int binary = ByteBuffer.wrap(hash, offset, 4).getInt() & 0x7fffffff;
            return String.format(Locale.ROOT, "%06d", binary % 1_000_000);
        } catch (java.security.GeneralSecurityException e) { throw new IllegalStateException("TOTP unavailable", e); }
    }

    @Override public void close() { context.close(); }
}
