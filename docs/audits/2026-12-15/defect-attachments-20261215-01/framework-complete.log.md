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
[INFO] --- surefire:3.5.2:test (default-cli) @ erp-test ---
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
2026-12-15T12:34:07.161258700Z main ERROR Log4j API could not find a logging provider.
14:34:07.607 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:34:07.620 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:34:07.721 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:07.759 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:34:07.760 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:34:07.761 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:07.762 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:34:07.764 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:09.573 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-16052292647504753093\results.jsonl
14:34:09.794 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:34:09.796 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:34:09.800 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:09.801 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55178
14:34:09.802 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55178
14:34:09.802 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:09.803 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:09.804 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:11.784 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/echo
14:34:12.832 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/slow
14:34:13.030 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/echo
14:34:14.059 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/slow
14:34:14.130 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55178/echo
14:34:15.165 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55178/slow
14:34:15.213 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/echo
14:34:16.236 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/slow
14:34:16.268 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/echo
14:34:17.294 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/slow
14:34:17.313 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:34:17.314 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:34:17.316 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:17.317 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55178
14:34:17.318 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55178
14:34:17.318 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:17.319 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:17.319 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:17.337 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:34:17.338 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:34:17.341 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:17.341 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55178
14:34:17.342 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55178
14:34:17.342 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:17.343 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:17.343 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:17.376 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/echo
14:34:17.403 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/echo
14:34:17.433 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55178/echo
14:34:17.457 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/echo
14:34:17.489 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/echo
14:34:17.531 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/echo
14:34:17.552 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55178/echo
14:34:17.763 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:55178/bot/large-inventory completed in 67 ms (HTTP 200, 20971521 decoded bytes)
14:34:17.776 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:55178/api/v1/internal/relocations completed in 0 ms (HTTP 200, 89 decoded bytes)
14:34:18.621 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:34:18.622 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:34:18.624 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:18.624 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55178
14:34:18.626 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55178
14:34:18.626 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:18.627 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:18.627 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:18.706 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55178/echo?access_token=<redacted>
14:34:20.129 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:34:20.131 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:34:20.133 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:20.134 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55178
14:34:20.135 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55178
14:34:20.135 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:20.135 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:20.136 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:20.171 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:55178/echo?access_token=<redacted>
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
    "nested": {
        "client_secret": "<redacted>"
    },
    "value": "kept",
    "password": "<redacted>"
}

14:34:20.173 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Tue, 15 Dec 2026 12:34:20 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
14:34:20.196 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:34:20.198 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:34:20.200 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:20.201 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:34:20.201 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:34:20.201 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:20.201 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:20.201 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:20.209 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:34:20.210 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:34:20.211 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:20.212 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:34:20.212 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:34:20.212 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:55202
14:34:20.212 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:20.213 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:20.215 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:34:20.216 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:34:20.216 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:34:20.216 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55202/done
14:34:20.216 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55202/login?redirectUri=http://127.0.0.1:55202/done
14:34:20.232 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:34:20.233 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:34:20.233 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55202/oauth2/authorization/keycloak
14:34:20.245 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55202/authorize
14:34:20.246 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:34:20.260 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:34:20.643 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55202/authenticate
14:34:20.643 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:34:20.644 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:34:20.675 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:34:20.685 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:34:20.686 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:34:20.686 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:34:20.698 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:34:20.699 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:34:20.699 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:34:20.699 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:34:20.701 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:34:20.701 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:34:20.704 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:20.705 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:34:20.705 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:34:20.705 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:20.705 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:20.705 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:20.719 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:34:20.721 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:34:20.723 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:20.724 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:34:20.724 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:34:20.724 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:55208
14:34:20.724 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:20.725 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:20.726 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:34:20.726 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:34:20.727 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:34:20.727 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55208/done
14:34:20.728 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55208/login?redirectUri=http://127.0.0.1:55208/done
14:34:20.740 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:34:20.740 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:34:20.741 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55208/oauth2/authorization/keycloak
14:34:20.751 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55208/authorize
14:34:20.751 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:34:20.762 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:34:20.789 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55208/authenticate
14:34:20.790 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:34:20.790 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:34:20.798 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:34:20.799 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:34:20.799 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:34:20.799 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:34:26.011 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:34:26.011 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:34:26.011 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:34:26.011 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:34:26.012 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:34:26.012 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:34:26.014 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:26.014 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:34:26.014 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:34:26.014 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:26.014 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:26.014 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:26.022 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:34:26.023 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:34:26.025 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:26.025 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:34:26.025 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:34:26.025 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:55215
14:34:26.026 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:26.026 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:26.027 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:34:26.027 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:34:26.027 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:34:26.027 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55215/done
14:34:26.027 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55215/login?redirectUri=http://127.0.0.1:55215/done
14:34:26.035 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:34:26.035 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:34:26.035 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55215/oauth2/authorization/keycloak
14:34:26.042 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55215/authorize
14:34:26.043 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:34:26.049 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:34:26.075 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55215/authenticate
14:34:26.075 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:34:26.076 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:34:26.084 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:34:26.084 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:34:26.084 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:34:26.084 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:34:31.292 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:34:31.293 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:34:31.293 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:34:31.293 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:34:31.796 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:34:31.796 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:34:31.796 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:34:31.796 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55215/done
14:34:31.796 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55215/login?redirectUri=http://127.0.0.1:55215/done
14:34:31.804 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:34:31.804 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:34:31.804 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55215/oauth2/authorization/keycloak
14:34:31.813 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55215/authorize
14:34:31.813 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:34:31.821 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:34:31.849 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55215/authenticate
14:34:31.849 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:34:31.849 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:34:31.858 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:34:31.858 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:34:31.858 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:34:31.858 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:34:37.068 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:34:37.068 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:34:37.068 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:34:37.068 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:34:37.068 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:34:37.069 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:34:37.070 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:37.070 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:34:37.071 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:34:37.072 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:37.072 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:37.072 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:37.080 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:34:37.081 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:34:37.083 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:37.083 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:34:37.083 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:34:37.084 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:55229
14:34:37.084 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:37.084 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:37.084 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:34:37.084 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:34:37.084 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:34:37.085 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55229/done
14:34:37.085 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55229/login?redirectUri=http://127.0.0.1:55229/done
14:34:37.097 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:34:37.097 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:34:37.097 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55229/oauth2/authorization/keycloak
14:34:37.105 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55229/authorize
14:34:37.106 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:34:37.112 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:34:37.136 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55229/authenticate
14:34:37.136 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:34:37.136 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:34:37.145 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:34:37.146 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:34:37.146 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:34:37.146 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:34:42.355 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:34:42.355 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:34:42.355 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:34:42.355 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:34:42.856 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:34:42.856 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:34:42.856 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:34:42.856 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:55229/done
14:34:42.856 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:55229/login?redirectUri=http://127.0.0.1:55229/done
14:34:42.863 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:34:42.863 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:34:42.863 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:55229/oauth2/authorization/keycloak
14:34:42.870 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:55229/authorize
14:34:42.870 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:34:42.875 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:34:42.899 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:55229/authenticate
14:34:42.899 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:34:42.899 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:34:42.909 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:34:42.909 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:34:42.909 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:34:42.909 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:34:42.918 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:34:42.918 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:55229/done
14:34:42.918 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:55229/done
14:34:42.926 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
14:34:42.926 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
14:34:42.926 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
14:34:42.926 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: <redacted>
14:34:42.931 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:34:42.932 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:34:42.934 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:42.935 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:34:42.935 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:34:42.935 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:42.935 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:42.936 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:43.161 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:34:43.162 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:34:43.164 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:43.164 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:34:43.164 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:34:43.165 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:43.165 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:43.165 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:43.176 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-97ace592-bf61-4354-8ef9-2cee8c530839 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-1029253467096033761\results.jsonl)
14:34:43.179 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
14:34:43.186 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-1029253467096033761\results.jsonl)
14:34:43.267 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:34:43.275 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-0dff1385-b021-4e27-a54d-7f7332fe7c32 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-1029253467096033761\results.jsonl)
14:34:43.284 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-1a81eb47-26a0-4639-9007-a5f8123495c5 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-1029253467096033761\results.jsonl)
14:34:43.312 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:34:43.314 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-9240d20f-9e87-4590-83cc-a5da6a6350e8 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-1029253467096033761\results.jsonl)
14:34:43.332 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:34:43.335 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:34:43.336 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:34:43.338 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:43.338 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:34:43.339 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:34:43.339 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:43.339 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:43.339 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:43.362 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
14:34:43.690 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:34:43.715 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:34:43.899 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
14:34:43.972 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:34:43.972 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:34:44.024 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:34:44.082 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
14:34:44.160 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
14:34:44.303 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
14:34:44.326 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
14:34:44.329 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
14:34:44.345 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
14:34:44.350 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:34:44.352 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
14:34:44.353 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
14:34:44.353 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
14:34:44.355 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
14:34:44.390 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:34:44.391 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:34:44.393 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:44.394 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:34:44.394 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:34:44.394 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:44.394 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:44.394 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:44.397 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:34:44.398 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:34:44.401 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:34:44.401 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:34:44.401 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:34:44.401 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:34:44.401 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:34:44.401 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:34:44.475 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:34:44.496 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:34:44.736 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:34:44.759 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:34:44.788 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:34:44.832 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:34:45.561 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:34:45.585 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:34:45.614 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:34:45.642 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:34:45.980 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
14:34:45.985 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:34:46.012 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
14:34:46.014 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:34:46.252 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:34:46.281 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:34:46.296 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:34:46.318 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:34:46.347 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


14:34:46.434 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:34:46.434 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:34:46.434 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:34:46.435 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:34:46.514 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:34:46.537 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:34:46.552 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:34:46.568 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:34:46.590 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:34:46.598 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:34:46.608 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:34:46.617 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:34:46.627 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:34:46.637 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:34:46.646 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:34:46.656 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:34:46.662 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
14:34:53.613 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:34:53.613 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:34:53.649 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 51.95 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  57.117 s
[INFO] Finished at: 2026-12-15T14:34:54+02:00
[INFO] ------------------------------------------------------------------------
