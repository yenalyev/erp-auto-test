Picked up JAVA_TOOL_OPTIONS: -Dfile.encoding=UTF-8
14:22:17.845 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:22:17.858 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:22:17.931 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:22:17.950 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:22:17.951 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:22:17.952 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:22:17.952 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:22:17.955 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:22:23.479 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
14:22:23.486 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:22:23.487 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-15T12:22:24.051803600Z main ERROR Log4j API could not find a logging provider.
14:22:24.732 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:22:24.733 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:22:24.733 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:22:24.733 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
14:22:29.163 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
14:22:29.164 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: <redacted>)
14:22:29.744 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:29.752 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16691
14:22:29.782 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:30.913 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:30.919 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16691&size=500
14:22:30.920 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
PASS: archived location 16691; GET defect list empty
14:22:31.252 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:31.259 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692
14:22:31.262 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:31.593 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:31.597 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16692&size=500
14:22:31.599 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
PASS: archived location 16692; GET defect list empty
14:22:31.916 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:31.923 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693
14:22:31.969 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:32.291 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:32.299 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16693&size=500
14:22:32.300 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
PASS: archived location 16693; GET defect list empty
14:22:32.604 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:32.611 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16694
14:22:32.611 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:32.919 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:32.926 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16694&size=500
14:22:32.926 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
PASS: archived location 16694; GET defect list empty
14:22:33.239 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:33.252 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16695
14:22:33.253 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:33.558 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:33.571 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16695&size=500
14:22:33.571 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
PASS: archived location 16695; GET defect list empty
14:22:33.897 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:33.908 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16696
14:22:33.909 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:34.218 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:34.221 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16696&size=500
14:22:34.222 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
PASS: archived location 16696; GET defect list empty
14:22:34.522 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:34.529 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18121
14:22:34.530 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
PASS: archived resource 18121
14:22:34.856 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:22:34.859 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18122
14:22:34.860 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
PASS: archived resource 18122
14:22:34.954 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
PASS: first-run cleanup independently confirmed
