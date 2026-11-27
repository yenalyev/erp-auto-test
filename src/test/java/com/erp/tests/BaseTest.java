package com.erp.tests;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.annotations.DynamicResourceViewer;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.GlobalBusinessActorScope;
import com.erp.fixtures.RuntimeIdentityFixture;
import com.erp.utils.config.RuntimeTestData;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.UserFixture;
import com.erp.services.CleanupService;
import com.erp.test_context.GlobalTestContext;
import com.erp.test_context.TestContext;
import com.erp.utils.TestcontainersManager;
import com.erp.utils.auth.AuthService;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseHelper;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import com.erp.api.clients.HttpClientSupport;
import com.erp.api.clients.SafeHttpDiagnosticsFilter;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.*;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@Slf4j
@Listeners({
        com.erp.listeners.TestCaseIdListener.class,
        com.erp.listeners.TestCaseIdAnnotationTransformer.class
})
public abstract class BaseTest {
    // Кожен клас повинен мати свій екземпляр
    protected ApiExecutor apiExecutor;
    protected GlobalTestContext testContext;

   // protected static ApiExecutor apiExecutor;
    protected static RequestSpecification requestSpec;
    protected static AuthService authService;
    protected static CleanupService cleanupService;
    protected static DatabaseHelper dbHelper;
    private GlobalBusinessActorScope dynamicResourceViewerScope;

    private static String baseUrl;
    private static String authToken;
    private static boolean tokenAuthAvailable;
    private static boolean isTestcontainersMode;
    private static boolean useDocker;
    protected static SessionClient sessionClient;
    private static PlaywrightSessionProvider playwrightSessionProvider;
    private static RuntimeIdentityFixture runtimeIdentities;

    // Зберігаємо створені ресурси для cleanup
    protected List<String> createdItemIds = new ArrayList<>();
    protected List<String> createdOrderIds = new ArrayList<>();

    @BeforeSuite(alwaysRun = true)
    public void globalSetup() {
        log.info("🚀 Starting test suite setup...");

        // Читаємо конфігурацію
        String profile = System.getProperty("env", "debug");
        log.info("📋 Running with profile: {}", profile);

        // Визначаємо чи використовувати Docker
        useDocker = Boolean.parseBoolean(System.getProperty("use.docker", "false"));
        isTestcontainersMode = "local".equals(profile) && useDocker;

        if (isTestcontainersMode) {
            try {
                log.info("🐳 Starting Testcontainers...");
                TestcontainersManager.start();
                baseUrl = TestcontainersManager.getApplicationUrl();
                log.info("✅ Testcontainers started successfully");
            } catch (Exception e) {
                log.error("❌ Failed to start Testcontainers: {}", e.getMessage());
                log.warn("⚠️  Falling back to configuration from properties file");
                baseUrl = ConfigProvider.getBaseUrl();  // ✅ Змінено
                isTestcontainersMode = false;
            }
        } else {
            log.info("📝 Running WITHOUT Testcontainers (using config from properties)");
            baseUrl = ConfigProvider.getBackendUrl();
        }

        log.info("🌐 Backend URL (API + login): {}", baseUrl);
        log.info("🖥️  Frontend URL (UI): {}", ConfigProvider.getBaseUrl());

        // Ініціалізуємо сервіси
        authService = new AuthService(baseUrl);
        cleanupService = new CleanupService(baseUrl);

        // Playwright потрібен лише для remote-середовищ (dev, staging, debug).
        // Testcontainers-режим використовує прямий token-based auth через локальний Keycloak.
        if (!isTestcontainersMode && !Boolean.getBoolean("auth.browser.disabled")) {
            try {
                playwrightSessionProvider = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl());
                authService.setPlaywrightSessionProvider(playwrightSessionProvider);
            } catch (Exception e) {
                log.warn("⚠️  Playwright initialization failed — falling back to RestAssured auth flow");
                log.warn("    Причина: {}. Встанови Chromium: mvn exec:java@install-chromium", e.getMessage());
            }
        }

        sessionClient = new SessionClient();
        // Ініціалізуємо ApiExecutor (використовує sessionClient для запитів та authService для кешування сесій)
        apiExecutor = new ApiExecutor(sessionClient, authService);

        dbHelper = null;
        // Database Helper тільки якщо потрібен
        if (shouldInitializeDatabase()) {
            initDatabase();
        }

        // Отримуємо токен авторизації
        authToken = authenticateUser();
        tokenAuthAvailable = (authToken != null);

        // Налаштовуємо RestAssured
        configureRestAssured();

        runtimeIdentities = new RuntimeIdentityFixture(
                new ApiExecutor(sessionClient, authService), playwrightSessionProvider);
        RuntimeTestData.initialize(runtimeIdentities);

        log.info("✅ Test suite setup completed");
    }

    @AfterSuite(alwaysRun = true)
    public void globalTeardown() {
        log.info("🧹 Starting test suite cleanup...");

        try {
            if (runtimeIdentities != null) runtimeIdentities.cleanup();
        } finally {
            sweepOrphanAutotestArtifactsQuietly("after suite", true);
            RuntimeTestData.reset();
            runtimeIdentities = null;

            // Зупиняємо Testcontainers
            if (isTestcontainersMode) {
                log.info("🐳 Stopping Testcontainers...");
                TestcontainersManager.stop();
            }

            // Закриваємо DB connection
            if (dbHelper != null) {
                dbHelper.closeConnection();
            }

            // Закриваємо Playwright браузер
            if (playwrightSessionProvider != null) {
                playwrightSessionProvider.close();
            }
        }

        log.info("✅ Test suite cleanup completed");
    }

    /** Retry only this suite's registered artifacts while the authenticated session is open. */
    private void sweepOrphanAutotestArtifactsQuietly(String phase, boolean includeStorages) {
        if (sessionClient == null || authService == null) {
            log.warn("Skipping artifact sweep {} — auth is not ready", phase);
            return;
        }
        try {
            log.info("🧹 Artifact sweep {} (storages={})...", phase, includeStorages);
            ApiExecutor executor = apiExecutor != null
                    ? apiExecutor
                    : new ApiExecutor(sessionClient, authService);
            TestArtifactCleanup.sweepOrphanAutotestArtifacts(executor, includeStorages);
        } catch (Exception e) {
            log.warn("Artifact sweep {} failed (suite continues): {}", phase, e.getMessage());
        }
    }


    @BeforeClass(alwaysRun = true)
    public void baseTestClassSetup() {
        log.info("📦 Setting up test class: {}", this.getClass().getSimpleName());
        log.info("Initializing Base Test Context for: {}", this.getClass().getSimpleName());

        // 1. Створюємо новий контекст для кожного тестового класу
        // Далі класи можуть перевизначити тестовий контекст
        this.testContext = new GlobalTestContext();

        // 2. Ініціалізуємо Executor саме з цим контекстом
        this.apiExecutor = new ApiExecutor(sessionClient, authService);

        if (getClass().isAnnotationPresent(DynamicResourceViewer.class)) {
            dynamicResourceViewerScope = new GlobalBusinessActorScope(
                    testContext, apiExecutor, getPlaywrightSessionProvider());
            try {
                dynamicResourceViewerScope.acquire(
                        UserRole.RESOURCE_VIEWER, BusinessRole.RESOURCE_VIEWER);
            } catch (RuntimeException e) {
                dynamicResourceViewerScope.release();
                dynamicResourceViewerScope = null;
                throw e;
            }
        }
    }



    @AfterClass(alwaysRun = true)
    public void classTeardown() {
        if (dynamicResourceViewerScope != null) {
            dynamicResourceViewerScope.release();
            dynamicResourceViewerScope = null;
        }
        log.info("🧹 Cleaning up test class: {}", this.getClass().getSimpleName());
    }

    protected UserFixture.BusinessActor dynamicResourceViewerActor() {
        if (dynamicResourceViewerScope == null) {
            throw new IllegalStateException(
                    "Test class must be annotated with @DynamicResourceViewer");
        }
        return dynamicResourceViewerScope.actor();
    }

    @BeforeMethod(alwaysRun = true)
    public void testSetup() {
        log.info("▶️  Starting test method");

        // Очищуємо списки створених ресурсів
        createdItemIds.clear();
        createdOrderIds.clear();

        // Оновлюємо токен тільки якщо Keycloak був доступний під час globalSetup.
        // Якщо токен не вдалося отримати на старті — не повторюємо спроби перед кожним тестом.
        if (tokenAuthAvailable && authService.isTokenExpired(authToken)) {
            log.debug("Token expired, refreshing...");
            String refreshed = authenticateUser();
            if (refreshed != null) {
                authToken = refreshed;
                updateRequestSpecWithToken();
            }
        }
    }

    @AfterMethod(alwaysRun = true)
    public void testTeardown() {
        log.info("🧹 Cleaning up after test method");

        // Cleanup створених ресурсів
        cleanupTestData();

        log.info("✅ Test method completed");
    }

    /**
     * Перевірка чи потрібно ініціалізувати Database Helper.
     * UI-тести перевизначають у {@link com.erp.tests.ui.BaseUITest}.
     */
    protected boolean shouldInitializeDatabase() {
        String profile = System.getProperty("env", "debug");

        // ✅ Використовуємо ConfigProvider
        return isTestcontainersMode || ConfigProvider.useDatabase() || "local".equals(profile);
    }

    /** A configured database is required; unavailable configured dependencies fail suite setup. */
    private void initDatabase() {
        boolean sshMode = ConfigProvider.isSshEnabled();
        try {
            dbHelper = new DatabaseHelper();
        } catch (Exception e) {
            dbHelper = null;
            throw new IllegalStateException("Configured database is unavailable. " + buildDbHint(sshMode, e), e);
        }
        if (!dbHelper.ping()) {
            dbHelper.closeConnection();
            dbHelper = null;
            throw new IllegalStateException("Configured database pre-flight failed: SELECT 1 did not succeed");
        }
        log.info("Database pre-flight check passed");
    }

    private String buildDbHint(boolean sshMode, Exception cause) {
        if (sshMode) {
            String rootMessage = cause.getCause() != null ? cause.getCause().getMessage() : cause.getMessage();
            if (rootMessage != null && rootMessage.contains("Connection refused")) {
                return "Hint: SSH host is unreachable. Check ssh.host, ssh.port and firewall rules in dev.properties.";
            }
            if (rootMessage != null && (rootMessage.contains("Auth fail") || rootMessage.contains("publickey"))) {
                return "Hint: SSH auth failed. Verify ssh.key.path or ssh.password in dev.properties.";
            }
            if (cause instanceof IllegalStateException) {
                return "Hint: Fill in ssh.host, ssh.username and either ssh.key.path or ssh.password in dev.properties.";
            }
            return "Hint: Check ssh.* properties in dev.properties.";
        }
        return "Hint: Check db.url, db.username and db.password in properties.";
    }

    /**
     * Автентифікація через Keycloak (token-based).
     * Повертає null якщо Keycloak недоступний — у такому разі suite продовжується
     * в session-only режимі (автентифікація через Playwright).
     */
    @Step("Authenticate user and get access token")
    private String authenticateUser() {
        if (playwrightSessionProvider != null) {
            log.info("🎭 Playwright session auth enabled — skipping Keycloak token grant");
            return null;
        }

        String username = ConfigProvider.getAuthUsername();
        String password = ConfigProvider.getAuthPassword();

        log.info("🔐 Authenticating user via Keycloak token grant: {}", username);

        try {
            String token = authService.getAccessToken(username, password);
            log.info("✅ Token authentication successful");
            return token;
        } catch (Exception e) {
            log.warn("⚠️  Token authentication unavailable (Keycloak not reachable at {}): {}",
                    ConfigProvider.getKeycloakUrl(), e.getMessage());
            log.warn("⚠️  Running in session-only mode — use Playwright-based auth (getSessionForUser)");
            return null;
        }
    }

    /**
     * Автентифікація конкретного користувача
     * Примітка: Зараз всі користувачі беруться з основного конфігу.
     * Якщо потрібна підтримка multiple users - додайте окремий properties файл.
     */
    @Step("Authenticate specific user: {userType}")
    protected String authenticateUser(String userType) {
        // ✅ Наразі використовуємо основного користувача
        // TODO: Додати підтримку різних типів користувачів якщо потрібно
        String username = ConfigProvider.getAuthUsername();
        String password = ConfigProvider.getAuthPassword();

        log.info("🔐 Authenticating user: {} (type: {})", username, userType);

        try {
            String token = authService.getAccessToken(username, password);
            log.info("✅ Authentication successful");
            return token;
        } catch (Exception e) {
            log.error("❌ Authentication failed: {}", e.getMessage());
            throw new RuntimeException("Failed to authenticate " + userType, e);
        }
    }

    /**
     * Налаштування RestAssured
     */
    private void configureRestAssured() {
        RestAssured.baseURI = baseUrl;
        RestAssured.config = HttpClientSupport.config();
        RestAssured.replaceFiltersWith(new SafeHttpDiagnosticsFilter(false));

        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/json")
                .setRelaxedHTTPSValidation();

        if (authToken != null) {
            builder.addHeader("Authorization", "Bearer " + authToken);
        }

        requestSpec = builder.build();

        log.info("✅ RestAssured configured");
    }

    /**
     * Оновлення токена в RequestSpec
     */
    private void updateRequestSpecWithToken() {
        if (authToken == null) {
            log.debug("⏭️  Skipping requestSpec update — no token available (session-only mode)");
            return;
        }

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .addHeader("Authorization", "Bearer " + authToken)
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/json")
                .setRelaxedHTTPSValidation()
                .build();

        log.info("✅ Token updated in RequestSpec");
    }

    /**
     * Очищення тестових даних після тесту
     */
    @Step("Cleanup test data")
    private void cleanupTestData() {
        String profile = System.getProperty("env", "debug");

        // В staging не видаляємо автоматично
        if ("staging".equals(profile)) {
            log.warn("⚠️  Staging mode - skipping automatic cleanup");
            if (!createdItemIds.isEmpty() || !createdOrderIds.isEmpty()) {
                log.info("📝 Created resources (manual cleanup required):");
                log.info("   Items: {}", createdItemIds);
                log.info("   Orders: {}", createdOrderIds);
            }
            return;
        }
    }

    //
    @Step("Верифікація цілісності даних: кількість записів не змінилася")
    protected <T> void assertDatabaseCountUnchanged(ApiEndpointDefinition getEndpoint,
                                                    long initialCount,
                                                    Class<T> responseClass,
                                                    Predicate<T> filter) {
        Response response = apiExecutor.execute(getEndpoint, UserRole.ADMIN);
        List<T> items = DatabaseIntegrityValidator.extractList(response, responseClass);

        long currentCount = items.stream().filter(filter).count();

        assertThat(currentCount)
                .as("Кількість записів у базі для " + responseClass.getSimpleName())
                .isEqualTo(initialCount);
    }

    /**
     * Допоміжний метод для реєстрації створених ресурсів
     */
    protected void registerCreatedItem(String itemId) {
        createdItemIds.add(itemId);
        log.debug("📝 Registered item for cleanup: {}", itemId);
    }

    protected void registerCreatedOrder(String orderId) {
        createdOrderIds.add(orderId);
        log.debug("📝 Registered order for cleanup: {}", orderId);
    }

    /**
     * Отримання токена (для використання в тестах)
     */
    protected String getAuthToken() {
        return authToken;
    }

    /**
     * Отримання RequestSpec (для використання в тестах)
     */
    protected RequestSpecification getRequestSpec() {
        return requestSpec;
    }

    /**
     * Database helper (для перевірок в БД)
     */
    protected DatabaseHelper getDbHelper() {
        return dbHelper;
    }

    /**
     * Lazy JDBC when {@code @BeforeSuite} ran on an instance that skipped DB
     * ({@code use.database=false} on dev). Historical GP seeds need a live connection.
     */
    protected DatabaseHelper ensureDatabaseHelper() {
        try {
            if (dbHelper != null) {
                dbHelper.getValidatedConnection();
                return dbHelper;
            }
            DatabaseHelper helper = new DatabaseHelper();
            if (!helper.ping()) {
                helper.closeConnection();
                log.warn("Lazy JDBC ping failed — DB-seeded tests will skip");
                return null;
            }
            dbHelper = helper;
            log.info("Lazy JDBC connection established for DB-seeded tests");
            return dbHelper;
        } catch (Exception e) {
            log.warn("Lazy JDBC init failed: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Expose the shared PlaywrightSessionProvider so UI-test subclasses can
     * reuse the already-launched Browser instance.
     */
    protected static PlaywrightSessionProvider getPlaywrightSessionProvider() {
        return playwrightSessionProvider;
    }
}
