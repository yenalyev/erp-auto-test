package com.erp.enums;

import com.erp.utils.config.ConfigProvider;
import com.erp.utils.config.RuntimeTestData;

/** The administrator uses environment configuration. Other authenticated actors are provisioned at runtime. */
public enum UserRole {
    ADMIN,
    PRIMARY_LOCATION_OWNER,
    SECONDARY_LOCATION_OWNER,
    ISOLATED_LOCATION_OWNER,
    RESOURCE_VIEWER,
    ACCOUNTANT,
    /**
     * Logistics cabinet ({@code Logist-ROLE}: {@code perm_logistic::view}, no {@code relocation::view}).
     */
    LOGIST,
    /** Location head with crew inventory permissions. */
    CREW_MANAGER,
    /** Location head with additional «Екіпажі: перегляд» on the battalion. */
    CREW_READ,
    /** Location head with additional «Екіпажі: облік» on the battalion. */
    CREW_WRITE,
    /** Project-production actor with permissions on the primary test location. */
    PROJECT_ADMIN,
    /** Independent project-production actor with permissions on the primary test location. */
    PROJECT_MANAGER,
    /**
     * Mixed full + view-only test locations (CPMA-644).
     */
    LOCATION_MIXED,
    /**
     * Order gathering storage owner (REQ-ORD).
     */
    ORDER_GATHERER,
    /**
     * Head of the requester UNIT («Керівник локації») + unit-analytics reader.
     */
    UNIT_ANALYST,
    /** Ephemeral location head with additional «Замовлення: адміністратор». */
    ORDER_ADMIN,
    /** Ephemeral keeper of a relocation-task source location. */
    ORDER_SOURCE_KEEPER,
    /** Ephemeral keeper of an isolated order gathering location. */
    ORDER_ISOLATED_GATHERER,
    /** Ephemeral business-unit owner that executes production-order tasks for order E2E tests. */
    ORDER_PRODUCTION_WORKER,
    /** Runtime-only slot for a freshly created location head; never resolves configured credentials. */
    DYNAMIC_LOCATION_OWNER,
    /** Runtime-only slot for a freshly created global business actor. */
    DYNAMIC_GLOBAL_ACTOR,
    ANONYMOUS;

    /** Runtime-only slots must be explicitly bound through ApiExecutor. */
    public boolean requiresExplicitBinding() {
        return switch (this) {
            case ORDER_ADMIN, ORDER_SOURCE_KEEPER, ORDER_ISOLATED_GATHERER,
                    ORDER_PRODUCTION_WORKER, DYNAMIC_LOCATION_OWNER, DYNAMIC_GLOBAL_ACTOR -> true;
            default -> false;
        };
    }

    public String getUsername() {
        if (this == ADMIN) return ConfigProvider.getAdminUsername();
        if (this == ANONYMOUS) return "";
        requireProvisionedRole();
        return RuntimeTestData.user(this).username();
    }

    public String getPassword() {
        if (this == ADMIN) return ConfigProvider.getAdminPassword();
        if (this == ANONYMOUS) return "";
        requireProvisionedRole();
        return RuntimeTestData.user(this).password();
    }

    private void requireProvisionedRole() {
        if (requiresExplicitBinding()) throw new IllegalStateException("Bind an ephemeral actor before using " + this);
    }

    /** Returns the primary storage ID that belongs to this role, as a String path param. */
    public String getStoreId() {
        return switch (this) {
            case ADMIN, RESOURCE_VIEWER, ACCOUNTANT, LOGIST, DYNAMIC_GLOBAL_ACTOR, ORDER_ADMIN,
                    ORDER_SOURCE_KEEPER, ORDER_ISOLATED_GATHERER,
                    ORDER_PRODUCTION_WORKER -> "all";
            case PRIMARY_LOCATION_OWNER, PROJECT_ADMIN, PROJECT_MANAGER, LOCATION_MIXED
                    -> String.valueOf(ConfigProvider.getPrimaryTestLocationId());
            case SECONDARY_LOCATION_OWNER -> String.valueOf(ConfigProvider.getSecondaryTestLocationId());
            case ISOLATED_LOCATION_OWNER -> String.valueOf(RuntimeTestData.location(
                    RuntimeTestData.Location.ISOLATED_TEST_LOCATION));
            case ORDER_GATHERER -> String.valueOf(ConfigProvider.getOrderGatheringStorageId());
            case CREW_MANAGER, CREW_READ, CREW_WRITE
                    -> String.valueOf(ConfigProvider.getUnitStorageId());
            case UNIT_ANALYST -> {
                long id = ConfigProvider.getOrderRequesterStorageId();
                yield id > 0 ? String.valueOf(id) : "";
            }
            case DYNAMIC_LOCATION_OWNER, ANONYMOUS -> "";
        };
    }
}
