package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.ResourceDataFactory;
import com.erp.enums.*;
import com.erp.models.response.*;
import com.erp.models.request.ResourceReconciliationRequest;
import com.erp.test_context.*;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.*;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.*;
import java.util.*;
import static org.assertj.core.api.InstanceOfAssertFactories.list;
import static org.assertj.core.api.Assertions.assertThat;

/** Stateless parse scenarios own their complete location tree and catalogue records. */
public class InvoiceImportFixture {
    private final ApiExecutor api;
    private final TestContext context;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final UserFixture users;
    private final InventoryFixture inventory;
    private final List<Long> locationIds = new ArrayList<>();
    private final List<ResourceResponse> createdResources = new ArrayList<>();
    private final Map<Long, Map<String, Object>> snapshots = new LinkedHashMap<>();
    private boolean bound;
    private String actorId;
    private final Set<Long> relocationIds = new LinkedHashSet<>();
    public StorageResponse recipient, control;
    public ResourceResponse resource, sibling;
    public String unit;
    public final String marker = "IP" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);

    public InvoiceImportFixture(TestContext context, ApiExecutor api) {
        this.context = context; this.api = api;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        users = new UserFixture(context, api);
        inventory = new InventoryFixture(context, api);
    }

    @Step("Arrange: власні parent/recipient/control локації та два ресурси")
    public void arrange() {
        arrange(false);
    }

    public void arrangeService() {
        arrange(true);
    }

    private void arrange(boolean service) {
        long root = location(storages.createRootStorage("invoice-import-parent")).getId();
        recipient = location(service ? storages.createStorage(
                com.erp.data.factories.storage.StorageDataFactory.childStorage(root, "invoice-import-service")
                        .features(Set.of(LocationFeature.SERVICE, LocationFeature.RELOCATIONS)).build())
                : storages.createChildStorage(root, "invoice-import-recipient"));
        control = location(storages.createExternalChildStorage(root, "invoice-import-control"));
        resources.fetchSharedUnit(0);
        resources.fetchSharedResourceCategory();
        resource = createResource(marker + " Alpha");
        sibling = createResource(marker + " Sibling");
        unit = resource.getUnit().getShortName();
        assertUnchanged();
    }

    private StorageResponse location(StorageResponse value) { locationIds.add(value.getId()); return value; }
    public long createInvoiceService() {
        return location(storages.createStorage(com.erp.data.factories.storage.StorageDataFactory
                .childStorage(control.getParent().getId(), "invoice-import-issuing-service")
                .features(Set.of(LocationFeature.SERVICE, LocationFeature.RELOCATIONS)).build())).getId();
    }

    @Step("Create another isolated supplier under the scenario parent, tracked for cleanup")
    public StorageResponse createSupplier() {
        return location(storages.createExternalChildStorage(control.getParent().getId(), "invoice-import-other-supplier"));
    }
    @Step("Create isolated resource with tracked catalogue snapshot and cleanup")
    public ResourceResponse createResource(String name) {
        var request = ResourceDataFactory.uniqueResource("invoice-import-",
                context.get(ContextKey.SHARED_UNIT_ID), context.get(ContextKey.SHARED_RESOURCE_CATEGORY_ID))
                .toBuilder().name(name).build();
        var response = api.execute(ApiEndpointDefinition.RESOURCE_CREATE, UserRole.ADMIN, request);
        assertThat(response.statusCode()).isEqualTo(200);
        var value = response.as(ResourceResponse.class);
        createdResources.add(value);
        snapshots.put(value.getId(), rawResource(value.getId()));
        return value;
    }

    @Step("Create isolated location head with rights only to the recipient")
    public void bindOwner(PlaywrightSessionProvider playwright) {
        var actor = users.createBusinessActor(playwright, BusinessRole.BUSINESS_UNIT_OWNER, List.of(recipient));
        actorId = actor.userId();
        api.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, actor.username(), actor.password());
        bound = true;
        var me = users.getMe(UserRole.DYNAMIC_LOCATION_OWNER);
        assertThat(me.getIsAdmin()).isFalse();
        assertThat(me.getAllowedStorageIds()).contains(recipient.getId()).doesNotContain(control.getId());
    }

    /** Same seven-column template as the frontend's supported invoice table; real XLS/XLSX bytes. */
    public byte[] workbook(boolean xls, boolean partial) {
        return workbook(xls, partial, resource.getName());
    }
    public byte[] workbook(boolean xls, boolean partial, String rawName) {
        try (Workbook book = xls ? new HSSFWorkbook() : new XSSFWorkbook(); var out = new ByteArrayOutputStream()) {
            var sheet = book.createSheet("Накладна");
            row(sheet, 0, "Накладна № " + marker + " від 05.11.2026");
            row(sheet, 1, "Постачальник", "Тестовий постачальник");
            row(sheet, 2, "Одержувач", "Тестовий отримувач");
            row(sheet, 4, "№", "Артикул", "Найменування", "Од.", "К-сть", "Ціна", "Сума");
            row(sheet, 5, 1, marker + "-A", rawName, unit, "1 234,5", "2,50", "3 086,25");
            if (partial) {
                row(sheet, 6, 2, marker + "-X", "ZXQ" + marker, unit, "не число", 2, 4);
                row(sheet, 7, 3, marker + "-U", "ZZ" + UUID.randomUUID().toString().replace("-", ""), unit, 2, 3, 6);
            }
            row(sheet, partial ? 8 : 6, "Всього", "", "", "", "", "", "3086,25");
            book.write(out); return out.toByteArray();
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }

    public byte[] unknownTemplate() {
        try (var book=new XSSFWorkbook(); var out=new ByteArrayOutputStream()) {
            var sheet=book.createSheet(); row(sheet,0,"Невідомий шаблон",marker); row(sheet,1,"довільний текст");
            book.write(out); return out.toByteArray();
        } catch(IOException e) { throw new UncheckedIOException(e); }
    }

    public ResourceReconciliationRequest mapping(String externalId, long resourceId) {
        return ResourceReconciliationRequest.builder().source("ACCOUNTING").externalId(externalId)
                .externalName(marker+" external").resourceIds(List.of(resourceId)).build();
    }
    public List<Map<String,Object>> mappings(long resourceId) {
        var response=api.execute(ApiEndpointDefinition.RESOURCE_RECONCILIATION_GET_FOR_RESOURCE,
                UserRole.ADMIN,null,resourceId,"ACCOUNTING");
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("");
    }
    public void trackRelocation(long id) { relocationIds.add(id); }
    public double stock(long locationId,long resourceId) { return inventory.getResourceStock(locationId,resourceId,UserRole.ADMIN); }
    public Map<String,Object> savedRelocation(long id) {
        var result=api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE,UserRole.ADMIN,
                Map.of("receiverIds",recipient.getId(),"size",50));
        assertThat(result.statusCode()).isEqualTo(200);
        List<Map<String,Object>> rows=result.jsonPath().getList("content");
        return rows.stream().filter(r -> ((Number)r.get("id")).longValue()==id).findFirst().orElseThrow();
    }

    private static void row(org.apache.poi.ss.usermodel.Sheet sheet, int index, Object... values) {
        var row = sheet.createRow(index);
        for (int i=0; i<values.length; i++) {
            var cell = row.createCell(i);
            if (values[i] instanceof Number n) cell.setCellValue(n.doubleValue());
            else cell.setCellValue(String.valueOf(values[i]));
        }
    }

    @Step("GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки")
    public void assertUnchanged() {
        assertUnchanged(snapshots);
    }

    public void assertUnchanged(Map<Long, Map<String, Object>> baseline) {
        baseline.forEach((id, before) -> assertThat(rawResource(id)).as("catalogue %s unchanged", id).isEqualTo(before));
        assertNoStockOrRelocations();
    }

    @Step("Звірити каталог після збереження бухгалтерських відповідностей")
    public Map<Long, Map<String, Object>> snapshotWithAccountingMappings(
            Map<Long, List<Map<String, Object>>> mappingsByResource) {
        assertThat(snapshots.keySet()).containsAll(mappingsByResource.keySet());
        Map<Long, Map<String, Object>> actualSnapshots = new LinkedHashMap<>();
        snapshots.forEach((id, before) -> {
            var actual = rawResource(id);
            var expected = new LinkedHashMap<>(before);
            var mappings = mappingsByResource.get(id);
            if (mappings != null) {
                var aliases = mappings.stream().map(mapping -> Map.of(
                        "id", mapping.get("id"), "externalId", mapping.get("externalId"),
                        "externalName", mapping.get("externalName"))).toList();
                var actualAliases = actual.get("accountingReconciliations");
                assertThat(actualAliases).as("Verified catalogue aliases for %s", id)
                        .asInstanceOf(list(Map.class)).containsExactlyInAnyOrderElementsOf(aliases);
                expected.put("accountingReconciliations", actualAliases);
            }
            assertThat(actual).as("Catalogue %s after saving the expected aliases", id).isEqualTo(expected);
            actualSnapshots.put(id, actual);
        });
        assertNoStockOrRelocations();
        return actualSnapshots;
    }

    private void assertNoStockOrRelocations() {
        for (StorageResponse storage : List.of(recipient, control)) {
            for (ResourceResponse value : createdResources)
                assertThat(inventory.getResourceStock(storage.getId(), value.getId(), UserRole.ADMIN)).isZero();
            var result = api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, UserRole.ADMIN,
                    Map.of("receiverIds", storage.getId(), "size", 50));
            assertThat(result.statusCode()).isEqualTo(200);
            assertThat(result.jsonPath().getList("content")).isEmpty();
        }
    }

    private Map<String, Object> rawResource(long id) {
        var response = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, null, id);
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getMap("");
    }

    @Step("Cleanup: deactivate only tracked users/resources/locations and GET active=false")
    public void cleanup() {
        List<Throwable> errors = new ArrayList<>();
        if (bound) attempt(errors, () -> api.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER));
        attempt(errors, users::deactivateTrackedUsers);
        if (actorId!=null) attempt(errors, () -> {
            assertThat(users.getUser(UserRole.ADMIN,actorId).isEnabled()).isFalse();
            Allure.addAttachment("Cleanup actor "+actorId,"enabled=false");
        });
        // The current receive form can atomically create an invoice. Release its matches before deleting
        // the owned receipt; otherwise cleanup fails after an assertion such as a missing original file.
        Set<Long> linkedInvoices = new LinkedHashSet<>();
        for(long relocation:relocationIds) attempt(errors, () -> {
            var docs=api.execute(ApiEndpointDefinition.SUPPLIER_RECEIPT_DOCUMENTS,UserRole.ADMIN,null,relocation);
            assertThat(docs.statusCode()).isEqualTo(200);
            List<Map<String,Object>> links=docs.jsonPath().getList("summary.links");
            for(var link:links) linkedInvoices.add(((Number)link.get("invoiceId")).longValue());
        });
        for(long invoice:linkedInvoices) attempt(errors, () -> {
            var saved=api.execute(ApiEndpointDefinition.SUPPLIER_INVOICE_GET,UserRole.ADMIN,null,invoice);
            assertThat(saved.statusCode()).isEqualTo(200);
            assertThat(saved.jsonPath().getString("number")).startsWith(marker);
            assertThat(saved.jsonPath().getLong("supplier.id")).isEqualTo(control.getId());
            String status=saved.jsonPath().getString("status");
            if("CLOSED".equals(status)) assertThat(api.execute(ApiEndpointDefinition.SUPPLIER_INVOICE_REOPEN,
                    UserRole.ADMIN,Map.of("reason",marker+" cleanup"),invoice).statusCode()).isBetween(200,299);
            if(!"CANCELLED".equals(status)) assertThat(api.execute(ApiEndpointDefinition.SUPPLIER_INVOICE_CANCEL,
                    UserRole.ADMIN,null,invoice).statusCode()).isBetween(200,299);
            var back=api.execute(ApiEndpointDefinition.SUPPLIER_INVOICE_GET,UserRole.ADMIN,null,invoice);
            assertThat(back.statusCode()).isEqualTo(200);
            assertThat(back.jsonPath().getString("status")).isEqualTo("CANCELLED");
            assertThat(back.jsonPath().getDouble("matched")).isZero();
        });
        for(long id:relocationIds) attempt(errors, () -> {
            assertThat(api.executeRelocationDelete(id,recipient.getId(),UserRole.ADMIN).statusCode()).isBetween(200,299);
        });
        for(var value:createdResources) attempt(errors, () -> {
            for(var mapping:mappings(value.getId())) {
                // The resource is owned by this scenario, including mappings created in the UI or a failed race.
                long id=((Number)mapping.get("id")).longValue();
                assertThat(api.execute(ApiEndpointDefinition.RESOURCE_RECONCILIATION_DELETE_BY_ID,UserRole.ADMIN,null,id).statusCode()).isBetween(200,299);
            }
            assertThat(mappings(value.getId())).isEmpty();
        });
        if(recipient!=null && !relocationIds.isEmpty()) attempt(errors,this::assertUnchanged);
        for (var value : createdResources) attempt(errors, () -> {
            assertThat(resources.deactivate(UserRole.ADMIN, value.getId()).statusCode()).isBetween(200, 299);
            assertThat(resources.getById(UserRole.ADMIN, value.getId()).getActive()).isFalse();
            Allure.addAttachment("Cleanup resource " + value.getId(), "active=false");
        });
        attempt(errors, () -> storages.deactivateTrackedStorages(UserRole.ADMIN));
        for (long id : locationIds) attempt(errors, () -> {
            assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
            Allure.addAttachment("Cleanup storage " + id, "active=false");
        });
        if (!errors.isEmpty()) { var failure = new AssertionError("Invoice import cleanup failed"); errors.forEach(failure::addSuppressed); throw failure; }
    }
    private static void attempt(List<Throwable> errors, Runnable action) { try { action.run(); } catch (Throwable e) { errors.add(e); } }
}
