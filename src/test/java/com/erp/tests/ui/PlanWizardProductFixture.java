package com.erp.tests.ui;

import com.erp.api.clients.ApiExecutor;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.TechnologicalMapFixture;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.ResourceResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.config.ConfigProvider;
import org.assertj.core.api.SoftAssertions;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/** Production location, input, and active maps that make these scenario products plannable. */
final class PlanWizardProductFixture implements AutoCloseable {

    private final StorageFixture locations;
    private final ResourceFixture resources;
    private final TechnologicalMapFixture maps;
    private final String prefix;
    private final List<Long> resourceIds = new ArrayList<>();
    private final List<Long> mapIds = new ArrayList<>();
    private Long storageId;
    private Long inputId;

    PlanWizardProductFixture(TestContext testContext, ApiExecutor apiExecutor, String prefix) {
        this.prefix = prefix;
        locations = new StorageFixture(testContext, apiExecutor);
        resources = new ResourceFixture(testContext, apiExecutor);
        maps = new TechnologicalMapFixture(testContext, apiExecutor);
    }

    ResourceResponse createProduct() {
        if (storageId == null) {
            storageId = locations.createProductionStorage(ConfigProvider.getPrimaryTestLocationId(),
                    prefix + "-location-").getId();
            resources.fetchSharedUnit(1);
            resources.fetchSharedResourceCategory();
            inputId = resources.createUniqueResource(prefix + "-input-").getId();
            resourceIds.add(inputId);
        }
        ResourceResponse product = resources.createUniqueResource(prefix + "-product-");
        resourceIds.add(product.getId());
        var request = TechnologicalMapDataFactory.createProductionMapWithStorages(prefix + "-map-" + product.getId(),
                List.of(new ResourceUsageRequest(inputId, 1.0)),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)), Set.of(storageId)).build();
        mapIds.add(maps.createTechMapWithRequest(UserRole.ADMIN, request).getId());
        return product;
    }

    @Override
    public void close() {
        SoftAssertions.assertSoftly(softly -> {
            for (Long id : mapIds) {
                softly.check(() -> assertThat(maps.deactivateTechMap(UserRole.ADMIN, id, storageId).statusCode())
                        .as("Deactivate owned wizard tech map %s", id).isBetween(200, 299));
            }
            for (Long id : resourceIds) {
                softly.check(() -> assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode())
                        .as("Deactivate owned wizard resource %s", id).isBetween(200, 299));
            }
            if (storageId != null) {
                softly.check(() -> {
                    assertThat(locations.archiveStorage(UserRole.ADMIN, storageId))
                            .as("Archive owned wizard production location %s", storageId).isTrue();
                    locations.untrackForCleanup(storageId);
                });
            }
        });
    }
}
