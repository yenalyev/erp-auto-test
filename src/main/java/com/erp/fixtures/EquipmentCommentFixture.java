package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.time.LocalDate;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Owns every location, employee and equipment record used by comment tests. */
public class EquipmentCommentFixture extends BaseFixture {
    private final StorageFixture locations;
    private final EquipmentFixture equipment;
    private final EmployeeFixture employees;
    private final List<Long> locationIds = new ArrayList<>();
    private final List<Long> itemIds = new ArrayList<>(), sends = new ArrayList<>();
    private final Map<Long, Long> receiptsByItem = new HashMap<>();
    private final Set<Long> moved = new HashSet<>();
    private final Set<Long> sendsGeneratingInvoice = new HashSet<>();
    public final String marker = "eqcomment-" + UUID.randomUUID().toString().substring(0, 8);
    public Long source, target, supplier, category, employee;
    public String supplierName, targetName, employeeName;

    public EquipmentCommentFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        locations = new StorageFixture(context, executor);
        equipment = new EquipmentFixture(context, executor);
        employees = new EmployeeFixture(context, executor);
    }

    @Step("Створити власні батьківську, робочі, контрольну локації та постачальника")
    public void prepare() {
        Long root = track(locations.createRootStorage(marker + "-root"));
        source = track(locations.createChildStorage(root, marker + "-source"));
        var destination = locations.createChildStorage(root, marker + "-target");
        target = track(destination); targetName = destination.getName();
        var vendor = locations.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(marker + "-supplier"))
                .kind(StorageKind.LOCATION).relation(StorageRelation.EXTERNAL)
                .accessMode(StorageAccessMode.FULL_ACCESS)
                .features(Set.of(LocationFeature.EQUIPMENT, LocationFeature.RELOCATIONS)).build());
        supplier = track(vendor); supplierName = vendor.getName();
        Response c = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_POST_CREATE, UserRole.ADMIN,
                EquipmentCategoryRequest.builder().name(marker).build());
        validateSuccess(c, "Create owned category");
        category = c.as(EquipmentCategoryResponse.class).getId();
        employeeName = marker + "-employee";
        employee = employees.createEmployee(UserRole.ADMIN, source, employeeName).getId();
    }

    private Long track(StorageResponse storage) { locationIds.add(storage.getId()); return storage.getId(); }

    public EquipmentCreateRequest receiptRequest(String name, String comment) {
        return EquipmentCreateRequest.builder().storageId(source).senderStorageId(supplier)
                .invoiceNumber(marker + "-invoice").description(comment).isPaidByCash(false)
                .items(List.of(EquipmentRequest.builder().name(name).inventoryNumber("INV-" + UUID.randomUUID())
                        .categoryId(category).provider(EquipmentProvider.VOLUNTEER).build())).build();
    }

    @Step("Створити ізольовану одиницю обладнання")
    public EquipmentResponse create(String suffix) { return receive(marker + " " + suffix, null); }

    public EquipmentResponse receive(String name, String comment) {
        Response response = apiExecutor.executeEquipmentCreate(receiptRequest(name, comment), UserRole.ADMIN);
        validateSuccess(response, "Create equipment receipt");
        // This fixture needs the unit and its receipt. The create response schema is covered separately.
        var units = response.as(EquipmentCreateResponse.class).getEquipments();
        assertThat(units).hasSize(1);
        EquipmentResponse item = units.getFirst();
        trackItem(item.getId());
        return item;
    }

    /** Also used immediately after UI creation, before any assertion can fail. */
    public void trackItem(Long id) {
        if (!itemIds.contains(id)) {
            itemIds.add(id);
        }
        receiptsByItem.computeIfAbsent(id, this::findReceipt);
    }

    private Long findReceipt(Long itemId) {
        return equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, source, itemId);
    }

    public RelocationResponse receiptForItem(Long itemId) {
        return equipment.findEquipmentReceive(UserRole.ADMIN, source, itemId);
    }

    @Step("Змінити статус {id} на {status} з коментарем")
    public Response status(Long id, EquipmentStatus status, String comment) {
        return apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_PUT_STATUS, UserRole.ADMIN,
                EquipmentStatusUpdateRequest.builder().status(status).comment(comment).build(), id);
    }

    public EquipmentResponse item(Long id) {
        Response response = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, id);
        validateSuccess(response, "Read equipment"); return response.as(EquipmentResponse.class);
    }

    @Step("Повторно прочитати історію одиниці {id}")
    public List<EquipmentHistoryResponse> history(Long id) {
        Response response = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_UNIT_HISTORY, UserRole.ADMIN, null, id);
        validateSuccess(response, "Read equipment history");
        Allure.addAttachment("Equipment " + id + " history", "application/json", response.asString(), ".json");
        return response.jsonPath().getList(".", EquipmentHistoryResponse.class);
    }

    public Response assign(Long id, String note) {
        return apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_POST_ASSIGNMENT, UserRole.ADMIN,
                EquipmentAssignmentRequest.builder().assigneeId(employee).note(note).build(), id);
    }

    @Step("Прочитати глобальну історію обладнання локації {storageId}")
    public List<EquipmentHistoryResponse> globalHistory(Long storageId) {
        var today = LocalDate.now(java.time.ZoneId.of("Europe/Kyiv"));
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_GET_HISTORY,
                UserRole.ADMIN, Map.of("parentStorageId", storageId,
                        "fromDate", today.minusDays(1).toString(), "toDate", today.plusDays(1).toString()));
        validateSuccess(response, "Read global equipment history");
        Allure.addAttachment("Equipment " + storageId + " global history", "application/json", response.asString(), ".json");
        return response.jsonPath().getList(".", EquipmentHistoryResponse.class);
    }

    public Response returnItem(Long id, String note) {
        return apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_PUT_ASSIGNMENT_RETURN, UserRole.ADMIN,
                note == null || note.isEmpty() ? Map.of() : Map.of("note", note), id);
    }

    public Long send(Long id, String comment) {
        Response response = equipment.sendEquipmentRaw(UserRole.ADMIN, EquipmentRelocationSendRequest.builder()
                .fromStorageId(source).toStorageId(target).equipmentIds(List.of(id))
                .date(LocalDate.now(java.time.ZoneId.of("Europe/Kyiv"))).description(comment).build());
        validateSuccess(response, "Send owned equipment");
        var send = response.as(RelocationResponse.class);
        trackSend(send.getId(), id);
        if (Boolean.TRUE.equals(send.getCanGenerateInvoice())) {
            sendsGeneratingInvoice.add(send.getId());
        }
        return send.getId();
    }

    public void trackSend(Long send, Long item) { if (!sends.contains(send)) sends.add(send); moved.add(item); }

    @Step("Дочекатися актуальної накладної і версії власного передавання {send}")
    public RelocationResponse readSendReadyForReceipt(Long send) {
        return equipment.readEquipmentSendForUpdate(UserRole.ADMIN, source, send,
                sendsGeneratingInvoice.contains(send));
    }

    public void resolve(Long send, String comment) {
        resolve(readSendReadyForReceipt(send), comment);
    }

    private void resolve(RelocationResponse snapshot, String comment) {
        assertThat(snapshot.getState()).as("Equipment send %s is pending receipt", snapshot.getId())
                .isEqualTo(RelocationState.CREATED);
        assertThat(snapshot.getVersion()).as("Current version of equipment send %s", snapshot.getId()).isNotNull();
        Response response = apiExecutor.executeRelocationResolve(snapshot.getId(), target,
                RelocationUpdateRequest.builder().state(RelocationState.FINISHED)
                        .resolutionComment(comment == null || comment.isBlank() ? null : comment)
                        .version(snapshot.getVersion())
                        .receivedDate(LocalDate.now(java.time.ZoneId.of("Europe/Kyiv"))).build(), UserRole.ADMIN);
        validateSuccess(response, "Receive owned equipment");
    }

    @Step("Cleanup власного обладнання, моделей, співробітника та локацій з GET-підтвердженням")
    public void cleanup() {
        List<Throwable> errors = new ArrayList<>();
        // UI can submit while selecting a combobox option; discover owned sends even if the
        // page action throws before its response callback can register the relocation.
        for (Long id : itemIds) attempt(errors, () -> {
            if (item(id).getStatus() == EquipmentStatus.IN_TRANSIT) {
                var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE,
                        UserRole.ADMIN, Map.of("senderIds", source, "size", 100));
                validateSuccess(response, "Find outstanding owned sends");
                response.as(PagedRelocationResponse.class).getContent().stream()
                        .filter(r -> r.getRecipient().getId().equals(target))
                        .filter(r -> r.getEquipmentItems() != null && r.getEquipmentItems().stream().anyMatch(e -> e.getId().equals(id)))
                        .forEach(r -> trackSend(r.getId(), id));
            }
        });
        for (Long send : sends) attempt(errors, () -> {
            // FINISHED is safe to leave as history; only settle an outstanding CREATED send.
            var record = equipment.readEquipmentSend(UserRole.ADMIN, source, send);
            if (record.getState() == RelocationState.CREATED) resolve(record, marker + " cleanup");
        });
        for (Long id : itemIds) attempt(errors, () -> {
            if (item(id).getStatus() == EquipmentStatus.ASSIGNED) validateSuccess(returnItem(id, marker + " cleanup"), "Return cleanup");
            if (item(id).getStatus() != EquipmentStatus.RETIRED)
                validateSuccess(status(id, EquipmentStatus.RETIRED, marker + " cleanup"), "Retire cleanup");
            assertThat(item(id).getStatus()).isEqualTo(EquipmentStatus.RETIRED);
        });
        for (Long id : itemIds) {
            if (!moved.contains(id)) attempt(errors, () -> {
                equipment.deleteRelocation(UserRole.ADMIN, receiptsByItem.computeIfAbsent(id, this::findReceipt), source);
                assertThat(apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID,
                        UserRole.ADMIN, null, id).statusCode()).isEqualTo(404);
            });
        }
        attempt(errors, () -> {
            var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_MODELS_GET_PAGE,
                    UserRole.ADMIN, Map.of("modelName", marker, "size", 100));
            validateSuccess(response, "List owned models");
            for (var model : response.as(EquipmentModelPageResponse.class).getContent()) {
                assertThat(model.getName()).startsWith(marker);
                assertThat(model.getEquipmentCount()).isZero();
                if ("ACTIVE".equals(model.getStatus())) assertThat(apiExecutor.execute(
                        ApiEndpointDefinition.EQUIPMENT_MODEL_ARCHIVE, UserRole.ADMIN, null, model.getId()).statusCode()).isEqualTo(204);
            }
            assertThat(apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_MODELS_GET_PAGE,
                    UserRole.ADMIN, Map.of("modelName", marker, "size", 100)).as(EquipmentModelPageResponse.class)
                    .getContent()).allSatisfy(m -> assertThat(m.getStatus()).isEqualTo("ARCHIVED"));
        });
        if (employee != null) attempt(errors, () -> validateSuccess(employees.deleteRaw(UserRole.ADMIN, employee), "Delete employee"));
        if (category != null && moved.isEmpty()) attempt(errors, () -> validateSuccess(apiExecutor.execute(
                ApiEndpointDefinition.EQUIPMENT_CATEGORY_DELETE, UserRole.ADMIN, null, category), "Delete category"));
        attempt(errors, () -> locations.deactivateTrackedStorages(UserRole.ADMIN));
        for (Long id : locationIds) attempt(errors, () -> assertThat(locations.getById(UserRole.ADMIN, id).getActive()).isFalse());
        Allure.addAttachment("Equipment comments cleanup", "marker=" + marker + "; locations=" + locationIds
                + "; items=" + itemIds + "; historical sends=" + sends + "; errors=" + errors.size());
        if (!errors.isEmpty()) {
            AssertionError failure = new AssertionError("Comment fixture cleanup failed: " + marker);
            errors.forEach(failure::addSuppressed); throw failure;
        }
    }

    private void attempt(List<Throwable> errors, Runnable action) { try { action.run(); } catch (Throwable e) { errors.add(e); } }

    /** Recovery is limited to explicit IDs in a task-owned manifest, verified before mutation. */
    public static void recoverOwnedTransit(TestContext context, ApiExecutor executor, String manifestPath) {
        try {
            var manifest = new com.fasterxml.jackson.databind.ObjectMapper().readTree(new java.io.File(manifestPath));
            if (manifest.isArray()) {
                for (var entry : manifest) recoverEntry(context, executor, entry);
            } else recoverEntry(context, executor, manifest);
        } catch (java.io.IOException e) { throw new IllegalStateException(e); }
    }

    private static void recoverEntry(TestContext context, ApiExecutor executor, com.fasterxml.jackson.databind.JsonNode manifest) {
            assertThat(System.getProperty("env")).isEqualTo("dev");
            String marker = manifest.get("marker").asText();
            assertThat(marker).matches("eqcomment-[0-9a-f]{8}");
            var fixture = new EquipmentCommentFixture(context, executor);
            Long id = manifest.get("equipmentId").asLong();
            assertThat(fixture.item(id).getName()).startsWith(marker + " ");
            for (var node : manifest.get("locations")) {
                Long locationId = node.asLong();
                var location = fixture.locations.getById(UserRole.ADMIN, locationId);
                assertThat(location.getName()).contains(marker);
                if (location.getName().contains("-source")) fixture.source = locationId;
                if (location.getName().contains("-target")) fixture.target = locationId;
                fixture.locationIds.add(locationId);
            }
            assertThat(fixture.source).isNotNull(); assertThat(fixture.target).isNotNull();
            assertThat(fixture.item(id).getStorage().getId()).isIn(fixture.source, fixture.target);
            for (Long locationId : fixture.locationIds)
                if (!fixture.locations.getById(UserRole.ADMIN, locationId).getActive())
                    validateRecovery(fixture.locations.unarchive(UserRole.ADMIN, locationId));
            var sends = executor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE,
                    UserRole.ADMIN, Map.of("senderIds", fixture.source, "size", 100)).as(PagedRelocationResponse.class);
            var send = sends.getContent().stream().filter(r -> r.getRecipient().getId().equals(fixture.target))
                    .filter(r -> r.getEquipmentItems() != null && r.getEquipmentItems().stream().anyMatch(e -> e.getId().equals(id)))
                    .findFirst().orElseThrow();
            if (send.getState() == RelocationState.CREATED) fixture.resolve(send.getId(), marker + " recovery");
            assertThat(fixture.item(id).getStorage().getId()).isEqualTo(fixture.target);
            if (fixture.item(id).getStatus() != EquipmentStatus.RETIRED)
                validateRecovery(fixture.status(id, EquipmentStatus.RETIRED, marker + " recovery"));
            var models = executor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_MODELS_GET_PAGE,
                    UserRole.ADMIN, Map.of("modelName", marker, "size", 100)).as(EquipmentModelPageResponse.class);
            for (var model : models.getContent()) {
                assertThat(model.getName()).startsWith(marker); assertThat(model.getEquipmentCount()).isZero();
                if (model.getStatus().equals("ACTIVE")) assertThat(executor.execute(
                        ApiEndpointDefinition.EQUIPMENT_MODEL_ARCHIVE, UserRole.ADMIN, null, model.getId()).statusCode()).isEqualTo(204);
            }
            for (int index = fixture.locationIds.size() - 1; index >= 0; index--) {
                Long locationId = fixture.locationIds.get(index);
                validateRecovery(fixture.locations.deactivate(UserRole.ADMIN, locationId));
                assertThat(fixture.locations.getById(UserRole.ADMIN, locationId).getActive()).isFalse();
            }
            Allure.addAttachment("Recovered owned equipment transit", manifest.toString() + "; item RETIRED; models archived; locations inactive");
    }

    private static void validateRecovery(Response response) { assertThat(response.statusCode()).isBetween(200, 299); }
}
