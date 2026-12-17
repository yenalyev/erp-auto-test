# Console evidence — dev-r3-console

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
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 701 source files with javac [debug parameters target 21] to target\invoice-horizontal-scroll-dev-r1\classes
[WARNING] location of system modules is not set in conjunction with -source 21
  not setting the location of system modules may lead to class files that cannot run on JDK 21
    --release 21 is recommended instead of -source 21 -target 21 because it sets the location of system modules automatically
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/models/response/DailyPlanExecutionResponse.java:[22,58] @Builder will ignore the initializing expression entirely. If you want the initializing expression to serve as default, add @Builder.Default. If it is not supposed to be settable during building, make the field final.
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/models/response/PlanResourceSummaryResponse.java:[11,1] Generating equals/hashCode implementation but without a call to superclass, even though this class does not extend java.lang.Object. If this is intentional, add '@EqualsAndHashCode(callSuper=false)' to your type.
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/pages/ProductionPage.java:[185,20] deprecated item is not annotated with @Deprecated
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/pages/ProductionPage.java:[190,20] deprecated item is not annotated with @Deprecated
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/validators/SchemaRegistry.java:[39,8] deprecated item is not annotated with @Deprecated
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/utils/auth/PlaywrightSessionProvider.java: Some input files use or override a deprecated API.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/utils/auth/PlaywrightSessionProvider.java: Recompile with -Xlint:deprecation for details.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/BaseFixture.java: Some input files use unchecked or unsafe operations.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/BaseFixture.java: Recompile with -Xlint:unchecked for details.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ erp-test ---
[INFO] Copying 311 resources from src\test\resources to target\invoice-horizontal-scroll-dev-r1\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 520 source files with javac [debug parameters target 21] to target\invoice-horizontal-scroll-dev-r1\test-classes
[WARNING] location of system modules is not set in conjunction with -source 21
  not setting the location of system modules may lead to class files that cannot run on JDK 21
    --release 21 is recommended instead of -source 21 -target 21 because it sets the location of system modules automatically
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/framework/ProductionRunContractTest.java: Some input files use or override a deprecated API.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/framework/ProductionRunContractTest.java: Recompile with -Xlint:deprecation for details.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsExcelExportApiTest.java: Some input files use unchecked or unsafe operations.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsExcelExportApiTest.java: Recompile with -Xlint:unchecked for details.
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
14:41:02.272 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:41:02.290 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:41:02.447 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:41:02.473 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:41:02.474 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:41:02.476 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:41:02.477 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:41:02.480 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:41:02.481 [main] INFO  com.erp.listeners.TcmReportListener - TCM reporting is disabled
14:41:02.536 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
14:41:02.537 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
14:41:02.538 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
14:41:02.538 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
14:41:02.539 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
14:41:02.548 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:41:07.224 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
14:41:07.225 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-16T12:41:08.520528400Z main ERROR Log4j API could not find a logging provider.
14:41:09.277 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
14:41:09.398 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
14:41:09.580 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
14:41:09.650 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: SupplierInvoiceFlowUiTest
14:41:09.650 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: SupplierInvoiceFlowUiTest
14:41:09.652 [main] INFO  com.erp.tests.ui.BaseUITest - Setting up UI test context for: SupplierInvoiceFlowUiTest
14:41:09.708 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext created for: SupplierInvoiceFlowUiTest
14:41:09.711 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:41:09.712 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:41:09.712 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:41:09.712 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
14:41:15.314 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:41:15.469 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
14:41:15.471 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: [redacted])
14:41:15.569 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:41:16.041 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-SIF-UI-020
14:41:18.244 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:41:19.611 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:41:20.749 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:41:20.777 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:41:21.166 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:41:21.203 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:41:21.603 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:41:21.730 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:41:22.078 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:41:22.412 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:41:22.833 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:41:23.512 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18518
14:41:23.871 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:41:24.116 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18519
14:41:24.439 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18518
14:41:24.790 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18519
14:41:25.126 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17517&resourceIds=18518
14:41:25.533 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17517&resourceIds=18519
14:41:25.881 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17517&size=50
14:41:26.219 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17518&resourceIds=18518
14:41:26.538 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17518&resourceIds=18519
14:41:26.910 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17518&size=50
14:41:27.275 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:41:27.298 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:41:28.137 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:41:31.078 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17518&size=100
14:42:01.880 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-020 - failure
14:42:02.201 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17518&size=100
14:42:02.204 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ ADMIN returned 401 — re-login and retry once
14:42:02.205 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:42:02.206 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:42:02.206 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:42:02.206 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
14:42:05.520 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:42:05.564 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
14:42:05.564 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: [redacted])
14:42:06.248 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17518&size=100
14:42:06.782 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18518?source=ACCOUNTING
14:42:07.012 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18518?source=ACCOUNTING
14:42:07.249 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18519?source=ACCOUNTING
14:42:07.548 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18519?source=ACCOUNTING
14:42:08.073 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18518
14:42:08.380 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18518
14:42:08.385 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18518 successful (Status: 200)
14:42:08.884 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18519
14:42:09.189 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18519
14:42:09.191 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18519 successful (Status: 200)
14:42:09.674 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17518/inventory?size=1000&size=500&page=0
14:42:09.677 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:42:16.792 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17518
14:42:17.054 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17517/inventory?size=1000&size=500&page=0
14:42:17.057 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:42:17.455 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17517
14:42:17.742 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17516/inventory?size=1000&size=500&page=0
14:42:17.744 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:42:18.119 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17516
14:42:18.929 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17516
14:42:19.887 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17516
14:42:20.297 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17516
14:42:20.299 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17516 successful (Status: 200)
14:42:20.695 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17517
14:42:20.697 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17517 successful (Status: 200)
14:42:21.257 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17518
14:42:21.262 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17518 successful (Status: 200)
14:42:21.674 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=IP32d0678925e1&size=100&status=ACTIVE
14:42:22.075 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17519/inventory?size=1000&size=500&page=0
14:42:22.078 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:42:22.596 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17519
14:42:22.969 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17519
14:42:22.973 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17519 successful (Status: 200)
14:42:23.019 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:42:23.020 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:42:23.037 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:42:23.338 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-SIF-UI-019
14:42:23.777 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:42:23.797 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:42:24.200 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:42:24.219 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:42:24.620 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:42:24.650 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:42:25.027 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:42:25.119 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:42:25.525 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:42:25.698 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:42:26.085 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:42:26.473 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18521
14:42:26.901 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:42:27.310 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18522
14:42:27.688 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18521
14:42:28.117 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18522
14:42:28.550 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17524&resourceIds=18521
14:42:28.975 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17524&resourceIds=18522
14:42:29.376 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17524&size=50
14:42:29.833 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17525&resourceIds=18521
14:42:30.307 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17525&resourceIds=18522
14:42:30.728 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17525&size=50
14:42:31.128 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:42:31.149 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:42:31.912 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:42:32.443 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:42:32.844 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18523
14:42:33.495 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/17525
14:42:34.395 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/relocations/receive
14:42:35.808 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/supplier-invoices
14:42:36.300 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/250
14:42:36.786 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33437/documents
14:42:37.218 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17525&size=100
14:42:42.540 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 1083x834 before footer
14:42:46.460 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 1083x834 footer
14:42:46.754 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 768x900 before footer
14:42:46.927 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 768x900 footer
14:42:47.144 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 1366x900 before footer
14:42:47.358 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 — 1366x900 footer
14:42:47.871 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17525&size=100
14:42:48.305 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/250
14:42:48.691 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33437/documents
14:42:49.120 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17524&resourceIds=18523
14:42:49.902 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17524&resourceIds=18522
14:42:50.535 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17525&resourceIds=18523
14:42:52.104 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-SIF-UI-019 - final state
14:42:52.564 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices?supplierIds=17525&size=100
14:42:52.975 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/250
14:42:53.499 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/250
14:42:54.312 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/supplier-invoices/250
14:42:54.775 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations/33437/documents
14:42:54.801 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
14:42:55.492 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33437?storageId=17524
14:42:55.894 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18521?source=ACCOUNTING
14:42:56.293 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18521?source=ACCOUNTING
14:42:56.686 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18522?source=ACCOUNTING
14:42:57.077 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18522?source=ACCOUNTING
14:42:57.465 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18523?source=ACCOUNTING
14:42:57.856 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations/18523?source=ACCOUNTING
14:42:58.251 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18521
14:42:58.681 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18522
14:42:59.099 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18523
14:42:59.588 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17524&resourceIds=18521
14:42:59.990 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17524&resourceIds=18522
14:43:00.380 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17524&resourceIds=18523
14:43:00.753 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17524&size=50
14:43:01.139 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17525&resourceIds=18521
14:43:01.560 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17525&resourceIds=18522
14:43:01.986 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=17525&resourceIds=18523
14:43:02.391 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17525&size=50
14:43:02.818 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18521
14:43:03.187 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18521
14:43:03.189 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18521 successful (Status: 200)
14:43:03.618 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18522
14:43:03.869 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18522
14:43:03.871 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18522 successful (Status: 200)
14:43:04.121 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18523
14:43:04.370 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18523
14:43:04.372 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18523 successful (Status: 200)
14:43:04.639 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17525/inventory?size=1000&size=500&page=0
14:43:04.641 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:43:04.882 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17525
14:43:05.136 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17524/inventory?size=1000&size=500&page=0
14:43:05.138 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:43:05.386 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17524
14:43:05.600 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17523/inventory?size=1000&size=500&page=0
14:43:05.602 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:43:05.856 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17523
14:43:06.105 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17523
14:43:06.108 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17523 successful (Status: 200)
14:43:06.377 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17524
14:43:06.429 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17524 successful (Status: 200)
14:43:06.673 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17525
14:43:06.675 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17525 successful (Status: 200)
14:43:14.380 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?modelName=IP47531fecd040&size=100&status=ACTIVE
14:43:14.611 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17526/inventory?size=1000&size=500&page=0
14:43:14.613 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:43:14.977 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17526
14:43:15.208 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17526
14:43:15.211 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17526 successful (Status: 200)
14:43:15.230 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:43:15.231 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:43:15.259 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext closed for: SupplierInvoiceFlowUiTest
14:43:15.259 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: SupplierInvoiceFlowUiTest
14:43:15.324 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
14:43:15.325 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
14:43:15.349 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
14:43:15.610 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
14:43:15.610 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[ERROR] Tests run: 2, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 137.3 s <<< FAILURE! -- in TestSuite
[ERROR] com.erp.tests.ui.SupplierInvoiceFlowUiTest.longNamesAndMultiplePositionsFitInvoiceDialog -- Time elapsed: 45.97 s <<< FAILURE!
com.microsoft.playwright.TimeoutError: 
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"supplier-invoice-form-supplier\"]")
-     - locator resolved to <input value="" type="text" role="combobox" autocorrect="off" data-list-empty="" autocomplete="off" spellcheck="false" id="base-ui-_r_1t_" autocapitalize="none" aria-expanded="false" aria-haspopup="listbox" aria-autocomplete="list" data-slot="input-group-control" placeholder="Пошук постачальника..." data-testid="supplier-invoice-form-supplier" class="w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 ari…/>
-   - attempting click action
-     - waiting for element to be visible, enabled and stable
-     - element is visible, enabled and stable
-     - scrolling into view if needed

	at com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)
	at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)
	at com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)
	at com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)
	at com.microsoft.playwright.impl.FrameImpl.clickImpl(FrameImpl.java:252)
	at com.microsoft.playwright.impl.FrameImpl.lambda$click$8(FrameImpl.java:243)
	at com.microsoft.playwright.impl.LoggingSupport.lambda$withLogging$0(LoggingSupport.java:36)
	at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)
	at com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)
	at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:35)
	at com.microsoft.playwright.impl.FrameImpl.click(FrameImpl.java:243)
	at com.microsoft.playwright.impl.LocatorImpl.click(LocatorImpl.java:175)
	at com.microsoft.playwright.Locator.click(Locator.java:2493)
	at com.erp.pages.SupplierInvoiceFlowPage.chooseSupplier(SupplierInvoiceFlowPage.java:56)
	at com.erp.tests.ui.SupplierInvoiceFlowUiTest.startUnknownDraft(SupplierInvoiceFlowUiTest.java:380)
	at com.erp.tests.ui.SupplierInvoiceFlowUiTest.longNamesAndMultiplePositionsFitInvoiceDialog(SupplierInvoiceFlowUiTest.java:73)
	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
	at java.base/java.lang.reflect.Method.invoke(Method.java:565)
	at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
	at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
	at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
	at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
	at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
	at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
	at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
	at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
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
Caused by: com.microsoft.playwright.TimeoutError: Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"supplier-invoice-form-supplier\"]")
-     - locator resolved to <input value="" type="text" role="combobox" autocorrect="off" data-list-empty="" autocomplete="off" spellcheck="false" id="base-ui-_r_1t_" autocapitalize="none" aria-expanded="false" aria-haspopup="listbox" aria-autocomplete="list" data-slot="input-group-control" placeholder="Пошук постачальника..." data-testid="supplier-invoice-form-supplier" class="w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 ari…/>
-   - attempting click action
-     - waiting for element to be visible, enabled and stable
-     - element is visible, enabled and stable
-     - scrolling into view if needed

	at com.microsoft.playwright.impl.Connection.dispatch(Connection.java:254)
	at com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)
	at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)
	... 44 more

[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Failures: 
[ERROR]   SupplierInvoiceFlowUiTest.longNamesAndMultiplePositionsFitInvoiceDialog:73->startUnknownDraft:380 » Timeout Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"supplier-invoice-form-supplier\"]")
-     - locator resolved to <input value="" type="text" role="combobox" autocorrect="off" data-list-empty="" autocomplete="off" spellcheck="false" id="base-ui-_r_1t_" autocapitalize="none" aria-expanded="false" aria-haspopup="listbox" aria-autocomplete="list" data-slot="input-group-control" placeholder="Пошук постачальника..." data-testid="supplier-invoice-form-supplier" class="w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 ari…/>
-   - attempting click action
-     - waiting for element to be visible, enabled and stable
-     - element is visible, enabled and stable
-     - scrolling into view if needed

[INFO] 
[ERROR] Tests run: 2, Failures: 1, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  03:54 min
[INFO] Finished at: 2026-12-16T14:43:16+02:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.2:test (default-test) on project erp-test: There are test failures.
[ERROR] 
[ERROR] See C:\Users\gigam\IdeaProjects\erp-auto-test\target\invoice-horizontal-scroll-dev-r3\surefire-reports for the individual test results.
[ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException

```
