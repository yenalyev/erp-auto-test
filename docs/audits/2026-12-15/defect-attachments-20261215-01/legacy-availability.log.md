Picked up JAVA_TOOL_OPTIONS: -Dfile.encoding=UTF-8
14:35:31.501 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:35:31.512 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:35:31.595 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:35:31.614 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:35:31.615 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:35:31.616 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:35:31.617 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:35:31.620 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:35:31.623 [main] INFO  c.erp.utils.helpers.DatabaseHelper - DatabaseHelper initialized
14:35:32.860 [main] INFO  c.erp.utils.helpers.DatabaseHelper - ✅ Database connection established
14:35:33.052 [main] INFO  c.erp.utils.helpers.DatabaseHelper - Database connection closed
14:35:36.961 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
14:35:36.967 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:35:36.968 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-15T12:35:37.818658400Z main ERROR Log4j API could not find a logging provider.
14:35:38.627 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:35:38.628 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:35:38.628 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:35:38.629 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
14:35:42.603 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
14:35:42.604 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: <redacted>)
14:35:43.217 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:43.225 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/275/attachments/275.jpeg
14:35:43.228 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=275, fileStatus=200
14:35:43.645 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:43.652 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/274/attachments/274.jpeg
14:35:43.654 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=274, fileStatus=404
14:35:43.991 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:44.006 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/273/attachments/273.jpeg
14:35:44.008 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=273, fileStatus=404
14:35:44.384 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:44.396 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/272/attachments/272.jpeg
14:35:44.397 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=272, fileStatus=404
14:35:44.744 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:44.748 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/271/attachments/271.jpeg
14:35:44.750 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=271, fileStatus=404
14:35:45.054 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:45.067 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/270/attachments/270.jpeg
14:35:45.067 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=270, fileStatus=404
14:35:45.418 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:45.421 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/269/attachments/269.jpeg
14:35:45.422 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=269, fileStatus=404
14:35:45.761 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:45.768 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/268/attachments/268.jpeg
14:35:45.769 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=268, fileStatus=404
14:35:46.118 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:46.121 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/267/attachments/267.jpeg
14:35:46.122 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=267, fileStatus=404
14:35:46.477 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:46.479 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/266/attachments/266.png
14:35:46.480 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=266, fileStatus=404
14:35:46.833 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:46.839 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/265/attachments/265.jpeg
14:35:46.839 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=265, fileStatus=404
14:35:47.130 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:47.136 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/264/attachments/264.jpeg
14:35:47.136 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=264, fileStatus=404
14:35:47.422 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:47.424 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/263/attachments/263.jpeg
14:35:47.424 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=263, fileStatus=404
14:35:47.714 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:47.721 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/262/attachments/262.jpeg
14:35:47.721 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=262, fileStatus=404
14:35:48.010 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:48.016 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/261/attachments/261.jpeg
14:35:48.017 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=261, fileStatus=404
14:35:48.412 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:48.418 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/260/attachments/260.jpeg
14:35:48.419 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=260, fileStatus=404
14:35:48.756 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:48.764 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/259/attachments/259.jpeg
14:35:48.764 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=259, fileStatus=404
14:35:49.108 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:49.112 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/258/attachments/258.jpg
14:35:49.113 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=258, fileStatus=404
14:35:49.461 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:49.475 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/257/attachments/257.jpeg
14:35:49.476 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=257, fileStatus=404
14:35:49.758 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
14:35:49.770 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/256/attachments/256.jpeg
14:35:49.771 [main] ERROR io.qameta.allure.AllureLifecycle - Could not add attachment: no test is running
id=256, fileStatus=404
14:35:49.842 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
