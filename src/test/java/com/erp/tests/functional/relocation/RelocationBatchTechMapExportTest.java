package com.erp.tests.functional.relocation;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.UserRole;
import com.erp.enums.RelocationState;
import com.erp.enums.StorageTechnologicalMapMode;
import com.erp.fixtures.ProductionFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.TechnologicalMapFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.test_context.ContextKey;
import com.erp.models.request.RelocationItemBatchRequest;
import com.erp.models.request.RelocationOutputRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.utils.helpers.XlsxWorkbookReader;
import com.erp.utils.assertions.RelocationExportColumnsAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.assertj.core.api.SoftAssertions;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Batch and tech map in relocation Excel export")
public class RelocationBatchTechMapExportTest extends BaseFunctionalTest {

    private ProductionFixture productions;
    private RelocationFixture relocations;
    private ResourceFixture resources;
    private InventoryFixture inventory;
    private TechnologicalMapFixture techMaps;
    private StorageFixture ownedStorages;
    private StorageRegionFixture ownedRegions;
    private TechnologicalMapFixture.IsolatedTechMapContext isolated;
    private TechnologicalMapResponse secondMap;
    private final List<ManufacturingItemResponse> createdProductions = new ArrayList<>();
    private final List<RelocationResponse> createdRelocations = new ArrayList<>();
    private final Set<Long> createdResourceIds = new LinkedHashSet<>();
    private long senderId;
    private long parentId;
    private long recipientId;
    private long productId;
    private String productName;
    private String batchA;
    private String batchB;
    private String batchC;
    private String externalBatch;
    private ResourceResponse otherResource;
    private String otherBatch;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareExportScenario() {
        ownedStorages = new StorageFixture(testContext, apiExecutor);
        ownedRegions = new StorageRegionFixture(testContext, apiExecutor);
        parentId = ownedStorages.createRootStorage("rel-xls-root-").getId();
        senderId = ownedStorages.createProductionStorage(parentId, "rel-xls-sender-").getId();
        recipientId = ownedStorages.createChildStorage(parentId, "rel-xls-recipient-").getId();
        testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, RelocationStockSeeder.resolveSupplierStorageId());
        relocations = new RelocationFixture(testContext, apiExecutor);
        productions = new ProductionFixture(testContext, apiExecutor);
        techMaps = productions.getTechMapFixture();
        resources = new ResourceFixture(testContext, apiExecutor);
        inventory = new InventoryFixture(testContext, apiExecutor);
        techMaps.prepareContext();

        isolated = techMaps.createIsolatedProductionTechMap(
                UserRole.ADMIN, senderId, "REL-XLS-A");
        secondMap = techMaps.createAlternateActiveTechMap(UserRole.ADMIN, isolated.getTechMap());
        productId = isolated.getProduct().getId();
        productName = isolated.getProduct().getName();
        createdResourceIds.add(productId);
        isolated.getTechMap().getInput().stream()
                .filter(input -> input.getResource() != null)
                .map(input -> input.getResource().getId())
                .forEach(createdResourceIds::add);
        techMaps.seedStockForIsolatedTechMap(productions, senderId, isolated.getTechMap(), 60.0);

        batchA = ProductionDataFactory.uniqueBatchNumber() + "-A";
        batchB = ProductionDataFactory.uniqueBatchNumber() + "-B";
        batchC = ProductionDataFactory.uniqueBatchNumber() + "-C";
        externalBatch = ProductionDataFactory.uniqueBatchNumber() + "-EXT";
        createdProductions.add(productions.createAs(UserRole.ADMIN, senderId,
                isolated.getTechMap(), 5.0, batchA));
        createdProductions.add(productions.createAs(UserRole.ADMIN, senderId,
                isolated.getTechMap(), 2.0, batchB));
        createdProductions.add(productions.createAs(UserRole.ADMIN, senderId,
                secondMap, 8.0, batchC));

        otherResource = resources.createUniqueResource("REL-XLS-OTHER-");
        createdResourceIds.add(otherResource.getId());
        otherBatch = "REL-XLS-OTHER-" + UUID.randomUUID();
        createdRelocations.add(relocations.createExternalReceive(
                UserRole.ADMIN, senderId, otherResource.getId(), 3.0, otherBatch));
        UUID otherUuid = ProductionStockAssertions.requireBatchUuid(
                apiExecutor, senderId, UserRole.ADMIN, otherResource.getId(), otherBatch, false);

        RelocationOutputRequest send = RelocationDataFactory.buildSendMultiItem(
                senderId, recipientId,
                List.of(ResourceUsageRequest.builder()
                                .resourceId(productId)
                                .amount(new BigDecimal("15"))
                                .batches(List.of(batchRequest(batchA, 5.0),
                                        batchRequest(batchB, 2.0), batchRequest(batchC, 8.0)))
                                .build(),
                        RelocationDataFactory.usageWithBatch(otherResource.getId(),
                                3.0, otherUuid, otherBatch, false)),
                "REL-XLS multi-resource " + UUID.randomUUID());
        Response sendResponse = relocations.sendRaw(UserRole.ADMIN, send);
        assertThat(sendResponse.statusCode()).isBetween(200, 299);
        createdRelocations.add(sendResponse.as(RelocationResponse.class));
        createdRelocations.add(relocations.createExternalReceive(
                UserRole.ADMIN, senderId, productId, 4.0, externalBatch));
    }

    private RelocationItemBatchRequest batchRequest(String number, double amount) {
        UUID uuid = ProductionStockAssertions.requireBatchUuid(
                apiExecutor, senderId, UserRole.ADMIN, productId, number, true);
        return RelocationItemBatchRequest.builder()
                .batchUuid(uuid)
                .batchNumber(number)
                .amount(BigDecimal.valueOf(amount))
                .isProduced(true)
                .build();
    }

    @Test(priority = 10)
    @TestCaseId("TC-REL-XLS-001")
    @Severity(SeverityLevel.CRITICAL)
    public void exportHasBatchAndTechMapColumns() {
        List<List<String>> rows = exportedRows(Map.of("senderIds", senderId,
                "productIds", List.of(productId)));
        List<String> headers = headers(rows);
        assertThat(headers).containsExactlyElementsOf(RelocationExportColumnsAssertions.headers(true, false));
    }

    @Test(priority = 20)
    @TestCaseId("TC-REL-XLS-002")
    @Severity(SeverityLevel.CRITICAL)
    public void oneResourceExportsOneRowPerProducedBatchWithItsTechMap() {
        List<List<String>> rows = exportedRows(Map.of("senderIds", senderId,
                "productIds", List.of(productId)));
        List<String> headers = headers(rows);
        List<List<String>> productRows = dataRows(rows).stream()
                .filter(row -> row.contains(productName)).toList();
        assertThat(productRows).as("Rows for unique product: %s", rows).hasSize(3);
        SoftAssertions softly = new SoftAssertions();
        assertBatchRow(softly, productRows, headers, batchA, "5", isolated.getTechMap().getName());
        assertBatchRow(softly, productRows, headers, batchB, "2", isolated.getTechMap().getName());
        assertBatchRow(softly, productRows, headers, batchC, "8", secondMap.getName());
        BigDecimal sum = productRows.stream()
                .map(row -> new BigDecimal(cell(row, headers, "Кількість")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        softly.assertThat(sum).as("Sum of exported batch quantities").isEqualByComparingTo("15");
        softly.assertAll();
    }

    @Test(priority = 30)
    @TestCaseId("TC-REL-XLS-004")
    public void externalBatchExportsWithoutUnrelatedTechMap() {
        List<List<String>> rows = exportedRows(Map.of("receiverIds", senderId,
                "productIds", List.of(productId)));
        List<String> headers = headers(rows);
        List<List<String>> matches = dataRows(rows).stream()
                .filter(row -> row.contains(externalBatch)).toList();
        assertThat(matches).as("External batch in received export: %s", rows).hasSize(1);
        assertThat(new BigDecimal(cell(matches.getFirst(), headers, "Кількість")))
                .isEqualByComparingTo("4");
        assertThat(cell(matches.getFirst(), headers, "Тех карта")).isIn("", "-");
    }

    @Test(priority = 25)
    @TestCaseId("TC-REL-XLS-003")
    @Severity(SeverityLevel.CRITICAL)
    public void multiResourceExportKeepsBatchRowsUnderTheirOwnResource() {
        List<List<String>> rows = exportedRows(Map.of("senderIds", senderId,
                "productIds", List.of(productId, otherResource.getId())));
        List<String> headers = headers(rows);
        List<List<String>> sendRows = dataRows(rows).stream()
                .filter(row -> row.contains(productName) || row.contains(otherResource.getName()))
                .toList();
        assertThat(sendRows).as("Target relocation rows: %s", sendRows).hasSize(4);
        assertThat(sendRows.stream().filter(row -> row.contains(productName)).toList())
                .hasSize(3)
                .allSatisfy(row -> assertThat(cell(row, headers, "Партія"))
                        .isIn(batchA, batchB, batchC));
        List<List<String>> otherRows = sendRows.stream()
                .filter(row -> row.contains(otherResource.getName())).toList();
        assertThat(otherRows).hasSize(1);
        assertThat(cell(otherRows.getFirst(), headers, "Партія")).isEqualTo(otherBatch);
        assertThat(new BigDecimal(cell(otherRows.getFirst(), headers, "Кількість")))
                .isEqualByComparingTo("3");
    }

    private List<List<String>> exportedRows(Map<String, Object> filters) {
        return XlsxWorkbookReader.firstSheet(exportedBytes(filters));
    }

    private byte[] exportedBytes(Map<String, Object> filters) {
        var query = new java.util.LinkedHashMap<>(filters);
        query.put("include_batches", true);
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.RELOCATION_GET_EXPORT, UserRole.ADMIN, query);
        assertThat(response.statusCode()).isEqualTo(200);
        return attachWorkbook(response);
    }

    @Test(priority = 40)
    @TestCaseId("TC-REL-XLS-007")
    @Description("Client GET /relocations/export; omitted/false → true → false; GET snapshot must remain unchanged.")
    public void defaultAndFalseAggregateBatchesWithoutChangingRelocation() {
        var before = savedJournalSnapshot();
        var softly = new SoftAssertions();
        for (String mode : List.of("omitted", "false", "true", "false")) {
            Allure.step("Експорт include_batches=" + mode, () -> {
                Map<String, Object> query = new java.util.LinkedHashMap<>(Map.of(
                        "senderIds", senderId, "productIds", List.of(productId)));
                if (!mode.equals("omitted")) query.put("include_batches", Boolean.valueOf(mode));
                var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_EXPORT,
                        UserRole.ADMIN, query);
                assertThat(response.statusCode()).isEqualTo(200);
                var rows = XlsxWorkbookReader.firstSheet(attachWorkbook(response));
                var actualHeaders = headers(rows);
                boolean batches = mode.equals("true");
                var owned = dataRows(rows).stream().filter(r -> r.contains(productName)).toList();
                softly.assertThat(owned).as("Rows for mode %s", mode).hasSize(batches ? 3 : 1);
                var amounts = owned.stream().map(r -> new BigDecimal(cell(r, actualHeaders, "Кількість"))).toList();
                softly.assertThat(amounts.stream().reduce(BigDecimal.ZERO, BigDecimal::add))
                        .as("Sum for mode %s", mode).isEqualByComparingTo("15");
                if (batches) softly.assertThat(amounts).containsExactlyInAnyOrder(new BigDecimal("5"), new BigDecimal("2"), new BigDecimal("8"));
                softly.assertThat(actualHeaders).as("Headers for mode %s", mode)
                        .containsExactlyElementsOf(RelocationExportColumnsAssertions.headers(batches, false));
            });
        }
        softly.assertThat(savedJournalSnapshot()).as("Read-only export preserves saved relocation").isEqualTo(before);
        softly.assertAll();
    }

    @Test(priority = 50)
    @TestCaseId("TC-REL-XLS-008")
    public void globalAndJournalExportsHaveIdenticalBaseRowsAndDenyAnonymous() {
        var softly = new SoftAssertions();
        var today = java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv"));
        for (boolean batches : List.of(false, true)) {
            var journal = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_EXPORT, UserRole.ADMIN,
                    Map.of("senderIds", senderId, "productIds", List.of(productId, otherResource.getId()),
                            "startDate", today.toString(), "endDate", today.toString(), "include_batches", batches));
            var global = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EXPORT_RELOCATIONS_GET, UserRole.ADMIN,
                    Map.of("start", today.toString(), "end", today.toString(), "include_batches", batches));
            assertThat(journal.statusCode()).isEqualTo(200);
            assertThat(global.statusCode()).isEqualTo(200);
            var journalRows = XlsxWorkbookReader.firstSheet(attachWorkbook(journal));
            var globalRows = XlsxWorkbookReader.firstSheet(attachWorkbook(global));
            var local = dataRows(journalRows).stream().filter(r -> r.contains(productName) || r.contains(otherResource.getName())).toList();
            int baseCount = RelocationExportColumnsAssertions.headers(batches, false).size();
            var comparable = dataRows(globalRows).stream()
                    .filter(r -> local.stream().anyMatch(l -> l.getFirst().equals(r.getFirst())))
                    .map(r -> r.subList(0, baseCount)).toList();
            softly.assertThat(local).as("Nonempty own journal rows").hasSize(batches ? 4 : 2);
            softly.assertThat(comparable).as("Parity include_batches=%s", batches).containsExactlyInAnyOrderElementsOf(local);
            softly.assertThat(headers(journalRows)).containsExactlyElementsOf(RelocationExportColumnsAssertions.headers(batches, false));
            softly.assertThat(headers(globalRows)).containsExactlyElementsOf(RelocationExportColumnsAssertions.headers(batches, true));
        }
        for (var endpoint : List.of(ApiEndpointDefinition.RELOCATION_GET_EXPORT, ApiEndpointDefinition.EXPORT_RELOCATIONS_GET)) {
            var anonymous = apiExecutor.execute(endpoint, UserRole.ANONYMOUS);
            softly.assertThat(anonymous.statusCode()).as("Anonymous access %s", endpoint).isIn(401, 403);
        }
        softly.assertAll();
    }

    private byte[] attachWorkbook(Response response) {
        byte[] bytes = response.asByteArray();
        Allure.addAttachment("Relocation export", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(bytes), "xlsx");
        return bytes;
    }

    private String savedJournalSnapshot() {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, UserRole.ADMIN,
                Map.of("senderIds", senderId, "productIds", List.of(productId), "size", 100));
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getList("content")).hasSize(1);
        return response.asString();
    }

    private static List<String> headers(List<List<String>> rows) {
        return rows.stream().filter(row -> row.contains("Кількість"))
                .findFirst().orElseThrow(() -> new AssertionError("XLSX header not found: "
                        + rows.stream().limit(5).toList()));
    }

    private static List<List<String>> dataRows(List<List<String>> rows) {
        int headerIndex = rows.indexOf(headers(rows));
        return rows.subList(headerIndex + 1, rows.size());
    }

    private static String cell(List<String> row, List<String> headers, String column) {
        int index = XlsxWorkbookReader.columnIndex(headers, column);
        return index < row.size() ? row.get(index) : "";
    }

    private static void assertBatchRow(SoftAssertions softly, List<List<String>> rows, List<String> headers,
                                       String batch, String amount, String mapName) {
        List<List<String>> matches = rows.stream()
                .filter(row -> batch.equals(cell(row, headers, "Партія"))).toList();
        softly.assertThat(matches).as("Batch %s: %s", batch, rows).hasSize(1);
        if (matches.size() != 1) {
            return;
        }
        softly.assertThat(new BigDecimal(cell(matches.getFirst(), headers, "Кількість")))
                .as("Quantity of batch %s", batch).isEqualByComparingTo(amount);
        softly.assertThat(cell(matches.getFirst(), headers, "Тех карта"))
                .as("Tech map of batch %s", batch).isEqualTo(mapName);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupExportScenario() {
        List<Throwable> errors = new ArrayList<>();
        if (relocations != null) {
            for (int i = createdRelocations.size() - 1; i >= 0; i--) {
                RelocationResponse relocation = createdRelocations.get(i);
                if (relocation.getState() == RelocationState.CREATED) {
                    try {
                        relocations.resolve(UserRole.ADMIN, relocation.getId(), recipientId,
                                RelocationState.CANCELLED);
                        relocations.resolve(UserRole.ADMIN, relocation.getId(), senderId,
                                RelocationState.RETURNED);
                    } catch (Throwable error) {
                        errors.add(error);
                    }
                    // RETURNED history is immutable; stock has already returned to the sender.
                    Allure.addAttachment("Retained returned transfer", String.valueOf(relocation.getId()));
                } else {
                    Allure.addAttachment("Retained completed receipt", String.valueOf(relocation.getId()));
                }
            }
        }
        if (productions != null) {
            for (int i = createdProductions.size() - 1; i >= 0; i--) {
                try {
                    productions.deleteAs(UserRole.ADMIN, createdProductions.get(i).getId(), senderId);
                } catch (Throwable error) { errors.add(error); }
            }
        }
        if (techMaps != null && secondMap != null) {
            try { techMaps.deactivateTechMap(UserRole.ADMIN, secondMap.getId(), senderId); }
            catch (Throwable error) { errors.add(error); }
        }
        if (techMaps != null && isolated != null) {
            try { techMaps.deactivateTechMap(UserRole.ADMIN, isolated.getTechMap().getId(), senderId); }
            catch (Throwable error) { errors.add(error); }
        }
        for (Long resourceId : createdResourceIds) {
            if (inventory != null) {
                try {
                    inventory.removeResourceFromStorage(senderId, resourceId, UserRole.ADMIN);
                } catch (Throwable error) { errors.add(error); }
            }
            if (resources != null) {
                try {
                    assertThat(resources.deactivate(UserRole.ADMIN, resourceId).statusCode()).isBetween(200, 299);
                    assertThat(apiExecutor.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN,
                            String.valueOf(resourceId)).as(ResourceResponse.class).getActive()).isFalse();
                } catch (Throwable error) { errors.add(error); }
            }
        }
        if (techMaps != null && senderId != 0) {
            try {
                techMaps.setMode(senderId, StorageTechnologicalMapMode.READ_ONLY);
            } catch (Throwable error) { errors.add(error); }
        }
        try {
            TestArtifactCleanup.cleanupRegionsAndStorages(ownedRegions, ownedStorages);
            if (parentId != 0) assertThat(ownedStorages.getById(UserRole.ADMIN, parentId).getActive()).isFalse();
            if (senderId != 0) assertThat(ownedStorages.getById(UserRole.ADMIN, senderId).getActive()).isFalse();
            if (recipientId != 0) assertThat(ownedStorages.getById(UserRole.ADMIN, recipientId).getActive()).isFalse();
        } catch (Throwable error) { errors.add(error); }
        if (!errors.isEmpty()) {
            var failure = new AssertionError("Relocation batch export cleanup failed");
            errors.forEach(failure::addSuppressed);
            throw failure;
        }
    }
}
