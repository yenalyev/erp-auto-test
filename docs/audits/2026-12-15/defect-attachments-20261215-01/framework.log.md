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
[INFO] Copying 308 resources from src\test\resources to target\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Nothing to compile - all classes are up to date.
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
2026-12-15T12:07:13.406649400Z main ERROR Log4j API could not find a logging provider.
14:07:13.890 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:07:13.906 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:07:14.019 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:14.054 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:07:14.056 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:07:14.056 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:14.056 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:07:14.058 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:16.062 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-17300201998659562813\results.jsonl
14:07:16.350 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:07:16.353 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:07:16.358 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:16.359 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:57942
14:07:16.359 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:57942
14:07:16.360 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:16.361 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:16.361 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:19.065 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/echo
14:07:20.132 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/slow
14:07:20.454 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/echo
14:07:21.507 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/slow
14:07:21.729 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:57942/echo
14:07:22.765 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:57942/slow
14:07:22.866 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/echo
14:07:23.905 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/slow
14:07:23.948 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/echo
14:07:24.989 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/slow
14:07:25.019 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:07:25.026 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:07:25.038 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:25.039 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:57942
14:07:25.040 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:57942
14:07:25.041 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:25.042 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:25.043 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:25.087 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:07:25.094 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:07:25.101 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:25.102 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:57942
14:07:25.103 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:57942
14:07:25.105 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:25.105 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:25.106 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:25.162 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/echo
14:07:25.202 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/echo
14:07:25.243 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:57942/echo
14:07:25.277 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/echo
14:07:25.323 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/echo
14:07:25.639 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:57942/bot/large-inventory completed in 91 ms (HTTP 200, 20971521 decoded bytes)
14:07:25.662 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:57942/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
14:07:27.439 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:07:27.441 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:07:27.445 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:27.445 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:57942
14:07:27.445 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:57942
14:07:27.446 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:27.446 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:27.446 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:27.536 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:57942/echo?access_token=<redacted>
14:07:29.133 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:07:29.135 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:07:29.140 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:29.141 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:57942
14:07:29.142 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:57942
14:07:29.143 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:29.145 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:29.146 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:29.190 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:57942/echo?access_token=<redacted>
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

14:07:29.191 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Tue, 15 Dec 2026 12:07:29 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
14:07:29.245 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:07:29.247 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:07:29.255 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:29.256 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:07:29.257 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:07:29.257 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:29.258 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:29.260 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:29.271 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:07:29.275 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:07:29.281 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:29.282 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:07:29.282 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:07:29.283 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:49706
14:07:29.283 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:29.284 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:29.289 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:07:29.290 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:07:29.291 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:07:29.291 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49706/done
14:07:29.291 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49706/login?redirectUri=http://127.0.0.1:49706/done
14:07:29.322 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:07:29.323 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:07:29.323 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49706/oauth2/authorization/keycloak
14:07:29.351 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49706/authorize
14:07:29.351 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:07:29.373 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:07:29.971 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49706/authenticate
14:07:29.971 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:07:29.971 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:07:30.010 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:07:30.024 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:07:30.025 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:07:30.025 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:07:30.044 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:07:30.044 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:07:30.044 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:07:30.044 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:07:30.047 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:07:30.049 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:07:30.056 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:30.057 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:07:30.057 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:07:30.058 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:30.058 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:30.058 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:30.073 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:07:30.076 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:07:30.082 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:30.082 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:07:30.082 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:07:30.083 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:49714
14:07:30.083 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:30.084 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:30.085 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:07:30.085 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:07:30.086 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:07:30.086 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49714/done
14:07:30.086 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49714/login?redirectUri=http://127.0.0.1:49714/done
14:07:30.101 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:07:30.102 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:07:30.102 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49714/oauth2/authorization/keycloak
14:07:30.116 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49714/authorize
14:07:30.116 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:07:30.130 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:07:30.187 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49714/authenticate
14:07:30.187 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:07:30.187 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:07:30.200 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:07:30.200 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:07:30.201 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:07:30.201 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:07:35.415 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:07:35.416 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:07:35.416 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:07:35.416 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:07:35.416 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:07:35.417 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:07:35.422 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:35.423 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:07:35.423 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:07:35.423 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:35.424 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:35.424 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:35.434 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:07:35.436 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:07:35.439 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:35.440 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:07:35.440 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:07:35.441 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:49726
14:07:35.441 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:35.442 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:35.443 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:07:35.444 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:07:35.444 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:07:35.444 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49726/done
14:07:35.444 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49726/login?redirectUri=http://127.0.0.1:49726/done
14:07:35.458 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:07:35.458 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:07:35.458 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49726/oauth2/authorization/keycloak
14:07:35.469 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49726/authorize
14:07:35.469 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:07:35.479 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:07:35.530 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49726/authenticate
14:07:35.530 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:07:35.530 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:07:35.541 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:07:35.542 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:07:35.542 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:07:35.542 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:07:40.757 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:07:40.757 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:07:40.757 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:07:40.757 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:07:41.259 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:07:41.259 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:07:41.259 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:07:41.259 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49726/done
14:07:41.259 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49726/login?redirectUri=http://127.0.0.1:49726/done
14:07:41.269 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:07:41.270 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:07:41.270 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49726/oauth2/authorization/keycloak
14:07:41.280 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49726/authorize
14:07:41.280 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:07:41.290 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:07:41.333 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49726/authenticate
14:07:41.333 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:07:41.333 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:07:41.344 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:07:41.344 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:07:41.344 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:07:41.344 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:07:46.555 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:07:46.555 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:07:46.555 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:07:46.555 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:07:46.555 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:07:46.557 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:07:46.561 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:46.562 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:07:46.563 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:07:46.564 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:46.564 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:46.564 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:46.577 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:07:46.579 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:07:46.584 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:46.584 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:07:46.585 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:07:46.585 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:49744
14:07:46.586 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:46.586 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:46.586 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:07:46.586 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:07:46.586 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:07:46.586 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49744/done
14:07:46.586 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49744/login?redirectUri=http://127.0.0.1:49744/done
14:07:46.598 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:07:46.599 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:07:46.599 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49744/oauth2/authorization/keycloak
14:07:46.611 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49744/authorize
14:07:46.611 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:07:46.619 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:07:46.659 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49744/authenticate
14:07:46.659 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:07:46.659 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:07:46.671 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:07:46.671 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:07:46.671 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:07:46.671 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:07:51.883 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:07:51.883 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:07:51.883 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:07:51.883 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:07:52.384 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:07:52.384 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:07:52.384 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:07:52.384 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:49744/done
14:07:52.384 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:49744/login?redirectUri=http://127.0.0.1:49744/done
14:07:52.394 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:07:52.394 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:07:52.394 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:49744/oauth2/authorization/keycloak
14:07:52.403 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:49744/authorize
14:07:52.403 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:07:52.413 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:07:52.456 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:49744/authenticate
14:07:52.456 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:07:52.457 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:07:52.470 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:07:52.470 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:07:52.470 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:07:52.470 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:07:52.483 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:07:52.483 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:49744/done
14:07:52.484 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:49744/done
14:07:52.498 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
14:07:52.498 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
14:07:52.498 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
14:07:52.498 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: <redacted>
14:07:52.507 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:07:52.508 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:07:52.513 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:52.513 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:07:52.513 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:07:52.514 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:52.514 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:52.514 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:52.899 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:07:52.901 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:07:52.906 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:52.906 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:07:52.907 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:07:52.907 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:52.908 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:52.908 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:52.932 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-bd94307a-f778-4e3e-86a5-d448e1272512 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-4783551109022473181\results.jsonl)
14:07:52.936 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
14:07:52.949 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-4783551109022473181\results.jsonl)
14:07:53.082 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:07:53.096 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-69d26fa8-b52d-449a-ba5a-05122312e4fe (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-4783551109022473181\results.jsonl)
14:07:53.108 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-ecede6ed-696a-4ff0-9e12-cab34b6a297f (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-4783551109022473181\results.jsonl)
14:07:53.148 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:07:53.151 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-468ab304-dbcb-4db6-b84a-c76cba9b327e (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-4783551109022473181\results.jsonl)
14:07:53.180 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:07:53.186 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:07:53.188 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:07:53.193 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:53.194 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:07:53.194 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:07:53.194 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:53.194 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:53.195 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:53.238 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
14:07:53.821 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:07:53.849 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:07:54.070 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
14:07:54.196 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:07:54.196 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:07:54.247 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:07:54.309 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
14:07:54.421 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
14:07:54.650 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
14:07:54.680 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
14:07:54.685 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
14:07:54.704 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
14:07:54.712 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:07:54.714 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
14:07:54.716 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
14:07:54.716 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
14:07:54.717 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
14:07:54.762 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:07:54.765 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:07:54.767 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:54.769 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:07:54.769 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:07:54.769 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:54.769 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:54.769 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:54.773 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:07:54.774 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:07:54.780 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:07:54.781 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:07:54.781 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:07:54.782 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:07:54.782 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:07:54.782 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:07:54.890 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:07:54.926 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:07:55.394 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:07:55.453 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:07:55.501 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:07:55.564 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:07:56.361 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:07:56.399 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:07:56.433 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:07:56.469 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:07:57.224 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
14:07:57.233 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:07:57.276 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
14:07:57.279 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:07:57.595 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:07:57.623 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:07:57.646 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:07:57.683 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:07:57.717 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


14:07:57.935 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:07:57.935 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:07:57.936 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:07:57.936 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:07:58.247 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:07:58.277 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:07:58.303 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:07:58.353 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:07:58.392 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:07:58.410 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:07:58.428 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:07:58.446 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:07:58.470 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:07:58.489 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:07:58.508 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:07:58.527 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:07:58.535 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
14:08:09.154 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:08:09.154 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:08:09.197 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 191, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 62.58 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 191, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  01:14 min
[INFO] Finished at: 2026-12-15T14:08:09+02:00
[INFO] ------------------------------------------------------------------------
