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
2026-12-15T12:38:51.370561100Z main ERROR Log4j API could not find a logging provider.
14:38:51.723 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:38:51.736 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:38:51.832 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:38:51.856 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:38:51.857 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:38:51.857 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:38:51.857 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
14:38:51.858 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:38:53.276 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-12848038208375728518\results.jsonl
14:38:53.495 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:38:53.497 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:38:53.501 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:38:53.502 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:54619
14:38:53.503 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:54619
14:38:53.504 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:38:53.504 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:38:53.506 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:38:55.567 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/echo
14:38:56.626 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/slow
14:38:56.938 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/echo
14:38:57.969 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/slow
14:38:58.021 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:54619/echo
14:38:59.048 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:54619/slow
14:38:59.115 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/echo
14:39:00.150 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/slow
14:39:00.181 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/echo
14:39:01.203 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/slow
14:39:01.214 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:39:01.216 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:39:01.219 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:01.220 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:54619
14:39:01.221 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:54619
14:39:01.221 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:01.222 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:01.222 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:01.247 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:39:01.249 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:39:01.251 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:01.252 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:54619
14:39:01.253 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:54619
14:39:01.253 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:01.253 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:01.254 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:01.299 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/echo
14:39:01.329 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/echo
14:39:01.358 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:54619/echo
14:39:01.383 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/echo
14:39:01.419 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/echo
14:39:01.461 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/echo
14:39:01.486 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:54619/echo
14:39:01.758 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:54619/bot/large-inventory completed in 97 ms (HTTP 200, 20971521 decoded bytes)
14:39:01.781 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:54619/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
14:39:02.779 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:39:02.780 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:39:02.782 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:02.782 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:54619
14:39:02.783 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:54619
14:39:02.783 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:02.783 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:02.783 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:02.859 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:54619/echo?access_token=<redacted>
14:39:04.009 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:39:04.010 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:39:04.013 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:04.013 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:54619
14:39:04.014 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:54619
14:39:04.014 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:04.014 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:04.015 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:04.046 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:54619/echo?access_token=<redacted>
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

14:39:04.047 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Tue, 15 Dec 2026 12:39:04 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
14:39:04.073 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:39:04.074 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:39:04.078 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:04.079 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:39:04.079 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:39:04.079 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:04.079 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:04.080 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:04.087 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:39:04.088 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:39:04.090 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:04.091 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:39:04.092 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:39:04.092 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:58691
14:39:04.093 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:04.093 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:04.096 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:39:04.097 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:39:04.098 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:39:04.098 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:58691/done
14:39:04.098 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:58691/login?redirectUri=http://127.0.0.1:58691/done
14:39:04.115 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:39:04.116 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:39:04.116 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:58691/oauth2/authorization/keycloak
14:39:04.128 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:58691/authorize
14:39:04.129 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:39:04.143 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:39:04.546 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:58691/authenticate
14:39:04.546 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:39:04.546 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:39:04.573 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:39:04.580 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:39:04.580 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:39:04.581 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:39:04.592 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:39:04.594 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:39:04.594 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:39:04.594 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:39:04.596 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:39:04.598 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:39:04.600 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:04.600 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:39:04.601 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:39:04.601 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:04.601 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:04.601 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:04.610 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:39:04.611 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:39:04.613 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:04.613 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:39:04.613 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:39:04.614 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:58697
14:39:04.614 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:04.614 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:04.615 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:39:04.615 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:39:04.616 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:39:04.616 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:58697/done
14:39:04.616 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:58697/login?redirectUri=http://127.0.0.1:58697/done
14:39:04.627 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:39:04.628 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:39:04.628 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:58697/oauth2/authorization/keycloak
14:39:04.639 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:58697/authorize
14:39:04.639 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:39:04.650 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:39:04.681 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:58697/authenticate
14:39:04.681 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:39:04.681 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:39:04.691 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:39:04.693 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:39:04.693 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:39:04.693 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:39:09.905 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:39:09.905 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:39:09.905 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:39:09.905 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:39:09.905 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:39:09.906 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:39:09.908 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:09.908 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:39:09.908 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:39:09.908 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:09.908 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:09.908 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:09.917 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:39:09.918 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:39:09.919 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:09.919 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:39:09.919 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:39:09.920 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:58704
14:39:09.920 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:09.920 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:09.921 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:39:09.922 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:39:09.922 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:39:09.922 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:58704/done
14:39:09.922 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:58704/login?redirectUri=http://127.0.0.1:58704/done
14:39:09.930 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:39:09.930 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:39:09.930 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:58704/oauth2/authorization/keycloak
14:39:09.937 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:58704/authorize
14:39:09.937 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:39:09.945 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:39:09.969 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:58704/authenticate
14:39:09.969 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:39:09.969 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:39:09.978 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:39:09.979 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:39:09.979 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:39:09.979 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:39:15.189 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:39:15.189 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:39:15.189 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:39:15.189 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:39:15.691 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:39:15.691 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:39:15.692 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:39:15.692 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:58704/done
14:39:15.692 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:58704/login?redirectUri=http://127.0.0.1:58704/done
14:39:15.702 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:39:15.702 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:39:15.702 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:58704/oauth2/authorization/keycloak
14:39:15.712 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:58704/authorize
14:39:15.713 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:39:15.722 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:39:15.756 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:58704/authenticate
14:39:15.756 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:39:15.756 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:39:15.772 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:39:15.772 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:39:15.773 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:39:15.773 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:39:20.987 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:39:20.988 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:39:20.988 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:39:20.988 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:39:20.988 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:39:20.988 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:39:20.990 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:20.990 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:39:20.990 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:39:20.990 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:20.990 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:20.991 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:21.000 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
14:39:21.000 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:39:21.002 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:21.002 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:39:21.002 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:39:21.002 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:58724
14:39:21.002 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:21.003 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:21.003 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:39:21.003 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:39:21.003 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:39:21.003 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:58724/done
14:39:21.003 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:58724/login?redirectUri=http://127.0.0.1:58724/done
14:39:21.013 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:39:21.013 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:39:21.013 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:58724/oauth2/authorization/keycloak
14:39:21.021 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:58724/authorize
14:39:21.021 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:39:21.027 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:39:21.052 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:58724/authenticate
14:39:21.052 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:39:21.052 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:39:21.059 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:39:21.060 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:39:21.060 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:39:21.060 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:39:26.267 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:39:26.267 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
14:39:26.267 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
14:39:26.267 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
14:39:26.768 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
14:39:26.768 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
14:39:26.768 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
14:39:26.768 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:58724/done
14:39:26.768 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:58724/login?redirectUri=http://127.0.0.1:58724/done
14:39:26.776 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
14:39:26.776 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: <redacted>
14:39:26.776 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:58724/oauth2/authorization/keycloak
14:39:26.782 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:58724/authorize
14:39:26.782 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
14:39:26.788 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
14:39:26.811 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:58724/authenticate
14:39:26.812 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
14:39:26.812 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
14:39:26.821 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
14:39:26.821 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
14:39:26.821 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
14:39:26.821 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: <redacted>
14:39:26.830 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
14:39:26.830 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:58724/done
14:39:26.831 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:58724/done
14:39:26.838 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
14:39:26.838 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
14:39:26.838 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
14:39:26.840 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: <redacted>
14:39:26.846 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:39:26.847 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:39:26.850 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:26.850 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:39:26.851 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:39:26.851 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:26.851 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:26.851 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:27.093 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
14:39:27.094 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
14:39:27.096 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:27.096 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
14:39:27.096 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
14:39:27.096 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:27.096 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:27.097 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:27.106 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-cde88fe4-5be9-4979-9022-f54cd92749d0 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-807020540391950041\results.jsonl)
14:39:27.108 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
14:39:27.113 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-807020540391950041\results.jsonl)
14:39:27.176 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:39:27.184 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-d7916462-aff1-4d37-a8c2-571526b69f45 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-807020540391950041\results.jsonl)
14:39:27.190 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-01dbf356-dd9e-48b8-8358-417dbe79023b (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-807020540391950041\results.jsonl)
14:39:27.218 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:39:27.219 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-194a02d1-bb97-4f18-bae2-5f6cd5ab0150 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-807020540391950041\results.jsonl)
14:39:27.236 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
14:39:27.239 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:39:27.240 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:39:27.242 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:27.242 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:39:27.242 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:39:27.243 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:27.243 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:27.243 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:27.265 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
14:39:27.629 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:39:27.657 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
14:39:27.870 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
14:39:27.940 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:39:27.940 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:39:27.972 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:39:28.008 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
14:39:28.076 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
14:39:28.199 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
14:39:28.219 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
14:39:28.222 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
14:39:28.235 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
14:39:28.240 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
14:39:28.241 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
14:39:28.243 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
14:39:28.243 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
14:39:28.244 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
14:39:28.275 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:39:28.276 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:39:28.277 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:28.278 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:39:28.278 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:39:28.278 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:28.278 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:28.278 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:28.280 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
14:39:28.282 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
14:39:28.283 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
14:39:28.283 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
14:39:28.284 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
14:39:28.284 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
14:39:28.284 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
14:39:28.284 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
14:39:28.367 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:39:28.390 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:39:28.601 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:39:28.625 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:39:28.659 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
14:39:28.714 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:39:29.631 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:39:29.653 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:39:29.673 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:39:29.696 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
14:39:30.087 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
14:39:30.092 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:39:30.117 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
14:39:30.120 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
14:39:30.351 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:39:30.376 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:39:30.396 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:39:30.424 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

14:39:30.447 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


14:39:30.539 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:39:30.539 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:39:30.539 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
14:39:30.541 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
14:39:30.642 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:39:30.657 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:39:30.674 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:39:30.690 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
14:39:30.720 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:39:30.729 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:39:30.742 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:39:30.751 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:39:30.760 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:39:30.771 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:39:30.781 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:39:30.792 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

14:39:30.799 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
14:39:38.066 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
14:39:38.067 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
14:39:38.098 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 51.87 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  56.398 s
[INFO] Finished at: 2026-12-15T14:39:38+02:00
[INFO] ------------------------------------------------------------------------
