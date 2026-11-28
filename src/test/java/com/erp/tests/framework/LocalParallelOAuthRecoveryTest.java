package com.erp.tests.framework;

import com.erp.utils.auth.AuthService;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import org.testng.annotations.Test;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LocalParallelOAuthRecoveryTest {
    @Test
    public void restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError() throws Exception {
        try (var flow = new OAuthFlow(1, 5200); var properties = localProperties(flow)) {
            assertThat(flow.login()).containsEntry("JSESSIONID", "verified-session-2");
            assertThat(flow.authorizationCookies).containsExactly("initial-session-1", "initial-session-2");
            assertThat(flow.keycloakCookies).containsExactly("keycloak-auth-session-1", "keycloak-auth-session-2");
            assertThat(flow.callbacks).containsExactly(
                    "code=code-1&state=state-1; initial-session-1",
                    "code=code-2&state=state-2; initial-session-2");
        }
    }

    @Test
    public void preservesOAuthErrorWhenSecondCallbackAlsoFails() throws Exception {
        try (var flow = new OAuthFlow(2, 5200); var properties = localProperties(flow)) {
            assertThatThrownBy(flow::login).isExactlyInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Backend returned redirect to /login?error");
            assertThat(flow.attempts).hasValue(2);
        }
    }

    @Test
    public void doesNotRetryFastCallbackRejection() throws Exception {
        try (var flow = new OAuthFlow(1, 0); var properties = localProperties(flow)) {
            assertThatThrownBy(flow::login).isExactlyInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Backend returned redirect to /login?error");
            assertThat(flow.attempts).hasValue(1);
        }
    }

    @Test
    public void doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile() throws Exception {
        try (var flow = new OAuthFlow(1, 5200); var properties = new FrameworkProperties(
                Map.of("env", "framework", "auth.keycloak.url", flow.url))) {
            assertThatThrownBy(flow::login).isExactlyInstanceOf(RuntimeException.class)
                    .hasMessageContaining("Backend returned redirect to /login?error");
            assertThat(flow.attempts).hasValue(1);
        }
    }

    private static FrameworkProperties localProperties(OAuthFlow flow) {
        return new FrameworkProperties(Map.of("env", "local-parallel", "auth.keycloak.url", flow.url));
    }

    private static final class OAuthFlow implements AutoCloseable {
        private final HttpServer server;
        private final String url;
        private final AtomicInteger attempts = new AtomicInteger();
        private final ConcurrentLinkedQueue<String> authorizationCookies = new ConcurrentLinkedQueue<>();
        private final ConcurrentLinkedQueue<String> keycloakCookies = new ConcurrentLinkedQueue<>();
        private final ConcurrentLinkedQueue<String> callbacks = new ConcurrentLinkedQueue<>();
        private final int failedCallbacks;
        private final long callbackDelayMs;

        private OAuthFlow(int failedCallbacks, long callbackDelayMs) throws IOException {
            this.failedCallbacks = failedCallbacks;
            this.callbackDelayMs = callbackDelayMs;
            server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            url = "http://127.0.0.1:" + server.getAddress().getPort();
            server.createContext("/", this::serve);
            server.start();
        }

        private Map<String, String> login() {
            return new AuthService(url).loginWithRedirectUri("test-user", "test-password", url + "/done");
        }

        private void serve(HttpExchange exchange) throws IOException {
            try (exchange) {
                int attempt = attempts.get();
                switch (exchange.getRequestURI().getPath()) {
                    case "/login" -> {
                        exchange.getResponseHeaders().add("Set-Cookie",
                                "JSESSIONID=initial-session-" + attempts.incrementAndGet() + "; Path=/");
                        redirect(exchange, url + "/oauth2/authorization/keycloak");
                    }
                    case "/oauth2/authorization/keycloak" -> {
                        authorizationCookies.add(cookie(exchange, "JSESSIONID"));
                        redirect(exchange, url + "/authorize");
                    }
                    case "/authorize" -> {
                        exchange.getResponseHeaders().add("Set-Cookie",
                                "AUTH_SESSION_ID=keycloak-auth-session-" + attempt + "; Path=/");
                        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
                        byte[] form = ("<html><body><form id=\"kc-form-login\" action=\""
                                + url + "/authenticate\"></form></body></html>").getBytes(StandardCharsets.UTF_8);
                        exchange.sendResponseHeaders(200, form.length);
                        exchange.getResponseBody().write(form);
                    }
                    case "/authenticate" -> {
                        keycloakCookies.add(cookie(exchange, "AUTH_SESSION_ID"));
                        exchange.getRequestBody().readAllBytes();
                        redirect(exchange, url + "/login/oauth2/code/keycloak?code=code-" + attempt
                                + "&state=state-" + attempt);
                    }
                    case "/login/oauth2/code/keycloak" -> {
                        callbacks.add(exchange.getRequestURI().getRawQuery() + "; " + cookie(exchange, "JSESSIONID"));
                        if (attempt <= failedCallbacks) {
                            // Simulate Spring waiting on the Keycloak JWKS endpoint before sending its generic error.
                            Thread.sleep(callbackDelayMs);
                            redirect(exchange, "/login?error");
                        } else {
                            exchange.getResponseHeaders().add("Set-Cookie",
                                    "JSESSIONID=verified-session-" + attempt + "; Path=/");
                            redirect(exchange, url + "/done");
                        }
                    }
                    case "/done" -> exchange.sendResponseHeaders(200, -1);
                    default -> exchange.sendResponseHeaders(404, -1);
                }
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
        }

        private static String cookie(HttpExchange exchange, String name) {
            String header = exchange.getRequestHeaders().getFirst("Cookie");
            if (header != null) {
                for (String value : header.split(";\\s*")) {
                    if (value.startsWith(name + "=")) {
                        return value.substring(name.length() + 1);
                    }
                }
            }
            return "<missing>";
        }

        private static void redirect(HttpExchange exchange, String location) throws IOException {
            exchange.getResponseHeaders().set("Location", location);
            exchange.sendResponseHeaders(302, -1);
        }

        @Override
        public void close() {
            server.stop(0);
        }
    }
}
