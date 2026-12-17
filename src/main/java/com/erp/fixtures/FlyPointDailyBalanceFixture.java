package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.test_context.TestContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.time.LocalDate;
import java.time.Duration;
import java.math.BigDecimal;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.StreamSupport;

import static org.assertj.core.api.Assertions.assertThat;

/** Reads the real correction worker's result. Does not seed snapshots or invoke global jobs. */
public final class FlyPointDailyBalanceFixture extends BaseFixture {
    private static final ObjectMapper JSON = new ObjectMapper();
    public static final Duration CORRECTION_TIMEOUT = Duration.ofMinutes(5);

    public FlyPointDailyBalanceFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
    }

    public JsonNode read(long pointId, long resourceId) throws Exception {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.FLY_POINT_GET_OPERATION_HISTORY,
                UserRole.ADMIN, Map.of("resourceIds", resourceId, "size", 100), pointId);
        assertThat(response.statusCode()).as("History status for point %s", pointId).isEqualTo(200);
        return JSON.readTree(response.asString());
    }

    @Step("Дочекатися точних денних залишків після поправок, максимум 5 хвилин")
    public JsonNode awaitBalances(long pointId, long resourceId, Map<LocalDate, DailyBalance> expected) throws Exception {
        return await(pointId, resourceId, expected.toString(), result -> expected.entrySet().stream().allMatch(entry ->
                StreamSupport.stream(result.path("content").spliterator(), false).anyMatch(row ->
                        entry.getKey().toString().equals(row.path("date").asText())
                                && equalAmount(row.path("balanceStart"), entry.getValue().start())
                                && equalAmount(row.path("balanceEnd"), entry.getValue().end()))));
    }

    @Step("Дочекатися точних залишків операцій після поправок, максимум 5 хвилин")
    public JsonNode awaitOperationBalances(long pointId, long resourceId, Map<Long, BigDecimal> expected) throws Exception {
        return await(pointId, resourceId, expected.toString(), result -> expected.entrySet().stream().allMatch(entry -> {
            var matches = StreamSupport.stream(result.path("content").spliterator(), false)
                    .flatMap(group -> StreamSupport.stream(group.path("operations").spliterator(), false))
                    .filter(op -> op.path("operationId").asLong() == entry.getKey()).toList();
            return matches.size() == 1 && equalAmount(matches.getFirst().path("balanceAfter"), entry.getValue());
        }));
    }

    private JsonNode await(long pointId, long resourceId, String expected, Predicate<JsonNode> ready) throws Exception {
        long started = System.nanoTime();
        long deadline = started + CORRECTION_TIMEOUT.toNanos();
        JsonNode result;
        boolean first = true;
        do {
            result = read(pointId, resourceId);
            if (first) {
                Allure.addAttachment("Денні залишки до очікування", "application/json", result.toString(), ".json");
                first = false;
            }
            if (ready.test(result)) {
                Allure.addAttachment("Денні залишки після поправок", "application/json", result.toString(), ".json");
                attachTiming(started);
                return result;
            }
            long remainingMs = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis(deadline - System.nanoTime());
            if (remainingMs > 0) Thread.sleep(Math.min(2000, remainingMs));
        } while (System.nanoTime() < deadline);
        Allure.addAttachment("Денні залишки після таймауту поправок", "application/json", result.toString(), ".json");
        attachTiming(started);
        throw new AssertionError("History balances did not converge within " + CORRECTION_TIMEOUT.toSeconds()
                + " seconds; expected=" + expected + "; lastResponse=" + result);
    }

    private static boolean equalAmount(JsonNode actual, BigDecimal expected) {
        return actual.isNumber() && actual.decimalValue().compareTo(expected) == 0;
    }

    private static void attachTiming(long started) {
        Allure.addAttachment("Час очікування поправок", "elapsedMs="
                + java.util.concurrent.TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - started)
                + ", timeoutMs=" + CORRECTION_TIMEOUT.toMillis());
    }

    public record DailyBalance(BigDecimal start, BigDecimal end) {
        public DailyBalance(long start, long end) { this(BigDecimal.valueOf(start), BigDecimal.valueOf(end)); }
    }
}
