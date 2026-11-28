package com.erp.tests.functional.storage;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.BusinessRole;
import com.erp.enums.RelocationState;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.UserRole;
import com.erp.fixtures.AccessFixture;
import com.erp.fixtures.IsolatedRestrictedOwnerScope;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.request.RelocationOutputRequest;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageRegionResponse;
import com.erp.models.response.StorageResponse;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.RelocationStockAssertions;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.utils.helpers.AllureHelper;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * API: переміщення в межах / поза областями видимості локацій та ресурсів.
 */
@Slf4j
@Epic("Relocation")
@Feature("Storages")
@Story("Relocation Visibility Regions")
public class RelocationVisibilityTest extends StorageApiTestBase {

    private static final String PREFIX = "rel-vis-";
    private static final double SEND_AMOUNT = 5.0;
    private static final String RESOURCE_PREFIX = "rel-vis-res-";

    private RelocationFixture relocationFixture;
    private ResourceFixture resourceFixture;
    private IsolatedRestrictedOwnerScope isolatedOwnerScope;

    private Long primaryTestLocationId;
    private Long secondaryTestLocationId;
    private Long resourceId;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "setupStorageApiBase")
    @Step("Підготовка: isolated REGIONS UNIT + relocation/resource fixtures")
    public void setupRelocationVisibilityTests() {
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        relocationFixture.prepareContext();
        resourceFixture.fetchSharedUnit(3);
        resourceFixture.fetchSharedResourceCategory();

        primaryTestLocationId = ConfigProvider.getPrimaryTestLocationId();
        isolatedOwnerScope = new IsolatedRestrictedOwnerScope(
                storageFixture,
                new UserFixture(testContext, apiExecutor),
                apiExecutor,
                getPlaywrightSessionProvider());
        secondaryTestLocationId = isolatedOwnerScope.acquire();
        resourceId = testContext.get(com.erp.test_context.ContextKey.RELOCATION_RESOURCE_ID);

        SchemaRegistry.logSchemaCoverage();
    }

    @AfterClass(alwaysRun = true)
    public void releaseIsolatedOwnerScope() {
        if (isolatedOwnerScope != null) {
            isolatedOwnerScope.release();
        }
    }

    @Test(priority = 10)
    @TestCaseId(value = "TC-REL-VIS-001", roles = BusinessRole.BUSINESS_UNIT_OWNER)
    @Description(StorageRegionsAllureDescriptions.TC_REL_VIS_001)
    @Severity(SeverityLevel.CRITICAL)
    public void testSendWithinVisibilityRegionSucceeds() {
        LocationScopeScenario scenario = prepareLocationScopeScenario(PREFIX + "in-", StorageAccessMode.FULL_ACCESS);
        seedStockOnStorage(secondaryTestLocationId, resourceId);

        Set<Long> tracked = Set.of(resourceId);
        ProductionStockAssertions.StockSnapshot before = RelocationStockAssertions.capture(
                apiExecutor, secondaryTestLocationId, UserRole.SECONDARY_LOCATION_OWNER, tracked, "sender before in-scope send");

        RelocationResponse sent = relocationFixture.createSend(
                UserRole.SECONDARY_LOCATION_OWNER,
                secondaryTestLocationId,
                scenario.inScopeRecipient().getId(),
                resourceId,
                SEND_AMOUNT);

        assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);

        ProductionStockAssertions.StockSnapshot after = RelocationStockAssertions.capture(
                apiExecutor, secondaryTestLocationId, UserRole.SECONDARY_LOCATION_OWNER, tracked, "sender after in-scope send");
        RelocationStockAssertions.assertDebitedFromSender(
                before, after, secondaryTestLocationId, resourceId, SEND_AMOUNT, "send в межах області");
    }

    @Test(priority = 20)
    @TestCaseId(value = "TC-REL-VIS-002", roles = BusinessRole.BUSINESS_UNIT_OWNER)
    @Description(StorageRegionsAllureDescriptions.TC_REL_VIS_002)
    @Severity(SeverityLevel.CRITICAL)
    public void testSendOutsideVisibilityRequiresCreatePermission() {
        LocationScopeScenario scenario = prepareLocationScopeScenario(PREFIX + "out-", StorageAccessMode.FULL_ACCESS);
        seedStockOnStorage(secondaryTestLocationId, resourceId);
        Long recipientId = scenario.outsider().getId();
        assertThat(storageFixture.getNames(UserRole.SECONDARY_LOCATION_OWNER, true, null)).extracting(StorageResponse::getId)
                .as("Одержувач поза списком читання")
                .doesNotContain(recipientId);

        assertSendDeniedWithoutCreatePermission(recipientId);
        assertAuthorizedSend(recipientId, resourceId);
    }

    @Test(priority = 30)
    @TestCaseId(value = "TC-REL-VIS-003", roles = BusinessRole.BUSINESS_UNIT_OWNER)
    @Description(StorageRegionsAllureDescriptions.TC_REL_VIS_003)
    @Severity(SeverityLevel.CRITICAL)
    public void testResolveFinishedWithinVisibilityRegion() {
        LocationScopeScenario scenario = prepareLocationScopeScenario(PREFIX + "resolve-", StorageAccessMode.FULL_ACCESS);
        long senderInRegion = scenario.inScopeRecipient().getId();
        seedStockOnStorage(senderInRegion, resourceId);

        Set<Long> tracked = Set.of(resourceId);

        RelocationResponse sent = relocationFixture.createSend(
                UserRole.ADMIN, senderInRegion, secondaryTestLocationId, resourceId, SEND_AMOUNT);
        assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);

        ProductionStockAssertions.StockSnapshot recipientBefore = RelocationStockAssertions.capture(
                apiExecutor, secondaryTestLocationId, UserRole.SECONDARY_LOCATION_OWNER, tracked, "recipient before resolve");

        RelocationResponse finished = relocationFixture.resolve(
                UserRole.SECONDARY_LOCATION_OWNER, sent.getId(), secondaryTestLocationId, RelocationState.FINISHED);

        assertThat(finished.getState()).isEqualTo(RelocationState.FINISHED);

        ProductionStockAssertions.StockSnapshot recipientAfter = RelocationStockAssertions.capture(
                apiExecutor, secondaryTestLocationId, UserRole.SECONDARY_LOCATION_OWNER, tracked, "recipient after resolve");
        RelocationStockAssertions.assertCreditedToRecipient(
                recipientBefore, recipientAfter, secondaryTestLocationId, resourceId, SEND_AMOUNT, "resolve в області");
    }

    @Test(priority = 40)
    @TestCaseId(value = "TC-REL-VIS-004", roles = BusinessRole.BUSINESS_UNIT_OWNER)
    @Description(StorageRegionsAllureDescriptions.TC_REL_VIS_004)
    @Severity(SeverityLevel.CRITICAL)
    public void testResolveWithOutsiderStorageIdRejected() {
        LocationScopeScenario scenario = prepareLocationScopeScenario(PREFIX + "res-out-", StorageAccessMode.FULL_ACCESS);
        seedStockOnStorage(secondaryTestLocationId, resourceId);

        RelocationResponse sent = relocationFixture.createSend(
                UserRole.SECONDARY_LOCATION_OWNER,
                secondaryTestLocationId,
                scenario.inScopeRecipient().getId(),
                resourceId,
                SEND_AMOUNT);
        assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);

        Response response = relocationFixture.resolveRaw(
                UserRole.SECONDARY_LOCATION_OWNER, sent.getId(), scenario.outsider().getId(), RelocationState.FINISHED);

        assertThat(response.statusCode()).as("resolve з outsider storageId").isBetween(400, 499);
        assertThat(sent.getState()).as("локальний snapshot до resolve").isEqualTo(RelocationState.CREATED);
    }

    @Test(priority = 45)
    @TestCaseId(value = "TC-REL-VIS-009", roles = BusinessRole.BUSINESS_UNIT_OWNER)
    @Description(StorageRegionsAllureDescriptions.TC_REL_VIS_009)
    @Severity(SeverityLevel.CRITICAL)
    public void testSendToRegionsAliasDeliversToRecipientStorageAnchor() {
        RegionsAliasSendScenario scenario = prepareRegionsAliasSendScenario(PREFIX + "alias-anchor-");
        seedStockOnStorage(scenario.senderInRegion().getId(), resourceId);

        StorageResponse aliasEntry = findRegionsAliasNameEntry(
                UserRole.SECONDARY_LOCATION_OWNER, scenario.region(), scenario.anchor());
        assertThat(aliasEntry.getId())
                .as("id аліасу в /names ≠ sender location")
                .isNotEqualTo(scenario.senderInRegion().getId());

        Set<Long> tracked = Set.of(resourceId);
        ProductionStockAssertions.StockSnapshot anchorBefore = RelocationStockAssertions.capture(
                apiExecutor, scenario.anchor().getId(), UserRole.ADMIN, tracked, "anchor before alias send");

        RelocationResponse sent = relocationFixture.createSend(
                UserRole.ADMIN,
                scenario.senderInRegion().getId(),
                aliasEntry.getId(),
                resourceId,
                SEND_AMOUNT);

        assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);
        assertThat(sent.getRecipient().getId())
                .as("видача на аліас → базова локація області")
                .isEqualTo(scenario.anchor().getId());

        RelocationResponse finished = relocationFixture.resolve(
                UserRole.ADMIN, sent.getId(), scenario.anchor().getId(), RelocationState.FINISHED);
        assertThat(finished.getState()).isEqualTo(RelocationState.FINISHED);

        ProductionStockAssertions.StockSnapshot anchorAfter = RelocationStockAssertions.capture(
                apiExecutor, scenario.anchor().getId(), UserRole.ADMIN, tracked, "anchor after FINISHED");
        RelocationStockAssertions.assertCreditedToRecipient(
                anchorBefore, anchorAfter, scenario.anchor().getId(), resourceId, SEND_AMOUNT,
                "stock на anchor після видачі на REGIONS alias");
    }

    @Test(priority = 50)
    @TestCaseId(value = "TC-REL-VIS-005", roles = BusinessRole.BUSINESS_UNIT_OWNER)
    @Description(StorageRegionsAllureDescriptions.TC_REL_VIS_005)
    @Severity(SeverityLevel.CRITICAL)
    public void testRegionsAliasModeAllowsSendToInScopeLocation() {
        LocationScopeScenario scenario = prepareLocationScopeScenario(PREFIX + "alias-", StorageAccessMode.REGIONS);
        seedStockOnStorage(secondaryTestLocationId, resourceId);

        List<StorageResponse> names = storageFixture.getNames(UserRole.SECONDARY_LOCATION_OWNER, true, null);
        assertThat(names.stream().map(StorageResponse::getName))
                .as("REGIONS: ім'я області у /names")
                .contains(scenario.region().getName());

        RelocationResponse sent = relocationFixture.createSend(
                UserRole.SECONDARY_LOCATION_OWNER,
                secondaryTestLocationId,
                scenario.inScopeRecipient().getId(),
                resourceId,
                SEND_AMOUNT);

        assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);
    }

    @Test(priority = 60)
    @TestCaseId(value = "TC-REL-VIS-007", roles = BusinessRole.BUSINESS_UNIT_OWNER)
    @Description(StorageRegionsAllureDescriptions.TC_REL_VIS_007)
    @Severity(SeverityLevel.CRITICAL)
    public void testExplicitGrantAllowsSendToGrantedLocation() {
        StorageResponse visible = storageFixture.createUniqueStorage(PREFIX + "grant-vis-");
        regionFixture.addExplicitLocations(visible.getId(), secondaryTestLocationId);
        try {
            seedStockOnStorage(secondaryTestLocationId, resourceId);

            List<StorageResponse> names = storageFixture.getNames(UserRole.SECONDARY_LOCATION_OWNER, true, null);
            assertThat(names.stream().filter(s -> visible.getId().equals(s.getId())).findFirst())
                    .as("explicit grant — реальне ім'я у /names")
                    .isPresent()
                    .get()
                    .extracting(StorageResponse::getName)
                    .isEqualTo(visible.getName());

            RelocationResponse sent = relocationFixture.createSend(
                    UserRole.SECONDARY_LOCATION_OWNER, secondaryTestLocationId, visible.getId(), resourceId, SEND_AMOUNT);
            assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);
        } finally {
            try {
                regionFixture.removeExplicitLocations(visible.getId(), secondaryTestLocationId);
            } catch (RuntimeException cleanupFailure) {
                log.warn("TC-REL-VIS-007: could not revoke visibility for storage {}", visible.getId(), cleanupFailure);
            }
        }
    }

    @Test(priority = 70)
    @TestCaseId(value = "TC-REL-VIS-008", roles = BusinessRole.BUSINESS_UNIT_OWNER)
    @Description(StorageRegionsAllureDescriptions.TC_REL_VIS_008)
    @Severity(SeverityLevel.NORMAL)
    public void testRevokeVisibilityGrantPreservesSeparateSendPermission() {
        StorageResponse visible = storageFixture.createUniqueStorage(PREFIX + "revoke-vis-");
        regionFixture.addExplicitLocations(visible.getId(), secondaryTestLocationId);
        try {
            seedStockOnStorage(secondaryTestLocationId, resourceId);
            assertThat(storageFixture.getNames(UserRole.SECONDARY_LOCATION_OWNER, true, null)).extracting(StorageResponse::getId)
                    .contains(visible.getId());
            assertAuthorizedSend(visible.getId(), resourceId);
        } catch (RuntimeException | AssertionError failure) {
            try {
                regionFixture.removeExplicitLocations(visible.getId(), secondaryTestLocationId);
            } catch (RuntimeException cleanupFailure) {
                failure.addSuppressed(cleanupFailure);
            }
            throw failure;
        }

        regionFixture.removeExplicitLocations(visible.getId(), secondaryTestLocationId);
        assertThat(storageFixture.getNames(UserRole.SECONDARY_LOCATION_OWNER, true, null)).extracting(StorageResponse::getId)
                .as("Відкликання адресної видимості прибирає локацію з /names")
                .doesNotContain(visible.getId());
        assertAuthorizedSend(visible.getId(), resourceId);
    }

    @Test(priority = 80)
    @TestCaseId(value = "TC-REL-VIS-010", roles = BusinessRole.BUSINESS_UNIT_OWNER)
    @Description(StorageRegionsAllureDescriptions.TC_REL_VIS_010)
    @Severity(SeverityLevel.CRITICAL)
    public void testSendWithResourceInVisibilityScopeSucceeds() {
        ResourceResponse inScope = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "in-");
        RestrictedResourceSetup setup = createRestrictedResourceUnit(PREFIX + "res-in-");
        regionFixture.addRegionResources(setup.region().getId(), inScope.getId());

        relocationFixture.ensureStock(primaryTestLocationId, inScope.getId(), 50.0);

        RelocationResponse sent = relocationFixture.createSend(
                UserRole.ADMIN,
                primaryTestLocationId,
                setup.unit().getId(),
                inScope.getId(),
                SEND_AMOUNT);

        assertThat(sent.getState()).isIn(RelocationState.CREATED, RelocationState.AUTO_FINISHED);
    }

    @Test(priority = 90)
    @TestCaseId(value = "TC-REL-VIS-011", roles = BusinessRole.BUSINESS_UNIT_OWNER)
    @Description(StorageRegionsAllureDescriptions.TC_REL_VIS_011)
    @Severity(SeverityLevel.CRITICAL)
    public void testAuthorizedSendWithResourceOutsideRecipientVisibilitySucceeds() {
        ResourceResponse inScope = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "scoped-");
        ResourceResponse outOfScope = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "hidden-");
        RestrictedResourceSetup setup = createRestrictedResourceUnit(PREFIX + "res-out-");
        regionFixture.addRegionResources(setup.region().getId(), inScope.getId());
        seedStockOnStorage(secondaryTestLocationId, outOfScope.getId());

        assertThat(resourceFixture.isPresentInAutocompleteForStorage(
                UserRole.ADMIN, setup.unit().getId(), outOfScope.getName(), outOfScope.getId(), false))
                .as("Ресурс поза областю читання одержувача не пропонується в autocomplete")
                .isFalse();
        assertAuthorizedSend(setup.unit().getId(), outOfScope.getId());
    }

    private void assertSendDeniedWithoutCreatePermission(Long recipientId) {
        UserFixture users = new UserFixture(testContext, apiExecutor);
        var reader = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        var access = new AccessFixture(testContext, apiExecutor);
        access.ensureGrants(reader.userId(), List.of(), List.of("location.read", "relocation.read"),
                GrantScopeKind.LOCATION, secondaryTestLocationId);
        assertThat(access.hasEffectivePermission(reader.userId(), "relocation.read", secondaryTestLocationId)).isTrue();
        assertThat(access.hasEffectivePermission(reader.userId(), "relocation.create", secondaryTestLocationId)).isFalse();
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, reader.username(), reader.password());
        try {
            var before = RelocationStockAssertions.capture(apiExecutor, secondaryTestLocationId, UserRole.SECONDARY_LOCATION_OWNER,
                    Set.of(resourceId), "sender before send without create permission");
            var request = RelocationDataFactory.buildSendRequest(secondaryTestLocationId, recipientId, resourceId, SEND_AMOUNT);
            Response response = relocationFixture.sendRaw(UserRole.DYNAMIC_LOCATION_OWNER, request);
            AllureHelper.attachResponseDetails(response);
            try {
                assertThat(response.statusCode()).as("Видача без relocation.create на джерелі").isEqualTo(403);
                var after = RelocationStockAssertions.capture(apiExecutor, secondaryTestLocationId, UserRole.SECONDARY_LOCATION_OWNER,
                        Set.of(resourceId), "sender after denied send");
                RelocationStockAssertions.assertUnchanged(before, after, secondaryTestLocationId, resourceId,
                        "видача без права не змінює залишок");
            } finally {
                if (response.statusCode() >= 200 && response.statusCode() < 300) {
                    rollbackTestSend(response.as(RelocationResponse.class));
                }
            }
        } finally {
            apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER);
            users.deactivateTrackedUsers();
        }
    }

    private void assertAuthorizedSend(Long recipientId, Long targetResource) {
        var access = new AccessFixture(testContext, apiExecutor);
        String senderUser = isolatedOwnerScope.boundOwner(UserRole.SECONDARY_LOCATION_OWNER).userId();
        assertThat(access.hasEffectivePermission(senderUser, "relocation.create", secondaryTestLocationId))
                .as("Відправник має окреме право створення видачі у джерелі").isTrue();
        Set<Long> tracked = Set.of(targetResource);
        var before = RelocationStockAssertions.capture(apiExecutor, secondaryTestLocationId, UserRole.SECONDARY_LOCATION_OWNER,
                tracked, "sender before authorized send");
        var sent = relocationFixture.createSend(UserRole.SECONDARY_LOCATION_OWNER, secondaryTestLocationId, recipientId, targetResource, SEND_AMOUNT);
        try {
            assertThat(sent.getSender().getId()).isEqualTo(secondaryTestLocationId);
            assertThat(sent.getRecipient().getId()).isEqualTo(recipientId);
            assertThat(sent.getState()).isIn(RelocationState.CREATED, RelocationState.AUTO_FINISHED);
            var after = RelocationStockAssertions.capture(apiExecutor, secondaryTestLocationId, UserRole.SECONDARY_LOCATION_OWNER,
                    tracked, "sender after authorized send");
            RelocationStockAssertions.assertDebitedFromSender(before, after, secondaryTestLocationId, targetResource,
                    SEND_AMOUNT, "видача з правом relocation.create");
        } finally {
            rollbackTestSend(sent);
        }
    }

    private void rollbackTestSend(RelocationResponse sent) {
        if (sent.getState() == RelocationState.CREATED) {
            relocationFixture.resolve(UserRole.ADMIN, sent.getId(), sent.getRecipient().getId(), RelocationState.CANCELLED);
            var returned = relocationFixture.resolve(UserRole.ADMIN, sent.getId(), sent.getSender().getId(), RelocationState.RETURNED);
            assertThat(returned.getState()).isEqualTo(RelocationState.RETURNED);
        } else {
            relocationFixture.deleteRelocation(UserRole.ADMIN, sent.getId(), sent.getSender().getId());
        }
    }

    private RegionsAliasSendScenario prepareRegionsAliasSendScenario(String prefix) {
        StorageResponse anchor = storageFixture.createUniqueStorage(prefix + "anchor-");
        StorageResponse senderInRegion = storageFixture.createUniqueStorage(prefix + "from-");

        StorageRegionResponse region = regionFixture.createRegion(
                anchor, StorageAccessMode.REGIONS, prefix + "reg-");
        regionFixture.addRegionLocations(region.getId(), senderInRegion.getId());
        regionFixture.addRegionMembers(region.getId(), secondaryTestLocationId);

        return new RegionsAliasSendScenario(region, anchor, senderInRegion);
    }

    private StorageResponse findRegionsAliasNameEntry(
            UserRole viewer, StorageRegionResponse region, StorageResponse anchor) {
        List<StorageResponse> names = storageFixture.getNames(viewer, true, null);
        StorageResponse aliasEntry = names.stream()
                .filter(s -> region.getName().equals(s.getName()))
                .findFirst()
                .orElseThrow(() -> new AssertionError(
                        "REGIONS alias «" + region.getName() + "» не знайдено в /names"));
        assertThat(aliasEntry.getId())
                .as("/names: id аліасу = recipientStorage (anchor)")
                .isEqualTo(anchor.getId());
        return aliasEntry;
    }

    private LocationScopeScenario prepareLocationScopeScenario(String prefix, StorageAccessMode regionMode) {
        StorageResponse regionAnchor = storageFixture.createUniqueStorage(prefix + "anchor-");
        StorageResponse inScopeRecipient = storageFixture.createUniqueStorage(prefix + "to-");
        StorageResponse outsider = storageFixture.createUniqueStorage(prefix + "outsider-");

        StorageRegionResponse region = regionFixture.createRegion(
                regionAnchor, regionMode, prefix + "reg-");
        regionFixture.addRegionLocations(region.getId(), inScopeRecipient.getId());
        regionFixture.addRegionMembers(region.getId(), secondaryTestLocationId);

        return new LocationScopeScenario(region, inScopeRecipient, outsider);
    }

    private RestrictedResourceSetup createRestrictedResourceUnit(String namePrefix) {
        StorageResponse unit = storageFixture.createStorage(
                StorageDataFactory.restrictedStorage(
                        storageFixture.resolveParentUnit().getId(), namePrefix + "unit-").build());
        StorageRegionResponse region = regionFixture.createRegion(
                unit, StorageAccessMode.RESOURCES, namePrefix + "reg-");
        regionFixture.addRegionMembers(region.getId(), unit.getId());
        return new RestrictedResourceSetup(unit, region);
    }

    private void seedStockOnStorage(long storageId, long resId) {
        RelocationStockSeeder.receiveFromSupplier(
                apiExecutor, UserRole.ADMIN, storageId, Map.of(resId, 50.0));
    }

    private record RegionsAliasSendScenario(
            StorageRegionResponse region,
            StorageResponse anchor,
            StorageResponse senderInRegion) {
    }

    private record LocationScopeScenario(
            StorageRegionResponse region,
            StorageResponse inScopeRecipient,
            StorageResponse outsider) {
    }

    private record RestrictedResourceSetup(StorageResponse unit, StorageRegionResponse region) {
    }
}
