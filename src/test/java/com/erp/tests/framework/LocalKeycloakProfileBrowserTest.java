package com.erp.tests.framework;

import com.erp.utils.auth.PlaywrightSessionProvider;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import org.testng.annotations.Test;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LocalKeycloakProfileBrowserTest {
    @Test
    public void completesRequiredProfileAndVerifiesAuthenticatedErpSession() throws Exception {
        try (var flow = new ProfileFlow(); var props = flow.properties();
             var browser = new PlaywrightSessionProvider(flow.url)) {
            browser.bootstrapPermanentPassword("autotest-role-probe", "one-time", "new-permanent");
            assertThat(flow.profileEmails).containsExactly("autotest-role-probe@example.test");
        }
    }

    @Test
    public void leavesTheProfileOfAnOrdinaryUserUntouched() throws Exception {
        try (var flow = new ProfileFlow(); var props = flow.properties();
             var browser = new PlaywrightSessionProvider(flow.url)) {
            assertThatThrownBy(() -> browser.bootstrapPermanentPassword("ordinary-user", "one-time", "new-permanent"))
                    .isInstanceOf(IllegalStateException.class).hasMessageContaining("status 401");
            assertThat(flow.profileEmails).isEmpty();
        }
    }

    private static final class ProfileFlow implements AutoCloseable {
        private static final String REALM = "/realms/tk";
        private static final String REQUIRED = REALM + "/login-actions/required-action";
        private final HttpServer server;
        private final String url;
        private final ConcurrentLinkedQueue<String> profileEmails = new ConcurrentLinkedQueue<>();

        private ProfileFlow() throws IOException {
            server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            url = "http://127.0.0.1:" + server.getAddress().getPort();
            server.createContext("/", this::serve);
            server.start();
        }

        private FrameworkProperties properties() {
            return new FrameworkProperties(Map.of("env", "local-parallel", "auth.keycloak.url", url,
                    "auth.keycloak.realm", "tk", "base.url", url, "backend.url", url, "api.timeout", "5"));
        }

        private void serve(HttpExchange exchange) throws IOException {
            try (exchange) {
                switch (exchange.getRequestURI().getPath()) {
                    case "/login" -> {
                        exchange.getResponseHeaders().add("Set-Cookie", "JSESSIONID=anonymous-session; Path=/");
                        redirect(exchange, REALM + "/login");
                    }
                    case REALM + "/login" -> html(exchange, """
                            <form method="post" action="/realms/tk/initial">
                              <input id="username" name="username">
                              <input id="password" name="password" type="password">
                              <button id="kc-login" type="submit">Sign in</button>
                            </form>
                            """);
                    case REALM + "/initial" -> html(exchange, """
                            <form method="post" action="/realms/tk/login-actions/required-action?execution=UPDATE_PASSWORD">
                              <input id="password-new" name="password-new" type="password">
                              <input id="password-confirm" name="password-confirm" type="password">
                              <div id="kc-form-buttons"><button type="submit">Save password</button></div>
                            </form>
                            """);
                    case REQUIRED -> handleRequiredAction(exchange);
                    case "/api/v1/users/me" -> {
                        String cookie = exchange.getRequestHeaders().getFirst("Cookie");
                        boolean authorized = cookie != null && cookie.contains("JSESSIONID=authenticated-session");
                        exchange.sendResponseHeaders(authorized ? 200 : 401, -1);
                    }
                    case "/done" -> html(exchange, "<p>Signed in</p>");
                    default -> exchange.sendResponseHeaders(404, -1);
                }
            }
        }

        private void handleRequiredAction(HttpExchange exchange) throws IOException {
            if ("execution=UPDATE_PASSWORD".equals(exchange.getRequestURI().getQuery())) {
                exchange.getRequestBody().readAllBytes();
                redirect(exchange, REQUIRED + "?execution=VERIFY_PROFILE");
            } else if ("GET".equals(exchange.getRequestMethod())) {
                html(exchange, """
                        <form id="kc-update-profile-form" method="post"
                              action="/realms/tk/login-actions/required-action?execution=VERIFY_PROFILE">
                          <input id="email" name="email" type="email">
                          <button name="cancel-aia" value="true" type="submit">Cancel</button>
                          <input type="submit" value="Save profile">
                        </form>
                        """);
            } else {
                String form = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                String email = form.startsWith("email=") ? URLDecoder.decode(form.substring("email=".length()),
                        StandardCharsets.UTF_8) : "";
                profileEmails.add(email);
                if ("autotest-role-probe@example.test".equals(email)) {
                    exchange.getResponseHeaders().add("Set-Cookie", "JSESSIONID=authenticated-session; Path=/");
                    redirect(exchange, "/done");
                } else {
                    exchange.sendResponseHeaders(400, -1);
                }
            }
        }

        private static void html(HttpExchange exchange, String text) throws IOException {
            byte[] body = ("<!doctype html><html><body>" + text + "</body></html>").getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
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
