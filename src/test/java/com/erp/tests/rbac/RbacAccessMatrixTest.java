package com.erp.tests.rbac;

import com.erp.annotations.TestCaseId;
import com.erp.data.RbacAccessMatrix;
import com.erp.data.RequestBodyFactory;
import com.erp.fixtures.InventoryFixture;
import com.erp.models.request.PlanRequest;
import com.erp.utils.config.ConfigProvider;
import java.time.YearMonth;
import com.erp.enums.UserRole;
import com.erp.fixtures.RbacFixture;
import com.erp.models.rbac.EndpointAccessRule;
import com.erp.test_context.ContextKey;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.*;
import io.restassured.http.Method;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.SkipException;
import org.testng.annotations.*;


import static com.erp.utils.helpers.AllureHelper.attachSchemaValidationInfo;
import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Authorization")
@Feature("RBAC - Role-Based Access Control")
public class RbacAccessMatrixTest extends BaseRbacTest {

    private int totalTests = 0;
    private int passedTests = 0;
    private int failedTests = 0;
    private int skippedTests = 0;


    @BeforeClass(alwaysRun = true, dependsOnMethods = "rbacClassSetup")
    @Step("Setup RBAC Access Matrix environment")
    public void setupRbacTests() {
        log.info("🚀 Preparing ERP environment for RBAC tests...");

        // 1. Використовуємо фікстуру для підготовки даних (всередині неї вже є кроки Allure)
        rbacFixture.prepareFullRbacContext();

        // 2. Логуємо статистику матриці
        String stats = RbacAccessMatrix.getMatrixStats();
        Allure.addAttachment("RBAC Matrix Statistics", stats);
        SchemaRegistry.logSchemaCoverage();

        log.info("✅ Environment ready. Context: {}", testContext.toSummary());
    }

    @DataProvider(name = "rbacAccessMatrix")
    public Object[][] accessMatrixData() {
        // Гарантуємо, що erpFixture ініціалізований, навіть якщо DataProvider випередив @BeforeClass
        if (rbacFixture == null) {
            log.info("erpFixture was null in DataProvider, initializing manually...");
            this.rbacFixture = new RbacFixture(testContext, apiExecutor);
        }

        // DataProvider часто випереджає @BeforeClass. Shared unit уже може бути з BaseTest,
        // але GLOBAL_PLAN (тіло PUT) з'являється лише після prepareFullRbacContext.
        if (testContext.get(ContextKey.GLOBAL_PLAN) == null
                || testContext.get(ContextKey.DYNAMIC_TECH_MAP) == null) {
            log.info("RBAC context incomplete in DataProvider, preparing full RBAC context...");
            rbacFixture.prepareFullRbacContext();
        }

        Object[][] data = RbacAccessMatrix.generateTestData(testContext);
        totalTests = data.length;
        return data;
    }

    @Test(dataProvider = "rbacAccessMatrix", priority = 1)
    @TestCaseId("TC-RBAC-MATRIX-001")
    @Story("REQ-RBAC-001: Role-Based Access Control Matrix")
    @Severity(SeverityLevel.BLOCKER)
    public void testRbacAccessMatrix(
            EndpointAccessRule rule,
            UserRole role,
            int expectedStatusCode,
            String accessType
    ) {
        // Встановлюємо 'Description' в алюр-репорті
        Allure.description(rule.getDescription());

        // === SKIP LOGIC ===
        if (!rule.canExecute()) {
            skippedTests++;
            throw new SkipException(rule.getSkipReason());
        }

        // === EXECUTION ===
        addAllureParameters(rule, role, expectedStatusCode, accessType);
        Object body = requestForActor(rule, role);
        attachRequestDetails(rule, role, body);
        Response response = executeWithPreconditions(rule, role, body);

        attachResponseDetails(response);

        // === ASSERTIONS ===
        try {
            assertThat(response.statusCode())
                    .as("Access %s: %s %s as %s",
                            accessType, rule.getHttpMethod(), rule.getFullPath(), role)
                    .isEqualTo(expectedStatusCode);

            performAdditionalValidations(rule, response, accessType, role);
            passedTests++;

        } catch (AssertionError e) {
            failedTests++;
            log.error("❌ RBAC Violation: expected {}, but got {}", expectedStatusCode, response.statusCode());
            throw e;
        }
    }

    // Рекомендується згодом винести їх у допоміжний клас ValidatorHelper

    @Step("Perform additional validations for {accessType} access")
    private void performAdditionalValidations(EndpointAccessRule rule, Response response, String accessType, UserRole role) {
        if ("ALLOWED".equals(accessType)) {
            validateAllowedAccess(rule, response, role);
        }
    }

    @Step("Validate ALLOWED access details")
    private void validateAllowedAccess(EndpointAccessRule rule, Response response, UserRole role) {
        boolean allowsEmptyBody = rule.getHttpMethod() == Method.DELETE
                || response.statusCode() == 204
                || "STORAGE_PUT_UNARCHIVE".equals(rule.getEndpointName())
                || "STORAGE_PUT_ADD_LOCATION_LINKS".equals(rule.getEndpointName())
                || "USER_POST_RESET_MFA".equals(rule.getEndpointName())
                || "INCIDENT_POST_CREATE".equals(rule.getEndpointName())
                || "INCIDENT_DELETE_BY_RELOCATION".equals(rule.getEndpointName());
        if (!allowsEmptyBody) {
            assertThat(response.body().asString()).isNotEmpty();
        }

        validateScope(rule, response, role);
        if (rule.hasSchema()) {
            attachSchemaValidationInfo(rule, response);
            SchemaRegistry.validateIfSuccess(response, rule);
        }
    }

    private void validateScope(EndpointAccessRule rule, Response response, UserRole role) {
        var endpoint = rule.getEndpointDefinition();
        if (rule.getContextKey() == ContextKey.OWNER_INCORRECT_STORAGE_ID) {
            switch (endpoint) {
                case PRODUCTION_GET_ALL_BY_STORE_ID, RELOCATION_GET_ALL_BY_STORE_ID ->
                        assertThat(response.jsonPath().getList("content")).as("Unknown location").isEmpty();
                case ASSEMBLY_READINESS_GET_BY_STORAGE ->
                        assertThat(response.jsonPath().getList("$")).as("Unknown location").isEmpty();
                default -> { }
            }
        }
        if (role != UserRole.PRIMARY_LOCATION_OWNER && role != UserRole.SECONDARY_LOCATION_OWNER) return;
        switch (endpoint) {
            case PLAN_GET_ALL_ADMIN -> {
                Long location = role == UserRole.PRIMARY_LOCATION_OWNER
                        ? ConfigProvider.getPrimaryTestLocationId() : ConfigProvider.getSecondaryTestLocationId();
                var ids = response.jsonPath().getList("storage.id", Long.class);
                if (role == UserRole.PRIMARY_LOCATION_OWNER) assertThat(ids).isNotEmpty();
                assertThat(ids).as("Plans must be limited to the actor's location").allMatch(location::equals);
            }
            case PLAN_POST_CREATE -> testContext.set(ContextKey.RBAC_OWNER_PLAN_ID, response.jsonPath().getLong("id"));
            case STORAGE_GET_CREW_UNITS, STORAGE_GET_CREW_NAMES ->
                    assertThat(response.jsonPath().getList("$")).as("No crews.read grant").isEmpty();
            case RELOCATION_GET_CREATION_OPTIONS ->
                    assertThat(response.jsonPath().getBoolean("hasCrews")).isFalse();
            default -> { }
        }
    }

    private Object requestForActor(EndpointAccessRule rule, UserRole role) {
        // A successful POST consumes the unique name, serial or month before the next actor.
        return switch (rule.getEndpointDefinition()) {
            case TECH_MAP_CREATE, PROJECT_PRODUCTION_POST_CREATE, PROJECT_PRODUCTION_TEMPLATE_POST_CREATE ->
                    RequestBodyFactory.generate(rule.getEndpointDefinition(), testContext);
            case PLAN_POST_CREATE -> {
                var plan = (PlanRequest) rule.getRequestBody();
                var month = YearMonth.of(plan.getYear(), plan.getMonth());
                if (role == UserRole.PRIMARY_LOCATION_OWNER) month = month.plusMonths(3);
                yield plan.toBuilder().year(month.getYear()).month(month.getMonthValue()).build();
            }
            default -> rule.getRequestBody();
        };
    }

    private Response executeWithPreconditions(EndpointAccessRule rule, UserRole role, Object body) {
        var endpoint = rule.getEndpointDefinition();
        if (endpoint != com.erp.api.endpoints.ApiEndpointDefinition.STORAGE_INVENTORY_STATUS_PUT
                && endpoint != com.erp.api.endpoints.ApiEndpointDefinition.STORAGE_INVENTORY_PUT) {
            return executeRequestAsRole(rule, role, body);
        }
        var inventory = new InventoryFixture(testContext, apiExecutor);
        long location = ConfigProvider.getPrimaryTestLocationId();
        inventory.ensureClosed(location);
        try {
            if (endpoint == com.erp.api.endpoints.ApiEndpointDefinition.STORAGE_INVENTORY_STATUS_PUT) {
                inventory.requestInventory(location, UserRole.ADMIN, "RBAC inventory approval");
            } else {
                inventory.openSession(location);
            }
            return executeRequestAsRole(rule, role, body);
        } finally {
            inventory.ensureClosed(location);
        }
    }

    @Step("Attach Details")
    private void attachRequestDetails(EndpointAccessRule rule, UserRole role, Object body) {
        String details = String.format("Endpoint: %s\nMethod: %s\nRole: %s\nBody: %s",
                rule.getFullPath(), rule.getHttpMethod(), role, body);
        Allure.addAttachment("Request Info", details);
    }

    @Step("Attach Response")
    private void attachResponseDetails(Response response) {
        Allure.addAttachment("Status Code", String.valueOf(response.statusCode()));
        if (!response.body().asString().isEmpty()) {
            Allure.addAttachment("Response Body", "application/json", response.body().asString(), "json");
        }
    }

    private void addAllureParameters(EndpointAccessRule rule, UserRole role, int expectedStatus, String accessType) {
        Allure.parameter("Role", role);
        Allure.parameter("Endpoint", rule.getEndpointName());
        Allure.parameter("Expected Status", expectedStatus);
        Allure.parameter("Access Type", accessType);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupRbacTests() {
        log.info("📊 Finished RBAC Matrix: Total {}, Passed {}, Failed {}, Skipped {}",
                totalTests, passedTests, failedTests, skippedTests);
    }
}