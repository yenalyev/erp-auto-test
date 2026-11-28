package com.erp.tests.framework;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.GlobalPlanFixture;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.config.LocalFixtureEnvironment;
import io.restassured.builder.ResponseBuilder;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LocalFixtureEnvironmentTest {

    private static final Map<String, String> WORKER = Map.of(
            "env", "local-parallel",
            "base.url", "http://localhost:5173",
            "backend.url", "http://localhost:8080",
            "auth.keycloak.url", "http://keycloak:8090",
            "db.url", "jdbc:postgresql://postgres:5432/tkdb",
            "db.username", "tk_local",
            "use.database", "true",
            "ssh.enabled", "false");
    private static final Map<String, String> LOCAL_ERP = Map.of(
            "env", "local",
            "base.url", "http://localhost:3000",
            "backend.url", "http://127.0.0.1:9000/server",
            "auth.keycloak.url", "http://[::1]:8180",
            "db.url", "jdbc:postgresql://localhost:55432/erp_test?sslmode=disable",
            "use.database", "false",
            "ssh.enabled", "false");

    @DataProvider
    public Object[][] configurationsOutsideWorker() {
        return new Object[][]{
                {"env", "staging"},
                {"base.url", "https://erp.example.com"},
                {"backend.url", "https://erp.example.com/server"},
                {"auth.keycloak.url", "https://auth.example.com"},
                {"db.url", "jdbc:postgresql://dev.example.com:5432/tkdb"},
                {"db.username", "postgres"},
                {"use.database", "false"},
                {"ssh.enabled", "true"}
        };
    }

    @Test(dataProvider = "configurationsOutsideWorker")
    public void rejectsPlanCleanupOutsideWorker(String key, String value) {
        Map<String, String> config = new HashMap<>(WORKER);
        config.put(key, value);
        try (var properties = new FrameworkProperties(config)) {
            assertThat(LocalFixtureEnvironment.isIsolatedLocal()).isFalse();
            GlobalPlanFixture fixture = new GlobalPlanFixture(new GlobalTestContext(), new PlanApi(YearMonth.now()));
            assertThatThrownBy(() -> fixture.clearOccupiedLocalPeriod(YearMonth.now()))
                    .isInstanceOf(IllegalStateException.class);
        }
    }

    @DataProvider
    public Object[][] monthOffsets() {
        return new Object[][]{{-13}, {0}, {13}};
    }

    @Test(dataProvider = "monthOffsets")
    public void clearsTheRequestedMonthOnTheWorker(int offset) {
        assertClearsRequestedMonth(WORKER, offset);
    }

    @Test(dataProvider = "monthOffsets")
    public void clearsTheRequestedMonthOnALocallyStartedErp(int offset) {
        assertClearsRequestedMonth(LOCAL_ERP, offset);
    }

    @Test
    public void acceptsDockerHostAliasForLocallyStartedErp() {
        Map<String, String> config = new HashMap<>(LOCAL_ERP);
        config.put("backend.url", "http://host.docker.internal:9000");
        try (var properties = new FrameworkProperties(config)) {
            assertThat(LocalFixtureEnvironment.allows("dev")).isTrue();
        }
    }

    @Test
    public void rejectsSharedProfileWithLocallyForwardedServices() {
        Map<String, String> config = new HashMap<>(LOCAL_ERP);
        config.put("env", "staging");
        try (var properties = new FrameworkProperties(config)) {
            assertThat(LocalFixtureEnvironment.isIsolatedLocal()).isFalse();
        }
    }

    @Test
    public void rejectsLocalApiWithPostgresFallbackToRemoteHost() {
        Map<String, String> config = new HashMap<>(LOCAL_ERP);
        config.put("db.url", "jdbc:postgresql://localhost:55432,shared.example.com:5432/erp_test");
        try (var properties = new FrameworkProperties(config)) {
            assertThat(LocalFixtureEnvironment.isIsolatedLocal()).isFalse();
        }
    }

    @Test
    public void acceptsPostgresFallbackBetweenLocalHosts() {
        Map<String, String> config = new HashMap<>(LOCAL_ERP);
        config.put("db.url", "jdbc:postgresql://localhost:55432,127.0.0.2:5432/erp_test");
        try (var properties = new FrameworkProperties(config)) {
            assertThat(LocalFixtureEnvironment.isIsolatedLocal()).isTrue();
        }
    }

    private static void assertClearsRequestedMonth(Map<String, String> config, int offset) {
        YearMonth selected = YearMonth.now().plusMonths(offset);
        PlanApi api = new PlanApi(selected);
        try (var properties = new FrameworkProperties(config)) {
            assertThat(LocalFixtureEnvironment.allows("dev")).isTrue();
            new GlobalPlanFixture(new GlobalTestContext(), api).clearOccupiedLocalPeriod(selected);
        }
        assertThat(api.deleted).isTrue();
        assertThat(api.reads).isEqualTo(2);
    }

    @Test
    public void rejectsPlansReturnedForAnotherMonth() {
        YearMonth selected = YearMonth.now();
        PlanApi api = new PlanApi(selected);
        api.returnedPeriod = selected.minusMonths(1);
        try (var properties = new FrameworkProperties(WORKER)) {
            var fixture = new GlobalPlanFixture(new GlobalTestContext(), api);
            assertThatThrownBy(() -> fixture.clearOccupiedLocalPeriod(selected)).isInstanceOf(AssertionError.class);
        }
        assertThat(api.deleted).isFalse();
    }

    private static final class PlanApi extends ApiExecutor {
        private final YearMonth period;
        private YearMonth returnedPeriod;
        private boolean deleted;
        private int reads;

        private PlanApi(YearMonth period) {
            super(null, null);
            this.period = period;
            this.returnedPeriod = period;
        }

        @Override
        public Response executeWithQueryParams(ApiEndpointDefinition endpoint, UserRole role,
                                               Map<String, ?> queryParams, Object... pathParams) {
            assertThat(endpoint).isEqualTo(ApiEndpointDefinition.GLOBAL_PLAN_GET_ALL);
            assertThat(role).isEqualTo(UserRole.ADMIN);
            assertThat(queryParams).isEqualTo(Map.of("year", period.getYear(), "month", period.getMonthValue()));
            reads++;
            String body = deleted ? "[]" : """
                    [{"id":42,"year":%d,"month":%d}]
                    """.formatted(returnedPeriod.getYear(), returnedPeriod.getMonthValue());
            return new ResponseBuilder().setStatusCode(200).setContentType("application/json").setBody(body).build();
        }

        @Override
        public Response execute(ApiEndpointDefinition endpoint, UserRole role, String pathParam) {
            assertThat(endpoint).isEqualTo(ApiEndpointDefinition.GLOBAL_PLAN_DELETE);
            assertThat(role).isEqualTo(UserRole.ADMIN);
            assertThat(pathParam).isEqualTo("42");
            deleted = true;
            return new ResponseBuilder().setStatusCode(204).build();
        }
    }
}
