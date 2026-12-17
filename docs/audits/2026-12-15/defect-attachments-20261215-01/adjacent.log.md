Picked up JAVA_TOOL_OPTIONS: -Dfile.encoding=UTF-8
WARNING: A terminally deprecated method in sun.misc.Unsafe has been called
WARNING: sun.misc.Unsafe::staticFieldBase has been called by com.google.inject.internal.aop.HiddenClassDefiner (file:/C:/Program%20Files/JetBrains/IntelliJ%20IDEA%202025.3/plugins/maven/lib/maven3/lib/guice-5.1.0-classes.jar)
WARNING: Please consider reporting this to the maintainers of class com.google.inject.internal.aop.HiddenClassDefiner
WARNING: sun.misc.Unsafe::staticFieldBase will be removed in a future release
[INFO] Scanning for projects...
[INFO] 
[INFO] --------------------------< com.erp:erp-test >--------------------------
[INFO] Building ERP Test 1.0.0
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- surefire:3.5.2:test (default-cli) @ erp-test ---
[INFO] Using auto detected provider org.apache.maven.surefire.testng.TestNGProvider
[WARNING] System property [env] overwritten by user properties from Maven session
[WARNING] The system property console.encoding is configured twice! The property appears in <argLine/> and any of <systemPropertyVariables/>, <systemProperties/> or user property.
[WARNING] The system property sun.stdout.encoding is configured twice! The property appears in <argLine/> and any of <systemPropertyVariables/>, <systemProperties/> or user property.
[WARNING] The system property stderr.encoding is configured twice! The property appears in <argLine/> and any of <systemPropertyVariables/>, <systemProperties/> or user property.
[WARNING] The system property sun.stderr.encoding is configured twice! The property appears in <argLine/> and any of <systemPropertyVariables/>, <systemProperties/> or user property.
[WARNING] The system property stdout.encoding is configured twice! The property appears in <argLine/> and any of <systemPropertyVariables/>, <systemProperties/> or user property.
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
Picked up JAVA_TOOL_OPTIONS: -Dfile.encoding=UTF-8
WARNING: A terminally deprecated method in sun.misc.Unsafe has been called
WARNING: sun.misc.Unsafe::objectFieldOffset has been called by org.aspectj.weaver.loadtime.ClassLoaderWeavingAdaptor (file:/C:/Users/gigam/.m2/repository/org/aspectj/aspectjweaver/1.9.25/aspectjweaver-1.9.25.jar)
WARNING: Please consider reporting this to the maintainers of class org.aspectj.weaver.loadtime.ClassLoaderWeavingAdaptor
WARNING: sun.misc.Unsafe::objectFieldOffset will be removed in a future release
[INFO] Running TestSuite
14:16:26.859 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:16:26.878 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:16:26.991 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:27.025 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:16:27.027 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:16:27.027 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:16:27.028 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:16:27.030 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:27.031 [main] INFO  c.e.l.GoogleSheetsReportListener - 📊 Google Sheets reporting is disabled
14:16:27.032 [main] INFO  com.erp.listeners.TcmReportListener - TCM reporting is disabled
14:16:27.108 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
14:16:27.108 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
14:16:27.109 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
14:16:27.110 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
14:16:27.111 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
14:16:27.122 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:16:33.559 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
14:16:33.560 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-15T12:16:34.741195200Z main ERROR Log4j API could not find a logging provider.
14:16:35.512 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
14:16:35.630 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
14:16:35.850 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
14:16:35.913 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: DefectExcelExportUiTest
14:16:35.913 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: DefectExcelExportUiTest
14:16:35.914 [main] INFO  com.erp.tests.ui.BaseUITest - Setting up UI test context for: DefectExcelExportUiTest
14:16:35.993 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext created for: DefectExcelExportUiTest
14:16:37.094 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:16:37.095 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:16:37.095 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:16:37.096 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
14:16:42.018 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:16:42.192 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
14:16:42.193 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: <redacted>)
14:16:42.641 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:16:43.291 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:16:43.619 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:16:43.865 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:16:43.874 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:16:44.243 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/app-config
14:16:44.922 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:16:45.762 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:16:46.129 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16703
14:16:46.132 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16703 successful (Status: 200)
14:16:46.870 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:16:46.894 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:16:47.189 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:16:47.207 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:16:47.513 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:16:47.517 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource def-xlsx-e654e8db Альфа- successful (Status: 200)
14:16:47.829 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:16:47.833 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource def-xlsx-e654e8db Бета- successful (Status: 200)
14:16:48.129 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:16:48.158 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:16:48.512 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:16:48.539 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:16:48.852 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16707/inventory/state
14:16:48.854 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:49.833 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16707/inventory/state
14:16:49.836 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:50.161 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:50.473 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:50.476 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:16:51.202 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16707/inventory?size=500
14:16:51.205 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:16:51.580 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16707/inventory
14:16:51.583 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:16:51.876 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16707/inventory/state
14:16:51.879 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:52.661 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/relocations/receive
14:16:52.664 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Receive the test crew's Alpha stock successful (Status: 200)
14:16:53.024 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory/state
14:16:53.026 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:53.299 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory/state
14:16:53.301 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:53.623 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:53.872 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:53.884 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:16:54.179 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory?size=500
14:16:54.182 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:16:54.566 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory
14:16:54.569 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:16:54.810 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory/state
14:16:54.814 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:55.041 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory/state
14:16:55.045 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:55.301 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory/state
14:16:55.303 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:55.610 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:55.931 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:55.933 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:16:56.242 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory?size=500
14:16:56.245 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:16:56.585 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory
14:16:56.588 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:16:56.910 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory/state
14:16:56.912 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:57.348 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:57.355 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:16:57.737 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:57.740 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:16:58.103 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:58.105 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:16:58.514 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:58.517 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:16:58.887 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:58.890 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:16:59.244 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:59.245 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:16:59.613 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects/write-off
14:16:59.616 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Write off defect id=807 successful (Status: 200)
14:16:59.960 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects/write-off
14:16:59.962 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Write off defect id=808 successful (Status: 200)
14:17:00.278 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/807?storageId=16704
14:17:00.281 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read remaining defect after write-off successful (Status: 200)
14:17:00.576 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/808?storageId=16704
14:17:00.578 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read remaining defect after write-off successful (Status: 200)
14:17:00.903 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16704&size=500
14:17:00.905 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read all owned defects successful (Status: 200)
14:17:01.035 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:17:01.270 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-XLSX-007
14:17:01.276 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:17:05.476 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-007 — Бета
14:17:09.934 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-007 — змінено на Альфа
14:17:12.843 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-007 — скинуто всі умови
14:17:13.502 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-007 - final state
14:17:13.530 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:17:13.530 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:17:13.537 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:17:13.634 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-XLSX-009
14:17:13.637 [main] INFO  com.erp.pages.BasePage - Navigating to [Експорт даних (/export-analytics)]: https://dev.cukerochka.sbs/export-analytics
14:17:15.434 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: Брак — доступні таблиці експорту
14:17:16.610 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-009 — Брак, вибраний період
14:17:17.840 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-009 — зміна періоду на один день
14:17:18.328 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-009 - final state
14:17:18.349 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:17:18.349 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:17:18.360 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:17:18.527 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-XLSX-008
14:17:18.528 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:17:22.561 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-008 — немає збігів
14:17:23.169 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-008 - final state
14:17:23.181 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:17:23.182 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:17:23.185 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:17:23.290 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-XLSX-005
14:17:23.291 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:17:27.836 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-005 — включні межі
14:17:29.275 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-005 — один день
14:17:29.764 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-005 - final state
14:17:29.775 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:17:29.775 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:17:29.779 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:17:29.868 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-XLSX-006
14:17:29.868 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:17:35.750 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-006 — AND фільтрів
14:17:36.177 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-006 - final state
14:17:36.187 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:17:36.187 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:17:36.191 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:17:36.274 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-XLSX-001
14:17:36.690 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16704&size=500
14:17:36.693 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read all owned defects successful (Status: 200)
14:17:37.052 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory?size=500
14:17:37.054 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read owned inventory before/after export successful (Status: 200)
14:17:37.356 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16705&size=500
14:17:37.358 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read all owned defects successful (Status: 200)
14:17:37.699 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory?size=500
14:17:37.701 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read owned inventory before/after export successful (Status: 200)
14:17:37.706 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:17:40.935 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-001 — експорт журналу
14:17:41.555 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16704&size=500
14:17:41.559 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read all owned defects successful (Status: 200)
14:17:41.903 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory?size=500
14:17:41.906 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read owned inventory before/after export successful (Status: 200)
14:17:42.218 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16705&size=500
14:17:42.221 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read all owned defects successful (Status: 200)
14:17:42.548 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory?size=500
14:17:42.550 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read owned inventory before/after export successful (Status: 200)
14:17:42.692 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-001 - final state
14:17:42.702 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:17:42.703 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:17:42.706 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:17:42.786 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-XLSX-002
14:17:42.786 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:17:46.539 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-002 — ресурс Альфа
14:17:47.001 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-002 - final state
14:17:47.009 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:17:47.009 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:17:47.012 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:17:47.091 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-XLSX-003
14:17:47.091 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:17:51.213 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-003 — тип Склад
14:17:52.413 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-003 — два типи
14:17:53.447 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-003 — лише переміщення
14:17:53.960 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-003 - final state
14:17:53.971 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:17:53.972 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:17:53.975 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:17:54.076 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-XLSX-004
14:17:54.076 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:17:57.976 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-004 — повне списання
14:17:59.007 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-004 — не списано повністю
14:17:59.485 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-004 - final state
14:17:59.494 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:17:59.494 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:17:59.497 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:17:59.574 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-XLSX-010
14:17:59.574 [main] INFO  com.erp.pages.BasePage - Navigating to [Експорт даних (/export-analytics)]: https://dev.cukerochka.sbs/export-analytics
14:18:01.027 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: Брак — доступні таблиці експорту
14:18:01.921 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-010 — період очищено
14:18:02.666 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-010 - final state
14:18:02.675 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:18:02.675 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:18:02.679 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:18:02.766 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-XLSX-011
14:18:03.127 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:03.130 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:03.504 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:03.505 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:03.839 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:03.841 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:04.166 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:04.168 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:04.494 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:04.496 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:04.847 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:04.849 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:05.291 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:05.293 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:05.636 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:05.638 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:05.975 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:05.977 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:06.364 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:06.366 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:06.723 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:06.727 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:07.067 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:07.069 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:07.411 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:07.413 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:07.746 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:07.748 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:08.084 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:08.086 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:08.439 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:08.442 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:08.797 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:08.798 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:09.141 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:09.143 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:09.492 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:09.494 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:09.835 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:09.837 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:10.184 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:18:10.186 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create defect successful (Status: 200)
14:18:10.195 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:18:14.577 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-011 — друга сторінка з 26 записів
14:18:14.876 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16704&size=500
14:18:14.879 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read all owned defects successful (Status: 200)
14:18:15.286 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory?size=500
14:18:15.288 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read owned inventory before/after export successful (Status: 200)
14:18:15.581 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16705&size=500
14:18:15.582 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read all owned defects successful (Status: 200)
14:18:15.897 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory?size=500
14:18:15.899 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read owned inventory before/after export successful (Status: 200)
14:18:16.540 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16704&size=500
14:18:16.544 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read all owned defects successful (Status: 200)
14:18:16.949 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory?size=500
14:18:16.951 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read owned inventory before/after export successful (Status: 200)
14:18:17.251 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16705&size=500
14:18:17.254 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read all owned defects successful (Status: 200)
14:18:17.588 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory?size=500
14:18:17.590 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read owned inventory before/after export successful (Status: 200)
14:18:17.678 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-XLSX-011 - final state
14:18:17.693 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:18:17.693 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:18:18.017 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/write-off/139?storageId=16704
14:18:18.019 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned write-off successful (Status: 200)
14:18:18.328 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/write-off/140?storageId=16704
14:18:18.332 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned write-off successful (Status: 200)
14:18:18.671 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/832?storageId=16704
14:18:18.673 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:18.989 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/831?storageId=16704
14:18:18.991 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:19.367 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/830?storageId=16704
14:18:19.368 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:19.689 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/829?storageId=16704
14:18:19.692 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:20.002 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/828?storageId=16704
14:18:20.003 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:20.310 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/827?storageId=16704
14:18:20.311 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:20.619 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/826?storageId=16704
14:18:20.620 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:20.915 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/825?storageId=16704
14:18:20.917 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:21.225 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/824?storageId=16704
14:18:21.227 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:21.534 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/823?storageId=16704
14:18:21.536 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:21.857 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/822?storageId=16704
14:18:21.858 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:22.162 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/821?storageId=16704
14:18:22.164 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:22.493 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/820?storageId=16704
14:18:22.495 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:22.814 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/819?storageId=16704
14:18:22.816 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:23.127 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/818?storageId=16704
14:18:23.128 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:23.439 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/817?storageId=16704
14:18:23.441 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:23.756 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/816?storageId=16704
14:18:23.767 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:24.070 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/815?storageId=16704
14:18:24.071 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:24.393 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/814?storageId=16704
14:18:24.394 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:24.706 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/813?storageId=16704
14:18:24.708 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:25.026 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/812?storageId=16704
14:18:25.028 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:25.393 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/810?storageId=16705
14:18:25.395 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:25.708 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/809?storageId=16704
14:18:25.709 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:26.020 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/808?storageId=16704
14:18:26.022 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:26.333 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/807?storageId=16704
14:18:26.334 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:26.636 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/806?storageId=16704
14:18:26.637 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:27.000 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/805?storageId=16704
14:18:27.001 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete owned defect successful (Status: 200)
14:18:27.002 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
14:18:27.564 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33004?storageId=16704
14:18:27.840 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16707/inventory?size=1000&size=500&page=0
14:18:27.842 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:18:28.266 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16707/inventory/state
14:18:28.269 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:18:28.562 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16707/inventory/state
14:18:28.564 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:18:28.985 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:18:29.290 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:18:29.292 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:18:29.761 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16707/inventory
14:18:29.763 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:18:30.058 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16707/inventory/state
14:18:30.060 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:18:30.064 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16707
14:18:30.493 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16707
14:18:30.791 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16707
14:18:30.793 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16707 successful (Status: 200)
14:18:31.202 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16706/inventory?size=1000&size=500&page=0
14:18:31.204 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:18:31.511 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16707
14:18:31.513 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16707 successful (Status: 200)
14:18:31.942 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16706
14:18:32.251 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16706
14:18:32.252 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16706 successful (Status: 200)
14:18:32.667 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory?size=1000&size=500&page=0
14:18:32.669 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:18:32.978 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory/state
14:18:32.979 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:18:33.284 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory/state
14:18:33.286 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:18:33.591 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:18:33.893 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:18:33.895 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:18:34.241 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory
14:18:34.287 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:18:34.569 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705/inventory/state
14:18:34.570 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:18:34.575 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16705
14:18:34.876 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16705
14:18:35.170 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16705
14:18:35.172 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16705 successful (Status: 200)
14:18:35.477 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory?size=1000&size=500&page=0
14:18:35.479 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:18:35.770 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory/state
14:18:35.771 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:18:36.056 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory/state
14:18:36.058 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:18:36.410 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:18:36.708 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:18:36.711 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:18:37.044 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory
14:18:37.046 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:18:37.338 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704/inventory/state
14:18:37.340 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:18:37.344 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16704
14:18:37.686 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16704
14:18:37.979 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16704
14:18:38.030 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16704 successful (Status: 200)
14:18:38.350 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18125
14:18:38.353 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Deactivate owned resource successful (Status: 200)
14:18:38.681 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18126
14:18:38.683 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Deactivate owned resource successful (Status: 200)
14:18:38.690 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext closed for: DefectExcelExportUiTest
14:18:38.690 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: DefectExcelExportUiTest
14:18:38.739 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
14:18:39.016 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16703/inventory?size=1000&size=500&page=0
14:18:39.018 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:18:39.337 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16703
14:18:39.339 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
14:18:39.355 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
14:18:39.458 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
14:18:39.458 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 136.7 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  02:22 min
[INFO] Finished at: 2026-12-15T14:18:39+02:00
[INFO] ------------------------------------------------------------------------
