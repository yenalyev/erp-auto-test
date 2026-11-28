package com.erp.utils.auth;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.Cookie;
import com.microsoft.playwright.options.WaitUntilState;
import io.restassured.http.ContentType;
import lombok.extern.slf4j.Slf4j;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Performs OAuth2 session login using a real headless Chromium browser (Playwright).
 * Login URL and API base URI both target {@link ConfigProvider#getBackendUrl()}.
 */
@Slf4j
public class PlaywrightSessionProvider implements AutoCloseable {

    private static final int SESSION_LOGIN_ATTEMPTS = 3;
    private static final long SESSION_LOGIN_RETRY_DELAY_MS = 1_000L;

    private final Playwright playwright;
    private final Browser browser;
    private final String backendUrl;

    public PlaywrightSessionProvider(String backendUrl) {
        this.backendUrl = backendUrl.replaceAll("/+$", "");
        this.playwright = Playwright.create();
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions().setHeadless(true);
        String channel = System.getProperty("framework.browser.channel");
        if (channel != null && !channel.isBlank()) {
            launchOptions.setChannel(channel);
        }
        this.browser = playwright.chromium().launch(launchOptions);
        log.info("🎭 Playwright browser initialized (headless Chromium), backend={}", this.backendUrl);
    }

    public Browser getBrowser() {
        return browser;
    }

    /**
     * Browser OAuth2 login → JSESSIONID cookies → verify {@code GET /api/v1/users/me}.
     */
    public Map<String, String> getSession(String username, String password) {
        log.info("🎭 Starting browser-based OAuth2 login for user: {}", username);
        RuntimeException lastFailure = null;
        for (int attempt = 1; attempt <= SESSION_LOGIN_ATTEMPTS; attempt++) {
            try {
                return loginInternal(username, password, password);
            } catch (RuntimeException failure) {
                lastFailure = failure;
                if (attempt == SESSION_LOGIN_ATTEMPTS || !isTransientLoginFailure(failure)) {
                    throw failure;
                }
                long delayMs = SESSION_LOGIN_RETRY_DELAY_MS * attempt;
                log.warn("Transient OAuth login failure for user {} (attempt {}/{}); retrying in {} ms: {}",
                        username, attempt, SESSION_LOGIN_ATTEMPTS, delayMs, failure.getMessage());
                sleepBeforeRetry(delayMs, failure);
            }
        }
        throw lastFailure;
    }

    /**
     * First login after {@code POST /users}: Keycloak requires UPDATE_PASSWORD.
     * Logs in with the one-time password and sets the permanent password from config.
     */
    public void bootstrapPermanentPassword(String username, String temporaryPassword, String permanentPassword) {
        log.info("🎭 Bootstrapping permanent password for user: {}", username);
        loginInternal(username, temporaryPassword, permanentPassword);
        log.info("✅ Permanent password set for user: {}", username);
    }

    private Map<String, String> loginInternal(String username, String loginPassword, String passwordIfForcedChange) {
        String redirectTarget = ConfigProvider.getBaseUrl();
        String loginUrl = backendUrl + "/login?redirectUri="
                + URLEncoder.encode(redirectTarget, StandardCharsets.UTF_8);

        try (BrowserContext context = browser.newContext(
                new Browser.NewContextOptions().setIgnoreHTTPSErrors(true))) {

            int timeoutMs = ConfigProvider.getTimeout() * 1000;

            Page page = context.newPage();
            page.setDefaultTimeout(timeoutMs);
            page.setDefaultNavigationTimeout(timeoutMs);

            page.navigate(loginUrl, new Page.NavigateOptions()
                    .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
                    .setTimeout(timeoutMs));
            log.debug("🎭 Navigated to {}, waiting for Keycloak form...", loginUrl);

            page.waitForSelector("#username", new Page.WaitForSelectorOptions().setTimeout(timeoutMs));
            page.fill("#username", username);
            page.fill("#password", loginPassword);
            page.click("#kc-login", new Page.ClickOptions().setNoWaitAfter(true));

            completeForcedPasswordChangeIfPresent(page, passwordIfForcedChange, timeoutMs);

            Map<String, String> cookies = waitForAuthenticatedSession(context, page, username, timeoutMs);

            log.info("✅ Browser session acquired for user: {} (JSESSIONID: {}...)",
                    username, cookies.get("JSESSIONID").substring(0, Math.min(8, cookies.get("JSESSIONID").length())));

            return cookies;
        }
    }

    private void completeForcedPasswordChangeIfPresent(Page page, String newPassword, int timeoutMs) {
        long deadline = System.currentTimeMillis() + Math.min(timeoutMs, 15_000);
        while (System.currentTimeMillis() < deadline) {
            try {
                String url = page.url();
                // Already past Keycloak login / UPDATE_PASSWORD — nothing to do
                if (!url.contains("/realms/") && !url.contains("/login")) {
                    return;
                }
                Locator newPasswordField = page.locator("#password-new");
                if (newPasswordField.count() > 0 && newPasswordField.first().isVisible()) {
                    log.info("🎭 Keycloak UPDATE_PASSWORD detected — setting permanent password");
                    page.fill("#password-new", newPassword);
                    page.fill("#password-confirm", newPassword);
                    page.locator("#kc-form-buttons input[type='submit'], #kc-form-buttons button[type='submit'], button[type='submit']")
                            .first()
                            .click(new Locator.ClickOptions().setNoWaitAfter(true));
                    page.waitForTimeout(1000);
                    return;
                }
            } catch (PlaywrightException e) {
                // Post-login redirect often destroys the execution context mid-query — retry
                if (e.getMessage() == null || !e.getMessage().contains("Execution context was destroyed")) {
                    throw e;
                }
            }
            page.waitForTimeout(300);
        }
    }

    /**
     * Poll until {@code GET /api/v1/users/me} succeeds — JSESSIONID from Keycloak alone is not enough.
     */
    private Map<String, String> waitForAuthenticatedSession(
            BrowserContext context, Page page, String username, int timeoutMs) {
        long deadline = System.currentTimeMillis() + timeoutMs;
        IllegalStateException lastError = null;
        URI localIssuer = localProfileIssuer(username);
        boolean profileSubmitted = false;

        while (System.currentTimeMillis() < deadline) {
            if (localIssuer != null && !profileSubmitted) {
                try {
                    profileSubmitted = completeLocalRequiredProfile(page, localIssuer, username);
                } catch (PlaywrightException failure) {
                    if (failure.getMessage() == null || !failure.getMessage().contains("Execution context was destroyed")) {
                        throw failure;
                    }
                }
            }
            Map<String, String> cookies = toCookieMap(context);
            if (cookies.containsKey("JSESSIONID")) {
                try {
                    verifyApiSession(cookies, username);
                    return cookies;
                } catch (IllegalStateException e) {
                    lastError = e;
                }
            }
            page.waitForTimeout(500);
        }

        if (lastError != null) {
            throw lastError;
        }
        throw new IllegalStateException(
                "OAuth login timed out after " + timeoutMs + "ms — no authenticated session");
    }

    private static URI localProfileIssuer(String username) {
        if (!"local-parallel".equals(System.getProperty("env")) || !username.matches("autotest-[a-z0-9_-]{1,55}")) {
            return null;
        }
        URI issuer = URI.create(ConfigProvider.getKeycloakUrl());
        String host = issuer.getHost();
        if (!"http".equals(issuer.getScheme()) || issuer.getUserInfo() != null
                || !("keycloak".equals(host) || "localhost".equals(host) || "127.0.0.1".equals(host)
                || "[::1]".equals(host))) {
            return null;
        }
        return issuer;
    }

    private static boolean completeLocalRequiredProfile(Page page, URI issuer, String username) {
        URI pageUrl = URI.create(page.url());
        if (!sameOrigin(issuer, pageUrl)) {
            return false;
        }

        Locator form = page.locator("form#kc-update-profile-form");
        if (!form.isVisible()) {
            return false;
        }
        String action = form.getAttribute("action");
        if (action == null) {
            return false;
        }
        URI formAction = pageUrl.resolve(action);
        String requiredActionPath = issuer.getPath().replaceAll("/+$", "")
                + "/realms/" + ConfigProvider.getKeycloakRealm() + "/login-actions/required-action";
        if (!sameOrigin(issuer, formAction) || !requiredActionPath.equals(formAction.getPath())
                || formAction.getRawQuery() == null
                || !java.util.Arrays.asList(formAction.getRawQuery().split("&")).contains("execution=VERIFY_PROFILE")) {
            return false;
        }

        // ERP creates synthetic users with names but no email. The local realm requires email
        // for VERIFY_PROFILE after the first password update.
        Locator email = form.locator("input#email[name=email]");
        if (!email.isVisible() || !email.inputValue().isBlank()) {
            return false;
        }
        email.fill(username + "@example.test");
        form.locator("input[type=submit], button[type=submit]:not([name=cancel-aia])")
                .first().click(new Locator.ClickOptions().setNoWaitAfter(true));
        log.info("Submitted the synthetic email during the local Keycloak profile action");
        return true;
    }

    private static boolean sameOrigin(URI issuer, URI url) {
        return issuer.getScheme().equals(url.getScheme())
                && issuer.getRawAuthority().equalsIgnoreCase(url.getRawAuthority());
    }

    private static Map<String, String> toCookieMap(BrowserContext context) {
        Map<String, String> cookies = new HashMap<>();
        for (Cookie c : context.cookies()) {
            cookies.put(c.name, c.value);
        }
        return cookies;
    }

    private void verifyApiSession(Map<String, String> cookies, String username) {
        var response = given()
                .baseUri(backendUrl)
                .cookies(cookies)
                .accept(ContentType.JSON)
                .when()
                .get("/api/v1/users/me")
                .then()
                .extract()
                .response();

        if (response.statusCode() != 200) {
            throw new IllegalStateException(String.format(
                    "Session login for '%s' failed API check GET /api/v1/users/me — status %d, body: %s",
                    username, response.statusCode(),
                    response.getBody().asString().substring(0, Math.min(200, response.getBody().asString().length()))));
        }
        log.info("✅ Session verified via /api/v1/users/me for user: {}", username);
    }

    private static boolean isTransientLoginFailure(Throwable failure) {
        for (Throwable current = failure; current != null; current = current.getCause()) {
            String message = current.getMessage();
            if (message == null) {
                continue;
            }
            String normalized = message.toLowerCase(java.util.Locale.ROOT);
            if (normalized.contains("err_connection_")
                    || normalized.contains("err_network_changed")
                    || normalized.contains("connection refused")
                    || normalized.contains("connection reset")
                    || normalized.contains("timed out")
                    || normalized.contains("timeout")
                    || normalized.contains("status 502")
                    || normalized.contains("status 503")
                    || normalized.contains("status 504")) {
                return true;
            }
        }
        return false;
    }

    private static void sleepBeforeRetry(long delayMs, RuntimeException originalFailure) {
        try {
            Thread.sleep(delayMs);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            originalFailure.addSuppressed(interrupted);
            throw originalFailure;
        }
    }

    @Override
    public void close() {
        try {
            browser.close();
        } catch (Exception e) {
            log.warn("⚠️  Error closing Playwright browser: {}", e.getMessage());
        }
        try {
            playwright.close();
        } catch (Exception e) {
            log.warn("⚠️  Error closing Playwright instance: {}", e.getMessage());
        }
        log.info("🎭 Playwright browser closed");
    }
}
