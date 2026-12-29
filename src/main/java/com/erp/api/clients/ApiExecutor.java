package com.erp.api.clients;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.models.request.DefectRequest;
import com.erp.models.request.EquipmentCreateRequest;
import com.erp.models.request.EquipmentRelocationReceiveEditRequest;
import com.erp.models.request.ProjectProductionRequest;
import com.erp.models.request.RelocationIncidentRequest;
import com.erp.models.request.RelocationInputEditRequest;
import com.erp.models.request.RelocationInputRequest;
import com.erp.models.request.RelocationUpdateRequest;
import com.erp.utils.auth.AuthService;
import com.erp.utils.auth.SessionUnauthorizedRetry;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

@Slf4j
@RequiredArgsConstructor
public class ApiExecutor {

    // Кеш сесій (Thread-safe)
    private final Map<UserRole, Map<String, String>> roleSessionCache = new ConcurrentHashMap<>();
    /** {@link #setSessionForRole} bindings — 401 retry must re-login the same Keycloak user. */
    private final Map<UserRole, RoleCredentials> roleCredentials = new ConcurrentHashMap<>();

    private final SessionClient apiClient;
    private final AuthService authService;

    public com.erp.fixtures.TestArtifactRegistry getArtifactRegistry() {
        return apiClient.getArtifactRegistry();
    }

    private record RoleCredentials(String username, String password) {
    }

    /**
     * ✅ Головний публічний метод виконання запиту
     */
    @Step("API Request: {endpoint} as {role}")
    public Response execute(
            ApiEndpointDefinition endpoint,
            UserRole role,
            Object requestBody,
            Object... pathParams
    ) {
        String path = (pathParams != null && pathParams.length > 0)
                ? endpoint.getPath(pathParams)
                : endpoint.getPath();

        log.debug("Executing {} {} (Role: {})", endpoint.getHttpMethod(), path, role);

        Response response = executeWithSessionRetry(role, cookies -> apiClient.executeWithCookies(
                endpoint.getHttpMethod(),
                path,
                requestBody,
                cookies
        ));
        getArtifactRegistry().observeCreation(endpoint, response);
        getArtifactRegistry().observeMutation(endpoint, response, pathParams);
        return response;
    }

    // --- Зручні перевантаження (Overloads) ---

    public Response execute(ApiEndpointDefinition endpoint, UserRole role) {
        return execute(endpoint, role, null, new Object[0]);
    }

    public Response execute(ApiEndpointDefinition endpoint, UserRole role, Object body) {
        return execute(endpoint, role, body, new Object[0]);
    }

    public Response execute(ApiEndpointDefinition endpoint, UserRole role, Object body, Object pathParam) {
        return execute(endpoint, role, body, new Object[]{pathParam});
    }

    public Response execute(ApiEndpointDefinition endpoint, UserRole role, Object body, Object firstParam, Object secondParam) {
        return execute(endpoint, role, body, new Object[]{firstParam, secondParam});
    }

    public Response execute(ApiEndpointDefinition endpoint, UserRole role, String pathParam) {
        return execute(endpoint, role, null, new Object[]{pathParam});
    }

    @Step("API Request: {endpoint} as {role} with query params")
    public Response executeWithQueryParams(
            ApiEndpointDefinition endpoint,
            UserRole role,
            Map<String, ?> queryParams,
            Object... pathParams
    ) {
        String path = (pathParams != null && pathParams.length > 0)
                ? endpoint.getPath(pathParams)
                : endpoint.getPath();

        log.debug("Executing {} {} with query {} (Role: {})",
                endpoint.getHttpMethod(), path, queryParams, role);

        Response response = executeWithSessionRetry(role, cookies -> apiClient.executeWithCookies(
                endpoint.getHttpMethod(),
                path,
                null,
                cookies,
                queryParams != null ? queryParams : Map.of()
        ));
        getArtifactRegistry().observeCreation(endpoint, response);
        getArtifactRegistry().observeMutation(endpoint, response, pathParams);
        return response;
    }

    /**
     * Логіка отримання/кешування сесії
     */
    protected Map<String, String> getSessionForRole(UserRole role) {
        if (role == UserRole.ANONYMOUS) {
            return new HashMap<>();
        }

        return roleSessionCache.computeIfAbsent(role, r -> {
            RoleCredentials creds = credentialsFor(r);
            log.info("🔐 Authenticating and caching session for: {} ({})", r, creds.username());
            return authService.getSessionForUser(creds.username(), creds.password());
        });
    }

    /** Reuse the same actor session for API requests and browser tests. */
    public Map<String, String> sessionCookies(UserRole role) {
        return Map.copyOf(getSessionForRole(role));
    }

    public String usernameForRole(UserRole role) {
        RoleCredentials bound = roleCredentials.get(role);
        return bound == null ? role.getUsername() : bound.username();
    }

    /**
     * Point a {@link UserRole} at another Keycloak user for this executor instance
     * (ephemeral restricted owner). Does not change the real role credentials.
     */
    public void setSessionForRole(UserRole role, String username, String password) {
        Map<String, String> cookies = authService.getSessionForUser(username, password);
        log.info("🔐 Binding role {} to Keycloak user {}", role, username);
        roleCredentials.put(role, new RoleCredentials(username, password));
        roleSessionCache.put(role, cookies);
    }

    /** Removes an explicit binding so subsequent calls use the run's default actor for the role. */
    public void restoreDefaultSessionForRole(UserRole role) {
        RoleCredentials overridden = roleCredentials.remove(role);
        roleSessionCache.remove(role);
        if (overridden != null) {
            authService.invalidateSession(overridden.username(), overridden.password());
            log.info("🔐 Restored the default actor for role {}", role);
        }
    }

    public void evictSessionForRole(UserRole role) {
        RoleCredentials creds = credentialsFor(role);
        roleSessionCache.remove(role);
        authService.invalidateSession(creds.username(), creds.password());
    }

    /**
     * Drop role cookies and AuthService session cache so the next call re-logins.
     * Role bindings from {@link #setSessionForRole} are kept.
     */
    public void clearSessionCache() {
        roleSessionCache.clear();
        authService.clearSessionCache();
        log.debug("🧹 Session cache cleared");
    }

    private Response executeWithSessionRetry(UserRole role, Function<Map<String, String>, Response> call) {
        Response response = call.apply(getSessionForRole(role));
        if (!SessionUnauthorizedRetry.shouldRelogin(role, response.statusCode())) {
            return response;
        }
        log.warn("⚠️ {} returned 401 — re-login and retry once", role);
        evictSessionForRole(role);
        return call.apply(getSessionForRole(role));
    }

    private RoleCredentials credentialsFor(UserRole role) {
        RoleCredentials bound = roleCredentials.get(role);
        return bound != null ? bound : new RoleCredentials(role.getUsername(), role.getPassword());
    }

    @Step("API: propose resource change as {role}")
    public Response executeResourceChangeCreate(Map<String, Object> request, UserRole role) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartPost(
                ApiEndpointDefinition.RESOURCE_CHANGE_CREATE.getPath(), cookies, "request", request));
    }

    @Step("API Request: POST /relocations/receive as {role}")
    public Response executeRelocationReceive(RelocationInputRequest request, UserRole role) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartPost(
                ApiEndpointDefinition.RELOCATION_POST_RECEIVE.getPath(),
                cookies,
                "request",
                request
        ));
    }

    @Step("API: save receipt {id} with ordered documents as {role}")
    public Response executeReceiptDocuments(Long id, Long storageId, Object request, UserRole role,
            java.util.List<SessionClient.UploadFile> files, boolean legacy) {
        var endpoint = id == null ? ApiEndpointDefinition.RELOCATION_POST_RECEIVE
                : ApiEndpointDefinition.RELOCATION_PUT_UPDATE_RECEIVE;
        String path = id == null ? endpoint.getPath() : endpoint.getPath(id, storageId);
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartFiles(
                endpoint.getHttpMethod(), path, cookies, request, legacy ? "file" : "files", files));
    }

    @Step("API Request: PUT /relocations/{id}/receive as {role}")
    public Response executeRelocationUpdateReceive(Long relocationId,
                                                   Long storageId,
                                                   RelocationInputEditRequest request,
                                                   UserRole role) {
        String path = ApiEndpointDefinition.RELOCATION_PUT_UPDATE_RECEIVE.getPath(
                relocationId, storageId);
        return executeWithSessionRetry(role,
                cookies -> apiClient.executeMultipartPut(path, cookies, "request", request));
    }

    @Step("API Request: PUT /relocations/{id}/resolve as {role}")
    public Response executeRelocationResolve(Long relocationId,
                                             Long storageId,
                                             RelocationUpdateRequest request,
                                             UserRole role) {
        return execute(
                ApiEndpointDefinition.RELOCATION_PUT_RESOLVE,
                role,
                request,
                relocationId,
                storageId);
    }

    @Step("API Request: DELETE /relocations/{id} as {role}")
    public Response executeRelocationDelete(Long relocationId, Long storageId, UserRole role) {
        return execute(
                ApiEndpointDefinition.RELOCATION_DELETE,
                role,
                null,
                relocationId,
                storageId);
    }

    @Step("API Request: PUT /relocations/equipment/{id}/receive as {role}")
    public Response attachEquipmentReceiptFile(Long id, Long storageId, EquipmentRelocationReceiveEditRequest request,
                                               UserRole role, SessionClient.UploadFile file) {
        var endpoint = ApiEndpointDefinition.EQUIPMENT_RELOCATION_PUT_UPDATE_RECEIVE;
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartFiles(
                endpoint.getHttpMethod(), endpoint.getPath(id, storageId), cookies, request, "files", java.util.List.of(file)));
    }

    @Step("API Request: PUT /relocations/equipment/{relocationId}/receive as {role}")
    public Response executeEquipmentRelocationUpdateReceive(Long relocationId,
                                                            Long storageId,
                                                            EquipmentRelocationReceiveEditRequest request,
                                                            UserRole role) {
        String path = ApiEndpointDefinition.EQUIPMENT_RELOCATION_PUT_UPDATE_RECEIVE.getPath(
                relocationId, storageId);
        return executeWithSessionRetry(role,
                cookies -> apiClient.executeMultipartPut(path, cookies, "request", request));
    }

    @Step("API Request: POST /equipment as {role}")
    public Response executeEquipmentCreate(EquipmentCreateRequest request, UserRole role) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartPost(
                ApiEndpointDefinition.EQUIPMENT_POST_CREATE.getPath(),
                cookies,
                "request",
                request));
    }

    @Step("API: edit equipment {id} as {role} with the real multipart request")
    public Response executeEquipmentUpdate(Long id, Map<String,Object> request, UserRole role) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartPut(
                ApiEndpointDefinition.EQUIPMENT_UPDATE.getPath(id), cookies, "request", request));
    }

    @Step("API Request: POST /equipment/receipts as {role}")
    public Response executeEquipmentReceipt(EquipmentCreateRequest request, UserRole role) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartPost(
                ApiEndpointDefinition.EQUIPMENT_POST_RECEIPTS.getPath(), cookies, "request", request));
    }

    @Step("API: receive equipment and kits with invoice as {role}")
    public Response executeEquipmentReceipt(Map<String,Object> request, UserRole role) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartPost(
                ApiEndpointDefinition.EQUIPMENT_POST_RECEIPTS.getPath(), cookies, "request", request));
    }

    /**
     * {@code POST /api/v1/defects} — multipart with JSON part {@code request}
     * (backend also accepts an optional {@code attachment} part, not used by erp-auto-test).
     */
    @Step("API Request: POST /defects as {role}")
    public Response executeDefectCreate(DefectRequest request, UserRole role) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartPost(
                ApiEndpointDefinition.DEFECT_POST_CREATE.getPath(),
                cookies,
                "request",
                request));
    }

    @Step("API Request: PUT /defects/{defectId} as {role}")
    public Response executeDefectUpdate(Long defectId, DefectRequest request, UserRole role) {
        String path = ApiEndpointDefinition.DEFECT_PUT_UPDATE.getPath(defectId);
        return executeWithSessionRetry(role,
                cookies -> apiClient.executeMultipartPut(path, cookies, "request", request));
    }

    @Step("API: save defect {defectId} with ordered attachments as {role}")
    public Response executeDefectAttachments(Long defectId, DefectRequest request, UserRole role,
            java.util.List<SessionClient.UploadFile> files) {
        var endpoint = defectId == null ? ApiEndpointDefinition.DEFECT_POST_CREATE
                : ApiEndpointDefinition.DEFECT_PUT_UPDATE;
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartFiles(
                endpoint.getHttpMethod(), defectId == null ? endpoint.getPath() : endpoint.getPath(defectId),
                cookies, request, "attachment", files));
    }

    @Step("API Request: POST /incidents/relocations as {role}")
    public Response executeIncidentCreate(RelocationIncidentRequest request, UserRole role) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartPost(
                ApiEndpointDefinition.INCIDENT_POST_CREATE.getPath(),
                cookies,
                "request",
                request));
    }

    @Step("API: parse invoice {filename} for recipient {recipientId} as {role}")
    public Response executeInvoiceParse(long recipientId, UserRole role, byte[] content, String filename) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartFilePost(
                ApiEndpointDefinition.RELOCATION_INVOICE_PARSE.getPath(recipientId), cookies,
                "file", content, filename, "application/octet-stream"));
    }

    @Step("API: create supplier invoice as {role}")
    public Response executeSupplierInvoiceCreate(UserRole role, Object request, byte[] file) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartJsonFilePost(
                ApiEndpointDefinition.SUPPLIER_INVOICE_CREATE.getPath(), cookies,
                request, "files", file, "invoice.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
    }

    @Step("API: отримати майно з Excel накладною як {role}")
    public Response executeEquipmentReceipt(Map<String, Object> request, UserRole role, byte[] invoice) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartJsonFilePost(
                ApiEndpointDefinition.EQUIPMENT_POST_RECEIPTS.getPath(), cookies,
                request, "files", invoice, "invoice.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
    }

    @Step("API: upload tech map attachment as {role}")
    public Response executeTechMapAttachmentUpload(UserRole role, Object request,
                                                   byte[] content, String filename, String mimeType) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartJsonFilePost(
                ApiEndpointDefinition.TECH_MAP_ATTACHMENT_CREATE.getPath(), cookies,
                request, content, filename, mimeType));
    }

    @Step("API: create commercial document as {role}")
    public Response executeCommercialDocumentCreate(UserRole role, Object request, byte[] file) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartJsonFilePost(
                ApiEndpointDefinition.COMMERCIAL_DOCUMENT_CREATE.getPath(), cookies,
                request, "files", file, "commercial-document.pdf", "application/pdf"));
    }

    @Step("API: create expense write-off as {role}")
    public Response executeExpenseWriteOffCreate(UserRole role, Object request,
                                                  byte[] file, String filename, String mimeType) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartJsonFilePost(
                ApiEndpointDefinition.EXPENSE_WRITE_OFF_CREATE.getPath(), cookies,
                request, "files", file, filename, mimeType));
    }

    @Step("API Request: POST /resources/{resourceId}/image as {role}")
    public Response executeResourceImageUpload(Long resourceId, byte[] imageBytes, UserRole role) {
        String path = ApiEndpointDefinition.RESOURCE_UPLOAD_IMAGE.getPath(resourceId);
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartFilePost(
                path, cookies, "file", imageBytes, "photo.png", "image/png"));
    }

    /**
     * {@code POST /api/v1/project-production} — multipart with JSON part {@code request}
     * (backend also accepts optional {@code files} parts, not used by erp-auto-test).
     */
    @Step("API Request: POST /project-production as {role}")
    public Response executeProjectProductionCreate(ProjectProductionRequest request, UserRole role) {
        return executeWithSessionRetry(role, cookies -> apiClient.executeMultipartPost(
                ApiEndpointDefinition.PROJECT_PRODUCTION_POST_CREATE.getPath(),
                cookies,
                "request",
                request));
    }
}
