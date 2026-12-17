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
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ erp-test ---
[INFO] Copying 310 resources from src\test\resources to target\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Recompiling the module because of changed source code.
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
10:59:00.390 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:59:00.407 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:59:00.481 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:59:00.501 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:59:00.502 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:59:00.502 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:59:00.502 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
10:59:00.503 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:59:00.510 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Equipment History UI Verify remoteRunId=equipment-assignment-history-access-dev-20261216-r2 (outbox=C:\Users\gigam\AppData\Local\Temp\tcm-autotest\equipment-assignment-history-access-dev-20261216-r2\tcm-results.jsonl)
10:59:00.557 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
10:59:00.558 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
10:59:00.558 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
10:59:00.559 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
10:59:00.560 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
10:59:00.567 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
10:59:05.342 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
10:59:05.343 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-16T08:59:06.343868700Z main ERROR Log4j API could not find a logging provider.
10:59:06.988 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
10:59:07.116 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
10:59:07.341 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
10:59:07.395 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: EquipmentAssignmentHistoryApiTest
10:59:07.396 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: EquipmentAssignmentHistoryApiTest
10:59:07.422 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:59:08.476 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
10:59:08.476 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
10:59:08.476 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
10:59:08.477 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
10:59:13.488 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:59:13.673 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
10:59:13.674 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: 7E576A03...)
10:59:14.679 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:15.654 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:16.522 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:16.555 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:16.921 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:16.950 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:17.311 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:17.344 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:17.732 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
10:59:17.735 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
10:59:18.124 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
10:59:18.128 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
10:59:18.914 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=451, callSign=eqcomment-c31d4841-employee
10:59:19.011 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-API-001
10:59:19.733 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
10:59:19.736 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
10:59:20.411 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17053&size=50
10:59:20.901 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
10:59:20.904 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
10:59:21.325 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17053&size=50
10:59:21.656 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3861/history
10:59:21.659 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:59:21.991 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3862/history
10:59:21.994 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:59:22.425 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-15&toDate=2026-12-17&parentStorageId=17054
10:59:22.428 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
10:59:22.804 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/3861/assignments
10:59:23.177 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3861
10:59:23.219 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:23.549 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3861/history
10:59:23.553 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:59:23.956 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-15&toDate=2026-12-17&parentStorageId=17053
10:59:23.961 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
10:59:24.318 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3861/assignments/return
10:59:24.635 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3861
10:59:24.639 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:25.006 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3861/history
10:59:25.010 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:59:25.452 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-15&toDate=2026-12-17&parentStorageId=17053
10:59:25.456 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
10:59:25.776 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17053
10:59:25.780 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17053 successful (Status: 200)
10:59:26.206 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-15&toDate=2026-12-17&parentStorageId=17052
10:59:26.209 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
10:59:26.618 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-15&toDate=2026-12-17&parentStorageId=17054
10:59:26.621 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
10:59:26.937 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3862
10:59:26.939 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:27.265 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3862/history
10:59:27.268 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:59:27.602 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3861
10:59:27.605 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:27.907 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3862
10:59:27.910 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:28.216 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3861
10:59:28.219 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:28.525 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3861
10:59:28.528 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:28.860 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3861/status
10:59:28.863 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
10:59:29.167 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3861
10:59:29.169 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:29.471 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3862
10:59:29.473 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:29.770 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3862
10:59:29.772 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:30.093 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3862/status
10:59:30.096 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
10:59:30.389 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3862
10:59:30.393 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:30.399 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
10:59:30.808 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33134?storageId=17053
10:59:31.141 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3861
10:59:31.143 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
10:59:31.487 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33135?storageId=17053
10:59:31.814 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3862
10:59:32.134 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-c31d4841
10:59:32.137 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
10:59:32.453 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2003/archive
10:59:32.763 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2004/archive
10:59:33.069 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-c31d4841
10:59:33.410 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/451
10:59:33.413 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
10:59:33.728 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/555
10:59:33.731 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
10:59:34.202 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17055/inventory?size=1000&size=500&page=0
10:59:34.204 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:59:34.563 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17055
10:59:34.868 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17054/inventory?size=1000&size=500&page=0
10:59:34.872 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:59:35.215 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17054
10:59:35.514 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17053/inventory?size=1000&size=500&page=0
10:59:35.517 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:59:35.831 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17053
10:59:36.127 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17052/inventory?size=1000&size=500&page=0
10:59:36.130 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:59:36.462 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17052
10:59:36.769 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17052
10:59:36.772 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17052 successful (Status: 200)
10:59:37.059 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17053
10:59:37.062 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17053 successful (Status: 200)
10:59:37.365 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17054
10:59:37.367 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17054 successful (Status: 200)
10:59:37.571 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17055
10:59:37.574 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17055 successful (Status: 200)
10:59:37.588 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
10:59:37.588 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
10:59:37.596 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
10:59:37.915 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:37.938 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:38.387 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:38.409 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:38.755 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:38.773 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:39.207 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:39.224 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:39.613 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
10:59:39.616 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
10:59:39.984 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
10:59:39.988 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
10:59:39.999 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=452, callSign=eqcomment-fb65f116-employee
10:59:40.011 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-API-003
10:59:40.329 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:40.342 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:40.657 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:40.675 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:41.001 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:41.018 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:41.338 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
10:59:41.360 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:59:41.712 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
10:59:41.714 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
10:59:42.070 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
10:59:42.072 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
10:59:42.080 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=453, callSign=eqcomment-d2ed7a4c-employee
10:59:42.509 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
10:59:42.512 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
10:59:42.849 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17057&size=50
10:59:43.262 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
10:59:43.267 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
10:59:43.633 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=17061&size=50
10:59:43.968 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/3863/assignments
10:59:44.287 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3863/assignments/return
10:59:44.610 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/3864/assignments
10:59:44.990 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3864/assignments/return
10:59:45.436 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3863/history
10:59:45.439 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:59:45.927 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3864/history
10:59:45.929 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
10:59:46.381 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3863
10:59:46.383 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:46.836 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3864
10:59:46.838 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
10:59:47.998 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/users
10:59:48.001 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create user successful (Status: 200)
10:59:48.010 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Bootstrapping permanent password for user: autotest-permission-46e99930a0b3
10:59:50.371 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Keycloak UPDATE_PASSWORD detected — setting permanent password
10:59:51.891 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
10:59:51.896 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-permission-46e99930a0b3
10:59:51.896 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-permission-46e99930a0b3 (JSESSIONID: 93E3C12B...)
10:59:51.903 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Permanent password set for user: autotest-permission-46e99930a0b3
10:59:52.389 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/437b2c90-d83d-47b9-a4af-5ea52f5932e7
10:59:52.893 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/roles
10:59:53.468 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/catalog
10:59:54.351 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/437b2c90-d83d-47b9-a4af-5ea52f5932e7/grants?includeRevoked=false
10:59:54.912 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/users/437b2c90-d83d-47b9-a4af-5ea52f5932e7/grants
10:59:55.454 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/437b2c90-d83d-47b9-a4af-5ea52f5932e7/effective?storageId=17057
10:59:56.379 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/437b2c90-d83d-47b9-a4af-5ea52f5932e7/effective?storageId=17061
10:59:57.192 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/437b2c90-d83d-47b9-a4af-5ea52f5932e7/effective?storageId=17057
10:59:57.466 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: autotest-permission-46e99930a0b3
10:59:57.466 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: autotest-permission-46e99930a0b3
10:59:57.466 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: autotest-permission-46e99930a0b3
11:00:00.531 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
11:00:00.536 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-permission-46e99930a0b3
11:00:00.536 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-permission-46e99930a0b3 (JSESSIONID: A9630FAB...)
11:00:00.543 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_GLOBAL_ACTOR to Keycloak user autotest-permission-46e99930a0b3
11:00:01.045 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?toDate=2026-12-17&fromDate=2026-12-15
11:00:01.493 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3863/history
11:00:01.881 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/3863/assignments
11:00:02.301 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3863/assignments/return
11:00:02.823 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?toDate=2026-12-17&fromDate=2026-12-15
11:00:03.349 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3863/history
11:00:03.795 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3863
11:00:03.798 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:00:04.253 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3864
11:00:04.256 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:00:04.753 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3863/history
11:00:04.756 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:00:05.203 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3864/history
11:00:05.206 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:00:05.222 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_GLOBAL_ACTOR
11:00:05.583 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/437b2c90-d83d-47b9-a4af-5ea52f5932e7/grants?includeRevoked=false
11:00:06.061 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/grants/6812/revoke
11:00:06.063 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Revoke access grant 6812 successful (Status: 200)
11:00:06.526 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/grants/6811/revoke
11:00:06.528 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Revoke access grant 6811 successful (Status: 200)
11:00:07.031 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/437b2c90-d83d-47b9-a4af-5ea52f5932e7
11:00:07.033 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get user by id successful (Status: 200)
11:00:07.629 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/users/437b2c90-d83d-47b9-a4af-5ea52f5932e7
11:00:07.630 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update user successful (Status: 200)
11:00:08.146 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/437b2c90-d83d-47b9-a4af-5ea52f5932e7
11:00:08.148 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get user by id successful (Status: 200)
11:00:08.597 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3864
11:00:08.599 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:00:09.048 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3864
11:00:09.050 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:00:09.494 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3864
11:00:09.496 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:00:09.967 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3864/status
11:00:09.970 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:00:10.413 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3864
11:00:10.415 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:00:10.417 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:00:10.921 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33137?storageId=17061
11:00:11.362 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3864
11:00:11.812 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-d2ed7a4c
11:00:11.814 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
11:00:12.277 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2006/archive
11:00:12.731 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-d2ed7a4c
11:00:13.217 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/453
11:00:13.219 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
11:00:13.684 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/557
11:00:13.686 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
11:00:14.118 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17063/inventory?size=1000&size=500&page=0
11:00:14.121 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:00:14.608 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17063
11:00:15.056 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17062/inventory?size=1000&size=500&page=0
11:00:15.059 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:00:15.535 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17062
11:00:15.970 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17061/inventory?size=1000&size=500&page=0
11:00:15.973 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:00:16.465 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17061
11:00:16.905 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17060/inventory?size=1000&size=500&page=0
11:00:16.907 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:00:17.287 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17060
11:00:17.707 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17060
11:00:17.709 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17060 successful (Status: 200)
11:00:18.144 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17061
11:00:18.146 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17061 successful (Status: 200)
11:00:18.581 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17062
11:00:18.583 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17062 successful (Status: 200)
11:00:19.023 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17063
11:00:19.026 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17063 successful (Status: 200)
11:00:19.469 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3863
11:00:19.471 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:00:19.893 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3863
11:00:19.895 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:00:20.335 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3863
11:00:20.390 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:00:20.831 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/3863/status
11:00:20.833 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:00:21.280 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3863
11:00:21.282 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:00:21.283 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:00:21.770 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33136?storageId=17057
11:00:22.209 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/3863
11:00:22.730 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-fb65f116
11:00:22.732 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
11:00:23.274 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2005/archive
11:00:23.716 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-fb65f116
11:00:24.187 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/452
11:00:24.190 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
11:00:24.615 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/556
11:00:24.618 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
11:00:25.084 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17059/inventory?size=1000&size=500&page=0
11:00:25.086 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:00:25.524 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17059
11:00:25.971 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17058/inventory?size=1000&size=500&page=0
11:00:25.973 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:00:26.520 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17058
11:00:27.046 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17057/inventory?size=1000&size=500&page=0
11:00:27.048 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:00:27.495 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17057
11:00:27.939 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17056/inventory?size=1000&size=500&page=0
11:00:27.941 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:00:28.386 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/17056
11:00:28.817 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17056
11:00:28.819 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17056 successful (Status: 200)
11:00:29.238 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17057
11:00:29.240 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17057 successful (Status: 200)
11:00:29.680 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17058
11:00:29.682 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17058 successful (Status: 200)
11:00:30.101 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/17059
11:00:30.103 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 17059 successful (Status: 200)
11:00:30.112 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
11:00:30.112 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
11:00:30.116 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: EquipmentAssignmentHistoryApiTest
11:00:30.178 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
11:00:30.178 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
11:00:30.213 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
11:00:30.311 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
11:00:30.311 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 93.61 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  02:14 min
[INFO] Finished at: 2026-12-16T11:00:30+02:00
[INFO] ------------------------------------------------------------------------
