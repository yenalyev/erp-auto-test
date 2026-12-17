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
[INFO] Copying 315 resources from src\test\resources to target\test-classes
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
11:41:13.134 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:41:13.148 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:41:13.230 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:41:13.251 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:41:13.252 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:41:13.252 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:41:13.253 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
11:41:13.254 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:41:13.255 [main] INFO  com.erp.listeners.TcmReportListener - TCM reporting is disabled
11:41:13.306 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
11:41:13.307 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
11:41:13.307 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
11:41:13.308 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
11:41:13.309 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
11:41:13.317 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:41:17.630 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
11:41:17.631 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-17T09:41:18.702007Z main ERROR Log4j API could not find a logging provider.
11:41:19.296 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
11:41:19.396 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
11:41:19.584 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
11:41:19.630 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: EquipmentAssignmentHistoryApiTest
11:41:19.631 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: EquipmentAssignmentHistoryApiTest
11:41:19.661 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
11:41:20.632 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
11:41:20.633 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
11:41:20.633 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
11:41:20.634 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
11:41:28.107 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
11:41:28.250 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
11:41:28.250 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: [REDACTED])
11:41:29.371 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:30.421 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:31.265 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:31.291 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:31.649 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:31.694 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:32.120 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:32.166 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:32.621 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
11:41:32.624 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
11:41:33.039 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
11:41:33.041 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
11:41:33.559 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=454, callSign=eqcomment-5c5a8193-employee
11:41:33.607 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-API-001
11:41:34.274 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:41:34.278 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:41:34.941 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18049&size=50
11:41:35.381 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:41:35.383 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:41:35.772 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18049&size=50
11:41:36.097 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4070/history
11:41:36.099 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:41:36.421 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4071/history
11:41:36.423 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:41:36.860 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18050
11:41:36.862 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:41:37.284 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/4070/assignments
11:41:37.623 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4070
11:41:37.626 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:41:37.938 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4070/history
11:41:37.942 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:41:38.418 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18049
11:41:38.425 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:41:38.868 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4070/assignments/return
11:41:39.174 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4070
11:41:39.177 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:41:39.496 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4070/history
11:41:39.500 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:41:39.936 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18049
11:41:39.939 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:41:40.280 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18049
11:41:40.283 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18049 successful (Status: 200)
11:41:40.778 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18048
11:41:40.782 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:41:41.222 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18050
11:41:41.224 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:41:41.531 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4071
11:41:41.535 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:41:41.903 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4071/history
11:41:41.906 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:41:42.240 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4070
11:41:42.243 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:41:42.576 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4071
11:41:42.578 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:41:42.889 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4070
11:41:42.892 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:41:43.160 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4070
11:41:43.162 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:41:43.500 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4070/status
11:41:43.550 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:41:43.849 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4070
11:41:43.851 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:41:44.154 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4071
11:41:44.161 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:41:44.467 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4071
11:41:44.469 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:41:44.811 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4071/status
11:41:44.813 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:41:45.115 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4071
11:41:45.118 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:41:45.125 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:41:45.540 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33629?storageId=18049
11:41:45.875 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4070
11:41:45.878 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:41:46.255 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33630?storageId=18049
11:41:46.595 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4071
11:41:46.919 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-5c5a8193
11:41:46.921 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
11:41:47.247 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2200/archive
11:41:47.561 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2201/archive
11:41:47.873 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-5c5a8193
11:41:48.269 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/454
11:41:48.271 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
11:41:48.586 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/649
11:41:48.588 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
11:41:48.956 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18051/inventory?size=1000&size=500&page=0
11:41:48.959 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:41:49.288 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18051
11:41:49.590 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18050/inventory?size=1000&size=500&page=0
11:41:49.591 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:41:49.918 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18050
11:41:50.356 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18049/inventory?size=1000&size=500&page=0
11:41:50.358 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:41:50.827 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18049
11:41:51.263 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18048/inventory?size=1000&size=500&page=0
11:41:51.265 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:41:51.744 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18048
11:41:52.180 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18048
11:41:52.184 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18048 successful (Status: 200)
11:41:52.630 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18049
11:41:52.633 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18049 successful (Status: 200)
11:41:53.075 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18050
11:41:53.078 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18050 successful (Status: 200)
11:41:53.506 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18051
11:41:53.509 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18051 successful (Status: 200)
11:41:53.523 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
11:41:53.523 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
11:41:53.538 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
11:41:54.008 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:54.022 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:54.488 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:54.500 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:54.985 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:55.004 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:55.475 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:55.486 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:56.077 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
11:41:56.079 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
11:41:56.538 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
11:41:56.540 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
11:41:56.546 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=455, callSign=eqcomment-df4d4431-employee
11:41:56.555 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-API-003
11:41:57.108 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:57.125 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:57.590 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:57.606 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:58.079 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:58.096 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:58.566 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:41:58.584 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:41:59.080 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
11:41:59.081 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
11:41:59.598 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
11:41:59.601 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
11:41:59.608 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=456, callSign=eqcomment-75bdd306-employee
11:42:00.210 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:42:00.212 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:42:00.677 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18053&size=50
11:42:01.257 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:42:01.260 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:42:01.729 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18057&size=50
11:42:02.220 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/4072/assignments
11:42:02.677 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4072/assignments/return
11:42:03.191 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/4073/assignments
11:42:03.663 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4073/assignments/return
11:42:04.150 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4072/history
11:42:04.153 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:42:04.599 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4073/history
11:42:04.601 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:42:05.055 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4072
11:42:05.056 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:05.502 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4073
11:42:05.504 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:06.683 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/users
11:42:06.685 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create user successful (Status: 200)
11:42:06.692 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Bootstrapping permanent password for user: autotest-permission-078fb7e28b05
11:42:08.970 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Keycloak UPDATE_PASSWORD detected — setting permanent password
11:42:10.483 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
11:42:10.490 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-permission-078fb7e28b05
11:42:10.490 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-permission-078fb7e28b05 (JSESSIONID: [REDACTED])
11:42:10.499 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Permanent password set for user: autotest-permission-078fb7e28b05
11:42:11.005 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/40a70123-4acd-41b1-89b3-05d4d2c1f84b
11:42:11.503 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/roles
11:42:12.073 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/catalog
11:42:12.980 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/40a70123-4acd-41b1-89b3-05d4d2c1f84b/grants?includeRevoked=false
11:42:13.524 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/users/40a70123-4acd-41b1-89b3-05d4d2c1f84b/grants
11:42:14.076 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/40a70123-4acd-41b1-89b3-05d4d2c1f84b/effective?storageId=18053
11:42:14.935 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/40a70123-4acd-41b1-89b3-05d4d2c1f84b/effective?storageId=18057
11:42:15.640 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/40a70123-4acd-41b1-89b3-05d4d2c1f84b/effective?storageId=18053
11:42:15.893 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: autotest-permission-078fb7e28b05
11:42:15.894 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: autotest-permission-078fb7e28b05
11:42:15.894 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: autotest-permission-078fb7e28b05
11:42:18.865 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
11:42:18.870 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-permission-078fb7e28b05
11:42:18.870 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-permission-078fb7e28b05 (JSESSIONID: [REDACTED])
11:42:18.877 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_GLOBAL_ACTOR to Keycloak user autotest-permission-078fb7e28b05
11:42:19.426 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?toDate=2026-12-18&fromDate=2026-12-16
11:42:19.908 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4072/history
11:42:20.348 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/4072/assignments
11:42:20.771 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4072/assignments/return
11:42:21.287 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?toDate=2026-12-18&fromDate=2026-12-16
11:42:21.813 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4072/history
11:42:22.275 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4072
11:42:22.277 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:22.734 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4073
11:42:22.736 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:23.173 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4072/history
11:42:23.177 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:42:23.606 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4073/history
11:42:23.609 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:42:23.621 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_GLOBAL_ACTOR
11:42:24.054 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/40a70123-4acd-41b1-89b3-05d4d2c1f84b/grants?includeRevoked=false
11:42:24.520 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/grants/6987/revoke
11:42:24.521 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Revoke access grant 6987 successful (Status: 200)
11:42:24.972 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/grants/6986/revoke
11:42:24.974 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Revoke access grant 6986 successful (Status: 200)
11:42:25.413 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/40a70123-4acd-41b1-89b3-05d4d2c1f84b
11:42:25.416 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get user by id successful (Status: 200)
11:42:26.032 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/users/40a70123-4acd-41b1-89b3-05d4d2c1f84b
11:42:26.034 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update user successful (Status: 200)
11:42:26.528 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/40a70123-4acd-41b1-89b3-05d4d2c1f84b
11:42:26.530 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get user by id successful (Status: 200)
11:42:26.975 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4073
11:42:26.976 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:27.410 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4073
11:42:27.412 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:27.853 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4073
11:42:27.855 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:28.308 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4073/status
11:42:28.310 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:42:28.746 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4073
11:42:28.747 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:28.749 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:42:29.271 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33632?storageId=18057
11:42:29.750 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4073
11:42:30.200 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-75bdd306
11:42:30.202 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
11:42:30.644 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2203/archive
11:42:31.091 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-75bdd306
11:42:31.588 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/456
11:42:31.589 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
11:42:32.028 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/651
11:42:32.030 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
11:42:32.465 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18059/inventory?size=1000&size=500&page=0
11:42:32.468 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:42:32.944 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18059
11:42:33.380 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18058/inventory?size=1000&size=500&page=0
11:42:33.381 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:42:33.852 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18058
11:42:34.296 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18057/inventory?size=1000&size=500&page=0
11:42:34.297 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:42:34.774 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18057
11:42:35.217 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18056/inventory?size=1000&size=500&page=0
11:42:35.220 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:42:35.694 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18056
11:42:36.132 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18056
11:42:36.134 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18056 successful (Status: 200)
11:42:36.571 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18057
11:42:36.572 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18057 successful (Status: 200)
11:42:37.007 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18058
11:42:37.008 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18058 successful (Status: 200)
11:42:37.438 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18059
11:42:37.440 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18059 successful (Status: 200)
11:42:37.884 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4072
11:42:37.887 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:38.333 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4072
11:42:38.335 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:38.879 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4072
11:42:38.881 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:39.345 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4072/status
11:42:39.346 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:42:39.807 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4072
11:42:39.809 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:39.810 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:42:40.310 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33631?storageId=18053
11:42:40.801 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4072
11:42:41.262 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-df4d4431
11:42:41.264 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
11:42:41.735 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2202/archive
11:42:42.211 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-df4d4431
11:42:42.701 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/455
11:42:42.702 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
11:42:43.131 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/650
11:42:43.132 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
11:42:43.482 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18055/inventory?size=1000&size=500&page=0
11:42:43.484 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:42:43.884 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18055
11:42:44.203 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18054/inventory?size=1000&size=500&page=0
11:42:44.205 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:42:44.536 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18054
11:42:44.868 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18053/inventory?size=1000&size=500&page=0
11:42:44.870 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:42:45.222 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18053
11:42:45.525 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18052/inventory?size=1000&size=500&page=0
11:42:45.527 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:42:45.847 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18052
11:42:46.163 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18052
11:42:46.164 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18052 successful (Status: 200)
11:42:46.480 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18053
11:42:46.482 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18053 successful (Status: 200)
11:42:46.788 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18054
11:42:46.790 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18054 successful (Status: 200)
11:42:47.093 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18055
11:42:47.094 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18055 successful (Status: 200)
11:42:47.101 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
11:42:47.101 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
11:42:47.104 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
11:42:47.453 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:42:47.464 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:42:47.811 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:42:47.824 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:42:48.180 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:42:48.197 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:42:48.510 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:42:48.546 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:42:48.913 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
11:42:48.915 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
11:42:49.319 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
11:42:49.320 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
11:42:49.324 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=457, callSign=eqcomment-e818eef9-employee
11:42:49.330 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-API-002
11:42:49.725 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:42:49.727 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:42:50.078 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18061&size=50
11:42:50.519 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:42:50.521 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:42:50.928 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18061&size=50
11:42:51.259 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4075/history
11:42:51.261 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:42:51.639 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/4074/assignments
11:42:52.018 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074
11:42:52.020 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:52.322 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074/history
11:42:52.324 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:42:52.763 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18061
11:42:52.765 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:42:53.211 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18062
11:42:53.212 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:42:53.515 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074
11:42:53.517 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:42:53.767 [pool-3-thread-2] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4074/assignments/return
11:42:53.868 [pool-3-thread-1] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4074/assignments/return
11:42:54.212 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074/history
11:42:54.213 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:42:54.756 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18061
11:42:54.759 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:42:57.049 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18062
11:42:57.050 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:42:57.410 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074
11:42:57.411 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:57.767 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074
11:42:57.769 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:42:58.183 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4075
11:42:58.185 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:42:58.495 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4075/history
11:42:58.497 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:42:58.805 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074
11:42:58.851 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:42:59.225 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:42:59.227 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:42:59.560 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18061&size=50
11:42:59.946 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:42:59.948 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:43:00.336 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18061&size=50
11:43:00.638 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4077/history
11:43:00.640 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:00.978 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/4076/assignments
11:43:01.276 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076
11:43:01.278 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:01.571 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076/history
11:43:01.573 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:02.039 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18061
11:43:02.041 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:02.492 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18062
11:43:02.493 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:02.800 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076
11:43:02.801 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:43:03.042 [pool-4-thread-2] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4076/assignments/return
11:43:03.086 [pool-4-thread-1] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4076/assignments/return
11:43:03.444 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076/history
11:43:03.445 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:03.902 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18061
11:43:03.904 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:04.388 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18062
11:43:04.389 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:04.740 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076
11:43:04.741 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:05.039 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076
11:43:05.041 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:43:05.332 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4077
11:43:05.335 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:05.626 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4077/history
11:43:05.627 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:05.929 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076
11:43:05.931 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:43:06.322 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:43:06.324 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:43:06.712 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18061&size=50
11:43:07.085 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:43:07.087 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:43:07.474 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18061&size=50
11:43:07.764 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4079/history
11:43:07.766 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:08.132 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/4078/assignments
11:43:08.465 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078
11:43:08.466 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:08.758 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078/history
11:43:08.760 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:09.205 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18061
11:43:09.207 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:09.620 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18062
11:43:09.622 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:09.916 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078
11:43:09.918 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:43:10.144 [pool-5-thread-2] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4078/assignments/return
11:43:10.208 [pool-5-thread-1] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4078/assignments/return
11:43:10.496 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078/history
11:43:10.497 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:10.940 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18061
11:43:10.942 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:11.334 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18062
11:43:11.336 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:11.644 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078
11:43:11.646 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:11.997 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078
11:43:11.999 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:43:12.294 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4079
11:43:12.296 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:12.588 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4079/history
11:43:12.590 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:12.946 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078
11:43:12.988 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:43:13.303 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074
11:43:13.305 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:13.592 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4075
11:43:13.594 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:13.999 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076
11:43:14.043 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:14.330 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4077
11:43:14.332 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:14.736 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078
11:43:14.738 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:15.039 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4079
11:43:15.041 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:15.456 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074
11:43:15.458 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:15.756 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074
11:43:15.758 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:16.255 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4074/status
11:43:16.257 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:43:16.548 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074
11:43:16.596 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:17.013 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4075
11:43:17.014 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:17.303 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4075
11:43:17.305 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:17.754 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4075/status
11:43:17.755 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:43:18.045 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4075
11:43:18.047 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:18.450 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076
11:43:18.452 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:18.752 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076
11:43:18.754 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:19.194 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4076/status
11:43:19.196 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:43:19.492 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076
11:43:19.493 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:19.907 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4077
11:43:19.909 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:20.269 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4077
11:43:20.270 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:20.705 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4077/status
11:43:20.706 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:43:21.062 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4077
11:43:21.063 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:21.481 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078
11:43:21.483 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:21.778 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078
11:43:21.780 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:22.224 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4078/status
11:43:22.226 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:43:22.521 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078
11:43:22.523 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:22.913 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4079
11:43:22.915 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:23.209 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4079
11:43:23.210 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:23.642 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4079/status
11:43:23.645 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:43:23.958 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4079
11:43:23.961 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:23.962 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:43:24.449 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33633?storageId=18061
11:43:24.780 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4074
11:43:24.782 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:43:25.278 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33634?storageId=18061
11:43:25.611 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4075
11:43:25.613 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:43:26.094 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33635?storageId=18061
11:43:26.384 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4076
11:43:26.386 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:43:26.888 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33636?storageId=18061
11:43:27.212 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4077
11:43:27.214 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:43:27.705 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33637?storageId=18061
11:43:27.992 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4078
11:43:27.994 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:43:28.469 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33638?storageId=18061
11:43:28.845 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4079
11:43:29.147 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-e818eef9
11:43:29.149 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
11:43:29.518 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2204/archive
11:43:29.845 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2206/archive
11:43:30.145 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2207/archive
11:43:30.438 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2205/archive
11:43:30.723 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-e818eef9
11:43:31.112 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/457
11:43:31.113 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
11:43:31.400 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/652
11:43:31.402 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
11:43:31.707 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18063/inventory?size=1000&size=500&page=0
11:43:31.709 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:43:32.440 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18063
11:43:32.877 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18062/inventory?size=1000&size=500&page=0
11:43:32.879 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:43:33.213 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18062
11:43:33.591 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18061/inventory?size=1000&size=500&page=0
11:43:33.593 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:43:33.913 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18061
11:43:34.200 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18060/inventory?size=1000&size=500&page=0
11:43:34.202 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:43:34.523 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18060
11:43:34.831 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18060
11:43:34.833 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18060 successful (Status: 200)
11:43:35.175 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18061
11:43:35.176 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18061 successful (Status: 200)
11:43:35.464 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18062
11:43:35.465 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18062 successful (Status: 200)
11:43:35.736 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18063
11:43:35.737 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18063 successful (Status: 200)
11:43:35.743 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
11:43:35.743 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
11:43:35.746 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
11:43:36.064 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:43:36.082 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:43:36.407 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:43:36.422 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:43:36.735 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:43:36.749 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:43:36.979 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:43:36.991 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:43:37.337 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
11:43:37.339 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
11:43:37.648 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
11:43:37.650 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
11:43:37.654 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=458, callSign=eqcomment-58844fca-employee
11:43:37.659 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-API-004
11:43:38.087 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:43:38.088 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:43:38.400 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18065&size=50
11:43:38.817 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:43:38.819 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:43:39.146 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18065&size=50
11:43:39.531 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:43:39.533 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:43:39.905 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18065&size=50
11:43:40.300 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/4080/assignments
11:43:40.646 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/4081/assignments
11:43:40.931 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4080/history
11:43:40.933 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:41.223 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4081/history
11:43:41.225 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:41.521 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4082/history
11:43:41.522 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:41.937 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18065
11:43:41.939 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:42.386 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18066
11:43:42.388 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:42.636 [pool-6-thread-1] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4080/assignments/return
11:43:42.715 [pool-6-thread-2] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4081/assignments/return
11:43:43.106 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4080/history
11:43:43.109 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:43.572 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18065
11:43:43.574 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:43.917 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4081/history
11:43:43.920 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:44.458 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18065
11:43:44.461 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:44.919 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18065
11:43:44.920 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:45.347 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4080
11:43:45.348 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:43:45.631 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4081
11:43:45.632 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:43:46.050 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4082
11:43:46.052 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:46.337 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4082/history
11:43:46.339 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:43:46.892 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18066
11:43:46.893 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:43:47.243 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4080
11:43:47.244 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:47.661 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4081
11:43:47.662 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:47.954 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4082
11:43:47.956 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:48.373 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4080
11:43:48.374 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:48.663 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4080
11:43:48.665 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:49.934 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4080/status
11:43:49.936 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:43:50.291 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4080
11:43:50.292 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:50.695 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4081
11:43:50.696 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:51.058 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4081
11:43:51.060 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:51.496 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4081/status
11:43:51.497 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:43:51.860 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4081
11:43:51.862 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:52.264 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4082
11:43:52.266 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:52.532 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4082
11:43:52.537 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:52.997 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4082/status
11:43:52.999 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:43:53.287 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4082
11:43:53.289 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:43:53.290 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:43:53.779 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33639?storageId=18065
11:43:54.112 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4080
11:43:54.118 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:43:54.579 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33640?storageId=18065
11:43:54.912 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4081
11:43:54.914 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:43:55.359 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33641?storageId=18065
11:43:55.692 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4082
11:43:56.122 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-58844fca
11:43:56.124 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
11:43:56.423 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2208/archive
11:43:56.936 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2209/archive
11:43:57.296 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2210/archive
11:43:57.659 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-58844fca
11:43:57.980 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/458
11:43:57.981 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
11:43:58.276 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/653
11:43:58.277 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
11:43:58.568 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18067/inventory?size=1000&size=500&page=0
11:43:58.571 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:43:58.891 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18067
11:43:59.178 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18066/inventory?size=1000&size=500&page=0
11:43:59.180 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:43:59.498 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18066
11:43:59.788 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18065/inventory?size=1000&size=500&page=0
11:43:59.789 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:44:00.097 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18065
11:44:00.400 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18064/inventory?size=1000&size=500&page=0
11:44:00.401 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:44:00.740 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18064
11:44:01.038 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18064
11:44:01.039 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18064 successful (Status: 200)
11:44:01.424 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18065
11:44:01.426 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18065 successful (Status: 200)
11:44:01.789 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18066
11:44:01.790 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18066 successful (Status: 200)
11:44:02.077 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18067
11:44:02.079 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18067 successful (Status: 200)
11:44:02.085 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
11:44:02.085 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
11:44:02.087 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
11:44:02.407 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:44:02.436 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:44:02.823 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:44:02.834 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:44:03.178 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:44:03.194 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:44:03.514 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
11:44:03.526 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:44:03.872 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment-categories
11:44:03.874 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create owned category successful (Status: 201)
11:44:04.246 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/employees
11:44:04.248 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create employee successful (Status: 201)
11:44:04.251 [main] INFO  com.erp.fixtures.EmployeeFixture - Employee created: id=459, callSign=eqcomment-347df613-employee
11:44:04.255 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-API-005
11:44:04.588 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment
11:44:04.590 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment receipt successful (Status: 201)
11:44:05.008 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=18069&size=50
11:44:05.326 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/equipment/4083/assignments
11:44:05.596 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083/history
11:44:05.598 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:44:05.923 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4083/assignments/return
11:44:06.267 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083/history
11:44:06.269 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:44:06.738 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18069
11:44:06.740 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:44:07.027 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083
11:44:07.029 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:44:07.329 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083
11:44:07.331 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:44:07.722 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083/history
11:44:07.724 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:44:08.220 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18069
11:44:08.222 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:44:08.649 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18070
11:44:08.650 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:44:09.011 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4083/assignments/return
11:44:09.323 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083
11:44:09.370 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read assignment detail successful (Status: 200)
11:44:09.745 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083/history
11:44:09.747 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment history successful (Status: 200)
11:44:10.212 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18069
11:44:10.214 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:44:10.621 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/history?fromDate=2026-12-16&toDate=2026-12-18&parentStorageId=18070
11:44:10.623 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read global equipment history successful (Status: 200)
11:44:11.028 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083
11:44:11.029 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:44:11.353 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083
11:44:11.355 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:44:11.668 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083
11:44:11.670 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:44:12.059 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/4083/status
11:44:12.061 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Retire cleanup successful (Status: 200)
11:44:12.333 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083
11:44:12.335 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Read equipment successful (Status: 200)
11:44:12.337 [main] ERROR io.qameta.allure.util.NamingUtils - Could not find parameter id
11:44:12.681 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/relocations/33642?storageId=18069
11:44:12.974 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/4083
11:44:13.273 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-347df613
11:44:13.275 [main] INFO  com.erp.fixtures.BaseFixture - ✅ List owned models successful (Status: 200)
11:44:13.627 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/equipment/models/2211/archive
11:44:13.932 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/equipment/models?size=100&modelName=eqcomment-347df613
11:44:14.262 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/employees/459
11:44:14.263 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete employee successful (Status: 204)
11:44:14.631 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/equipment-categories/654
11:44:14.632 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Delete category successful (Status: 204)
11:44:15.043 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18071/inventory?size=1000&size=500&page=0
11:44:15.045 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:44:15.356 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18071
11:44:15.755 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18070/inventory?size=1000&size=500&page=0
11:44:15.756 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:44:16.069 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18070
11:44:16.486 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18069/inventory?size=1000&size=500&page=0
11:44:16.487 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:44:16.802 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18069
11:44:17.213 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18068/inventory?size=1000&size=500&page=0
11:44:17.215 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:44:17.526 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/18068
11:44:17.962 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18068
11:44:17.963 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18068 successful (Status: 200)
11:44:18.248 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18069
11:44:18.251 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18069 successful (Status: 200)
11:44:18.662 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18070
11:44:18.663 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18070 successful (Status: 200)
11:44:18.941 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/18071
11:44:18.944 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 18071 successful (Status: 200)
11:44:18.949 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
11:44:18.949 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
11:44:18.952 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: EquipmentAssignmentHistoryApiTest
11:44:18.991 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
11:44:18.992 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
11:44:19.004 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Suite artifact sweep: deleted 0 regions, deactivated 0 storages (storages=true)
11:44:19.112 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
11:44:19.112 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 189.4 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  03:15 min
[INFO] Finished at: 2026-12-17T11:44:19+02:00
[INFO] ------------------------------------------------------------------------
