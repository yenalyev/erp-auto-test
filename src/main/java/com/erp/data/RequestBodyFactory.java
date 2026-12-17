package com.erp.data;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.ResourceRequestBodyFactory;
import com.erp.data.factories.defect.DefectRequestBodyFactory;
import com.erp.data.factories.faita.FaitaRequestBodyFactory;
import com.erp.data.factories.inventory.InventoryRequestBodyFactory;
import com.erp.data.factories.measurement_unit.MeasurementUnitResponseBodyFactory;
import com.erp.data.factories.non_series_production.NonSeriesProductionRequestBodyFactory;
import com.erp.data.factories.notification.NotificationRequestBodyFactory;
import com.erp.data.factories.order.OrderRequestBodyFactory;
import com.erp.data.factories.project_production.ProjectProductionRequestBodyFactory;
import com.erp.data.factories.global_plan.GlobalPlanRequestBodyFactory;
import com.erp.data.factories.plan.PlanRequestBodyFactory;
import com.erp.data.factories.production.ProductionRequestBodyFactory;
import com.erp.data.factories.incident.IncidentRequestBodyFactory;
import com.erp.data.factories.relocation.RelocationRequestBodyFactory;
import com.erp.data.factories.storage.StorageRequestBodyFactory;
import com.erp.data.factories.tech_map.TechnologicalMapRequestBodyFactory;
import com.erp.data.factories.user.UserRequestBodyFactory;
import com.erp.data.strategies.RequestBodyStrategy;
import com.erp.test_context.TestContext;
import lombok.extern.slf4j.Slf4j;

import java.util.*;

@Slf4j
public class RequestBodyFactory {

    // EnumMap для ефективності та Type Safety
    private static final Map<ApiEndpointDefinition, RequestBodyStrategy> STRATEGIES =
            new EnumMap<>(ApiEndpointDefinition.class);

    static {
        register(ApiEndpointDefinition.EQUIPMENT_KIT_TAKE_OUT, context -> {
            throw new IllegalStateException("Kit take-out requires explicit scenario-owned kit and part IDs");
        });
        for (var endpoint : List.of(ApiEndpointDefinition.SERVICE_CATEGORY_CREATE,
                ApiEndpointDefinition.SERVICE_CATEGORY_UPDATE, ApiEndpointDefinition.SERVICE_CATEGORY_ASSIGN)) {
            register(endpoint, context -> { throw new IllegalStateException(
                    "Service categories require scenario-owned service/category/equipment and explicit name"); });
        }
        register(ApiEndpointDefinition.SERVICE_ASSETS_RESPONSIBLE, context -> {
            throw new IllegalStateException("Responsible update requires scenario-owned service, assetIds and employeeId");
        });
        for (ApiEndpointDefinition endpoint : List.of(
                ApiEndpointDefinition.EQUIPMENT_SERVICE_PREVIEW, ApiEndpointDefinition.EQUIPMENT_SERVICE_CREATE,
                ApiEndpointDefinition.EQUIPMENT_SERVICE_DECIDE, ApiEndpointDefinition.EQUIPMENT_SERVICE_CANCEL,
                ApiEndpointDefinition.EQUIPMENT_SERVICE_HIDE, ApiEndpointDefinition.EQUIPMENT_SERVICE_RESTORE,
                ApiEndpointDefinition.EQUIPMENT_SERVICE_CLAIM, ApiEndpointDefinition.EQUIPMENT_UPDATE)) {
            register(endpoint, context -> { throw new IllegalStateException(
                    "Service requests require explicit scenario-owned equipment/service IDs and GET versions"); });
        }
        register(ApiEndpointDefinition.EQUIPMENT_UPDATE_PROVIDER, context -> {
            throw new IllegalStateException("Provider update requires explicit scenario-owned ids and provider");
        });
        for (ApiEndpointDefinition endpoint : List.of(ApiEndpointDefinition.EXPENSE_WRITE_OFF_CREATE,
                ApiEndpointDefinition.EXPENSE_WRITE_OFF_UPDATE)) {
            register(endpoint, context -> { throw new IllegalStateException(
                    "Expense write-offs require the scenario-owned payload from ExpenseWriteOffFixture"); });
        }
        // Proposals must replay a scenario-owned full client snapshot, never global/shared data.
        for (ApiEndpointDefinition endpoint : List.of(
                ApiEndpointDefinition.RESOURCE_CHANGE_CREATE, ApiEndpointDefinition.TECH_MAP_CHANGE_CREATE,
                ApiEndpointDefinition.RESOURCE_CHANGE_APPLY, ApiEndpointDefinition.TECH_MAP_CHANGE_APPLY,
                ApiEndpointDefinition.RESOURCE_CHANGE_REJECT, ApiEndpointDefinition.TECH_MAP_CHANGE_REJECT)) {
            register(endpoint, context -> { throw new IllegalStateException(
                    "Entity change requests require explicit scenario-owned proposal/decision payload"); });
        }
        // Реєструємо стратегії для Resource, TechMaps, Storages, .....
        ResourceRequestBodyFactory.registerStrategies();
        MeasurementUnitResponseBodyFactory.registerStrategies();
        TechnologicalMapRequestBodyFactory.registerStrategies();
        StorageRequestBodyFactory.registerStrategies();
        ProductionRequestBodyFactory.registerStrategies();
        RelocationRequestBodyFactory.registerStrategies();
        IncidentRequestBodyFactory.registerStrategies();
        PlanRequestBodyFactory.registerStrategies();
        GlobalPlanRequestBodyFactory.registerStrategies();
        NonSeriesProductionRequestBodyFactory.registerStrategies();
        ProjectProductionRequestBodyFactory.registerStrategies();
        DefectRequestBodyFactory.registerStrategies();
        InventoryRequestBodyFactory.registerStrategies();
        UserRequestBodyFactory.registerStrategies();
        FaitaRequestBodyFactory.registerStrategies();
        OrderRequestBodyFactory.registerStrategies();
        NotificationRequestBodyFactory.registerStrategies();
    }

    /**
     * Генерує тіло запиту на основі визначення ендпоінту
     */
    public static Object generate(ApiEndpointDefinition endpoint,
                                  TestContext context) {
        if (endpoint == null) return null;

        RequestBodyStrategy strategy = STRATEGIES.get(endpoint);

        if (strategy == null) {
            // Якщо ендпоінт вимагає тіло, але стратегії немає - це помилка конфігурації
            if (endpoint.requiresBody()) {
                log.error("ERROR No strategy registered for endpoint: {}", endpoint);
            }
            return null;
        }

        return strategy.generate(context);
    }

    public static void register(ApiEndpointDefinition endpoint, RequestBodyStrategy strategy) {
        STRATEGIES.put(endpoint, strategy);
    }
}
