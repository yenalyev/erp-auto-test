package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.enums.StorageRelation;
import com.erp.enums.UnitType;
import com.erp.enums.UserRole;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Step;
import lombok.Builder;
import lombok.Value;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Isolated REGIONS owner bound to a STORAGE parent P (not a UNIT) + a sibling PRODUCTION
 * parent, each with A (granted), B (not granted — still listed under P) → leaf C (granted),
 * and sibling X (granted, outside both trees).
 * <p>Newly created locations are not in visibility regions — do not purge or scan regions for them.
 */
@Slf4j
public class TechnologicalMapHierarchyFixture {

    private final StorageFixture storageFixture;
    private final ApiExecutor apiExecutor;
    private final AccessFixture accessFixture;
    private final StorageRegionFixture regionFixture;
    private final TechnologicalMapFixture techMapFixture;
    private final IsolatedRestrictedOwnerScope isolatedScope;

    private final List<CreatedMap> createdMaps = new ArrayList<>();
    private Seed seed;

    public TechnologicalMapHierarchyFixture(
            TestContext testContext,
            ApiExecutor apiExecutor,
            StorageFixture storageFixture,
            StorageRegionFixture regionFixture,
            PlaywrightSessionProvider playwright) {
        this.storageFixture = storageFixture;
        this.apiExecutor = apiExecutor;
        this.accessFixture = new AccessFixture(testContext, apiExecutor);
        this.regionFixture = regionFixture;
        this.techMapFixture = new TechnologicalMapFixture(testContext, apiExecutor);
        UserFixture userFixture = new UserFixture(testContext, apiExecutor);
        this.isolatedScope = new IsolatedRestrictedOwnerScope(
                storageFixture, userFixture, apiExecutor, playwright);
    }

    public TechnologicalMapFixture techMaps() {
        return techMapFixture;
    }

    public IsolatedRestrictedOwnerScope isolatedScope() {
        return isolatedScope;
    }

    public Seed seed() {
        if (seed == null) {
            throw new IllegalStateException("Hierarchy not seeded — call acquireAndSeed() first");
        }
        return seed;
    }

    @Step("FIXTURE: isolated REGIONS STORAGE home + PRODUCTION sibling + A/B/C/X tech maps")
    public Seed acquireAndSeed() {
        techMapFixture.prepareContext();
        Long homeId = isolatedScope.acquireLocation(UnitType.STORAGE, mapLocationFeatures());
        StorageResponse storageHome = storageFixture.getById(UserRole.ADMIN, homeId);
        Long standParentId = storageFixture.resolveParentUnit().getId();

        Branch storageParent = seedChildren(storageHome, "s", homeId);
        Branch productionParent = seedBranch(standParentId, UnitType.PRODUCTION, "p", homeId);

        StorageResponse storageX = storageFixture.createProductionStorage(standParentId, "tm-hier-x-");
        regionFixture.addExplicitLocations(storageX.getId(), homeId);
        TechnologicalMapResponse mapX = createMap(storageX.getId(), "tm-hier-X");

        var owner = isolatedScope.boundOwner(UserRole.SECONDARY_LOCATION_OWNER);
        for (StorageResponse target : List.of(storageParent.getStorageA(), storageParent.getStorageC(),
                productionParent.getParent(), productionParent.getStorageA(), productionParent.getStorageC(), storageX)) {
            accessFixture.ensureGrants(owner.userId(), List.of(), List.of("location.read", "tech-map.read"),
                    GrantScopeKind.LOCATION, target.getId());
        }
        for (Branch branch : List.of(storageParent, productionParent)) {
            assertThat(accessFixture.hasEffectivePermission(owner.userId(), "tech-map.read", branch.getParent().getId()))
                    .as("Direct list access on parent %s", branch.getParent().getId()).isTrue();
            assertThat(accessFixture.hasEffectivePermission(owner.userId(), "location.read", branch.getStorageB().getId()))
                    .as("No direct location grant on control B %s", branch.getStorageB().getId()).isFalse();
            assertThat(accessFixture.hasEffectivePermission(owner.userId(), "tech-map.read", branch.getStorageB().getId()))
                    .as("No direct tech-map grant on control B %s", branch.getStorageB().getId()).isFalse();
        }
        apiExecutor.evictSessionForRole(UserRole.SECONDARY_LOCATION_OWNER);

        seed = Seed.builder()
                .storageParent(storageParent)
                .productionParent(productionParent)
                .storageX(storageX)
                .mapX(mapX)
                .owner(owner)
                .build();
        log.info("Tech-map hierarchy seeded: P-STORAGE={} P-PRODUCTION={} X={}",
                storageParent.getParent().getId(),
                productionParent.getParent().getId(),
                storageX.getId());
        return seed;
    }

    @Step("FIXTURE: deactivate hierarchy tech maps")
    public void deactivateCreatedMaps() {
        for (CreatedMap created : List.copyOf(createdMaps)) {
            try {
                techMapFixture.deactivateTechMap(UserRole.ADMIN, created.techMapId(), created.storageId());
            } catch (Exception e) {
                log.warn("Failed to deactivate tech map {} on storage {}: {}",
                        created.techMapId(), created.storageId(), e.getMessage());
            }
        }
        createdMaps.clear();
    }

    @Step("FIXTURE: release isolated owner + home location")
    public void release() {
        deactivateCreatedMaps();
        isolatedScope.release();
        seed = null;
    }

    private Branch seedBranch(Long parentOfP, UnitType parentType, String tag, Long viewerId) {
        StorageResponse parent = storageFixture.createStorage(StorageDataFactory.childStorage(
                        parentOfP, "tm-hier-" + tag + "-p-", parentType, StorageRelation.INTERNAL)
                .features(mapLocationFeatures())
                .build());
        regionFixture.addExplicitLocations(parent.getId(), viewerId);
        return seedChildren(parent, tag, viewerId);
    }

    private Branch seedChildren(StorageResponse parent, String tag, Long viewerId) {
        StorageResponse storageA = storageFixture.createProductionStorage(parent.getId(), "tm-hier-" + tag + "-a-");
        StorageResponse storageB = storageFixture.createProductionStorage(parent.getId(), "tm-hier-" + tag + "-b-");
        StorageResponse storageC = storageFixture.createProductionStorage(storageB.getId(), "tm-hier-" + tag + "-c-");

        regionFixture.addExplicitLocations(storageA.getId(), viewerId);
        regionFixture.addExplicitLocations(storageC.getId(), viewerId);

        String mapTag = tag.toUpperCase();
        return Branch.builder()
                .parent(parent)
                .storageA(storageA)
                .storageB(storageB)
                .storageC(storageC)
                .mapParent(createMap(parent.getId(), "tm-hier-" + mapTag + "-P"))
                .mapA(createMap(storageA.getId(), "tm-hier-" + mapTag + "-A"))
                .mapB(createMap(storageB.getId(), "tm-hier-" + mapTag + "-B"))
                .mapC(createMap(storageC.getId(), "tm-hier-" + mapTag + "-C"))
                .build();
    }

    private TechnologicalMapResponse createMap(Long storageId, String namePrefix) {
        TechnologicalMapResponse map = techMapFixture
                .createIsolatedProductionTechMap(UserRole.ADMIN, storageId, namePrefix + "-" + System.nanoTime())
                .getTechMap();
        createdMaps.add(new CreatedMap(map.getId(), storageId));
        return map;
    }

    private static Set<LocationFeature> mapLocationFeatures() {
        return Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT, LocationFeature.PRODUCE);
    }

    private record CreatedMap(Long techMapId, Long storageId) {
    }

    @Value
    @Builder
    public static class Branch {
        StorageResponse parent;
        StorageResponse storageA;
        StorageResponse storageB;
        StorageResponse storageC;
        TechnologicalMapResponse mapParent;
        TechnologicalMapResponse mapA;
        TechnologicalMapResponse mapB;
        TechnologicalMapResponse mapC;
    }

    @Value
    @Builder
    public static class Seed {
        Branch storageParent;
        Branch productionParent;
        StorageResponse storageX;
        TechnologicalMapResponse mapX;
        UserFixture.RestrictedOwnerUser owner;
    }
}
