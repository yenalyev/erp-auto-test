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
14:15:43.861 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
14:15:43.867 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
14:15:43.873 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
14:15:43.876 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:15:43.879 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:15:43.989 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:15:44.020 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:15:44.022 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:15:44.023 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:15:44.023 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:15:44.025 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:15:44.027 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
14:15:44.028 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
14:15:44.038 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:15:48.848 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
14:15:48.849 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-15T12:15:50.381673600Z main ERROR Log4j API could not find a logging provider.
14:15:51.091 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
14:15:51.208 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
14:15:51.441 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
14:15:51.484 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: DefectAttachmentsApiTest
14:15:51.484 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: DefectAttachmentsApiTest
14:15:52.561 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:15:52.562 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:15:52.562 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:15:52.562 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
14:15:57.140 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:15:57.292 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
14:15:57.293 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: <redacted>)
14:15:58.126 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:15:59.367 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:16:00.194 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:16:00.216 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:16:00.548 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:16:00.577 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:16:00.879 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:16:00.968 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:16:01.277 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:16:01.456 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:16:01.805 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:16:01.808 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource def-att-3265ad7f successful (Status: 200)
14:16:02.109 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory/state
14:16:02.122 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:03.022 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory/state
14:16:03.024 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:03.345 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:03.713 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:03.715 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:16:04.255 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory?size=500
14:16:04.257 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:16:04.660 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory
14:16:04.663 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:16:04.981 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory/state
14:16:04.989 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:05.293 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory/state
14:16:05.295 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:05.603 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory/state
14:16:05.610 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:05.906 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:06.216 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:06.218 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:16:06.523 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory?size=500
14:16:06.525 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:16:06.885 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory
14:16:06.925 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:16:07.251 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory/state
14:16:07.253 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:07.278 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:16:07.448 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-08
14:16:08.097 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:08.526 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory?size=500
14:16:08.925 [pool-3-thread-2] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/797
14:16:09.007 [pool-3-thread-1] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/797
14:16:09.692 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/797?storageId=16698
14:16:11.382 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory?size=500
14:16:11.429 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:16:11.430 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:16:11.435 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:16:11.450 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-07
14:16:11.823 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:12.147 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/798?storageId=16698
14:16:12.524 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:12.880 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory?size=500
14:16:13.310 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/799
14:16:13.618 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/799?storageId=16698
14:16:13.958 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory?size=500
14:16:14.287 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/798?storageId=16698
14:16:14.296 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:16:14.297 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:16:14.311 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:16:14.318 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-01
14:16:14.643 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory?size=500
14:16:15.126 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:15.493 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/800?storageId=16698
14:16:15.838 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/800/attachments/800-e5b0d5e0-db20-432b-bdc5-51de60c9b1de.pdf
14:16:16.153 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/800/attachments/800-450c056a-bd4c-40bd-b75d-471ced21e583.pdf
14:16:16.459 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/800/attachments/800-6bd34ca1-521e-4847-82c5-8bfdef7bb55c.pdf
14:16:16.754 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/800/attachments/800-6b17f7b4-5ae5-4f30-9c39-88aca3c82c74.pdf
14:16:17.064 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/800/attachments/800-852a4488-c6ce-4708-b665-8d7724dbe09b.pdf
14:16:17.389 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory?size=500
14:16:17.397 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:16:17.398 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:16:17.727 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16698&size=500
14:16:18.107 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/800?storageId=16698
14:16:18.471 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16698&size=500
14:16:18.901 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/799?storageId=16698
14:16:19.201 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16698&size=500
14:16:19.611 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/798?storageId=16698
14:16:19.920 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16698&size=500
14:16:20.279 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/797?storageId=16698
14:16:20.586 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16698&size=500
14:16:20.866 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory?size=1000&size=500&page=0
14:16:20.869 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:16:21.201 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory/state
14:16:21.205 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:21.515 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory/state
14:16:21.518 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:21.847 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:22.165 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:22.169 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:16:22.555 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory
14:16:22.558 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:16:22.906 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699/inventory/state
14:16:22.909 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:22.920 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16699
14:16:23.221 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16699
14:16:23.522 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699
14:16:23.526 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16699 successful (Status: 200)
14:16:23.844 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory?size=1000&size=500&page=0
14:16:23.848 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:16:24.187 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory/state
14:16:24.191 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:24.502 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory/state
14:16:24.505 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:24.897 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:25.249 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:25.252 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:16:25.621 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory
14:16:25.662 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:16:25.990 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698/inventory/state
14:16:25.993 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:26.003 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16698
14:16:26.314 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16698
14:16:26.619 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698
14:16:26.623 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16698 successful (Status: 200)
14:16:26.965 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16697/inventory?size=1000&size=500&page=0
14:16:26.967 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:16:27.295 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16698
14:16:27.298 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16698 successful (Status: 200)
14:16:27.608 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16699
14:16:27.612 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16699 successful (Status: 200)
14:16:27.908 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16697
14:16:28.219 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16697
14:16:28.224 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16697 successful (Status: 200)
14:16:28.576 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18123
14:16:28.898 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18123
14:16:28.901 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18123 successful (Status: 200)
14:16:28.913 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: DefectAttachmentsApiTest
14:16:28.914 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: DefectAttachmentsUiTest
14:16:28.915 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: DefectAttachmentsUiTest
14:16:28.915 [main] INFO  com.erp.tests.ui.BaseUITest - Setting up UI test context for: DefectAttachmentsUiTest
14:16:28.923 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext created for: DefectAttachmentsUiTest
14:16:28.925 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:16:29.553 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:16:29.946 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:16:29.969 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:16:30.284 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:16:30.306 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:16:30.640 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:16:30.674 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:16:30.992 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:16:31.052 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:16:31.347 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:16:31.487 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:16:31.838 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:16:31.841 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource def-att-c78eca83 successful (Status: 200)
14:16:32.139 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16701/inventory/state
14:16:32.142 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:32.443 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16701/inventory/state
14:16:32.447 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:32.769 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:33.081 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:33.084 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:16:33.402 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16701/inventory?size=500
14:16:33.405 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:16:33.801 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16701/inventory
14:16:33.805 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:16:34.122 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16701/inventory/state
14:16:34.126 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:34.422 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16702/inventory/state
14:16:34.425 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:34.719 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16702/inventory/state
14:16:34.722 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:35.093 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:35.447 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:16:35.451 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:16:35.768 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16702/inventory?size=500
14:16:35.771 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:16:36.301 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16702/inventory
14:16:36.347 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:16:36.644 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16702/inventory/state
14:16:36.646 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:16:36.655 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:16:36.776 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-09
14:16:37.312 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:37.348 [main] INFO  com.erp.pages.BasePage - Navigating to [Редагування запису браку 801]: https://dev.cukerochka.sbs/defects/update/801
14:16:40.262 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-09 — stored attachments in edit
14:16:45.473 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-09 - failure
14:16:45.498 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:16:45.498 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:16:45.502 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:16:45.642 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-08
14:16:46.023 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:46.052 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:16:50.800 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-08 — attachment popup
14:16:52.281 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-08 - failure
14:16:52.296 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:16:52.296 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:16:52.299 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:16:52.411 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-05
14:16:52.745 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:52.787 [main] INFO  com.erp.pages.BasePage - Navigating to [Редагування запису браку 803]: https://dev.cukerochka.sbs/defects/update/803
14:16:54.944 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-05 - failure
14:16:54.954 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:16:54.955 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:16:54.958 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:16:55.050 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-11
14:16:55.319 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:16:55.356 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:16:59.688 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-11 — empty attachment cell
14:17:04.900 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-11 - failure
14:17:04.911 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:17:04.912 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:17:04.915 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:17:05.012 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-07
14:17:05.337 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:17:05.380 [main] INFO  com.erp.pages.BasePage - Navigating to [Брак (/defects)]: https://dev.cukerochka.sbs/defects
14:17:10.346 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-07 — single attachment button
14:17:20.668 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-07 - failure
14:17:20.686 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:17:20.687 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:17:21.007 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16701&size=500
14:17:21.350 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/811?storageId=16701
14:17:21.750 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16701&size=500
14:17:22.080 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/804?storageId=16701
14:17:22.437 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16701&size=500
14:17:22.842 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/803?storageId=16701
14:17:23.142 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16701&size=500
14:17:23.497 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/802?storageId=16701
14:17:23.794 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16701&size=500
14:17:24.132 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/801?storageId=16701
14:17:24.419 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16701&size=500
14:17:24.759 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16702/inventory?size=1000&size=500&page=0
14:17:24.770 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:17:25.042 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16702/inventory/state
14:17:25.045 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:17:25.270 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16702/inventory/state
14:17:25.272 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:17:25.650 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:17:26.008 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:17:26.011 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:17:26.366 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16702/inventory
14:17:26.420 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:17:26.678 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16702/inventory/state
14:17:26.681 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:17:26.691 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16702
14:17:27.006 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16702
14:17:27.298 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16702
14:17:27.302 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16702 successful (Status: 200)
14:17:27.612 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16701/inventory?size=1000&size=500&page=0
14:17:27.614 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:17:27.929 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16701/inventory/state
14:17:27.930 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:17:28.158 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16701/inventory/state
14:17:28.160 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:17:28.509 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:17:28.821 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:17:28.824 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:17:29.162 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16701/inventory
14:17:29.164 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:17:29.459 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16701/inventory/state
14:17:29.461 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:17:29.468 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16701
14:17:29.772 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16701
14:17:30.062 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16701
14:17:30.065 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16701 successful (Status: 200)
14:17:30.365 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16700/inventory?size=1000&size=500&page=0
14:17:30.368 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:17:30.687 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16701
14:17:30.689 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16701 successful (Status: 200)
14:17:30.949 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16702
14:17:30.952 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16702 successful (Status: 200)
14:17:31.225 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16700
14:17:31.445 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16700
14:17:31.447 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16700 successful (Status: 200)
14:17:31.777 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18124
14:17:32.012 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/18124
14:17:32.015 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get resource by id 18124 successful (Status: 200)
14:17:32.024 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext closed for: DefectAttachmentsUiTest
14:17:32.024 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: DefectAttachmentsUiTest
14:17:32.100 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
14:17:32.101 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
14:17:32.124 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
14:17:32.213 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
14:17:32.213 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[ERROR] Tests run: 8, Failures: 5, Errors: 0, Skipped: 0, Time elapsed: 110.8 s <<< FAILURE! -- in TestSuite
[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.editCanRemoveStoredAttachmentAndAddAnother -- Time elapsed: 8.714 s <<< FAILURE!
org.opentest4j.AssertionFailedError: 
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Прибрати акт-0.pdf").setExact(true))
	at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)
	at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)
	at com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)
	at com.microsoft.playwright.impl.LocatorAssertionsImpl.isVisible(LocatorAssertionsImpl.java:440)
	at com.microsoft.playwright.assertions.LocatorAssertions.isVisible(LocatorAssertions.java:830)
	at com.erp.tests.ui.DefectAttachmentsUiTest.editCanRemoveStoredAttachmentAndAddAnother(DefectAttachmentsUiTest.java:224)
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

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip -- Time elapsed: 6.652 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (5 failures)
-- failure 1 --
Expecting actual:
  "Вкладення: def-att-c78eca83_1797336991488_T3
Файл	

акт-0.pdf
	


акт-1.pdf
	
Close"
to contain:
  ["Вкладення · 2",
    "def-att-c78eca83_1797336991488_T3",
    "PDF",
    "Завантажити всі (.zip)"]
but could not find:
  ["Вкладення · 2", "PDF", "Завантажити всі (.zip)"]
 
at DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:150)
-- failure 2 --
Expecting actual:
  "Вкладення: def-att-c78eca83_1797336991488_T3
Файл	

акт-0.pdf
	


акт-1.pdf
	
Close"
to contain pattern:
  "(15\.12\.2026|2026-12-15)"
at DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:153)
-- failure 3 --
[Attachment size shown] 
Expecting actual:
  "акт-0.pdf
	"
to contain pattern:
  "(128|129|0[,.]1).*([Бб]|KB|кБ|МБ)"
at DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:161)
-- failure 4 --
[Attachment size shown] 
Expecting actual:
  "акт-1.pdf
	"
to contain pattern:
  "(128|129|0[,.]1).*([Бб]|KB|кБ|МБ)"
at DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:161)
-- failure 5 --
expected: 1
 but was: 0
at DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:165)
	at com.erp.tests.ui.DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:176)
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

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved -- Time elapsed: 2.540 s <<< FAILURE!
com.microsoft.playwright.PlaywrightException: Cannot set buffer larger than 50Mb, please write it to a file and pass its path instead.
	at com.microsoft.playwright.impl.Utils.checkFilePayloadSize(Utils.java:287)
	at com.microsoft.playwright.impl.ElementHandleImpl.setInputFilesImpl(ElementHandleImpl.java:490)
	at com.microsoft.playwright.impl.FileChooserImpl.lambda$setFiles$1(FileChooserImpl.java:73)
	at com.microsoft.playwright.impl.LoggingSupport.lambda$withLogging$0(LoggingSupport.java:36)
	at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)
	at com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)
	at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:35)
	at com.microsoft.playwright.impl.FileChooserImpl.setFiles(FileChooserImpl.java:72)
	at com.microsoft.playwright.FileChooser.setFiles(FileChooser.java:135)
	at com.erp.pages.DefectAttachmentsPage.choose(DefectAttachmentsPage.java:20)
	at com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:97)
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

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.rowWithoutFilesHasEmptyFirstCell -- Time elapsed: 9.856 s <<< FAILURE!
org.opentest4j.AssertionFailedError: 
Locator expected to have text: 
Received: 15.12.2026

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("tr").filter(new Locator.FilterOptions().setHasText("def-att-c78eca83-empty-row")).locator("td").first()
    9 × locator resolved to <td data-slot="table-cell" class="p-2 align-middle [&:has([role=checkbox])]:pr-0 font-medium text-sm py-5 whitespace-nowrap">15.12.2026</td>
      - unexpected value "15.12.2026"
	at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)
	at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)
	at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)
	at com.microsoft.playwright.impl.LocatorAssertionsImpl.hasText(LocatorAssertionsImpl.java:277)
	at com.microsoft.playwright.assertions.LocatorAssertions.hasText(LocatorAssertions.java:1865)
	at com.erp.tests.ui.DefectAttachmentsUiTest.rowWithoutFilesHasEmptyFirstCell(DefectAttachmentsUiTest.java:205)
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

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.singleFileClickImmediatelyDownloads -- Time elapsed: 15.66 s <<< FAILURE!
com.microsoft.playwright.TimeoutError: Timeout 10000ms exceeded
	at com.microsoft.playwright.impl.WaitableTimeout.get(WaitableTimeout.java:41)
	at com.microsoft.playwright.impl.WaitableRace.get(WaitableRace.java:46)
	at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)
	at com.microsoft.playwright.impl.PageImpl.waitForEventWithTimeout(PageImpl.java:535)
	at com.microsoft.playwright.impl.PageImpl.waitForDownloadImpl(PageImpl.java:478)
	at com.microsoft.playwright.impl.PageImpl.lambda$waitForDownload$2(PageImpl.java:471)
	at com.microsoft.playwright.impl.WaitForEventLogger.lambda$get$0(WaitForEventLogger.java:50)
	at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)
	at com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)
	at com.microsoft.playwright.impl.WaitForEventLogger.get(WaitForEventLogger.java:41)
	at com.microsoft.playwright.impl.ChannelOwner.withWaitLogging(ChannelOwner.java:87)
	at com.microsoft.playwright.impl.PageImpl.waitForDownload(PageImpl.java:471)
	at com.erp.pages.DefectAttachmentsPage.download(DefectAttachmentsPage.java:42)
	at com.erp.tests.ui.DefectAttachmentsUiTest.singleFileClickImmediatelyDownloads(DefectAttachmentsUiTest.java:137)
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
[ERROR]   DefectAttachmentsUiTest.editCanRemoveStoredAttachmentAndAddAnother:224 Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Прибрати акт-0.pdf").setExact(true))
[ERROR]   DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip:176 
Multiple Failures (5 failures)
-- failure 1 --
Expecting actual:
  "Вкладення: def-att-c78eca83_1797336991488_T3
Файл	

акт-0.pdf
	


акт-1.pdf
	
Close"
to contain:
  ["Вкладення · 2",
    "def-att-c78eca83_1797336991488_T3",
    "PDF",
    "Завантажити всі (.zip)"]
but could not find:
  ["Вкладення · 2", "PDF", "Завантажити всі (.zip)"]
 
at DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:150)
-- failure 2 --
Expecting actual:
  "Вкладення: def-att-c78eca83_1797336991488_T3
Файл	

акт-0.pdf
	


акт-1.pdf
	
Close"
to contain pattern:
  "(15\.12\.2026|2026-12-15)"
at DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:153)
-- failure 3 --
[Attachment size shown] 
Expecting actual:
  "акт-0.pdf
	"
to contain pattern:
  "(128|129|0[,.]1).*([Бб]|KB|кБ|МБ)"
at DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:161)
-- failure 4 --
[Attachment size shown] 
Expecting actual:
  "акт-1.pdf
	"
to contain pattern:
  "(128|129|0[,.]1).*([Бб]|KB|кБ|МБ)"
at DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:161)
-- failure 5 --
expected: 1
 but was: 0
at DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:165)
[ERROR]   DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved:97 » Playwright Cannot set buffer larger than 50Mb, please write it to a file and pass its path instead.
[ERROR]   DefectAttachmentsUiTest.rowWithoutFilesHasEmptyFirstCell:205 Locator expected to have text: 
Received: 15.12.2026

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("tr").filter(new Locator.FilterOptions().setHasText("def-att-c78eca83-empty-row")).locator("td").first()
    9 × locator resolved to <td data-slot="table-cell" class="p-2 align-middle [&:has([role=checkbox])]:pr-0 font-medium text-sm py-5 whitespace-nowrap">15.12.2026</td>
      - unexpected value "15.12.2026"
[ERROR]   DefectAttachmentsUiTest.singleFileClickImmediatelyDownloads:137 » Timeout Timeout 10000ms exceeded
[INFO] 
[ERROR] Tests run: 8, Failures: 5, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  02:58 min
[INFO] Finished at: 2026-12-15T14:17:32+02:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.2:test (default-test) on project erp-test: There are test failures.
[ERROR] 
[ERROR] See C:\Users\gigam\IdeaProjects\erp-auto-test\target\defect-attachments-run-02\surefire for the individual test results.
[ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
