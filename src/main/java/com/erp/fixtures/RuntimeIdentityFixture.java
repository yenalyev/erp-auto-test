package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.config.RuntimeTestData;

import java.util.EnumMap;
import java.util.List;
import java.util.Set;

import static com.erp.utils.config.RuntimeTestData.Location.*;

/** Provisions run-owned test actors and their locations through the admin API. */
public final class RuntimeIdentityFixture implements RuntimeTestData.Provisioner {
    private final ApiExecutor executor;
    private final StorageFixture storages;
    private final UserFixture users;
    private final AccessFixture access;
    private final PlaywrightSessionProvider playwright;
    private final EnumMap<RuntimeTestData.Location, StorageResponse> created =
            new EnumMap<>(RuntimeTestData.Location.class);

    public RuntimeIdentityFixture(ApiExecutor executor, PlaywrightSessionProvider playwright) {
        this.executor = executor;
        var context = new GlobalTestContext();
        storages = new StorageFixture(context, executor);
        users = new UserFixture(context, executor);
        access = new AccessFixture(context, executor);
        this.playwright = playwright;
    }

    @Override
    public long createLocation(RuntimeTestData.Location location) {
        if (location == CUKRARNIA_ROOT) return configuredRoot("cukrarnia_storage");
        if (location == ORDER_AVAILABILITY_ROOT) return configuredRoot("order_availability_root_storage");
        if (location == EXTERNAL_SUPPLIER) return storages.createSupplierStorage("autotest-supplier").getId();
        var builder = StorageRequest.builder()
                .name(StorageDataFactory.uniqueName("autotest-" + location.name().toLowerCase()))
                .kind(StorageKind.LOCATION).relation(StorageRelation.INTERNAL)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT,
                        LocationFeature.PRODUCE, LocationFeature.ORDERS, LocationFeature.TASKS))
                .accessMode(StorageAccessMode.FULL_ACCESS);
        if (location == PRIMARY_TEST_LOCATION) builder.parentId(RuntimeTestData.location(CUKRARNIA_ROOT));
        if (location == UNIT || location == REQUESTER) {
            builder.milUnitType(MilUnitType.BATALION)
                    .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT,
                            LocationFeature.CREWS, LocationFeature.ORDERS));
        }
        if (location == GATHERING) {
            builder.parentId(RuntimeTestData.location(ORDER_AVAILABILITY_ROOT)).orderHub(true).features(Set.of(LocationFeature.RELOCATIONS,
                    LocationFeature.EQUIPMENT, LocationFeature.ORDER_HUB));
        }
        StorageResponse storage = storages.createStorage(builder.build());
        created.put(location, storage);
        if (location == REQUESTER) {
            // Subtree analytics requires at least one owned descendant.
            storages.createChildStorage(storage.getId(), "autotest-requester-child");
        }
        return storage.getId();
    }

    /** Business scope roots are discovered read-only; never embed their stand IDs or names. */
    private long configuredRoot(String key) {
        var response = executor.execute(ApiEndpointDefinition.APP_CONFIG_GET_ALL, UserRole.ADMIN);
        if (response.statusCode() != 200) {
            throw new IllegalStateException("Cannot read ERP configuration " + key + ": HTTP " + response.statusCode());
        }
        try {
            for (var entry : new ObjectMapper().readTree(response.asString())) {
                if (!key.equals(entry.path("name").asText()) || !entry.path("username").isNull()
                        && !entry.path("username").isMissingNode()) continue;
                for (var property : entry.path("value")) {
                    for (var value : property.path("values")) {
                        long id = Long.parseLong(value.asText().trim());
                        if (id > 0) return id;
                    }
                }
            }
        } catch (java.io.IOException | NumberFormatException e) {
            throw new IllegalStateException("Invalid ERP location scope configuration: " + key, e);
        }
        throw new IllegalStateException("ERP location scope is not configured: " + key);
    }

    private StorageResponse storage(RuntimeTestData.Location location) {
        RuntimeTestData.location(location);
        return created.get(location);
    }

    @Override
    public RuntimeTestData.Credentials createUser(UserRole role) {
        UserFixture.BusinessActor actor = switch (role) {
            case PRIMARY_LOCATION_OWNER -> owner(PRIMARY_TEST_LOCATION);
            case SECONDARY_LOCATION_OWNER -> owner(SECONDARY_TEST_LOCATION);
            case ISOLATED_LOCATION_OWNER -> owner(ISOLATED_TEST_LOCATION);
            case ORDER_GATHERER -> owner(GATHERING);
            case PROJECT_ADMIN, PROJECT_MANAGER -> users.createBusinessActor(playwright,
                    BusinessRole.BUSINESS_UNIT_AND_PROJECT_OWNER, List.of(storage(PRIMARY_TEST_LOCATION)));
            case CREW_MANAGER, CREW_WRITE -> users.createBusinessActor(playwright,
                    BusinessRole.CREW_INVENTORY_OPERATOR, List.of(storage(UNIT)));
            case CREW_READ -> users.createBusinessActor(playwright,
                    BusinessRole.CREW_STOCK_READER, List.of(storage(UNIT)));
            case RESOURCE_VIEWER -> users.createGlobalBusinessActor(
                    playwright, BusinessRole.RESOURCE_VIEWER);
            case LOGIST -> users.createGlobalBusinessActor(playwright, BusinessRole.LOGIST);
            case ACCOUNTANT -> createAccountant();
            case UNIT_ANALYST -> createAnalyst();
            case LOCATION_MIXED -> createMixedOwner();
            default -> throw new IllegalArgumentException("Role requires an explicit actor binding: " + role);
        };
        return new RuntimeTestData.Credentials(actor.username(), actor.password());
    }

    private UserFixture.BusinessActor owner(RuntimeTestData.Location location) {
        return users.createBusinessActor(playwright, BusinessRole.BUSINESS_UNIT_OWNER, List.of(storage(location)));
    }

    private UserFixture.BusinessActor createAccountant() {
        var actor = users.createPermissionActor(playwright, List.of(), List.of());
        for (var location : List.of(PRIMARY_TEST_LOCATION, SECONDARY_TEST_LOCATION)) {
            access.ensureGrants(actor.userId(), List.of("Бухгалтер"), List.of(),
                    GrantScopeKind.LOCATION, storage(location).getId());
        }
        return actor;
    }

    private UserFixture.BusinessActor createAnalyst() {
        var actor = owner(REQUESTER);
        access.revokeAll(actor.userId());
        access.ensureGrants(actor.userId(), List.of(UserFixture.UNIT_OWNER_ROLE_NAME), List.of(),
                GrantScopeKind.SUBTREE, storage(REQUESTER).getId());
        access.ensureGrants(actor.userId(), List.of(), List.of("unit-analytics.read"), GrantScopeKind.ALL, null);
        return actor;
    }

    private UserFixture.BusinessActor createMixedOwner() {
        var actor = users.createPermissionActor(playwright, List.of(), List.of());
        for (var location : List.of(PRIMARY_TEST_LOCATION, MIXED_FULL_ACCESS)) {
            access.ensureGrants(actor.userId(), List.of(UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME), List.of(),
                    GrantScopeKind.LOCATION, storage(location).getId());
        }
        for (var location : List.of(SECONDARY_TEST_LOCATION, MIXED_READ_ONLY)) {
            access.ensureGrants(actor.userId(), List.of(UserFixture.BUSINESS_UNIT_VIEWER_ROLE_NAME), List.of(),
                    GrantScopeKind.LOCATION, storage(location).getId());
        }
        return actor;
    }

    public void cleanup() {
        if (ConfigProvider.isIsolatedLocalWorker()) {
            return;
        }
        try {
            users.deactivateTrackedUsers();
        } finally {
            if (TestArtifactCleanup.shouldSkipApiCleanup()) {
                storages.clearTrackedStorages();
            } else {
                storages.deactivateTrackedStorages(UserRole.ADMIN);
            }
        }
    }
}
