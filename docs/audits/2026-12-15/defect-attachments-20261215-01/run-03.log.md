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
[INFO] Copying 3 resources from src\main\resources to target\classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ erp-test ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 696 source files with javac [debug parameters target 21] to target\classes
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
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/BaseFixture.java: C:\Users\gigam\IdeaProjects\erp-auto-test\src\main\java\com\erp\fixtures\BaseFixture.java uses unchecked or unsafe operations.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/BaseFixture.java: Recompile with -Xlint:unchecked for details.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ erp-test ---
[INFO] Copying 308 resources from src\test\resources to target\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 515 source files with javac [debug parameters target 21] to target\test-classes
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
[INFO] Running com.erp.tests.ui.DefectAttachmentsUiTest
14:20:39.104 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
14:20:39.112 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
14:20:39.119 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
14:20:39.122 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:20:39.127 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:20:39.244 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:20:39.277 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:20:39.278 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:20:39.279 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:20:39.280 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:20:39.282 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:20:39.283 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
14:20:39.285 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
14:20:39.294 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:20:43.699 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
14:20:43.700 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-15T12:20:45.213036100Z main ERROR Log4j API could not find a logging provider.
14:20:45.930 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
14:20:46.045 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
14:20:46.265 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
14:20:46.318 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: DefectAttachmentsUiTest
14:20:46.319 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: DefectAttachmentsUiTest
14:20:46.321 [main] INFO  com.erp.tests.ui.BaseUITest - Setting up UI test context for: DefectAttachmentsUiTest
14:20:46.363 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext created for: DefectAttachmentsUiTest
14:20:47.416 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:20:47.417 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:20:47.418 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:20:47.418 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
14:20:52.051 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:20:52.221 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
14:20:52.221 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: <redacted>)
14:20:53.155 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:20:54.439 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:20:55.359 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:20:55.389 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:20:55.748 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:20:55.773 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:20:56.097 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:20:56.198 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:20:56.526 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:20:56.734 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:20:57.116 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:20:57.119 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource def-att-a1b4bdb0 successful (Status: 200)
14:20:57.411 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16709/inventory/state
14:20:57.413 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:20:58.328 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16709/inventory/state
14:20:58.331 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:20:58.673 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:20:58.999 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:20:59.001 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:20:59.514 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16709/inventory?size=500
14:20:59.518 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:20:59.931 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16709/inventory
14:20:59.939 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:21:00.259 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16709/inventory/state
14:21:00.261 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:21:00.565 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16710/inventory/state
14:21:00.567 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:21:00.876 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16710/inventory/state
14:21:00.878 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:21:01.193 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:21:01.494 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:21:01.496 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:21:01.808 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16710/inventory?size=500
14:21:01.810 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:21:02.177 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16710/inventory
14:21:02.180 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:21:02.497 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16710/inventory/state
14:21:02.499 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:21:02.524 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:21:02.788 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-05
14:21:03.397 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:21:03.445 [main] INFO  com.erp.pages.BasePage - Navigating to [Редагування запису браку 833]: https://dev.cukerochka.sbs/defects/update/833
14:21:06.005 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-05 — size overflow
14:21:07.777 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-05 - failure
14:21:07.809 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:21:07.810 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:21:08.116 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16709&size=500
14:21:08.552 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/833?storageId=16709
14:21:08.846 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16709&size=500
14:21:09.192 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16710/inventory?size=1000&size=500&page=0
14:21:09.195 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:21:09.501 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16710/inventory/state
14:21:09.503 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:21:09.814 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16710/inventory/state
14:21:09.816 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:21:10.128 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:21:10.449 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:21:10.452 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:21:10.810 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16710/inventory
14:21:10.812 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:21:11.119 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16710/inventory/state
14:21:11.121 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:21:11.128 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16710
14:21:11.432 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16710
14:21:11.748 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16710
14:21:11.750 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16710 successful (Status: 200)
14:21:12.046 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16709/inventory?size=1000&size=500&page=0
14:21:12.048 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:21:12.427 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16709/inventory/state
14:21:12.429 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:21:12.721 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16709/inventory/state
14:21:12.723 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:21:13.029 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:21:13.326 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:21:13.328 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:21:13.742 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16709/inventory
14:21:13.744 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:21:14.043 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16709/inventory/state
14:21:14.045 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:21:14.052 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16709
14:21:14.367 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16709
14:21:14.661 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16709
14:21:14.664 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16709 successful (Status: 200)
14:21:14.963 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16708/inventory?size=1000&size=500&page=0
14:21:14.965 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:21:15.346 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16709
14:21:15.348 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16709 successful (Status: 200)
14:21:15.662 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16710
14:21:15.674 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16710 successful (Status: 200)
14:21:15.985 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16708
14:21:16.277 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16708
14:21:16.279 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16708 successful (Status: 200)
14:21:16.624 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18127
14:21:16.923 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18127
14:21:16.925 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18127 successful (Status: 200)
14:21:16.939 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext closed for: DefectAttachmentsUiTest
14:21:16.939 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: DefectAttachmentsUiTest
14:21:16.999 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
14:21:17.005 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
14:21:17.029 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
14:21:17.127 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
14:21:17.127 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[ERROR] Tests run: 1, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 40.60 s <<< FAILURE! -- in com.erp.tests.ui.DefectAttachmentsUiTest
[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved -- Time elapsed: 5.052 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-a1b4bdb0-loc_1797337255008_T3
Виробництво
Проєктне виробництво
Видати/Отримати
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-a1b4bdb0-loc_1797337255008_T3
Max dfdsfdsfs
Редагування запису браку
РЕСУРС
ТИП БРАКУ
Склад
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ

Залишок на складі: 99 шт

ОПИС
Документи
within.pdf
overflow.pdf
Додати файли
або перетягніть
Разом: 51 МБ з 50 МБ
Перевищено загальний розмір на 1 МБ.
Скасувати
Зберегти зміни"
to contain:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
but could not find:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
 
at DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:100)
	at com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:109)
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
	at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeSingleClass(TestNGDirectoryTestSuite.java:102)
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:91)
	at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
	at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Failures: 
[ERROR]   DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved:109 
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-a1b4bdb0-loc_1797337255008_T3
Виробництво
Проєктне виробництво
Видати/Отримати
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-a1b4bdb0-loc_1797337255008_T3
Max dfdsfdsfs
Редагування запису браку
РЕСУРС
ТИП БРАКУ
Склад
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ

Залишок на складі: 99 шт

ОПИС
Документи
within.pdf
overflow.pdf
Додати файли
або перетягніть
Разом: 51 МБ з 50 МБ
Перевищено загальний розмір на 1 МБ.
Скасувати
Зберегти зміни"
to contain:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
but could not find:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
 
at DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:100)
[INFO] 
[ERROR] Tests run: 1, Failures: 1, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:47 min
[INFO] Finished at: 2026-12-15T14:21:17+02:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.2:test (default-test) on project erp-test: There are test failures.
[ERROR] 
[ERROR] See C:\Users\gigam\IdeaProjects\erp-auto-test\target\defect-attachments-run-03\surefire for the individual test results.
[ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
