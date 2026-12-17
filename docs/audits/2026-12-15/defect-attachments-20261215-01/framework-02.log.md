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
2026-12-15T12:12:55.110187900Z main ERROR Log4j API could not find a logging provider.
14:12:55.503 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:12:55.518 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:12:55.614 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:12:55.644 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:12:55.646 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:12:55.646 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:12:55.646 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:12:55.648 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:12:57.289 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-15106868440195374475\results.jsonl
14:12:57.488 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:12:57.491 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:12:57.494 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:12:57.495 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:64643
14:12:57.495 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:64643
14:12:57.495 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:12:57.496 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:12:57.498 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:12:59.709 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/echo
14:13:00.763 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/slow
14:13:01.001 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/echo
14:13:02.038 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/slow
14:13:02.082 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:64643/echo
14:13:03.102 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:64643/slow
14:13:03.141 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/echo
14:13:04.165 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/slow
14:13:04.196 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/echo
14:13:05.228 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/slow
14:13:05.239 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:13:05.242 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:13:05.247 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:05.247 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:64643
14:13:05.248 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:64643
14:13:05.248 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:05.249 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:05.250 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:05.277 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:13:05.279 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:13:05.284 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:05.285 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:64643
14:13:05.285 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:64643
14:13:05.286 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:05.286 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:05.287 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:05.336 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/echo
14:13:05.376 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/echo
14:13:05.410 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:64643/echo
14:13:05.441 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/echo
14:13:05.476 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/echo
14:13:05.521 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/echo
14:13:05.558 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:64643/echo
14:13:05.815 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:64643/bot/large-inventory completed in 78 ms (HTTP 200, 20971521 decoded bytes)
14:13:05.834 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:64643/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
14:13:07.118 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:13:07.120 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:13:07.125 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:07.125 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:64643
14:13:07.125 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:64643
14:13:07.126 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:07.126 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:07.126 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:07.194 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:64643/echo?access_token=<redacted>
14:13:08.601 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:13:08.604 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:13:08.608 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:08.609 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:64643
14:13:08.609 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:64643
14:13:08.609 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:08.610 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:08.610 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:08.644 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:64643/echo?access_token=<redacted>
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
    "value": "kept",
    "nested": {
        "client_secret": "<redacted>"
    },
    "password": "<redacted>"
}

14:13:08.645 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Tue, 15 Dec 2026 12:13:08 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
14:13:08.670 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:13:08.671 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:13:08.674 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:08.675 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:13:08.675 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:13:08.675 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:08.675 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:08.675 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:08.682 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:13:08.683 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:13:08.685 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:08.686 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:13:08.686 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:13:08.686 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:64670
14:13:08.687 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:08.687 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:08.690 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:13:08.690 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:13:08.690 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:13:08.691 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:64670/done
14:13:08.691 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:64670/login?redirectUri=http://127.0.0.1:64670/done
14:13:08.706 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:13:08.706 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:13:08.706 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:64670/oauth2/authorization/keycloak
14:13:08.721 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:64670/authorize
14:13:08.721 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:13:08.736 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:13:09.169 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:64670/authenticate
14:13:09.170 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:13:09.170 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:13:09.198 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:13:09.204 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:13:09.205 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:13:09.205 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:13:09.214 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:13:09.214 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:13:09.214 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:13:09.214 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:13:09.217 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:13:09.219 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:13:09.223 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:09.224 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:13:09.224 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:13:09.224 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:09.225 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:09.225 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:09.234 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:13:09.235 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:13:09.239 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:09.239 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:13:09.239 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:13:09.239 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:58368
14:13:09.240 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:09.240 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:09.240 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:13:09.240 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:13:09.241 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:13:09.241 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:58368/done
14:13:09.241 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:58368/login?redirectUri=http://127.0.0.1:58368/done
14:13:09.254 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:13:09.255 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:13:09.255 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:58368/oauth2/authorization/keycloak
14:13:09.266 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:58368/authorize
14:13:09.266 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:13:09.277 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:13:09.313 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:58368/authenticate
14:13:09.313 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:13:09.313 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:13:09.322 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:13:09.322 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:13:09.322 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:13:09.322 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:13:14.536 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:13:14.536 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:13:14.536 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:13:14.537 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:13:14.537 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:13:14.540 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:13:14.546 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:14.546 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:13:14.546 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:13:14.546 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:14.546 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:14.547 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:14.556 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:13:14.558 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:13:14.560 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:14.560 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:13:14.561 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:13:14.561 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:49527
14:13:14.561 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:14.561 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:14.562 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:13:14.563 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:13:14.563 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:13:14.563 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49527/done
14:13:14.563 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49527/login?redirectUri=http://127.0.0.1:49527/done
14:13:14.571 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:13:14.571 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:13:14.571 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49527/oauth2/authorization/keycloak
14:13:14.578 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49527/authorize
14:13:14.578 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:13:14.586 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:13:14.623 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49527/authenticate
14:13:14.623 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:13:14.623 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:13:14.634 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:13:14.634 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:13:14.634 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:13:14.634 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:13:19.845 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:13:19.845 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:13:19.845 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:13:19.845 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:13:20.348 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:13:20.348 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:13:20.348 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:13:20.348 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49527/done
14:13:20.348 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49527/login?redirectUri=http://127.0.0.1:49527/done
14:13:20.357 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:13:20.358 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:13:20.358 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49527/oauth2/authorization/keycloak
14:13:20.369 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49527/authorize
14:13:20.369 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:13:20.379 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:13:20.423 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49527/authenticate
14:13:20.424 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:13:20.424 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:13:20.435 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:13:20.435 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:13:20.436 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:13:20.436 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:13:25.650 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:13:25.650 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:13:25.650 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:13:25.650 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:13:25.650 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:13:25.651 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:13:25.653 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:25.653 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:13:25.654 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:13:25.654 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:25.654 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:25.654 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:25.663 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:13:25.664 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:13:25.667 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:25.667 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:13:25.667 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:13:25.667 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:56088
14:13:25.667 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:25.668 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:25.668 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:13:25.668 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:13:25.668 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:13:25.668 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:56088/done
14:13:25.669 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:56088/login?redirectUri=http://127.0.0.1:56088/done
14:13:25.680 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:13:25.680 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:13:25.680 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:56088/oauth2/authorization/keycloak
14:13:25.689 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:56088/authorize
14:13:25.690 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:13:25.698 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:13:25.732 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:56088/authenticate
14:13:25.732 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:13:25.732 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:13:25.743 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:13:25.743 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:13:25.743 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:13:25.743 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:13:30.956 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:13:30.956 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:13:30.956 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:13:30.956 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:13:31.457 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:13:31.457 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:13:31.457 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:13:31.457 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:56088/done
14:13:31.457 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:56088/login?redirectUri=http://127.0.0.1:56088/done
14:13:31.463 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:13:31.463 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:13:31.464 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:56088/oauth2/authorization/keycloak
14:13:31.470 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:56088/authorize
14:13:31.470 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:13:31.477 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:13:31.506 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:56088/authenticate
14:13:31.506 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:13:31.506 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:13:31.512 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:13:31.514 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:13:31.514 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:13:31.514 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:13:31.522 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:13:31.522 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:56088/done
14:13:31.522 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:56088/done
14:13:31.530 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
14:13:31.530 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
14:13:31.530 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
14:13:31.530 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: <redacted>
14:13:31.537 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:13:31.539 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:13:31.542 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:31.543 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:13:31.543 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:13:31.543 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:31.543 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:31.543 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:31.864 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:13:31.866 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:13:31.870 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:31.870 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:13:31.870 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:13:31.871 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:31.871 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:31.871 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:31.890 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-1f1f5725-a414-46e1-a6e2-c6c04ae9cc68 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-11478127923247216559\results.jsonl)
14:13:31.893 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
14:13:31.902 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-11478127923247216559\results.jsonl)
14:13:32.003 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:13:32.014 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-7014eed8-3b84-4c40-8a36-1c6067944879 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-11478127923247216559\results.jsonl)
14:13:32.023 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-02c37f1e-3e03-4269-a066-bee2fe8334ad (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-11478127923247216559\results.jsonl)
14:13:32.046 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:13:32.048 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-33b86fee-274d-4fac-863e-972e941ce98e (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-11478127923247216559\results.jsonl)
14:13:32.069 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:13:32.073 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:13:32.075 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:13:32.078 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:32.078 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:13:32.078 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:13:32.078 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:32.078 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:32.079 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:32.109 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
14:13:32.735 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:13:32.761 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:13:32.964 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
14:13:33.075 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:13:33.075 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:13:33.119 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:13:33.158 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
14:13:33.252 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
14:13:33.433 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
14:13:33.454 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
14:13:33.458 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
14:13:33.471 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
14:13:33.476 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:13:33.476 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
14:13:33.477 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
14:13:33.477 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
14:13:33.478 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
14:13:33.509 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:13:33.510 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:13:33.513 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:33.513 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:13:33.513 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:13:33.513 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:33.513 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:33.514 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:33.515 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:13:33.517 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:13:33.518 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:13:33.519 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:13:33.519 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:13:33.519 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:13:33.520 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:13:33.520 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:13:33.599 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:13:33.629 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:13:34.009 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:13:34.044 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:13:34.084 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:13:34.135 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:13:34.813 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:13:34.845 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:13:34.876 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:13:34.911 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:13:35.390 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
14:13:35.395 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:13:35.432 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
14:13:35.436 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:13:35.724 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:13:35.755 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:13:35.782 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:13:35.808 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:13:35.830 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


14:13:35.924 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:13:35.924 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:13:35.925 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:13:35.925 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:13:36.026 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:13:36.040 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:13:36.056 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:13:36.078 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:13:36.104 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:13:36.114 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:13:36.127 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:13:36.140 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:13:36.152 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:13:36.166 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:13:36.177 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:13:36.189 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:13:36.198 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
14:13:43.661 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:13:43.661 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:13:43.696 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 54.14 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  02:23 min
[INFO] Finished at: 2026-12-15T14:13:44+02:00
[INFO] ------------------------------------------------------------------------
