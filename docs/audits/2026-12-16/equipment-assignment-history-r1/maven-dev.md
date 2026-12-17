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
Downloading from shibboleth-repo: https://build.shibboleth.net/nexus/content/repositories/releases/net/minidev/json-smart/maven-metadata.xml
Downloading from central: https://repo.maven.apache.org/maven2/net/minidev/json-smart/maven-metadata.xml
Progress (1): 1.4 kB
                    
Downloaded from central: https://repo.maven.apache.org/maven2/net/minidev/json-smart/maven-metadata.xml (1.4 kB at 1.8 kB/s)
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ erp-test ---
[INFO] Copying 3 resources from src\main\resources to target\classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ erp-test ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 700 source files with javac [debug parameters target 21] to target\classes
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
[INFO] Copying 310 resources from src\test\resources to target\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 519 source files with javac [debug parameters target 21] to target\test-classes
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
10:50:34.359 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:50:34.372 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:50:34.458 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:50:34.488 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:50:34.490 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:50:34.491 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:50:34.492 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
10:50:34.493 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:50:34.503 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Equipment History UI Verify remoteRunId=equipment-assignment-history-dev-20261216-r1 (outbox=C:\Users\gigam\AppData\Local\Temp\tcm-autotest\equipment-assignment-history-dev-20261216-r1\tcm-results.jsonl)
10:50:34.560 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
10:50:34.561 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
10:50:34.561 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
10:50:34.562 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
10:50:34.563 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
10:50:34.572 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
10:50:39.482 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
10:50:39.482 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-16T08:50:40.553602800Z main ERROR Log4j API could not find a logging provider.
10:50:41.152 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
10:50:41.234 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
10:50:41.437 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
10:50:41.494 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: EquipmentAssignmentHistoryApiTest
10:50:41.495 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: EquipmentAssignmentHistoryApiTest
10:50:41.524 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:50:42.461 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
10:50:42.461 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
10:50:42.462 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
10:50:42.462 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
10:50:50.139 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:50:50.281 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
10:50:50.281 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: F0162F2C...)
10:50:51.182 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:50:52.290 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:50:53.141 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:50:53.178 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:50:53.561 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:50:53.623 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:50:53.917 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:50:53.931 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:50:54.343 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
10:50:54.346 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
10:50:54.750 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
10:50:54.752 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
10:50:55.509 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=447, callSign=eqcomment-08d22e50-employee
10:50:55.602 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-API-001
10:50:56.450 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
10:50:56.453 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
10:50:57.070 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17037&size=50
10:50:57.538 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
10:50:57.541 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
10:50:57.961 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17037&size=50
10:50:58.301 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3855/history
10:50:58.305 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:50:58.633 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3856/history
10:50:58.636 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:50:59.109 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-15&toDate=2026-12-17&parentStorageId=17038
10:50:59.111 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
10:50:59.481 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/3855/assignments
10:50:59.814 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3855
10:50:59.816 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:00.132 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3855/history
10:51:00.136 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:51:00.593 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-15&toDate=2026-12-17&parentStorageId=17037
10:51:00.595 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
10:51:00.967 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3855/assignments/return
10:51:01.352 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3855
10:51:01.403 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:01.716 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3855/history
10:51:01.719 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:51:02.203 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-15&toDate=2026-12-17&parentStorageId=17037
10:51:02.207 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
10:51:02.539 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17037
10:51:02.542 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17037 successful (Status: 200)
10:51:03.005 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-15&toDate=2026-12-17&parentStorageId=17036
10:51:03.010 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
10:51:03.444 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-15&toDate=2026-12-17&parentStorageId=17038
10:51:03.448 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
10:51:03.774 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3856
10:51:03.776 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:04.127 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3856/history
10:51:04.129 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:51:04.485 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3855
10:51:04.488 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:04.816 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3856
10:51:04.818 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:05.159 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3855
10:51:05.163 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:05.485 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3855
10:51:05.488 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:05.881 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3855/status
10:51:05.884 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
10:51:06.197 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3855
10:51:06.200 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:06.523 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3856
10:51:06.525 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:06.829 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3856
10:51:06.832 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:07.225 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3856/status
10:51:07.228 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
10:51:07.543 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3856
10:51:07.546 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:07.552 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
10:51:08.026 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33128?storageId=17037
10:51:08.373 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3855
10:51:08.375 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
10:51:08.762 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33129?storageId=17037
10:51:09.098 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3856
10:51:09.433 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-08d22e50
10:51:09.434 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
10:51:09.763 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/1997/archive
10:51:10.077 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/1998/archive
10:51:10.376 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-08d22e50
10:51:10.770 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/447
10:51:10.772 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
10:51:11.001 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/551
10:51:11.003 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
10:51:11.412 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17039/inventory?size=1000&size=500&page=0
10:51:11.415 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:11.748 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17039
10:51:12.054 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17038/inventory?size=1000&size=500&page=0
10:51:12.058 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:12.314 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17038
10:51:12.613 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17037/inventory?size=1000&size=500&page=0
10:51:12.616 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:12.949 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17037
10:51:13.274 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17036/inventory?size=1000&size=500&page=0
10:51:13.277 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:13.608 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17036
10:51:13.932 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17036
10:51:13.935 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17036 successful (Status: 200)
10:51:14.242 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17037
10:51:14.244 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17037 successful (Status: 200)
10:51:14.462 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17038
10:51:14.465 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17038 successful (Status: 200)
10:51:14.745 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17039
10:51:14.747 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17039 successful (Status: 200)
10:51:14.757 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:51:14.758 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:51:14.767 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:51:15.097 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:15.113 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:15.451 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:15.466 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:15.802 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:15.820 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:16.140 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:16.156 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:16.514 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
10:51:16.516 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
10:51:16.890 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
10:51:16.892 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
10:51:16.901 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=448, callSign=eqcomment-e0b638b2-employee
10:51:16.911 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-API-002
10:51:17.316 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
10:51:17.319 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
10:51:17.608 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17041&size=50
10:51:18.033 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
10:51:18.035 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
10:51:18.413 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17041&size=50
10:51:18.722 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3858/history
10:51:18.724 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:51:19.050 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/3857/assignments
10:51:19.354 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3857
10:51:19.356 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:19.644 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3857/history
10:51:19.697 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:51:19.991 [pool-3-thread-1] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3857/assignments/return
10:51:19.997 [pool-3-thread-2] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3857/assignments/return
10:51:20.341 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3857/history
10:51:20.344 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:51:22.691 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-15&toDate=2026-12-17&parentStorageId=17041
10:51:22.694 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
10:51:23.020 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3857
10:51:23.024 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:23.365 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3858
10:51:23.367 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:23.976 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3858/history
10:51:23.978 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:51:24.304 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3857
10:51:24.307 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:24.607 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3858
10:51:24.609 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:24.905 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3857
10:51:24.908 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:25.335 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3857
10:51:25.338 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:25.665 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3857/status
10:51:25.668 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
10:51:25.965 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3857
10:51:25.967 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:26.256 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3858
10:51:26.258 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:26.554 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3858
10:51:26.556 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:26.893 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3858/status
10:51:26.896 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
10:51:27.192 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3858
10:51:27.194 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:27.197 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
10:51:27.561 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33130?storageId=17041
10:51:27.896 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3857
10:51:27.899 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
10:51:28.270 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33131?storageId=17041
10:51:28.610 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3858
10:51:28.910 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-e0b638b2
10:51:28.912 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
10:51:29.207 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/1999/archive
10:51:29.508 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2000/archive
10:51:29.813 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-e0b638b2
10:51:30.158 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/448
10:51:30.160 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
10:51:30.463 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/552
10:51:30.465 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
10:51:30.754 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17043/inventory?size=1000&size=500&page=0
10:51:30.756 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:31.147 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17043
10:51:31.444 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17042/inventory?size=1000&size=500&page=0
10:51:31.445 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:31.767 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17042
10:51:32.159 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17041/inventory?size=1000&size=500&page=0
10:51:32.161 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:32.507 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17041
10:51:32.797 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17040/inventory?size=1000&size=500&page=0
10:51:32.799 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:33.120 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17040
10:51:33.412 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17040
10:51:33.415 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17040 successful (Status: 200)
10:51:33.696 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17041
10:51:33.699 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17041 successful (Status: 200)
10:51:33.986 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17042
10:51:33.988 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17042 successful (Status: 200)
10:51:34.284 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17043
10:51:34.286 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17043 successful (Status: 200)
10:51:34.294 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:51:34.295 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:51:34.299 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: EquipmentAssignmentHistoryApiTest
10:51:34.300 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: EquipmentAssignmentHistoryUiTest
10:51:34.300 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: EquipmentAssignmentHistoryUiTest
10:51:34.300 [main] INFO  com.erp.tests.ui.BaseUITest - Setting up UI test context for: EquipmentAssignmentHistoryUiTest
10:51:34.307 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext created for: EquipmentAssignmentHistoryUiTest
10:51:34.308 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:51:34.403 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
10:51:35.103 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:51:35.399 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:35.425 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:35.745 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:35.766 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:36.092 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:36.111 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:36.425 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:36.455 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:36.818 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
10:51:36.821 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
10:51:37.134 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
10:51:37.136 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
10:51:37.144 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=449, callSign=eqcomment-c85e9d72-employee
10:51:37.171 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-UI-002
10:51:37.564 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
10:51:37.568 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
10:51:37.890 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17045&size=50
10:51:38.275 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/3859/assignments
10:51:38.602 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3859/assignments/return
10:51:38.606 [main] INFO  com.erp.pages.BasePage - Navigating to [Історія операцій — таби]: https://dev.cukerochka.sbs/history?startDate=2026-12-15&endDate=2026-12-17
10:51:41.042 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-EQ-AH-UI-002 — вкладка Обладнання
10:51:41.276 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-EQ-AH-UI-002 - final state
10:51:41.571 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3859
10:51:41.573 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:41.872 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3859
10:51:41.875 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:42.185 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3859
10:51:42.187 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:42.498 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3859/status
10:51:42.500 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
10:51:42.820 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3859
10:51:42.822 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:42.825 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
10:51:43.194 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33132?storageId=17045
10:51:43.547 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3859
10:51:43.868 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-c85e9d72
10:51:43.870 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
10:51:44.162 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2001/archive
10:51:44.471 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-c85e9d72
10:51:44.824 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/449
10:51:44.826 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
10:51:45.117 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/553
10:51:45.119 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
10:51:45.419 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17047/inventory?size=1000&size=500&page=0
10:51:45.421 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:45.751 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17047
10:51:46.041 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17046/inventory?size=1000&size=500&page=0
10:51:46.042 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:46.368 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17046
10:51:46.675 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17045/inventory?size=1000&size=500&page=0
10:51:46.677 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:47.019 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17045
10:51:47.315 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17044/inventory?size=1000&size=500&page=0
10:51:47.317 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:51:47.632 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17044
10:51:47.927 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17044
10:51:47.929 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17044 successful (Status: 200)
10:51:48.276 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17045
10:51:48.278 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17045 successful (Status: 200)
10:51:48.629 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17046
10:51:48.630 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17046 successful (Status: 200)
10:51:48.907 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17047
10:51:48.909 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17047 successful (Status: 200)
10:51:48.925 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:51:48.925 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:51:48.928 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:51:49.329 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:49.343 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:49.652 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:49.667 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:49.984 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:50.002 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:50.307 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:51:50.319 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:51:50.743 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
10:51:50.745 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
10:51:51.100 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
10:51:51.103 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
10:51:51.109 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=450, callSign=eqcomment-cfaa9804-employee
10:51:51.127 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-UI-001
10:51:51.519 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
10:51:51.521 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
10:51:51.842 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17049&size=50
10:51:58.764 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-EQ-AH-UI-001 — картка обладнання після перезавантаження
10:51:58.947 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-EQ-AH-UI-001 - final state
10:51:59.245 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3860
10:51:59.249 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:51:59.528 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3860
10:51:59.530 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:52:00.020 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3860
10:52:00.022 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:52:00.585 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3860/status
10:52:00.587 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
10:52:01.056 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3860
10:52:01.059 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:52:01.062 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
10:52:01.464 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33133?storageId=17049
10:52:02.178 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3860
10:52:02.528 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-cfaa9804
10:52:02.529 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
10:52:03.297 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2002/archive
10:52:03.595 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-cfaa9804
10:52:04.078 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/450
10:52:04.080 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
10:52:04.388 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/554
10:52:04.390 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
10:52:04.803 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17051/inventory?size=1000&size=500&page=0
10:52:04.804 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:52:05.145 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17051
10:52:05.567 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17050/inventory?size=1000&size=500&page=0
10:52:05.569 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:52:05.888 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17050
10:52:06.307 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17049/inventory?size=1000&size=500&page=0
10:52:06.309 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:52:06.646 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17049
10:52:07.058 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17048/inventory?size=1000&size=500&page=0
10:52:07.061 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:52:07.399 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17048
10:52:07.806 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17048
10:52:07.808 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17048 successful (Status: 200)
10:52:08.109 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17049
10:52:08.111 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17049 successful (Status: 200)
10:52:08.408 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17050
10:52:08.410 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17050 successful (Status: 200)
10:52:08.694 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17051
10:52:08.696 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17051 successful (Status: 200)
10:52:08.711 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:52:08.712 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:52:08.721 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext closed for: EquipmentAssignmentHistoryUiTest
10:52:08.722 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: EquipmentAssignmentHistoryUiTest
10:52:08.779 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
10:52:08.784 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
10:52:08.801 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
10:52:08.903 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
10:52:08.903 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[ERROR] Tests run: 4, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 98.42 s <<< FAILURE! -- in TestSuite
[ERROR] com.erp.tests.functional.equipment.EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent -- Time elapsed: 7.097 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (3 failures)
-- failure 1 --
Expected size: 1 but was: 2 in:
["eqcomment-e0b638b2 A", "eqcomment-e0b638b2 B"]
at EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:105)
-- failure 2 --
Expected size: 3 but was: 4 in:
[EquipmentHistoryResponse(dateTime=2026-12-16T08:51:19.676Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=RETURNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 повернуто від eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 A),
    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:19.674Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=RETURNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 повернуто від eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 B),
    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:18.740Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=ASSIGNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 закріплено за eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 видано),
    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:16.958Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=ADDED, message=Додано основний засіб eqcomment-e0b638b2 concurrent-return, інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4, invoiceNumber=null, invoiceDownloadUrl=null, comment=null)]
at EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:106)
-- failure 3 --
Expecting actual:
  ["RETURNED", "RETURNED"]
to contain exactly (and in same order):
  ["RETURNED"]
but some elements were not expected:
  ["RETURNED"]
at EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:107)
	at com.erp.tests.functional.equipment.EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:113)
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

[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Failures: 
[ERROR]   EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent:113 
Multiple Failures (3 failures)
-- failure 1 --
Expected size: 1 but was: 2 in:
["eqcomment-e0b638b2 A", "eqcomment-e0b638b2 B"]
at EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:105)
-- failure 2 --
Expected size: 3 but was: 4 in:
[EquipmentHistoryResponse(dateTime=2026-12-16T08:51:19.676Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=RETURNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 повернуто від eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 A),
    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:19.674Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=RETURNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 повернуто від eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 B),
    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:18.740Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=ASSIGNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 закріплено за eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 видано),
    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:16.958Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=ADDED, message=Додано основний засіб eqcomment-e0b638b2 concurrent-return, інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4, invoiceNumber=null, invoiceDownloadUrl=null, comment=null)]
at EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:106)
-- failure 3 --
Expecting actual:
  ["RETURNED", "RETURNED"]
to contain exactly (and in same order):
  ["RETURNED"]
but some elements were not expected:
  ["RETURNED"]
at EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:107)
[INFO] 
[ERROR] Tests run: 4, Failures: 1, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  02:48 min
[INFO] Finished at: 2026-12-16T10:52:09+02:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.2:test (default-test) on project erp-test: There are test failures.
[ERROR] 
[ERROR] See C:\Users\gigam\IdeaProjects\erp-auto-test\docs\audits\2026-12-16\equipment-assignment-history-r1\surefire for the individual test results.
[ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
