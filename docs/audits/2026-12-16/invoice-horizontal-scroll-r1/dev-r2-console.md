# Console evidence — dev-r2-console

```text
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
[INFO] --- resources:3.3.1:resources (default-resources) @ erp-test ---
[INFO] Copying 3 resources from src\main\resources to target\invoice-horizontal-scroll-dev-r1\classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ erp-test ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ erp-test ---
[INFO] Copying 311 resources from src\test\resources to target\invoice-horizontal-scroll-dev-r1\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Nothing to compile - all classes are up to date.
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
WARNING: A terminally deprecated method in sun.misc.Unsafe has been called
WARNING: sun.misc.Unsafe::objectFieldOffset has been called by org.aspectj.weaver.loadtime.ClassLoaderWeavingAdaptor (file:/C:/Users/gigam/.m2/repository/org/aspectj/aspectjweaver/1.9.25/aspectjweaver-1.9.25.jar)
WARNING: Please consider reporting this to the maintainers of class org.aspectj.weaver.loadtime.ClassLoaderWeavingAdaptor
WARNING: sun.misc.Unsafe::objectFieldOffset will be removed in a future release
[INFO] Running TestSuite
14:35:28.055 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:35:28.071 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:35:28.172 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:35:28.198 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:35:28.199 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:35:28.200 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:35:28.201 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:35:28.202 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:35:28.203 [main] INFO  com.erp.listeners.TcmReportListener - TCM reporting is disabled
14:35:28.261 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
14:35:28.262 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
14:35:28.263 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
14:35:28.264 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
14:35:28.265 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
14:35:28.274 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:35:32.829 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
14:35:32.830 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-16T12:35:34.194633300Z main ERROR Log4j API could not find a logging provider.
14:35:34.820 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
14:35:34.918 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
14:35:35.122 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
14:35:35.205 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: SupplierInvoiceFlowApiTest
14:35:35.205 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: SupplierInvoiceFlowApiTest
14:35:35.261 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:35:36.607 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:35:36.608 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:35:36.608 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:35:36.608 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
14:35:42.543 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:35:42.701 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
14:35:42.701 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: [redacted])
14:35:43.974 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:35:45.667 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:35:46.790 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:35:46.795 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ ADMIN returned 401 — re-login and retry once
14:35:46.797 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:35:46.797 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:35:46.798 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:35:46.799 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
14:35:50.457 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:35:50.519 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
14:35:50.519 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: [redacted])
14:35:51.119 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:35:51.148 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:35:51.615 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:35:51.644 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:35:52.125 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:35:52.322 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:35:52.751 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:35:53.043 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:35:53.653 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:35:54.457 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18489
14:35:54.903 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:35:55.374 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18490
14:35:55.841 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18489
14:35:56.351 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18490
14:35:56.898 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17469&resourceIds=18489
14:35:57.413 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17469&resourceIds=18490
14:35:57.904 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17469
14:35:58.399 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17470&resourceIds=18489
14:35:58.928 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17470&resourceIds=18490
14:35:59.422 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17470
14:35:59.884 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:35:59.915 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:36:00.016 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-SIF-API-008
14:36:01.170 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/relocations/receive
14:36:02.615 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices
14:36:03.078 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/244
14:36:04.434 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/users
14:36:04.438 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create user successful (Status: 200)
14:36:05.416 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Bootstrapping permanent password for user: autotest-business-unit-owner-21f06e6aa55f
14:36:07.711 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Keycloak UPDATE_PASSWORD detected — setting permanent password
14:36:09.301 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:36:09.312 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-business-unit-owner-21f06e6aa55f
14:36:09.312 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-business-unit-owner-21f06e6aa55f (JSESSIONID: [redacted])
14:36:09.330 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Permanent password set for user: autotest-business-unit-owner-21f06e6aa55f
14:36:09.791 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/64e3a729-25b2-4ddc-855d-9445d8f2a577
14:36:10.282 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/roles
14:36:10.884 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/catalog
14:36:11.751 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/64e3a729-25b2-4ddc-855d-9445d8f2a577/grants?includeRevoked=false
14:36:12.240 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/users/64e3a729-25b2-4ddc-855d-9445d8f2a577/grants
14:36:12.755 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/64e3a729-25b2-4ddc-855d-9445d8f2a577/grants?includeRevoked=false
14:36:12.762 [main] INFO  com.erp.fixtures.UserFixture - Created business actor username=autotest-business-unit-owner-21f06e6aa55f businessRole=BUSINESS_UNIT_OWNER accessRoles=[Керівник локації] storageIds=[17469]
14:36:12.763 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: autotest-business-unit-owner-21f06e6aa55f
14:36:12.763 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: autotest-business-unit-owner-21f06e6aa55f
14:36:12.763 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: autotest-business-unit-owner-21f06e6aa55f
14:36:15.894 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:36:15.905 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-business-unit-owner-21f06e6aa55f
14:36:15.906 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-business-unit-owner-21f06e6aa55f (JSESSIONID: [redacted])
14:36:15.921 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user autotest-business-unit-owner-21f06e6aa55f
14:36:16.380 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:36:16.400 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET /users/me as DYNAMIC_LOCATION_OWNER successful (Status: 200)
14:36:16.894 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/244
14:36:17.357 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/244
14:36:18.040 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/244
14:36:18.463 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/244
14:36:18.909 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/244/cancel
14:36:19.404 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/244
14:36:19.711 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33380/documents
14:36:20.200 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17470&size=100
14:36:20.587 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/244
14:36:21.213 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/244
14:36:21.559 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/244
14:36:21.564 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
14:36:21.788 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/64e3a729-25b2-4ddc-855d-9445d8f2a577/grants?includeRevoked=false
14:36:22.110 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/grants/6834/revoke
14:36:22.113 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Revoke access grant 6834 successful (Status: 200)
14:36:22.484 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/64e3a729-25b2-4ddc-855d-9445d8f2a577
14:36:22.485 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get user by id successful (Status: 200)
14:36:22.944 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/users/64e3a729-25b2-4ddc-855d-9445d8f2a577
14:36:22.947 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update user successful (Status: 200)
14:36:23.322 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/64e3a729-25b2-4ddc-855d-9445d8f2a577
14:36:23.334 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get user by id successful (Status: 200)
14:36:23.663 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33380/documents
14:36:23.680 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
14:36:24.195 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33380?storageId=17469
14:36:24.500 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18489?source=ACCOUNTING
14:36:24.794 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18489?source=ACCOUNTING
14:36:25.086 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18490?source=ACCOUNTING
14:36:25.376 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18490?source=ACCOUNTING
14:36:25.678 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18489
14:36:26.001 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18490
14:36:26.271 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17469&resourceIds=18489
14:36:26.601 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17469&resourceIds=18490
14:36:26.919 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17469
14:36:27.293 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17470&resourceIds=18489
14:36:27.624 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17470&resourceIds=18490
14:36:27.930 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17470
14:36:28.314 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18489
14:36:28.584 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18489
14:36:28.585 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18489 successful (Status: 200)
14:36:28.904 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18490
14:36:29.201 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18490
14:36:29.203 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18490 successful (Status: 200)
14:36:29.512 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17470/inventory?size=1000&size=500&page=0
14:36:29.514 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:29.871 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17470
14:36:30.175 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17469/inventory?size=1000&size=500&page=0
14:36:30.178 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:30.515 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17469
14:36:30.810 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17468/inventory?size=1000&size=500&page=0
14:36:30.812 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:31.143 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17468
14:36:31.508 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17468
14:36:31.510 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17468 successful (Status: 200)
14:36:31.825 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17469
14:36:31.827 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17469 successful (Status: 200)
14:36:32.132 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17470
14:36:32.135 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17470 successful (Status: 200)
14:36:32.469 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=IPf8081cbf644d&size=100&status=ACTIVE
14:36:32.801 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17471/inventory?size=1000&size=500&page=0
14:36:32.802 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:33.111 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17471
14:36:33.418 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17471
14:36:33.422 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17471 successful (Status: 200)
14:36:33.442 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:36:33.442 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:36:33.452 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:36:33.780 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:36:33.798 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:36:34.124 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:36:34.137 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:36:34.487 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:36:34.503 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:36:34.799 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:36:34.826 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:36:35.180 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:36:35.250 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:36:35.581 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:36:35.887 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18492
14:36:36.256 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:36:36.560 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18493
14:36:36.862 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18492
14:36:37.168 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18493
14:36:37.481 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17473&resourceIds=18492
14:36:37.784 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17473&resourceIds=18493
14:36:38.151 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17473
14:36:38.472 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17474&resourceIds=18492
14:36:38.806 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17474&resourceIds=18493
14:36:39.135 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17474
14:36:39.472 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:36:39.484 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:36:39.493 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-SIF-API-003
14:36:40.316 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices
14:36:40.720 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/245
14:36:41.063 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/245
14:36:41.471 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/245/enter
14:36:42.477 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/relocations/receive
14:36:42.873 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/245
14:36:43.308 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33385/documents
14:36:44.200 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/relocations/receive
14:36:44.580 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/245
14:36:44.953 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17473&resourceIds=18492
14:36:45.307 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17473&resourceIds=18493
14:36:45.652 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17474&resourceIds=18492
14:36:46.041 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17474&size=100
14:36:46.409 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/245
14:36:46.749 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/245/reopen
14:36:47.097 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/245/cancel
14:36:47.445 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/245
14:36:47.824 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33385/documents
14:36:48.195 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33386/documents
14:36:48.226 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
14:36:48.646 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33385?storageId=17473
14:36:48.649 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
14:36:49.034 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33386?storageId=17473
14:36:49.324 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18492?source=ACCOUNTING
14:36:49.607 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18492?source=ACCOUNTING
14:36:49.895 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18493?source=ACCOUNTING
14:36:50.189 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18493?source=ACCOUNTING
14:36:50.495 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18492
14:36:50.793 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18493
14:36:51.106 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17473&resourceIds=18492
14:36:51.445 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17473&resourceIds=18493
14:36:51.780 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17473
14:36:52.096 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17474&resourceIds=18492
14:36:52.484 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17474&resourceIds=18493
14:36:52.838 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17474
14:36:53.190 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18492
14:36:53.450 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18492
14:36:53.452 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18492 successful (Status: 200)
14:36:53.713 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18493
14:36:54.010 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18493
14:36:54.012 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18493 successful (Status: 200)
14:36:54.322 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17474/inventory?size=1000&size=500&page=0
14:36:54.325 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:54.784 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17474
14:36:55.110 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17473/inventory?size=1000&size=500&page=0
14:36:55.112 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:55.557 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17473
14:36:55.974 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17472/inventory?size=1000&size=500&page=0
14:36:55.977 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:56.316 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17472
14:36:56.737 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17472
14:36:56.740 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17472 successful (Status: 200)
14:36:57.057 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17473
14:36:57.060 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17473 successful (Status: 200)
14:36:57.477 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17474
14:36:57.480 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17474 successful (Status: 200)
14:36:57.788 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=IP7294310498bc&size=100&status=ACTIVE
14:36:58.215 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17475/inventory?size=1000&size=500&page=0
14:36:58.217 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:58.547 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17475
14:36:58.835 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17475
14:36:58.838 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17475 successful (Status: 200)
14:36:58.849 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:36:58.849 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:36:58.855 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:36:59.372 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:36:59.392 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:36:59.718 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:36:59.735 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:37:00.170 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:37:00.189 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:37:00.427 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:37:00.460 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:37:00.673 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:37:00.777 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:37:01.024 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:37:01.416 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18494
14:37:01.719 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:37:02.136 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18495
14:37:02.439 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18494
14:37:02.857 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18495
14:37:03.293 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17477&resourceIds=18494
14:37:03.629 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17477&resourceIds=18495
14:37:04.087 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17477
14:37:04.508 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17478&resourceIds=18494
14:37:04.808 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17478&resourceIds=18495
14:37:05.274 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17478
14:37:05.725 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:37:05.737 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:37:05.746 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-SIF-API-001
14:37:06.620 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/relocations/receive
14:37:06.967 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/246
14:37:07.336 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/246
14:37:07.626 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/246
14:37:07.882 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33389/documents
14:37:08.180 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17477&resourceIds=18494
14:37:08.445 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17477&resourceIds=18495
14:37:08.714 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17478&resourceIds=18494
14:37:09.022 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17478&size=100
14:37:09.334 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/246
14:37:09.671 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/246/reopen
14:37:09.990 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/246/cancel
14:37:10.246 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/246
14:37:10.554 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33389/documents
14:37:10.570 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
14:37:10.887 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33389?storageId=17477
14:37:11.102 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18494?source=ACCOUNTING
14:37:11.372 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18494?source=ACCOUNTING
14:37:11.638 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18495?source=ACCOUNTING
14:37:11.876 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18495?source=ACCOUNTING
14:37:12.163 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18494
14:37:12.577 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18495
14:37:12.993 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17477&resourceIds=18494
14:37:13.281 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17477&resourceIds=18495
14:37:13.512 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17477
14:37:13.764 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17478&resourceIds=18494
14:37:14.090 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17478&resourceIds=18495
14:37:14.354 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17478
14:37:14.665 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18494
14:37:14.961 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18494
14:37:14.963 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18494 successful (Status: 200)
14:37:15.413 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18495
14:37:15.830 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18495
14:37:15.832 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18495 successful (Status: 200)
14:37:16.129 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17478/inventory?size=1000&size=500&page=0
14:37:16.130 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:37:16.442 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17478
14:37:16.873 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17477/inventory?size=1000&size=500&page=0
14:37:16.875 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:37:17.154 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17477
14:37:17.558 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17476/inventory?size=1000&size=500&page=0
14:37:17.560 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:37:17.945 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17476
14:37:18.351 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17476
14:37:18.353 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17476 successful (Status: 200)
14:37:18.638 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17477
14:37:18.640 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17477 successful (Status: 200)
14:37:18.932 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17478
14:37:18.933 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17478 successful (Status: 200)
14:37:19.360 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=IP0d6e3692a9cd&size=100&status=ACTIVE
14:37:19.659 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17479/inventory?size=1000&size=500&page=0
14:37:19.660 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:37:20.098 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17479
14:37:20.393 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17479
14:37:20.395 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17479 successful (Status: 200)
14:37:20.403 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:37:20.403 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:37:20.406 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:37:20.855 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:37:20.879 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:37:21.207 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:37:21.220 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:37:21.548 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:37:21.559 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:37:21.971 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:37:21.990 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:37:22.341 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:37:22.423 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:37:22.766 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:37:23.008 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18499
14:37:23.338 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:37:23.633 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18500
14:37:23.920 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18499
14:37:24.202 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18500
14:37:24.507 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17482&resourceIds=18499
14:37:24.825 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17482&resourceIds=18500
14:37:25.125 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17482
14:37:25.358 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17483&resourceIds=18499
14:37:25.683 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17483&resourceIds=18500
14:37:25.977 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17483
14:37:26.297 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:37:26.306 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:37:26.313 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-SIF-API-007
14:37:26.817 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/relocations/receive
14:37:27.661 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices
14:37:28.010 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247
14:37:28.352 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247/lines/290/candidates
14:37:28.906 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247/lines/290/matches
14:37:29.215 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247/lines/291/candidates
14:37:29.765 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247/lines/291/matches
14:37:30.271 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247/close
14:37:30.649 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247/reopen
14:37:30.981 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247
14:37:31.500 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247/positions
14:37:31.821 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247
14:37:32.310 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33398/documents
14:37:32.803 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247/history
14:37:33.144 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17482&resourceIds=18500
14:37:33.636 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17483&resourceIds=18499
14:37:34.024 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17483&size=100
14:37:34.466 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247
14:37:34.777 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247/cancel
14:37:35.105 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/247
14:37:35.565 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33398/documents
14:37:35.579 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
14:37:35.970 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33398?storageId=17482
14:37:36.200 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18499?source=ACCOUNTING
14:37:36.612 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18499?source=ACCOUNTING
14:37:36.930 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18500?source=ACCOUNTING
14:37:37.333 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18500?source=ACCOUNTING
14:37:37.628 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18499
14:37:37.875 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18500
14:37:38.153 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17482&resourceIds=18499
14:37:38.437 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17482&resourceIds=18500
14:37:38.692 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17482
14:37:38.935 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17483&resourceIds=18499
14:37:39.189 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17483&resourceIds=18500
14:37:39.430 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17483
14:37:39.701 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18499
14:37:39.909 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18499
14:37:39.911 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18499 successful (Status: 200)
14:37:40.190 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18500
14:37:40.413 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18500
14:37:40.415 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18500 successful (Status: 200)
14:37:40.708 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17483/inventory?size=1000&size=500&page=0
14:37:40.710 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:37:40.962 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17483
14:37:41.385 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17482/inventory?size=1000&size=500&page=0
14:37:41.387 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:37:41.681 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17482
14:37:42.079 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17481/inventory?size=1000&size=500&page=0
14:37:42.081 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:37:42.402 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17481
14:37:42.802 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17481
14:37:42.804 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17481 successful (Status: 200)
14:37:43.205 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17482
14:37:43.249 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17482 successful (Status: 200)
14:37:43.586 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17483
14:37:43.588 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17483 successful (Status: 200)
14:37:44.008 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=IPd4870fa179a5&size=100&status=ACTIVE
14:37:44.257 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17484/inventory?size=1000&size=500&page=0
14:37:44.258 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:37:44.511 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17484
14:37:44.746 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17484
14:37:44.748 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17484 successful (Status: 200)
14:37:44.756 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:37:44.756 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:37:44.759 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: SupplierInvoiceFlowApiTest
14:37:44.761 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: SupplierInvoiceFlowUiTest
14:37:44.761 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: SupplierInvoiceFlowUiTest
14:37:44.761 [main] INFO  com.erp.tests.ui.BaseUITest - Setting up UI test context for: SupplierInvoiceFlowUiTest
14:37:44.770 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext created for: SupplierInvoiceFlowUiTest
14:37:44.770 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:37:45.542 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:37:45.598 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:37:45.753 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-SIF-UI-001
14:37:46.189 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:37:46.202 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:37:46.474 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:37:46.483 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:37:46.759 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:37:46.772 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:37:47.002 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:37:47.022 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:37:47.304 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:37:47.377 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:37:47.663 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:37:48.058 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18501
14:37:48.361 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:37:48.755 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18502
14:37:48.985 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18501
14:37:49.376 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18502
14:37:49.585 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17486&resourceIds=18501
14:37:49.841 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17486&resourceIds=18502
14:37:50.088 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17486
14:37:50.516 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17487&resourceIds=18501
14:37:50.806 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17487&resourceIds=18502
14:37:51.035 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17487
14:37:51.456 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:37:51.472 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:37:52.217 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:37:56.220 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-001 — draft before saving
14:37:56.872 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/248
14:38:00.490 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-001 — reopened draft from registry
14:38:00.793 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17486&resourceIds=18502
14:38:01.051 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17487&resourceIds=18501
14:38:01.507 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-001 - final state
14:38:01.805 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17487&size=100
14:38:02.054 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/248
14:38:02.308 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/248
14:38:02.577 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/248
14:38:02.798 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18501?source=ACCOUNTING
14:38:02.994 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18501?source=ACCOUNTING
14:38:03.209 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18502?source=ACCOUNTING
14:38:03.417 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18502?source=ACCOUNTING
14:38:03.704 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18501
14:38:03.919 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18501
14:38:03.922 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18501 successful (Status: 200)
14:38:04.212 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18502
14:38:04.427 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18502
14:38:04.429 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18502 successful (Status: 200)
14:38:04.661 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17487/inventory?size=1000&size=500&page=0
14:38:04.663 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:38:04.939 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17487
14:38:05.167 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17486/inventory?size=1000&size=500&page=0
14:38:05.169 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:38:05.420 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17486
14:38:05.705 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17485/inventory?size=1000&size=500&page=0
14:38:05.706 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:38:06.109 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17485
14:38:06.349 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17485
14:38:06.351 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17485 successful (Status: 200)
14:38:06.761 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17486
14:38:06.763 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17486 successful (Status: 200)
14:38:06.971 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17487
14:38:06.973 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17487 successful (Status: 200)
14:38:07.366 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=IP47990ea40789&size=100&status=ACTIVE
14:38:07.776 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17488/inventory?size=1000&size=500&page=0
14:38:07.777 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:38:08.005 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17488
14:38:08.247 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17488
14:38:08.249 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17488 successful (Status: 200)
14:38:08.264 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:38:08.265 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:38:08.268 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:38:08.379 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-SIF-UI-020
14:38:08.800 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:38:08.823 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:38:09.120 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:38:09.149 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:38:09.435 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:38:09.455 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:38:09.660 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:38:09.680 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:38:09.925 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:38:09.972 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:38:10.229 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:38:10.448 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18505
14:38:10.709 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:38:10.923 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18506
14:38:11.154 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18505
14:38:11.380 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18506
14:38:11.636 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17491&resourceIds=18505
14:38:11.900 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17491&resourceIds=18506
14:38:12.123 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17491
14:38:12.348 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17492&resourceIds=18505
14:38:12.620 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17492&resourceIds=18506
14:38:12.900 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17492
14:38:13.243 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:38:13.268 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:38:13.879 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:38:15.459 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17492&size=100
14:38:18.482 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-020 — 1083x834 before footer
14:38:21.421 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-020 — 1083x834 footer
14:38:22.086 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-020 — 768x900 before footer
14:38:23.831 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-020 — 768x900 footer
14:38:24.602 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-020 — 1366x900 before footer
14:38:25.205 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-020 — 1366x900 footer
14:38:26.130 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=IP79d3cf7f56ae%20%D0%91%D0%BB%D0%BE%D0%BA%20%D0%BA%D0%B5%D1%80%D1%83%D0%B2%D0%B0%D0%BD%D0%BD%D1%8F%20%D0%BE%D0%B1%D0%BB%D0%B0%D0%B4%D0%BD%D0%B0%D0%BD%D0%BD%D1%8F%D0%BC%20%D0%B7%20%D0%B4%D0%BE%D0%B2%D0%B3%D0%BE%D1%8E%20%D0%BD%D0%B0%D0%B7%D0%B2%D0%BE%D1%8E%20%D1%82%D0%B0%20%D0%B4%D0%BE%D0%B4%D0%B0%D1%82%D0%BA%D0%BE%D0%B2%D0%B8%D0%BC%D0%B8%20%D1%85%D0%B0%D1%80%D0%B0%D0%BA%D1%82%D0%B5%D1%80%D0%B8%D1%81%D1%82%D0%B8%D0%BA%D0%B0%D0%BC%D0%B8%20%D0%B4%D0%BB%D1%8F%20%D0%BF%D0%B5%D1%80%D0%B5%D0%B2%D1%96%D1%80%D0%BA%D0%B8%20%D1%88%D0%B8%D1%80%D0%B8%D0%BD%D0%B8&size=100
14:38:26.511 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17492&size=100
14:38:26.879 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18505
14:38:27.307 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18506
14:38:27.653 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17491&resourceIds=18505
14:38:28.023 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17491&resourceIds=18506
14:38:28.487 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17491
14:38:28.844 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17492&resourceIds=18505
14:38:29.220 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17492&resourceIds=18506
14:38:29.602 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17492
14:38:30.016 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17491&resourceIds=18506
14:38:30.487 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17492&resourceIds=18505
14:38:32.910 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-020 - final state
14:38:33.299 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17492&size=100
14:38:33.781 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18505?source=ACCOUNTING
14:38:34.133 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18505?source=ACCOUNTING
14:38:34.503 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18506?source=ACCOUNTING
14:38:34.919 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18506?source=ACCOUNTING
14:38:35.360 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18505
14:38:35.775 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18505
14:38:35.778 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18505 successful (Status: 200)
14:38:36.199 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18506
14:38:36.721 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18506
14:38:36.724 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18506 successful (Status: 200)
14:38:37.087 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17492/inventory?size=1000&size=500&page=0
14:38:37.089 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:38:37.517 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17492
14:38:37.852 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17491/inventory?size=1000&size=500&page=0
14:38:37.854 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:38:38.283 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17491
14:38:38.685 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17490/inventory?size=1000&size=500&page=0
14:38:38.687 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:38:39.082 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17490
14:38:39.466 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17490
14:38:39.478 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17490 successful (Status: 200)
14:38:39.803 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17491
14:38:39.805 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17491 successful (Status: 200)
14:38:40.183 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17492
14:38:40.186 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17492 successful (Status: 200)
14:38:40.561 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=IP79d3cf7f56ae&size=100&status=ACTIVE
14:38:40.966 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17493/inventory?size=1000&size=500&page=0
14:38:40.968 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:38:41.346 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17493
14:38:41.715 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17493
14:38:41.717 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17493 successful (Status: 200)
14:38:41.728 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:38:41.728 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:38:41.731 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:38:41.838 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-SIF-UI-019
14:38:42.226 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:38:42.261 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:38:42.633 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:38:42.644 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:38:43.042 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:38:43.059 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:38:43.389 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:38:43.413 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:38:43.808 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:38:43.874 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:38:44.338 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:38:44.738 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18511
14:38:45.227 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:38:45.602 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18512
14:38:46.001 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18511
14:38:46.455 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18512
14:38:46.869 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17497&resourceIds=18511
14:38:47.286 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17497&resourceIds=18512
14:38:47.659 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17497
14:38:48.076 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17498&resourceIds=18511
14:38:48.528 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17498&resourceIds=18512
14:38:48.999 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17498
14:38:49.422 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:38:49.432 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:38:50.181 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:38:50.939 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/17498
14:38:51.497 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/relocations/receive
14:38:52.473 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices
14:38:52.978 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/249
14:38:53.459 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33415/documents
14:38:53.877 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17498&size=100
14:38:56.547 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 1083x834 before footer
14:38:57.968 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 1083x834 footer
14:38:58.199 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 768x900 before footer
14:38:58.371 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 768x900 footer
14:38:58.581 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 1366x900 before footer
14:38:58.771 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 1366x900 footer
14:38:59.317 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17498&size=100
14:38:59.778 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/249
14:39:00.186 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33415/documents
14:39:00.646 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17497&resourceIds=18511
14:39:01.103 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17497&resourceIds=18512
14:39:01.538 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17498&resourceIds=18511
14:39:02.036 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 - final state
14:39:02.467 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17498&size=100
14:39:02.931 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/249
14:39:03.573 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/249
14:39:03.990 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/249
14:39:04.466 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33415/documents
14:39:04.486 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
14:39:04.993 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33415?storageId=17497
14:39:05.411 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18511?source=ACCOUNTING
14:39:05.817 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18511?source=ACCOUNTING
14:39:06.227 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18512?source=ACCOUNTING
14:39:06.630 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18512?source=ACCOUNTING
14:39:07.026 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18511
14:39:07.556 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18512
14:39:07.992 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17497&resourceIds=18511
14:39:08.500 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17497&resourceIds=18512
14:39:08.967 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17497
14:39:09.431 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17498&resourceIds=18511
14:39:09.904 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17498&resourceIds=18512
14:39:10.309 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?size=50&receiverIds=17498
14:39:10.822 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18511
14:39:11.246 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18511
14:39:11.249 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18511 successful (Status: 200)
14:39:11.724 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18512
14:39:12.117 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18512
14:39:12.119 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18512 successful (Status: 200)
14:39:12.488 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17498/inventory?size=1000&size=500&page=0
14:39:12.490 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:39:12.903 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17498
14:39:13.283 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17497/inventory?size=1000&size=500&page=0
14:39:13.286 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:39:13.737 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17497
14:39:14.158 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17496/inventory?size=1000&size=500&page=0
14:39:14.161 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:39:14.576 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17496
14:39:14.905 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17496
14:39:14.908 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17496 successful (Status: 200)
14:39:15.339 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17497
14:39:15.342 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17497 successful (Status: 200)
14:39:15.776 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17498
14:39:15.779 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17498 successful (Status: 200)
14:39:16.242 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=IP04b79d9f7b8e&size=100&status=ACTIVE
14:39:16.689 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17501/inventory?size=1000&size=500&page=0
14:39:16.691 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:39:17.099 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17501
14:39:17.484 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17501
14:39:17.487 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17501 successful (Status: 200)
14:39:17.506 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:39:17.507 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:39:17.541 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext closed for: SupplierInvoiceFlowUiTest
14:39:17.541 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: SupplierInvoiceFlowUiTest
14:39:17.616 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
14:39:17.617 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
14:39:17.646 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
14:39:17.960 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
14:39:17.960 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 233.8 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  04:00 min
[INFO] Finished at: 2026-12-16T14:39:18+02:00
[INFO] ------------------------------------------------------------------------

```
