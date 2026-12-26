package com.erp.utils.helpers;

import com.erp.dto.tcm.TcmImportResponse;
import com.erp.dto.tcm.TcmResultDto;
import com.erp.dto.tcm.TcmRunImportRequest;
import com.erp.dto.tcm.TcmSuiteDto;
import com.erp.utils.config.ConfigProvider;
import io.restassured.http.ContentType;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.given;

@Slf4j
public class TcmApiClient {

    public static final String API_TOKEN_HEADER = "X-TCM-Api-Token";
    private static final int CONNECT_TIMEOUT_MS = 5_000;
    private static final int READ_TIMEOUT_MS = 300_000;

    private TcmApiClient() {
    }

    public static TcmSuiteDto fetchProcessSuite(long plan, long project, String remoteRunId) {
        return given().baseUri(ConfigProvider.getTcmBaseUrl())
                .header(API_TOKEN_HEADER, ConfigProvider.getTcmApiToken())
                .queryParam("projectId", project).queryParam("remoteRunId", remoteRunId)
                .when().get("/api/autotest/suites/process/{plan}", plan)
                .then().statusCode(200).extract().as(TcmSuiteDto.class);
    }

    public static String fetchManifest(java.util.UUID id,long project,String remote) {
        return given().baseUri(ConfigProvider.getTcmBaseUrl()).header(API_TOKEN_HEADER,ConfigProvider.getTcmApiToken())
                .queryParam("projectId",project).queryParam("remoteRunId",remote)
                .when().get("/api/autotest/manifests/{id}",id)
                .then().statusCode(200).extract().jsonPath().getString("payload");
    }

    public static TcmSuiteDto fetchFeatureSuite(long featureId) {
        return given()
                .baseUri(ConfigProvider.getTcmBaseUrl())
                .header(API_TOKEN_HEADER, ConfigProvider.getTcmApiToken())
                .when()
                .get("/api/autotest/suites/features/{featureId}", featureId)
                .then()
                .statusCode(200)
                .extract()
                .as(TcmSuiteDto.class);
    }

    public static TcmSuiteDto fetchAcSuite(long acId) {
        return given()
                .baseUri(ConfigProvider.getTcmBaseUrl())
                .header(API_TOKEN_HEADER, ConfigProvider.getTcmApiToken())
                .when()
                .get("/api/autotest/suites/ac/{acId}", acId)
                .then()
                .statusCode(200)
                .extract()
                .as(TcmSuiteDto.class);
    }

    public static TcmImportResponse submitRun(TcmRunImportRequest request) {
        String baseUrl = ConfigProvider.getTcmBaseUrl();
        String token = ConfigProvider.getTcmApiToken();

        var response = given()
                .baseUri(baseUrl)
                .header(API_TOKEN_HEADER, token)
                .contentType(ContentType.JSON)
                .body(request)
                .config(io.restassured.RestAssured.config()
                        .httpClient(io.restassured.config.HttpClientConfig.httpClientConfig()
                                .setParam("http.connection.timeout", CONNECT_TIMEOUT_MS)
                                .setParam("http.socket.timeout", READ_TIMEOUT_MS)))
                .when()
                .post("/api/autotest/runs");

        int statusCode = response.getStatusCode();
        if (statusCode < 200 || statusCode >= 300) {
            String body = response.getBody().asString();
            throw new IllegalStateException(
                    "TCM import failed with HTTP " + statusCode + ": " + summarizeErrorBody(body));
        }
        return response.as(TcmImportResponse.class);
    }

    /** Retry with exponential backoff: 1s, 2s, 4s. */
    public static TcmImportResponse submitRunWithRetry(TcmRunImportRequest request, int maxAttempts) {
        int attempts = Math.max(1, maxAttempts);
        Exception last = null;
        for (int attempt = 1; attempt <= attempts; attempt++) {
            try {
                return submitRun(request);
            } catch (Exception ex) {
                last = ex;
                log.warn("TCM import attempt {}/{} failed: {}", attempt, attempts, ex.getMessage());
                if (attempt < attempts) {
                    try {
                        TimeUnit.SECONDS.sleep(1L << (attempt - 1));
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException("Interrupted while retrying TCM import", ie);
                    }
                }
            }
        }
        throw new IllegalStateException(
                "TCM import failed after " + attempts + " attempts: "
                        + (last != null ? last.getMessage() : "unknown"),
                last);
    }

    private static String summarizeErrorBody(String body) {
        if (body == null || body.isBlank()) {
            return "(empty response)";
        }
        String trimmed = body.trim();
        return trimmed.length() > 500 ? trimmed.substring(0, 500) + "…" : trimmed;
    }

    public static TcmRunImportRequest buildRequest(String suiteName, List<BufferedResult> bufferedResults) {
        String env = System.getProperty("env", "debug");
        String runName = suiteName + " " + env;

        List<TcmResultDto> results = new ArrayList<>();
        for (BufferedResult buffered : bufferedResults) {
            results.add(TcmResultDto.builder()
                    .testCaseId(buffered.testCaseId())
                    .status(mapStatus(buffered.testngStatus()))
                    .durationMs(buffered.durationMs())
                    .errorMessage(buffered.errorMessage())
                    .executedAt(buffered.executedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                    .build());
        }

        Long testPlanId = TcmScopeContext.getTestPlanId();
        if (testPlanId == null || testPlanId <= 0) {
            testPlanId = ConfigProvider.getTcmTestPlanId();
        }

        TcmRunImportRequest.TcmRunImportRequestBuilder builder = TcmRunImportRequest.builder()
                .runName(runName)
                .environment(env)
                .suite(suiteName)
                .buildName("Maven")
                .results(results);

        Long featureId = firstPositive(TcmScopeContext.getFeatureId(), ConfigProvider.getTcmFeatureId());
        Long acId = firstPositive(TcmScopeContext.getAcId(), ConfigProvider.getTcmAcId());
        Long projectId = ConfigProvider.getTcmProjectId();
        if (featureId != null) {
            builder.featureId(featureId);
        } else if (acId != null) {
            builder.acId(acId);
        } else if (testPlanId > 0) {
            builder.testPlanId(testPlanId);
        }
        if (projectId != null && projectId > 0) {
            builder.projectId(projectId);
        }
        String remoteRunId = ConfigProvider.getTcmRemoteRunId();
        if (remoteRunId != null && !remoteRunId.isBlank()) {
            builder.remoteRunId(remoteRunId);
        }

        return builder.build();
    }

    public static String resolveSuiteRemoteRunId(String alreadyResolved) {
        if (alreadyResolved != null && !alreadyResolved.isBlank()) {
            return alreadyResolved;
        }
        String fromConfig = ConfigProvider.getTcmRemoteRunId();
        if (fromConfig != null && !fromConfig.isBlank()) {
            return fromConfig;
        }
        return "suite-" + java.util.UUID.randomUUID();
    }

    private static Long firstPositive(Long primary, Long fallback) {
        if (primary != null && primary > 0) {
            return primary;
        }
        if (fallback != null && fallback > 0) {
            return fallback;
        }
        return null;
    }

    private static String mapStatus(int testngStatus) {
        return switch (testngStatus) {
            case org.testng.ITestResult.SUCCESS -> "PASS";
            case org.testng.ITestResult.FAILURE -> "FAIL";
            case org.testng.ITestResult.SKIP -> "SKIPPED";
            default -> "NOT_RUN";
        };
    }

    public record BufferedResult(
            String testCaseId,
            int testngStatus,
            Long durationMs,
            String errorMessage,
            LocalDateTime executedAt
    ) {
    }
}
