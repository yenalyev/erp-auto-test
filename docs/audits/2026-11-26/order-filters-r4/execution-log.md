# Maven dev r4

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
[INFO] Compiling 1 source file with javac [debug parameters target 21] to target\order-filters-framework-20261125-r1\classes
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
09:04:12.929 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
09:04:12.999 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
09:04:13.354 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
09:04:13.450 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
09:04:13.453 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
09:04:13.455 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
09:04:13.456 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
09:04:13.460 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
09:04:13.461 [main] INFO  com.erp.listeners.TcmReportListener - TCM reporting is disabled
09:04:13.595 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
09:04:13.598 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
09:04:13.598 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
09:04:13.600 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
09:04:13.602 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
09:04:13.626 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
09:04:19.429 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
09:04:19.431 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-11-26T07:04:20.947659800Z main ERROR Log4j API could not find a logging provider.
09:04:21.969 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
09:04:22.154 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
09:04:22.535 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
09:04:22.680 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: OrderFiltersTest
09:04:22.682 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: OrderFiltersTest
09:04:22.687 [main] INFO  com.erp.tests.ui.BaseUITest - Setting up UI test context for: OrderFiltersTest
09:04:22.890 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext created for: OrderFiltersTest
09:04:25.777 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
09:04:25.779 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
09:04:25.779 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
09:04:25.779 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
09:04:33.415 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
09:04:33.544 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
09:04:33.544 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: [redacted])
09:04:34.579 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
09:04:36.400 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
09:04:37.256 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
09:04:37.344 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
09:04:37.837 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
09:04:37.868 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
09:04:38.302 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
09:04:38.324 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
09:04:38.764 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
09:04:38.787 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
09:04:39.205 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
09:04:39.231 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
09:04:39.518 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
09:04:39.617 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 19
09:04:40.011 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
09:04:40.350 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
09:04:41.569 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
09:04:41.574 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource order-filters-fdef4ba4-1db7-412d-976e-f10637715b4e-Ціль- successful (Status: 200)
09:04:42.024 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
09:04:42.030 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource order-filters-fdef4ba4-1db7-412d-976e-f10637715b4e-Контроль- successful (Status: 200)
09:04:42.612 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
09:04:42.668 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
09:04:45.240 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
09:04:45.264 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
09:04:45.716 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
09:04:45.783 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
09:04:46.287 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
09:04:46.343 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
09:04:46.921 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
09:04:46.969 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
09:04:47.464 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/orders
09:04:47.498 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create order successful (Status: 200)
09:04:48.568 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/users
09:04:48.576 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create user autotest-business-unit-owner-f0a45bcb26bf successful (Status: 200)
09:04:48.584 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Bootstrapping permanent password for user: autotest-business-unit-owner-f0a45bcb26bf
09:04:51.302 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Keycloak UPDATE_PASSWORD detected — setting permanent password
09:04:52.812 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
09:04:53.876 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
09:04:53.890 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-business-unit-owner-f0a45bcb26bf
09:04:53.891 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-business-unit-owner-f0a45bcb26bf (JSESSIONID: [redacted])
09:04:53.918 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Permanent password set for user: autotest-business-unit-owner-f0a45bcb26bf
09:04:54.527 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/8b30feca-3640-4ffe-9efa-bd558ee5334d
09:04:54.971 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/roles
09:04:55.605 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/catalog
09:04:57.137 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/8b30feca-3640-4ffe-9efa-bd558ee5334d/grants?includeRevoked=false
09:04:57.809 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/users/8b30feca-3640-4ffe-9efa-bd558ee5334d/grants
09:04:58.232 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/8b30feca-3640-4ffe-9efa-bd558ee5334d/grants?includeRevoked=false
09:04:58.246 [main] INFO  com.erp.fixtures.UserFixture - Created business actor username=autotest-business-unit-owner-f0a45bcb26bf businessRole=BUSINESS_UNIT_OWNER accessRoles=[Керівник локації] storageIds=[10416]
09:04:58.246 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_GLOBAL_ACTOR to Keycloak user autotest-business-unit-owner-f0a45bcb26bf
09:04:58.247 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: autotest-business-unit-owner-f0a45bcb26bf
09:04:58.247 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: autotest-business-unit-owner-f0a45bcb26bf
09:04:58.248 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: autotest-business-unit-owner-f0a45bcb26bf
09:05:01.891 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
09:05:01.908 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-business-unit-owner-f0a45bcb26bf
09:05:01.908 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-business-unit-owner-f0a45bcb26bf (JSESSIONID: [redacted])
09:05:01.964 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
09:05:02.608 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-FLT-API-001
09:05:03.180 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?storageIds=10416&page=0&size=100&resourceSearch=order-filters-fdef4ba4-1db7-412d-976e-f10637715b4e
09:05:04.199 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?storageIds=10416&storageIds=10420&size=100&resourceSearch=order-filters-fdef4ba4-1db7-412d-976e-f10637715b4e
09:05:04.662 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?storageIds=10420&page=0&size=100&resourceSearch=order-filters-fdef4ba4-1db7-412d-976e-f10637715b4e
09:05:04.875 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-API-001 - final state
09:05:04.933 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
09:05:04.935 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
09:05:04.957 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
09:05:05.869 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
09:05:05.946 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-032
09:05:06.388 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?storageIds=10416&storageIds=10417&storageIds=10418&storageIds=10419&page=0&size=100&resourceSearch=ORDER-FILTERS-FDEF4BA4-1DB7-412D-976E-F10637715B4E-%D0%A6%D0%86%D0%9B%D0%AC-_1795676681057_T1
09:05:06.813 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?storageIds=10416&storageIds=10417&storageIds=10418&storageIds=10419&page=0&size=100&resourceSearch=order-filters-fdef4ba4-1db7-412d-976e-f10637715b4e-absent
09:05:07.255 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders?storageIds=10416&storageIds=10417&storageIds=10418&storageIds=10419&page=0&size=100&resourceSearch=
09:05:07.439 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-032 - final state
09:05:07.466 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
09:05:07.467 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
09:05:07.473 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
09:05:08.317 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
09:05:08.385 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-FLT-UI-002
09:05:08.395 [main] INFO  com.erp.pages.BasePage - Navigating to [Замовлення]: https://dev.cukerochka.sbs/orders
09:05:15.254 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-002 — entire battalion subtree
09:05:15.405 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-002 - final state
09:05:15.424 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
09:05:15.425 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
09:05:15.430 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
09:05:16.324 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
09:05:16.459 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-FLT-UI-003
09:05:16.461 [main] INFO  com.erp.pages.BasePage - Navigating to [Замовлення]: https://dev.cukerochka.sbs/orders
09:05:22.776 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-003 — combined filters preserve customer
09:05:22.996 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-003 - final state
09:05:23.025 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
09:05:23.029 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
09:05:23.046 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
09:05:24.035 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
09:05:24.087 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-FLT-UI-004
09:05:24.088 [main] INFO  com.erp.pages.BasePage - Navigating to [Замовлення]: https://dev.cukerochka.sbs/orders
09:05:27.201 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-004 — customer filter name
09:05:27.327 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-004 - failure
09:05:27.346 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
09:05:27.346 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
09:05:27.349 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
09:05:27.987 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
09:05:28.032 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-FLT-UI-001
09:05:28.032 [main] INFO  com.erp.pages.BasePage - Navigating to [Замовлення]: https://dev.cukerochka.sbs/orders
09:05:30.463 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-001 — ID before filtering
09:05:31.750 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-001 — ID after filtering
09:05:31.856 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-FLT-UI-001 - final state
09:05:31.868 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
09:05:31.868 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
09:05:31.870 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
09:05:32.571 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
09:05:32.632 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-ORD-UI-002
09:05:32.633 [main] INFO  com.erp.pages.BasePage - Navigating to [Замовлення]: https://dev.cukerochka.sbs/orders
09:05:36.693 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-UI-002 — substring case-insensitive search
09:05:41.288 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-UI-002 — reset restores both battalions
09:05:41.396 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-ORD-UI-002 - final state
09:05:41.406 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
09:05:41.406 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
09:05:42.247 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/464
09:05:42.249 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:42.944 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/464/cancel?storageId=10416
09:05:42.950 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
09:05:43.409 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/464
09:05:43.411 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:43.807 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/465
09:05:43.810 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:44.225 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/465/cancel?storageId=10417
09:05:44.238 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
09:05:44.658 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/465
09:05:44.662 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:45.077 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/466
09:05:45.081 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:45.520 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/466/cancel?storageId=10418
09:05:45.523 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
09:05:45.949 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/466
09:05:45.949 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:46.327 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/467
09:05:46.332 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:46.724 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/467/cancel?storageId=10419
09:05:46.728 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
09:05:47.090 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/467
09:05:47.090 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:47.470 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/468
09:05:47.470 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:47.886 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/468/cancel?storageId=10417
09:05:47.888 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
09:05:48.290 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/468
09:05:48.293 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:48.677 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/469
09:05:48.679 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:49.083 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/orders/469/cancel?storageId=10420
09:05:49.085 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Cancel order successful (Status: 200)
09:05:49.489 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/orders/469
09:05:49.491 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get order by id successful (Status: 200)
09:05:49.881 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/8b30feca-3640-4ffe-9efa-bd558ee5334d/grants?includeRevoked=false
09:05:50.274 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/grants/5436/revoke
09:05:50.275 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Revoke access grant 5436 successful (Status: 200)
09:05:50.781 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/8b30feca-3640-4ffe-9efa-bd558ee5334d
09:05:50.783 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get user by id successful (Status: 200)
09:05:51.498 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/users/8b30feca-3640-4ffe-9efa-bd558ee5334d
09:05:51.502 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update user successful (Status: 200)
09:05:52.061 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/8b30feca-3640-4ffe-9efa-bd558ee5334d
09:05:52.061 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get user by id successful (Status: 200)
09:05:52.067 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored configured credentials for role DYNAMIC_GLOBAL_ACTOR
09:05:52.589 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/12298
09:05:52.999 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/12298
09:05:53.005 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 12298 successful (Status: 200)
09:05:53.457 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/12299
09:05:53.835 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/12299
09:05:53.838 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 12299 successful (Status: 200)
09:05:54.368 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10420/inventory?size=1000&size=500&page=0
09:05:54.371 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
09:05:54.775 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10420
09:05:55.137 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10420
09:05:55.139 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10420 successful (Status: 200)
09:05:55.552 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10419/inventory?size=1000&size=500&page=0
09:05:55.556 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
09:05:55.975 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10419
09:05:56.372 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10419
09:05:56.375 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10419 successful (Status: 200)
09:05:56.734 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10418/inventory?size=1000&size=500&page=0
09:05:56.737 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
09:05:57.075 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10418
09:05:57.479 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10418
09:05:57.483 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10418 successful (Status: 200)
09:05:57.851 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10417/inventory?size=1000&size=500&page=0
09:05:57.853 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
09:05:58.283 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10417
09:05:58.643 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10417
09:05:58.646 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10417 successful (Status: 200)
09:05:58.913 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10416/inventory?size=1000&size=500&page=0
09:05:58.916 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
09:05:59.312 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10416
09:05:59.651 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10416
09:05:59.653 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10416 successful (Status: 200)
09:06:00.008 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10415/inventory?size=1000&size=500&page=0
09:06:00.010 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
09:06:00.300 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/10415
09:06:00.639 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/10415
09:06:00.642 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 10415 successful (Status: 200)
09:06:00.661 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext closed for: OrderFiltersTest
09:06:00.661 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: OrderFiltersTest
09:06:00.775 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
09:06:00.776 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
09:06:00.818 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
09:06:01.345 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
09:06:01.345 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[ERROR] Tests run: 7, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 114.7 s <<< FAILURE! -- in TestSuite
[ERROR] com.erp.tests.ui.OrderFiltersTest.customerFilterHasRequestedName -- Time elapsed: 3.253 s <<< FAILURE!
org.opentest4j.AssertionFailedError: 
[Фільтр має бути позначено «Замовник»] 
Expecting value to be true but was false
	at com.erp.tests.ui.OrderFiltersTest.customerFilterHasRequestedName(OrderFiltersTest.java:103)
	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
	at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
	at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
	at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
	at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
	at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
	at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
	at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
	at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at org.testng.TestRunner.privateRun(TestRunner.java:739)
	at org.testng.TestRunner.run(TestRunner.java:614)
	at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
	at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
	at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
	at org.testng.SuiteRunner.run(SuiteRunner.java:312)
	at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
	at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
	at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
	at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
	at org.testng.TestNG.runSuites(TestNG.java:1112)
	at org.testng.TestNG.run(TestNG.java:1079)
	at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
	at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
	at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
	at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Failures: 
[ERROR]   OrderFiltersTest.customerFilterHasRequestedName:103 [Фільтр має бути позначено «Замовник»] 
Expecting value to be true but was false
[INFO] 
[ERROR] Tests run: 7, Failures: 1, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  02:18 min
[INFO] Finished at: 2026-11-26T09:06:02+02:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.2:test (default-test) on project erp-test: There are test failures.
[ERROR] 
[ERROR] See C:\Users\gigam\IdeaProjects\erp-auto-test\target\order-filters-framework-20261125-r1\surefire-reports for the individual test results.
[ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException

```
