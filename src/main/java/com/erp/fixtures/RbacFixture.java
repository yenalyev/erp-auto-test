package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.UserRole;
import com.erp.models.request.ResourceReconciliationRequest;
import com.erp.models.response.*;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.UUID;

@Slf4j
public class RbacFixture extends BaseFixture {

    public RbacFixture(TestContext testContext, ApiExecutor apiExecutor) {
        super(testContext, apiExecutor);
    }

    /**
     * Публічний API для тестів. Створює все необхідне одним викликом.
     */
    @Step("Setup complete ERP test data context")
    public void prepareFullRbacContext() {
        log.info("Starting ERP test data generation...");
        fetchSharedUnit(5);
        fetchSharedResourceCategory();
        setupSharedResource();
        setupSharedResourceList(4);
        new ProductionFixture(testContext, apiExecutor).prepareContext();
        prepareTechMapForUpdate();
        setupDynamicProductionList(3, UserRole.PRIMARY_LOCATION_OWNER);
        setupDynamicBusinessUnit();
        prepareStorageRegionRbacContext();
        setupDynamicPlan(2);
        prepareRelocationRbacContext();
        prepareCrewRbacContext();
        prepareDefectRbacContext();
        prepareGlobalPlanRbacContext();
        NonSeriesProductionFixture nonSeries = new NonSeriesProductionFixture(testContext, apiExecutor);
        nonSeries.prepareContext();
        var record = nonSeries.createAs(UserRole.PRIMARY_LOCATION_OWNER,
                com.erp.enums.NonSeriesProductionStatus.IN_PROGRESS, "rbac-" + java.util.UUID.randomUUID(),
                1.0, testContext.get(ContextKey.NON_SERIES_RESOURCE_ID), 1.0);
        testContext.set(ContextKey.NON_SERIES_PRODUCTION_ID, record.getId());
        new ProjectProductionFixture(testContext, apiExecutor).prepareContext();
        prepareUserRbacContext();
        prepareFaitaRbacContext();
    }

    @Step("Setup FAITA product reconciliation for implicit-resources RBAC")
    public void prepareFaitaRbacContext() {
        if (testContext.get(ContextKey.FAITA_EXTERNAL_ID) != null) {
            return;
        }
        Long resourceId = testContext.get(ContextKey.SHARED_RESOURCE_ID);
        if (resourceId == null) {
            setupSharedResource();
            resourceId = testContext.get(ContextKey.SHARED_RESOURCE_ID);
        }
        String externalId = "rbac-faita-" + UUID.randomUUID().toString().substring(0, 8);
        ResourceReconciliationRequest body = ResourceReconciliationRequest.builder()
                .source("FLIGHT")
                .externalId(externalId)
                .externalName("RBAC FAITA product")
                .resourceIds(List.of(resourceId))
                .build();
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.RESOURCE_RECONCILIATION_CREATE, UserRole.ADMIN, body);
        validateSuccess(response, "Create FAITA reconciliation for RBAC");
        testContext.set(ContextKey.FAITA_EXTERNAL_ID, externalId);
        log.info("FAITA RBAC externalId={}", externalId);
    }

    @Step("Setup Keycloak user entity for RBAC matrix")
    public void prepareUserRbacContext() {
        if (testContext.get(ContextKey.SHARED_USER_ID) != null) {
            return;
        }
        new UserFixture(testContext, apiExecutor).prepareRbacUserContext();
    }

    @Step("Setup storage visibility region for RBAC matrix")
    public void prepareStorageRegionRbacContext() {
        if (testContext.get(ContextKey.STORAGE_REGION_ID) != null) {
            return;
        }
        StorageFixture storageFixture = new StorageFixture(testContext, apiExecutor);
        storageFixture.prepareContext();
        StorageResponse recipient = testContext.get(ContextKey.DYNAMIC_STORAGE);
        if (recipient == null) {
            recipient = storageFixture.getById(UserRole.ADMIN, ConfigProvider.getPrimaryTestLocationId());
        }
        StorageRegionResponse region = new StorageRegionFixture(testContext, apiExecutor)
                .createRegion(recipient, StorageAccessMode.FULL_ACCESS, "rbac-reg-");
        testContext.set(ContextKey.STORAGE_REGION_ID, region.getId());
        log.info("Storage region RBAC id={}", region.getId());
    }

    @Step("Setup crew storage in CREWS region for RBAC matrix")
    public void prepareCrewRbacContext() {
        if (testContext.get(ContextKey.CREW_STORAGE_ID) != null) {
            return;
        }
        StorageFixture storageFixture = new StorageFixture(testContext, apiExecutor);
        StorageRegionFixture regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        CrewRegionFixture crewFixture = new CrewRegionFixture(
                testContext, apiExecutor, storageFixture, regionFixture);
        storageFixture.prepareContext();
        crewFixture.prepareSingleCrewScenario("rbac-crew-");
    }

    @Step("Setup global plan entity for RBAC matrix")
    public void prepareGlobalPlanRbacContext() {
        if (testContext.get(ContextKey.GLOBAL_PLAN_ID) != null) {
            return;
        }
        GlobalPlanFixture globalPlanFixture = new GlobalPlanFixture(testContext, apiExecutor);
        globalPlanFixture.prepareDecompositionChain();
        globalPlanFixture.createGlobalPlan(10.0);
    }

    @Step("Setup defect entity for RBAC matrix")
    public void prepareDefectRbacContext() {
        if (testContext.get(ContextKey.DEFECT_ID) != null) {
            return;
        }
        Long resourceId = testContext.get(ContextKey.RELOCATION_RESOURCE_ID);
        if (resourceId == null) {
            prepareRelocationRbacContext();
            resourceId = testContext.get(ContextKey.RELOCATION_RESOURCE_ID);
        }
        testContext.set(ContextKey.DEFECT_RESOURCE_ID, resourceId);

        DefectFixture defectFixture = new DefectFixture(testContext, apiExecutor);
        defectFixture.seedDefectForRbac();
    }

    @Step("Setup relocation entities for RBAC matrix")
    public void prepareRelocationRbacContext() {
        if (testContext.get(ContextKey.RELOCATION_ID) == null) {
            RelocationFixture relocationFixture = new RelocationFixture(testContext, apiExecutor);
            relocationFixture.prepareContext();

            Long owner1 = ConfigProvider.getPrimaryTestLocationId();
            Long owner2 = ConfigProvider.getSecondaryTestLocationId();
            Long resourceId = testContext.get(ContextKey.RELOCATION_RESOURCE_ID);
            Long unitId = testContext.get(ContextKey.RELOCATION_UNIT_STORAGE_ID);

            com.erp.models.response.RelocationResponse receive = relocationFixture.createExternalReceive(
                    UserRole.PRIMARY_LOCATION_OWNER, owner1, resourceId, 5.0,
                    com.erp.data.factories.relocation.RelocationDataFactory.uniqueBatchNumber());
            // createSend and incident setup overwrite the general RELOCATION_ID.
            testContext.set(ContextKey.RBAC_RECEIVE_ID, receive.getId());

            com.erp.models.response.RelocationResponse created = relocationFixture.createSend(
                    UserRole.PRIMARY_LOCATION_OWNER, owner1, owner2, resourceId, 2.0);
            testContext.set(ContextKey.RELOCATION_CREATED_ID, created.getId());

            com.erp.models.response.RelocationResponse unitSend = relocationFixture.createSend(
                    UserRole.PRIMARY_LOCATION_OWNER, owner1, unitId, resourceId, 2.0);
            testContext.set(ContextKey.RELOCATION_AUTO_FINISHED_SEND_ID, unitSend.getId());

            EquipmentFixture equipmentFixture = new EquipmentFixture(testContext, apiExecutor);
            equipmentFixture.prepareContext();
        }

        IncidentFixture incidentFixture = new IncidentFixture(testContext, apiExecutor);
        incidentFixture.seedRbacIncidentContext();
    }
}