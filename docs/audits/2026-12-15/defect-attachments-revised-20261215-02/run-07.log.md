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
[INFO] Running TestSuite
14:59:46.862 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
14:59:46.870 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
14:59:46.876 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
14:59:46.880 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:59:46.885 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:59:46.985 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:59:47.018 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:59:47.019 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:59:47.020 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:59:47.021 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:59:47.022 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:59:47.023 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
14:59:47.024 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
14:59:47.035 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:59:52.539 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
14:59:52.540 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-15T12:59:54.382818500Z main ERROR Log4j API could not find a logging provider.
14:59:55.146 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
14:59:55.275 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
14:59:55.493 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
14:59:55.562 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: DefectAttachmentsApiTest
14:59:55.562 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: DefectAttachmentsApiTest
14:59:56.897 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:59:56.898 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:59:56.899 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:59:56.899 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
15:00:04.526 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
15:00:04.666 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
15:00:04.667 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: <redacted>)
15:00:05.603 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
15:00:06.983 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
15:00:07.894 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
15:00:07.917 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
15:00:08.264 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
15:00:08.279 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
15:00:08.597 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
15:00:08.728 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
15:00:09.031 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
15:00:09.235 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
15:00:09.620 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
15:00:09.623 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource def-att-63444165 successful (Status: 200)
15:00:09.920 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory/state
15:00:09.927 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:00:10.895 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory/state
15:00:10.911 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:00:11.249 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:00:11.578 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:00:11.580 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
15:00:12.103 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory?size=500
15:00:12.103 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:00:12.572 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory
15:00:12.577 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
15:00:12.925 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory/state
15:00:12.927 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:00:13.236 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory/state
15:00:13.240 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:00:13.551 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory/state
15:00:13.554 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:00:13.891 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:00:14.276 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:00:14.280 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
15:00:14.611 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=500
15:00:14.613 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:00:15.021 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory
15:00:15.026 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
15:00:15.342 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory/state
15:00:15.350 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:00:15.381 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:00:15.575 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-08
15:01:15.768 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
15:01:16.131 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory?size=500
15:01:16.456 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=500
15:01:19.882 [pool-3-thread-1] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/834
15:01:20.145 [pool-3-thread-2] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/834
15:01:20.497 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/834?storageId=16722
15:01:20.855 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/834/attachments/834-c3b9c7d3-2653-4436-a2a3-e6cc37b4cc67.pdf
15:01:22.837 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/834/attachments/834-b41d92e7-07bc-4c76-939f-b11a15a4bd07.pdf
15:01:23.272 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/834/attachments/834-387f135e-d62f-44b7-a2af-de4dca5c4cfa.pdf
15:01:25.627 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory?size=500
15:01:25.955 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=500
15:01:26.122 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:01:26.123 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:01:26.128 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:01:26.134 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-05
15:01:26.516 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
15:01:26.873 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory?size=500
15:01:27.195 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=500
15:01:27.604 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/835
15:01:27.908 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/835?storageId=16722
15:01:28.209 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/835/attachments/835-de562fe2-dd5a-4974-810a-f5f6e7a9d305.pdf
15:01:28.493 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/835/attachments/835-273c3e3d-9f44-4e85-80bb-247af6c18a91.pdf
15:01:28.782 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/835/attachments/835-cfe6328b-82db-4c08-b7ab-ac1e81c1a76c.pdf
15:01:29.084 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/835/attachments/835-82ac2d47-c309-4735-9edd-af96d9bcda63.pdf
15:01:29.362 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/835/attachments/835-c10a95cb-5df5-4e58-a82f-e429faf98230.pdf
15:01:29.668 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/835/attachments/835-8b48cd3e-1a1d-462d-8f8e-a56eb3cd896a.pdf
15:01:29.967 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory?size=500
15:01:30.311 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=500
15:01:30.319 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:01:30.319 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:01:30.322 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:01:30.327 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-06
15:02:02.230 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
15:02:02.592 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/836?storageId=16722
15:02:02.899 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory?size=500
15:02:24.920 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/836
15:02:25.368 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/836?storageId=16722
15:02:25.727 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory?size=500
15:02:25.743 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:02:25.743 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:02:25.743 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:02:25.754 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-02
15:02:26.081 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=500
15:02:26.457 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
15:02:26.801 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/837?storageId=16722
15:02:27.092 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/837/attachments/837-1c6509d9-f5df-4399-8a13-48c8aef4b476.pdf
15:02:27.383 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/837/attachments/837-dadb2fca-d21b-459a-bd4d-c12237287245.pdf
15:02:27.664 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/837/attachments/837-4a9fc88b-f019-48fa-8e7e-67275d9ff85a.pdf
15:02:27.957 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/837/attachments/837-ab1a5d93-ba97-4bb0-a5b7-6230eca2f641.pdf
15:02:28.234 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/837/attachments/837-240fb7be-df20-4acc-8b95-933c82b90814.pdf
15:02:28.522 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/837/attachments/837-5b763643-f402-465c-b2b0-e913acd6bc7c.pdf
15:02:28.819 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=500
15:02:28.823 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:02:28.823 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:02:28.823 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:02:28.823 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-12
15:02:29.187 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16722&size=500
15:02:29.493 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory?size=500
15:02:29.809 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=500
15:02:30.323 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
15:02:30.702 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16722&size=500
15:02:31.244 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory?size=500
15:02:31.551 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=500
15:02:31.561 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:02:31.561 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:02:31.564 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:02:31.569 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-04
15:02:31.868 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=500
15:02:33.270 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
15:02:33.591 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/839?storageId=16722
15:02:33.891 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/839/attachments/839-82605066-e3e6-49d7-822c-28ff4818403b.xlsx
15:02:34.190 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=500
15:02:34.197 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:02:34.197 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:02:34.503 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16722&size=500
15:02:34.844 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/838?storageId=16722
15:02:35.148 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16722&size=500
15:02:35.506 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/839?storageId=16722
15:02:35.853 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16722&size=500
15:02:36.192 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/837?storageId=16722
15:02:36.506 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16722&size=500
15:02:36.864 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/836?storageId=16722
15:02:37.213 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16722&size=500
15:02:37.550 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/835?storageId=16722
15:02:37.850 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16722&size=500
15:02:38.203 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/834?storageId=16722
15:02:38.495 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16722&size=500
15:02:38.814 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory?size=1000&size=500&page=0
15:02:38.816 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:02:39.123 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory/state
15:02:39.123 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:39.420 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory/state
15:02:39.420 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:39.734 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:02:40.103 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:02:40.106 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
15:02:40.577 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory
15:02:40.580 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
15:02:40.885 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723/inventory/state
15:02:40.887 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:40.896 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16723
15:02:41.335 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16723
15:02:41.637 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723
15:02:41.639 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16723 successful (Status: 200)
15:02:42.078 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory?size=1000&size=500&page=0
15:02:42.079 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:02:42.393 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory/state
15:02:42.395 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:42.814 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory/state
15:02:42.817 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:43.137 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:02:43.574 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:02:43.576 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
15:02:43.944 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory
15:02:43.947 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
15:02:44.380 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722/inventory/state
15:02:44.383 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:44.398 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16722
15:02:44.719 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16722
15:02:45.147 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722
15:02:45.150 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16722 successful (Status: 200)
15:02:45.451 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16721/inventory?size=1000&size=500&page=0
15:02:45.453 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:02:45.885 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16722
15:02:45.929 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16722 successful (Status: 200)
15:02:46.227 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16723
15:02:46.229 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16723 successful (Status: 200)
15:02:46.686 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16721
15:02:46.973 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16721
15:02:46.977 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16721 successful (Status: 200)
15:02:47.444 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18131
15:02:47.735 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18131
15:02:47.738 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18131 successful (Status: 200)
15:02:47.748 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: DefectAttachmentsApiTest
15:02:47.750 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: DefectAttachmentsUiTest
15:02:47.750 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: DefectAttachmentsUiTest
15:02:47.750 [main] INFO  com.erp.tests.ui.BaseUITest - Setting up UI test context for: DefectAttachmentsUiTest
15:02:47.757 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext created for: DefectAttachmentsUiTest
15:02:47.759 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
15:02:48.576 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
15:02:48.927 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
15:02:48.950 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
15:02:49.397 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
15:02:49.424 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
15:02:49.746 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
15:02:49.766 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
15:02:50.185 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
15:02:50.298 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
15:02:50.636 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
15:02:50.770 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
15:02:51.236 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
15:02:51.239 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource def-att-d4a6e40f successful (Status: 200)
15:02:51.537 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory/state
15:02:51.540 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:51.974 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory/state
15:02:51.976 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:52.276 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:02:52.708 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:02:52.716 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
15:02:53.036 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory?size=500
15:02:53.038 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:02:53.529 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory
15:02:53.532 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
15:02:53.839 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory/state
15:02:53.841 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:54.266 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory/state
15:02:54.269 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:54.569 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory/state
15:02:54.571 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:55.027 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:02:55.343 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:02:55.346 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
15:02:55.761 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory?size=500
15:02:55.778 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:02:56.151 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory
15:02:56.151 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
15:02:56.574 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory/state
15:02:56.574 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:02:56.574 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:02:56.712 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-10
15:02:56.716 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
15:02:58.793 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-10 — long attachment badge
15:02:59.101 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-10 - final state
15:02:59.106 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:02:59.106 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:02:59.106 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:02:59.207 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-06
15:02:59.207 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
15:03:01.977 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-06 — ready to save four allowed formats
15:03:02.693 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/840?storageId=16725
15:03:02.998 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/840/attachments/840-40f99d4e-c74a-4a6a-b887-c0fd87cb9ecd.pdf
15:03:03.412 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/840/attachments/840-8867bacd-535b-429e-bd76-27ae9ddc591f.png
15:03:03.696 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/840/attachments/840-1a6aa345-ccab-4735-b47b-a6452f723f77.jpg
15:03:04.101 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/840/attachments/840-d065942f-319f-4435-8eca-5a922dda15c7.xlsx
15:03:04.191 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-06 - final state
15:03:04.191 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:03:04.191 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:03:04.191 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:03:04.299 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-03
15:03:04.301 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
15:03:05.752 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-03 — sixth file dropped
15:03:05.991 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-03 - failure
15:03:06.004 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:03:06.004 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:03:06.007 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:03:06.105 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-12
15:03:06.454 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
15:03:06.499 [main] INFO  com.erp.pages.BasePage - Navigating to [Редагування запису браку 841]: https://dev.cukerochka.sbs/defects/update/841
15:03:08.377 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-12 — five stored files do not block adding
15:03:08.816 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory?size=500
15:03:09.172 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory?size=500
15:03:10.304 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/841?storageId=16725
15:03:10.630 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/841/attachments/841-4fdb73a0-5321-4d49-a664-2ece591bbc5f.pdf
15:03:11.041 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/841/attachments/841-b5db83f3-6c17-418e-93f8-b72bf02ee691.pdf
15:03:11.330 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/841/attachments/841-2fffb1c6-3bae-4cb9-91ea-715460c04ca9.pdf
15:03:11.738 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/841/attachments/841-bc9dcfc6-d647-40ce-8d34-8f179d9a40a1.pdf
15:03:12.014 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/841/attachments/841-ee319817-87dd-4d73-8517-784b8a3607fb.pdf
15:03:12.429 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/841/attachments/841-f8f43937-dabe-4b4a-b66e-c86bfb32cd81.pdf
15:03:12.743 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory?size=500
15:03:13.170 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory?size=500
15:03:13.270 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-12 - final state
15:03:13.275 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:03:13.275 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:03:13.275 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:03:13.373 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-01
15:03:13.374 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
15:03:14.779 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-01 — empty block
15:03:15.077 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-01 - failure
15:03:15.087 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:03:15.087 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:03:15.091 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:03:15.185 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-02
15:03:15.186 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
15:03:16.797 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-02 — six selected across two choices
15:03:17.339 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-02 - failure
15:03:17.352 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:03:17.353 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:03:17.356 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:03:17.445 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-05
15:03:17.785 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
15:03:17.806 [main] INFO  com.erp.pages.BasePage - Navigating to [Редагування запису браку 842]: https://dev.cukerochka.sbs/defects/update/842
15:03:19.760 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-05 — size overflow
15:03:19.957 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-05 - failure
15:03:19.970 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:03:19.970 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:03:19.975 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
15:03:20.117 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-04
15:03:20.119 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
15:03:21.721 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-04 — unsupported formats
15:03:21.860 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-04 - final state
15:03:21.869 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
15:03:21.870 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
15:03:22.344 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16725&size=500
15:03:22.690 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/840?storageId=16725
15:03:23.104 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16725&size=500
15:03:23.427 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/842?storageId=16725
15:03:23.903 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16725&size=500
15:03:24.222 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/841?storageId=16725
15:03:24.620 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16725&size=500
15:03:24.964 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory?size=1000&size=500&page=0
15:03:24.965 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:03:25.390 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory/state
15:03:25.392 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:03:25.751 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory/state
15:03:25.752 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:03:26.172 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:03:26.490 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:03:26.492 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
15:03:26.841 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory
15:03:26.841 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
15:03:27.135 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726/inventory/state
15:03:27.137 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:03:27.137 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16726
15:03:27.456 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16726
15:03:27.743 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726
15:03:27.788 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16726 successful (Status: 200)
15:03:28.098 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory?size=1000&size=500&page=0
15:03:28.100 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:03:28.405 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory/state
15:03:28.405 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:03:28.695 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory/state
15:03:28.698 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:03:29.000 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:03:29.311 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
15:03:29.313 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
15:03:29.668 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory
15:03:29.670 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
15:03:29.976 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725/inventory/state
15:03:29.978 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
15:03:29.984 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16725
15:03:30.303 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16725
15:03:30.599 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725
15:03:30.599 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16725 successful (Status: 200)
15:03:30.901 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16724/inventory?size=1000&size=500&page=0
15:03:30.903 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:03:31.212 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16725
15:03:31.215 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16725 successful (Status: 200)
15:03:31.517 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16726
15:03:31.520 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16726 successful (Status: 200)
15:03:31.843 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16724
15:03:32.134 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16724
15:03:32.138 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16724 successful (Status: 200)
15:03:32.473 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18132
15:03:32.762 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18132
15:03:32.764 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18132 successful (Status: 200)
15:03:32.771 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext closed for: DefectAttachmentsUiTest
15:03:32.771 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: DefectAttachmentsUiTest
15:03:32.849 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
15:03:32.849 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
15:03:32.928 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
15:03:33.025 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
15:03:33.025 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[ERROR] Tests run: 14, Failures: 7, Errors: 0, Skipped: 0, Time elapsed: 228.7 s <<< FAILURE! -- in TestSuite
[ERROR] com.erp.tests.functional.defect.DefectAttachmentsApiTest.concurrentAppendCannotExceedFiftyMiB -- Time elapsed: 70.61 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (1 failure)
-- failure 1 --
[Stored + concurrently added file bytes <= 50 MiB] 
Expecting actual:
  54525952L
to be less than or equal to:
  52428800L 
at DefectAttachmentsApiTest.lambda$concurrentAppendCannotExceedFiftyMiB$1(DefectAttachmentsApiTest.java:143)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.concurrentAppendCannotExceedFiftyMiB(DefectAttachmentsApiTest.java:142)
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
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
	at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
	at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[ERROR] com.erp.tests.functional.defect.DefectAttachmentsApiTest.editIncludesExistingBytes -- Time elapsed: 55.41 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (3 failures)
-- failure 1 --
[{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"},{"url":"/defects/836/attachments/836-25b28a8f-41b4-4cdc-8abd-cd60948d0511.pdf","name":"new.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:226)
-- failure 2 --
expected: "{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"}]}"
 but was: "{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"},{"url":"/defects/836/attachments/836-25b28a8f-41b4-4cdc-8abd-cd60948d0511.pdf","name":"new.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:227)
-- failure 3 --
expected: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":97.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":10}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":97.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":12}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:228)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectUpdate$0(DefectAttachmentsApiTest.java:225)
	at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
	at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
	at io.qameta.allure.Allure.step(Allure.java:181)
	at io.qameta.allure.Allure.step(Allure.java:125)
	at io.qameta.allure.Allure.step(Allure.java:112)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectUpdate(DefectAttachmentsApiTest.java:221)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.editIncludesExistingBytes(DefectAttachmentsApiTest.java:97)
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
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
	at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
	at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[ERROR] com.erp.tests.functional.defect.DefectAttachmentsApiTest.unsupportedTextIsRejectedAtomically -- Time elapsed: 2.738 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (2 failures)
-- failure 1 --
expected: [837L, 836L, 835L, 834L]
 but was: [838L, 837L, 836L, 835L, 834L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:213)
-- failure 2 --
expected: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":13}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":14}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:214)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectCreate$0(DefectAttachmentsApiTest.java:211)
	at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
	at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
	at io.qameta.allure.Allure.step(Allure.java:181)
	at io.qameta.allure.Allure.step(Allure.java:125)
	at io.qameta.allure.Allure.step(Allure.java:112)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectCreate(DefectAttachmentsApiTest.java:205)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.unsupportedTextIsRejectedAtomically(DefectAttachmentsApiTest.java:190)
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
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
	at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
	at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.dragDropAllowsSixSmallFiles -- Time elapsed: 1.701 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (4 failures)
-- failure 1 --
expected: 6
 but was: 5
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:79)
-- failure 2 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
Завантаження…
Виробництво
Проєктне виробництво
Видати/Отримати
Генерація накладних
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
!
Завдання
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
Точки вильоту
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
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
акт-2.pdf
акт-3.pdf
акт-4.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  "excess.pdf" 
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:80)
-- failure 3 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
Завантаження…
Виробництво
Проєктне виробництво
Видати/Отримати
Генерація накладних
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
!
Завдання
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
Точки вильоту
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
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
акт-2.pdf
акт-3.pdf
акт-4.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
not to contain:
  "Можна додати не більше 5 файлів"
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:80)
-- failure 4 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:81)
	at com.erp.tests.ui.DefectAttachmentsUiTest.dragDropAllowsSixSmallFiles(DefectAttachmentsUiTest.java:78)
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
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
	at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
	at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.emptyCounterAndLimitHintAreAlwaysVisible -- Time elapsed: 1.710 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "[]"
to contain:
  ["50", "PDF", "JPG", "PNG", "XLSX"]
but could not find:
  ["50", "PDF", "JPG", "PNG", "XLSX"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:50)
	at com.erp.tests.ui.DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:51)
	at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
	at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
	at io.qameta.allure.Allure.step(Allure.java:181)
	at io.qameta.allure.Allure.step(Allure.java:125)
	at io.qameta.allure.Allure.step(Allure.java:112)
	at com.erp.tests.ui.DefectAttachmentsUiTest.emptyCounterAndLimitHintAreAlwaysVisible(DefectAttachmentsUiTest.java:42)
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
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
	at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
	at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval -- Time elapsed: 2.161 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (3 failures)
-- failure 1 --
expected: 6
 but was: 5
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:62)
-- failure 2 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:63)
-- failure 3 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-d4a6e40f-loc_1797339768956_T3
Виробництво
Проєктне виробництво
Видати/Отримати
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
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
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
third.pdf
fourth.pdf
fifth.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
not to contain:
  "Можна додати не більше 5 файлів"
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:64)
	at com.erp.tests.ui.DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:69)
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
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
	at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
	at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved -- Time elapsed: 2.521 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-d4a6e40f-loc_1797339768956_T3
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
def-att-d4a6e40f-loc_1797339768956_T3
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

Залишок на складі: 97 шт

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
 
at DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:104)
	at com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:113)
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
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
	at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
	at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
	at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Failures: 
[ERROR]   DefectAttachmentsApiTest.concurrentAppendCannotExceedFiftyMiB:142 
Multiple Failures (1 failure)
-- failure 1 --
[Stored + concurrently added file bytes <= 50 MiB] 
Expecting actual:
  54525952L
to be less than or equal to:
  52428800L 
at DefectAttachmentsApiTest.lambda$concurrentAppendCannotExceedFiftyMiB$1(DefectAttachmentsApiTest.java:143)
[ERROR]   DefectAttachmentsApiTest.editIncludesExistingBytes:97->rejectUpdate:221->lambda$rejectUpdate$0:225 
Multiple Failures (3 failures)
-- failure 1 --
[{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"},{"url":"/defects/836/attachments/836-25b28a8f-41b4-4cdc-8abd-cd60948d0511.pdf","name":"new.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:226)
-- failure 2 --
expected: "{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"}]}"
 but was: "{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"},{"url":"/defects/836/attachments/836-25b28a8f-41b4-4cdc-8abd-cd60948d0511.pdf","name":"new.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:227)
-- failure 3 --
expected: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":97.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":10}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":97.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":12}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:228)
[ERROR]   DefectAttachmentsApiTest.unsupportedTextIsRejectedAtomically:190->rejectCreate:205->lambda$rejectCreate$0:211 
Multiple Failures (2 failures)
-- failure 1 --
expected: [837L, 836L, 835L, 834L]
 but was: [838L, 837L, 836L, 835L, 834L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:213)
-- failure 2 --
expected: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":13}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":14}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:214)
[ERROR]   DefectAttachmentsUiTest.dragDropAllowsSixSmallFiles:78 
Multiple Failures (4 failures)
-- failure 1 --
expected: 6
 but was: 5
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:79)
-- failure 2 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
Завантаження…
Виробництво
Проєктне виробництво
Видати/Отримати
Генерація накладних
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
!
Завдання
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
Точки вильоту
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
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
акт-2.pdf
акт-3.pdf
акт-4.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  "excess.pdf" 
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:80)
-- failure 3 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
Завантаження…
Виробництво
Проєктне виробництво
Видати/Отримати
Генерація накладних
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
!
Завдання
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
Точки вильоту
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
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
акт-2.pdf
акт-3.pdf
акт-4.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
not to contain:
  "Можна додати не більше 5 файлів"
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:80)
-- failure 4 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:81)
[ERROR]   DefectAttachmentsUiTest.emptyCounterAndLimitHintAreAlwaysVisible:42->lambda$emptyCounterAndLimitHintAreAlwaysVisible$0:51 
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "[]"
to contain:
  ["50", "PDF", "JPG", "PNG", "XLSX"]
but could not find:
  ["50", "PDF", "JPG", "PNG", "XLSX"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:50)
[ERROR]   DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval:69 
Multiple Failures (3 failures)
-- failure 1 --
expected: 6
 but was: 5
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:62)
-- failure 2 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:63)
-- failure 3 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-d4a6e40f-loc_1797339768956_T3
Виробництво
Проєктне виробництво
Видати/Отримати
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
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
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
third.pdf
fourth.pdf
fifth.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
not to contain:
  "Можна додати не більше 5 файлів"
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:64)
[ERROR]   DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved:113 
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-d4a6e40f-loc_1797339768956_T3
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
def-att-d4a6e40f-loc_1797339768956_T3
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

Залишок на складі: 97 шт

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
 
at DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:104)
[INFO] 
[ERROR] Tests run: 14, Failures: 7, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  04:56 min
[INFO] Finished at: 2026-12-15T15:03:33+02:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.2:test (default-test) on project erp-test: There are test failures.
[ERROR] 
[ERROR] See C:\Users\gigam\IdeaProjects\erp-auto-test\target\defect-attachments-run-07\surefire for the individual test results.
[ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
