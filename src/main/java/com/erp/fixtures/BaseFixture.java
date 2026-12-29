package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.RequestDiagnostics;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.RequestBodyFactory;
import com.erp.data.factories.measurement_unit.MeasurementUnitRequestDataFactory;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.request.MeasurementUnitRequest;
import com.erp.models.request.PlanRequest;
import com.erp.models.request.TechnologicalMapRequest;
import com.erp.models.response.*;
import com.erp.utils.helpers.ApiResponseHelper;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.index.qual.NonNegative;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

@Slf4j
@RequiredArgsConstructor
public abstract class BaseFixture {
    protected final TestContext testContext;
    protected final ApiExecutor apiExecutor;

    // --- Atomic Steps (Building Blocks) ---

    @Step("Ensure realistic Measurement Units exist")
    public void fetchSharedUnit(@NonNegative int length) {
        ApiEndpointDefinition getEndpoint = ApiEndpointDefinition.MEASUREMENT_UNIT_GET_ALL;

        // 1. Отримуємо те, що вже є
        Response response = apiExecutor.execute(getEndpoint, UserRole.ADMIN);
        List<MeasurementUnitResponse> existing = ApiResponseHelper.parseList(
                response, MeasurementUnitResponse.class, "GET measurement units");
        if (existing == null) existing = new ArrayList<>();

        // 2. Запитуємо у фабрики список того, чого не вистачає до 5 одиниць
        List<MeasurementUnitRequest> toCreate = MeasurementUnitRequestDataFactory.getMissingUnits(existing, length);

        if (!toCreate.isEmpty()) {
            log.info("📊 Database needs {} more units. Starting creation...", toCreate.size());

            for (MeasurementUnitRequest request : toCreate) {
                Response createRes = apiExecutor.execute(ApiEndpointDefinition.MEASUREMENT_UNIT_POST_CREATE, UserRole.ADMIN, request);
                validateSuccess(createRes, "Create MU: " + request.getName());
            }

            // 3. Оновлюємо фінальний список після створення
            response = apiExecutor.execute(getEndpoint, UserRole.ADMIN);
            existing = ApiResponseHelper.parseList(
                    response, MeasurementUnitResponse.class, "GET measurement units after create");
        }

        // 4. Зберігаємо в контекст
        List<MeasurementUnitResponse> validUnits = existing.stream()
                .filter(Objects::nonNull)
                .filter(u -> u.getId() != null)
                .toList();
        if (validUnits.isEmpty()) {
            throw new IllegalStateException(
                    "No measurement units available after setup (GET status="
                            + response.statusCode() + ")");
        }
        testContext.set(ContextKey.SHARED_UNIT_ID, validUnits.getFirst().getId());
        testContext.set(ContextKey.SHARED_MEASUREMENT_UNIT_LIST, new ArrayList<>(validUnits));

        log.info("✅ Measurement units ready. Total: {}", validUnits.size());
    }

    /**
     * Resolves a measurement unit id by {@code shortName} (case-insensitive).
     * Tries each candidate in order; fails fast when none match.
     */
    @Step("Resolve measurement unit by shortName candidates: {candidates}")
    public Long resolveMeasurementUnitId(String... candidates) {
        if (candidates == null || candidates.length == 0) {
            throw new IllegalArgumentException("At least one shortName candidate is required");
        }
        Long found = findMeasurementUnitId(candidates);
        if (found != null) {
            return found;
        }
        fetchSharedUnit(10);
        found = findMeasurementUnitId(candidates);
        if (found != null) {
            return found;
        }
        throw new IllegalStateException(
                "Measurement unit not found for shortName candidates: " + String.join(", ", candidates));
    }

    private Long findMeasurementUnitId(String... candidates) {
        List<MeasurementUnitResponse> units = testContext.get(ContextKey.SHARED_MEASUREMENT_UNIT_LIST);
        if (units == null || units.isEmpty()) {
            return null;
        }
        for (String candidate : candidates) {
            if (candidate == null || candidate.isBlank()) {
                continue;
            }
            for (MeasurementUnitResponse unit : units) {
                if (unit != null && unit.getId() != null
                        && candidate.equalsIgnoreCase(unit.getShortName())) {
                    return unit.getId();
                }
            }
        }
        return null;
    }

    @Step("Fetch Shared Resource Category")
    public void fetchSharedResourceCategory() {
        Response response = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_GET_ALL, UserRole.ADMIN);
        List<ResourceCategoryResponse> categories = response.jsonPath().getList("", ResourceCategoryResponse.class);

        if (categories == null || categories.isEmpty()) {
            throw new IllegalStateException("No resource categories found in the system. " +
                    "Cannot create a resource without a categoryId.");
        }

        testContext.set(ContextKey.SHARED_RESOURCE_CATEGORY_ID, categories.get(0).getId());
        log.info("✅ Resource category ready. Using categoryId: {}", categories.get(0).getId());
    }

    @Step("Create Shared Resource")
    public void setupSharedResource() {
        ApiEndpointDefinition endpoint = ApiEndpointDefinition.RESOURCE_CREATE;

        // Генеруємо тіло запиту. RequestBodyFactory візьме SHARED_UNIT_ID з контексту
        Object body = RequestBodyFactory.generate(endpoint, testContext);

        Response response = apiExecutor.execute(endpoint, UserRole.ADMIN, body);
        validateSuccess(response,  "Create Resource");

        ResourceResponse resource = response.as((Class<ResourceResponse>) endpoint.getResponseClass());

        // Зберігаємо і ID, і повний об'єкт (для апдейтів у фабриці)
        testContext.set(ContextKey.SHARED_RESOURCE, resource);
        testContext.set(ContextKey.SHARED_RESOURCE_ID, resource.getId());
    }

    @Step("Ensure there are at least {length} shared resources")
    public void setupSharedResourceList(@NonNegative int length) {
        ApiEndpointDefinition getEndpoint = ApiEndpointDefinition.RESOURCE_GET_ALL;
        Response response = apiExecutor.execute(getEndpoint, UserRole.ADMIN);

        // Гарантуємо, що список можна змінювати (ArrayList)
        List<ResourceResponse> allResources = new ArrayList<>(
                DatabaseIntegrityValidator.extractList(response, ResourceResponse.class)
        );

        if (allResources.size() < length) {
            int currentSize = allResources.size();
            int needed = length - currentSize;
            log.info("Current resources: {}. Creating {} more to reach {}", currentSize, needed, length);

            for (int i = 0; i < needed; i++) {
                ApiEndpointDefinition createEndpoint = ApiEndpointDefinition.RESOURCE_CREATE;
                Object body = RequestBodyFactory.generate(createEndpoint, testContext);

                Response createResponse = apiExecutor.execute(createEndpoint, UserRole.ADMIN, body);
                validateSuccess(createResponse, "Create Resource during setup");

                ResourceResponse createdResource = createResponse.as(ResourceResponse.class);
                allResources.add(createdResource);
            }
        }

        testContext.set(ContextKey.SHARED_RESOURCE_ID, allResources.getFirst().getId());
        testContext.set(ContextKey.SHARED_RESOURCE, allResources.getFirst());
        testContext.set(ContextKey.SHARED_AVAILABLE_RESOURCES, allResources);
    }

    @Step("Ensure there are at least {length} productions resources")
    public void setupDynamicProductionList(@NonNegative int length,
                                           @NonNull UserRole userRole) {
        ApiEndpointDefinition getEndpoint =
                ApiEndpointDefinition.PRODUCTION_GET_ALL_BY_STORE_ID;
        Response response = apiExecutor.execute(getEndpoint, userRole, userRole.getStoreId());

        // Гарантуємо, що список можна змінювати (ArrayList)
        List<ManufacturingItemResponse> allProductions = new ArrayList<>(
                DatabaseIntegrityValidator.extractList(response, ManufacturingItemResponse.class)
        );

        if (allProductions.size() < length) {
            int currentSize = allProductions.size();
            int needed = length - currentSize;
            log.info("Current allProductionList: {}. Creating {} more to reach {}", currentSize, needed, length);

            //ensure that we have at least one techMap
            TechnologicalMapResponse techMap = testContext.get(ContextKey.DYNAMIC_TECH_MAP);
            if (null == techMap){
                prepareTechMapForUpdate();
            }

            TechnologicalMapResponse techMapGuaranteed = testContext.get(ContextKey.DYNAMIC_TECH_MAP);

            for (int i = 0; i < needed; i++) {
                // RBAC needs three records. Each unit consumes 10 and 5 of the 100 seeded inputs.
                Object body = ProductionDataFactory.buildCreateRequest(techMapGuaranteed, 1D);

                ApiEndpointDefinition createEndpoint = ApiEndpointDefinition.PRODUCTION_POST_CREATE;

                Response createResponse = apiExecutor.execute(
                        createEndpoint, userRole, body, userRole.getStoreId());
                validateSuccess(createResponse, "Create Production during setup");

                List<ManufacturingItemResponse> created = createResponse.jsonPath()
                        .getList("", ManufacturingItemResponse.class);
                if (created != null) {
                    allProductions.addAll(created);
                }
            }
        }

        testContext.set(ContextKey.DYNAMIC_PRODUCTIONS, allProductions);
    }

    @Step("Prepare dynamic Tech Map for update test")
    public void prepareTechMapForUpdate() {
        TechnologicalMapResponse existing = testContext.get(ContextKey.DYNAMIC_TECH_MAP);
        if (hasOutputResources(existing)) {
            if (testContext.get(ContextKey.DYNAMIC_TECH_MAP_ID) == null) {
                testContext.set(ContextKey.DYNAMIC_TECH_MAP_ID, existing.getId());
            }
            return;
        }

        List<ResourceResponse> sharedResources = testContext.get(ContextKey.SHARED_AVAILABLE_RESOURCES);
        Long storageId = com.erp.utils.config.ConfigProvider.getPrimaryTestLocationId();
        TechnologicalMapRequest createRequest = TechnologicalMapDataFactory
                .createProductionTechMap(sharedResources, storageId).build();
        TechnologicalMapFixture techMapFixture = new TechnologicalMapFixture(testContext, apiExecutor);
        TechnologicalMapResponse createdMap = techMapFixture.createTechMapWithRequest(UserRole.ADMIN, createRequest);
        if (!hasOutputResources(createdMap) && createdMap.getId() != null) {
            createdMap = techMapFixture.getById(UserRole.ADMIN, createdMap.getId(), storageId);
        }
        if (!hasOutputResources(createdMap)) {
            throw new IllegalStateException(
                    "RBAC tech map has no output resources after create/get id=" +
                            (createdMap == null ? "null" : createdMap.getId()));
        }

        testContext.set(ContextKey.DYNAMIC_TECH_MAP, createdMap);
        testContext.set(ContextKey.DYNAMIC_TECH_MAP_ID, createdMap.getId());
    }

    private static boolean hasOutputResources(TechnologicalMapResponse techMap) {
        return techMap != null
                && techMap.getOutput() != null
                && !techMap.getOutput().isEmpty()
                && techMap.getOutput().getFirst().getResource() != null;
    }

    @Step("Create Dynamic Storage")
    public void setupDynamicBusinessUnit() {
        ApiEndpointDefinition endpoint = ApiEndpointDefinition.STORAGE_POST_CREATE;

        // Генеруємо тіло запиту. RequestBodyFactory візьме SHARED_UNIT_ID з контексту
        Object body = RequestBodyFactory.generate(endpoint, testContext);

        Response response = apiExecutor.execute(endpoint, UserRole.ADMIN, body);
        validateSuccess(response,  "Create Storage");

        StorageResponse storageResponse = response.as((Class<StorageResponse>) endpoint.getResponseClass());

        // Зберігаємо і ID, і повний об'єкт (для апдейтів у фабриці)
        testContext.set(ContextKey.DYNAMIC_STORAGE, storageResponse);
    }


    @Step("Create Dynamic Plan")
    public void setupDynamicPlan(@NonNegative int length) {
        ApiEndpointDefinition getEndpoint = ApiEndpointDefinition.PLAN_GET_ALL;

        Object storageIdObj = testContext.get(ContextKey.PRIMARY_TEST_LOCATION_ID);
        String storageId = (storageIdObj != null) ? storageIdObj.toString() : "1";

        log.info("Fetching plans for storageId: {}", storageId);

        // Використовуємо queryParam або pathParam залежно від вашого ApiExecutor
        Response response = apiExecutor.execute(getEndpoint, UserRole.ADMIN, storageId);

        List<PlanResponse> allPlans = new ArrayList<>();

        // БЕЗПЕЧНИЙ ПАРСИНГ: перевіряємо статус ПЕРЕД jsonPath()
        if (response.statusCode() == 200) {
            List<PlanResponse> parsed = response.jsonPath().getList("", PlanResponse.class);
            if (parsed != null) {
                allPlans.addAll(parsed);
            }
        } else {
            log.warn("Could not fetch existing plans, status: {}. Proceeding with empty list.", response.statusCode());
        }

        log.info("Current plans length: {}", allPlans.size());

        if (allPlans.size() < length) {
            int needed = length - allPlans.size();
            log.info("Creating {} more plans to reach {}", needed, length);

            var occupied = new HashSet<YearMonth>();
            for (PlanResponse plan : allPlans) {
                occupied.add(YearMonth.of(plan.getYear(), plan.getMonth()));
            }
            // Reserve next month for the RBAC POST scenario.
            YearMonth period = YearMonth.now().plusMonths(2);
            for (int i = 0; i < needed; i++) {
                ApiEndpointDefinition createEndpoint = ApiEndpointDefinition.PLAN_POST_CREATE;

                while (!occupied.add(period)) {
                    period = period.plusMonths(1);
                }
                PlanRequest body = (PlanRequest) RequestBodyFactory.generate(createEndpoint, testContext);
                body.setMonth(period.getMonthValue());
                body.setYear(period.getYear());

                Response createResponse = apiExecutor.execute(createEndpoint, UserRole.ADMIN, body);
                validateSuccess(createResponse, "Create Plan during setup");

                PlanResponse createdPlan = createResponse.as(PlanResponse.class);
                allPlans.add(createdPlan);
            }
        }

        // Зберігаємо список у контекст ПЕРЕД завершенням фікстури
        testContext.set(ContextKey.DYNAMIC_PLAN_LIST, allPlans);
        if (!allPlans.isEmpty()) {
            testContext.set(ContextKey.DYNAMIC_PLAN, allPlans.getFirst());
            testContext.set(ContextKey.DYNAMIC_PLAN_ID, allPlans.getFirst().getId());
        }
        log.info("DYNAMIC_PLAN_LIST - " + testContext.get(ContextKey.DYNAMIC_PLAN_LIST));
    }



    protected void validateSuccess(Response response, String action) {
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            String body = truncateForDiagnostic(response.body().asString(), 500);
            String request = RequestDiagnostics.lastRequest();
            if (request != null) {
                Allure.addAttachment(action + " — request", "text/plain", request);
            }
            Allure.addAttachment(action + " — response headers", "text/plain",
                    response.headers().toString());
            String requestDiagnostic = truncateForDiagnostic(request, 2000);
            log.error("ERROR {} failed! Status: {}. Body: {}. Request: {}", action,
                    response.statusCode(), body, requestDiagnostic);
            throw new RuntimeException(String.format(
                    "Fixture setup critical failure: %s (status=%d, body=%s, request=%s)",
                    action, response.statusCode(), body, requestDiagnostic));
        }
        log.info("✅ {} successful (Status: {})", action, response.statusCode());
    }

    private static String truncateForDiagnostic(String body, int maxLen) {
        if (body == null || body.isBlank()) {
            return "<empty>";
        }
        String compact = body.replaceAll("\\s+", " ").trim();
        if (compact.length() <= maxLen) {
            return compact;
        }
        return compact.substring(0, maxLen) + "...";
    }

}
