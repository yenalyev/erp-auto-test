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
[INFO] Copying 310 resources from src\test\resources to target\test-classes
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
2026-12-16T08:53:23.469256300Z main ERROR Log4j API could not find a logging provider.
10:53:23.894 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:53:23.907 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:53:23.988 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:24.014 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:53:24.016 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:53:24.016 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:24.016 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
10:53:24.017 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:25.414 [main] WARN  c.erp.utils.helpers.TcmResultOutbox - Ignoring malformed record in TCM outbox C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\outbox-8175413144911341432\results.jsonl
10:53:25.606 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
10:53:25.608 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 4 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
10:53:25.611 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:25.612 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55131
10:53:25.613 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55131
10:53:25.614 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:25.615 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:25.616 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:27.333 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/echo
10:53:28.384 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/slow
10:53:28.670 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/echo
10:53:29.702 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/slow
10:53:29.754 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55131/echo
10:53:30.778 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55131/slow
10:53:30.825 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/echo
10:53:31.849 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/slow
10:53:31.874 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/echo
10:53:32.896 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/slow
10:53:32.909 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
10:53:32.910 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
10:53:32.915 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:32.916 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55131
10:53:32.916 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55131
10:53:32.917 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:32.918 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:32.919 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:32.953 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
10:53:32.954 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
10:53:32.957 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:32.958 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55131
10:53:32.958 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55131
10:53:32.959 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:32.960 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:32.960 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:33.004 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/echo
10:53:33.064 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/echo
10:53:33.119 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55131/echo
10:53:33.175 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/echo
10:53:33.222 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/echo
10:53:33.269 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/echo
10:53:33.293 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - PUT http://127.0.0.1:55131/echo
10:53:33.537 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:55131/bot/large-inventory completed in 82 ms (HTTP 200, 20971521 decoded bytes)
10:53:33.555 [main] INFO  c.e.api.clients.BotInternalApiClient - GET http://127.0.0.1:55131/api/v1/internal/relocations completed in 1 ms (HTTP 200, 89 decoded bytes)
10:53:34.689 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
10:53:34.690 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
10:53:34.692 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:34.693 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55131
10:53:34.693 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55131
10:53:34.694 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:34.694 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:34.694 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:34.757 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - POST http://127.0.0.1:55131/echo?access_token=<redacted>
10:53:35.991 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
10:53:35.993 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
10:53:35.996 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:35.998 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://127.0.0.1:55131
10:53:35.999 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://127.0.0.1:55131
10:53:35.999 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:36.000 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:36.000 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:36.030 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Request
Request method:	POST
Request URI:	http://127.0.0.1:55131/echo?access_token=<redacted>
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

10:53:36.031 [main] INFO  c.e.a.c.SafeHttpDiagnosticsFilter - HTTP Response
HTTP/1.1 200 OK
Date=Wed, 16 Dec 2026 08:53:36 GMT
Content-type=application/json
Content-length=56
Set-cookie=<redacted>

{"access_token":"<redacted>","value":"kept"}
10:53:36.057 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:53:36.058 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:53:36.061 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:36.061 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:53:36.062 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:53:36.062 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:36.063 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:36.064 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:36.074 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
10:53:36.076 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
10:53:36.078 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:36.079 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
10:53:36.080 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
10:53:36.080 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:50418
10:53:36.081 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:36.082 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:36.085 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
10:53:36.087 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
10:53:36.087 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
10:53:36.087 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:50418/done
10:53:36.088 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:50418/login?redirectUri=http://127.0.0.1:50418/done
10:53:36.106 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
10:53:36.106 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
10:53:36.106 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:50418/oauth2/authorization/keycloak
10:53:36.118 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:50418/authorize
10:53:36.119 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
10:53:36.131 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
10:53:36.487 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:50418/authenticate
10:53:36.487 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
10:53:36.488 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
10:53:36.519 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
10:53:36.527 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
10:53:36.528 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
10:53:36.528 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
10:53:36.542 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
10:53:36.542 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
10:53:36.542 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
10:53:36.542 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
10:53:36.544 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:53:36.545 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:53:36.549 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:36.549 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:53:36.550 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:53:36.550 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:36.550 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:36.551 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:36.561 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
10:53:36.562 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
10:53:36.565 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:36.565 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
10:53:36.566 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
10:53:36.566 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:50425
10:53:36.566 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:36.567 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:36.568 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
10:53:36.569 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
10:53:36.569 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
10:53:36.570 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:50425/done
10:53:36.570 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:50425/login?redirectUri=http://127.0.0.1:50425/done
10:53:36.584 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
10:53:36.585 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
10:53:36.585 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:50425/oauth2/authorization/keycloak
10:53:36.596 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:50425/authorize
10:53:36.596 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
10:53:36.609 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
10:53:36.641 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:50425/authenticate
10:53:36.641 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
10:53:36.641 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
10:53:36.650 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
10:53:36.650 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
10:53:36.650 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
10:53:36.651 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
10:53:41.860 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
10:53:41.861 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
10:53:41.861 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
10:53:41.861 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
10:53:41.861 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:53:41.862 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:53:41.864 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:41.865 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:53:41.866 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:53:41.867 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:41.867 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:41.867 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:41.877 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
10:53:41.879 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
10:53:41.880 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:41.881 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
10:53:41.881 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
10:53:41.881 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:50437
10:53:41.881 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:41.882 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:41.883 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
10:53:41.883 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
10:53:41.883 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
10:53:41.884 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:50437/done
10:53:41.884 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:50437/login?redirectUri=http://127.0.0.1:50437/done
10:53:41.892 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
10:53:41.893 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
10:53:41.893 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:50437/oauth2/authorization/keycloak
10:53:41.900 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:50437/authorize
10:53:41.901 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
10:53:41.910 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
10:53:41.942 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:50437/authenticate
10:53:41.942 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
10:53:41.943 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
10:53:41.953 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
10:53:41.954 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
10:53:41.954 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
10:53:41.954 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
10:53:47.165 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
10:53:47.165 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
10:53:47.165 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
10:53:47.165 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
10:53:47.667 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
10:53:47.667 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
10:53:47.667 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
10:53:47.667 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:50437/done
10:53:47.667 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:50437/login?redirectUri=http://127.0.0.1:50437/done
10:53:47.675 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
10:53:47.675 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
10:53:47.676 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:50437/oauth2/authorization/keycloak
10:53:47.683 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:50437/authorize
10:53:47.683 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
10:53:47.689 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
10:53:47.709 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:50437/authenticate
10:53:47.709 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
10:53:47.709 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
10:53:47.717 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
10:53:47.717 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
10:53:47.717 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
10:53:47.718 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
10:53:52.926 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
10:53:52.928 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
10:53:52.928 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
10:53:52.928 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
10:53:52.928 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:53:52.929 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:53:52.932 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:52.933 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:53:52.933 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:53:52.933 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:52.934 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:52.935 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:52.949 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: local-parallel
10:53:52.950 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
10:53:52.952 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:52.952 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
10:53:52.953 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
10:53:52.954 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://127.0.0.1:50451
10:53:52.954 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:52.955 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:52.955 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
10:53:52.956 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
10:53:52.956 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
10:53:52.956 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:50451/done
10:53:52.956 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:50451/login?redirectUri=http://127.0.0.1:50451/done
10:53:52.969 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
10:53:52.970 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
10:53:52.970 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:50451/oauth2/authorization/keycloak
10:53:52.986 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:50451/authorize
10:53:52.986 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
10:53:53.007 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
10:53:53.069 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:50451/authenticate
10:53:53.069 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
10:53:53.069 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
10:53:53.081 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
10:53:53.082 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
10:53:53.082 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
10:53:53.082 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
10:53:58.291 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
10:53:58.292 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: /login?error
10:53:58.292 [main] ERROR com.erp.utils.auth.AuthService - ❌ Backend rejected the OAuth code
10:53:58.292 [main] ERROR com.erp.utils.auth.AuthService -    Redirect URL: /login?error
10:53:58.793 [main] WARN  com.erp.utils.auth.AuthService - Local OAuth login timed out or returned a slow callback error; retrying once with a fresh session
10:53:58.793 [main] INFO  com.erp.utils.auth.AuthService - 🚀 Starting NEW browser login flow with redirectUri
10:53:58.793 [main] INFO  com.erp.utils.auth.AuthService -    Username: test-user
10:53:58.793 [main] INFO  com.erp.utils.auth.AuthService -    Target URL: http://127.0.0.1:50451/done
10:53:58.793 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 1: Accessing login endpoint: http://127.0.0.1:50451/login?redirectUri=http://127.0.0.1:50451/done
10:53:58.800 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received redirect to Keycloak
10:53:58.800 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Got JSESSIONID: initial-...
10:53:58.800 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 2: Following redirect to Keycloak: http://127.0.0.1:50451/oauth2/authorization/keycloak
10:53:58.807 [main] INFO  com.erp.utils.auth.AuthService -    ⚠️ Additional redirect detected: http://127.0.0.1:50451/authorize
10:53:58.807 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 3: Loading Keycloak login page
10:53:58.814 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 4: Parsing Keycloak login form
10:53:58.843 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Form action URL: http://127.0.0.1:50451/authenticate
10:53:58.843 [main] INFO  com.erp.utils.auth.AuthService -    ✅ AUTH_SESSION_ID: keycloak-auth-sessio...
10:53:58.843 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 5: Submitting credentials to Keycloak
10:53:58.851 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Received OAuth callback
10:53:58.852 [main] INFO  com.erp.utils.auth.AuthService -    ✅ Keycloak cookies: []
10:53:58.852 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 6: Executing OAuth callback to backend
10:53:58.852 [main] INFO  com.erp.utils.auth.AuthService -    Using JSESSIONID: initial-...
10:53:58.862 [main] INFO  com.erp.utils.auth.AuthService -    Callback response status: 302
10:53:58.862 [main] INFO  com.erp.utils.auth.AuthService -    Final redirect: http://127.0.0.1:50451/done
10:53:58.862 [main] INFO  com.erp.utils.auth.AuthService - 📍 Step 7: Following final redirect to target: http://127.0.0.1:50451/done
10:53:58.871 [main] INFO  com.erp.utils.auth.AuthService -    Final response status: 200
10:53:58.871 [main] INFO  com.erp.utils.auth.AuthService - ✅ Browser session established successfully
10:53:58.871 [main] INFO  com.erp.utils.auth.AuthService -    Final cookies: [JSESSIONID]
10:53:58.871 [main] INFO  com.erp.utils.auth.AuthService -    JSESSIONID: verified...
10:53:58.879 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:53:58.880 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:53:58.882 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:58.882 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:53:58.883 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:53:58.883 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:58.883 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:58.884 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:59.135 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: framework
10:53:59.136 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env
10:53:59.137 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:59.137 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): http://localhost:8080
10:53:59.137 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): http://localhost:8080
10:53:59.138 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:59.138 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:59.138 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:59.147 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-428bb162-985e-4f69-addf-f3e7bad6228a (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-3291802618657038784\results.jsonl)
10:53:59.149 [main] INFO  com.erp.listeners.TcmReportListener - No test results to send to TCM
10:53:59.154 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=runner-invocation (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-3291802618657038784\results.jsonl)
10:53:59.215 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
10:53:59.223 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-34cede38-283e-4fbf-9eba-99c9a9516eee (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-3291802618657038784\results.jsonl)
10:53:59.229 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-a0e3d4dc-93d8-41de-8efb-bc0b130566be (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-3291802618657038784\results.jsonl)
10:53:59.249 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
10:53:59.250 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Framework infrastructure remoteRunId=suite-b968c338-3e54-4bbf-ae2e-7f1e53b1cad0 (outbox=C:\Users\gigam\IdeaProjects\erp-auto-test\target\framework-tests\listener-3291802618657038784\results.jsonl)
10:53:59.266 [main] INFO  com.erp.listeners.TcmReportListener - TCM import complete: runId=1, matched=1, skippedManual=0, unmatched=[]
10:53:59.270 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:53:59.271 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:53:59.273 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:53:59.273 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:53:59.274 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:53:59.274 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:53:59.274 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:53:59.274 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:53:59.298 [main] WARN  com.erp.fixtures.StorageFixture - Refusing cleanup of storage 999: not created by this suite
10:53:59.651 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
10:53:59.668 [main] WARN  c.erp.fixtures.TestArtifactRegistry - Cleanup cannot track POST /api/v1/storages [CREATE_STORAGE] → StorageResponse: successful create returned an unreadable id
10:53:59.876 [main] INFO  com.erp.fixtures.OrderFixture - Cancelled open order 71 (state=null, storage=999) to clear holds
10:53:59.962 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
10:53:59.962 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
10:53:59.994 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
10:54:00.039 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: deleted 1 regions by name prefix
10:54:00.119 [main] WARN  c.erp.fixtures.StorageRegionFixture - Cleanup: delete region 71 returned HTTP 500; retained for retry
10:54:00.316 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: removed viewer 999 from region 71
10:54:00.343 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: probing 1 storages for explicit grants to viewer 999
10:54:00.348 [main] INFO  c.erp.fixtures.StorageRegionFixture - Purge: revoked explicit grant visible=71 viewer=999
10:54:00.376 [main] WARN  c.erp.fixtures.StorageRegionFixture - Purge: viewer 999 still sees 2 entries in /names: [71, 72]
10:54:00.384 [main] INFO  com.erp.utils.auth.AuthService - 🔐 AuthService initialized
10:54:00.386 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Binding role DYNAMIC_LOCATION_OWNER to Keycloak user created-actor
10:54:00.388 [main] WARN  com.erp.api.clients.ApiExecutor - ⚠️ DYNAMIC_LOCATION_OWNER returned 401 — re-login and retry once
10:54:00.388 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Authenticating and caching session for: DYNAMIC_LOCATION_OWNER (created-actor)
10:54:00.389 [main] INFO  com.erp.api.clients.ApiExecutor - 🔐 Restored the default actor for role DYNAMIC_LOCATION_OWNER
10:54:00.428 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:54:00.429 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:54:00.431 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:54:00.432 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:54:00.432 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:54:00.432 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:54:00.432 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:54:00.433 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:54:00.435 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
10:54:00.436 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 0 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
10:54:00.438 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
10:54:00.439 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
10:54:00.439 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
10:54:00.439 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
10:54:00.439 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: admin
10:54:00.439 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
10:54:00.524 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:54:00.553 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:54:00.844 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:54:00.873 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:54:00.907 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create storage successful (Status: 200)
10:54:00.962 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:54:01.643 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:54:01.666 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:54:01.686 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:54:01.708 [main] INFO  com.erp.fixtures.BaseFixture - ✅ GET storage inventory successful (Status: 200)
10:54:02.180 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 19 successful (Status: 200)
10:54:02.186 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
10:54:02.214 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Update tech map mode for storage 7 successful (Status: 200)
10:54:02.216 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create tech map successful (Status: 200)
10:54:02.472 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

10:54:02.502 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

10:54:02.523 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

10:54:02.554 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for PUT /api/v1/technological-maps/{id} [UPDATE_TECH_MAP_NAME] → TechnologicalMapResponse: 1 expectation failed.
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

10:54:02.582 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for GET /api/v1/technological-maps/{id}?storageId={storageId} [default] → TechnologicalMapResponse: 1 expectation failed.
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


10:54:02.686 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
10:54:02.686 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
10:54:02.687 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Seeding stock via relocation receive: storage=2, resources={3=4.0}
10:54:02.687 [main] INFO  c.e.d.f.r.RelocationStockSeeder - Relocation receive completed with status 200
10:54:02.796 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
10:54:02.815 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
10:54:02.830 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
10:54:02.847 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment group successful (Status: 201)
10:54:02.873 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

10:54:02.885 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

10:54:02.898 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

10:54:02.911 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

10:54:02.923 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

10:54:02.940 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

10:54:02.954 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

10:54:02.975 [main] ERROR com.erp.validators.SchemaRegistry - ❌ Schema validation failed for POST /api/v1/equipment [default] → EquipmentCreateResponse: 1 expectation failed.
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

10:54:02.983 [main] INFO  com.erp.fixtures.BaseFixture - ✅ Create equipment successful (Status: 201)
10:54:11.397 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=72; retained for retry
10:54:11.398 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
10:54:11.437 [main] WARN  com.erp.fixtures.StorageFixture - Cleanup: failed to archive test storage id=71; retained for retry
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 52.85 s -- in TestSuite
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 193, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  58.676 s
[INFO] Finished at: 2026-12-16T10:54:11+02:00
[INFO] ------------------------------------------------------------------------
