# Console evidence — framework-console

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
2026-12-16T12:36:04.687504Z main ERROR Log4j API could not find a logging provider.
14:36:05.280 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:36:05.299 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:36:05.432 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:05.466 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:36:05.467 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:36:05.468 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:05.469 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:36:05.471 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:07.594 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-10608261785611929627\results.jsonl
14:36:07.864 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:36:07.867 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:36:07.872 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:07.874 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55426
14:36:07.875 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55426
14:36:07.876 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:07.876 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:07.878 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:10.182 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/echo
14:36:11.240 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/slow
14:36:11.480 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/echo
14:36:12.512 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/slow
14:36:12.568 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55426/echo
14:36:13.599 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55426/slow
14:36:13.632 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/echo
14:36:14.654 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/slow
14:36:14.686 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/echo
14:36:15.716 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/slow
14:36:15.728 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:36:15.729 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:36:15.732 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:15.733 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55426
14:36:15.733 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55426
14:36:15.733 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:15.733 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:15.733 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:15.753 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:36:15.754 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:36:15.759 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:15.760 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55426
14:36:15.760 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55426
14:36:15.761 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:15.761 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:15.762 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:15.802 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/echo
14:36:15.834 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/echo
14:36:15.866 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55426/echo
14:36:15.897 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/echo
14:36:15.942 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/echo
14:36:15.983 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/echo
14:36:16.005 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55426/echo
14:36:16.285 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:55426/bot/large-inventory completed in 97 ms (HTTP 200, 20971521 decoded bytes)
14:36:16.311 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:55426/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
14:36:17.901 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:36:17.903 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:36:17.908 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:17.909 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55426
14:36:17.909 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55426
14:36:17.910 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:17.910 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:17.911 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:18.004 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55426/echo?access_token=<redacted>
14:36:19.496 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:36:19.499 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:36:19.504 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:19.504 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55426
14:36:19.505 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55426
14:36:19.505 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:19.506 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:19.506 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:19.544 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:55426/echo?access_token=<redacted>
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

14:36:19.545 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Wed, 16 Dec 2026 12:36:19 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
14:36:19.584 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:36:19.586 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:36:19.592 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:19.593 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:36:19.593 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:36:19.594 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:19.594 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:19.595 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:19.606 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:36:19.608 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:36:19.612 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:19.613 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:36:19.615 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:36:19.616 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:49981
14:36:19.616 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:19.618 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:19.623 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:36:19.623 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:36:19.624 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:36:19.624 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49981/done
14:36:19.625 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49981/login?redirectUri=http://127.0.0.1:49981/done
14:36:19.652 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:36:19.652 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:36:19.652 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49981/oauth2/authorization/keycloak
14:36:19.668 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49981/authorize
14:36:19.669 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:36:19.686 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:36:20.159 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49981/authenticate
14:36:20.159 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:36:20.159 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:36:20.186 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:36:20.197 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:36:20.200 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:36:20.200 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:36:20.216 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:36:20.217 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:36:20.217 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:36:20.217 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:36:20.219 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:36:20.221 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:36:20.226 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:20.226 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:36:20.226 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:36:20.227 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:20.227 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:20.227 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:20.238 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:36:20.240 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:36:20.244 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:20.244 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:36:20.244 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:36:20.245 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:49991
14:36:20.245 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:20.246 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:20.247 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:36:20.247 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:36:20.247 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:36:20.247 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49991/done
14:36:20.247 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49991/login?redirectUri=http://127.0.0.1:49991/done
14:36:20.261 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:36:20.261 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:36:20.261 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49991/oauth2/authorization/keycloak
14:36:20.275 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49991/authorize
14:36:20.275 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:36:20.286 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:36:20.333 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49991/authenticate
14:36:20.333 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:36:20.333 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:36:20.346 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:36:20.346 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:36:20.346 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:36:20.346 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:36:25.560 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:36:25.560 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:36:25.560 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:36:25.560 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:36:25.560 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:36:25.562 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:36:25.564 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:25.565 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:36:25.565 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:36:25.565 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:25.565 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:25.565 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:25.575 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:36:25.576 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:36:25.579 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:25.579 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:36:25.579 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:36:25.579 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:50075
14:36:25.579 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:25.580 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:25.581 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:36:25.581 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:36:25.581 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:36:25.581 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:50075/done
14:36:25.581 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:50075/login?redirectUri=http://127.0.0.1:50075/done
14:36:25.590 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:36:25.590 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:36:25.590 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:50075/oauth2/authorization/keycloak
14:36:25.599 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:50075/authorize
14:36:25.599 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:36:25.610 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:36:25.651 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:50075/authenticate
14:36:25.653 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:36:25.653 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:36:25.665 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:36:25.665 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:36:25.665 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:36:25.665 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:36:30.877 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:36:30.878 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:36:30.878 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:36:30.878 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:36:31.379 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:36:31.379 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:36:31.379 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:36:31.379 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:50075/done
14:36:31.379 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:50075/login?redirectUri=http://127.0.0.1:50075/done
14:36:31.387 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:36:31.387 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:36:31.387 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:50075/oauth2/authorization/keycloak
14:36:31.395 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:50075/authorize
14:36:31.395 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:36:31.404 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:36:31.436 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:50075/authenticate
14:36:31.437 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:36:31.437 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:36:31.447 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:36:31.448 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:36:31.448 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:36:31.449 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:36:36.659 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:36:36.659 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:36:36.659 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:36:36.659 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:36:36.660 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:36:36.660 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:36:36.663 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:36.664 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:36:36.664 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:36:36.664 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:36.664 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:36.665 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:36.673 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:36:36.674 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:36:36.676 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:36.676 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:36:36.676 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:36:36.676 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:50134
14:36:36.676 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:36.677 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:36.677 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:36:36.677 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:36:36.677 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:36:36.677 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:50134/done
14:36:36.677 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:50134/login?redirectUri=http://127.0.0.1:50134/done
14:36:36.686 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:36:36.687 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:36:36.687 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:50134/oauth2/authorization/keycloak
14:36:36.695 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:50134/authorize
14:36:36.695 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:36:36.701 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:36:36.728 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:50134/authenticate
14:36:36.729 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:36:36.729 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:36:36.738 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:36:36.738 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:36:36.739 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:36:36.739 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:36:41.948 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:36:41.948 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:36:41.948 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:36:41.948 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:36:42.449 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:36:42.449 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:36:42.449 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:36:42.449 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:50134/done
14:36:42.450 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:50134/login?redirectUri=http://127.0.0.1:50134/done
14:36:42.459 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:36:42.459 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: [redacted]
14:36:42.459 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:50134/oauth2/authorization/keycloak
14:36:42.466 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:50134/authorize
14:36:42.466 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:36:42.473 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:36:42.517 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:50134/authenticate
14:36:42.517 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: [redacted]
14:36:42.517 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:36:42.528 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:36:42.528 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:36:42.528 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:36:42.528 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: [redacted]
14:36:42.538 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:36:42.538 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:50134/done
14:36:42.538 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:50134/done
14:36:42.547 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
14:36:42.547 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
14:36:42.547 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
14:36:42.547 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: [redacted]
14:36:42.554 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:36:42.555 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:36:42.558 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:42.559 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:36:42.559 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:36:42.559 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:42.560 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:42.560 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:42.837 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:36:42.838 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:36:42.841 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:42.842 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:36:42.842 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:36:42.842 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:42.842 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:42.843 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:42.857 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-0e716c24-9860-41dc-82d6-af50b33ca6e9 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-2624027565931407357\results.jsonl)
14:36:42.860 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
14:36:42.868 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-2624027565931407357\results.jsonl)
14:36:42.985 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:36:42.998 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-704f3f30-dc55-4897-b422-f230afb76b74 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-2624027565931407357\results.jsonl)
14:36:43.008 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-4179e1fe-8e38-40f3-96a7-4cfda5e43497 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-2624027565931407357\results.jsonl)
14:36:43.034 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:36:43.037 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-ce1f65ce-6a86-47ca-b143-22ec271388c1 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-2624027565931407357\results.jsonl)
14:36:43.063 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:36:43.071 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:36:43.073 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:36:43.077 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:43.078 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:36:43.078 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:36:43.078 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:43.079 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:43.079 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:43.118 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
14:36:43.910 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:36:43.942 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:36:44.155 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
14:36:44.236 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:36:44.236 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:36:44.289 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:36:44.354 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
14:36:44.459 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
14:36:44.662 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
14:36:44.691 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
14:36:44.697 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
14:36:44.717 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
14:36:44.735 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:36:44.739 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
14:36:44.741 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
14:36:44.742 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
14:36:44.743 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
14:36:44.792 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:36:44.794 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:36:44.798 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:44.798 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:36:44.799 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:36:44.799 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:44.799 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:44.799 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:44.802 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:36:44.804 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:36:44.807 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:36:44.807 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:36:44.807 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:36:44.807 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:36:44.807 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:36:44.807 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:36:44.920 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:36:44.958 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:36:45.317 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:36:45.351 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:36:45.398 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:36:45.469 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:46.395 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:46.433 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:46.473 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:46.512 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:36:47.130 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
14:36:47.135 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:36:47.169 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
14:36:47.173 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:36:47.485 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:36:47.519 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:36:47.544 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:36:47.576 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:36:47.608 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


14:36:47.750 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:36:47.751 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:36:47.751 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:36:47.752 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:36:47.895 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:36:47.917 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:36:47.936 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:36:47.959 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:36:47.989 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:36:48.003 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:36:48.017 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:36:48.033 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:36:48.049 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:36:48.066 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:36:48.082 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:36:48.097 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:36:48.110 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
14:36:57.260 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:36:57.261 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:36:57.311 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 58.94 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:11 min
[INFO] Finished at: 2026-12-16T14:36:57+02:00
[INFO] ------------------------------------------------------------------------

```
