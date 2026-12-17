package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient.UploadFile;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.defect.DefectDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.query.DefectQuery;
import com.erp.models.request.DefectRequest;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.nio.charset.StandardCharsets;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Owns all locations, stock and defects, including unexpected successful negative requests. */
public class DefectAttachmentFixture extends BaseFixture {
    public static final int MB = 1024 * 1024;
    public final String marker = "def-att-" + UUID.randomUUID().toString().substring(0, 8);
    public final StorageFixture storages;
    private final ResourceFixture resources;
    private final InventoryFixture inventory;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final Set<Long> defects = new LinkedHashSet<>();
    public StorageResponse location, control;
    public ResourceResponse resource;

    public DefectAttachmentFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
    }

    @Step("Підготувати власні parent, production і контрольну локації та ресурс")
    public void prepare() {
        var parent = storages.createRootStorage(marker + "-parent"); locations.add(parent);
        location = storages.createProductionStorage(parent.getId(), marker); locations.add(location);
        control = storages.createProductionStorage(parent.getId(), marker + "-control"); locations.add(control);
        resources.fetchSharedUnit(1); resources.fetchSharedResourceCategory();
        resource = resources.createUniqueResource(marker);
        inventory.resetResourceStock(location.getId(), resource.getId(), 100, UserRole.ADMIN);
        inventory.resetResourceStock(control.getId(), resource.getId(), 7, UserRole.ADMIN);
    }

    public DefectRequest request() {
        return DefectDataFactory.buildStorageFifoDefect(location.getId(), resource.getId(), 1)
                .toBuilder().description(marker).build();
    }

    @Step("Multipart request + повторне читання створеного браку")
    public Response save(Long id, DefectRequest request, List<UploadFile> files) {
        var response = apiExecutor.executeDefectAttachments(id, request, UserRole.ADMIN, files);
        if (id == null && response.statusCode() >= 200 && response.statusCode() < 300) {
            synchronized (defects) { defects.add(response.jsonPath().getLong("id")); }
        }
        return response;
    }

    public long create(List<UploadFile> files) {
        var response = save(null, request(), files);
        assertThat(response.statusCode()).as("Create: %s", response.asString()).isIn(200, 201);
        return response.jsonPath().getLong("id");
    }

    public Response get(long id) {
        var response = apiExecutor.execute(ApiEndpointDefinition.DEFECT_GET_BY_ID, UserRole.ADMIN,
                null, id, location.getId());
        assertThat(response.statusCode()).isEqualTo(200);
        return response;
    }

    public List<Map<String, Object>> attachments(long id) {
        var files = get(id).jsonPath().<Map<String, Object>>getList("attachments");
        assertThat(files).as("Persisted attachment list").isNotNull();
        return files;
    }

    public Set<Long> ids() {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.DEFECT_GET_PAGE,
                UserRole.ADMIN, DefectQuery.builder().storageId(location.getId()).pageSize(500)
                        .build().toListQueryParams());
        assertThat(response.statusCode()).isEqualTo(200);
        Set<Long> ids = new LinkedHashSet<>();
        for (Number id : response.jsonPath().<Number>getList("content.id")) ids.add(id.longValue());
        return ids;
    }

    public String stock(long locationId) {
        var response = apiExecutor.execute(ApiEndpointDefinition.STORAGE_INVENTORY_GET, UserRole.ADMIN,
                String.valueOf(locationId));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.asString();
    }

    /** Successful metadata edits may tick row versions; physical quantities must stay identical. */
    public List<Map<String, Object>> stockAmounts(long locationId) {
        List<Map<String, Object>> items = io.restassured.path.json.JsonPath.from(stock(locationId)).getList("content");
        return items.stream().map(item -> {
            Map<String, Object> values = new TreeMap<>(item);
            values.remove("version");
            return values;
        }).toList();
    }

    public byte[] download(long id, Map<String, Object> file) {
        String url = file.get("url").toString();
        String name = url.substring(url.lastIndexOf('/') + 1);
        var response = apiExecutor.execute(ApiEndpointDefinition.DEFECT_ATTACHMENT_GET,
                UserRole.ADMIN, null, id, name);
        assertThat(response.statusCode()).isEqualTo(200);
        return response.asByteArray();
    }

    public static UploadFile pdf(String name, int bytes) {
        byte[] content = new byte[Math.max(bytes, 64)];
        Arrays.fill(content, (byte) ' ');
        byte[] header = "%PDF-1.4\n1 0 obj<</Type/Catalog>>endobj\n%%EOF\n".getBytes(StandardCharsets.US_ASCII);
        System.arraycopy(header, 0, content, 0, header.length);
        return new UploadFile(name, "application/pdf", content);
    }

    public static List<UploadFile> files(int count) {
        return java.util.stream.IntStream.range(0, count).mapToObj(i -> pdf("акт-" + i + ".pdf", 128 + i)).toList();
    }

    public static UploadFile xlsx(String name) {
        try (var bytes = new java.io.ByteArrayOutputStream();
             var workbook = new org.apache.poi.xssf.usermodel.XSSFWorkbook()) {
            workbook.createSheet("Measurements").createRow(0).createCell(0).setCellValue("defect attachment");
            workbook.write(bytes);
            return new UploadFile(name, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", bytes.toByteArray());
        } catch (java.io.IOException e) { throw new java.io.UncheckedIOException(e); }
    }

    public record LegacyAttachment(long id, long storageId, String resourceName, String filename,
                                   String createdAt, String updatedAt, String migrationInstalledOn) {}

    @Step("Read-only: знайти незмінений після V252 запис зі старим attachment і перевірити перенесення JSON")
    public LegacyAttachment discoverLegacyAttachment() {
        var db = new com.erp.utils.helpers.DatabaseHelper();
        try {
            var connection = db.getConnection(); connection.setReadOnly(true);
            try (var statement = connection.createStatement()) {
                statement.setQueryTimeout(15);
                try (var rows = statement.executeQuery("""
                        SELECT d.id,d.storage_id,r.name,d.created_at,d.updated_at,h.installed_on,
                               d.attachment::text,d.attachments::text
                        FROM defect d JOIN resource r ON r.id=d.resource_id
                        JOIN storage s ON s.id=d.storage_id
                        CROSS JOIN flyway_schema_history h
                        WHERE h.version='252' AND h.success=true AND d.attachment IS NOT NULL
                          AND s.is_active=true AND d.created_at<h.installed_on AND d.updated_at<h.installed_on
                        ORDER BY d.id DESC LIMIT 1
                        """)) {
                    assertThat(rows.next()).as("A real unchanged pre-V252 attachment must be available").isTrue();
                    var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
                    var old = mapper.readTree(rows.getString(7));
                    var migrated = mapper.readTree(rows.getString(8));
                    assertThat(migrated.isArray()).isTrue();
                    assertThat(migrated.size()).as("Legacy one-file record").isEqualTo(1);
                    assertThat(migrated.get(0)).as("V252 copied the complete original stored-file object").isEqualTo(old);
                    var result = new LegacyAttachment(rows.getLong(1), rows.getLong(2), rows.getString(3),
                            old.get("filename").asText(), rows.getString(4), rows.getString(5), rows.getString(6));
                    io.qameta.allure.Allure.addAttachment("Pre-migration row and JSON evidence",
                            result + "\nlegacy=" + old + "\nattachments=" + migrated);
                    return result;
                }
            }
        } catch (java.sql.SQLException | java.io.IOException e) {
            throw new IllegalStateException("Read-only legacy attachment discovery failed", e);
        } finally { db.closeConnection(); }
    }

    @Step("Cleanup: усі власні записи браку, запаси й локації; перевірка GET")
    public void cleanup() {
        var errors = new ArrayList<Throwable>();
        // Also finds partial records if an upload failed after the defect was committed.
        if (location != null) attempt(errors, () -> { synchronized (defects) { defects.addAll(ids()); } });
        for (long id : List.copyOf(defects).reversed()) attempt(errors, () -> {
            var response = apiExecutor.execute(ApiEndpointDefinition.DEFECT_DELETE, UserRole.ADMIN,
                    null, id, location.getId());
            assertThat(response.statusCode()).as("Delete owned defect %s", id).isIn(200, 204);
            // Missing-id GET currently returns 500 on dev; a fresh scoped list proves removal.
            assertThat(ids()).as("Deleted owned defect %s absent on repeat GET list", id).doesNotContain(id);
        });
        for (var storage : List.copyOf(locations).reversed()) attempt(errors, () -> {
            inventory.clearStock(storage.getId());
            storages.archiveOwnedEmptyStorage(storage, locations);
        });
        if (resource != null) attempt(errors, () -> {
            var response = resources.deactivate(UserRole.ADMIN, resource.getId());
            // Zero stock rows currently prevent resource archival; keep this visible in evidence.
            io.qameta.allure.Allure.addAttachment("Owned resource cleanup " + resource.getId(), response.asString());
            assertThat(response.statusCode()).as("Archive owned resource").isIn(200, 204);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        });
        if (!errors.isEmpty()) {
            var failure = new IllegalStateException("Attachment fixture cleanup incomplete");
            errors.forEach(failure::addSuppressed); throw failure;
        }
        io.qameta.allure.Allure.addAttachment("Cleanup verified", "Deleted defects: " + defects
                + "\nArchived locations: " + locations.stream().map(StorageResponse::getId).toList()
                + "\nArchived resource: " + (resource == null ? null : resource.getId()));
    }

    private static void attempt(List<Throwable> errors, Runnable action) {
        try { action.run(); } catch (Exception | AssertionError e) { errors.add(e); }
    }
}
