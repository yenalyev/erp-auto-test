package com.erp.tests.ui;

import com.erp.enums.UserRole;
import com.erp.tests.BaseTest;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.AllureScreenshots;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import java.net.URI;
import java.util.Map;

/**
 * Base class for all UI (end-to-end) tests.
 *
 * Lifecycle:
 *  - Suite-level Browser is shared via BaseTest → PlaywrightSessionProvider (single Chromium process).
 *  - Each test class gets its own BrowserContext (isolated cookies / storage).
 *  - Each test method gets its own Page, closed in @AfterMethod.
 *  - A full-page screenshot is attached via {@link com.erp.listeners.UiScreenshotListener}
 *    right after the {@code @Test} body (before Allure writes the result).
 *  - Use {@link #attachScreenshot(String)} for additional step captures inside tests.
 */
@Slf4j
@Listeners(com.erp.listeners.UiScreenshotListener.class)
public abstract class BaseUITest extends BaseTest {

    protected BrowserContext browserContext;
    protected Page page;

    /** UI-only runs skip JDBC by default, but an explicit suite-level DB opt-in must win. */
    @Override
    protected boolean shouldInitializeDatabase() {
        return ConfigProvider.useDatabase();
    }

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        log.info("Setting up UI test context for: {}", this.getClass().getSimpleName());

        PlaywrightSessionProvider provider = getPlaywrightSessionProvider();
        if (provider == null) {
            throw new IllegalStateException(
                    "PlaywrightSessionProvider is not initialised. " +
                    "Make sure Chromium is installed: mvn exec:java@install-chromium");
        }

        Browser browser = provider.getBrowser();
        browserContext = browser.newContext(contextOptions(getClass()));
        log.info("BrowserContext created for: {}", this.getClass().getSimpleName());
    }

    public static Browser.NewContextOptions contextOptions(Class<? extends BaseUITest> testClass) {
        Browser.NewContextOptions options = new Browser.NewContextOptions()
                .setIgnoreHTTPSErrors(true)
                .setAcceptDownloads(true);
        BrowserTimezone timezone = testClass.getAnnotation(BrowserTimezone.class);
        if (timezone != null) {
            options.setTimezoneId(timezone.value());
        }
        return options;
    }

    @AfterClass(alwaysRun = true)
    @Override
    public void classTeardown() {
        if (browserContext != null) {
            try {
                browserContext.close();
                log.info("BrowserContext closed for: {}", this.getClass().getSimpleName());
            } catch (Exception e) {
                log.warn("Error closing BrowserContext: {}", e.getMessage());
            }
        }
        super.classTeardown();
    }

    /**
     * Open a fresh page before each test. Subclasses can override and call super
     * if they need additional per-method setup.
     */
    @BeforeMethod(alwaysRun = true)
    @Override
    public void testSetup() {
        super.testSetup();
        page = browserContext.newPage();
        int timeoutMs = com.erp.utils.config.ConfigProvider.getUiTimeoutSeconds() * 1000;
        page.setDefaultTimeout(timeoutMs);
        page.setDefaultNavigationTimeout(timeoutMs);
        // Allure test UUID appears after onTestStart; capture on first screenshot / teardown.
        AllureScreenshots.rememberCurrentTest();
        log.debug("New Page created with UI timeout {}ms", timeoutMs);
    }

    /**
     * Close the page after each test. Screenshot is taken earlier by
     * {@link com.erp.listeners.UiScreenshotListener} while Allure storage still holds the case.
     */
    @AfterMethod(alwaysRun = true)
    public void uiTestTeardown() {
        try {
            if (page != null) {
                try {
                    page.close();
                } catch (Exception e) {
                    log.warn("Error closing Page: {}", e.getMessage());
                }
                page = null;
            }
        } finally {
            AllureScreenshots.clear();
        }
    }

    // -------------------------------------------------------------------------
    // Helpers
    // -------------------------------------------------------------------------

    /**
     * Inject session cookies into the current BrowserContext so that subsequent
     * page navigations are already authenticated (skips the login form).
     */
    protected void injectSessionCookies(Map<String, String> cookies, String domain) {
        // Some callers supply the frontend authority (localhost:5173). Cookies use the host only.
        String host = domain.replaceFirst(":\\d+$", "");
        for (Map.Entry<String, String> entry : cookies.entrySet()) {
            browserContext.addCookies(java.util.List.of(
                    new com.microsoft.playwright.options.Cookie(entry.getKey(), entry.getValue())
                            .setDomain(host)
                            .setPath("/")
            ));
        }
        log.debug("Injected {} cookie(s) into BrowserContext", cookies.size());
    }

    /**
     * Reuse the API session of the user currently bound to the role for UI actions.
     */
    protected Map<String, String> cachedSessionCookies(UserRole role) {
        return apiExecutor.sessionCookies(role);
    }

    /** Cookie domain of the frontend under test, for {@link #injectSessionCookies}. */
    protected String sessionCookieDomain() {
        return URI.create(ConfigProvider.getBaseUrl()).getHost();
    }

    /**
     * Persist a workspace for both the legacy global key and the current per-user key.
     * The frontend gives the per-user value precedence when both exist.
     */
    protected void injectWorkspaceView(String username, Object selectedStorageId) {
        String safeUsername = username.replace("\\", "\\\\").replace("'", "\\'");
        String safeStorageId = String.valueOf(selectedStorageId)
                .replace("\\", "\\\\")
                .replace("'", "\\'");
        browserContext.addInitScript(
                "localStorage.setItem('selectedStorageId', '" + safeStorageId + "');"
                        + "localStorage.setItem('selectedStorageId:" + safeUsername + "', '"
                        + safeStorageId + "');");
        log.debug("BrowserContext init script: selectedStorageId:{}={}", username, selectedStorageId);
    }

    protected void injectWorkspaceView(UserRole role, Object selectedStorageId) {
        injectWorkspaceView(apiExecutor.usernameForRole(role), selectedStorageId);
    }

    /** Global plans and cross-location flows need tech maps from all permitted storages. */
    protected void injectAllLocationsView() {
        browserContext.addInitScript("localStorage.setItem('selectedStorageId', 'all');");
        log.debug("BrowserContext init script: selectedStorageId=all");
    }

    protected void injectAllLocationsView(UserRole role) {
        injectWorkspaceView(role, "all");
    }

    /**
     * Capture the current page and attach a full-page PNG to the Allure report.
     */
    public void attachScreenshot(String label) {
        if (page == null) {
            log.warn("Cannot attach screenshot '{}': page is null", label);
            return;
        }
        try {
            byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
            AllureScreenshots.attachPng(label, screenshot);
        } catch (Exception e) {
            log.warn("Could not capture screenshot '{}': {}", label, e.getMessage());
        }
    }
}
