package com.erp.tests.rbac;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.RbacFixture;
import com.erp.models.rbac.EndpointAccessRule;
import com.erp.test_context.ContextKey;
import com.erp.tests.BaseTest;
import com.erp.utils.auth.SessionUnauthorizedRetry;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;

import java.util.Map;
import java.util.Set;

@Slf4j
public class BaseRbacTest extends BaseTest {

    private static final Set<String> MULTIPART_JSON_ENDPOINTS = Set.of(
            ApiEndpointDefinition.INCIDENT_POST_CREATE.name(),
            ApiEndpointDefinition.RELOCATION_POST_RECEIVE.name(),
            ApiEndpointDefinition.RELOCATION_PUT_UPDATE_RECEIVE.name(),
            ApiEndpointDefinition.PROJECT_PRODUCTION_POST_CREATE.name(),
            ApiEndpointDefinition.DEFECT_POST_CREATE.name(),
            ApiEndpointDefinition.DEFECT_PUT_UPDATE.name()
    );

    private static final ObjectMapper MULTIPART_MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    protected RbacFixture rbacFixture;


    @BeforeClass(alwaysRun = true)
    public void rbacClassSetup() {
        this.rbacFixture = new RbacFixture(testContext, apiExecutor);
    }

    /**
     * Use the executor's session for the generated actor bound to the role.
     */
    @Step("Get session for role: {role}")
    protected Map<String, String> getSessionForRole(UserRole role) {
        return apiExecutor.sessionCookies(role);
    }

    /**
     * Виконує HTTP запит з певною роллю, автоматично підставляючи ID з контексту
     */
    @Step("Execute API request as role: {role} for {rule.endpointName}")
    public Response executeRequestAsRole(EndpointAccessRule rule, UserRole role, Object requestBody) {
        // 1. Отримуємо метадані ендпоїнта
        ApiEndpointDefinition definition = rule.getEndpointDefinition();

        // 2. Визначаємо фінальний шлях (з підставленим ID)
        String finalPath;

        if (definition.hasPathVariables()) {
            // Перевіряємо, чи вказано ключ у YAML
            if (rule.getContextKey() == null) {
                throw new IllegalStateException(String.format(
                        "❌ Помилка конфігурації: Ендпоїнт %s вимагає {id}, але в YAML не вказано contextKey",
                        rule.getEndpointName()));
            }

            // Дістаємо ID з контексту
            Object id = testContext.get(rule.getContextKey());
            if (id instanceof com.erp.models.response.StorageResponse storage) {
                id = storage.getId();
            }

            if (id == null) {
                log.error("❌ Дані відсутні: Ключ {} порожній у контексті", rule.getContextKey());
                throw new RuntimeException("Test Setup Failed: ID not found via key " + rule.getContextKey());
            }

            if (definition == ApiEndpointDefinition.PLAN_DELETE && role == UserRole.PRIMARY_LOCATION_OWNER) {
                // The admin deletes the shared fixture first. Use the owner's independently created plan.
                id = java.util.Objects.requireNonNull(testContext.get(ContextKey.RBAC_OWNER_PLAN_ID), "Owner plan");
            }
            if (definition == ApiEndpointDefinition.RELOCATION_DELETE && role != UserRole.ADMIN) {
                // The allowed DELETE may have consumed the original record. Give each actor a live one.
                Long resource = testContext.get(ContextKey.RELOCATION_RESOURCE_ID);
                id = new com.erp.fixtures.RelocationFixture(testContext, apiExecutor)
                        .createExternalReceive(UserRole.PRIMARY_LOCATION_OWNER,
                                ConfigProvider.getPrimaryTestLocationId(), resource, 5.0,
                                com.erp.data.factories.relocation.RelocationDataFactory.uniqueBatchNumber()).getId();
            }
            if (definition.getPathVariablesCount() > 1) {
                Object storageId = testContext.get(ContextKey.PRIMARY_TEST_LOCATION_ID);
                if (storageId == null) {
                    storageId = com.erp.utils.config.ConfigProvider.getPrimaryTestLocationId();
                }
                if (definition == ApiEndpointDefinition.RELOCATION_PUT_RESOLVE) {
                    // The request is scoped to the recipient. Resolve consumes a CREATED record,
                    // so each role needs a separate transfer.
                    Long sender = ConfigProvider.getPrimaryTestLocationId();
                    Long recipient = ConfigProvider.getSecondaryTestLocationId();
                    Long resource = testContext.get(ContextKey.RELOCATION_RESOURCE_ID);
                    var fixture = new com.erp.fixtures.RelocationFixture(testContext, apiExecutor);
                    id = fixture.createSend(UserRole.PRIMARY_LOCATION_OWNER, sender, recipient, resource, 1.0).getId();
                    storageId = role == UserRole.PRIMARY_LOCATION_OWNER ? sender : recipient;
                }
                finalPath = definition.getPath(id, storageId);
            } else {
                finalPath = definition.getPath(id);
            }
        } else {
            finalPath = definition.getPathTemplate();
        }

        // These list endpoints accept filters in the query, not in the path template.
        if (definition == ApiEndpointDefinition.RELOCATION_GET_PAGE
                || definition == ApiEndpointDefinition.RELOCATION_GET_ALL_BY_STORE_ID
                || definition == ApiEndpointDefinition.RELOCATION_GET_EXPORT) {
            Long storageId = testContext.get(rule.getContextKey());
            finalPath += "?senderIds=" + java.util.Objects.requireNonNull(storageId, "RBAC sender");
        }

        log.info("📡 [RBAC] {} {} | Role: {} | Key: {}",
                definition.getHttpMethod(), finalPath, role, rule.getContextKey());

        Response response = executeRbacRequest(definition, finalPath, role, requestBody);
        if (SessionUnauthorizedRetry.shouldRelogin(role, response.statusCode())) {
            log.warn("⚠️ RBAC {} returned 401 — re-login and retry once", role);
            apiExecutor.evictSessionForRole(role);
            response = executeRbacRequest(definition, finalPath, role, requestBody);
        }

        log.info("📥 Response: {} ({} ms)", response.getStatusCode(), response.getTime());
        return response;
    }

    private Response executeRbacRequest(ApiEndpointDefinition definition,
                                        String finalPath,
                                        UserRole role,
                                        Object requestBody) {
        if (MULTIPART_JSON_ENDPOINTS.contains(definition.name()) && requestBody != null) {
            return executeMultipartJsonRequest(definition, finalPath, role, requestBody);
        }
        RequestSpecification requestSpec = RestAssured.given()
                .baseUri(ConfigProvider.getBackendUrl())
                .cookies(getSessionForRole(role))
                .contentType(ContentType.JSON);
        switch (definition) {
            case TECH_MAP_GET_ALL, NON_SERIES_PRODUCTION_GET_ALL, NON_SERIES_PRODUCTION_GET_TOTAL ->
                    requestSpec.queryParam("storageIds", ConfigProvider.getPrimaryTestLocationId());
            case RESOURCE_VIEWER_EXPORT -> requestSpec
                    .queryParam("receiverIds", (Long) testContext.get(ContextKey.RELOCATION_UNIT_STORAGE_ID))
                    .queryParam("resourceIds", (Long) testContext.get(ContextKey.RELOCATION_RESOURCE_ID));
            case STORAGE_PUT_ADD_LOCATION_LINKS, STORAGE_REGION_PUT_ADD_LOCATIONS ->
                    requestSpec.queryParam("locations", (Long) testContext.get(ContextKey.RELOCATION_UNIT_STORAGE_ID));
            case STORAGE_REGION_PUT_ADD_RESOURCES, STORAGE_REGION_DELETE_RESOURCES ->
                    requestSpec.queryParam("resources", (Long) testContext.get(ContextKey.SHARED_RESOURCE_ID));
            default -> { }
        }
        if (definition == ApiEndpointDefinition.CREW_GET_RESOURCE_STOCKS) {
            Long parentId = testContext.get(ContextKey.CREW_PARENT_UNIT_ID);
            requestSpec.queryParam("parentId", java.util.Objects.requireNonNull(parentId, "Crew parent unit"));
        }
        if (requestBody != null) {
            requestSpec.body(requestBody);
        }
        return requestSpec.request(definition.getHttpMethod(), finalPath);
    }

    private Response executeMultipartJsonRequest(ApiEndpointDefinition definition,
                                                 String finalPath,
                                                 UserRole role,
                                                 Object requestBody) {
        try {
            String json = MULTIPART_MAPPER.writeValueAsString(requestBody);
            return RestAssured.given()
                    .baseUri(ConfigProvider.getBackendUrl())
                    .accept(ContentType.JSON)
                    .cookies(getSessionForRole(role))
                    .multiPart(new io.restassured.builder.MultiPartSpecBuilder(json)
                            .controlName("request")
                            .mimeType("application/json")
                            .charset("UTF-8")
                            .build())
                    .when()
                    .request(definition.getHttpMethod(), finalPath)
                    .then()
                    .extract()
                    .response();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to serialize RBAC multipart JSON part", e);
        }
    }

}
