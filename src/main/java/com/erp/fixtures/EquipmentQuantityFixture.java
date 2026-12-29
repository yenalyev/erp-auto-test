package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.UserRole;
import com.erp.enums.EquipmentProvider;
import com.erp.models.request.EquipmentCategoryRequest;
import com.erp.models.request.EquipmentCreateRequest;
import com.erp.models.request.EquipmentRequest;
import com.erp.models.response.EquipmentCategoryResponse;
import com.erp.models.response.EquipmentModelPageResponse;
import com.erp.models.response.EquipmentModelResponse;
import com.erp.models.response.EquipmentResponse;
import com.erp.models.response.EquipmentSimpleResponse;
import com.erp.models.response.PagedEquipmentResponse;
import com.erp.models.response.PagedRelocationResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

public class EquipmentQuantityFixture extends BaseFixture {
    public final String marker = "eqqty-" + UUID.randomUUID().toString().substring(0, 8);
    private final StorageFixture locations;
    private final EquipmentFixture equipment;
    private final List<Long> locationIds = new ArrayList<>();
    private final java.util.Set<Long> historicalEquipment = new java.util.LinkedHashSet<>();
    private final java.util.Set<Long> historicalRelocations = new java.util.LinkedHashSet<>();
    public Long targetId;
    public Long controlId;
    public Long categoryId;
    public Long supplierId;
    public String supplierName;

    public EquipmentQuantityFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        locations = new StorageFixture(context, executor);
        equipment = new EquipmentFixture(context, executor);
    }

    @Step("Створити власні локації, постачальника і категорію для перевірки кількості")
    public void prepare() {
        Long root = track(locations.createRootStorage(marker + "-root"));
        targetId = track(locations.createChildStorage(root, marker + "-target"));
        controlId = track(locations.createChildStorage(root, marker + "-control"));
        var supplier = locations.createStorage(StorageDataFactory.externalStorage(root, marker + "-supplier").build());
        supplierId = track(supplier);
        supplierName = supplier.getName();
        var response = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_POST_CREATE, UserRole.ADMIN,
                EquipmentCategoryRequest.builder().name(marker).build());
        validateSuccess(response, "Create owned equipment category");
        categoryId = response.as(EquipmentCategoryResponse.class).getId();
        Allure.parameter("fixture", marker);
    }

    private Long track(StorageResponse storage) {
        locationIds.add(storage.getId());
        return storage.getId();
    }

    public EquipmentRequest.EquipmentRequestBuilder item(String suffix) {
        return EquipmentRequest.builder().name(marker + "-" + suffix).categoryId(categoryId)
                .provider(EquipmentProvider.GOVERNMENT)
                .inventoryNumber("").serialNumber("").description(marker + " description");
    }

    public EquipmentCreateRequest request(Long recipient, EquipmentRequest... items) {
        return EquipmentCreateRequest.builder().storageId(recipient).senderStorageId(supplierId)
                .items(List.of(items)).build();
    }

    public Response create(EquipmentCreateRequest request) {
        return apiExecutor.executeEquipmentCreate(request, UserRole.ADMIN);
    }

    /** Settled internal transfers are immutable; retire and retain only these owned history anchors. */
    public void retainHistoricalEquipment(Long id) { historicalEquipment.add(id); }
    public void retainHistoricalRelocation(Long id) { historicalRelocations.add(id); }

    public List<EquipmentSimpleResponse> stock(Long storage) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_GET_PAGE,
                UserRole.ADMIN, Map.of("storageIds", storage, "size", 100));
        validateSuccess(response, "Read equipment on isolated location " + storage);
        return response.as(PagedEquipmentResponse.class).getContent();
    }

    public List<RelocationResponse> receipts(Long storage) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE,
                UserRole.ADMIN, Map.of("receiverIds", storage, "size", 100));
        validateSuccess(response, "Read equipment receipts on isolated location " + storage);
        return response.as(PagedRelocationResponse.class).getContent().stream()
                .filter(row -> row.getEquipmentItems() != null && !row.getEquipmentItems().isEmpty())
                .toList();
    }

    @Step("Звірити результат створення з повторним GET кожної одиниці")
    public List<EquipmentResponse> assertCreated(Response response, EquipmentRequest expected, Long storage, int count) {
        validateSuccess(response, "Create equipment");
        var items = EquipmentFixture.createdEquipment(response);
        assertThat(items).hasSize(count);
        assertThat(items).extracting(EquipmentResponse::getId).doesNotContainNull().doesNotHaveDuplicates();
        for (var summary : items) {
            var read = read(summary.getId());
            validateSuccess(read, "Read created equipment " + summary.getId());
            var item = read.as(EquipmentResponse.class);
            assertThat(item).isEqualTo(summary);
            assertThat(item.getName()).isEqualTo(expected.getName());
            if (expected.getCategoryId() == null) {
                assertThat(item.getCategory()).isNull();
            } else {
                assertThat(item.getCategory().getId()).isEqualTo(expected.getCategoryId());
            }
            assertThat(item.getStorage().getId()).isEqualTo(storage);
            if (expected.getSerialNumber().isEmpty()) {
                assertThat(item.getSerialNumber()).isNullOrEmpty();
            } else {
                assertThat(item.getSerialNumber()).isEqualTo(expected.getSerialNumber());
            }
            assertThat(read.jsonPath().getString("description")).isEqualTo(expected.getDescription());
        }
        return items;
    }

    public void assertGeneratedNumbers(List<EquipmentResponse> items) {
        assertThat(items).extracting(EquipmentResponse::getInventoryNumber)
                .doesNotHaveDuplicates().allSatisfy(number -> assertThat(number).isNotBlank());
    }

    private Response read(Long id) {
        return apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, id);
    }

    private List<EquipmentModelResponse> models() {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_MODELS_GET_PAGE,
                UserRole.ADMIN, Map.of("modelName", marker, "size", 100));
        validateSuccess(response, "Read owned equipment models");
        return response.as(EquipmentModelPageResponse.class).getContent().stream()
                .filter(model -> model.getName().startsWith(marker + "-")).toList();
    }

    @Step("Прибрати власні отримання й перевірити GET обладнання, моделей і локацій")
    public void cleanup() {
        List<AssertionError> errors = new ArrayList<>();
        List<Long> deletedItems = new ArrayList<>();
        for(Long id:historicalEquipment) verifyCleanup(errors,()->{
            if(!"RETIRED".equals(read(id).jsonPath().getString("status"))) {
                var retired=apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_PUT_STATUS,UserRole.ADMIN,
                        Map.of("status","RETIRED","comment",marker+" historical transfer cleanup"),id);
                validateSuccess(retired,"Retire owned historical equipment");
            }
            assertThat(read(id).jsonPath().getString("status")).isEqualTo("RETIRED");
        });
        if (targetId != null && controlId != null && supplierId != null) {
            for (Long storage : List.of(targetId, controlId)) {
                verifyCleanup(errors, () -> {
                    for (var receipt : receipts(storage)) {
                        verifyCleanup(errors, () -> {
                            assertThat(receipt.getEquipmentItems()).allSatisfy(item ->
                                    assertThat(item.getName()).startsWith(marker + "-"));
                            if(receipt.getEquipmentItems().stream().anyMatch(item->historicalEquipment.contains(item.getId()))) {
                                assertThat(receipt.getEquipmentItems()).allSatisfy(item->assertThat(historicalEquipment).contains(item.getId()));
                                // receiverIds includes descendant services: keep only the explicitly tracked
                                // settled transfer or its original supplier receipt, never an unknown row.
                                assertThat(historicalRelocations.contains(receipt.getId())
                                        || (receipt.getSender().getId().equals(supplierId)&&receipt.getRecipient().getId().equals(storage))).isTrue();
                                return;
                            }
                            assertThat(receipt.getSender().getId()).isEqualTo(supplierId);
                            assertThat(receipt.getRecipient().getId()).isEqualTo(storage);
                            equipment.deleteRelocation(UserRole.ADMIN, receipt.getId(), storage);
                            deletedItems.addAll(receipt.getEquipmentItems().stream()
                                    .map(EquipmentSimpleResponse::getId).toList());
                        });
                    }
                    assertThat(stock(storage)).allSatisfy(item->{
                        assertThat(historicalEquipment).contains(item.getId());
                        assertThat(read(item.getId()).jsonPath().getString("status")).isEqualTo("RETIRED");
                    });
                    assertThat(receipts(storage)).allSatisfy(receipt->assertThat(receipt.getEquipmentItems())
                            .allSatisfy(item->assertThat(historicalEquipment).contains(item.getId())));
                });
            }
        }
        for (Long id : deletedItems) {
            verifyCleanup(errors, () -> assertThat(read(id).statusCode()).isEqualTo(404));
        }
        verifyCleanup(errors, () -> {
            var ownedModels = models();
            for (var model : ownedModels) {
                if ("ACTIVE".equals(model.getStatus())) {
                    assertThat(apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_MODEL_ARCHIVE,
                            UserRole.ADMIN, null, model.getId()).statusCode()).isEqualTo(204);
                }
            }
            assertThat(models()).extracting(EquipmentModelResponse::getId)
                    .containsExactlyInAnyOrderElementsOf(ownedModels.stream().map(EquipmentModelResponse::getId).toList());
            assertThat(models()).allSatisfy(model -> {
                assertThat(model.getStatus()).isEqualTo("ARCHIVED");
                assertThat(model.getEquipmentCount()).isZero();
            });
        });
        if (categoryId != null && historicalEquipment.isEmpty()) {
            verifyCleanup(errors, () -> {
                validateSuccess(apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_DELETE,
                        UserRole.ADMIN, null, categoryId), "Delete owned equipment category");
                assertThat(apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_GET_BY_ID,
                        UserRole.ADMIN, null, categoryId).statusCode()).isEqualTo(404);
            });
        }
        if(categoryId!=null&&!historicalEquipment.isEmpty())verifyCleanup(errors,()->{
            var retained=apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_GET_BY_ID,UserRole.ADMIN,null,categoryId);
            validateSuccess(retained,"Retained category anchors immutable transfer history");
            assertThat(retained.jsonPath().getString("name")).isEqualTo(marker);
        });
        verifyCleanup(errors, () -> locations.deactivateTrackedStorages(UserRole.ADMIN));
        for (Long id : locationIds) {
            verifyCleanup(errors, () -> assertThat(locations.getById(UserRole.ADMIN, id).getActive()).isFalse());
        }
        Allure.addAttachment("Equipment quantity cleanup", "marker=" + marker + ", locations=" + locationIds
                + ", deleted equipment=" + deletedItems + ", retained retired history="+historicalEquipment+", errors=" + errors.size());
        if (!errors.isEmpty()) {
            AssertionError failure = new AssertionError("Equipment quantity cleanup failed for " + marker);
            errors.forEach(failure::addSuppressed);
            throw failure;
        }
    }

    private void verifyCleanup(List<AssertionError> errors, Runnable action) {
        try {
            action.run();
        } catch (AssertionError | RuntimeException failure) {
            errors.add(new AssertionError(failure));
        }
    }
}
