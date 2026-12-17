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
[INFO] Copying 308 resources from src\test\resources to target\test-classes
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
14:04:44.927 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:04:44.939 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:04:45.026 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:04:45.055 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:04:45.056 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:04:45.056 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:04:45.057 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:04:45.058 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:04:45.059 [main] INFO  com.erp.listeners.TcmReportListener - TCM reporting is disabled
14:04:45.117 [main] INFO  com.erp.tests.BaseTest - 🚀 Starting test suite setup...
14:04:45.118 [main] INFO  com.erp.tests.BaseTest - 📋 Running with profile: dev
14:04:45.118 [main] INFO  com.erp.tests.BaseTest - 📝 Running WITHOUT Testcontainers (using config from properties)
14:04:45.119 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
14:04:45.120 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
14:04:45.128 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:04:50.361 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser initialized (headless Chromium), backend=https://dev.cukerochka.sbs/server
14:04:50.362 [main] INFO  com.erp.utils.auth.AuthService - 🎭 PlaywrightSessionProvider registered in AuthService
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-15T12:04:51.570008Z main ERROR Log4j API could not find a logging provider.
14:04:52.363 [main] INFO  com.erp.tests.BaseTest - 🎭 Playwright session auth enabled — skipping Keycloak token grant
14:04:52.479 [main] INFO  com.erp.tests.BaseTest - ✅ RestAssured configured
14:04:52.723 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite setup completed
14:04:52.816 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: DefectAttachmentsApiTest
14:04:52.818 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: DefectAttachmentsApiTest
14:04:54.065 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:04:54.066 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: vector
14:04:54.067 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: vector
14:04:54.067 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: vector
14:05:01.640 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:05:01.794 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: vector
14:05:01.795 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: vector (JSESSIONID: <redacted>)
14:05:02.739 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:05:04.112 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:05:05.024 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:05:05.059 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:05:05.421 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:05:05.444 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:05:05.760 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:05:05.880 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:05:06.189 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:05:06.417 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:05:06.802 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:05:06.806 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource def-att-2f2f18dc successful (Status: 200)
14:05:07.126 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory/state
14:05:07.134 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:05:08.468 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory/state
14:05:08.471 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:05:08.797 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:05:09.134 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:05:09.137 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:05:09.828 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:05:09.832 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:05:10.294 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory
14:05:10.297 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:05:10.604 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory/state
14:05:10.607 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:05:10.922 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory/state
14:05:10.926 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:05:11.260 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory/state
14:05:11.262 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:05:11.587 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:05:11.906 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:05:11.909 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:05:12.229 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory?size=500
14:05:12.240 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:05:12.612 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory
14:05:12.660 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:05:12.971 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory/state
14:05:12.978 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:05:13.008 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:05:13.186 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-03
14:05:13.550 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16692&size=500
14:05:13.903 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:05:14.229 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory?size=500
14:06:25.833 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:06:27.618 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16692&size=500
14:06:28.603 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:06:29.050 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory?size=500
14:06:29.074 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:06:29.075 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:06:29.081 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:06:29.086 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-08
14:06:29.564 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:06:29.954 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:06:30.265 [pool-3-thread-1] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/779
14:06:30.353 [pool-3-thread-2] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/779
14:06:30.696 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/779?storageId=16692
14:06:30.767 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:06:30.768 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:06:30.773 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:06:30.780 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-07
14:06:31.138 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:06:31.454 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/780?storageId=16692
14:06:31.828 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:06:32.130 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:06:32.607 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/781
14:06:32.831 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/781?storageId=16692
14:06:32.874 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:06:32.875 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:06:32.880 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:06:32.887 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-06
14:07:19.518 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:07:19.866 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/782?storageId=16692
14:07:20.171 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:07:50.095 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/782
14:07:50.431 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/782?storageId=16692
14:07:50.689 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:07:50.732 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:07:50.732 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:07:50.736 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:07:50.742 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-05
14:07:51.104 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:07:51.458 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/783?storageId=16692
14:07:51.768 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:07:52.176 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/783
14:07:52.479 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/783?storageId=16692
14:07:52.760 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:07:52.781 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:07:52.782 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:07:52.786 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:07:52.792 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-10
14:09:11.602 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:09:11.983 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/784?storageId=16692
14:09:12.314 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/784/attachments/784-e957ca3a-b0d0-4941-b14d-429790fea949.pdf
14:09:14.610 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:09:14.610 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:09:14.614 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:09:14.621 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-01
14:09:14.940 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory?size=500
14:09:15.322 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:09:15.711 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/785?storageId=16692
14:09:15.754 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:09:15.754 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:09:15.759 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:09:15.767 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-09
14:10:36.044 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:10:36.412 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/786?storageId=16692
14:10:36.735 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/786?storageId=16692
14:10:37.036 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/786/attachments/786-eda05bf8-107a-4bdc-89b6-c47ef2dcf34c.pdf
14:10:39.823 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:10:39.824 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:10:39.826 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:10:39.830 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-02
14:10:40.182 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16692&size=500
14:10:40.503 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:10:40.823 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory?size=500
14:10:41.241 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:10:41.555 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16692&size=500
14:10:41.888 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:10:42.202 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory?size=500
14:10:42.213 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:10:42.214 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:10:42.216 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:10:42.220 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-11
14:10:42.573 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:10:43.691 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/users
14:10:43.694 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create user successful (Status: 200)
14:10:43.710 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Bootstrapping permanent password for user: autotest-business-unit-owner-2e47d210140c
14:10:45.343 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Keycloak UPDATE_PASSWORD detected — setting permanent password
14:10:46.734 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:10:46.743 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-business-unit-owner-2e47d210140c
14:10:46.743 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-business-unit-owner-2e47d210140c (JSESSIONID: <redacted>)
14:10:46.751 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Permanent password set for user: autotest-business-unit-owner-2e47d210140c
14:10:47.087 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/5172213c-f7e7-4cb3-81d7-ef968119dc8e
14:10:47.415 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/roles
14:10:47.876 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/catalog
14:10:48.752 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/5172213c-f7e7-4cb3-81d7-ef968119dc8e/grants?includeRevoked=false
14:10:49.166 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/users/5172213c-f7e7-4cb3-81d7-ef968119dc8e/grants
14:10:49.479 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/5172213c-f7e7-4cb3-81d7-ef968119dc8e/grants?includeRevoked=false
14:10:49.485 [main] INFO  com.erp.fixtures.UserFixture - Created business actor username=autotest-business-unit-owner-2e47d210140c businessRole=BUSINESS_UNIT_OWNER accessRoles=[Керівник локації] storageIds=[16693]
14:10:49.485 [main] INFO  com.erp.utils.auth.AuthService - 🍪 Requesting new session for user: autotest-business-unit-owner-2e47d210140c
14:10:49.485 [main] INFO  com.erp.utils.auth.AuthService - 🎭 Delegating login to Playwright (headless browser) for user: autotest-business-unit-owner-2e47d210140c
14:10:49.485 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Starting browser-based OAuth2 login for user: autotest-business-unit-owner-2e47d210140c
14:10:51.498 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:10:51.508 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Session verified via /api/v1/users/me for user: autotest-business-unit-owner-2e47d210140c
14:10:51.508 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - ✅ Browser session acquired for user: autotest-business-unit-owner-2e47d210140c (JSESSIONID: <redacted>)
14:10:51.517 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user autotest-business-unit-owner-2e47d210140c
14:10:51.799 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/788?storageId=16692
14:10:52.095 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory?size=500
14:10:52.387 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/788?storageId=16692
14:10:52.691 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/788/attachments/788-a633582a-5649-41ee-94ee-cb8ee8d6dcf3.pdf
14:10:52.982 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/defects/788
14:10:53.281 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/788?storageId=16692
14:10:53.586 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory?size=500
14:10:53.594 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:10:53.595 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:10:53.599 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:10:53.607 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-API-04
14:10:55.248 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16692&size=500
14:10:55.603 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:10:55.898 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory?size=500
14:10:56.303 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:10:56.715 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16692&size=500
14:10:57.052 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=500
14:10:57.359 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory?size=500
14:10:57.377 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:10:57.378 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:10:57.736 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16692&size=500
14:10:58.092 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/789?storageId=16692
14:10:58.405 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/789?storageId=16692
14:10:58.727 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/788?storageId=16692
14:10:59.015 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/788?storageId=16692
14:10:59.330 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/787?storageId=16692
14:10:59.607 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/787?storageId=16692
14:10:59.976 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/786?storageId=16692
14:11:00.267 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/786?storageId=16692
14:11:00.715 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/785?storageId=16692
14:11:00.998 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/785?storageId=16692
14:11:01.385 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/784?storageId=16692
14:11:01.813 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/784?storageId=16692
14:11:02.150 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/783?storageId=16692
14:11:02.463 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/783?storageId=16692
14:11:02.820 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/782?storageId=16692
14:11:03.124 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/782?storageId=16692
14:11:03.482 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/781?storageId=16692
14:11:03.764 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/781?storageId=16692
14:11:04.111 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/780?storageId=16692
14:11:04.397 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/780?storageId=16692
14:11:04.766 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/779?storageId=16692
14:11:05.056 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/779?storageId=16692
14:11:05.409 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory?size=1000&size=500&page=0
14:11:05.411 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:11:05.735 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory/state
14:11:05.737 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:06.063 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory/state
14:11:06.065 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:06.387 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:11:06.694 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:11:06.696 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:11:07.078 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory
14:11:07.080 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:11:07.395 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693/inventory/state
14:11:07.398 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:07.408 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16693
14:11:07.729 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16693
14:11:08.033 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693
14:11:08.037 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16693 successful (Status: 200)
14:11:08.363 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory?size=1000&size=500&page=0
14:11:08.366 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:11:08.686 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory/state
14:11:08.688 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:08.991 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory/state
14:11:08.993 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:09.333 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:11:09.654 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:11:09.656 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:11:10.036 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory
14:11:10.038 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:11:10.354 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692/inventory/state
14:11:10.357 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:10.364 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16692
14:11:10.726 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16692
14:11:11.026 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692
14:11:11.078 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16692 successful (Status: 200)
14:11:11.380 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16691/inventory?size=1000&size=500&page=0
14:11:11.382 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:11:11.694 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16692
14:11:11.697 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16692 successful (Status: 200)
14:11:11.999 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16693
14:11:12.001 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16693 successful (Status: 200)
14:11:12.306 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16691
14:11:12.594 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16691
14:11:12.596 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16691 successful (Status: 200)
14:11:13.053 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18121
14:11:13.379 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/access/users/5172213c-f7e7-4cb3-81d7-ef968119dc8e/grants?includeRevoked=false
14:11:13.825 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/access/grants/6794/revoke
14:11:13.827 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Revoke access grant 6794 successful (Status: 200)
14:11:14.237 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/5172213c-f7e7-4cb3-81d7-ef968119dc8e
14:11:14.239 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get user by id successful (Status: 200)
14:11:14.802 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/users/5172213c-f7e7-4cb3-81d7-ef968119dc8e
14:11:14.805 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update user successful (Status: 200)
14:11:14.817 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: DefectAttachmentsApiTest
14:11:14.905 [main] INFO  com.erp.tests.BaseTest - 📦 Setting up test class: DefectAttachmentsUiTest
14:11:14.905 [main] INFO  com.erp.tests.BaseTest - Initializing Base Test Context for: DefectAttachmentsUiTest
14:11:14.905 [main] INFO  com.erp.tests.ui.BaseUITest - Setting up UI test context for: DefectAttachmentsUiTest
14:11:14.911 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext created for: DefectAttachmentsUiTest
14:11:14.913 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: ADMIN (vector)
14:11:15.570 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/users/me
14:11:16.030 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:11:16.047 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:11:16.381 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:11:16.400 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:11:16.903 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages
14:11:16.919 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:11:17.201 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/measurement-unit
14:11:17.227 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Measurement units ready. Total: 21
14:11:17.639 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/resources/categories
14:11:17.756 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Resource category ready. Using categoryId: 1
14:11:18.117 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/resources
14:11:18.121 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create isolated resource def-att-0dfdb670 successful (Status: 200)
14:11:18.547 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16695/inventory/state
14:11:18.549 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:18.846 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16695/inventory/state
14:11:18.849 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:19.276 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:11:19.647 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:11:19.649 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:11:20.077 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16695/inventory?size=500
14:11:20.079 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:11:20.471 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16695/inventory
14:11:20.474 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:11:20.891 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16695/inventory/state
14:11:20.894 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:21.187 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16696/inventory/state
14:11:21.190 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:21.609 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16696/inventory/state
14:11:21.611 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:21.916 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:11:22.401 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:11:22.403 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:11:22.707 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16696/inventory?size=500
14:11:22.709 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:11:23.180 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16696/inventory
14:11:23.233 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:11:23.535 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16696/inventory/state
14:11:23.537 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:11:23.544 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:11:23.652 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-10
14:11:23.655 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
14:11:26.061 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-10 — long attachment badge
14:11:26.438 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-10 - failure
14:11:26.452 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:11:26.452 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:11:26.456 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:11:26.563 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-06
14:11:26.564 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
14:11:30.006 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-06 — ready to save three formats
14:11:30.737 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/790?storageId=16695
14:11:31.214 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/790/attachments/790-6cd3d7ba-ed00-4067-b718-6d2c47a82ea3.pdf
14:11:31.502 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/790/attachments/790-d59189c9-39b0-4f8d-b585-11b361817c8c.png
14:11:31.908 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/790/attachments/790-b5757312-96c7-4e80-bc66-91811771ac84.jpg
14:11:32.052 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-06 - final state
14:11:32.069 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:11:32.069 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:11:32.074 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:11:32.251 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-03
14:11:32.252 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
14:11:33.919 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-03 — drop at capacity
14:11:34.238 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-03 - final state
14:11:34.249 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:11:34.249 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:11:34.253 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:11:34.383 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-09
14:11:34.797 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:11:34.845 [main] INFO  com.erp.pages.BasePage - Navigating to [Редагування запису браку 791]: https://dev.cukerochka.sbs/defects/update/791
14:11:37.155 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-09 — stored attachments in edit
14:11:42.310 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-09 - failure
14:11:42.321 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:11:42.321 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:11:42.324 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:11:42.442 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-12
14:11:42.984 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:11:43.019 [main] INFO  com.erp.pages.BasePage - Navigating to [Редагування запису браку 792]: https://dev.cukerochka.sbs/defects/update/792
14:11:45.088 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-12 — five stored files
14:11:45.324 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-12 - failure
14:11:45.337 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:11:45.338 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:11:45.341 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:11:45.458 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-01
14:11:45.459 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
14:11:47.092 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-01 — empty block
14:11:47.441 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-01 - failure
14:11:47.454 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:11:47.454 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:11:47.458 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:11:47.587 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-08
14:11:47.965 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:11:48.166 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-08 - failure
14:11:48.185 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:11:48.185 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:11:48.189 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:11:48.376 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-02
14:11:48.377 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
14:11:50.372 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-02 — first five retained
14:11:51.091 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-02 - final state
14:11:51.101 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:11:51.101 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:11:51.105 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:11:51.245 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-05
14:11:51.604 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:11:51.643 [main] INFO  com.erp.pages.BasePage - Navigating to [Редагування запису браку 794]: https://dev.cukerochka.sbs/defects/update/794
14:11:58.868 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-05 - failure
14:11:58.880 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:11:58.880 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:11:58.884 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:11:59.028 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-11
14:11:59.378 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:11:59.559 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-11 - failure
14:11:59.571 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:11:59.572 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:11:59.575 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:11:59.718 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-07
14:12:00.097 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/defects
14:12:00.317 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-07 - failure
14:12:00.334 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:12:00.334 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:12:00.339 [main] INFO  com.erp.tests.BaseTest - ▶️  Starting test method
14:12:00.507 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-DEF-ATT-UI-04
14:12:00.508 [main] INFO  com.erp.pages.BasePage - Navigating to [Новий запис браку (/defects/create)]: https://dev.cukerochka.sbs/defects/create
14:12:02.533 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-04 — unsupported formats
14:12:02.731 [main] INFO  c.e.utils.helpers.AllureScreenshots - Screenshot attached to Allure test case: TC-DEF-ATT-UI-04 - failure
14:12:02.755 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up after test method
14:12:02.756 [main] INFO  com.erp.tests.BaseTest - ✅ Test method completed
14:12:03.060 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects?storageIds=16695&size=500
14:12:03.411 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/790?storageId=16695
14:12:03.699 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/790?storageId=16695
14:12:04.032 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/796?storageId=16695
14:12:04.313 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/796?storageId=16695
14:12:04.650 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/795?storageId=16695
14:12:04.940 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/795?storageId=16695
14:12:05.269 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/794?storageId=16695
14:12:05.544 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/794?storageId=16695
14:12:05.875 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/793?storageId=16695
14:12:06.175 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/793?storageId=16695
14:12:06.502 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/792?storageId=16695
14:12:06.812 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/792?storageId=16695
14:12:07.149 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/defects/791?storageId=16695
14:12:07.442 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/defects/791?storageId=16695
14:12:07.754 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16696/inventory?size=1000&size=500&page=0
14:12:07.756 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:12:08.093 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16696/inventory/state
14:12:08.097 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:12:08.410 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16696/inventory/state
14:12:08.413 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:12:08.729 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:12:08.953 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:12:08.956 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:12:09.387 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16696/inventory
14:12:09.390 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:12:09.680 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16696/inventory/state
14:12:09.682 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:12:09.692 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16696
14:12:10.000 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16696
14:12:10.297 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16696
14:12:10.299 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16696 successful (Status: 200)
14:12:10.604 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16695/inventory?size=1000&size=500&page=0
14:12:10.606 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:12:10.982 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16695/inventory/state
14:12:10.984 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:12:11.290 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16695/inventory/state
14:12:11.292 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:12:11.590 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:12:11.900 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/inventory
14:12:11.902 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT open inventory session successful (Status: 200)
14:12:12.226 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT https://dev.cukerochka.sbs/server/api/v1/storages/16695/inventory
14:12:12.277 [main] INFO  com.erp.fixtures.BaseFixture - ✅ PUT conduct inventory successful (Status: 200)
14:12:12.575 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16695/inventory/state
14:12:12.578 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET inventory process state successful (Status: 200)
14:12:12.586 [main] INFO  com.erp.fixtures.InventoryFixture - Cleared leftover inventory on storage id=16695
14:12:12.878 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16695
14:12:13.180 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16695
14:12:13.185 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16695 successful (Status: 200)
14:12:13.495 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16694/inventory?size=1000&size=500&page=0
14:12:13.497 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:12:13.901 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16695
14:12:13.903 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16695 successful (Status: 200)
14:12:14.196 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16696
14:12:14.198 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16696 successful (Status: 200)
14:12:14.507 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/storages/16694
14:12:14.786 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - GET https://dev.cukerochka.sbs/server/api/v1/storages/16694
14:12:14.789 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Get storage by id 16694 successful (Status: 200)
14:12:15.127 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - DELETE https://dev.cukerochka.sbs/server/api/v1/resources/18122
14:12:15.141 [main] INFO  com.erp.tests.ui.BaseUITest - BrowserContext closed for: DefectAttachmentsUiTest
14:12:15.141 [main] INFO  com.erp.tests.BaseTest - 🧹 Cleaning up test class: DefectAttachmentsUiTest
14:12:15.183 [main] INFO  com.erp.tests.BaseTest - 🧹 Starting test suite cleanup...
14:12:15.184 [main] INFO  com.erp.tests.BaseTest - 🧹 Artifact sweep after suite (storages=true)...
14:12:15.328 [main] INFO  c.erp.fixtures.TestArtifactCleanup - Skipping suite artifact sweep (-Dsuite.artifact.sweep=false)
14:12:15.493 [main] INFO  c.e.u.auth.PlaywrightSessionProvider - 🎭 Playwright browser closed
14:12:15.493 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[ERROR] Tests run: 25, Failures: 18, Errors: 0, Skipped: 0, Time elapsed: 454.6 s <<< FAILURE! -- in TestSuite
[ERROR] com.erp.tests.functional.defect.DefectAttachmentsApiTest.concurrentAppendCannotExceedFive -- Time elapsed: 1.683 s <<< FAILURE!
java.lang.AssertionError: 

Expected size: 5 but was: 6 in:
[{"name"="???-0.pdf", "url"="/defects/779/attachments/779-96389d03-72a2-4c63-b1bf-fae133d02b91.pdf"},
    {"name"="???-1.pdf", "url"="/defects/779/attachments/779-7e112f9b-c25c-4dcd-aa6f-845197059c1e.pdf"},
    {"name"="???-2.pdf", "url"="/defects/779/attachments/779-9f484ef6-1c1a-4e79-b1ef-edebbfc93a4b.pdf"},
    {"name"="???-3.pdf", "url"="/defects/779/attachments/779-efd566b5-3905-4786-8e9d-a1bae56def27.pdf"},
    {"name"="race-0.pdf", "url"="/defects/779/attachments/779-1ce29a22-62a0-435e-b04a-a3639dfc238e.pdf"},
    {"name"="race-1.pdf", "url"="/defects/779/attachments/779-25264a66-0653-4a8e-9951-1d70b86f5fd0.pdf"}]
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.concurrentAppendCannotExceedFive(DefectAttachmentsApiTest.java:122)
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

[ERROR] com.erp.tests.functional.defect.DefectAttachmentsApiTest.editCanAppendWithoutChangingStockOrSibling -- Time elapsed: 2.096 s <<< FAILURE!
org.opentest4j.AssertionFailedError: 

Expecting actual:
  ["???-0.pdf", "added.pdf"]
to contain exactly (and in same order):
  ["акт-0.pdf", "added.pdf"]
but some elements were not found:
  ["акт-0.pdf"]
and others were not expected:
  ["???-0.pdf"]

	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.editCanAppendWithoutChangingStockOrSibling(DefectAttachmentsApiTest.java:95)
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

[ERROR] com.erp.tests.functional.defect.DefectAttachmentsApiTest.editIncludesExistingBytes -- Time elapsed: 77.85 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (3 failures)
-- failure 1 --
[{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"},{"url":"/defects/782/attachments/782-af959ff9-87d3-4c07-8690-035ed830fd97.pdf","name":"new.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:185)
-- failure 2 --
expected: "{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"}]}"
 but was: "{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"},{"url":"/defects/782/attachments/782-af959ff9-87d3-4c07-8690-035ed830fd97.pdf","name":"new.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:186)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":11}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":13}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:187)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectUpdate$0(DefectAttachmentsApiTest.java:184)
	at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
	at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
	at io.qameta.allure.Allure.step(Allure.java:181)
	at io.qameta.allure.Allure.step(Allure.java:125)
	at io.qameta.allure.Allure.step(Allure.java:112)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectUpdate(DefectAttachmentsApiTest.java:180)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.editIncludesExistingBytes(DefectAttachmentsApiTest.java:84)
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

[ERROR] com.erp.tests.functional.defect.DefectAttachmentsApiTest.editIncludesExistingCount -- Time elapsed: 2.041 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (3 failures)
-- failure 1 --
[{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"},{"url":"/defects/783/attachments/783-cd04fcc9-ceff-4dc6-8b84-574ce2e3248b.pdf","name":"fifth.pdf"},{"url":"/defects/783/attachments/783-fdb0f8ee-5a20-4ec1-91c5-d06eca01aefe.pdf","name":"sixth.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:185)
-- failure 2 --
expected: "{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"}]}"
 but was: "{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"},{"url":"/defects/783/attachments/783-cd04fcc9-ceff-4dc6-8b84-574ce2e3248b.pdf","name":"fifth.pdf"},{"url":"/defects/783/attachments/783-fdb0f8ee-5a20-4ec1-91c5-d06eca01aefe.pdf","name":"sixth.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:186)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":14}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":16}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:187)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectUpdate$0(DefectAttachmentsApiTest.java:184)
	at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
	at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
	at io.qameta.allure.Allure.step(Allure.java:181)
	at io.qameta.allure.Allure.step(Allure.java:125)
	at io.qameta.allure.Allure.step(Allure.java:112)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectUpdate(DefectAttachmentsApiTest.java:180)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.editIncludesExistingCount(DefectAttachmentsApiTest.java:77)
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

[ERROR] com.erp.tests.functional.defect.DefectAttachmentsApiTest.fiveFilesPersistAndDownloadUnchanged -- Time elapsed: 1.135 s <<< FAILURE!
org.opentest4j.AssertionFailedError: 

Expecting actual:
  ["???-0.pdf", "???-1.pdf", "???-2.pdf", "???-3.pdf", "???-4.pdf"]
to contain exactly (and in same order):
  ["акт-0.pdf", "акт-1.pdf", "акт-2.pdf", "акт-3.pdf", "акт-4.pdf"]
but some elements were not found:
  ["акт-0.pdf", "акт-1.pdf", "акт-2.pdf", "акт-3.pdf", "акт-4.pdf"]
and others were not expected:
  ["???-0.pdf", "???-1.pdf", "???-2.pdf", "???-3.pdf", "???-4.pdf"]

	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$fiveFilesPersistAndDownloadUnchanged$0(DefectAttachmentsApiTest.java:46)
	at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
	at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
	at io.qameta.allure.Allure.step(Allure.java:181)
	at io.qameta.allure.Allure.step(Allure.java:125)
	at io.qameta.allure.Allure.step(Allure.java:112)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.fiveFilesPersistAndDownloadUnchanged(DefectAttachmentsApiTest.java:41)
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

[ERROR] com.erp.tests.functional.defect.DefectAttachmentsApiTest.sixFilesAreRejectedAtomically -- Time elapsed: 2.384 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (3 failures)
-- failure 1 --
[{"id":787,"date":"2026-12-15","storage":{"id":16692,"name":null},"resource":{"id":18121,"name":null},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/787/attachments/787-799ab00b-cb45-47ca-9917-db013525e54b.pdf","name":"???-0.pdf"},{"url":"/defects/787/attachments/787-111b53ab-ca6b-44ce-9fde-e1eb6c4117b8.pdf","name":"???-1.pdf"},{"url":"/defects/787/attachments/787-b752c1fa-8ebe-47b0-b395-9bf281836b25.pdf","name":"???-2.pdf"},{"url":"/defects/787/attachments/787-2ce17ca5-9ffd-439d-955c-7f51dde0f2c8.pdf","name":"???-3.pdf"},{"url":"/defects/787/attachments/787-46f30248-e983-4673-8d8a-86e773921942.pdf","name":"???-4.pdf"},{"url":"/defects/787/attachments/787-8ec18382-4d36-4ce9-859d-677eb9126902.pdf","name":"???-5.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:171)
-- failure 2 --
expected: [786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
 but was: [787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:172)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":92.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":19}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":91.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":20}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:173)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectCreate$0(DefectAttachmentsApiTest.java:170)
	at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
	at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
	at io.qameta.allure.Allure.step(Allure.java:181)
	at io.qameta.allure.Allure.step(Allure.java:125)
	at io.qameta.allure.Allure.step(Allure.java:112)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectCreate(DefectAttachmentsApiTest.java:164)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.sixFilesAreRejectedAtomically(DefectAttachmentsApiTest.java:54)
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

[ERROR] com.erp.tests.functional.defect.DefectAttachmentsApiTest.unsupportedFormatIsRejectedAtomically -- Time elapsed: 3.773 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (3 failures)
-- failure 1 --
[{"id":789,"date":"2026-12-15","storage":{"id":16692,"name":null},"resource":{"id":18121,"name":null},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/789/attachments/789-7002eddd-c792-4d40-8220-6a2263eb2652.xlsx","name":"unsupported.xlsx"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:171)
-- failure 2 --
expected: [788L, 787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
 but was: [789L, 788L, 787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:172)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":90.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":21}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":89.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":22}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:173)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectCreate$0(DefectAttachmentsApiTest.java:170)
	at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
	at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
	at io.qameta.allure.Allure.step(Allure.java:181)
	at io.qameta.allure.Allure.step(Allure.java:125)
	at io.qameta.allure.Allure.step(Allure.java:112)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectCreate(DefectAttachmentsApiTest.java:164)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.unsupportedFormatIsRejectedAtomically(DefectAttachmentsApiTest.java:68)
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

[ERROR] com.erp.tests.functional.defect.DefectAttachmentsApiTest.cleanupAttachments -- Time elapsed: 21.21 s <<< FAILURE!
java.lang.IllegalStateException: Attachment fixture cleanup incomplete
	at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:145)
	at com.erp.tests.functional.defect.DefectAttachmentsApiTest.cleanupAttachments(DefectAttachmentsApiTest.java:34)
	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
	at java.base/java.lang.reflect.Method.invoke(Method.java:565)
	at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
	at org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)
	at org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)
	at org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)
	at org.testng.internal.invokers.TestMethodWorker.invokeAfterClassConfigurations(TestMethodWorker.java:238)
	at org.testng.internal.invokers.TestMethodWorker.invokeAfterClassMethods(TestMethodWorker.java:223)
	at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:137)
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
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.badgesShowTypeAndFullNameWithoutProgress -- Time elapsed: 2.791 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "дуже-довга-назва-документа-для-перевірки-обрізання-дуже-довга-назва-документа-для-перевірки-обрізання-.pdf"
to contain:
  "PDF" 
at DefectAttachmentsUiTest.lambda$badgesShowTypeAndFullNameWithoutProgress$0(DefectAttachmentsUiTest.java:187)
	at com.erp.tests.ui.DefectAttachmentsUiTest.badgesShowTypeAndFullNameWithoutProgress(DefectAttachmentsUiTest.java:185)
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

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.editCanRemoveStoredAttachmentAndAddAnother -- Time elapsed: 7.932 s <<< FAILURE!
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
	at com.erp.tests.ui.DefectAttachmentsUiTest.editCanRemoveStoredAttachmentAndAddAnother(DefectAttachmentsUiTest.java:222)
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

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.editCountsStoredFilesTowardCapacity -- Time elapsed: 2.892 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (2 failures)
-- failure 1 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.lambda$editCountsStoredFilesTowardCapacity$0(DefectAttachmentsUiTest.java:212)
-- failure 2 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-0dfdb670-loc_1797336676051_T3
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
def-att-0dfdb670-loc_1797336676051_T3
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
ЗБЕРЕЖЕНІ ВКЛАДЕННЯ
???-0.pdf
???-1.pdf
???-2.pdf
???-3.pdf
???-4.pdf
Документи
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Скасувати
Зберегти зміни"
to contain:
  "Файлів: 5 з 5" 
at DefectAttachmentsUiTest.lambda$editCountsStoredFilesTowardCapacity$0(DefectAttachmentsUiTest.java:213)
	at com.erp.tests.ui.DefectAttachmentsUiTest.editCountsStoredFilesTowardCapacity(DefectAttachmentsUiTest.java:211)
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

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.emptyCounterAndLimitHintAreAlwaysVisible -- Time elapsed: 1.990 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (2 failures)
-- failure 1 --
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
Доступ
def-att-0dfdb670-loc_1797336676051_T3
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
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  ["Файлів: 0 з 5", "Разом: 0 з 50 МБ"]
but could not find:
  ["Файлів: 0 з 5", "Разом: 0 з 50 МБ"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:45)
-- failure 2 --
Expecting actual:
  "[]"
to contain:
  ["5", "50", "PDF", "JPG", "PNG"]
but could not find:
  ["5", "50", "PDF", "JPG", "PNG"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:49)
	at com.erp.tests.ui.DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:50)
	at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
	at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
	at io.qameta.allure.Allure.step(Allure.java:181)
	at io.qameta.allure.Allure.step(Allure.java:125)
	at io.qameta.allure.Allure.step(Allure.java:112)
	at com.erp.tests.ui.DefectAttachmentsUiTest.emptyCounterAndLimitHintAreAlwaysVisible(DefectAttachmentsUiTest.java:41)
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

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip -- Time elapsed: 0.591 s <<< FAILURE!
java.lang.NoClassDefFoundError: com/erp/pages/DefectsPage
	at com.erp.tests.ui.DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:146)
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
Caused by: java.lang.ClassNotFoundException: com.erp.pages.DefectsPage
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:580)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:490)
	... 31 more

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved -- Time elapsed: 7.629 s <<< FAILURE!
org.opentest4j.AssertionFailedError: 
Locator expected to be enabled
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти").setExact(true))
	at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)
	at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)
	at com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)
	at com.microsoft.playwright.impl.LocatorAssertionsImpl.isEnabled(LocatorAssertionsImpl.java:413)
	at com.microsoft.playwright.assertions.LocatorAssertions.isEnabled(LocatorAssertions.java:703)
	at com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:96)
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

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.rowWithoutFilesHasEmptyFirstCell -- Time elapsed: 0.539 s <<< FAILURE!
java.lang.NoClassDefFoundError: com/erp/pages/DefectsPage
	at com.erp.tests.ui.DefectAttachmentsUiTest.rowWithoutFilesHasEmptyFirstCell(DefectAttachmentsUiTest.java:197)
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
Caused by: java.lang.ClassNotFoundException: com.erp.pages.DefectsPage
	... 31 more

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.singleFileClickImmediatelyDownloads -- Time elapsed: 0.610 s <<< FAILURE!
java.lang.NoClassDefFoundError: com/erp/pages/DefectsPage
	at com.erp.tests.ui.DefectAttachmentsUiTest.singleFileClickImmediatelyDownloads(DefectAttachmentsUiTest.java:135)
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
Caused by: java.lang.ClassNotFoundException: com.erp.pages.DefectsPage
	... 31 more

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.unsupportedFilesAreNotAdded -- Time elapsed: 2.231 s <<< FAILURE!
org.assertj.core.error.AssertJMultipleFailuresError: 

Multiple Failures (2 failures)
-- failure 1 --
expected: 0
 but was: 1
at DefectAttachmentsUiTest.lambda$unsupportedFilesAreNotAdded$0(DefectAttachmentsUiTest.java:86)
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
def-att-0dfdb670-loc_1797336676051_T3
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
unsupported.xlsx
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Формат не підтримується: unsupported.txt
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  ["Формат не підтримується: unsupported.txt",
    "Формат не підтримується: unsupported.xlsx"]
but could not find:
  ["Формат не підтримується: unsupported.xlsx"]
 
at DefectAttachmentsUiTest.lambda$unsupportedFilesAreNotAdded$0(DefectAttachmentsUiTest.java:87)
	at com.erp.tests.ui.DefectAttachmentsUiTest.unsupportedFilesAreNotAdded(DefectAttachmentsUiTest.java:85)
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

[ERROR] com.erp.tests.ui.DefectAttachmentsUiTest.cleanupAttachments -- Time elapsed: 14.63 s <<< FAILURE!
java.lang.IllegalStateException: Attachment fixture cleanup incomplete
	at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:145)
	at com.erp.tests.ui.DefectAttachmentsUiTest.cleanupAttachments(DefectAttachmentsUiTest.java:37)
	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
	at java.base/java.lang.reflect.Method.invoke(Method.java:565)
	at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
	at org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)
	at org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)
	at org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)
	at org.testng.internal.invokers.TestMethodWorker.invokeAfterClassConfigurations(TestMethodWorker.java:238)
	at org.testng.internal.invokers.TestMethodWorker.invokeAfterClassMethods(TestMethodWorker.java:223)
	at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:137)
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
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more
	Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

		at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
		at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
		at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
		... 30 more

[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Failures: 
[ERROR]   DefectAttachmentsApiTest.cleanupAttachments:34 » IllegalState Attachment fixture cleanup incomplete
[ERROR]   DefectAttachmentsApiTest.concurrentAppendCannotExceedFive:122 
Expected size: 5 but was: 6 in:
[{"name"="???-0.pdf", "url"="/defects/779/attachments/779-96389d03-72a2-4c63-b1bf-fae133d02b91.pdf"},
    {"name"="???-1.pdf", "url"="/defects/779/attachments/779-7e112f9b-c25c-4dcd-aa6f-845197059c1e.pdf"},
    {"name"="???-2.pdf", "url"="/defects/779/attachments/779-9f484ef6-1c1a-4e79-b1ef-edebbfc93a4b.pdf"},
    {"name"="???-3.pdf", "url"="/defects/779/attachments/779-efd566b5-3905-4786-8e9d-a1bae56def27.pdf"},
    {"name"="race-0.pdf", "url"="/defects/779/attachments/779-1ce29a22-62a0-435e-b04a-a3639dfc238e.pdf"},
    {"name"="race-1.pdf", "url"="/defects/779/attachments/779-25264a66-0653-4a8e-9951-1d70b86f5fd0.pdf"}]
[ERROR]   DefectAttachmentsApiTest.editCanAppendWithoutChangingStockOrSibling:95 
Expecting actual:
  ["???-0.pdf", "added.pdf"]
to contain exactly (and in same order):
  ["акт-0.pdf", "added.pdf"]
but some elements were not found:
  ["акт-0.pdf"]
and others were not expected:
  ["???-0.pdf"]

[ERROR]   DefectAttachmentsApiTest.editIncludesExistingBytes:84->rejectUpdate:180->lambda$rejectUpdate$0:184 
Multiple Failures (3 failures)
-- failure 1 --
[{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"},{"url":"/defects/782/attachments/782-af959ff9-87d3-4c07-8690-035ed830fd97.pdf","name":"new.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:185)
-- failure 2 --
expected: "{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"}]}"
 but was: "{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"},{"url":"/defects/782/attachments/782-af959ff9-87d3-4c07-8690-035ed830fd97.pdf","name":"new.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:186)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":11}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":13}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:187)
[ERROR]   DefectAttachmentsApiTest.editIncludesExistingCount:77->rejectUpdate:180->lambda$rejectUpdate$0:184 
Multiple Failures (3 failures)
-- failure 1 --
[{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"},{"url":"/defects/783/attachments/783-cd04fcc9-ceff-4dc6-8b84-574ce2e3248b.pdf","name":"fifth.pdf"},{"url":"/defects/783/attachments/783-fdb0f8ee-5a20-4ec1-91c5-d06eca01aefe.pdf","name":"sixth.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:185)
-- failure 2 --
expected: "{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"}]}"
 but was: "{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"},{"url":"/defects/783/attachments/783-cd04fcc9-ceff-4dc6-8b84-574ce2e3248b.pdf","name":"fifth.pdf"},{"url":"/defects/783/attachments/783-fdb0f8ee-5a20-4ec1-91c5-d06eca01aefe.pdf","name":"sixth.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:186)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":14}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":16}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:187)
[ERROR]   DefectAttachmentsApiTest.fiveFilesPersistAndDownloadUnchanged:41->lambda$fiveFilesPersistAndDownloadUnchanged$0:46 
Expecting actual:
  ["???-0.pdf", "???-1.pdf", "???-2.pdf", "???-3.pdf", "???-4.pdf"]
to contain exactly (and in same order):
  ["акт-0.pdf", "акт-1.pdf", "акт-2.pdf", "акт-3.pdf", "акт-4.pdf"]
but some elements were not found:
  ["акт-0.pdf", "акт-1.pdf", "акт-2.pdf", "акт-3.pdf", "акт-4.pdf"]
and others were not expected:
  ["???-0.pdf", "???-1.pdf", "???-2.pdf", "???-3.pdf", "???-4.pdf"]

[ERROR]   DefectAttachmentsApiTest.sixFilesAreRejectedAtomically:54->rejectCreate:164->lambda$rejectCreate$0:170 
Multiple Failures (3 failures)
-- failure 1 --
[{"id":787,"date":"2026-12-15","storage":{"id":16692,"name":null},"resource":{"id":18121,"name":null},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/787/attachments/787-799ab00b-cb45-47ca-9917-db013525e54b.pdf","name":"???-0.pdf"},{"url":"/defects/787/attachments/787-111b53ab-ca6b-44ce-9fde-e1eb6c4117b8.pdf","name":"???-1.pdf"},{"url":"/defects/787/attachments/787-b752c1fa-8ebe-47b0-b395-9bf281836b25.pdf","name":"???-2.pdf"},{"url":"/defects/787/attachments/787-2ce17ca5-9ffd-439d-955c-7f51dde0f2c8.pdf","name":"???-3.pdf"},{"url":"/defects/787/attachments/787-46f30248-e983-4673-8d8a-86e773921942.pdf","name":"???-4.pdf"},{"url":"/defects/787/attachments/787-8ec18382-4d36-4ce9-859d-677eb9126902.pdf","name":"???-5.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:171)
-- failure 2 --
expected: [786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
 but was: [787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:172)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":92.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":19}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":91.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":20}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:173)
[ERROR]   DefectAttachmentsApiTest.unsupportedFormatIsRejectedAtomically:68->rejectCreate:164->lambda$rejectCreate$0:170 
Multiple Failures (3 failures)
-- failure 1 --
[{"id":789,"date":"2026-12-15","storage":{"id":16692,"name":null},"resource":{"id":18121,"name":null},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/789/attachments/789-7002eddd-c792-4d40-8220-6a2263eb2652.xlsx","name":"unsupported.xlsx"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:171)
-- failure 2 --
expected: [788L, 787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
 but was: [789L, 788L, 787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:172)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":90.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":21}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":89.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":22}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:173)
[ERROR]   DefectAttachmentsUiTest.badgesShowTypeAndFullNameWithoutProgress:185 
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "дуже-довга-назва-документа-для-перевірки-обрізання-дуже-довга-назва-документа-для-перевірки-обрізання-.pdf"
to contain:
  "PDF" 
at DefectAttachmentsUiTest.lambda$badgesShowTypeAndFullNameWithoutProgress$0(DefectAttachmentsUiTest.java:187)
[ERROR]   DefectAttachmentsUiTest.cleanupAttachments:37 » IllegalState Attachment fixture cleanup incomplete
[ERROR]   DefectAttachmentsUiTest.editCanRemoveStoredAttachmentAndAddAnother:222 Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Прибрати акт-0.pdf").setExact(true))
[ERROR]   DefectAttachmentsUiTest.editCountsStoredFilesTowardCapacity:211 
Multiple Failures (2 failures)
-- failure 1 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.lambda$editCountsStoredFilesTowardCapacity$0(DefectAttachmentsUiTest.java:212)
-- failure 2 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-0dfdb670-loc_1797336676051_T3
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
def-att-0dfdb670-loc_1797336676051_T3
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
ЗБЕРЕЖЕНІ ВКЛАДЕННЯ
???-0.pdf
???-1.pdf
???-2.pdf
???-3.pdf
???-4.pdf
Документи
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Скасувати
Зберегти зміни"
to contain:
  "Файлів: 5 з 5" 
at DefectAttachmentsUiTest.lambda$editCountsStoredFilesTowardCapacity$0(DefectAttachmentsUiTest.java:213)
[ERROR]   DefectAttachmentsUiTest.emptyCounterAndLimitHintAreAlwaysVisible:41->lambda$emptyCounterAndLimitHintAreAlwaysVisible$0:50 
Multiple Failures (2 failures)
-- failure 1 --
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
Доступ
def-att-0dfdb670-loc_1797336676051_T3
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
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  ["Файлів: 0 з 5", "Разом: 0 з 50 МБ"]
but could not find:
  ["Файлів: 0 з 5", "Разом: 0 з 50 МБ"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:45)
-- failure 2 --
Expecting actual:
  "[]"
to contain:
  ["5", "50", "PDF", "JPG", "PNG"]
but could not find:
  ["5", "50", "PDF", "JPG", "PNG"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:49)
[ERROR]   DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip:146 NoClassDefFound com/erp/pages/DefectsPage
[ERROR]   DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved:96 Locator expected to be enabled
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти").setExact(true))
[ERROR]   DefectAttachmentsUiTest.rowWithoutFilesHasEmptyFirstCell:197 NoClassDefFound com/erp/pages/DefectsPage
[ERROR]   DefectAttachmentsUiTest.singleFileClickImmediatelyDownloads:135 NoClassDefFound com/erp/pages/DefectsPage
[ERROR]   DefectAttachmentsUiTest.unsupportedFilesAreNotAdded:85 
Multiple Failures (2 failures)
-- failure 1 --
expected: 0
 but was: 1
at DefectAttachmentsUiTest.lambda$unsupportedFilesAreNotAdded$0(DefectAttachmentsUiTest.java:86)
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
def-att-0dfdb670-loc_1797336676051_T3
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
unsupported.xlsx
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Формат не підтримується: unsupported.txt
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  ["Формат не підтримується: unsupported.txt",
    "Формат не підтримується: unsupported.xlsx"]
but could not find:
  ["Формат не підтримується: unsupported.xlsx"]
 
at DefectAttachmentsUiTest.lambda$unsupportedFilesAreNotAdded$0(DefectAttachmentsUiTest.java:87)
[INFO] 
[ERROR] Tests run: 25, Failures: 18, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  07:42 min
[INFO] Finished at: 2026-12-15T14:12:16+02:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.2:test (default-test) on project erp-test: There are test failures.
[ERROR] 
[ERROR] See C:\Users\gigam\IdeaProjects\erp-auto-test\target\defect-attachments-run-01\surefire for the individual test results.
[ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
