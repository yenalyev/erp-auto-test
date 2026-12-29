package com.erp.tests.framework;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.models.response.PagedRelocationInternalResponse;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import io.qameta.allure.*;
import io.qameta.allure.model.TestResult;
import io.qameta.allure.model.TestResultContainer;
import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import org.slf4j.LoggerFactory;
import org.testng.annotations.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.*;
import java.util.zip.GZIPOutputStream;
import static org.assertj.core.api.Assertions.*;

public class HttpClientInfrastructureTest {
    private static final String COOKIE = "synthetic-cookie-73x";
    private static final String AUTH = "synthetic-auth-84x";
    private static final String PASSWORD = "synthetic-password-95x";
    private static final String RESPONSE_TOKEN = "synthetic-response-16x";
    private HttpServer server;
    private ExecutorService executor;
    private FrameworkProperties properties;
    private final Queue<WireRequest> requests = new ConcurrentLinkedQueue<>();

    private record WireRequest(String method, String contentType, String cookie, String auth, String body) { }

    @BeforeClass
    public void startLocalServer() throws Exception {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        executor = Executors.newCachedThreadPool();
        server.setExecutor(executor);
        server.createContext("/", exchange -> {
            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            requests.add(new WireRequest(exchange.getRequestMethod(), exchange.getRequestHeaders().getFirst("Content-Type"),
                    exchange.getRequestHeaders().getFirst("Cookie"), exchange.getRequestHeaders().getFirst("Authorization"), body));
            try {
                if (exchange.getRequestURI().getPath().equals("/slow")) Thread.sleep(1700);
                byte[] response = ("{\"access_token\":\"" + RESPONSE_TOKEN + "\",\"value\":\"kept\"}").getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.getResponseHeaders().add("Set-Cookie", "SESSION=" + RESPONSE_TOKEN + "; HttpOnly");
                exchange.sendResponseHeaders(200, response.length);
                exchange.getResponseBody().write(response);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (java.io.IOException ignored) {
                // A client timeout deliberately closes its connection.
            } finally {
                exchange.close();
            }
        });
        server.start();
        String url = "http://127.0.0.1:" + server.getAddress().getPort();
        properties = new FrameworkProperties(Map.of("env", "framework", "backend.url", url, "base.url", url,
                "api.timeout", "1", "logging.verbose", "false", "tcm.enabled", "false", "google.sheets.enabled", "false"));
        RestAssured.reset();
    }

    @AfterClass(alwaysRun = true)
    public void stopLocalServer() {
        if (server != null) server.stop(0);
        if (executor != null) executor.shutdownNow();
        RestAssured.reset();
        RequestDiagnostics.clear();
        if (properties != null) properties.close();
    }

    @DataProvider(name = "verbose")
    public Object[][] verbose() { return new Object[][]{{false}, {true}}; }

    @Test(dataProvider = "verbose")
    public void redactsArtifactsAndLogsWithoutChangingTheWire(boolean verbose) {
        System.setProperty("logging.verbose", String.valueOf(verbose));
        ConfigProvider.reload();
        requests.clear();
        Map<String, String> attachments = new ConcurrentHashMap<>();
        AllureLifecycle previous = Allure.getLifecycle();
        Logger logger = (Logger) LoggerFactory.getLogger(SafeHttpDiagnosticsFilter.class);
        ListAppender<ILoggingEvent> logs = new ListAppender<>();
        logs.start();
        logger.addAppender(logs);
        AllureLifecycle lifecycle = new AllureLifecycle(new AllureResultsWriter() {
            public void write(TestResult result) { }
            public void write(TestResultContainer container) { }
            public void write(String source, InputStream attachment) {
                try { attachments.put(source, new String(attachment.readAllBytes(), StandardCharsets.UTF_8)); }
                catch (java.io.IOException e) { throw new java.io.UncheckedIOException(e); }
            }
        });
        String uuid = UUID.randomUUID().toString();
        try {
            Allure.setLifecycle(lifecycle);
            lifecycle.scheduleTestCase(new TestResult().setUuid(uuid).setName("local HTTP redaction"));
            lifecycle.startTestCase(uuid);
            RestAssured.replaceFiltersWith(new SafeHttpDiagnosticsFilter(false));
            HeaderSessionClient client = new HeaderSessionClient();
            Response response = client.executeWithCookies(Method.POST, "/echo?access_token=" + PASSWORD,
                    Map.of("password", PASSWORD, "nested", Map.of("client_secret", PASSWORD), "value", "kept"),
                    Map.of("SESSION", COOKIE));
            assertThat(response.statusCode()).isEqualTo(200);
            assertThat(response.jsonPath().getString("access_token")).isEqualTo(RESPONSE_TOKEN);
            WireRequest wire = requests.element();
            assertThat(wire.cookie()).contains(COOKIE);
            assertThat(wire.auth()).contains(AUTH);
            assertThat(wire.body()).contains(PASSWORD);
            assertThat(attachments).hasSize(2); // Global + client filters must not duplicate attachments.
            String reports = String.join("\n", attachments.values()) + RequestDiagnostics.lastRequest();
            assertThat(reports).contains("kept", "<redacted>").doesNotContain(COOKIE, AUTH, PASSWORD, RESPONSE_TOKEN);
            String logText = logs.list.stream().map(ILoggingEvent::getFormattedMessage)
                    .collect(java.util.stream.Collectors.joining("\n"));
            assertThat(logText).isNotBlank().doesNotContain(COOKIE, AUTH, PASSWORD, RESPONSE_TOKEN);
        } finally {
            lifecycle.stopTestCase(uuid);
            Allure.setLifecycle(previous);
            logger.detachAppender(logs);
            logs.stop();
            RestAssured.reset();
        }
    }

    @DataProvider(name = "requestKinds")
    public Object[][] requestKinds() { return new Object[][]{{"JSON"}, {"POST"}, {"PUT"}, {"FILE"}, {"JSON_FILE"}}; }

    @Test
    public void preservesRepeatedFilePartsAndUkrainianFilenames() {
        for (Method method : List.of(Method.POST, Method.PUT)) {
            requests.clear();
            var files = List.of(new SessionClient.UploadFile("акт.pdf", "application/pdf",
                    "%PDF-first".getBytes(StandardCharsets.UTF_8)),
                    new SessionClient.UploadFile("фото.png", "image/png", new byte[]{11, 12, 13}));
            var response = new SessionClient().executeMultipartFiles(method, "/echo", Map.of("SESSION", COOKIE),
                    Map.of("description", "брак", "password", PASSWORD), "attachment", files);
            assertThat(response.statusCode()).isEqualTo(200);
            WireRequest wire = requests.element();
            assertThat(wire.method()).isEqualTo(method.name());
            assertThat(wire.body()).contains("filename=\"акт.pdf\"", "filename=\"фото.png\"", "брак", "%PDF-first");
            assertThat(wire.body().indexOf("filename=\"акт.pdf\""))
                    .isLessThan(wire.body().indexOf("filename=\"фото.png\""));
            assertThat(RequestDiagnostics.lastRequest()).contains("Multipart parts:", "/echo")
                    .doesNotContain(COOKIE, PASSWORD, "%PDF-first", "акт.pdf");
        }
    }

    @Test(dataProvider = "requestKinds")
    public void preservesJsonAndMultipartPayloads(String kind) {
        requests.clear();
        Response response = send(kind, "/echo");
        assertThat(response.statusCode()).isEqualTo(200);
        WireRequest wire = requests.element();
        assertThat(wire.cookie()).contains(COOKIE);
        assertThat(wire.method()).isEqualTo(kind.equals("PUT") ? "PUT" : "POST");
        assertThat(wire.contentType()).startsWith(kind.equals("JSON") ? "application/json" : "multipart/form-data");
        assertThat(wire.body()).contains("payload-kept");
        if (!kind.equals("FILE")) assertThat(wire.body()).contains(PASSWORD);
        if (kind.equals("JSON_FILE")) {
            assertThat(wire.body()).contains("name=\"request\"", "application/json",
                    "name=\"file\"", "filename=\"sample.pdf\"", "application/pdf", "%PDF-payload-kept");
        }
        assertThat(RequestDiagnostics.lastRequest()).doesNotContain(COOKIE, PASSWORD);
    }

    @Test(dataProvider = "requestKinds")
    public void allRequestTypesRespectTheConfiguredTimeout(String kind) {
        long initializationStart = System.nanoTime();
        SessionClient client = new SessionClient();
        long initializationMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - initializationStart);
        // Initialize the serializer, filters and HTTP stack for this request kind before
        // measuring the configured transport timeout (especially in a fresh JVM).
        long preflightStart = System.nanoTime();
        Response preflight = send(client, kind, "/echo");
        long preflightMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - preflightStart);
        assertThat(preflight.statusCode()).isEqualTo(200);
        assertThat(ConfigProvider.getTimeout()).isEqualTo(1);

        long start = System.nanoTime();
        Throwable thrown = catchThrowable(() -> send(client, kind, "/slow"));
        long elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
        Allure.addAttachment("HTTP timeout timing", "text/plain", String.format(
                "kind=%s%nclientInitializationMs=%d%npreflightMs=%d%ntimeoutRequestMs=%d%nconfiguredTimeoutMs=1000%n",
                kind, initializationMs, preflightMs, elapsedMs));
        assertThat(thrown).as("Expected timeout for %s", kind).isNotNull();
        Throwable root = thrown;
        while (root.getCause() != null) root = root.getCause();
        assertThat(root).isInstanceOf(SocketTimeoutException.class);
        assertThat(elapsedMs).as("Timeout request duration for %s (ms)", kind).isLessThan(5000);
        assertThat(RequestDiagnostics.lastRequest()).contains("/slow").doesNotContain(COOKIE);
        assertThat(thrown.getMessage()).doesNotContain("serialize multipart");
    }

    @Test
    public void masksEscapedJsonAndCaseInsensitiveHeaders() {
        String diagnostic = "Authorization: Bearer wire-auth\nSet-Cookie: SESSION=wire-cookie\n"
                + "{\"PASSWORD\":\"quote\\\"secret\",\"refreshToken\":\"refresh-secret\",\"safe\":\"ok\"}";
        assertThat(HttpSecretRedactor.redact(diagnostic)).contains("\"safe\":\"ok\"")
                .doesNotContain("wire-auth", "wire-cookie", "secret");
    }

    @Test
    public void readsBotGzipResponseLargerThanTwentyMiB() throws IOException {
        byte[] decoded = new byte[20 * 1024 * 1024 + 1];
        Arrays.fill(decoded, (byte) ' ');
        decoded[0] = '[';
        decoded[1] = ']';
        byte[] compressed = gzip(decoded);
        respondWith("/bot/large-inventory", compressed, "gzip");

        assertThat(ConfigProvider.getBotApiMaxResponseBytes()).isEqualTo(64L * 1024 * 1024);
        BotInternalApiClient.TimedResponse response = new BotInternalApiClient()
                .get(ConfigProvider.getBackendUrl() + "/bot/large-inventory", AUTH);

        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.body()).isEqualTo(decoded);
    }

    @Test
    public void enforcesBotGzipLimitOnDecodedBytes() throws IOException {
        byte[] compressed = gzip(new byte[256]);
        respondWith("/bot/limited-inventory", compressed, "gzip");

        assertThat(compressed.length).isLessThan(64);
        try (FrameworkProperties limit = new FrameworkProperties(Map.of("bot.api.max.response.bytes", "64"))) {
            String url = ConfigProvider.getBackendUrl() + "/bot/limited-inventory";
            assertThatThrownBy(() -> new BotInternalApiClient().get(url, AUTH))
                    .isInstanceOf(IllegalStateException.class)
                    .hasMessageContaining("max allowed bytes (64)", "decoding 256 bytes");
        }
    }

    @Test
    public void readsBotRelocationsUsingPagedEndpointContract() throws IOException {
        String path = "/api/v1/internal/relocations";
        byte[] body = """
                {"content":[{"id":123}],"page":{"size":20,"number":0,"totalElements":21,"totalPages":2}}
                """.getBytes(StandardCharsets.UTF_8);
        respondWith(path, body, null);

        BotInternalApiClient.TimedResponse response = new BotInternalApiClient()
                .get(ConfigProvider.getBackendUrl() + path, AUTH);
        ObjectMapper mapper = new ObjectMapper();
        var type = mapper.constructType(ApiEndpointDefinition.INTERNAL_RELOCATION_GET_ALL.getResponseFullType());
        Object decoded = mapper.readValue(response.body(), type);

        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(decoded).isInstanceOfSatisfying(PagedRelocationInternalResponse.class, page -> {
            assertThat(page.content()).singleElement().satisfies(relocation -> assertThat(relocation.getId()).isEqualTo(123L));
            assertThat(page.page()).isEqualTo(new PagedRelocationInternalResponse.PageMetadata(20L, 0L, 21L, 2L));
        });
    }

    private static byte[] gzip(byte[] body) throws IOException {
        ByteArrayOutputStream result = new ByteArrayOutputStream();
        try (GZIPOutputStream stream = new GZIPOutputStream(result)) {
            stream.write(body);
        }
        return result.toByteArray();
    }

    private void respondWith(String path, byte[] body, String contentEncoding) {
        server.createContext(path, exchange -> {
            try (exchange) {
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                if (contentEncoding != null) {
                    exchange.getResponseHeaders().set("Content-Encoding", contentEncoding);
                }
                exchange.sendResponseHeaders(200, body.length);
                exchange.getResponseBody().write(body);
            }
        });
    }

    private Response send(String kind, String path) {
        return send(new SessionClient(), kind, path);
    }

    private Response send(SessionClient client, String kind, String path) {
        Map<String, String> cookies = Map.of("SESSION", COOKIE);
        return switch (kind) {
            case "JSON" -> client.executeWithCookies(Method.POST, path, Map.of("value", "payload-kept", "password", PASSWORD), cookies);
            case "POST" -> client.executeMultipartPost(path, cookies, "request", Map.of("value", "payload-kept", "password", PASSWORD));
            case "PUT" -> client.executeMultipartPut(path, cookies, "request", Map.of("value", "payload-kept", "password", PASSWORD));
            case "FILE" -> client.executeMultipartFilePost(path, cookies, "file",
                    "payload-kept".getBytes(StandardCharsets.UTF_8), "sample.txt", "text/plain");
            case "JSON_FILE" -> client.executeMultipartJsonFilePost(path, cookies,
                    Map.of("value", "payload-kept", "password", PASSWORD),
                    "%PDF-payload-kept".getBytes(StandardCharsets.UTF_8), "sample.pdf", "application/pdf");
            default -> throw new IllegalArgumentException(kind);
        };
    }

    private static class HeaderSessionClient extends SessionClient {
        HeaderSessionClient() { requestSpec.header("Authorization", "Bearer " + AUTH); }
    }
}
