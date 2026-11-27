package com.erp.tests.functional.storage;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.CrewRegionFixture.CrewRegionScenario;
import com.erp.fixtures.FaitaResourceFixture;
import com.erp.models.request.SaveImplicitResourcesRequest;
import com.erp.models.response.FaitaResourceResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.utils.helpers.ApiResponseHelper;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.utils.helpers.RelocationStockAssertions;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.SoftAssertions;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Додаткова номенклатура (FAITA implicit resources) при використанні виробів екіпажами:
 * налаштування зв'язків виріб → додаткові ресурси + наявність додаткових write-off у журналі.
 * TC-FAITA-IMPL-002 потребує DB seed ({@code use.database=true}); без БД — SkipException.
 */
@Slf4j
@Epic("Inventory")
@Feature("FAITA Implicit Resources")
@Story("Additional nomenclature write-off on crew product usage")
public class FaitaImplicitResourceTest extends CrewApiTestBase {

    private static final String RESOURCE_PREFIX = "faita-impl-";
    private static final String WRITE_OFF_COMMENT = "erp-auto-test FAITA implicit write-off";
    private static final double STARTING_STOCK = 15.0;
    private static final double WRITE_OFF_AMOUNT = 4.0;
    private static final int IMPLICIT_1_COUNT = 2;
    private static final int IMPLICIT_2_COUNT = 3;
    private static final UserRole STOCK_READER = UserRole.ADMIN;

    private boolean faitaApiAvailable;

    private String productExternalId;
    private String productExternalName;
    private String implicit1ExternalId;
    private String implicit1ExternalName;
    private String implicit2ExternalId;
    private String implicit2ExternalName;

    private ResourceResponse productResource;
    private ResourceResponse implicitResource1;
    private ResourceResponse implicitResource2;
    private FaitaResourceFixture faitaFixture;

    private final List<Long> reconciliationIdsToCleanup = new ArrayList<>();
    private final Map<Long, String> writeOffSourcesToCleanup = new LinkedHashMap<>();
    private boolean implicitConfigurationTouched;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "setupCrewApiBase")
    @Step("Перевірити доступність FAITA API")
    public void setupFaitaImplicitTests() {
        faitaFixture = new FaitaResourceFixture(testContext, apiExecutor);
        faitaApiAvailable = faitaFixture.probeAvailable();
        if (!faitaApiAvailable) return;

        String suffix = UUID.randomUUID().toString().substring(0, 8);
        productExternalId = "erp-prod-" + suffix;
        productExternalName = "ERP FAITA product " + suffix;
        implicit1ExternalId = "erp-impl1-" + suffix;
        implicit1ExternalName = "ERP implicit 1 " + suffix;
        implicit2ExternalId = "erp-impl2-" + suffix;
        implicit2ExternalName = "ERP implicit 2 " + suffix;

        refreshRoleSessions(UserRole.PRIMARY_LOCATION_OWNER, UserRole.ADMIN);
    }

    @Step("Підготувати власні ресурси для FAITA implicit")
    private void prepareOwnedResources() {
        if (implicitResource2 != null) return;
        resourceFixture.fetchSharedUnit(3);
        resourceFixture.fetchSharedResourceCategory();
        if (productResource == null) productResource = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "p-");
        if (implicitResource1 == null) implicitResource1 = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "i1-");
        implicitResource2 = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "i2-");
    }

    @AfterClass(alwaysRun = true)
    @Step("Cleanup: clear owned implicit config, write-offs, reconciliations and resources")
    public void cleanupFaitaImplicitArtifacts() {
        if (faitaFixture == null) {
            return;
        }
        SoftAssertions.assertSoftly(softly -> {
            writeOffSourcesToCleanup.forEach((id, sourceId) ->
                    cleanup(softly, "Delete owned FAITA write-off " + id, () -> deleteOwnedWriteOff(id, sourceId)));
            if (implicitConfigurationTouched) {
                cleanup(softly, "Clear owned implicit configuration " + productExternalId, () -> {
                    faitaFixture.putImplicitResources(productExternalId, productExternalName, List.of());
                    assertThat(faitaFixture.requireByExternalId(productExternalId).getImplicitResources()).isNullOrEmpty();
                });
            }
            for (Long id : reconciliationIdsToCleanup) {
                cleanup(softly, "Delete owned FAITA reconciliation " + id, () -> faitaFixture.deleteReconciliationById(id));
            }
            Stream.of(productResource, implicitResource1, implicitResource2).filter(Objects::nonNull)
                    .forEach(resource -> cleanup(softly, "Deactivate owned FAITA resource " + resource.getId(), () -> {
                        assertThat(resourceFixture.deactivate(UserRole.ADMIN, resource.getId()).statusCode())
                                .isBetween(200, 299);
                        assertThat(resourceFixture.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
                    }));
        });
    }

    private static void cleanup(SoftAssertions errors, String operation, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException | AssertionError error) {
            errors.fail(operation, error);
        }
    }

    @Test(priority = 10)
    @TestCaseId("TC-FAITA-IMPL-001")
    @Description(StorageRegionsAllureDescriptions.TC_FAITA_IMPL_001)
    @Severity(SeverityLevel.CRITICAL)
    public void testSaveMultipleImplicitResourcesForProduct() {
        requireFaitaApi();
        prepareOwnedResources();

        reconciliationIdsToCleanup.addAll(faitaFixture.createFlightReconciliation(
                productExternalId, productExternalName, productResource.getId()));
        reconciliationIdsToCleanup.addAll(faitaFixture.createFlightReconciliation(
                implicit1ExternalId, implicit1ExternalName, implicitResource1.getId()));
        reconciliationIdsToCleanup.addAll(faitaFixture.createFlightReconciliation(
                implicit2ExternalId, implicit2ExternalName, implicitResource2.getId()));
        faitaFixture.requireByExternalId(productExternalId);

        SaveImplicitResourcesRequest body = SaveImplicitResourcesRequest.builder()
                .externalId(productExternalId)
                .externalName(productExternalName)
                .implicitResources(List.of(
                        FaitaResourceResponse.builder()
                                .resourceId(implicit1ExternalId)
                                .resourceName(implicit1ExternalName)
                                .count(IMPLICIT_1_COUNT)
                                .build(),
                        FaitaResourceResponse.builder()
                                .resourceId(implicit2ExternalId)
                                .resourceName(implicit2ExternalName)
                                .count(IMPLICIT_2_COUNT)
                                .build()))
                .build();

        implicitConfigurationTouched = true;
        Response put = apiExecutor.execute(
                ApiEndpointDefinition.FAITA_IMPLICIT_RESOURCES_PUT,
                UserRole.ADMIN,
                body,
                productExternalId);
        assertThat(put.statusCode())
                .as("PUT implicit-resources має зберегти 2 додаткові ресурси. Body: %s",
                        put.getBody().asString())
                .isEqualTo(200);

        FaitaResourceResponse saved = put.as(FaitaResourceResponse.class);
        assertThat(saved.getResourceId()).isEqualTo(productExternalId);
        assertThat(saved.getImplicitResources())
                .extracting(FaitaResourceResponse::getResourceId)
                .containsExactlyInAnyOrder(implicit1ExternalId, implicit2ExternalId);
        assertThat(FaitaResourceFixture.implicitCountsByExternalId(saved))
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        implicit1ExternalId, IMPLICIT_1_COUNT,
                        implicit2ExternalId, IMPLICIT_2_COUNT));

        Response get = apiExecutor.execute(ApiEndpointDefinition.FAITA_RESOURCES_GET, UserRole.ADMIN);
        assertThat(get.statusCode()).isEqualTo(200);
        List<FaitaResourceResponse> all = ApiResponseHelper.parseList(
                get, FaitaResourceResponse.class, "GET FAITA resources after PUT");
        FaitaResourceResponse fromList = all.stream()
                .filter(r -> productExternalId.equals(r.getResourceId()))
                .findFirst()
                .orElseThrow(() -> new AssertionError(
                        "FAITA list не містить product externalId=" + productExternalId));
        assertThat(fromList.getImplicitResources())
                .extracting(FaitaResourceResponse::getResourceId)
                .containsExactlyInAnyOrder(implicit1ExternalId, implicit2ExternalId);
        assertThat(FaitaResourceFixture.implicitCountsByExternalId(fromList))
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        implicit1ExternalId, IMPLICIT_1_COUNT,
                        implicit2ExternalId, IMPLICIT_2_COUNT));

        if (getDbHelper() != null) {
            assertImplicitConfigInDb(productExternalId, implicit1ExternalId, implicit2ExternalId);
        }
    }

    @Test(priority = 20)
    @TestCaseId("TC-FAITA-IMPL-002")
    @Description(StorageRegionsAllureDescriptions.TC_FAITA_IMPL_002)
    @Severity(SeverityLevel.CRITICAL)
    public void testImplicitWriteOffsAppearInJournalAndDebitFlyPoint() {
        requireFaitaApi();
        if (getDbHelper() == null) {
            throw new SkipException(
                    "TC-FAITA-IMPL-002 потребує БД для seed storage_item_write_off "
                            + "(увімкніть use.database=true)");
        }

        prepareOwnedResources();
        CrewRegionScenario scenario = crewFixture.prepareAttachedCrewScenario("faita-wo-");
        refreshRoleSessions(UserRole.PRIMARY_LOCATION_OWNER, UserRole.ADMIN);

        Long crewId = scenario.crew().getId();
        Long flyPointId = scenario.flyPoint().getId();

        Set<Long> resourceIds = Set.of(
                productResource.getId(),
                implicitResource1.getId(),
                implicitResource2.getId());
        for (long resourceId : resourceIds) {
            inventoryFixture.resetResourceStock(flyPointId, resourceId, STARTING_STOCK, UserRole.ADMIN);
        }
        refreshRoleSessions(STOCK_READER);
        ProductionStockAssertions.StockSnapshot beforeFp = RelocationStockAssertions.capture(
                apiExecutor, flyPointId, STOCK_READER, resourceIds, "fp before implicit write-offs");
        for (long resourceId : resourceIds) {
            assertThat(beforeFp.amountOf(resourceId)).as("Starting stock at fly point for resource %s", resourceId)
                    .isEqualTo(STARTING_STOCK);
        }

        String sourceId = "erp-impl-src-" + UUID.randomUUID().toString().substring(0, 8);
        long productWoId = seedPendingCrewWriteOff(
                crewId, productResource.getId(), productResource.getName(),
                productExternalId, productExternalName, WRITE_OFF_AMOUNT, sourceId);
        long impl1WoId = seedPendingCrewWriteOff(
                crewId, implicitResource1.getId(), implicitResource1.getName(),
                implicit1ExternalId, implicit1ExternalName,
                WRITE_OFF_AMOUNT * IMPLICIT_1_COUNT, sourceId);
        long impl2WoId = seedPendingCrewWriteOff(
                crewId, implicitResource2.getId(), implicitResource2.getName(),
                implicit2ExternalId, implicit2ExternalName,
                WRITE_OFF_AMOUNT * IMPLICIT_2_COUNT, sourceId);
        assertWriteOffSourceIds(sourceId, productWoId, impl1WoId, impl2WoId);

        List<Long> writeOffIds = List.of(productWoId, impl1WoId, impl2WoId);

        Response page = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.INVENTORY_WRITE_OFF_GET_PAGE,
                UserRole.ADMIN,
                Map.of("storageId", crewId, "size", 100));
        assertThat(page.statusCode()).isEqualTo(200);

        List<Map<String, Object>> content = page.jsonPath().getList("content");
        assertThat(content).isNotNull();
        List<Map<String, Object>> seededRows = content.stream()
                .filter(row -> writeOffIds.contains(((Number) row.get("id")).longValue()))
                .toList();
        assertThat(seededRows)
                .as("API журнал має містити весь DB-seed набір")
                .hasSize(3);
        assertThat(amountByExternalId(seededRows))
                .as("Write-off amounts мають відповідати amount(B) × count(A)")
                .containsEntry(productExternalId, WRITE_OFF_AMOUNT)
                .containsEntry(implicit1ExternalId, WRITE_OFF_AMOUNT * IMPLICIT_1_COUNT)
                .containsEntry(implicit2ExternalId, WRITE_OFF_AMOUNT * IMPLICIT_2_COUNT);

        Response complete = apiExecutor.execute(
                ApiEndpointDefinition.INVENTORY_WRITE_OFF_PUT_COMPLETE,
                UserRole.ADMIN,
                Map.of("writeOffIdentifiers", writeOffIds));
        assertThat(complete.statusCode())
                .as("PUT /write-off/complete має прийняти product + 2 implicit write-offs")
                .isEqualTo(200);

        refreshRoleSessions(STOCK_READER);
        ProductionStockAssertions.StockSnapshot afterFp = RelocationStockAssertions.capture(
                apiExecutor, flyPointId, STOCK_READER, resourceIds, "fp after implicit write-offs");

        RelocationStockAssertions.assertDebitedFromSender(
                beforeFp, afterFp, flyPointId, productResource.getId(), WRITE_OFF_AMOUNT,
                "complete product write-off списує з FLY_POINT");
        RelocationStockAssertions.assertDebitedFromSender(
                beforeFp, afterFp, flyPointId, implicitResource1.getId(),
                WRITE_OFF_AMOUNT * IMPLICIT_1_COUNT,
                "complete implicit-1 write-off списує з FLY_POINT");
        RelocationStockAssertions.assertDebitedFromSender(
                beforeFp, afterFp, flyPointId, implicitResource2.getId(),
                WRITE_OFF_AMOUNT * IMPLICIT_2_COUNT,
                "complete implicit-2 write-off списує з FLY_POINT");
    }

    private void requireFaitaApi() {
        if (!faitaApiAvailable) {
            throw new SkipException("FAITA explicitly disabled: faita.integration.enabled=false");
        }
    }

    @Step("DB: assert sync_process_config contains implicits for {productExternalId}")
    private void assertImplicitConfigInDb(
            String productExternalId, String implicit1, String implicit2) {
        String sql = """
                SELECT implicit_resource_usage::text
                FROM crew.sync_process_config
                WHERE process_name = 'sync_teams'
                """;
        try (PreparedStatement ps = getDbHelper().getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            assertThat(rs.next()).as("sync_process_config row for sync_teams").isTrue();
            String json = rs.getString(1);
            assertThat(json)
                    .as("global implicit_resource_usage JSON")
                    .contains(productExternalId)
                    .contains(implicit1)
                    .contains(implicit2)
                    .contains("\"count\":" + IMPLICIT_1_COUNT)
                    .contains("\"count\":" + IMPLICIT_2_COUNT);
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to read implicit_resource_usage: " + e.getMessage(), e);
        }
    }

    @Step("DB: seed PENDING write-off storageId={crewId} externalId={externalId} amount={amount}")
    private long seedPendingCrewWriteOff(
            long crewId,
            long resourceId,
            String resourceName,
            String externalId,
            String externalName,
            double amount,
            String sourceId) {
        String resourcesJson = "[{\"id\":%d,\"name\":%s}]".formatted(
                resourceId, toJsonString(resourceName));
        String sql = """
                INSERT INTO storage_item_write_off
                    (date_time, storage_id, resources, external_resource_id, external_resource_name,
                     amount, source, operation_comment, status, source_id)
                VALUES (?, ?, ?::jsonb, ?, ?, ?, 'FLIGHT', ?, 'PENDING', ?)
                RETURNING id
                """;
        try (PreparedStatement ps = getDbHelper().getConnection().prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.from(Instant.now()));
            ps.setLong(2, crewId);
            ps.setString(3, resourcesJson);
            ps.setString(4, externalId);
            ps.setString(5, truncate(externalName != null ? externalName : "erp-resource", 100));
            ps.setBigDecimal(6, java.math.BigDecimal.valueOf(amount));
            ps.setString(7, WRITE_OFF_COMMENT);
            ps.setString(8, sourceId);
            try (ResultSet rs = ps.executeQuery()) {
                assertThat(rs.next()).as("INSERT storage_item_write_off RETURNING id").isTrue();
                long id = rs.getLong(1);
                writeOffSourcesToCleanup.put(id, sourceId);
                log.info("Seeded PENDING write-off id={} externalId={} sourceId={}", id, externalId, sourceId);
                return id;
            }
        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Не вдалося seed storage_item_write_off для crewId=" + crewId + ": " + e.getMessage(), e);
        }
    }

    private void deleteOwnedWriteOff(long id, String sourceId) {
        String sql = """
                DELETE FROM storage_item_write_off
                WHERE id = ? AND source_id = ? AND source = 'FLIGHT' AND operation_comment = ?
                """;
        try (PreparedStatement ps = getDbHelper().getConnection().prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.setString(2, sourceId);
            ps.setString(3, WRITE_OFF_COMMENT);
            assertThat(ps.executeUpdate()).as("Delete owned FAITA write-off %s", id).isEqualTo(1);
        } catch (SQLException e) {
            throw new IllegalStateException("Could not delete owned FAITA write-off " + id, e);
        }
    }

    @Step("DB: assert write-offs share sourceId={sourceId}")
    private void assertWriteOffSourceIds(String sourceId, long... writeOffIds) {
        assertThat(writeOffIds).hasSize(3);
        String sql = """
                SELECT count(*)
                FROM storage_item_write_off
                WHERE source_id = ? AND id IN (?, ?, ?)
                """;
        try (PreparedStatement ps = getDbHelper().getConnection().prepareStatement(sql)) {
            ps.setString(1, sourceId);
            ps.setLong(2, writeOffIds[0]);
            ps.setLong(3, writeOffIds[1]);
            ps.setLong(4, writeOffIds[2]);
            try (ResultSet rs = ps.executeQuery()) {
                assertThat(rs.next()).isTrue();
                assertThat(rs.getInt(1))
                        .as("усі три write-off мають однаковий sourceId")
                        .isEqualTo(3);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to verify write-off sourceId: " + e.getMessage(), e);
        }
    }

    private static String toJsonString(String value) {
        if (value == null) {
            return "\"\"";
        }
        return "\"" + value.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }

    private static String truncate(String value, int max) {
        return value.length() <= max ? value : value.substring(0, max);
    }

    private static double toDouble(Object value) {
        if (value instanceof Number number) {
            return number.doubleValue();
        }
        return Double.parseDouble(String.valueOf(value));
    }

    private static Map<String, Double> amountByExternalId(List<Map<String, Object>> rows) {
        return rows.stream().collect(Collectors.toMap(
                row -> String.valueOf(row.get("externalResourceId")),
                row -> toDouble(row.get("amount")),
                (first, ignored) -> first));
    }

}
