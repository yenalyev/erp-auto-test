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
[INFO] Copying 311 resources from src\test\resources to target\test-classes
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
2026-12-16T09:05:14.163359800Z main ERROR Log4j API could not find a logging provider.
11:05:14.562 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:05:14.576 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:05:14.673 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:14.701 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:05:14.702 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:05:14.704 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:14.705 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
11:05:14.706 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:16.231 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-17219535623762061285\results.jsonl
11:05:16.412 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:05:16.413 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:05:16.416 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:16.417 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:62191
11:05:16.418 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:62191
11:05:16.418 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:16.419 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:16.419 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:18.398 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/echo
11:05:19.455 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/slow
11:05:19.769 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/echo
11:05:20.799 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/slow
11:05:20.857 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:62191/echo
11:05:21.885 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:62191/slow
11:05:21.924 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/echo
11:05:22.944 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/slow
11:05:22.973 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/echo
11:05:23.999 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/slow
11:05:24.013 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:05:24.015 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:05:24.018 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:24.018 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:62191
11:05:24.019 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:62191
11:05:24.020 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:24.021 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:24.022 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:24.057 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:05:24.060 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:05:24.064 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:24.065 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:62191
11:05:24.067 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:62191
11:05:24.068 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:24.068 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:24.069 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:24.118 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/echo
11:05:24.182 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/echo
11:05:24.237 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:62191/echo
11:05:24.276 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/echo
11:05:24.320 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/echo
11:05:24.373 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/echo
11:05:24.405 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:62191/echo
11:05:24.642 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:62191/bot/large-inventory completed in 81 ms (HTTP 200, 20971521 decoded bytes)
11:05:24.657 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:62191/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
11:05:25.712 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:05:25.713 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:05:25.715 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:25.715 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:62191
11:05:25.716 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:62191
11:05:25.716 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:25.716 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:25.716 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:25.779 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:62191/echo?access_token=<redacted>
11:05:27.062 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:05:27.064 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:05:27.068 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:27.069 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:62191
11:05:27.069 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:62191
11:05:27.070 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:27.071 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:27.072 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:27.112 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:62191/echo?access_token=<redacted>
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

11:05:27.113 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Wed, 16 Dec 2026 09:05:27 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
11:05:27.142 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:05:27.143 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:05:27.147 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:27.148 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:05:27.148 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:05:27.149 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:27.149 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:27.150 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:27.160 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
11:05:27.162 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:05:27.164 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:27.165 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:05:27.166 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:05:27.166 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62214
11:05:27.167 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:27.167 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:27.171 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:05:27.171 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:05:27.172 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:05:27.172 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62214/done
11:05:27.172 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62214/login?redirectUri=http://127.0.0.1:62214/done
11:05:27.192 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:05:27.193 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:05:27.193 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62214/oauth2/authorization/keycloak
11:05:27.206 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62214/authorize
11:05:27.207 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:05:27.221 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:05:27.642 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62214/authenticate
11:05:27.643 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:05:27.643 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:05:27.677 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:05:27.688 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:05:27.688 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:05:27.688 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:05:27.706 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:05:27.707 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:05:27.707 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:05:27.707 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:05:27.710 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:05:27.711 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:05:27.715 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:27.716 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:05:27.717 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:05:27.717 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:27.718 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:27.719 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:27.730 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:05:27.731 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:05:27.735 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:27.736 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:05:27.736 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:05:27.737 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62220
11:05:27.737 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:27.738 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:27.739 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:05:27.740 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:05:27.741 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:05:27.742 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62220/done
11:05:27.742 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62220/login?redirectUri=http://127.0.0.1:62220/done
11:05:27.759 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:05:27.760 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:05:27.760 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62220/oauth2/authorization/keycloak
11:05:27.774 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62220/authorize
11:05:27.774 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:05:27.786 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:05:27.830 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62220/authenticate
11:05:27.830 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:05:27.830 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:05:27.843 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:05:27.843 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:05:27.843 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:05:27.843 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:05:33.057 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:05:33.057 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:05:33.057 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:05:33.057 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:05:33.057 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:05:33.058 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:05:33.060 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:33.060 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:05:33.060 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:05:33.060 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:33.060 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:33.060 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:33.069 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
11:05:33.070 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:05:33.072 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:33.072 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:05:33.073 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:05:33.073 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62228
11:05:33.073 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:33.073 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:33.074 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:05:33.074 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:05:33.074 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:05:33.074 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62228/done
11:05:33.075 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62228/login?redirectUri=http://127.0.0.1:62228/done
11:05:33.082 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:05:33.082 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:05:33.082 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62228/oauth2/authorization/keycloak
11:05:33.089 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62228/authorize
11:05:33.089 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:05:33.098 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:05:33.129 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62228/authenticate
11:05:33.130 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:05:33.130 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:05:33.138 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:05:33.139 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:05:33.139 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:05:33.139 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:05:38.349 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:05:38.349 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:05:38.349 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:05:38.349 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:05:38.852 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
11:05:38.852 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:05:38.852 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:05:38.852 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62228/done
11:05:38.852 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62228/login?redirectUri=http://127.0.0.1:62228/done
11:05:38.861 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:05:38.861 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:05:38.862 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62228/oauth2/authorization/keycloak
11:05:38.871 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62228/authorize
11:05:38.871 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:05:38.879 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:05:38.911 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62228/authenticate
11:05:38.912 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:05:38.912 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:05:38.922 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:05:38.922 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:05:38.922 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:05:38.923 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:05:44.135 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:05:44.136 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:05:44.137 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:05:44.137 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:05:44.137 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:05:44.139 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:05:44.143 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:44.144 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:05:44.145 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:05:44.146 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:44.146 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:44.148 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:44.165 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
11:05:44.166 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:05:44.168 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:44.169 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:05:44.169 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:05:44.169 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:62244
11:05:44.170 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:44.170 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:44.171 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:05:44.171 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:05:44.171 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:05:44.171 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62244/done
11:05:44.171 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62244/login?redirectUri=http://127.0.0.1:62244/done
11:05:44.183 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:05:44.183 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:05:44.183 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62244/oauth2/authorization/keycloak
11:05:44.195 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62244/authorize
11:05:44.195 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:05:44.204 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:05:44.236 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62244/authenticate
11:05:44.236 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:05:44.237 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:05:44.247 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:05:44.247 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:05:44.247 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:05:44.247 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:05:49.456 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:05:49.456 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:05:49.456 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:05:49.456 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:05:49.956 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
11:05:49.956 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:05:49.956 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:05:49.956 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:62244/done
11:05:49.956 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:62244/login?redirectUri=http://127.0.0.1:62244/done
11:05:49.963 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:05:49.963 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:05:49.963 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:62244/oauth2/authorization/keycloak
11:05:49.970 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:62244/authorize
11:05:49.970 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:05:49.975 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:05:50.001 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:62244/authenticate
11:05:50.002 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:05:50.002 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:05:50.010 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:05:50.010 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:05:50.011 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:05:50.011 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:05:50.018 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:05:50.018 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:62244/done
11:05:50.019 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:62244/done
11:05:50.027 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
11:05:50.028 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
11:05:50.028 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
11:05:50.028 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: verified...
11:05:50.034 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:05:50.035 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:05:50.038 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:50.039 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:05:50.039 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:05:50.039 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:50.039 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:50.039 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:50.334 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:05:50.335 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:05:50.337 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:50.337 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:05:50.337 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:05:50.337 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:50.337 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:50.338 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:50.348 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-a0f5a5c5-cc32-49d4-90da-59d13a8197a6 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-7444942260050242591\results.jsonl)
11:05:50.351 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
11:05:50.356 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-7444942260050242591\results.jsonl)
11:05:50.414 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
11:05:50.421 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-8abbaa56-79e0-4d75-b766-7a9cda5962d0 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-7444942260050242591\results.jsonl)
11:05:50.428 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-b0ac9ff1-43a9-45f1-874c-3ccd58fa11b9 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-7444942260050242591\results.jsonl)
11:05:50.447 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
11:05:50.449 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-108eb8a6-f0b8-4f86-aa21-ae0911917389 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-7444942260050242591\results.jsonl)
11:05:50.464 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
11:05:50.468 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:05:50.469 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:05:50.471 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:50.471 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:05:50.472 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:05:50.472 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:50.472 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:50.472 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:50.499 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
11:05:50.915 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
11:05:50.934 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
11:05:51.156 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
11:05:51.264 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
11:05:51.264 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
11:05:51.301 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
11:05:51.347 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
11:05:51.422 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
11:05:51.575 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
11:05:51.597 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
11:05:51.601 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
11:05:51.619 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
11:05:51.629 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:05:51.631 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
11:05:51.633 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
11:05:51.633 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
11:05:51.634 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
11:05:51.679 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:05:51.680 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:05:51.683 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:51.683 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:05:51.683 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:05:51.683 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:51.684 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:51.684 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:51.686 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:05:51.687 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:05:51.690 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:05:51.690 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:05:51.690 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:05:51.690 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:05:51.691 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:05:51.691 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:05:51.781 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:05:51.812 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:05:52.089 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:05:52.118 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:05:52.158 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:05:52.214 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:05:53.015 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:05:53.043 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:05:53.070 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:05:53.096 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:05:53.636 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
11:05:53.643 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
11:05:53.678 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
11:05:53.682 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
11:05:53.965 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

11:05:53.996 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

11:05:54.018 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

11:05:54.052 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

11:05:54.080 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


11:05:54.233 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
11:05:54.234 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
11:05:54.234 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
11:05:54.235 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
11:05:54.380 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:05:54.401 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:05:54.421 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:05:54.441 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:05:54.464 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:05:54.474 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:05:54.488 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:05:54.499 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:05:54.510 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:05:54.522 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:05:54.533 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:05:54.544 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:05:54.551 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
11:06:02.333 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
11:06:02.334 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
11:06:02.378 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 53.65 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  59.650 s
[INFO] Finished at: 2026-12-16T11:06:02+02:00
[INFO] ------------------------------------------------------------------------
