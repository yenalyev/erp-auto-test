package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.RelocationState;
import com.erp.enums.StorageRelation;
import com.erp.enums.UserRole;
import com.erp.models.request.RelocationInputEditRequest;
import com.erp.models.request.RelocationInputRequest;
import com.erp.models.request.RelocationOutputEditRequest;
import com.erp.models.request.RelocationOutputRequest;
import com.erp.models.query.RelocationJournalQuery;
import com.erp.models.request.RelocationUpdateRequest;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceCategoryResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.SimpleEntityResponse;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.StorageItemBatchResponse;
import com.erp.enums.LocationFeature;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import com.erp.utils.helpers.PollUtils;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
public class RelocationFixture extends BaseFixture {

    private static final double DEFAULT_SEED_STOCK = 200.0;
    private static final String UNKNOWN_ORIGIN_BATCH_NAME = "Партія невідомого походження";

    public RelocationFixture(TestContext testContext, ApiExecutor apiExecutor) {
        super(testContext, apiExecutor);
    }

    @Step("FIXTURE: Підготовка середовища для тестів переміщень")
    public void prepareContext() {
        prepareContext(ConfigProvider.getPrimaryTestLocationId());
    }

    /** Uses an isolated owner location while preserving the default setup for other suites. */
    public void prepareContext(Long primaryTestLocation) {
        if (testContext.get(ContextKey.RELOCATION_RESOURCE_ID) != null) {
            return;
        }
        fetchSharedUnit(3);
        fetchSharedResourceCategory();
        setupSharedResourceList(3);

        Long secondaryTestLocation = ConfigProvider.getSecondaryTestLocationId();
        testContext.set(ContextKey.PRIMARY_TEST_LOCATION_ID, primaryTestLocation);
        testContext.set(ContextKey.SECONDARY_TEST_LOCATION_ID, secondaryTestLocation);

        List<ResourceResponse> resources = testContext.get(ContextKey.SHARED_AVAILABLE_RESOURCES);
        Long resourceId = resources.getFirst().getId();
        testContext.set(ContextKey.RELOCATION_RESOURCE_ID, resourceId);

        Long supplierId = RelocationStockSeeder.resolveSupplierStorageId();
        testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, supplierId);

        Long recipientId = createAutoFinishedRecipientStorageId();
        testContext.set(ContextKey.RELOCATION_UNIT_STORAGE_ID, recipientId);

        ensureStock(primaryTestLocation, resourceId, DEFAULT_SEED_STOCK);
        log.info("Relocation fixture ready: resource={}, supplier={}, externalRecipient={}",
                resourceId, supplierId, recipientId);
    }

    @Step("API: поповнити залишок ресурсу {resourceId} на складі {storageId}")
    public void ensureStock(Long storageId, Long resourceId, double minAmount) {
        ensureStock(storageId, resourceId, minAmount, UserRole.ADMIN);
    }

    @Step("Seed FIFO stock for a test-owned resource at storage {storageId}")
    public long createResourceWithStock(String prefix, long storageId, double amount) {
        ResourceFixture resources = new ResourceFixture(testContext, apiExecutor);
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
        long resourceId = resources.createUniqueResource(prefix).getId();
        seedExactStock(storageId, resourceId, amount);
        return resourceId;
    }

    /**
     * Shared-storage pad: receive {@code minAmount - current + 50} so concurrent tests do not
     * drain below {@code minAmount}. Do <b>not</b> use when the test asserts an exact amount —
     * call {@link #seedExactStock} on an isolated location/resource instead.
     */
    @Step("API: поповнити залишок ресурсу {resourceId} на складі {storageId} (роль {role})")
    public void ensureStock(Long storageId, Long resourceId, double minAmount, UserRole role) {
        double current = getResourceStock(storageId, resourceId, role);
        if (current < minAmount) {
            double toSeed = minAmount - current + 50;
            RelocationStockSeeder.receiveFromSupplier(
                    apiExecutor, role, storageId, Map.of(resourceId, toSeed));
        }
        PollUtils.waitUntilTrue(
                () -> getResourceStock(storageId, resourceId, role) >= minAmount,
                15_000,
                "Stock for resource " + resourceId + " on storage " + storageId);
    }

    @Step("API: посіяти рівно {amount} од. ресурсу {resourceId} на складі {storageId}")
    public void seedExactStock(Long storageId, Long resourceId, double amount) {
        seedExactStock(storageId, resourceId, amount, UserRole.ADMIN);
    }

    @Step("API: посіяти рівно {amount} од. ресурсу {resourceId} на складі {storageId} (роль {role})")
    public void seedExactStock(Long storageId, Long resourceId, double amount, UserRole role) {
        double current = getResourceStock(storageId, resourceId, role);
        if (current + 0.01 < amount) {
            RelocationStockSeeder.receiveFromSupplier(
                    apiExecutor, role, storageId, Map.of(resourceId, amount - current));
        }
        PollUtils.waitUntilTrue(
                () -> getResourceStock(storageId, resourceId, role) >= amount,
                15_000,
                "Exact stock for resource " + resourceId + " on storage " + storageId);
    }

    @Step("API: seed batch {batchNumber} на складі {storageId}")
    public void seedBatchOnStorage(Long storageId,
                                 Long resourceId,
                                 double amount,
                                 String batchNumber) {
        seedBatchOnStorage(storageId, resourceId, amount, batchNumber, UserRole.ADMIN);
    }

    @Step("API: seed batch {batchNumber} на складі {storageId} (роль {role})")
    public void seedBatchOnStorage(Long storageId,
                                 Long resourceId,
                                 double amount,
                                 String batchNumber,
                                 UserRole role) {
        Long supplierId = testContext.get(ContextKey.RELOCATION_SUPPLIER_ID);
        if (supplierId == null) {
            supplierId = RelocationStockSeeder.resolveSupplierStorageId();
            testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, supplierId);
        }
        RelocationInputRequest request = RelocationDataFactory.buildReceiveRequest(
                supplierId, storageId, resourceId, amount, batchNumber);
        Response response = apiExecutor.executeRelocationReceive(request, role);
        validateSuccess(response, "Seed batch via receive");
    }

    @Step("API: зовнішнє отримання SUPPLIER→storage, {amount} од., партія {batchNumber}")
    public RelocationResponse createExternalReceive(UserRole role,
                                                    Long recipientId,
                                                    Long resourceId,
                                                    double amount,
                                                    String batchNumber) {
        return createExternalReceive(role, recipientId, resourceId, amount, batchNumber, false);
    }

    public RelocationResponse createExternalReceive(UserRole role,
                                                    Long recipientId,
                                                    Long resourceId,
                                                    double amount,
                                                    String batchNumber,
                                                    boolean isProduced) {
        return createExternalReceive(role, recipientId, resourceId, amount, batchNumber, isProduced,
                LocalDate.now(ZoneOffset.UTC));
    }

    @Step("API: отримання SUPPLIER→storage, {amount} од., партія {batchNumber}, isProduced={isProduced}")
    public RelocationResponse createExternalReceive(UserRole role, Long recipientId, Long resourceId,
                                                     double amount, String batchNumber, boolean isProduced,
                                                     LocalDate date) {
        Long supplierId = testContext.get(ContextKey.RELOCATION_SUPPLIER_ID);
        RelocationInputRequest request = RelocationDataFactory.buildReceiveRequest(
                supplierId, recipientId, resourceId, amount, batchNumber, isProduced).toBuilder().date(date).build();
        Response response = apiExecutor.executeRelocationReceive(request, role);
        validateSuccess(response, "External receive");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RELOCATION_POST_RECEIVE);
        RelocationResponse relocation = response.as(RelocationResponse.class);
        testContext.set(ContextKey.RELOCATION_ID, relocation.getId());
        return relocation;
    }

    /**
     * Повернення від CREW на склад (CPMA-647): {@code POST /relocations/receive}.
     * Для attached CREW бекенд спочатку тягне залишок з FLY_POINT на екіпаж.
     */
    @Step("API: повернення CREW→storage, {amount} од.")
    public RelocationResponse createCrewReceive(UserRole role,
                                                Long crewId,
                                                Long recipientId,
                                                Long resourceId,
                                                double amount) {
        Response response = tryCrewReceive(role, crewId, recipientId, resourceId, amount);
        validateSuccess(response, "Crew receive (return)");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RELOCATION_POST_RECEIVE);
        RelocationResponse relocation = response.as(RelocationResponse.class);
        testContext.set(ContextKey.RELOCATION_ID, relocation.getId());
        return relocation;
    }

    @Step("API: спроба повернення CREW→storage (raw Response)")
    public Response tryCrewReceive(UserRole role,
                                   Long crewId,
                                   Long recipientId,
                                   Long resourceId,
                                   double amount) {
        RelocationInputRequest request = RelocationDataFactory.buildCrewReceiveRequest(
                crewId, recipientId, resourceId, amount);
        return apiExecutor.executeRelocationReceive(request, role);
    }

    @Step("API: видача storage→storage, {amount} од.")
    public RelocationResponse createSend(UserRole role,
                                         Long senderId,
                                         Long recipientId,
                                         Long resourceId,
                                         double amount) {
        return createSendWithDescription(role, senderId, recipientId, resourceId, amount, null);
    }

    @Step("API: видача з маркером у примітках")
    public RelocationResponse createSendWithDescription(UserRole role,
                                                        Long senderId,
                                                        Long recipientId,
                                                        Long resourceId,
                                                        double amount,
                                                        String description) {
        return createSendInternal(role, senderId, recipientId, resourceId, amount, description, false);
    }

    @Step("API: send multi-item relocation {senderId} → {recipientId}")
    public RelocationResponse createSendMultiItem(UserRole role,
                                                  Long senderId,
                                                  Long recipientId,
                                                  List<com.erp.models.request.ResourceUsageRequest> items,
                                                  String description) {
        return createSendMultiItem(role, senderId, recipientId, items, description, LocalDate.now(ZoneOffset.UTC));
    }

    public RelocationResponse createSendMultiItem(UserRole role, Long senderId, Long recipientId,
                                                  List<com.erp.models.request.ResourceUsageRequest> items,
                                                  String description, LocalDate date) {
        RelocationOutputRequest request = RelocationDataFactory.buildSendMultiItem(
                senderId, recipientId, items, description).toBuilder().date(date).build();
        Response response = apiExecutor.execute(ApiEndpointDefinition.RELOCATION_POST_SEND, role, request);
        validateSuccess(response, "Send multi-item relocation");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RELOCATION_POST_SEND);
        RelocationResponse relocation = response.as(RelocationResponse.class);
        testContext.set(ContextKey.RELOCATION_ID, relocation.getId());
        return relocation;
    }

    /**
     * Видача на CREW/FLY_POINT: send → CREATED, потім підтвердження доставки відправником → FINISHED.
     */
    @Step("API: send + finish відправником (CREW/FLY_POINT lifecycle)")
    public RelocationResponse createSendAndFinishBySender(UserRole role,
                                                          Long senderId,
                                                          Long recipientId,
                                                          Long resourceId,
                                                          double amount) {
        RelocationResponse sent = createSend(role, senderId, recipientId, resourceId, amount);
        return resolve(role, sent.getId(), senderId, RelocationState.FINISHED);
    }

    /** Seed crew stock without assuming the sender also has relocation.create on the crew. */
    @Step("API: підготувати залишки екіпажу, підтвердити отримання адміністратором")
    public RelocationResponse seedCrewStock(UserRole sender, Long senderId, Long recipientId,
                                            Long resourceId, double amount) {
        RelocationResponse sent = createSend(sender, senderId, recipientId, resourceId, amount);
        return resolve(UserRole.ADMIN, sent.getId(), recipientId, RelocationState.FINISHED);
    }

    @Step("API: видача з асинхронною генерацією накладної")
    public RelocationResponse createSendWithInvoice(UserRole role,
                                                  Long senderId,
                                                  Long recipientId,
                                                  Long resourceId,
                                                  double amount,
                                                  String description) {
        return createSendInternal(role, senderId, recipientId, resourceId, amount, description, true);
    }

    private RelocationResponse createSendInternal(UserRole role,
                                                  Long senderId,
                                                  Long recipientId,
                                                  Long resourceId,
                                                  double amount,
                                                  String description,
                                                  boolean generateInvoice) {
        RelocationOutputRequest request = description != null
                ? RelocationDataFactory.buildSendRequest(
                senderId, recipientId, resourceId, amount, description)
                : RelocationDataFactory.buildSendRequest(
                senderId, recipientId, resourceId, amount);
        ApiEndpointDefinition endpoint = generateInvoice
                ? ApiEndpointDefinition.RELOCATION_POST_SEND_WITH_INVOICE
                : ApiEndpointDefinition.RELOCATION_POST_SEND;
        Response response = apiExecutor.execute(endpoint, role, request);
        validateSuccess(response, generateInvoice ? "Send relocation with invoice" : "Send relocation");
        SchemaRegistry.validateIfSuccess(response, endpoint);
        RelocationResponse relocation = response.as(RelocationResponse.class);
        testContext.set(ContextKey.RELOCATION_ID, relocation.getId());
        return relocation;
    }

    @Step("API: знайти переміщення «В дорозі» за маркером у примітках")
    public RelocationResponse findInTransitByDescription(UserRole role, Long storageId, String description) {
        Response response = getInTransitJournalResponse(role, storageId);
        validateSuccess(response, "Get in-transit relocations");
        List<RelocationResponse> page = DatabaseIntegrityValidator.extractList(response, RelocationResponse.class);
        return page.stream()
                .filter(r -> r.getDescription() != null && r.getDescription().contains(description))
                .findFirst()
                .orElse(null);
    }

    @Step("API: знайти переміщення «В дорозі» id={relocationId}")
    public RelocationResponse findInTransitById(UserRole role, Long storageId, Long relocationId) {
        return inTransitJournal(role, storageId).stream()
                .filter(r -> relocationId.equals(r.getId()))
                .findFirst()
                .orElse(null);
    }

    @Step("API: знайти переміщення «В дорозі» за назвою обладнання")
    public RelocationResponse findInTransitByEquipmentName(UserRole role, Long storageId, String equipmentName) {
        return inTransitJournal(role, storageId).stream()
                .filter(r -> r.getEquipmentItems() != null && r.getEquipmentItems().stream()
                        .anyMatch(e -> equipmentName.equals(e.getName())))
                .findFirst()
                .orElse(null);
    }

    /**
     * After equipment send, {@code generateEquipmentInvoiceAsync} saves the relocation and bumps
     * {@code @Version}. UI edit send reads version from the journal row — submit before that
     * save finishes (or after a stale 30s GET wait) yields PUT 409.
     */
    @Step("API: дочекатися стабільного version видачі «В дорозі» (після async-накладної)")
    public RelocationResponse waitUntilInTransitReadyForEdit(UserRole role, Long storageId, Long relocationId) {
        return waitUntilInTransitReadyForEdit(
                role, storageId, r -> relocationId.equals(r.getId()), "relocationId=" + relocationId);
    }

    @Step("API: дочекатися стабільного version видачі «В дорозі» за обладнанням")
    public RelocationResponse waitUntilInTransitReadyForEditByEquipment(
            UserRole role, Long storageId, String equipmentName) {
        return waitUntilInTransitReadyForEdit(
                role, storageId,
                r -> r.getEquipmentItems() != null && r.getEquipmentItems().stream()
                        .anyMatch(e -> equipmentName.equals(e.getName())),
                "equipment=" + equipmentName);
    }

    private List<RelocationResponse> inTransitJournal(UserRole role, Long storageId) {
        Response response = getInTransitJournalResponse(role, storageId);
        validateSuccess(response, "Get in-transit relocations");
        return DatabaseIntegrityValidator.extractList(response, RelocationResponse.class);
    }

    private RelocationResponse waitUntilInTransitReadyForEdit(
            UserRole role,
            Long storageId,
            java.util.function.Predicate<RelocationResponse> match,
            String label) {
        RelocationResponse last = null;
        Long lastVersion = null;
        int stableHits = 0;
        long deadline = System.currentTimeMillis() + 20_000;
        while (System.currentTimeMillis() < deadline) {
            last = inTransitJournal(role, storageId).stream()
                    .filter(match)
                    .findFirst()
                    .orElse(null);
            if (last != null) {
                if (last.getInvoiceNumber() != null && !last.getInvoiceNumber().isBlank()) {
                    return last;
                }
                if (java.util.Objects.equals(lastVersion, last.getVersion())) {
                    stableHits++;
                    if (stableHits >= 3) {
                        return last;
                    }
                } else {
                    lastVersion = last.getVersion();
                    stableHits = 0;
                }
            }
            sleep(500);
        }
        if (last != null) {
            return last;
        }
        throw new IllegalStateException("In-transit relocation not found for " + label + " within 20s");
    }

    @Step("API: очікування № накладної у журналі «В дорозі»")
    public RelocationResponse waitForInTransitWithInvoiceNumber(UserRole role,
                                                                Long storageId,
                                                                String description,
                                                                int timeoutSeconds) {
        return waitForJournalWithInvoiceNumber(
                role, storageId, description, timeoutSeconds, this::findInTransitByDescription);
    }

    @Step("API: очікування № накладної у журналі «В дорозі» (до {maxAttempts} спроб)")
    public RelocationResponse waitForInTransitWithInvoiceNumberAttempts(UserRole role,
                                                                        Long storageId,
                                                                        String description,
                                                                        int maxAttempts) {
        return waitForJournalWithInvoiceNumberByAttempts(
                role, storageId, description, maxAttempts, this::findInTransitByDescription);
    }

    @Step("API: знайти запис історії «Видано»/«Отримано» за маркером у примітках")
    public RelocationResponse findHistoryByDescription(UserRole role,
                                                       Long storageId,
                                                       RelocationJournalQuery.Perspective perspective,
                                                       String description) {
        RelocationJournalQuery query = RelocationJournalQuery.builder()
                .storageId(storageId)
                .perspective(perspective)
                .pageSize(100)
                .build();
        Response response = getJournalPageResponse(query, role);
        validateSuccess(response, "Get relocation history (" + perspective + ")");
        List<RelocationResponse> page = DatabaseIntegrityValidator.extractList(response, RelocationResponse.class);
        return page.stream()
                .filter(r -> r.getDescription() != null && r.getDescription().contains(description))
                .findFirst()
                .orElse(null);
    }

    @Step("API: очікування № накладної у вкладці «Видано»")
    public RelocationResponse waitForSentHistoryWithInvoiceNumber(UserRole role,
                                                                  Long storageId,
                                                                  String description,
                                                                  int timeoutSeconds) {
        return waitForJournalWithInvoiceNumber(
                role,
                storageId,
                description,
                timeoutSeconds,
                (r, s, d) -> findHistoryByDescription(r, s, RelocationJournalQuery.Perspective.SENT, d));
    }

    @Step("API: очікування № накладної у вкладці «Видано» (до {maxAttempts} спроб)")
    public RelocationResponse waitForSentHistoryWithInvoiceNumberAttempts(UserRole role,
                                                                          Long storageId,
                                                                          String description,
                                                                          int maxAttempts) {
        return waitForJournalWithInvoiceNumberByAttempts(
                role,
                storageId,
                description,
                maxAttempts,
                (r, s, d) -> findHistoryByDescription(r, s, RelocationJournalQuery.Perspective.SENT, d));
    }

    @Step("API: очікування № накладної у вкладці «Отримано»")
    public RelocationResponse waitForReceivedHistoryWithInvoiceNumber(UserRole role,
                                                                    Long storageId,
                                                                    String description,
                                                                    int timeoutSeconds) {
        return waitForJournalWithInvoiceNumber(
                role,
                storageId,
                description,
                timeoutSeconds,
                (r, s, d) -> findHistoryByDescription(r, s, RelocationJournalQuery.Perspective.RECEIVED, d));
    }

    @Step("API: очікування № накладної у вкладці «Отримано» (до {maxAttempts} спроб)")
    public RelocationResponse waitForReceivedHistoryWithInvoiceNumberAttempts(UserRole role,
                                                                              Long storageId,
                                                                              String description,
                                                                              int maxAttempts) {
        return waitForJournalWithInvoiceNumberByAttempts(
                role,
                storageId,
                description,
                maxAttempts,
                (r, s, d) -> findHistoryByDescription(r, s, RelocationJournalQuery.Perspective.RECEIVED, d));
    }

    private RelocationResponse waitForJournalWithInvoiceNumber(
            UserRole role,
            Long storageId,
            String description,
            int timeoutSeconds,
            JournalLookup lookup) {
        long deadline = System.currentTimeMillis() + timeoutSeconds * 1_000L;
        while (System.currentTimeMillis() < deadline) {
            RelocationResponse relocation = lookup.find(role, storageId, description);
            if (relocation != null
                    && relocation.getInvoiceNumber() != null
                    && !relocation.getInvoiceNumber().isBlank()) {
                return relocation;
            }
            sleep(1_000);
        }
        throw new IllegalStateException(
                "Relocation with invoice number not found for marker '" + description + "' within " + timeoutSeconds + "s");
    }

    private RelocationResponse waitForJournalWithInvoiceNumberByAttempts(
            UserRole role,
            Long storageId,
            String description,
            int maxAttempts,
            JournalLookup lookup) {
        RelocationResponse lastSeen = null;
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            RelocationResponse relocation = lookup.find(role, storageId, description);
            lastSeen = relocation;
            if (relocation != null
                    && relocation.getInvoiceNumber() != null
                    && !relocation.getInvoiceNumber().isBlank()) {
                return relocation;
            }
            if (attempt < maxAttempts) {
                sleep(2_000);
            }
        }
        if (lastSeen == null) {
            throw new IllegalStateException(
                    "Relocation not found in journal for marker '" + description
                            + "' after " + maxAttempts + " attempts (storageId=" + storageId + ")");
        }
        throw new IllegalStateException(
                "Relocation found for marker '" + description
                        + "' but invoiceNumber is still blank after " + maxAttempts
                        + " attempts (relocationId=" + lastSeen.getId() + ")");
    }

    @FunctionalInterface
    private interface JournalLookup {
        RelocationResponse find(UserRole role, Long storageId, String description);
    }

    private Response getInTransitJournalResponse(UserRole role, Long storageId) {
        return apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.RELOCATION_GET_PAGE,
                role,
                Map.of(
                        "page", 0,
                        "size", 100,
                        "sort", "createdAt,desc",
                        "senderIds", storageId,
                        "receiverIds", storageId,
                        "isOr", true,
                        "states", List.of("CREATED", "CANCELLED")));
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for relocation journal", e);
        }
    }

    @Step("API: видача з партією {batchNumber}")
    public RelocationResponse createSendWithBatch(UserRole role,
                                                  Long senderId,
                                                  Long recipientId,
                                                  Long resourceId,
                                                  double amount,
                                                  String batchNumber,
                                                  boolean isProduced) {
        return createSendWithBatch(role, senderId, recipientId, resourceId, amount, batchNumber,
                isProduced, LocalDate.now(ZoneOffset.UTC));
    }

    public RelocationResponse createSendWithBatch(UserRole role, Long senderId, Long recipientId,
                                                  Long resourceId, double amount, String batchNumber,
                                                  boolean isProduced, LocalDate date) {
        java.util.UUID sourceBatchUuid = com.erp.utils.helpers.ProductionStockAssertions.requireBatchUuid(
                apiExecutor, senderId, role, resourceId, batchNumber, isProduced);
        RelocationOutputRequest request = RelocationDataFactory.buildSendWithBatch(
                senderId, recipientId, resourceId, amount, sourceBatchUuid,
                batchNumber, isProduced).toBuilder().date(date).build();
        Response response = apiExecutor.execute(ApiEndpointDefinition.RELOCATION_POST_SEND, role, request);
        validateSuccess(response, "Send with batch");
        return response.as(RelocationResponse.class);
    }

    @Step("FIXTURE: підготувати партію невідомого походження для ресурсу {resourceId} на {recipientId}")
    public StorageItemBatchResponse seedUnknownOriginBatch(long recipientId, long resourceId, double amount) {
        var storages = new StorageFixture(testContext, apiExecutor);
        long sourceId = storages.createRootStorage("unknown-batch-source").getId();
        try {
            new InventoryFixture(testContext, apiExecutor).resetResourceStock(sourceId, resourceId, amount, UserRole.ADMIN);
            var sourceBatches = ProductionStockAssertions.queryBatches(
                    apiExecutor, sourceId, UserRole.ADMIN, resourceId, false, null);
            assertThat(sourceBatches).singleElement().satisfies(batch -> {
                assertThat(batch.getBatchNumber()).isEqualTo(UNKNOWN_ORIGIN_BATCH_NAME);
                assertThat(batch.getAmount()).isEqualTo(amount);
                assertThat(batch.getBatchUuid()).isNotNull();
            });
            var sourceBatch = sourceBatches.getFirst();
            var relocation = createSendWithBatch(UserRole.ADMIN, sourceId, recipientId, resourceId,
                    amount, sourceBatch.getBatchNumber(), false);
            if (relocation.getState() == RelocationState.CREATED) {
                relocation = resolve(UserRole.ADMIN, relocation.getId(), recipientId, RelocationState.FINISHED);
            }
            assertThat(relocation.getState()).isEqualTo(RelocationState.FINISHED);

            var delivered = ProductionStockAssertions.queryBatches(
                    apiExecutor, recipientId, UserRole.ADMIN, resourceId, false, null).stream()
                    .filter(batch -> sourceBatch.getBatchUuid().equals(batch.getBatchUuid())).toList();
            assertThat(delivered).singleElement().satisfies(batch -> {
                assertThat(batch.getBatchNumber()).isEqualTo(UNKNOWN_ORIGIN_BATCH_NAME);
                assertThat(batch.getAmount()).isGreaterThanOrEqualTo(amount);
            });
            return delivered.getFirst();
        } finally {
            assertThat(storages.archiveStorage(UserRole.ADMIN, sourceId)).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, sourceId).getActive()).isFalse();
        }
    }

    @Step("API: видача з кількома партіями (amount={amount})")
    public RelocationResponse createSendWithBatches(UserRole role,
                                                    Long senderId,
                                                    Long recipientId,
                                                    Long resourceId,
                                                    double amount,
                                                    List<com.erp.models.request.RelocationItemBatchRequest> batches) {
        RelocationOutputRequest request = RelocationDataFactory.buildSendWithBatches(
                senderId, recipientId, resourceId, amount, batches);
        Response response = apiExecutor.execute(ApiEndpointDefinition.RELOCATION_POST_SEND, role, request);
        validateSuccess(response, "Send with mixed batches");
        return response.as(RelocationResponse.class);
    }

    @Step("API: resolve relocation {relocationId} → {state}")
    public RelocationResponse resolve(UserRole role,
                                      Long relocationId,
                                      Long storageId,
                                      RelocationState state) {
        return resolve(role, relocationId, storageId, state, "erp-auto-test resolve");
    }

    public RelocationResponse resolve(UserRole role,
                                      Long relocationId,
                                      Long storageId,
                                      RelocationState state,
                                      String description) {
        return resolve(role, relocationId, storageId, state, description,
                state == RelocationState.FINISHED ? LocalDate.now(ZoneId.of("Europe/Kyiv")) : null);
    }

    /** Accept with an explicit receipt date; other state transitions do not carry one. */
    public RelocationResponse resolve(UserRole role,
                                      Long relocationId,
                                      Long storageId,
                                      RelocationState state,
                                      String description,
                                      LocalDate receivedDate) {
        RelocationUpdateRequest request = RelocationUpdateRequest.builder()
                .state(state)
                .description(description)
                .receivedDate(state == RelocationState.FINISHED ? receivedDate : null)
                .build();
        Response response = apiExecutor.executeRelocationResolve(relocationId, storageId, request, role);
        validateSuccess(response, "Resolve relocation");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RELOCATION_PUT_RESOLVE);
        return response.as(RelocationResponse.class);
    }

    @Step("API: редагування зовнішнього receive id={relocationId} роллю {role}")
    public RelocationResponse editExternalReceive(UserRole role,
                                                  Long relocationId,
                                                  Long storageId,
                                                  RelocationInputEditRequest editRequest) {
        Response response = apiExecutor.executeRelocationUpdateReceive(
                relocationId, storageId, editRequest, role);
        validateSuccess(response, "Edit external receive");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RELOCATION_PUT_UPDATE_RECEIVE);
        return response.as(RelocationResponse.class);
    }

    @Step("API: редагування send id={relocationId}")
    public RelocationResponse editSend(UserRole role,
                                       Long relocationId,
                                       Long storageId,
                                       RelocationOutputEditRequest editRequest) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.RELOCATION_PUT_UPDATE_SEND,
                role, editRequest, relocationId, storageId);
        validateSuccess(response, "Edit send");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RELOCATION_PUT_UPDATE_SEND);
        return response.as(RelocationResponse.class);
    }

    @Step("API: видалення relocation id={relocationId} роллю {role}")
    public void deleteRelocation(UserRole role, Long relocationId, Long storageId) {
        Response response = deleteRelocationRaw(role, relocationId, storageId);
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new RuntimeException("Delete relocation failed: " + response.statusCode()
                    + " " + response.getBody().asString());
        }
    }

    public Response deleteRelocationRaw(UserRole role, Long relocationId, Long storageId) {
        return apiExecutor.executeRelocationDelete(relocationId, storageId, role);
    }

    public Response sendRaw(UserRole role, RelocationOutputRequest request) {
        return apiExecutor.execute(ApiEndpointDefinition.RELOCATION_POST_SEND, role, request);
    }

    public Response resolveRaw(UserRole role,
                               Long relocationId,
                               Long storageId,
                               RelocationState state) {
        RelocationUpdateRequest request = RelocationUpdateRequest.builder()
                .state(state)
                .description("erp-auto-test resolve")
                .receivedDate(state == RelocationState.FINISHED
                        ? LocalDate.now(ZoneId.of("Europe/Kyiv")) : null)
                .build();
        return apiExecutor.executeRelocationResolve(relocationId, storageId, request, role);
    }

    public Response editSendRaw(UserRole role,
                                Long relocationId,
                                Long storageId,
                                RelocationOutputEditRequest editRequest) {
        return apiExecutor.execute(
                ApiEndpointDefinition.RELOCATION_PUT_UPDATE_SEND,
                role, editRequest, relocationId, storageId);
    }

    public Response editReceiveRaw(UserRole role,
                                   Long relocationId,
                                   Long storageId,
                                   RelocationInputEditRequest editRequest) {
        return apiExecutor.executeRelocationUpdateReceive(
                relocationId, storageId, editRequest, role);
    }

    @Step("API: CANCELLED → RETURNED lifecycle")
    public RelocationResponse cancelThenReturn(UserRole senderRole,
                                               UserRole recipientRole,
                                               Long senderId,
                                               Long recipientId,
                                               Long resourceId,
                                               double amount) {
        RelocationResponse sent = createSend(senderRole, senderId, recipientId, resourceId, amount);
        resolve(recipientRole, sent.getId(), recipientId, RelocationState.CANCELLED);
        return resolve(senderRole, sent.getId(), senderId, RelocationState.RETURNED);
    }

    public List<Long> listSupplierIds(UserRole role) {
        Response response = apiExecutor.execute(ApiEndpointDefinition.STORAGE_GET_SUPPLIER, role);
        validateSuccess(response, "List active suppliers");
        List<SimpleEntityResponse> storages = DatabaseIntegrityValidator.extractList(response, SimpleEntityResponse.class);
        return storages.stream()
                .filter(s -> s != null && s.getId() != null)
                .map(SimpleEntityResponse::getId)
                .toList();
    }

    public Long getSharedCategoryId() {
        return testContext.get(ContextKey.SHARED_RESOURCE_CATEGORY_ID);
    }

    public String getSharedCategoryName() {
        Long categoryId = getSharedCategoryId();
        Response response = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_GET_ALL, UserRole.ADMIN);
        List<ResourceCategoryResponse> categories =
                DatabaseIntegrityValidator.extractList(response, ResourceCategoryResponse.class);
        return categories.stream()
                .filter(c -> categoryId.equals(c.getId()))
                .map(ResourceCategoryResponse::getName)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Category not found for id=" + categoryId));
    }

    @Step("API: GET totalElements журналу переміщень")
    public long getJournalTotalElements(RelocationJournalQuery query, UserRole role) {
        Response response = getJournalPageResponse(query, role);
        validateSuccess(response, "Get relocation journal total elements");
        return DatabaseIntegrityValidator.extractPageTotalElements(response);
    }

    @Step("API: GET журнал переміщень (сторінка {query.page}, size={query.pageSize})")
    public List<RelocationResponse> getJournalPage(RelocationJournalQuery query, UserRole role) {
        Response response = getJournalPageResponse(query, role);
        validateSuccess(response, "Get relocation journal page");
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RELOCATION_GET_PAGE);
        return DatabaseIntegrityValidator.extractList(response, RelocationResponse.class);
    }

    public Response getJournalPageResponse(RelocationJournalQuery query, UserRole role) {
        return apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.RELOCATION_GET_PAGE,
                role,
                query.toQueryParams());
    }

    public Long secondResourceId() {
        List<ResourceResponse> resources = testContext.get(ContextKey.SHARED_AVAILABLE_RESOURCES);
        if (resources == null || resources.size() < 2) {
            throw new IllegalStateException("Need at least 2 shared resources for multi-item tests");
        }
        return resources.get(1).getId();
    }

    public double getResourceStock(Long storageId, Long resourceId, UserRole role) {
        return com.erp.utils.helpers.ProductionStockAssertions.resourceStockExact(
                apiExecutor, storageId, role, resourceId);
    }

    @Step("Створити зовнішнього отримувача для автоматично завершених переміщень")
    public Long createAutoFinishedRecipientStorageId() {
        StorageResponse recipient = new StorageFixture(testContext, apiExecutor).createStorage(
                StorageDataFactory.externalStorage(ConfigProvider.getPrimaryTestLocationId(), "rel-recipient-")
                        .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT))
                        .build());
        if (!StorageRelation.EXTERNAL.name().equals(recipient.getRelation())
                || recipient.getFeatures() == null
                || !recipient.getFeatures().containsAll(
                        Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT))) {
            throw new IllegalStateException("Created relocation recipient lacks required capabilities: "
                    + recipient.getId());
        }
        return recipient.getId();
    }

    public Set<Long> trackedResource(Long resourceId) {
        return Set.of(resourceId);
    }
}
