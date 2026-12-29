package com.erp.tests.functional.storage;

import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.AccessFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.access.GrantScopeKind;
import org.testng.annotations.AfterMethod;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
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

    private UserFixture issuerUsers;

    /** The issuer owns only the sending warehouse. Viewing the destination must not grant it ownership. */
    @Step("Підготувати відправника з доступом до переліку екіпажів")
    protected UserRole bindCrewIssuer(CrewRegionFixture.CrewRegionScenario scenario) {
        issuerUsers = new UserFixture(testContext, apiExecutor);
        var actor = issuerUsers.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER,
                List.of(storageFixture.getById(UserRole.ADMIN, scenario.memberStorageId())));
        var access = new AccessFixture(testContext, apiExecutor);
        access.ensureGrants(actor.userId(), List.of(UserFixture.CREW_READ_ROLE_NAME), List.of(),
                GrantScopeKind.SUBTREE, scenario.unit().getId());
        Long target = scenario.crew() == null ? scenario.flyPoint().getId() : scenario.crew().getId();
        assertThat(access.hasEffectivePermission(actor.userId(), "relocation.create", scenario.memberStorageId()))
                .as("Issuer can create transfers at source").isTrue();
        assertThat(access.hasEffectivePermission(actor.userId(), "crews.read", target))
                .as("Issuer can see the destination").isTrue();
        assertThat(access.hasEffectivePermission(actor.userId(), "relocation.create", target))
                .as("No grant to act for the recipient").isFalse();
        UserRole slot = UserRole.DYNAMIC_GLOBAL_ACTOR;
        apiExecutor.setSessionForRole(slot, actor.username(), actor.password());
        assertThat(crewFixture.getCreationOptions(slot, scenario.memberStorageId()).getHasCrews())
                .as("Destination selector enabled for issuer").isTrue();
        return slot;
    }

    @AfterMethod(alwaysRun = true)
    public void releaseCrewIssuer() {
        if (issuerUsers == null) return;
        var users = issuerUsers;
        issuerUsers = null;
        try {
            apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR);
        } finally {
            users.deactivateTrackedUsers();
        }
    }

    /** Re-authenticate the selected actors with their current bindings after grants change. */
    protected void refreshRoleSessions(UserRole... roles) {
        for (UserRole role : roles) {
            apiExecutor.evictSessionForRole(role);
        }
    }
}
