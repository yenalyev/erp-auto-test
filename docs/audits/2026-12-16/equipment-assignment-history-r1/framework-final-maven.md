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
2026-12-16T09:02:35.792470800Z main ERROR Log4j API could not find a logging provider.
11:02:36.152 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:02:36.165 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:02:36.254 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:36.280 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:02:36.282 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:02:36.282 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:02:36.283 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
11:02:36.283 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:37.787 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-3702998799281841873\results.jsonl
11:02:37.977 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:02:37.980 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:02:37.982 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:37.982 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:57477
11:02:37.982 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:57477
11:02:37.982 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:02:37.983 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:02:37.983 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:39.769 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/echo
11:02:40.832 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/slow
11:02:41.079 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/echo
11:02:42.104 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/slow
11:02:42.142 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:57477/echo
11:02:43.163 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:57477/slow
11:02:43.206 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/echo
11:02:44.232 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/slow
11:02:44.271 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/echo
11:02:45.297 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/slow
11:02:45.307 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:02:45.308 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:02:45.311 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:45.312 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:57477
11:02:45.313 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:57477
11:02:45.314 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:02:45.314 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:02:45.315 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:45.333 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:02:45.336 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:02:45.338 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:45.338 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:57477
11:02:45.339 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:57477
11:02:45.339 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:02:45.339 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:02:45.340 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:45.375 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/echo
11:02:45.407 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/echo
11:02:45.447 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:57477/echo
11:02:45.490 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/echo
11:02:45.532 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/echo
11:02:45.580 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/echo
11:02:45.608 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:57477/echo
11:02:45.900 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:57477/bot/large-inventory completed in 83 ms (HTTP 200, 20971521 decoded bytes)
11:02:45.918 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:57477/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
11:02:46.986 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:02:46.987 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:02:46.990 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:46.990 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:57477
11:02:46.991 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:57477
11:02:46.991 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:02:46.991 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:02:46.992 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:47.076 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57477/echo?access_token=<redacted>
11:02:48.290 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:02:48.292 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:02:48.294 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:48.295 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:57477
11:02:48.296 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:57477
11:02:48.296 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:02:48.296 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:02:48.297 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:48.328 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:57477/echo?access_token=<redacted>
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

11:02:48.329 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Wed, 16 Dec 2026 09:02:48 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
11:02:48.353 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:02:48.354 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:02:48.356 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:48.357 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:02:48.357 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:02:48.358 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:02:48.358 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:02:48.359 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:48.367 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
11:02:48.368 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:02:48.371 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:48.372 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:02:48.372 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:02:48.373 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:57510
11:02:48.373 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:02:48.374 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:48.377 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:02:48.378 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:02:48.378 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:02:48.378 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:57510/done
11:02:48.378 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:57510/login?redirectUri=http://127.0.0.1:57510/done
11:02:48.399 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:02:48.400 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:02:48.400 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:57510/oauth2/authorization/keycloak
11:02:48.414 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:57510/authorize
11:02:48.414 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:02:48.429 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:02:48.823 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:57510/authenticate
11:02:48.823 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:02:48.823 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:02:48.851 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:02:48.859 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:02:48.860 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:02:48.860 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:02:48.873 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:02:48.873 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:02:48.873 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:02:48.873 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:02:48.875 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:02:48.876 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:02:48.879 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:48.880 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:02:48.881 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:02:48.881 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:02:48.882 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:02:48.882 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:48.894 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:02:48.895 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:02:48.898 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:48.898 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:02:48.899 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:02:48.899 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:57518
11:02:48.899 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:02:48.900 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:48.901 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:02:48.902 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:02:48.902 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:02:48.903 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:57518/done
11:02:48.903 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:57518/login?redirectUri=http://127.0.0.1:57518/done
11:02:48.917 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:02:48.918 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:02:48.918 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:57518/oauth2/authorization/keycloak
11:02:48.930 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:57518/authorize
11:02:48.931 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:02:48.944 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:02:48.985 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:57518/authenticate
11:02:48.985 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:02:48.985 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:02:48.998 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:02:48.999 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:02:48.999 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:02:48.999 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:02:54.210 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:02:54.210 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:02:54.210 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:02:54.210 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:02:54.210 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:02:54.211 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:02:54.213 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:54.213 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:02:54.213 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:02:54.213 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:02:54.213 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:02:54.213 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:54.221 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
11:02:54.222 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:02:54.224 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:54.224 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:02:54.224 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:02:54.224 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:57530
11:02:54.224 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:02:54.225 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:54.226 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:02:54.226 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:02:54.226 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:02:54.226 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:57530/done
11:02:54.226 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:57530/login?redirectUri=http://127.0.0.1:57530/done
11:02:54.233 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:02:54.234 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:02:54.234 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:57530/oauth2/authorization/keycloak
11:02:54.242 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:57530/authorize
11:02:54.242 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:02:54.250 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:02:54.275 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:57530/authenticate
11:02:54.276 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:02:54.276 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:02:54.285 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:02:54.285 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:02:54.285 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:02:54.285 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:02:59.493 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:02:59.494 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:02:59.494 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:02:59.494 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:02:59.996 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
11:02:59.996 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:02:59.996 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:02:59.996 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:57530/done
11:02:59.996 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:57530/login?redirectUri=http://127.0.0.1:57530/done
11:03:00.003 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:03:00.003 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:03:00.003 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:57530/oauth2/authorization/keycloak
11:03:00.011 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:57530/authorize
11:03:00.012 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:03:00.020 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:03:00.045 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:57530/authenticate
11:03:00.045 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:03:00.046 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:03:00.054 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:03:00.055 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:03:00.055 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:03:00.055 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:03:05.264 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:03:05.264 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:03:05.264 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:03:05.264 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:03:05.264 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:03:05.265 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:03:05.267 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:03:05.267 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:03:05.267 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:03:05.267 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:03:05.267 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:03:05.267 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:03:05.278 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
11:03:05.279 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:03:05.280 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:03:05.281 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:03:05.281 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:03:05.281 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:57554
11:03:05.281 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:03:05.282 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:03:05.282 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:03:05.282 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:03:05.282 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:03:05.282 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:57554/done
11:03:05.282 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:57554/login?redirectUri=http://127.0.0.1:57554/done
11:03:05.294 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:03:05.294 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:03:05.294 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:57554/oauth2/authorization/keycloak
11:03:05.304 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:57554/authorize
11:03:05.304 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:03:05.310 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:03:05.337 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:57554/authenticate
11:03:05.338 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:03:05.338 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:03:05.346 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:03:05.347 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:03:05.347 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:03:05.347 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:03:10.554 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:03:10.554 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
11:03:10.554 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
11:03:10.554 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
11:03:11.056 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
11:03:11.056 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
11:03:11.056 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
11:03:11.056 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:57554/done
11:03:11.056 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:57554/login?redirectUri=http://127.0.0.1:57554/done
11:03:11.064 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
11:03:11.064 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
11:03:11.065 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:57554/oauth2/authorization/keycloak
11:03:11.072 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:57554/authorize
11:03:11.073 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
11:03:11.081 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
11:03:11.113 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:57554/authenticate
11:03:11.113 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
11:03:11.114 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
11:03:11.123 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
11:03:11.124 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
11:03:11.124 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
11:03:11.124 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
11:03:11.132 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
11:03:11.132 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:57554/done
11:03:11.133 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:57554/done
11:03:11.141 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
11:03:11.141 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
11:03:11.141 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
11:03:11.141 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: verified...
11:03:11.146 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:03:11.147 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:03:11.150 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:03:11.151 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:03:11.151 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:03:11.151 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:03:11.151 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:03:11.152 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:03:11.432 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
11:03:11.433 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
11:03:11.435 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:03:11.435 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
11:03:11.435 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
11:03:11.435 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:03:11.435 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:03:11.436 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:03:11.447 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-b201c50d-98a6-449e-9af5-40b9eb75397a (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-6645861928700582429\results.jsonl)
11:03:11.450 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
11:03:11.456 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-6645861928700582429\results.jsonl)
11:03:11.536 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
11:03:11.545 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-4326cdbd-6083-4cfc-9ec1-c96aee6bcfb3 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-6645861928700582429\results.jsonl)
11:03:11.552 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-d6719f1c-8685-4fcc-94c5-dd5566fc3675 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-6645861928700582429\results.jsonl)
11:03:11.574 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
11:03:11.576 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-25a25185-7716-4009-bfc8-e8690441f2bc (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-6645861928700582429\results.jsonl)
11:03:11.598 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
11:03:11.602 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:03:11.603 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:03:11.606 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:03:11.606 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:03:11.606 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:03:11.606 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:03:11.606 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:03:11.606 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:03:11.638 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
11:03:12.087 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
11:03:12.113 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
11:03:12.319 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
11:03:12.406 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
11:03:12.406 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
11:03:12.445 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
11:03:12.497 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
11:03:12.588 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
11:03:12.746 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
11:03:12.771 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
11:03:12.774 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
11:03:12.789 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
11:03:12.795 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
11:03:12.796 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
11:03:12.797 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
11:03:12.798 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
11:03:12.798 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
11:03:12.834 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:03:12.835 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:03:12.837 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:03:12.838 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:03:12.838 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:03:12.838 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:03:12.838 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:03:12.838 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:03:12.840 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:03:12.841 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:03:12.843 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:03:12.844 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:03:12.844 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:03:12.844 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:03:12.844 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
11:03:12.845 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:03:12.927 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:03:12.954 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:03:13.238 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:03:13.272 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:03:13.312 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
11:03:13.380 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:03:14.364 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:03:14.401 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:03:14.432 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:03:14.468 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
11:03:14.893 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
11:03:14.898 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
11:03:14.930 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
11:03:14.936 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
11:03:15.189 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

11:03:15.218 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

11:03:15.237 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

11:03:15.263 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

11:03:15.290 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


11:03:15.387 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
11:03:15.387 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
11:03:15.388 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
11:03:15.389 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
11:03:15.565 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:03:15.590 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:03:15.610 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:03:15.629 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
11:03:15.653 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:03:15.663 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:03:15.678 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:03:15.689 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:03:15.699 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:03:15.710 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:03:15.723 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:03:15.733 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

11:03:15.738 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
11:03:23.876 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
11:03:23.877 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
11:03:23.923 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 53.55 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  59.441 s
[INFO] Finished at: 2026-12-16T11:03:24+02:00
[INFO] ------------------------------------------------------------------------
