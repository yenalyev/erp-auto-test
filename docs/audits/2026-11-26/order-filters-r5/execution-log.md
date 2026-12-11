# Dev r6 log

```text
[INFO] Scanning for projects...
[INFO] 
[INFO] --------------------------< com.erp:erp-test >--------------------------
[INFO] Building ERP Test 1.0.0
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ erp-test ---
[INFO] Copying 3 resources from src\main\resources to target\order-filters-framework-20261125-r1\classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ erp-test ---
[INFO] Compiling 2 source files with javac [debug parameters target 21] to target\order-filters-framework-20261125-r1\classes
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/ProductionFixture.java: C:\Users\gigam\IdeaProjects\erp-auto-test\src\main\java\com\erp\fixtures\ProductionFixture.java uses or overrides a deprecated API.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/ProductionFixture.java: Recompile with -Xlint:deprecation for details.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ erp-test ---
[INFO] Copying 277 resources from src\test\resources to target\order-filters-framework-20261125-r1\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Compiling 1 source file with javac [debug parameters target 21] to target\order-filters-framework-20261125-r1\test-classes
[INFO] 
[INFO] --- surefire:3.5.2:test (default-test) @ erp-test ---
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
[INFO] Running TestSuite
10:05:08.725 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:05:08.764 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:05:09.034 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:05:09.119 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:05:09.121 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:05:09.123 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:05:09.124 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
10:05:09.129 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:05:09.132 [main] INFO  com.erp.listeners.TcmReportListener - TCM reporting is disabled
10:05:09.270 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
10:05:09.273 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
10:05:09.274 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
10:05:09.276 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
10:05:09.278 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
10:05:09.297 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
10:05:20.967 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
10:05:20.968 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-11-26T08:05:23.561839600Z main ERROR Log4j API could not find a logging provider.
10:05:25.913 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
10:05:26.330 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
10:05:27.055 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
10:05:27.198 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: OrderFiltersTest
10:05:27.199 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: OrderFiltersTest
10:05:27.203 [main] INFO  com.erp.tests.ui.BaseUITest - Setting up UI test context for: OrderFiltersTest
10:05:27.351 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext created for: OrderFiltersTest
10:05:30.312 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
10:05:30.317 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
10:05:30.319 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
10:05:30.320 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
10:05:40.612 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:05:40.944 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
10:05:40.945 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: [redacted])
10:05:43.294 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:05:47.931 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:05:49.096 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:05:49.272 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:05:50.029 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:05:50.198 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:05:50.778 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:05:50.906 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:05:51.301 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:05:51.436 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:05:51.821 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:05:51.878 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:05:52.281 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
10:05:52.598 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 19
10:05:53.051 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
10:05:53.521 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
10:05:54.822 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
10:05:54.832 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource order-filters-9314dc9e-ef60-4c50-88e9-698cad97ac6d-Ціль- successful (Status: 200)
10:05:55.297 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
10:05:55.302 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource order-filters-9314dc9e-ef60-4c50-88e9-698cad97ac6d-Контроль- successful (Status: 200)
10:05:55.820 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
10:05:55.900 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
10:05:57.953 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
10:05:58.006 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
10:05:58.327 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
10:05:58.393 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
10:05:58.731 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
10:05:58.763 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
10:05:59.060 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
10:05:59.113 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
10:05:59.455 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
10:05:59.492 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
10:06:00.606 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/users
10:06:00.611 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create user autotest-business-unit-owner-a2c76880303d successful (Status: 200)
10:06:00.615 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Bootstrapping permanent password for user: autotest-business-unit-owner-a2c76880303d
10:06:02.689 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Keycloak UPDATE_PASSWORD detected — setting permanent password
10:06:04.230 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:06:05.275 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:06:05.282 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-business-unit-owner-a2c76880303d
10:06:05.283 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-business-unit-owner-a2c76880303d (JSESSIONID: [redacted])
10:06:05.300 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Permanent password set for user: autotest-business-unit-owner-a2c76880303d
10:06:05.953 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/d8033ee5-e58f-4071-8a9d-8cf6aecaf9a0
10:06:06.445 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/roles
10:06:07.066 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/catalog
10:06:08.371 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/d8033ee5-e58f-4071-8a9d-8cf6aecaf9a0/grants?includeRevoked=false
10:06:08.805 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/users/d8033ee5-e58f-4071-8a9d-8cf6aecaf9a0/grants
10:06:09.116 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/d8033ee5-e58f-4071-8a9d-8cf6aecaf9a0/grants?includeRevoked=false
10:06:09.131 [main] INFO  com.erp.fixtures.UserFixture - Created business actor username=autotest-business-unit-owner-a2c76880303d businessRole=BUSINESS_UNIT_OWNER accessRoles=[Керівник локації] storageIds=[10836]
10:06:09.131 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_GLOBAL_ACTOR to Keycloak user autotest-business-unit-owner-a2c76880303d
10:06:09.132 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: autotest-business-unit-owner-a2c76880303d
10:06:09.132 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: autotest-business-unit-owner-a2c76880303d
10:06:09.133 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: autotest-business-unit-owner-a2c76880303d
10:06:12.155 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:06:12.175 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-business-unit-owner-a2c76880303d
10:06:12.175 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-business-unit-owner-a2c76880303d (JSESSIONID: [redacted])
10:06:12.300 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:06:13.783 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:06:14.076 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-FLT-API-001
10:06:14.438 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?storageIds=10836&page=0&size=100&resourceSearch=order-filters-9314dc9e-ef60-4c50-88e9-698cad97ac6d
10:06:15.956 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?resourceSearch=order-filters-9314dc9e-ef60-4c50-88e9-698cad97ac6d&storageIds=10836&storageIds=10840&size=100
10:06:16.310 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?storageIds=10840&page=0&size=100&resourceSearch=order-filters-9314dc9e-ef60-4c50-88e9-698cad97ac6d
10:06:16.574 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-API-001 - final state
10:06:16.642 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:06:16.643 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:06:16.658 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:06:17.419 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:06:17.530 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-032
10:06:18.082 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?storageIds=10836&storageIds=10837&storageIds=10838&storageIds=10839&page=0&size=100&resourceSearch=ORDER-FILTERS-9314DC9E-EF60-4C50-88E9-698CAD97AC6D-%D0%A6%D0%86%D0%9B%D0%AC-_1795680354448_T1
10:06:18.386 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?storageIds=10836&storageIds=10837&storageIds=10838&storageIds=10839&page=0&size=100&resourceSearch=order-filters-9314dc9e-ef60-4c50-88e9-698cad97ac6d-absent
10:06:19.004 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?storageIds=10836&storageIds=10837&storageIds=10838&storageIds=10839&page=0&size=100&resourceSearch=
10:06:19.341 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-032 - final state
10:06:19.520 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:06:19.521 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:06:19.531 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:06:20.695 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:06:20.858 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-FLT-UI-002
10:06:20.909 [main] INFO  com.erp.pages.BasePage - Navigating to [Замовлення]: https://dev.cukerochka.sbs/orders
10:06:29.569 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-002 — entire battalion subtree
10:06:30.121 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-002 - final state
10:06:30.365 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:06:30.367 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:06:30.374 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:06:43.237 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:06:43.301 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-FLT-UI-003
10:06:43.302 [main] INFO  com.erp.pages.BasePage - Navigating to [Замовлення]: https://dev.cukerochka.sbs/orders
10:06:50.318 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-003 — combined filters preserve customer
10:06:50.526 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-003 - final state
10:06:50.547 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:06:50.549 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:06:50.556 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:06:51.496 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:06:51.582 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-FLT-UI-004
10:06:51.584 [main] INFO  com.erp.pages.BasePage - Navigating to [Замовлення]: https://dev.cukerochka.sbs/orders
10:06:55.338 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-004 — customer filter name
10:06:55.472 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-004 - final state
10:06:55.487 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:06:55.488 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:06:55.492 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:06:56.199 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:06:56.251 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-FLT-UI-001
10:06:56.252 [main] INFO  com.erp.pages.BasePage - Navigating to [Замовлення]: https://dev.cukerochka.sbs/orders
10:07:00.343 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-001 — ID before filtering
10:07:03.061 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-001 — ID after filtering
10:07:03.365 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-001 - final state
10:07:03.437 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:07:03.442 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:07:03.459 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:07:04.437 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:07:04.568 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-UI-002
10:07:04.571 [main] INFO  com.erp.pages.BasePage - Navigating to [Замовлення]: https://dev.cukerochka.sbs/orders
10:07:09.315 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-UI-002 — substring case-insensitive search
10:07:20.482 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-UI-002 — reset restores both battalions
10:07:20.691 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-UI-002 - final state
10:07:20.713 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:07:20.713 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:07:22.295 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/631
10:07:22.301 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:22.749 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/631/cancel?storageId=10836
10:07:22.760 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
10:07:23.233 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/631
10:07:23.241 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:23.704 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/632
10:07:23.708 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:24.052 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/632/cancel?storageId=10837
10:07:24.058 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
10:07:24.404 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/632
10:07:24.409 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:24.753 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/633
10:07:24.758 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:25.150 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/633/cancel?storageId=10838
10:07:25.203 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
10:07:25.538 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/633
10:07:25.584 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:26.066 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/634
10:07:26.069 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:26.540 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/634/cancel?storageId=10839
10:07:26.543 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
10:07:27.002 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/634
10:07:27.006 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:27.595 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/635
10:07:27.598 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:27.917 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/635/cancel?storageId=10837
10:07:27.922 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
10:07:28.443 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/635
10:07:28.447 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:28.785 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/636
10:07:28.790 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:29.173 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/636/cancel?storageId=10840
10:07:29.178 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
10:07:29.541 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/636
10:07:29.599 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
10:07:30.135 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/d8033ee5-e58f-4071-8a9d-8cf6aecaf9a0/grants?includeRevoked=false
10:07:30.520 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/grants/5591/revoke
10:07:30.525 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Revoke access grant 5591 successful (Status: 200)
10:07:31.116 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/d8033ee5-e58f-4071-8a9d-8cf6aecaf9a0
10:07:31.120 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get user by id successful (Status: 200)
10:07:31.800 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/users/d8033ee5-e58f-4071-8a9d-8cf6aecaf9a0
10:07:31.803 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update user successful (Status: 200)
10:07:32.275 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/d8033ee5-e58f-4071-8a9d-8cf6aecaf9a0
10:07:32.279 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get user by id successful (Status: 200)
10:07:32.283 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored configured credentials for role DYNAMIC_GLOBAL_ACTOR
10:07:32.640 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/12981
10:07:32.992 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/12981
10:07:32.999 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 12981 successful (Status: 200)
10:07:33.337 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/12982
10:07:33.812 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/12982
10:07:33.817 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 12982 successful (Status: 200)
10:07:34.461 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10840/inventory?size=1000&size=500&page=0
10:07:34.467 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:07:34.902 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10840
10:07:35.245 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10840
10:07:35.249 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10840 successful (Status: 200)
10:07:35.554 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10839/inventory?size=1000&size=500&page=0
10:07:35.558 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:07:36.103 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10839
10:07:36.436 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10839
10:07:36.439 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10839 successful (Status: 200)
10:07:36.894 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10838/inventory?size=1000&size=500&page=0
10:07:36.898 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:07:37.430 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10838
10:07:37.958 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10838
10:07:37.965 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10838 successful (Status: 200)
10:07:38.384 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10837/inventory?size=1000&size=500&page=0
10:07:38.390 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:07:38.991 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10837
10:07:39.489 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10837
10:07:39.495 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10837 successful (Status: 200)
10:07:40.001 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10836/inventory?size=1000&size=500&page=0
10:07:40.006 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:07:40.423 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10836
10:07:40.731 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10836
10:07:40.735 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10836 successful (Status: 200)
10:07:41.201 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10835/inventory?size=1000&size=500&page=0
10:07:41.206 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:07:41.769 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10835
10:07:42.101 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10835
10:07:42.106 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10835 successful (Status: 200)
10:07:42.139 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext closed for: OrderFiltersTest
10:07:42.139 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: OrderFiltersTest
10:07:42.292 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
10:07:42.293 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
10:07:42.339 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
10:07:43.665 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
10:07:43.665 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 165.2 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  03:23 min
[INFO] Finished at: 2026-11-26T10:07:45+02:00
[INFO] ------------------------------------------------------------------------

```
