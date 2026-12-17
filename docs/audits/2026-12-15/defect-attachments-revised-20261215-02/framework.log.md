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
2026-12-15T13:03:45.884105800Z main ERROR Log4j API could not find a logging provider.
15:03:46.275 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
15:03:46.289 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
15:03:46.408 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:03:46.447 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
15:03:46.449 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
15:03:46.450 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:03:46.451 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
15:03:46.453 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:03:47.747 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-8014576939966464544\results.jsonl
15:03:47.895 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
15:03:47.896 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
15:03:47.899 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:03:47.899 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:56236
15:03:47.899 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:56236
15:03:47.900 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:03:47.900 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:03:47.900 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:03:49.857 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/echo
15:03:50.937 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/slow
15:03:51.247 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/echo
15:03:52.298 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/slow
15:03:52.373 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:56236/echo
15:03:53.413 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:56236/slow
15:03:53.462 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/echo
15:03:54.494 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/slow
15:03:54.535 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/echo
15:03:55.565 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/slow
15:03:55.579 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
15:03:55.580 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
15:03:55.585 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:03:55.586 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:56236
15:03:55.587 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:56236
15:03:55.587 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:03:55.588 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:03:55.589 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:03:55.618 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
15:03:55.619 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
15:03:55.622 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:03:55.623 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:56236
15:03:55.624 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:56236
15:03:55.625 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:03:55.626 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:03:55.628 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:03:55.673 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/echo
15:03:55.717 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/echo
15:03:55.764 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:56236/echo
15:03:55.802 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/echo
15:03:55.849 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/echo
15:03:55.902 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/echo
15:03:55.931 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:56236/echo
15:03:56.222 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:56236/bot/large-inventory completed in 92 ms (HTTP 200, 20971521 decoded bytes)
15:03:56.231 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:56236/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
15:03:57.414 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
15:03:57.414 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
15:03:57.431 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:03:57.431 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:56236
15:03:57.431 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:56236
15:03:57.434 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:03:57.434 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:03:57.434 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:03:57.524 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:56236/echo?access_token=<redacted>
15:03:59.085 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
15:03:59.086 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
15:03:59.090 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:03:59.092 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:56236
15:03:59.092 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:56236
15:03:59.093 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:03:59.094 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:03:59.095 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:03:59.157 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:56236/echo?access_token=<redacted>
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

15:03:59.168 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Tue, 15 Dec 2026 13:03:59 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
15:03:59.208 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
15:03:59.210 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
15:03:59.214 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:03:59.215 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
15:03:59.216 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
15:03:59.217 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:03:59.217 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:03:59.218 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:03:59.228 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
15:03:59.229 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
15:03:59.231 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:03:59.233 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
15:03:59.233 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
15:03:59.234 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62827
15:03:59.235 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:03:59.236 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:03:59.239 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
15:03:59.240 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
15:03:59.240 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
15:03:59.240 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62827/done
15:03:59.241 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62827/login?redirectUri=http://127.0.0.1:62827/done
15:03:59.264 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
15:03:59.265 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
15:03:59.265 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62827/oauth2/authorization/keycloak
15:03:59.281 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62827/authorize
15:03:59.282 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
15:03:59.298 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
15:03:59.654 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62827/authenticate
15:03:59.654 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
15:03:59.655 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
15:03:59.687 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
15:03:59.697 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
15:03:59.697 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
15:03:59.698 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
15:03:59.711 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
15:03:59.711 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
15:03:59.711 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
15:03:59.711 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
15:03:59.714 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
15:03:59.715 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
15:03:59.717 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:03:59.718 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
15:03:59.718 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
15:03:59.718 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:03:59.718 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:03:59.719 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:03:59.741 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
15:03:59.742 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
15:03:59.746 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:03:59.746 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
15:03:59.747 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
15:03:59.747 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62834
15:03:59.748 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:03:59.748 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:03:59.750 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
15:03:59.751 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
15:03:59.751 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
15:03:59.752 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62834/done
15:03:59.752 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62834/login?redirectUri=http://127.0.0.1:62834/done
15:03:59.769 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
15:03:59.769 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
15:03:59.770 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62834/oauth2/authorization/keycloak
15:03:59.783 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62834/authorize
15:03:59.784 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
15:03:59.797 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
15:03:59.836 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62834/authenticate
15:03:59.836 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
15:03:59.836 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
15:03:59.845 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
15:03:59.846 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
15:03:59.846 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
15:03:59.846 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
15:04:05.058 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
15:04:05.059 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
15:04:05.059 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
15:04:05.059 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
15:04:05.059 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
15:04:05.059 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
15:04:05.061 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:04:05.061 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
15:04:05.061 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
15:04:05.061 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:04:05.062 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:04:05.062 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:04:05.072 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
15:04:05.073 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
15:04:05.075 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:04:05.075 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
15:04:05.075 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
15:04:05.075 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62841
15:04:05.075 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:04:05.076 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:04:05.077 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
15:04:05.077 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
15:04:05.077 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
15:04:05.077 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62841/done
15:04:05.077 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62841/login?redirectUri=http://127.0.0.1:62841/done
15:04:05.086 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
15:04:05.086 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
15:04:05.086 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62841/oauth2/authorization/keycloak
15:04:05.093 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62841/authorize
15:04:05.093 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
15:04:05.100 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
15:04:05.121 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62841/authenticate
15:04:05.121 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
15:04:05.121 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
15:04:05.130 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
15:04:05.131 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
15:04:05.131 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
15:04:05.131 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
15:04:10.353 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
15:04:10.354 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
15:04:10.354 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
15:04:10.354 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
15:04:10.856 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
15:04:10.856 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
15:04:10.856 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
15:04:10.856 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62841/done
15:04:10.856 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62841/login?redirectUri=http://127.0.0.1:62841/done
15:04:10.865 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
15:04:10.865 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
15:04:10.865 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62841/oauth2/authorization/keycloak
15:04:10.875 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62841/authorize
15:04:10.875 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
15:04:10.884 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
15:04:10.921 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62841/authenticate
15:04:10.922 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
15:04:10.922 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
15:04:10.931 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
15:04:10.932 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
15:04:10.932 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
15:04:10.932 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
15:04:16.147 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
15:04:16.148 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
15:04:16.148 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
15:04:16.148 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
15:04:16.148 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
15:04:16.149 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
15:04:16.149 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:04:16.149 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
15:04:16.149 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
15:04:16.149 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:04:16.149 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:04:16.149 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:04:16.157 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
15:04:16.157 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
15:04:16.164 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:04:16.164 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
15:04:16.165 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
15:04:16.165 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62860
15:04:16.165 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:04:16.165 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:04:16.165 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
15:04:16.165 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
15:04:16.165 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
15:04:16.165 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62860/done
15:04:16.165 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62860/login?redirectUri=http://127.0.0.1:62860/done
15:04:16.173 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
15:04:16.173 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
15:04:16.173 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62860/oauth2/authorization/keycloak
15:04:16.187 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62860/authorize
15:04:16.188 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
15:04:16.190 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
15:04:16.218 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62860/authenticate
15:04:16.218 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
15:04:16.218 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
15:04:16.227 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
15:04:16.227 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
15:04:16.227 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
15:04:16.227 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
15:04:21.440 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
15:04:21.440 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
15:04:21.440 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
15:04:21.440 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
15:04:21.953 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
15:04:21.953 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
15:04:21.953 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
15:04:21.953 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62860/done
15:04:21.953 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62860/login?redirectUri=http://127.0.0.1:62860/done
15:04:21.960 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
15:04:21.960 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
15:04:21.960 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62860/oauth2/authorization/keycloak
15:04:21.966 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62860/authorize
15:04:21.966 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
15:04:21.972 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
15:04:21.992 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62860/authenticate
15:04:21.993 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
15:04:21.993 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
15:04:22.001 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
15:04:22.001 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
15:04:22.002 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
15:04:22.002 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
15:04:22.010 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
15:04:22.010 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:62860/done
15:04:22.011 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:62860/done
15:04:22.019 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
15:04:22.019 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
15:04:22.019 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
15:04:22.020 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: <redacted>
15:04:22.026 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
15:04:22.026 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
15:04:22.028 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:04:22.029 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
15:04:22.029 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
15:04:22.029 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:04:22.030 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:04:22.030 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:04:22.312 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
15:04:22.313 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
15:04:22.316 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:04:22.316 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
15:04:22.316 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
15:04:22.316 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:04:22.317 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:04:22.317 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:04:22.329 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-0307c786-04a8-4d7e-840c-ca2804a3bcdf (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-9024564375184877811\results.jsonl)
15:04:22.333 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
15:04:22.340 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-9024564375184877811\results.jsonl)
15:04:22.416 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
15:04:22.425 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-b68e6ccf-5616-4951-a2a5-664962d7ff0b (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-9024564375184877811\results.jsonl)
15:04:22.432 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-924d8be6-bd12-4053-b2c2-f52ecb30c36a (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-9024564375184877811\results.jsonl)
15:04:22.451 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
15:04:22.452 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-adeef18d-225b-4dbf-bd8a-ab25a1630951 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-9024564375184877811\results.jsonl)
15:04:22.471 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
15:04:22.474 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
15:04:22.474 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
15:04:22.477 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:04:22.477 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
15:04:22.477 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
15:04:22.477 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:04:22.477 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:04:22.478 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:04:22.505 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
15:04:22.875 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
15:04:22.899 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
15:04:23.104 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
15:04:23.176 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
15:04:23.176 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
15:04:23.201 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
15:04:23.236 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
15:04:23.300 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
15:04:23.428 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
15:04:23.451 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
15:04:23.455 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
15:04:23.468 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
15:04:23.475 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
15:04:23.476 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
15:04:23.477 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
15:04:23.478 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
15:04:23.480 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
15:04:23.526 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
15:04:23.527 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
15:04:23.529 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:04:23.530 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
15:04:23.530 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
15:04:23.530 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:04:23.530 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:04:23.530 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:04:23.532 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
15:04:23.534 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
15:04:23.536 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
15:04:23.537 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
15:04:23.537 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
15:04:23.537 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
15:04:23.537 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
15:04:23.538 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
15:04:23.634 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
15:04:23.665 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
15:04:23.894 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
15:04:23.918 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
15:04:23.954 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
15:04:24.017 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:04:24.919 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:04:24.942 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:04:24.963 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:04:24.988 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
15:04:25.317 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
15:04:25.321 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
15:04:25.348 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
15:04:25.350 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
15:04:25.594 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

15:04:25.622 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

15:04:25.639 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

15:04:25.661 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

15:04:25.678 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


15:04:25.764 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
15:04:25.765 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
15:04:25.765 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
15:04:25.765 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
15:04:25.843 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
15:04:25.856 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
15:04:25.869 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
15:04:25.882 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
15:04:25.896 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

15:04:25.903 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

15:04:25.911 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

15:04:25.919 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

15:04:25.932 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

15:04:25.941 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

15:04:25.950 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

15:04:25.961 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

15:04:25.966 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
15:04:33.101 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
15:04:33.101 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
15:04:33.141 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 51.75 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  57.008 s
[INFO] Finished at: 2026-12-15T15:04:33+02:00
[INFO] ------------------------------------------------------------------------
