package com.erp.tests.functional.inventory;

import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.enums.UserRole;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.models.response.StorageItemResponse;
import com.erp.test_context.ContextKey;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.config.ConfigProvider;
import com.erp.validators.SchemaRegistry;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
abstract class InventoryApiTestBase extends BaseFunctionalTest {

    private static final double ANCHOR_STOCK_TARGET = 50.0;

    protected InventoryFixture inventoryFixture;
    protected RelocationFixture relocationFixture;
    protected long primaryTestLocationId;
    protected long secondaryTestLocationId;
    protected Long anchorResourceId;
    protected final List<Long> resourcesToCleanup = new ArrayList<>();
    private ResourceFixture inventoryResources;
    private boolean inventoryPreparedForTest;

    @BeforeClass(alwaysRun = true)
    public void setupInventoryApiSuite() {
        if (testContext == null) {
            baseTestClassSetup();
        }
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        inventoryResources = new ResourceFixture(testContext, apiExecutor);
        inventoryResources.fetchSharedUnit(3);
        inventoryResources.fetchSharedResourceCategory();
        inventoryResources.setupSharedResourceList(3);

        primaryTestLocationId = ConfigProvider.getPrimaryTestLocationId();
        secondaryTestLocationId = ConfigProvider.getSecondaryTestLocationId();
        anchorResourceId = inventoryResources.createUniqueResource("inventory-anchor-").getId();
        testContext.set(ContextKey.RELOCATION_RESOURCE_ID, anchorResourceId);
        testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, RelocationStockSeeder.resolveSupplierStorageId());

        ensureAnchorStock();
        SchemaRegistry.logSchemaCoverage();
    }

    @BeforeMethod
    public void resetInventorySession() {
        resourcesToCleanup.clear();
        inventoryFixture.ensureClosed(primaryTestLocationId);
        ensureAnchorStock();
        inventoryPreparedForTest = true;
    }

    @AfterMethod(alwaysRun = true)
    public void teardownInventorySession() {
        boolean restoreAnchorStock = inventoryPreparedForTest;
        inventoryPreparedForTest = false;
        if (inventoryFixture == null || primaryTestLocationId <= 0) {
            return;
        }
        cleanupTrackedStorageResources();
        inventoryFixture.ensureClosed(primaryTestLocationId);
        if (restoreAnchorStock) {
            ensureAnchorStock();
        }
    }

    private void ensureAnchorStock() {
        double current = inventoryFixture.getResourceStock(primaryTestLocationId, anchorResourceId, UserRole.ADMIN);
        if (current < ANCHOR_STOCK_TARGET) {
            inventoryFixture.resetResourceStock(primaryTestLocationId, anchorResourceId, ANCHOR_STOCK_TARGET,
                    UserRole.ADMIN);
        }
    }

    @AfterClass(alwaysRun = true)
    public void cleanupInventoryAnchor() {
        if (anchorResourceId == null) {
            return;
        }
        inventoryFixture.removeResourceFromStorage(primaryTestLocationId, anchorResourceId, UserRole.ADMIN);
        var response = inventoryResources.deactivate(UserRole.ADMIN, anchorResourceId);
        assertThat(response.statusCode())
                .as("Archive owned inventory anchor %s: %s", anchorResourceId, response.asString())
                .isBetween(200, 299);
    }

    protected void trackStorageResourceForCleanup(Long resourceId) {
        if (resourceId != null && !resourcesToCleanup.contains(resourceId)) {
            resourcesToCleanup.add(resourceId);
        }
    }

    private void cleanupTrackedStorageResources() {
        for (Long resourceId : resourcesToCleanup) {
            if (Objects.equals(anchorResourceId, resourceId)) {
                continue;
            }
            try {
                inventoryFixture.removeResourceFromStorage(
                        primaryTestLocationId, resourceId, com.erp.enums.UserRole.ADMIN);
            } catch (Exception e) {
                log.warn("Inventory cleanup failed for resource {}: {}", resourceId, e.getMessage());
            }
        }
        resourcesToCleanup.clear();
    }

    protected StorageItemResponse requireAnchorItem() {
        return inventoryFixture.requireItemForResourceWithRetry(
                primaryTestLocationId, anchorResourceId, UserRole.PRIMARY_LOCATION_OWNER, 15_000);
    }
}
