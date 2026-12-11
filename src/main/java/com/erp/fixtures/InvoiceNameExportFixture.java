package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.XlsxWorkbookReader;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Receipts and locations belong to this invocation; no shared inventory is changed. */
public class InvoiceNameExportFixture {
    private final ApiExecutor api;
    private final ResourceFixture resources;
    private final FaitaResourceFixture reconciliations;
    private final RelocationFixture relocations;
    public final EquipmentCommentFixture equipment;
    public final String marker = "iex-" + UUID.randomUUID().toString().substring(0, 8);
    public final LocalDate today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
    public final List<RelocationResponse> receipts = new ArrayList<>();
    public final List<EquipmentResponse> units = new ArrayList<>();
    public final List<String> names = List.of("Назва «А» / №1 ✓ " + marker,
            "Назва Б & <друга> " + marker, "");
    private final List<Long> mappingIds = new ArrayList<>();
    private final Map<Long, String> equipmentNames = new LinkedHashMap<>();
    private ResourceResponse resource;
    private List<Map<String, Object>> savedResourceReceipts;

    public InvoiceNameExportFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        resources = new ResourceFixture(context, api);
        reconciliations = new FaitaResourceFixture(context, api);
        relocations = new RelocationFixture(context, api);
        equipment = new EquipmentCommentFixture(context, api);
    }

    @Step("Arrange: власні локації та отримання ресурсу/майна з двома різними назвами і без назви")
    public void prepare() {
        equipment.prepare();
        resources.fetchSharedUnit(0);
        resources.fetchSharedResourceCategory();
        resource = resources.createUniqueResource(marker);
        for (int i = 0; i < names.size(); i++) {
            String externalId = i == 2 ? null : marker + "-acc-" + i;
            if (externalId != null) mappingIds.addAll(reconciliations.createAccountingReconciliation(
                    externalId, names.get(i), resource.getId()));
            var usage = RelocationDataFactory.usageWithAccountingBatch(resource.getId(), i + 1,
                    RelocationDataFactory.uniqueBatchNumber() + "-" + UUID.randomUUID(), externalId, BigDecimal.TEN);
            var body = RelocationDataFactory.buildReceiveRequest(equipment.supplier, equipment.source,
                    List.of(usage), marker + " receipt " + i).toBuilder().date(today).build();
            var response = api.executeRelocationReceive(body, UserRole.ADMIN);
            assertThat(response.statusCode()).as("Create resource receipt: %s", response.asString()).isEqualTo(200);
            receipts.add(response.as(RelocationResponse.class));
            var request = equipment.receiptRequest(equipment.marker + " " + marker + " unit " + i, null);
            request.getItems().getFirst().setAccResourceId(names.get(i).isEmpty() ? null : names.get(i));
            var created = api.executeEquipmentReceipt(request, UserRole.ADMIN);
            var unit = created.as(EquipmentCreateResponse.class).getEquipments().getFirst();
            equipment.trackItem(unit.getId());
            assertThat(created.statusCode()).as("Create equipment: %s", created.asString()).isBetween(200, 299);
            units.add(unit);
            equipmentNames.put(unit.getId(), names.get(i));
        }
        Allure.addAttachment("Owned invoice export data", "marker=" + marker + "; source=" + equipment.source
                + "; control=" + equipment.target + "; receipts=" + receipts.stream().map(RelocationResponse::getId).toList()
                + "; units=" + units.stream().map(EquipmentResponse::getId).toList());
        savedResourceReceipts = resourceReceiptSnapshot();
        assertThat(savedResourceReceipts).hasSize(3);
    }

    private List<Map<String, Object>> resourceReceiptSnapshot() {
        var response = api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, UserRole.ADMIN,
                Map.of("receiverIds", equipment.source, "type", "RESOURCE", "size", 100));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("content");
    }

    @Step("Повторний GET: назви в отриманнях та контрольна порожня локація")
    public void verifyPersisted() {
        assertThat(resourceReceiptSnapshot()).as("Read-only exports preserve all owned receipt fields and amounts")
                .containsExactlyInAnyOrderElementsOf(savedResourceReceipts);
        for (int i = 0; i < receipts.size(); i++) {
            var response = api.executeWithQueryParams(ApiEndpointDefinition.STORAGE_ITEM_BATCHES_GET_BY_RESOURCE,
                    UserRole.ADMIN, Map.of("storageId", equipment.source, "resourceId", resource.getId()));
            assertThat(response.statusCode()).isEqualTo(200);
            String uuid = receipts.get(i).getItems().getFirst().getBatches().getFirst().getBatchUuid().toString();
            List<Map<String, Object>> batches = response.jsonPath().getList("$");
            var batch = batches.stream().filter(b -> uuid.equals(b.get("batchUuid"))).findFirst().orElseThrow();
            assertThat(Objects.toString(batch.get("accResourceName"), "")).isEqualTo(names.get(i));
        }
        for (var unit : units) {
            var receipt = equipment.receiptForItem(unit.getId());
            assertThat(equipment.item(unit.getId())).usingRecursiveComparison().isEqualTo(unit);
            assertThat(receipt.getId()).isNotNull();
        }
        assertThat(api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, UserRole.ADMIN,
                Map.of("receiverIds", equipment.target)).jsonPath().getLong("page.totalElements")).isZero();
        Allure.addAttachment("Invoice export persisted readback", "marker=" + marker
                + "; receipt IDs=" + receipts.stream().map(RelocationResponse::getId).toList()
                + "; snapshot unchanged; invoice names unchanged; control empty");
    }

    @Step("XLSX: точні назви та кількість у трьох незалежних отриманнях ресурсу")
    public void assertResourceWorkbook(byte[] bytes) {
        var rows = workbook(bytes);
        var headers = rows.getFirst();
        int id = headers.indexOf("ID"), name = headers.indexOf("Назва в накладній"), amount = headers.indexOf("Кількість");
        assertThat(id).isNotNegative(); assertThat(amount).isNotNegative();
        for (int i = 0; i < receipts.size(); i++) {
            long receiptId = receipts.get(i).getId();
            var found = rows.stream().skip(1).filter(r -> cell(r, id).equals(String.valueOf(receiptId))).toList();
            assertThat(found).as("Receipt %s", receiptId).hasSize(1);
            assertThat(cell(found.getFirst(), name)).as("Invoice name of receipt %s", receiptId).isEqualTo(names.get(i));
            assertThat(new BigDecimal(cell(found.getFirst(), amount))).isEqualByComparingTo(String.valueOf(i + 1));
        }
    }

    @Step("XLSX: назва в накладній відповідає інвентарному номеру, без витоку між одиницями")
    public void assertEquipmentWorkbook(byte[] bytes) {
        var rows = workbook(bytes);
        var h = rows.getFirst();
        int number = h.indexOf("Інв. №"), name = h.indexOf("Назва в накладній");
        assertThat(number).isNotNegative();
        for (var unit : units) {
            var found = rows.stream().skip(1).filter(r -> cell(r, number).equals(unit.getInventoryNumber())).toList();
            assertThat(found).hasSize(1);
            assertThat(cell(found.getFirst(), name)).isEqualTo(equipmentNames.get(unit.getId()));
        }
    }

    private List<List<String>> workbook(byte[] bytes) {
        Allure.addAttachment("Invoice export XLSX", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(bytes), ".xlsx");
        var rows = XlsxWorkbookReader.firstSheet(bytes);
        Allure.addAttachment("Invoice export rows", rows.toString());
        assertThat(rows).isNotEmpty();
        assertThat(Collections.frequency(rows.getFirst(), "Назва в накладній")).isEqualTo(1);
        return rows;
    }

    private static String cell(List<String> row, int i) { return i >= 0 && i < row.size() ? row.get(i) : ""; }

    @Step("Cleanup: видалити лише власні отримання, mappings, ресурс та локації; повторний GET")
    public void cleanup() {
        List<Throwable> errors = new ArrayList<>();
        for (var receipt : receipts) attempt(errors, () -> {
            var response = relocations.deleteRelocationRaw(UserRole.ADMIN, receipt.getId(), equipment.source);
            assertThat(response.statusCode()).isBetween(200, 299);
        });
        for (Long id : mappingIds) attempt(errors, () -> assertThat(api.execute(
                ApiEndpointDefinition.RESOURCE_RECONCILIATION_DELETE_BY_ID, UserRole.ADMIN, null, id).statusCode()).isBetween(200, 299));
        if (resource != null) attempt(errors, () -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200, 299);
            assertThat(api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, null, resource.getId())
                    .jsonPath().getBoolean("active")).isFalse();
        });
        attempt(errors, equipment::cleanup);
        Allure.addAttachment("Cleanup invoice export", "marker=" + marker + "; errors=" + errors);
        if (!errors.isEmpty()) { var failure = new AssertionError("Invoice export cleanup failed"); errors.forEach(failure::addSuppressed); throw failure; }
    }
    private static void attempt(List<Throwable> errors, Runnable action) { try { action.run(); } catch (Throwable e) { errors.add(e); } }
}
