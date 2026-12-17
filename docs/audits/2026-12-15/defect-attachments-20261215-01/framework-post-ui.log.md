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
2026-12-15T12:21:30.150375Z main ERROR Log4j API could not find a logging provider.
14:21:30.523 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:21:30.533 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:21:30.623 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:30.655 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:21:30.656 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:21:30.657 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:21:30.657 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:21:30.658 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:32.444 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-6000049488838694374\results.jsonl
14:21:32.657 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:21:32.659 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:21:32.663 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:32.663 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:62459
14:21:32.664 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:62459
14:21:32.665 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:21:32.665 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:32.666 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:34.601 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/echo
14:21:35.655 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/slow
14:21:35.855 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/echo
14:21:36.895 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/slow
14:21:36.951 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:62459/echo
14:21:37.975 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:62459/slow
14:21:38.015 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/echo
14:21:39.033 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/slow
14:21:39.057 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/echo
14:21:40.080 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/slow
14:21:40.090 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:21:40.091 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:21:40.093 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:40.094 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:62459
14:21:40.094 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:62459
14:21:40.095 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:21:40.095 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:40.095 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:40.116 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:21:40.118 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:21:40.120 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:40.121 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:62459
14:21:40.122 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:62459
14:21:40.122 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:21:40.122 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:40.123 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:40.159 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/echo
14:21:40.192 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/echo
14:21:40.221 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:62459/echo
14:21:40.244 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/echo
14:21:40.271 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/echo
14:21:40.306 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/echo
14:21:40.328 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:62459/echo
14:21:40.599 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:62459/bot/large-inventory completed in 92 ms (HTTP 200, 20971521 decoded bytes)
14:21:40.620 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:62459/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
14:21:41.544 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:21:41.545 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:21:41.547 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:41.547 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:62459
14:21:41.547 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:62459
14:21:41.547 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:21:41.548 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:41.548 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:41.622 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62459/echo?access_token=<redacted>
14:21:42.673 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:21:42.674 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:21:42.677 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:42.678 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:62459
14:21:42.678 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:62459
14:21:42.679 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:21:42.679 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:42.680 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:42.717 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:62459/echo?access_token=<redacted>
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

14:21:42.719 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Tue, 15 Dec 2026 12:21:42 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
14:21:42.746 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:21:42.748 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:21:42.751 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:42.752 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:21:42.753 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:21:42.753 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:21:42.753 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:42.754 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:42.762 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:21:42.764 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:21:42.767 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:42.767 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:21:42.768 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:21:42.768 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62490
14:21:42.768 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:42.769 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:42.772 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:21:42.773 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:21:42.773 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:21:42.773 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62490/done
14:21:42.773 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62490/login?redirectUri=http://127.0.0.1:62490/done
14:21:42.792 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:21:42.793 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:21:42.793 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62490/oauth2/authorization/keycloak
14:21:42.805 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62490/authorize
14:21:42.805 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:21:42.819 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:21:43.193 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62490/authenticate
14:21:43.193 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:21:43.194 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:21:43.224 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:21:43.235 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:21:43.235 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:21:43.235 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:21:43.248 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:21:43.249 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:21:43.249 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:21:43.249 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:21:43.251 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:21:43.253 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:21:43.256 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:43.257 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:21:43.257 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:21:43.258 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:21:43.258 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:43.258 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:43.269 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:21:43.271 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:21:43.274 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:43.274 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:21:43.275 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:21:43.276 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62498
14:21:43.277 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:43.277 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:43.279 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:21:43.279 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:21:43.279 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:21:43.280 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62498/done
14:21:43.280 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62498/login?redirectUri=http://127.0.0.1:62498/done
14:21:43.294 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:21:43.295 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:21:43.295 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62498/oauth2/authorization/keycloak
14:21:43.307 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62498/authorize
14:21:43.307 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:21:43.318 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:21:43.363 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62498/authenticate
14:21:43.363 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:21:43.363 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:21:43.373 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:21:43.374 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:21:43.374 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:21:43.374 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:21:48.586 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:21:48.587 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:21:48.587 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:21:48.587 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:21:48.587 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:21:48.589 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:21:48.594 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:48.594 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:21:48.595 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:21:48.596 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:21:48.596 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:48.597 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:48.612 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:21:48.614 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:21:48.617 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:48.617 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:21:48.618 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:21:48.618 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62511
14:21:48.619 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:48.619 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:48.622 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:21:48.622 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:21:48.622 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:21:48.622 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62511/done
14:21:48.622 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62511/login?redirectUri=http://127.0.0.1:62511/done
14:21:48.636 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:21:48.636 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:21:48.636 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62511/oauth2/authorization/keycloak
14:21:48.648 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62511/authorize
14:21:48.649 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:21:48.660 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:21:48.698 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62511/authenticate
14:21:48.699 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:21:48.699 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:21:48.710 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:21:48.711 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:21:48.711 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:21:48.711 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:21:53.922 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:21:53.922 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:21:53.922 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:21:53.922 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:21:54.424 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:21:54.424 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:21:54.424 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:21:54.424 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62511/done
14:21:54.424 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62511/login?redirectUri=http://127.0.0.1:62511/done
14:21:54.431 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:21:54.431 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:21:54.431 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62511/oauth2/authorization/keycloak
14:21:54.438 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62511/authorize
14:21:54.438 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:21:54.445 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:21:54.469 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62511/authenticate
14:21:54.470 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:21:54.470 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:21:54.478 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:21:54.478 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:21:54.478 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:21:54.478 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:21:59.686 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:21:59.686 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:21:59.686 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:21:59.686 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:21:59.686 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:21:59.687 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:21:59.690 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:59.690 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:21:59.690 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:21:59.690 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:21:59.691 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:59.691 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:59.700 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:21:59.701 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:21:59.702 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:21:59.702 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:21:59.702 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:21:59.703 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62529
14:21:59.703 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:21:59.703 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:21:59.703 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:21:59.703 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:21:59.703 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:21:59.703 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62529/done
14:21:59.703 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62529/login?redirectUri=http://127.0.0.1:62529/done
14:21:59.714 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:21:59.714 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:21:59.714 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62529/oauth2/authorization/keycloak
14:21:59.722 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62529/authorize
14:21:59.723 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:21:59.731 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:21:59.760 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62529/authenticate
14:21:59.760 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:21:59.760 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:21:59.769 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:21:59.769 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:21:59.769 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:21:59.769 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:22:04.977 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:22:04.977 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:22:04.977 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:22:04.977 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:22:05.478 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:22:05.478 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:22:05.478 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:22:05.478 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62529/done
14:22:05.478 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62529/login?redirectUri=http://127.0.0.1:62529/done
14:22:05.484 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:22:05.484 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:22:05.484 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62529/oauth2/authorization/keycloak
14:22:05.490 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62529/authorize
14:22:05.490 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:22:05.496 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:22:05.518 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62529/authenticate
14:22:05.518 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:22:05.518 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:22:05.524 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:22:05.525 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:22:05.525 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:22:05.525 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:22:05.533 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:22:05.533 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:62529/done
14:22:05.533 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:62529/done
14:22:05.540 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
14:22:05.540 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
14:22:05.540 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
14:22:05.541 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: <redacted>
14:22:05.546 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:22:05.552 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:22:05.554 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:22:05.554 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:22:05.555 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:22:05.555 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:22:05.555 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:22:05.555 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:22:05.814 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:22:05.815 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:22:05.817 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:22:05.817 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:22:05.818 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:22:05.818 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:22:05.818 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:22:05.818 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:22:05.830 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-be386621-ef7b-4a45-bbf6-086a152d8bc2 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-1243792126048436310\results.jsonl)
14:22:05.832 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
14:22:05.839 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-1243792126048436310\results.jsonl)
14:22:05.902 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:22:05.910 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-9fac5967-9a3e-4dd0-9bf7-f2d25034b836 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-1243792126048436310\results.jsonl)
14:22:05.917 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-da92e2c1-ca44-4c8b-8629-f033a9f012f0 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-1243792126048436310\results.jsonl)
14:22:05.936 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:22:05.937 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-c008774f-4811-40aa-918d-ff811b69a5c0 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-1243792126048436310\results.jsonl)
14:22:05.954 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:22:05.957 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:22:05.958 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:22:05.960 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:22:05.960 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:22:05.960 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:22:05.960 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:22:05.960 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:22:05.960 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:22:05.987 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
14:22:06.433 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:22:06.452 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:22:06.633 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
14:22:06.698 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:22:06.698 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:22:06.726 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:22:06.760 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
14:22:06.826 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
14:22:06.940 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
14:22:06.959 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
14:22:06.961 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
14:22:06.974 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
14:22:06.979 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:22:06.980 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
14:22:06.981 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
14:22:06.981 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
14:22:06.982 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
14:22:07.015 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:22:07.016 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:22:07.018 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:22:07.018 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:22:07.019 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:22:07.019 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:22:07.019 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:22:07.019 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:22:07.021 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:22:07.022 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:22:07.023 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:22:07.024 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:22:07.024 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:22:07.024 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:22:07.024 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:22:07.024 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:22:07.107 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:22:07.136 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:22:07.422 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:22:07.448 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:22:07.482 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:22:07.536 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:22:08.133 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:22:08.162 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:22:08.188 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:22:08.214 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:22:08.830 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
14:22:08.836 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:22:08.876 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
14:22:08.880 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:22:09.147 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:22:09.172 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:22:09.190 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:22:09.216 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:22:09.234 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


14:22:09.326 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:22:09.327 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:22:09.327 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:22:09.328 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:22:09.442 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:22:09.464 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:22:09.483 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:22:09.500 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:22:09.524 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:22:09.534 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:22:09.548 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:22:09.563 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:22:09.575 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:22:09.589 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:22:09.601 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:22:09.621 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:22:09.627 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
14:22:17.809 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:22:17.809 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:22:17.849 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 53.43 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  57.864 s
[INFO] Finished at: 2026-12-15T14:22:18+02:00
[INFO] ------------------------------------------------------------------------
