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
14:28:41.868 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
14:28:41.876 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
14:28:41.883 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
14:28:41.886 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:28:41.891 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:28:41.987 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:28:42.010 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:28:42.011 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:28:42.011 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:28:42.012 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:28:42.013 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:28:42.014 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
14:28:42.015 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
14:28:42.022 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:28:46.307 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
14:28:46.308 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-15T12:28:47.821889700Z main ERROR Log4j API could not find a logging provider.
14:28:48.559 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
14:28:48.689 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
14:28:49.054 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
14:28:49.126 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: DefectAttachmentsUiTest
14:28:49.126 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: DefectAttachmentsUiTest
14:28:49.128 [main] INFO  com.erp.tests.ui.BaseUITest - Setting up UI test context for: DefectAttachmentsUiTest
14:28:49.179 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext created for: DefectAttachmentsUiTest
14:28:50.307 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:28:50.307 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:28:50.308 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:28:50.308 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
14:28:57.694 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:28:57.876 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
14:28:57.877 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: <redacted>)
14:28:58.729 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:28:59.839 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:29:00.644 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:29:00.666 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:29:01.015 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:29:01.040 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:29:01.351 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:29:01.486 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:29:01.810 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:29:02.016 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:29:02.379 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:29:02.382 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource def-att-f22afc83 successful (Status: 200)
14:29:02.695 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16712/inventory/state
14:29:02.697 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:03.534 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16712/inventory/state
14:29:03.537 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:03.859 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:29:04.156 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:29:04.158 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:29:04.693 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16712/inventory?size=500
14:29:04.695 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:29:05.108 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16712/inventory
14:29:05.116 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:29:05.433 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16712/inventory/state
14:29:05.435 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:05.737 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16713/inventory/state
14:29:05.740 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:06.031 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16713/inventory/state
14:29:06.034 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:06.332 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:29:06.654 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:29:06.657 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:29:06.894 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16713/inventory?size=500
14:29:06.896 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:29:07.257 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16713/inventory
14:29:07.270 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:29:07.592 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16713/inventory/state
14:29:07.594 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:07.624 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:29:07.893 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-13
14:29:07.894 [main] INFO  c.erp.utils.helpers.DatabaseHelper - DatabaseHelper initialized
14:29:08.825 [main] INFO  c.erp.utils.helpers.DatabaseHelper - ✅ Database connection established
14:29:09.062 [main] INFO  c.erp.utils.helpers.DatabaseHelper - Database connection closed
14:29:09.173 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-13 - failure
14:29:09.200 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:29:09.200 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:29:09.510 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16712&size=500
14:29:09.841 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16713/inventory?size=1000&size=500&page=0
14:29:09.843 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:29:10.163 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16713/inventory/state
14:29:10.165 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:10.464 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16713/inventory/state
14:29:10.466 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:10.777 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:29:11.098 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:29:11.104 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:29:11.458 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16713/inventory
14:29:11.462 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:29:11.772 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16713/inventory/state
14:29:11.775 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:11.782 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16713
14:29:12.098 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16713
14:29:12.416 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16713
14:29:12.420 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16713 successful (Status: 200)
14:29:12.736 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16712/inventory?size=1000&size=500&page=0
14:29:12.739 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:29:12.998 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16712/inventory/state
14:29:13.000 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:13.297 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16712/inventory/state
14:29:13.300 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:13.622 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:29:13.926 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:29:13.929 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:29:14.298 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16712/inventory
14:29:14.300 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:29:14.614 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16712/inventory/state
14:29:14.617 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:29:14.626 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16712
14:29:14.938 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16712
14:29:15.232 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16712
14:29:15.276 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16712 successful (Status: 200)
14:29:15.575 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16711/inventory?size=1000&size=500&page=0
14:29:15.577 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:29:15.892 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16712
14:29:15.894 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16712 successful (Status: 200)
14:29:16.207 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16713
14:29:16.209 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16713 successful (Status: 200)
14:29:16.536 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16711
14:29:16.830 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16711
14:29:16.832 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16711 successful (Status: 200)
14:29:17.176 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18128
14:29:17.484 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18128
14:29:17.486 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18128 successful (Status: 200)
14:29:17.496 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext closed for: DefectAttachmentsUiTest
14:29:17.496 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: DefectAttachmentsUiTest
14:29:17.552 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
14:29:17.558 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
14:29:17.577 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
14:29:17.679 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
14:29:17.679 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[ERROR] Tests run: 1, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 38.20 s <<< FAILURE! -- in com.erp.tests.ui.DefectAttachmentsUiTest
[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.migratedLegacyAttachmentIsVisibleAndDownloadable -- Time elapsed: 1.346 s <<< FAILURE!
java.lang.IllegalStateException: Read-only legacy attachment discovery failed
	at com.erp.fixtures.DefectAttachmentFixture.discoverLegacyAttachment(DefectAttachmentFixture.java:168)
	at com.erp.tests.ui.DefectAttachmentsUiTest.migratedLegacyAttachmentIsVisibleAndDownloadable(DefectAttachmentsUiTest.java:223)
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
Caused by: org.postgresql.util.PSQLException: ERROR: column s.active does not exist
  Hint: Perhaps you meant to reference the column "s.is_active".
  Position: 320
	at org.postgresql.core.v3.QueryExecutorImpl.receiveErrorResponse(QueryExecutorImpl.java:2733)
	at org.postgresql.core.v3.QueryExecutorImpl.processResults(QueryExecutorImpl.java:2420)
	at org.postgresql.core.v3.QueryExecutorImpl.execute(QueryExecutorImpl.java:372)
	at org.postgresql.jdbc.PgStatement.executeInternal(PgStatement.java:517)
	at org.postgresql.jdbc.PgStatement.execute(PgStatement.java:434)
	at org.postgresql.jdbc.PgStatement.executeWithFlags(PgStatement.java:356)
	at org.postgresql.jdbc.PgStatement.executeCachedSql(PgStatement.java:341)
	at org.postgresql.jdbc.PgStatement.executeWithFlags(PgStatement.java:317)
	at org.postgresql.jdbc.PgStatement.executeQuery(PgStatement.java:266)
	at com.erp.fixtures.DefectAttachmentFixture.discoverLegacyAttachment(DefectAttachmentFixture.java:142)
	... 32 more

[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Failures: 
[ERROR]   DefectAttachmentsUiTest.migratedLegacyAttachmentIsVisibleAndDownloadable:223 » IllegalState Read-only legacy attachment discovery failed
[INFO] 
[ERROR] Tests run: 1, Failures: 1, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:46 min
[INFO] Finished at: 2026-12-15T14:29:18+02:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.2:test (default-test) on project erp-test: There are test failures.
[ERROR] 
[ERROR] See C:\Users\gigam\IdeaProjects\erp-auto-test\target\defect-attachments-run-04\surefire for the individual test results.
[ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
