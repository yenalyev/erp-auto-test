package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.StorageTechnologicalMapMode;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.utils.helpers.RelocationStockAssertions;
import io.qameta.allure.Step;
import lombok.Getter;
import org.assertj.core.api.SoftAssertions;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/** Owns every scenario location, including the parent; never seeds a configured owner storage. */
@Getter
public final class ResourceViewerInvoiceFixture {
    private final ApiExecutor api;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final TechnologicalMapFixture maps;
    private final ProductionFixture production;
    private final RelocationFixture relocations;
    private final InventoryFixture inventory;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> ownedResources = new ArrayList<>();
    private final List<RelocationResponse> ownedRelocations = new ArrayList<>();
    private StorageResponse sender;
    private StorageResponse recipient;
    private StorageResponse controlLocation;
    private ResourceResponse ingredient;
    private ResourceResponse product;
    private ResourceResponse unrelated;
    private TechnologicalMapResponse map;
    private RelocationResponse first;
    private RelocationResponse second;
    private RelocationResponse control;

    public ResourceViewerInvoiceFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        production = new ProductionFixture(context, api, UserRole.ADMIN);
        maps = production.getTechMapFixture();
        relocations = new RelocationFixture(context, api);
        inventory = new InventoryFixture(context, api);
    }

    @Step("CPMA-6658: власні локації, BOM 2:1 та три накладні (2, 3, контрольна 1)")
    public void arrange() {
        var parent = own(storages.createRootStorage("rvw-invoice-parent"));
        sender = own(storages.createProductionStorage(parent.getId(), "rvw-invoice-production"));
        recipient = own(storages.createChildStorage(parent.getId(), "rvw-invoice-recipient"));
        controlLocation = own(storages.createChildStorage(parent.getId(), "rvw-invoice-control"));
        resources.fetchSharedUnit(0);
        resources.fetchSharedResourceCategory();
        ingredient = own(resources.createUniqueResourceWithSupplier("RVW-INV-RAW", "rvw-invoice-supplier"));
        product = own(resources.createUniqueResource("RVW-INV-PRODUCT"));
        unrelated = own(resources.createUniqueResource("RVW-INV-UNRELATED"));
        maps.setMode(sender.getId(), StorageTechnologicalMapMode.EDIT_ALLOWED);
        var request = TechnologicalMapDataFactory.createProductionMapWithStorages(
                "RVW-INV-BOM", List.of(new ResourceUsageRequest(ingredient.getId(), 2.0)),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)), Set.of(sender.getId())).build();
        map = maps.createTechMapWithRequest(UserRole.ADMIN, request);
        inventory.resetResourceStock(sender.getId(), ingredient.getId(), 30.0, UserRole.ADMIN);
        var produced = production.createWithUniqueBatch(UserRole.ADMIN, sender.getId(), map, 10.0);
        first = sendInvoice(produced.getBatchNumber(), 2.0, "first");
        second = sendInvoice(produced.getBatchNumber(), 3.0, "second");
        control = sendInvoice(produced.getBatchNumber(), 1.0, "control");
    }

    private RelocationResponse sendInvoice(String batch, double amount, String label) {
        var uuid = ProductionStockAssertions.requireBatchUuid(
                api, sender.getId(), UserRole.ADMIN, product.getId(), batch, true);
        String marker = "rvw-invoice-" + label + "-" + System.nanoTime();
        var request = RelocationDataFactory.buildSendWithBatch(sender.getId(), recipient.getId(),
                product.getId(), amount, uuid, batch, true).toBuilder().description(marker).build();
        var response = api.execute(ApiEndpointDefinition.RELOCATION_POST_SEND_WITH_INVOICE, UserRole.ADMIN, request);
        assertThat(response.statusCode()).as("Send own invoice %s", label).isIn(200, 201);
        ownedRelocations.add(response.as(RelocationResponse.class));
        return relocations.waitForInTransitWithInvoiceNumber(UserRole.ADMIN, sender.getId(), marker, 45);
    }

    public Map<String, Object> query(Long... relocationIds) {
        return new java.util.HashMap<>(Map.of("resourceIds", List.of(ingredient.getId()),
                "relocationIds", List.of(relocationIds), "size", 100));
    }

    @Step("Зберегти залишки власних локацій перед читанням")
    public List<ProductionStockAssertions.StockSnapshot> snapshot() {
        return List.of(sender, recipient, controlLocation).stream().map(location ->
                ProductionStockAssertions.capture(api, location.getId(), UserRole.ADMIN,
                        Set.of(ingredient.getId(), product.getId(), unrelated.getId()), "invoice query")).toList();
    }

    @Step("Пошук/експорт не змінює залишки та контрольне переміщення")
    public void assertUnchanged(List<ProductionStockAssertions.StockSnapshot> before) {
        var after = snapshot();
        for (int i = 0; i < before.size(); i++) {
            for (Long resourceId : List.of(ingredient.getId(), product.getId(), unrelated.getId())) {
                RelocationStockAssertions.assertUnchanged(before.get(i), after.get(i),
                        List.of(sender, recipient, controlLocation).get(i).getId(), resourceId,
                        "read-only invoice decomposition");
            }
        }
        var saved = relocations.findInTransitByDescription(UserRole.ADMIN, sender.getId(), control.getDescription());
        assertThat(saved).usingRecursiveComparison().isEqualTo(control);
    }

    @Step("Cleanup лише власних ID; перевірка архівації повторним GET")
    public void cleanup() {
        SoftAssertions softly = new SoftAssertions();
        for (var relocation : ownedRelocations) {
            softly.assertThatCode(() -> relocations.resolve(UserRole.ADMIN, relocation.getId(),
                    recipient.getId(), RelocationState.FINISHED)).as("Finish own relocation %s", relocation.getId())
                    .doesNotThrowAnyException();
        }
        if (map != null) {
            softly.assertThatCode(() -> maps.deactivateTechMap(UserRole.ADMIN, map.getId(), sender.getId()))
                    .as("Archive own tech map").doesNotThrowAnyException();
        }
        for (var location : locations.reversed()) {
            softly.assertThatCode(() -> {
                assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue();
                assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
                storages.untrackForCleanup(location.getId());
            }).as("Archive own location %s", location.getId()).doesNotThrowAnyException();
        }
        for (var resource : ownedResources) {
            softly.assertThatCode(() -> {
                assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200);
                assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
            }).as("Archive own resource %s", resource.getId()).doesNotThrowAnyException();
        }
        softly.assertAll();
    }

    private StorageResponse own(StorageResponse value) { locations.add(value); return value; }
    private ResourceResponse own(ResourceResponse value) { ownedResources.add(value); return value; }
}
