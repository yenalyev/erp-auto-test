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
2026-12-15T12:16:28.636085500Z main ERROR Log4j API could not find a logging provider.
14:16:29.066 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:16:29.080 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:16:29.182 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:29.210 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:16:29.211 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:16:29.212 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:16:29.213 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:16:29.214 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:30.973 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-8493554217516918018\results.jsonl
14:16:31.254 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:16:31.258 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:16:31.264 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:31.265 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:52272
14:16:31.265 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:52272
14:16:31.266 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:16:31.266 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:16:31.267 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:33.861 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/echo
14:16:34.935 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/slow
14:16:35.306 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/echo
14:16:36.341 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/slow
14:16:36.416 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:52272/echo
14:16:37.449 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:52272/slow
14:16:37.496 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/echo
14:16:38.516 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/slow
14:16:38.546 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/echo
14:16:39.568 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/slow
14:16:39.582 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:16:39.584 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:16:39.587 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:39.588 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:52272
14:16:39.588 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:52272
14:16:39.588 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:16:39.589 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:16:39.589 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:39.615 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:16:39.617 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:16:39.623 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:39.624 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:52272
14:16:39.624 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:52272
14:16:39.625 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:16:39.625 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:16:39.626 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:39.670 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/echo
14:16:39.706 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/echo
14:16:39.741 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:52272/echo
14:16:39.786 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/echo
14:16:39.831 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/echo
14:16:39.893 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/echo
14:16:39.927 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:52272/echo
14:16:40.233 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:52272/bot/large-inventory completed in 95 ms (HTTP 200, 20971521 decoded bytes)
14:16:40.264 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:52272/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
14:16:42.054 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:16:42.055 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:16:42.059 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:42.059 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:52272
14:16:42.059 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:52272
14:16:42.060 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:16:42.060 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:16:42.060 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:42.154 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:52272/echo?access_token=<redacted>
14:16:43.578 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:16:43.580 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:16:43.584 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:43.585 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:52272
14:16:43.586 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:52272
14:16:43.587 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:16:43.587 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:16:43.587 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:43.624 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:52272/echo?access_token=<redacted>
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
    "password": "<redacted>",
    "nested": {
        "client_secret": "<redacted>"
    }
}

14:16:43.625 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Tue, 15 Dec 2026 12:16:43 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
14:16:43.663 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:16:43.666 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:16:43.673 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:43.673 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:16:43.675 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:16:43.675 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:16:43.676 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:16:43.677 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:43.687 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:16:43.689 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:16:43.695 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:43.695 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:16:43.696 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:16:43.697 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:52323
14:16:43.697 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:16:43.698 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:43.702 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:16:43.703 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:16:43.703 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:16:43.703 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:52323/done
14:16:43.703 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:52323/login?redirectUri=http://127.0.0.1:52323/done
14:16:43.722 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:16:43.723 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:16:43.723 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:52323/oauth2/authorization/keycloak
14:16:43.740 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:52323/authorize
14:16:43.740 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:16:43.757 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:16:44.211 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:52323/authenticate
14:16:44.211 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:16:44.212 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:16:44.247 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:16:44.262 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:16:44.262 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:16:44.263 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:16:44.279 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:16:44.279 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:16:44.280 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:16:44.280 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:16:44.283 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:16:44.286 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:16:44.293 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:44.294 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:16:44.295 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:16:44.295 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:16:44.296 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:16:44.297 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:44.320 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:16:44.324 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:16:44.328 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:44.329 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:16:44.329 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:16:44.330 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:52332
14:16:44.330 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:16:44.330 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:44.332 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:16:44.332 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:16:44.333 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:16:44.333 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:52332/done
14:16:44.333 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:52332/login?redirectUri=http://127.0.0.1:52332/done
14:16:44.353 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:16:44.354 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:16:44.354 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:52332/oauth2/authorization/keycloak
14:16:44.367 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:52332/authorize
14:16:44.367 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:16:44.380 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:16:44.429 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:52332/authenticate
14:16:44.429 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:16:44.429 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:16:44.437 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:16:44.437 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:16:44.437 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:16:44.437 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:16:49.649 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:16:49.649 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:16:49.649 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:16:49.649 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:16:49.649 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:16:49.651 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:16:49.655 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:49.655 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:16:49.656 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:16:49.656 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:16:49.656 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:16:49.657 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:49.669 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:16:49.671 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:16:49.675 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:16:49.675 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:16:49.676 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:16:49.677 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:52352
14:16:49.677 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:16:49.678 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:16:49.680 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:16:49.681 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:16:49.681 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:16:49.681 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:52352/done
14:16:49.681 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:52352/login?redirectUri=http://127.0.0.1:52352/done
14:16:49.693 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:16:49.693 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:16:49.694 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:52352/oauth2/authorization/keycloak
14:16:49.705 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:52352/authorize
14:16:49.705 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:16:49.718 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:16:49.765 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:52352/authenticate
14:16:49.765 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:16:49.765 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:16:49.778 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:16:49.778 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:16:49.779 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:16:49.779 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:16:54.991 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:16:54.992 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:16:54.992 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:16:54.992 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:16:55.494 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:16:55.494 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:16:55.494 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:16:55.494 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:52352/done
14:16:55.494 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:52352/login?redirectUri=http://127.0.0.1:52352/done
14:16:55.502 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:16:55.502 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:16:55.502 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:52352/oauth2/authorization/keycloak
14:16:55.512 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:52352/authorize
14:16:55.512 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:16:55.521 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:16:55.557 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:52352/authenticate
14:16:55.557 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:16:55.557 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:16:55.569 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:16:55.569 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:16:55.569 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:16:55.570 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:17:00.784 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:17:00.784 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:17:00.784 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:17:00.784 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:17:00.784 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:17:00.785 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:17:00.787 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:17:00.787 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:17:00.787 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:17:00.787 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:17:00.788 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:17:00.788 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:17:00.796 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:17:00.797 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:17:00.800 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:17:00.800 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:17:00.800 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:17:00.800 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:52400
14:17:00.801 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:17:00.801 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:17:00.801 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:17:00.802 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:17:00.802 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:17:00.802 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:52400/done
14:17:00.802 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:52400/login?redirectUri=http://127.0.0.1:52400/done
14:17:00.812 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:17:00.812 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:17:00.812 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:52400/oauth2/authorization/keycloak
14:17:00.820 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:52400/authorize
14:17:00.820 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:17:00.827 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:17:00.859 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:52400/authenticate
14:17:00.859 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:17:00.859 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:17:00.868 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:17:00.869 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:17:00.869 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:17:00.869 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:17:06.078 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:17:06.078 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:17:06.078 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:17:06.078 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:17:06.580 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:17:06.580 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:17:06.580 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:17:06.580 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:52400/done
14:17:06.580 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:52400/login?redirectUri=http://127.0.0.1:52400/done
14:17:06.587 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:17:06.587 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:17:06.587 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:52400/oauth2/authorization/keycloak
14:17:06.595 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:52400/authorize
14:17:06.595 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:17:06.602 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:17:06.645 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:52400/authenticate
14:17:06.645 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:17:06.645 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:17:06.656 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:17:06.657 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:17:06.657 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:17:06.657 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:17:06.668 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:17:06.668 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:52400/done
14:17:06.669 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:52400/done
14:17:06.679 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
14:17:06.679 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
14:17:06.679 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
14:17:06.680 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: <redacted>
14:17:06.686 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:17:06.688 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:17:06.692 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:17:06.693 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:17:06.693 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:17:06.693 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:17:06.693 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:17:06.693 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:17:07.113 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:17:07.114 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:17:07.116 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:17:07.117 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:17:07.117 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:17:07.117 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:17:07.117 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:17:07.117 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:17:07.131 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-a7175ef9-a76c-4df9-be59-e15123d6d582 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-2783867317985792710\results.jsonl)
14:17:07.135 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
14:17:07.143 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-2783867317985792710\results.jsonl)
14:17:07.233 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:17:07.245 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-c9a78e09-b643-447c-897c-d7105a908044 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-2783867317985792710\results.jsonl)
14:17:07.254 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-819b5c22-b2f5-4597-9f56-98e9822e8771 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-2783867317985792710\results.jsonl)
14:17:07.278 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:17:07.281 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-90d31420-f293-46a2-8736-cee28dfeaca5 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-2783867317985792710\results.jsonl)
14:17:07.300 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:17:07.304 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:17:07.306 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:17:07.310 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:17:07.310 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:17:07.310 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:17:07.310 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:17:07.310 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:17:07.311 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:17:07.349 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
14:17:08.044 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:17:08.074 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:17:08.336 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
14:17:08.584 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:17:08.584 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:17:08.684 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:17:08.748 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
14:17:08.863 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
14:17:09.075 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
14:17:09.101 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
14:17:09.106 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
14:17:09.124 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
14:17:09.132 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:17:09.133 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
14:17:09.135 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
14:17:09.135 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
14:17:09.136 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
14:17:09.179 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:17:09.181 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:17:09.185 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:17:09.185 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:17:09.186 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:17:09.186 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:17:09.186 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:17:09.186 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:17:09.189 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:17:09.191 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:17:09.195 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:17:09.195 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:17:09.196 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:17:09.196 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:17:09.196 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:17:09.196 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:17:09.291 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:17:09.324 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:17:09.685 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:17:09.729 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:17:09.800 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:17:09.859 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:17:10.817 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:17:10.849 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:17:10.876 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:17:10.905 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:17:11.513 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
14:17:11.518 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:17:11.552 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
14:17:11.555 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:17:11.821 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:17:11.852 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:17:11.872 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:17:11.898 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:17:11.921 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


14:17:12.038 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:17:12.039 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:17:12.039 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:17:12.039 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:17:12.143 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:17:12.159 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:17:12.175 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:17:12.192 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:17:12.216 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:17:12.230 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:17:12.244 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:17:12.255 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:17:12.267 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:17:12.279 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:17:12.290 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:17:12.300 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:17:12.308 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
14:17:21.107 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:17:21.107 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:17:21.150 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 59.21 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:07 min
[INFO] Finished at: 2026-12-15T14:17:21+02:00
[INFO] ------------------------------------------------------------------------
