package com.erp.tests.functional.storage;

import com.erp.enums.UserRole;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.UserMeResponse;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifies that the suite provisions a secondary owner with access to exactly its generated
 * location. {@link StorageVisibilityTest} creates its own restricted and full-access actors.
 */
@Slf4j
@Epic("Master Data")
@Feature("Storages")
@Story("Generated location owner scope")
public class GeneratedOwnerScopePreflightTest extends StorageApiTestBase {

    private UserFixture userFixture;
    private Long secondaryTestLocationId;

    @BeforeClass(alwaysRun = true)
    public void setupPreflight() {
        secondaryTestLocationId = ConfigProvider.getSecondaryTestLocationId();
        userFixture = new UserFixture(testContext, apiExecutor);
    }

    @Test(priority = 1)
    @Severity(SeverityLevel.BLOCKER)
    @Description("""
            The runtime fixture creates a location and its owner. GET /users/me as this freshly
            provisioned actor returns allowedStorageIds containing exactly the created location ID.
            """)
    public void generatedOwnerCanAccessExactlyItsLocation() {
        UserMeResponse me = userFixture.getMe(UserRole.SECONDARY_LOCATION_OWNER);
        Set<Long> allowed = me.getAllowedStorageIds() == null
                ? Set.of()
                : new HashSet<>(me.getAllowedStorageIds());

        Allure.addAttachment(
                "Generated owner scope",
                "text/plain",
                String.format(
                        "user=%s%ngeneratedLocationId=%d%nallowedStorageIds=%s%n",
                        UserRole.SECONDARY_LOCATION_OWNER.getUsername(),
                        secondaryTestLocationId,
                        allowed));
        log.info("Generated owner ({}) allowedStorageIds={} (expected {{{}}})",
                UserRole.SECONDARY_LOCATION_OWNER.getUsername(), allowed, secondaryTestLocationId);

        assertThat(allowed)
                .as("Generated owner (%s) has access to the single provisioned location %d",
                        UserRole.SECONDARY_LOCATION_OWNER.getUsername(),
                        secondaryTestLocationId)
                .isEqualTo(Set.of(secondaryTestLocationId));
    }
}
