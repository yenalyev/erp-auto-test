package com.erp.tests.functional.storage;

import com.erp.enums.UserRole;
import com.erp.fixtures.CrewRegionFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.utils.config.ConfigProvider;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.Step;
import org.testng.annotations.BeforeClass;

/**
 * Базовий клас для API-тестів областей CREWS та видачі на екіпажі.
 */
public abstract class CrewApiTestBase extends StorageApiTestBase {

    protected CrewRegionFixture crewFixture;
    protected RelocationFixture relocationFixture;
    protected ResourceFixture resourceFixture;
    protected InventoryFixture inventoryFixture;
    protected Long primaryTestLocationId;
    protected Long secondaryTestLocationId;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "setupStorageApiBase")
    @Step("Підготовка fixtures для crew-тестів")
    public void setupCrewApiBase() {
        crewFixture = new CrewRegionFixture(testContext, apiExecutor, storageFixture, regionFixture);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        primaryTestLocationId = ConfigProvider.getPrimaryTestLocationId();
        secondaryTestLocationId = ConfigProvider.getSecondaryTestLocationId();
        SchemaRegistry.logSchemaCoverage();
    }

    /** Re-authenticate the selected actors with their current bindings after grants change. */
    protected void refreshRoleSessions(UserRole... roles) {
        for (UserRole role : roles) {
            apiExecutor.evictSessionForRole(role);
        }
    }
}
