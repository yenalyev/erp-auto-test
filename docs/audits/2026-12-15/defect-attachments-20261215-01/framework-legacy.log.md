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
2026-12-15T12:29:29.966756600Z main ERROR Log4j API could not find a logging provider.
14:29:30.241 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:29:30.253 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:29:30.341 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:30.368 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:29:30.369 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:29:30.370 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:29:30.370 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:29:30.371 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:31.868 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-7639371264292175618\results.jsonl
14:29:32.093 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:29:32.095 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:29:32.098 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:32.099 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:49517
14:29:32.100 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:49517
14:29:32.100 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:29:32.100 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:32.101 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:34.062 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/echo
14:29:35.127 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/slow
14:29:35.371 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/echo
14:29:36.409 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/slow
14:29:36.456 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:49517/echo
14:29:37.477 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:49517/slow
14:29:37.515 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/echo
14:29:38.535 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/slow
14:29:38.575 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/echo
14:29:39.600 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/slow
14:29:39.609 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:29:39.610 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:29:39.613 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:39.613 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:49517
14:29:39.613 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:49517
14:29:39.614 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:29:39.614 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:39.614 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:39.629 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:29:39.630 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:29:39.632 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:39.632 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:49517
14:29:39.633 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:49517
14:29:39.633 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:29:39.633 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:39.634 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:39.664 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/echo
14:29:39.692 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/echo
14:29:39.719 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:49517/echo
14:29:39.746 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/echo
14:29:39.783 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/echo
14:29:39.821 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/echo
14:29:39.848 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:49517/echo
14:29:40.078 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:49517/bot/large-inventory completed in 72 ms (HTTP 200, 20971521 decoded bytes)
14:29:40.091 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:49517/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
14:29:41.080 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:29:41.081 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:29:41.084 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:41.084 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:49517
14:29:41.085 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:49517
14:29:41.085 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:29:41.085 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:41.086 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:41.151 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:49517/echo?access_token=<redacted>
14:29:42.223 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:29:42.225 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:29:42.227 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:42.228 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:49517
14:29:42.228 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:49517
14:29:42.228 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:29:42.229 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:42.229 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:42.258 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:49517/echo?access_token=<redacted>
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

14:29:42.259 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Tue, 15 Dec 2026 12:29:42 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
14:29:42.284 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:29:42.286 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:29:42.288 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:42.288 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:29:42.289 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:29:42.289 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:29:42.289 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:42.289 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:42.296 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:29:42.297 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:29:42.298 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:42.299 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:29:42.299 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:29:42.300 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:49541
14:29:42.300 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:42.300 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:42.303 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:29:42.303 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:29:42.304 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:29:42.304 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49541/done
14:29:42.304 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49541/login?redirectUri=http://127.0.0.1:49541/done
14:29:42.318 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:29:42.318 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:29:42.318 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49541/oauth2/authorization/keycloak
14:29:42.329 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49541/authorize
14:29:42.329 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:29:42.340 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:29:42.705 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49541/authenticate
14:29:42.706 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:29:42.706 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:29:42.732 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:29:42.739 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:29:42.739 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:29:42.739 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:29:42.752 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:29:42.752 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:29:42.752 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:29:42.752 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:29:42.754 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:29:42.755 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:29:42.758 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:42.759 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:29:42.760 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:29:42.760 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:29:42.760 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:42.761 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:42.771 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:29:42.772 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:29:42.774 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:42.775 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:29:42.775 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:29:42.775 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:49547
14:29:42.776 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:42.776 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:42.777 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:29:42.778 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:29:42.778 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:29:42.778 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49547/done
14:29:42.779 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49547/login?redirectUri=http://127.0.0.1:49547/done
14:29:42.791 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:29:42.791 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:29:42.791 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49547/oauth2/authorization/keycloak
14:29:42.801 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49547/authorize
14:29:42.801 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:29:42.811 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:29:42.836 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49547/authenticate
14:29:42.837 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:29:42.837 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:29:42.845 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:29:42.846 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:29:42.846 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:29:42.846 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:29:48.057 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:29:48.057 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:29:48.057 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:29:48.057 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:29:48.057 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:29:48.059 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:29:48.061 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:48.062 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:29:48.062 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:29:48.063 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:29:48.063 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:48.063 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:48.075 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:29:48.076 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:29:48.079 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:48.079 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:29:48.080 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:29:48.081 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:49555
14:29:48.081 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:48.082 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:48.084 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:29:48.084 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:29:48.084 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:29:48.084 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49555/done
14:29:48.084 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49555/login?redirectUri=http://127.0.0.1:49555/done
14:29:48.096 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:29:48.096 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:29:48.096 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49555/oauth2/authorization/keycloak
14:29:48.107 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49555/authorize
14:29:48.107 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:29:48.119 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:29:48.157 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49555/authenticate
14:29:48.157 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:29:48.157 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:29:48.169 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:29:48.169 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:29:48.169 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:29:48.169 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:29:53.380 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:29:53.380 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:29:53.380 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:29:53.380 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:29:53.883 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:29:53.883 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:29:53.883 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:29:53.883 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49555/done
14:29:53.883 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49555/login?redirectUri=http://127.0.0.1:49555/done
14:29:53.890 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:29:53.891 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:29:53.891 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49555/oauth2/authorization/keycloak
14:29:53.900 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49555/authorize
14:29:53.901 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:29:53.908 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:29:53.937 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49555/authenticate
14:29:53.937 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:29:53.937 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:29:53.947 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:29:53.948 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:29:53.948 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:29:53.948 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:29:59.158 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:29:59.158 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:29:59.158 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:29:59.158 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:29:59.158 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:29:59.159 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:29:59.160 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:59.160 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:29:59.161 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:29:59.161 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:29:59.161 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:59.161 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:59.169 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:29:59.170 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:29:59.172 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:29:59.172 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:29:59.172 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:29:59.172 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:49571
14:29:59.172 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:29:59.173 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:29:59.173 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:29:59.173 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:29:59.173 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:29:59.173 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49571/done
14:29:59.173 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49571/login?redirectUri=http://127.0.0.1:49571/done
14:29:59.183 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:29:59.183 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:29:59.183 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49571/oauth2/authorization/keycloak
14:29:59.190 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49571/authorize
14:29:59.191 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:29:59.196 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:29:59.214 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49571/authenticate
14:29:59.214 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:29:59.214 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:29:59.221 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:29:59.222 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:29:59.222 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:29:59.222 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:30:04.430 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:30:04.430 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:30:04.430 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:30:04.430 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:30:04.932 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:30:04.932 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:30:04.932 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:30:04.933 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49571/done
14:30:04.933 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49571/login?redirectUri=http://127.0.0.1:49571/done
14:30:04.940 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:30:04.940 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:30:04.940 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49571/oauth2/authorization/keycloak
14:30:04.946 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49571/authorize
14:30:04.946 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:30:04.953 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:30:04.979 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49571/authenticate
14:30:04.979 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:30:04.979 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:30:04.988 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:30:04.989 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:30:04.989 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:30:04.989 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:30:04.997 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:30:04.997 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:49571/done
14:30:04.997 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:49571/done
14:30:05.006 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
14:30:05.006 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
14:30:05.006 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
14:30:05.006 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: <redacted>
14:30:05.012 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:30:05.013 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:30:05.014 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:30:05.015 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:30:05.015 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:30:05.016 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:30:05.016 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:30:05.016 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:30:05.293 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:30:05.294 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:30:05.296 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:30:05.296 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:30:05.296 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:30:05.296 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:30:05.296 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:30:05.298 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:30:05.308 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-bb9eb17d-8823-4ff6-9b8f-000e6f043cf9 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-11055155434897740238\results.jsonl)
14:30:05.311 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
14:30:05.319 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-11055155434897740238\results.jsonl)
14:30:05.395 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:30:05.404 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-d95102d7-c867-4c2c-a1c0-b89e04e32ed4 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-11055155434897740238\results.jsonl)
14:30:05.411 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-04c3dbe4-70bf-486a-8815-ecf9dad46039 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-11055155434897740238\results.jsonl)
14:30:05.432 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:30:05.433 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-03e3fdb8-c3db-49a9-83cd-2d46c566578c (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-11055155434897740238\results.jsonl)
14:30:05.450 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:30:05.453 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:30:05.454 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:30:05.455 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:30:05.456 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:30:05.456 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:30:05.456 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:30:05.456 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:30:05.456 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:30:05.479 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
14:30:05.842 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:30:05.864 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:30:06.073 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
14:30:06.171 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:30:06.171 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:30:06.206 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:30:06.253 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
14:30:06.337 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
14:30:06.503 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
14:30:06.526 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
14:30:06.530 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
14:30:06.548 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
14:30:06.554 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:30:06.556 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
14:30:06.558 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
14:30:06.558 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
14:30:06.559 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
14:30:06.603 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:30:06.604 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:30:06.606 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:30:06.606 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:30:06.606 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:30:06.607 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:30:06.607 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:30:06.607 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:30:06.609 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:30:06.610 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:30:06.612 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:30:06.612 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:30:06.612 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:30:06.613 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:30:06.613 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:30:06.613 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:30:06.690 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:30:06.720 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:30:06.986 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:30:07.017 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:30:07.054 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:30:07.111 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:30:07.949 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:30:07.972 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:30:07.989 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:30:08.009 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:30:08.459 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
14:30:08.465 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:30:08.492 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
14:30:08.495 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:30:08.864 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:30:08.910 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:30:08.947 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:30:08.994 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:30:09.021 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


14:30:09.143 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:30:09.144 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:30:09.144 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:30:09.144 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:30:09.254 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:30:09.273 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:30:09.293 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:30:09.314 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:30:09.339 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:30:09.349 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:30:09.362 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:30:09.374 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:30:09.385 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:30:09.399 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:30:09.409 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:30:09.419 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:30:09.424 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
14:30:16.437 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:30:16.438 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:30:16.465 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 51.35 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  55.856 s
[INFO] Finished at: 2026-12-15T14:30:16+02:00
[INFO] ------------------------------------------------------------------------
