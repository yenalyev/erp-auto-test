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
[INFO] Compiling 708 source files with javac [debug parameters target 21] to target\classes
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
[INFO] Copying 315 resources from src\test\resources to target\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 528 source files with javac [debug parameters target 21] to target\test-classes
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
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-17T09:39:36.091421300Z main ERROR Log4j API could not find a logging provider.
11:39:36.419 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:39:36.432 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:39:36.512 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:36.535 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:39:36.536 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:39:36.536 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:39:36.537 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
11:39:36.538 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:37.982 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-18330940339957708600\results.jsonl
11:39:38.176 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:39:38.178 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:39:38.181 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:38.182 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55293
11:39:38.183 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55293
11:39:38.183 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:39:38.183 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:39:38.184 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:40.114 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/echo
11:39:41.162 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/slow
11:39:41.378 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/echo
11:39:42.403 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/slow
11:39:42.448 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55293/echo
11:39:43.470 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55293/slow
11:39:43.501 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/echo
11:39:44.528 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/slow
11:39:44.549 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/echo
11:39:45.568 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/slow
11:39:45.580 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:39:45.581 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:39:45.585 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:45.585 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55293
11:39:45.586 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55293
11:39:45.586 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:39:45.586 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:39:45.587 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:45.606 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:39:45.608 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:39:45.611 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:45.612 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55293
11:39:45.612 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55293
11:39:45.612 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:39:45.612 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:39:45.613 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:45.653 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/echo
11:39:45.679 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/echo
11:39:45.707 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55293/echo
11:39:45.731 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/echo
11:39:45.757 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/echo
11:39:45.792 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/echo
11:39:45.810 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55293/echo
11:39:46.048 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:55293/bot/large-inventory completed in 77 ms (HTTP 200, 20971521 decoded bytes)
11:39:46.065 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:55293/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
11:39:47.217 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:39:47.218 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:39:47.220 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:47.222 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55293
11:39:47.222 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55293
11:39:47.222 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:39:47.222 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:39:47.222 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:47.277 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55293/echo?access_token=<redacted>
11:39:48.561 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:39:48.563 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:39:48.567 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:48.568 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55293
11:39:48.568 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55293
11:39:48.569 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:39:48.569 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:39:48.569 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:48.603 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:55293/echo?access_token=<redacted>
Proxy:			<none>
Request params:	<none>
Query params:	<none>
Form params:	<none>
Path params:	<none>
Headers:		Accept=application/json, application/javascript, text/javascript, text/json
				Authorization=<redacted>
				Content-Type=application/json
Cookies: <redacted>
Multiparts:		<none>
Body:
{
    "password": "<redacted>",
    "value": "kept",
    "nested": {
        "client_secret": "<redacted>"
    }
}

11:39:48.604 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Thu, 17 Dec 2026 09:39:48 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
11:39:48.638 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:39:48.639 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:39:48.643 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:48.644 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:39:48.644 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:39:48.645 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:39:48.645 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:39:48.646 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:48.655 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
11:39:48.658 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:39:48.663 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:48.663 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:39:48.664 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:39:48.665 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:55318
11:39:48.665 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:39:48.666 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:48.670 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:39:48.671 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:39:48.671 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:39:48.671 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55318/done
11:39:48.672 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55318/login?redirectUri=http://127.0.0.1:55318/done
11:39:48.695 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:39:48.696 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [REDACTED]
11:39:48.696 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55318/oauth2/authorization/keycloak
11:39:48.710 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55318/authorize
11:39:48.710 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:39:48.728 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:39:49.134 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55318/authenticate
11:39:49.134 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:39:49.134 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:39:49.159 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:39:49.166 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:39:49.167 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:39:49.167 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [REDACTED]
11:39:49.177 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:39:49.177 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:39:49.177 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:39:49.178 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:39:49.179 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:39:49.180 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:39:49.184 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:49.185 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:39:49.185 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:39:49.185 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:39:49.186 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:39:49.186 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:49.195 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:39:49.196 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:39:49.200 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:49.200 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:39:49.201 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:39:49.201 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:55326
11:39:49.201 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:39:49.201 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:49.202 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:39:49.202 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:39:49.202 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:39:49.204 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55326/done
11:39:49.204 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55326/login?redirectUri=http://127.0.0.1:55326/done
11:39:49.213 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:39:49.214 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [REDACTED]
11:39:49.214 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55326/oauth2/authorization/keycloak
11:39:49.221 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55326/authorize
11:39:49.222 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:39:49.232 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:39:49.263 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55326/authenticate
11:39:49.263 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:39:49.263 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:39:49.271 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:39:49.271 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:39:49.271 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:39:49.271 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [REDACTED]
11:39:54.481 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:39:54.481 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:39:54.481 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:39:54.481 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:39:54.481 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:39:54.482 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:39:54.485 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:54.485 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:39:54.485 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:39:54.485 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:39:54.485 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:39:54.485 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:54.493 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
11:39:54.494 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:39:54.496 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:39:54.497 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:39:54.497 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:39:54.497 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:55334
11:39:54.497 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:39:54.497 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:39:54.498 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:39:54.498 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:39:54.498 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:39:54.498 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55334/done
11:39:54.498 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55334/login?redirectUri=http://127.0.0.1:55334/done
11:39:54.504 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:39:54.504 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [REDACTED]
11:39:54.505 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55334/oauth2/authorization/keycloak
11:39:54.511 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55334/authorize
11:39:54.511 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:39:54.518 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:39:54.543 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55334/authenticate
11:39:54.544 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:39:54.544 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:39:54.551 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:39:54.552 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:39:54.552 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:39:54.552 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [REDACTED]
11:39:59.763 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:39:59.764 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:39:59.764 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:39:59.764 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:40:00.266 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
11:40:00.266 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:40:00.266 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:40:00.266 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55334/done
11:40:00.266 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55334/login?redirectUri=http://127.0.0.1:55334/done
11:40:00.273 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:40:00.273 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [REDACTED]
11:40:00.273 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55334/oauth2/authorization/keycloak
11:40:00.280 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55334/authorize
11:40:00.280 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:40:00.285 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:40:00.316 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55334/authenticate
11:40:00.316 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:40:00.316 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:40:00.324 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:40:00.324 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:40:00.324 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:40:00.325 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [REDACTED]
11:40:05.534 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:40:05.534 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:40:05.534 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:40:05.534 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:40:05.534 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:40:05.535 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:40:05.538 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:40:05.538 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:40:05.539 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:40:05.539 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:40:05.539 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:40:05.539 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:40:05.548 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
11:40:05.549 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:40:05.552 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:40:05.552 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:40:05.552 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:40:05.552 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:55351
11:40:05.552 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:40:05.553 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:40:05.553 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:40:05.553 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:40:05.553 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:40:05.553 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55351/done
11:40:05.553 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55351/login?redirectUri=http://127.0.0.1:55351/done
11:40:05.565 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:40:05.565 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [REDACTED]
11:40:05.565 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55351/oauth2/authorization/keycloak
11:40:05.574 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55351/authorize
11:40:05.574 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:40:05.583 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:40:05.623 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55351/authenticate
11:40:05.624 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:40:05.624 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:40:05.635 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:40:05.636 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:40:05.636 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:40:05.636 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [REDACTED]
11:40:10.846 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:40:10.846 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:40:10.846 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:40:10.846 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:40:11.348 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
11:40:11.348 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:40:11.348 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:40:11.348 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55351/done
11:40:11.348 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55351/login?redirectUri=http://127.0.0.1:55351/done
11:40:11.354 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:40:11.354 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [REDACTED]
11:40:11.354 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55351/oauth2/authorization/keycloak
11:40:11.361 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55351/authorize
11:40:11.361 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:40:11.367 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:40:11.394 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55351/authenticate
11:40:11.394 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:40:11.394 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:40:11.402 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:40:11.402 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:40:11.402 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:40:11.402 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [REDACTED]
11:40:11.409 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:40:11.410 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:55351/done
11:40:11.410 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:55351/done
11:40:11.417 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
11:40:11.418 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
11:40:11.418 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
11:40:11.418 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: [REDACTED]
11:40:11.424 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:40:11.425 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:40:11.428 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:40:11.429 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:40:11.429 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:40:11.429 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:40:11.429 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:40:11.429 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:40:11.681 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:40:11.682 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:40:11.684 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:40:11.684 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:40:11.685 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:40:11.685 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:40:11.685 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:40:11.685 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:40:11.697 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-6e0baa6e-4c17-4efc-870b-ec7d28c97783 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-14687098745633764319\results.jsonl)
11:40:11.699 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
11:40:11.706 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-14687098745633764319\results.jsonl)
11:40:11.768 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
11:40:11.777 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-0254350a-c74d-46e2-95e4-6a8cc1e2d706 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-14687098745633764319\results.jsonl)
11:40:11.783 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-58862085-9239-4b3e-82bd-010c3f175f78 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-14687098745633764319\results.jsonl)
11:40:11.801 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
11:40:11.803 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-22aa2c47-5d82-41e6-83c2-11f5ae475244 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-14687098745633764319\results.jsonl)
11:40:11.819 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
11:40:11.822 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:40:11.823 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:40:11.826 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:40:11.826 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:40:11.826 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:40:11.826 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:40:11.826 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:40:11.826 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:40:11.849 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
11:40:12.499 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
11:40:12.544 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
11:40:12.859 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
11:40:12.940 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
11:40:12.940 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
11:40:12.974 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
11:40:13.012 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
11:40:13.071 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
11:40:13.200 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
11:40:13.218 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
11:40:13.222 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
11:40:13.235 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
11:40:13.240 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:40:13.241 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
11:40:13.243 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
11:40:13.243 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
11:40:13.243 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
11:40:13.276 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:40:13.277 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:40:13.279 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:40:13.280 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:40:13.280 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:40:13.280 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:40:13.280 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:40:13.280 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:40:13.282 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:40:13.283 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:40:13.286 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:40:13.286 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:40:13.287 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:40:13.287 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:40:13.287 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:40:13.287 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:40:13.400 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:40:13.445 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:40:13.725 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:40:13.761 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:40:13.810 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:40:13.877 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:40:14.562 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:40:14.595 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:40:14.629 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:40:14.656 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:40:15.099 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
11:40:15.104 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
11:40:15.132 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
11:40:15.135 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
11:40:15.323 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (null) does not match any allowed primitive type (allowed: ["integer"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/technological-maps/technological-map-update-response-schema.json#","pointer":"/definitions/resourceReference/properties/id"}
    instance: {"pointer":"/groups/0/alternativeResources/0/resource/id"}
    domain: "validation"
    keyword: "type"
    found: "null"
    expected: ["integer"]

  Actual: {"id":9,"name":"map","type":"PRODUCTION","version":2,"groupId":"e614e4ed-3826-4e31-8931-a0c8682acd6a","dateTime":"2026-10-27T08:00:00Z","storages":[{"id":7,"name":"location"}],"input":[{"resource":{"id":1,"name":null,"unit":null},"amount":1}],"output":[{"resource":{"id":2,"name":null,"unit":null},"amount":1}],"groups":[{"id":4,"name":"alternatives","alternativeResources":[{"id":5,"resource":{"id":null,"name":null,"unit":null},"amount":2,"isDefault":true}]}]}

11:40:15.340 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (string) does not match any allowed primitive type (allowed: ["integer","number"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/technological-maps/technological-map-update-response-schema.json#","pointer":"/definitions/usage/properties/amount"}
    instance: {"pointer":"/output/0/amount"}
    domain: "validation"
    keyword: "type"
    found: "string"
    expected: ["integer","number"]

  Actual: {"id":9,"name":"map","type":"PRODUCTION","version":2,"groupId":"e614e4ed-3826-4e31-8931-a0c8682acd6a","dateTime":"2026-10-27T08:00:00Z","storages":[{"id":7,"name":"location"}],"input":[{"resource":{"id":1,"name":null,"unit":null},"amount":1}],"output":[{"resource":{"id":2,"name":null,"unit":null},"amount":"broken"}],"groups":[{"id":4,"name":"alternatives","alternativeResources":[{"id":5,"resource":{"id":3,"name":null,"unit":null},"amount":2,"isDefault":true}]}]}

11:40:15.355 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["isDefault"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/technological-maps/technological-map-update-response-schema.json#","pointer":"/definitions/alternative"}
    instance: {"pointer":"/groups/0/alternativeResources/0"}
    domain: "validation"
    keyword: "required"
    required: ["amount","id","isDefault","resource"]
    missing: ["isDefault"]

  Actual: {"id":9,"name":"map","type":"PRODUCTION","version":2,"groupId":"e614e4ed-3826-4e31-8931-a0c8682acd6a","dateTime":"2026-10-27T08:00:00Z","storages":[{"id":7,"name":"location"}],"input":[{"resource":{"id":1,"name":null,"unit":null},"amount":1}],"output":[{"resource":{"id":2,"name":null,"unit":null},"amount":1}],"groups":[{"id":4,"name":"alternatives","alternativeResources":[{"id":5,"resource":{"id":3,"name":null,"unit":null},"amount":2}]}]}

11:40:15.376 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: numeric instance is lower than the required minimum (minimum: 1, found: 0)
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/technological-maps/technological-map-update-response-schema.json#","pointer":"/properties/version"}
    instance: {"pointer":"/version"}
    domain: "validation"
    keyword: "minimum"
    minimum: 1
    found: 0

  Actual: {"id":9,"name":"map","type":"PRODUCTION","version":0,"groupId":"e614e4ed-3826-4e31-8931-a0c8682acd6a","dateTime":"2026-10-27T08:00:00Z","storages":[{"id":7,"name":"location"}],"input":[{"resource":{"id":1,"name":null,"unit":null},"amount":1}],"output":[{"resource":{"id":2,"name":null,"unit":null},"amount":1}],"groups":[{"id":4,"name":"alternatives","alternativeResources":[{"id":5,"resource":{"id":3,"name":null,"unit":null},"amount":2,"isDefault":true}]}]}

11:40:15.395 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (null) does not match any allowed primitive type (allowed: ["string"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/technological-maps/alternative-option-response-schema.json#","pointer":"/properties/resource/properties/name"}
    instance: {"pointer":"/groups/0/alternativeResources/0/resource/name"}
    domain: "validation"
    keyword: "type"
    found: "null"
    expected: ["string"]

  Actual: {"id":9,"name":"map","type":"PRODUCTION","version":2,
 "groupId":"e614e4ed-3826-4e31-8931-a0c8682acd6a","dateTime":"2026-10-27T08:00:00Z",
 "storages":[{"id":7,"name":"location"}],
 "input":[{"resource":{"id":1,"name":null,"unit":null},"amount":1}],
 "output":[{"resource":{"id":2,"name":null,"unit":null},"amount":1}],
 "groups":[{"id":4,"name":"alternatives","alternativeResources":[
   {"id":5,"resource":{"id":3,"name":null,"unit":null},"amount":2,"isDefault":true}]}]}


11:40:15.484 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
11:40:15.484 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
11:40:15.485 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
11:40:15.485 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
11:40:15.594 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:40:15.609 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:40:15.626 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:40:15.640 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:40:15.657 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (array) does not match any allowed primitive type (allowed: ["object"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":""}
    instance: {"pointer":""}
    domain: "validation"
    keyword: "type"
    found: "array"
    expected: ["object"]

  Actual: [{"id":11,"name":"first"},{"id":12,"name":"second"}]

11:40:15.666 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["equipments"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":""}
    instance: {"pointer":""}
    domain: "validation"
    keyword: "required"
    required: ["equipments"]
    missing: ["equipments"]

  Actual: {"kitSpecifications":[]}

11:40:15.678 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: array is too short: must have at least 1 elements but instance has 0 elements
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/equipments"}
    instance: {"pointer":"/equipments"}
    domain: "validation"
    keyword: "minItems"
    minItems: 1
    found: 0

  Actual: {"equipments":[],"kitSpecifications":[]}

11:40:15.694 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (null) does not match any allowed primitive type (allowed: ["array"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/equipments"}
    instance: {"pointer":"/equipments"}
    domain: "validation"
    keyword: "type"
    found: "null"
    expected: ["array"]

  Actual: {"equipments":null,"kitSpecifications":[]}

11:40:15.708 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["id"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/equipments/items"}
    instance: {"pointer":"/equipments/0"}
    domain: "validation"
    keyword: "required"
    required: ["id"]
    missing: ["id"]

  Actual: {"equipments":[{}],"kitSpecifications":[]}

11:40:15.720 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (null) does not match any allowed primitive type (allowed: ["array"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/kitSpecifications"}
    instance: {"pointer":"/kitSpecifications"}
    domain: "validation"
    keyword: "type"
    found: "null"
    expected: ["array"]

  Actual: {"equipments":[{"id":11,"name":"first"},{"id":12,"name":"second"}],"kitSpecifications":null}

11:40:15.742 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (object) does not match any allowed primitive type (allowed: ["array"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/kitSpecifications"}
    instance: {"pointer":"/kitSpecifications"}
    domain: "validation"
    keyword: "type"
    found: "object"
    expected: ["array"]

  Actual: {"equipments":[{"id":11,"name":"first"},{"id":12,"name":"second"}],"kitSpecifications":{}}

11:40:15.753 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["equipmentModelId","version"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/kitSpecifications/items"}
    instance: {"pointer":"/kitSpecifications/0"}
    domain: "validation"
    keyword: "required"
    required: ["equipmentModelId","id","version"]
    missing: ["equipmentModelId","version"]

  Actual: {"equipments":[{"id":11,"name":"first"},{"id":12,"name":"second"}],"kitSpecifications":[{"id":31}]}

11:40:15.760 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
11:40:23.376 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
11:40:23.376 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
11:40:23.411 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 52.49 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  02:11 min
[INFO] Finished at: 2026-12-17T11:40:23+02:00
[INFO] ------------------------------------------------------------------------
