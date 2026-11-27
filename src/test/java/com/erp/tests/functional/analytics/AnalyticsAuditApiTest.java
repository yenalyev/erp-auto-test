package com.erp.tests.functional.analytics;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.StorageFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.annotations.AfterMethod;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Analytics")
@Feature("Analytics and audit smokes")
public class AnalyticsAuditApiTest extends BaseFunctionalTest {

    private long storageId;
    private StorageFixture timelineStorageFixture;
    private Long timelineStorageId;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void setupAnalyticsTests() {
        storageId = ConfigProvider.getPrimaryTestLocationId();
    }

    @Test(priority = 10)
    @TestCaseId("TC-ANL-001")
    @Story("Production analytics")
    @Severity(SeverityLevel.NORMAL)
    @Description("The production timeline returns an empty list for a new location and denies anonymous access.")
    public void productionAnalyticSummary() {
        timelineStorageFixture = new StorageFixture(testContext, apiExecutor);
        timelineStorageId = timelineStorageFixture.createRootStorage("anl-timeline").getId();
        LocalDate today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
        Map<String, Object> filters = Map.of("parentStorageId", timelineStorageId,
                "fromDate", today.minusDays(30).toString(),
                "toDate", today.toString());

        Response ok = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.PRODUCTION_ASSEMBLY_TIMELINE_GET, UserRole.ADMIN, filters);
        assertThat(ok.statusCode()).isEqualTo(200);
        assertThat(ok.jsonPath().getList("$")).isEmpty();
        Response anon = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.PRODUCTION_ASSEMBLY_TIMELINE_GET, UserRole.ANONYMOUS, filters);
        assertThat(anon.statusCode()).isIn(401, 403);
    }

    @AfterMethod(alwaysRun = true)
    public void archiveTimelineStorage() {
        if (timelineStorageId == null) {
            return;
        }
        assertThat(timelineStorageFixture.archiveStorage(UserRole.ADMIN, timelineStorageId)).isTrue();
        assertThat(timelineStorageFixture.getById(UserRole.ADMIN, timelineStorageId).getActive()).isFalse();
        timelineStorageId = null;
    }

    @Test(priority = 30)
    @TestCaseId("TC-ANL-003")
    @Story("Daily report")
    @Severity(SeverityLevel.NORMAL)
    public void productionDailyReport() {
        Response ok = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.PRODUCTION_DAILY_REPORT_GET,
                UserRole.ADMIN,
                Map.of("parentStorageId", storageId));
        assertThat(ok.statusCode())
                .as("daily report status body=%s", ok.asString())
                .isIn(200, 400);
    }

    @Test(priority = 40)
    @TestCaseId("TC-ANL-004")
    @Story("Audit log")
    @Severity(SeverityLevel.NORMAL)
    public void auditLogPage() {
        Response ok = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.AUDIT_LOG_GET_PAGE,
                UserRole.ADMIN,
                Map.of("page", 0, "size", 10));
        assertThat(ok.statusCode()).isIn(200, 403);
        Response anon = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.AUDIT_LOG_GET_PAGE,
                UserRole.ANONYMOUS,
                Map.of("page", 0, "size", 10));
        assertThat(anon.statusCode()).isIn(401, 403);
    }

    @Test(priority = 50)
    @TestCaseId("TC-ANL-005")
    @Story("Analytics sessions")
    @Severity(SeverityLevel.NORMAL)
    public void analyticsSessions() {
        Response ok = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.ANALYTICS_SESSIONS_GET,
                UserRole.ADMIN,
                Map.of("page", 0, "size", 10));
        assertThat(ok.statusCode()).isIn(200, 403);
    }

    @Test(priority = 60)
    @TestCaseId("TC-ANL-006")
    @Story("Export remainder")
    @Severity(SeverityLevel.NORMAL)
    public void exportRemainder() {
        Response ok = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.EXPORT_REMAINDER_GET,
                UserRole.ADMIN,
                Map.of("storageId", storageId));
        assertThat(ok.statusCode()).isIn(200, 400, 403);
    }
}
