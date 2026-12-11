package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.StorageKind;
import com.erp.enums.StorageRelation;
import com.erp.enums.UserRole;
import com.erp.models.request.ManualInvoiceRequest;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.ManualInvoiceResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.PollUtils;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
public final class ManualInvoiceFixture {
    public static final double STOCK = 8.0;
    public static final ZoneId KYIV = ZoneId.of("Europe/Kyiv");

    private final ApiExecutor api;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final RelocationFixture relocations;
    private final List<StorageResponse> ownedLocations = new ArrayList<>();
    private final List<ResourceResponse> ownedResources = new ArrayList<>();
    private final List<Long> receipts = new ArrayList<>();
    private final Map<Long, Long> invoices = new LinkedHashMap<>();
    private StorageResponse storage;
    private StorageResponse control;

    public ManualInvoiceFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        relocations = new RelocationFixture(context, api);
    }

    @Step("Створити ізольовані локації, ресурси й запаси для накладних")
    public void arrange(int resourceCount) {
        var parent = own(storages.createRootStorage("manual-invoice-parent"));
        storage = own(storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName("manual-invoice-enabled"))
                .parentId(parent.getId())
                .kind(StorageKind.LOCATION)
                .relation(StorageRelation.INTERNAL)
                .accessMode(StorageAccessMode.FULL_ACCESS)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.RELOCATION_INVOICES))
                .build()));
        control = own(storages.createChildStorage(parent.getId(), "manual-invoice-control"));
        var supplier = own(storages.createSupplierStorage("manual-invoice-supplier"));
        resources.fetchSharedUnit(0);
        resources.fetchSharedResourceCategory();
        for (int i = 0; i < resourceCount; i++) {
            ownedResources.add(resources.createUniqueResource("manual-invoice-"));
        }
        var items = ownedResources.stream().map(resource -> RelocationDataFactory.usageForExternalBatch(
                resource.getId(), STOCK, RelocationDataFactory.uniqueBatchNumber(), false)).toList();
        var receipt = RelocationDataFactory.buildReceiveRequest(supplier.getId(), storage.getId(), items,
                "erp-auto-test: manual invoice stock");
        Response response = api.executeRelocationReceive(receipt, UserRole.ADMIN);
        assertThat(response.statusCode()).as("Seed isolated stock: %s", response.asString()).isIn(200, 201);
        receipts.add(response.as(RelocationResponse.class).getId());
        PollUtils.waitUntilTrue(() -> ownedResources.stream().allMatch(resource -> stock(resource) == STOCK),
                15_000, "Invoice stock is available");
    }

    private StorageResponse own(StorageResponse value) {
        ownedLocations.add(value);
        return value;
    }

    public StorageResponse storage() { return storage; }

    public StorageResponse control() { return control; }

    @Step("Створити окрему локацію з функцією накладних для перевірки ізоляції")
    public StorageResponse createInvoiceLocation(String prefix) {
        return own(storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(prefix))
                .parentId(storage.getParent().getId())
                .kind(StorageKind.LOCATION).relation(StorageRelation.INTERNAL)
                .accessMode(StorageAccessMode.FULL_ACCESS)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.RELOCATION_INVOICES))
                .build()));
    }

    public List<ResourceResponse> resources() { return List.copyOf(ownedResources); }

    public ManualInvoiceRequest request(String issuer, boolean withReturn, String responsible, double amount) {
        return new ManualInvoiceRequest(storage.getId(), LocalDate.now(KYIV), issuer, withReturn, null, responsible,
                List.of(new ManualInvoiceRequest.Item(ownedResources.getFirst().getId(), BigDecimal.valueOf(amount))));
    }

    @Step("Створити чернетку самостійної накладної")
    public ManualInvoiceResponse create(UserRole role, ManualInvoiceRequest request) {
        Response response = api.execute(MANUAL_INVOICE_CREATE, role, request);
        assertThat(response.statusCode()).as("Create invoice draft: %s", response.asString()).isIn(200, 201);
        long id = response.jsonPath().getLong("id");
        track(id, request.storageId());
        return read(response, MANUAL_INVOICE_CREATE);
    }

    public void track(long invoiceId) {
        track(invoiceId, storage.getId());
    }

    public void track(long invoiceId, long storageId) {
        assertThat(invoiceId).isPositive();
        invoices.put(invoiceId, storageId);
    }

    @Step("Перечитати накладну {id}")
    public ManualInvoiceResponse get(long id) {
        return read(api.execute(MANUAL_INVOICE_GET, UserRole.ADMIN, null, id, storage.getId()), MANUAL_INVOICE_GET);
    }

    public List<Long> journalIds(Map<String, ?> parameters) {
        var query = new HashMap<String, Object>(parameters);
        query.put("parentStorageId", storage.getId());
        Response response = api.executeWithQueryParams(MANUAL_INVOICE_LIST, UserRole.ADMIN, query);
        assertThat(response.statusCode()).as("List invoices: %s", response.asString()).isEqualTo(200);
        return response.jsonPath().getList("content.id", Long.class);
    }

    public ManualInvoiceResponse read(Response response, ApiEndpointDefinition endpoint) {
        assertThat(response.statusCode()).as("%s: %s", endpoint, response.asString()).isIn(200, 201);
        SchemaRegistry.validateIfSuccess(response, endpoint);
        return response.as(ManualInvoiceResponse.class);
    }

    private double stock(ResourceResponse resource) {
        return relocations.getResourceStock(storage.getId(), resource.getId(), UserRole.ADMIN);
    }

    @Step("Звірити залишки видачі й контрольного складу")
    public void assertStockUnchanged() {
        for (var resource : ownedResources) {
            assertThat(stock(resource)).as("Issuing stock: %s", resource.getName()).isEqualTo(STOCK);
            assertThat(relocations.getResourceStock(control.getId(), resource.getId(), UserRole.ADMIN))
                    .as("Control stock: %s", resource.getName()).isZero();
        }
    }

    @Step("Прибрати тестові чернетки, посіви й локації")
    public void cleanup() {
        var cleanup = new org.assertj.core.api.SoftAssertions();
        invoices.forEach((id, storageId) -> cleanup.check(() -> cleanupInvoice(id, storageId)));
        for (long id : receipts) {
            cleanup.check(() -> {
                Response deleted = relocations.deleteRelocationRaw(UserRole.ADMIN, id, storage.getId());
                assertThat(deleted.statusCode()).as("Delete test receipt %s: %s", id, deleted.asString()).isIn(200, 204);
            });
        }
        for (var location : ownedLocations.reversed()) {
            cleanup.check(() -> storages.archiveOwnedEmptyStorage(location, ownedLocations));
        }
        for (var resource : ownedResources) {
            cleanup.check(() -> resources.deactivate(UserRole.ADMIN, resource.getId()));
        }
        cleanup.assertAll();
    }

    private void cleanupInvoice(long id, long storageId) {
        Response current = api.execute(MANUAL_INVOICE_GET, UserRole.ADMIN, null, id, storageId);
        if (current.statusCode() == 404) {
            return;
        }
        if ("GENERATED".equals(read(current, MANUAL_INVOICE_GET).status())) {
            log.info("Keeping generated test document id={} in owned storage id={} for archival", id, storageId);
            return;
        }
        Response deleted = api.execute(MANUAL_INVOICE_DELETE, UserRole.ADMIN, null, id, storageId);
        assertThat(deleted.statusCode()).as("Delete test draft %s: %s", id, deleted.asString()).isIn(200, 204);
        assertThat(api.execute(MANUAL_INVOICE_GET, UserRole.ADMIN, null, id, storageId).statusCode()).isEqualTo(404);
    }
}
