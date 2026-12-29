package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.data.LocationProfileCatalog;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.LocationProfile;
import com.erp.enums.UserRole;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.config.RuntimeTestData;
import io.qameta.allure.Step;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/** Creates isolated locations from {@code location-profiles.yml}. */
@Slf4j
public class LocationProfileFixture extends BaseFixture {

    private final StorageFixture storageFixture;
    private final List<Long> createdLocationIds = new ArrayList<>();

    public LocationProfileFixture(TestContext testContext, ApiExecutor apiExecutor) {
        super(testContext, apiExecutor);
        this.storageFixture = new StorageFixture(testContext, apiExecutor);
    }

    @Step("FIXTURE: створити {count} локацій за профілем {profile}")
    public LocationSet create(LocationProfile profile, int count) {
        if (count < 1) {
            throw new IllegalArgumentException("Location count must be positive, got " + count);
        }
        LocationProfileCatalog.Definition definition = LocationProfileCatalog.definition(profile);
        StorageResponse parent = definition.parentProfile() == null
                ? resolveParent(definition.parentPool())
                : create(definition.parentProfile(), 1).locations().getFirst();
        List<StorageResponse> locations = new ArrayList<>(count);
        for (int index = 0; index < count; index++) {
            StorageResponse location = storageFixture.createStorage(buildRequest(definition, parent.getId()));
            createdLocationIds.add(location.getId());
            locations.add(location);
        }
        return new LocationSet(profile, parent, List.copyOf(locations));
    }

    private Long viewerRootId;

    @Step("FIXTURE: окремий отримувач поза деревом Цукрарні")
    public StorageResponse createViewerReceiver() {
        // The order availability root can be the Cukrarnia root. A receiver below it
        // is excluded by the viewer even when receiverIds names it explicitly.
        if (viewerRootId == null) {
            viewerRootId = storageFixture.createRootStorage("viewer-recipient-root-").getId();
            createdLocationIds.add(viewerRootId);
        }
        var profile = LocationProfileCatalog.definition(LocationProfile.BATTALION_UNIT);
        StorageResponse location = storageFixture.createStorage(buildRequest(profile, viewerRootId));
        createdLocationIds.add(location.getId());
        return location;
    }

    public static StorageRequest buildRequest(
            LocationProfileCatalog.Definition definition,
            long parentId) {
        return StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(definition.namePrefix()))
                .parentId(parentId)
                .kind(definition.kind())
                .features(definition.features())
                .relation(definition.relation())
                .accessMode(definition.accessMode())
                .build();
    }

    @Step("FIXTURE: cleanup локацій, створених із location profile")
    public void cleanup() {
        viewerRootId = null;
        for (int index = createdLocationIds.size() - 1; index >= 0; index--) {
            Long locationId = createdLocationIds.get(index);
            if (storageFixture.archiveStorage(UserRole.ADMIN, locationId)) {
                storageFixture.untrackForCleanup(locationId);
                createdLocationIds.remove(index);
            }
        }
    }

    private StorageResponse resolveParent(String poolName) {
        List<String> failures = new ArrayList<>();
        for (RuntimeTestData.Location candidate : LocationProfileCatalog.parentPool(poolName).locations()) {
            try {
                long parentId = RuntimeTestData.location(candidate);
                StorageResponse resolved = storageFixture.getById(UserRole.ADMIN, parentId);
                if (resolved != null) {
                    return resolved;
                }
                failures.add(candidate + " did not resolve");
            } catch (RuntimeException e) {
                failures.add(candidate + ": " + e.getMessage());
            }
        }
        throw new IllegalStateException("No parent resolved from pool " + poolName + ": " + failures);
    }

    public record LocationSet(
            LocationProfile profile,
            StorageResponse parent,
            List<StorageResponse> locations) {
    }
}
