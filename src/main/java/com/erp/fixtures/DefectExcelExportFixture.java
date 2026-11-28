package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.defect.DefectDataFactory;
import com.erp.enums.DefectType;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.models.query.DefectQuery;
import com.erp.models.request.DefectRequest;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import io.qameta.allure.Step;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Creates its own storage, resources, stock, relocation and defects. */
public class DefectExcelExportFixture extends BaseFixture {
    private static final double SEED_AMOUNT = 100.0;

    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final InventoryFixture inventory;
    private final RelocationFixture relocations;
    private final List<ResourceResponse> ownedResources = new ArrayList<>();
    private final List<DefectResponse> created = new ArrayList<>();
    private final Map<Long, Long> writeOffs = new LinkedHashMap<>();
    private final Map<Long, StorageResponse> ownedLocations = new LinkedHashMap<>();
    private Long incomingRelocationId;
    public final String marker = "def-xlsx-" + UUID.randomUUID().toString().substring(0, 8);
    public final LocalDate today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
    public final LocalDate start = today.minusDays(3);
    public final LocalDate end = today.minusDays(1);
    public Long storageId, otherStorageId;
    public ResourceResponse alpha, beta;
    public DefectResponse before, first, partial, written, after, elsewhere;

    public DefectExcelExportFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
        relocations = new RelocationFixture(context, executor);
    }

    @Step("Підготувати ізольований брак до, на межах, усередині та після періоду")
    public void prepare() {
        fetchSharedUnit(1);
        fetchSharedResourceCategory();
        Long parent = storages.resolveParentUnit().getId();
        storageId = recordLocation(storages.createProductionStorage(parent, "def-xlsx-"));
        otherStorageId = recordLocation(storages.createProductionStorage(parent, "def-xlsx-other-"));
        alpha = resource(marker + " Альфа-");
        beta = resource(marker + " Бета-");
        receiveOwnedAlpha(parent);
        inventory.resetResourceStock(storageId, beta.getId(), SEED_AMOUNT, UserRole.ADMIN);
        inventory.resetResourceStock(otherStorageId, alpha.getId(), SEED_AMOUNT, UserRole.ADMIN);
        before = create(storageId, alpha, start.minusDays(1), "до", 1.25, null);
        first = create(storageId, alpha, start, "початок", 2.5, null);
        partial = create(storageId, alpha, start.plusDays(1), "часткове списання", 4.5, null);
        written = create(storageId, beta, end, "повне списання", 2, null);
        after = create(storageId, alpha, today, "переміщення після періоду", 3, incomingRelocationId);
        elsewhere = create(otherStorageId, alpha, start.plusDays(1), "інша локація", 7, null);
        writeOff(partial, 1.25);
        writeOff(written, 2);
        partial = get(partial);
        written = get(written);
        assertThat(partial.getAmount()).isEqualByComparingTo("3.25");
        assertThat(written.getAmount()).isZero();
        assertThat(list(storageId)).extracting(DefectResponse::getId)
                .containsExactlyInAnyOrderElementsOf(primary().stream().map(DefectResponse::getId).toList());
    }

    private ResourceResponse resource(String prefix) {
        var result = resources.createUniqueResource(prefix);
        ownedResources.add(result);
        return result;
    }

    private Long recordLocation(StorageResponse location) {
        ownedLocations.put(location.getId(), location);
        return location.getId();
    }

    @Step("Поповнити запас Альфи поверненням із власного екіпажу")
    private void receiveOwnedAlpha(Long parentId) {
        Long unitId = recordLocation(storages.createUnitStorage(parentId, "def-xlsx-unit-"));
        Long crewId = recordLocation(storages.createCrewStorage(unitId, "def-xlsx-crew-"));
        inventory.resetResourceStock(crewId, alpha.getId(), SEED_AMOUNT, UserRole.ADMIN);
        // A crew receipt is AUTO_FINISHED, which permits rollback after deleting the defects.
        var response = relocations.tryCrewReceive(UserRole.ADMIN, crewId, storageId, alpha.getId(), SEED_AMOUNT);
        validateSuccess(response, "Receive the test crew's Alpha stock");
        incomingRelocationId = response.jsonPath().getLong("id");
        assertThat(incomingRelocationId).as("ID for rollback of the crew receipt").isNotNull();
        assertThat(response.as(RelocationResponse.class).getState()).isEqualTo(RelocationState.AUTO_FINISHED);
    }

    public DefectResponse create(Long location, ResourceResponse resource, LocalDate date,
                                 String label, double amount, Long relocationId) {
        var request = DefectRequest.builder().storageId(location).resourceId(resource.getId())
                .date(date).amount(BigDecimal.valueOf(amount)).isProduced(false)
                .type(relocationId == null ? DefectType.STORAGE : DefectType.RELOCATION)
                .relocationId(relocationId).description(marker + " " + label).build();
        var result = new DefectFixture(testContext, apiExecutor).createAs(UserRole.ADMIN, request);
        created.add(result);
        // POST returns resource references with id only on dev; use the owned catalog names.
        return result.toBuilder()
                .resource(SimpleEntityResponse.builder().id(resource.getId()).name(resource.getName()).build())
                .storage(SimpleEntityResponse.builder().id(location).name(ownedLocations.get(location).getName()).build()).build();
    }

    private void writeOff(DefectResponse defect, double amount) {
        var result = new DefectFixture(testContext, apiExecutor).writeOffAs(UserRole.ADMIN,
                DefectDataFactory.buildWriteOffForDefect(defect, defect.getStorage().getId(), amount,
                        marker + " списання"));
        writeOffs.put(result.getId(), defect.getStorage().getId());
    }

    private DefectResponse get(DefectResponse defect) {
        var response = apiExecutor.execute(ApiEndpointDefinition.DEFECT_GET_BY_ID, UserRole.ADMIN, null,
                defect.getId(), defect.getStorage().getId());
        validateSuccess(response, "Read remaining defect after write-off");
        return response.as(DefectResponse.class).toBuilder()
                .resource(defect.getResource()).storage(defect.getStorage()).build();
    }

    public List<DefectResponse> primary() { return List.of(before, first, partial, written, after); }
    public Set<String> resourceNames() { return Set.of(alpha.getName(), beta.getName()); }

    public List<DefectResponse> list(Long location) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.DEFECT_GET_PAGE,
                UserRole.ADMIN, DefectQuery.builder().storageId(location).pageSize(500).build().toListQueryParams());
        validateSuccess(response, "Read all owned defects");
        return DatabaseIntegrityValidator.extractList(response, DefectResponse.class);
    }

    public String snapshot() {
        // Includes complete defect DTOs and raw inventory: export must change neither.
        var result = new ArrayList<Object>();
        for (Long location : List.of(storageId, otherStorageId)) {
            result.add(list(location));
            var response = apiExecutor.execute(ApiEndpointDefinition.STORAGE_INVENTORY_GET,
                    UserRole.ADMIN, location.toString());
            validateSuccess(response, "Read owned inventory before/after export");
            result.add(response.jsonPath().get());
        }
        return result.toString();
    }

    @Step("Прибрати списання, брак, отримання, локації та ресурси цієї фікстури")
    public void cleanup() {
        if (TestArtifactCleanup.shouldSkipApiCleanup()) return;
        List<Throwable> errors = new ArrayList<>();
        for (var entry : writeOffs.entrySet()) attempt(errors, () -> validateSuccess(apiExecutor.execute(
                ApiEndpointDefinition.DEFECT_DELETE_WRITE_OFF, UserRole.ADMIN, null,
                entry.getKey(), entry.getValue()), "Delete owned write-off"));
        for (var defect : created.reversed()) attempt(errors, () -> validateSuccess(apiExecutor.execute(
                ApiEndpointDefinition.DEFECT_DELETE, UserRole.ADMIN, null,
                defect.getId(), defect.getStorage().getId()), "Delete owned defect"));
        if (incomingRelocationId != null) {
            attempt(errors, () -> relocations.deleteRelocation(UserRole.ADMIN, incomingRelocationId, storageId));
        }
        for (var location : List.copyOf(ownedLocations.values()).reversed()) attempt(errors, () -> {
            inventory.clearStock(location.getId());
            storages.archiveOwnedEmptyStorage(location, ownedLocations.values());
        });
        for (var resource : ownedResources) attempt(errors, () -> {
            var response = resources.deactivate(UserRole.ADMIN, resource.getId());
            // Existing ERP limitation: even a zero-valued storage_item blocks deactivation.
            if (response.statusCode() == 400 && response.asString().contains("знаходиться на складі")) {
                org.slf4j.LoggerFactory.getLogger(getClass()).warn(
                        "ERP retained resource {} with zero-stock rows on archived fixture locations", resource.getId());
            } else validateSuccess(response, "Deactivate owned resource");
        });
        if (!errors.isEmpty()) {
            var error = new IllegalStateException("Defect Excel fixture cleanup failed");
            errors.forEach(error::addSuppressed);
            throw error;
        }
    }

    private void attempt(List<Throwable> errors, Runnable action) {
        try { action.run(); } catch (Exception | AssertionError error) { errors.add(error); }
    }
}
