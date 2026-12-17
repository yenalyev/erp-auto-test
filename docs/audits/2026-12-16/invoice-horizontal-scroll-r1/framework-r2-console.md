# Console evidence — framework-r2-console

```text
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
[INFO] Copying 3 resources from src\main\resources to target\invoice-horizontal-scroll-dev-r1\classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ erp-test ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ erp-test ---
[INFO] Copying 311 resources from src\test\resources to target\invoice-horizontal-scroll-dev-r1\test-classes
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
Standard Commons Logging discovery in action with spring-jcl: please remove commons-logging.jar from classpath in order to avoid potential conflicts
2026-12-16T12:41:42.059403400Z main ERROR Log4j API could not find a logging provider.
14:41:42.652 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:41:42.668 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:41:42.761 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:41:42.789 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:41:42.789 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:41:42.790 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:41:42.790 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:41:42.791 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:41:44.957 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-17398359292129115750\results.jsonl
14:41:45.282 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:41:45.286 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:41:45.291 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:41:45.293 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:50372
14:41:45.293 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:50372
14:41:45.294 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:41:45.295 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:41:45.296 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:41:47.966 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/echo
14:41:49.053 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/slow
14:41:49.380 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/echo
14:41:50.418 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/slow
14:41:50.511 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:50372/echo
14:41:51.556 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:50372/slow
14:41:51.613 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/echo
14:41:52.643 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/slow
14:41:52.684 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/echo
14:41:53.714 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/slow
14:41:53.740 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:41:53.742 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:41:53.747 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:41:53.748 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:50372
14:41:53.748 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:50372
14:41:53.748 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:41:53.748 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:41:53.749 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:41:53.780 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:41:53.783 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:41:53.787 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:41:53.788 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:50372
14:41:53.789 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:50372
14:41:53.790 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:41:53.791 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:41:53.792 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:41:53.844 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/echo
14:41:53.887 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/echo
14:41:53.933 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:50372/echo
14:41:53.974 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/echo
14:41:54.025 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/echo
14:41:54.076 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/echo
14:41:54.111 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:50372/echo
14:41:54.444 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:50372/bot/large-inventory completed in 104 ms (HTTP 200, 20971521 decoded bytes)
14:41:54.480 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:50372/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
14:41:56.342 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:41:56.344 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:41:56.349 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:41:56.350 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:50372
14:41:56.350 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:50372
14:41:56.350 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:41:56.350 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:41:56.351 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:41:56.442 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:50372/echo?access_token=<redacted>
14:41:58.048 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:41:58.050 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:41:58.055 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:41:58.056 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:50372
14:41:58.057 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:50372
14:41:58.058 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:41:58.058 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:41:58.058 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:41:58.095 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:50372/echo?access_token=<redacted>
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

14:41:58.096 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Wed, 16 Dec 2026 12:41:58 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
14:41:58.130 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:41:58.132 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:41:58.138 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:41:58.138 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:41:58.139 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:41:58.139 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:41:58.140 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:41:58.140 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:41:58.148 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:41:58.150 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:41:58.155 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:41:58.155 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:41:58.156 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:41:58.156 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:65387
14:41:58.156 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:41:58.157 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:41:58.161 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:41:58.162 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:41:58.162 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:41:58.162 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:65387/done
14:41:58.162 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:65387/login?redirectUri=http://127.0.0.1:65387/done
14:41:58.185 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:41:58.186 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:41:58.186 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:65387/oauth2/authorization/keycloak
14:41:58.204 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:65387/authorize
14:41:58.205 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:41:58.223 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:41:58.742 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:65387/authenticate
14:41:58.743 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:41:58.743 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:41:58.774 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:41:58.786 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:41:58.786 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:41:58.786 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:41:58.801 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:41:58.802 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:41:58.802 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:41:58.802 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:41:58.804 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:41:58.806 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:41:58.812 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:41:58.813 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:41:58.813 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:41:58.814 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:41:58.814 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:41:58.814 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:41:58.828 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:41:58.831 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:41:58.835 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:41:58.836 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:41:58.837 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:41:58.837 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:65397
14:41:58.837 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:41:58.838 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:41:58.839 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:41:58.840 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:41:58.840 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:41:58.841 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:65397/done
14:41:58.841 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:65397/login?redirectUri=http://127.0.0.1:65397/done
14:41:58.861 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:41:58.862 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:41:58.862 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:65397/oauth2/authorization/keycloak
14:41:58.874 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:65397/authorize
14:41:58.874 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:41:58.887 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:41:58.943 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:65397/authenticate
14:41:58.943 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:41:58.943 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:41:58.954 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:41:58.955 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:41:58.955 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:41:58.955 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:42:04.171 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:42:04.171 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:42:04.172 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:42:04.172 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:42:04.172 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:42:04.174 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:42:04.179 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:42:04.179 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:42:04.180 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:42:04.180 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:42:04.180 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:42:04.180 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:42:04.195 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:42:04.197 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:42:04.202 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:42:04.202 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:42:04.203 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:42:04.203 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:59287
14:42:04.204 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:42:04.204 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:42:04.207 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:42:04.207 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:42:04.207 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:42:04.207 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:59287/done
14:42:04.207 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:59287/login?redirectUri=http://127.0.0.1:59287/done
14:42:04.220 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:42:04.220 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:42:04.220 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:59287/oauth2/authorization/keycloak
14:42:04.230 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:59287/authorize
14:42:04.231 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:42:04.243 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:42:04.349 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:59287/authenticate
14:42:04.349 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:42:04.350 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:42:04.369 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:42:04.370 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:42:04.371 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:42:04.371 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:42:09.592 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:42:09.592 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:42:09.593 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:42:09.593 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:42:10.094 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:42:10.094 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:42:10.094 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:42:10.094 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:59287/done
14:42:10.094 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:59287/login?redirectUri=http://127.0.0.1:59287/done
14:42:10.104 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:42:10.104 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:42:10.105 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:59287/oauth2/authorization/keycloak
14:42:10.115 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:59287/authorize
14:42:10.115 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:42:10.126 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:42:10.166 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:59287/authenticate
14:42:10.166 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:42:10.166 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:42:10.178 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:42:10.178 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:42:10.178 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:42:10.178 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:42:15.390 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:42:15.390 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:42:15.390 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:42:15.390 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:42:15.390 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:42:15.391 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:42:15.396 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:42:15.396 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:42:15.396 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:42:15.397 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:42:15.397 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:42:15.397 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:42:15.407 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:42:15.409 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:42:15.412 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:42:15.412 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:42:15.412 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:42:15.413 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:59361
14:42:15.413 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:42:15.413 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:42:15.414 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:42:15.414 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:42:15.414 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:42:15.414 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:59361/done
14:42:15.414 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:59361/login?redirectUri=http://127.0.0.1:59361/done
14:42:15.425 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:42:15.425 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:42:15.425 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:59361/oauth2/authorization/keycloak
14:42:15.434 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:59361/authorize
14:42:15.434 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:42:15.443 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:42:15.478 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:59361/authenticate
14:42:15.478 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:42:15.478 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:42:15.489 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:42:15.489 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:42:15.489 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:42:15.489 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:42:20.699 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:42:20.699 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:42:20.699 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:42:20.699 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:42:21.200 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:42:21.200 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:42:21.200 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:42:21.200 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:59361/done
14:42:21.200 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:59361/login?redirectUri=http://127.0.0.1:59361/done
14:42:21.209 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:42:21.210 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:42:21.210 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:59361/oauth2/authorization/keycloak
14:42:21.218 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:59361/authorize
14:42:21.218 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:42:21.228 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:42:21.278 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:59361/authenticate
14:42:21.279 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:42:21.279 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:42:21.291 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:42:21.292 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:42:21.292 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:42:21.292 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:42:21.304 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:42:21.304 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:59361/done
14:42:21.304 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:59361/done
14:42:21.318 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
14:42:21.318 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
14:42:21.318 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
14:42:21.318 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: [redacted]
14:42:21.325 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:42:21.327 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:42:21.332 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:42:21.333 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:42:21.333 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:42:21.333 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:42:21.333 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:42:21.333 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:42:21.732 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:42:21.734 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:42:21.739 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:42:21.740 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:42:21.740 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:42:21.740 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:42:21.741 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:42:21.741 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:42:21.762 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-b520ca1a-06b7-4fb0-a0a2-fc232a19164d (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-14556646335088202903\results.jsonl)
14:42:21.766 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
14:42:21.776 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-14556646335088202903\results.jsonl)
14:42:21.896 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:42:21.911 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-ea62c1c9-f03a-4baf-abcb-21b4bd0165d7 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-14556646335088202903\results.jsonl)
14:42:21.921 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-86991fd6-24ff-47fa-9b2a-d8218a356704 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-14556646335088202903\results.jsonl)
14:42:21.954 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:42:21.957 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-14b99e6f-9edd-43bd-a1d7-ec91b833e4c8 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-14556646335088202903\results.jsonl)
14:42:21.980 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:42:21.985 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:42:21.987 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:42:21.991 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:42:21.992 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:42:21.992 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:42:21.992 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:42:21.992 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:42:21.992 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:42:22.022 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
14:42:22.921 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:42:22.969 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:42:23.386 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
14:42:23.595 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:42:23.595 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:42:23.647 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:42:23.694 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
14:42:23.789 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
14:42:23.956 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
14:42:23.982 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
14:42:23.986 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
14:42:24.004 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
14:42:24.011 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:42:24.013 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
14:42:24.013 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
14:42:24.014 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
14:42:24.014 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
14:42:24.056 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:42:24.057 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:42:24.060 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:42:24.061 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:42:24.061 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:42:24.061 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:42:24.061 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:42:24.061 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:42:24.063 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:42:24.065 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:42:24.068 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:42:24.068 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:42:24.068 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:42:24.068 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:42:24.068 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:42:24.068 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:42:24.161 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:42:24.195 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:42:24.493 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:42:24.533 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:42:24.573 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:42:24.670 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:42:25.637 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:42:25.681 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:42:25.715 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:42:25.750 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:42:26.255 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
14:42:26.261 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:42:26.297 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
14:42:26.300 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:42:26.613 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (null) does not match any allowed primitive type (allowed: ["integer"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/technological-maps/technological-map-update-response-schema.json#","pointer":"/definitions/resourceReference/properties/id"}
    instance: {"pointer":"/groups/0/alternativeResources/0/resource/id"}
    domain: "validation"
    keyword: "type"
    found: "null"
    expected: ["integer"]

  Actual: {"id":9,"name":"map","type":"PRODUCTION","version":2,"groupId":"e614e4ed-3826-4e31-8931-a0c8682acd6a","dateTime":"2026-10-27T08:00:00Z","storages":[{"id":7,"name":"location"}],"input":[{"resource":{"id":1,"name":null,"unit":null},"amount":1}],"output":[{"resource":{"id":2,"name":null,"unit":null},"amount":1}],"groups":[{"id":4,"name":"alternatives","alternativeResources":[{"id":5,"resource":{"id":null,"name":null,"unit":null},"amount":2,"isDefault":true}]}]}

14:42:26.642 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (string) does not match any allowed primitive type (allowed: ["integer","number"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/technological-maps/technological-map-update-response-schema.json#","pointer":"/definitions/usage/properties/amount"}
    instance: {"pointer":"/output/0/amount"}
    domain: "validation"
    keyword: "type"
    found: "string"
    expected: ["integer","number"]

  Actual: {"id":9,"name":"map","type":"PRODUCTION","version":2,"groupId":"e614e4ed-3826-4e31-8931-a0c8682acd6a","dateTime":"2026-10-27T08:00:00Z","storages":[{"id":7,"name":"location"}],"input":[{"resource":{"id":1,"name":null,"unit":null},"amount":1}],"output":[{"resource":{"id":2,"name":null,"unit":null},"amount":"broken"}],"groups":[{"id":4,"name":"alternatives","alternativeResources":[{"id":5,"resource":{"id":3,"name":null,"unit":null},"amount":2,"isDefault":true}]}]}

14:42:26.666 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["isDefault"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/technological-maps/technological-map-update-response-schema.json#","pointer":"/definitions/alternative"}
    instance: {"pointer":"/groups/0/alternativeResources/0"}
    domain: "validation"
    keyword: "required"
    required: ["amount","id","isDefault","resource"]
    missing: ["isDefault"]

  Actual: {"id":9,"name":"map","type":"PRODUCTION","version":2,"groupId":"e614e4ed-3826-4e31-8931-a0c8682acd6a","dateTime":"2026-10-27T08:00:00Z","storages":[{"id":7,"name":"location"}],"input":[{"resource":{"id":1,"name":null,"unit":null},"amount":1}],"output":[{"resource":{"id":2,"name":null,"unit":null},"amount":1}],"groups":[{"id":4,"name":"alternatives","alternativeResources":[{"id":5,"resource":{"id":3,"name":null,"unit":null},"amount":2}]}]}

14:42:26.700 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: numeric instance is lower than the required minimum (minimum: 1, found: 0)
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/technological-maps/technological-map-update-response-schema.json#","pointer":"/properties/version"}
    instance: {"pointer":"/version"}
    domain: "validation"
    keyword: "minimum"
    minimum: 1
    found: 0

  Actual: {"id":9,"name":"map","type":"PRODUCTION","version":0,"groupId":"e614e4ed-3826-4e31-8931-a0c8682acd6a","dateTime":"2026-10-27T08:00:00Z","storages":[{"id":7,"name":"location"}],"input":[{"resource":{"id":1,"name":null,"unit":null},"amount":1}],"output":[{"resource":{"id":2,"name":null,"unit":null},"amount":1}],"groups":[{"id":4,"name":"alternatives","alternativeResources":[{"id":5,"resource":{"id":3,"name":null,"unit":null},"amount":2,"isDefault":true}]}]}

14:42:26.732 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (null) does not match any allowed primitive type (allowed: ["string"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/technological-maps/alternative-option-response-schema.json#","pointer":"/properties/resource/properties/name"}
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


14:42:26.846 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:42:26.846 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:42:26.846 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:42:26.847 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:42:26.961 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:42:26.980 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:42:26.997 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:42:27.015 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:42:27.038 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (array) does not match any allowed primitive type (allowed: ["object"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":""}
    instance: {"pointer":""}
    domain: "validation"
    keyword: "type"
    found: "array"
    expected: ["object"]

  Actual: [{"id":11,"name":"first"},{"id":12,"name":"second"}]

14:42:27.050 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["equipments"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":""}
    instance: {"pointer":""}
    domain: "validation"
    keyword: "required"
    required: ["equipments"]
    missing: ["equipments"]

  Actual: {"kitSpecifications":[]}

14:42:27.062 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: array is too short: must have at least 1 elements but instance has 0 elements
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/equipments"}
    instance: {"pointer":"/equipments"}
    domain: "validation"
    keyword: "minItems"
    minItems: 1
    found: 0

  Actual: {"equipments":[],"kitSpecifications":[]}

14:42:27.075 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (null) does not match any allowed primitive type (allowed: ["array"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/equipments"}
    instance: {"pointer":"/equipments"}
    domain: "validation"
    keyword: "type"
    found: "null"
    expected: ["array"]

  Actual: {"equipments":null,"kitSpecifications":[]}

14:42:27.091 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["id"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/equipments/items"}
    instance: {"pointer":"/equipments/0"}
    domain: "validation"
    keyword: "required"
    required: ["id"]
    missing: ["id"]

  Actual: {"equipments":[{}],"kitSpecifications":[]}

14:42:27.105 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (null) does not match any allowed primitive type (allowed: ["array"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/kitSpecifications"}
    instance: {"pointer":"/kitSpecifications"}
    domain: "validation"
    keyword: "type"
    found: "null"
    expected: ["array"]

  Actual: {"equipments":[{"id":11,"name":"first"},{"id":12,"name":"second"}],"kitSpecifications":null}

14:42:27.119 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: instance type (object) does not match any allowed primitive type (allowed: ["array"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/kitSpecifications"}
    instance: {"pointer":"/kitSpecifications"}
    domain: "validation"
    keyword: "type"
    found: "object"
    expected: ["array"]

  Actual: {"equipments":[{"id":11,"name":"first"},{"id":12,"name":"second"}],"kitSpecifications":{}}

14:42:27.133 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["equipmentModelId","version"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/invoice-horizontal-scroll-dev-r1/test-classes/schemas/equipment/equipment-create-list-schema.json#","pointer":"/properties/kitSpecifications/items"}
    instance: {"pointer":"/kitSpecifications/0"}
    domain: "validation"
    keyword: "required"
    required: ["equipmentModelId","id","version"]
    missing: ["equipmentModelId","version"]

  Actual: {"equipments":[{"id":11,"name":"first"},{"id":12,"name":"second"}],"kitSpecifications":[{"id":31}]}

14:42:27.142 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
14:42:37.973 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:42:37.973 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:42:38.040 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 62.71 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:13 min
[INFO] Finished at: 2026-12-16T14:42:38+02:00
[INFO] ------------------------------------------------------------------------

```
