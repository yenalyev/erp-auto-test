package com.erp.tests.functional.resource_viewer;

import com.erp.annotations.DynamicResourceViewer;
import com.erp.annotations.TestCaseId;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.enums.LocationProfile;
import com.erp.enums.RelocationState;
import com.erp.enums.StorageTechnologicalMapMode;
import com.erp.enums.UserRole;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.LocationProfileFixture;
import com.erp.fixtures.ProductionFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.TechnologicalMapFixture;
import com.erp.models.request.RelocationItemBatchRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.request.TechnologicalMapRequest;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.PagedResourceRelocationViewerResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceRelocationSumViewerResponse;
import com.erp.models.response.ResourceRelocationViewerResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.SkipException;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

/**
 * Resource Viewer (wolf) BOM / «декомпозер» — origin + nesting + aggregation.
 * <p>
 * Tracked resource «Alcohol» is synthetic ({@code RVW-ALC-*}); business analogy = спирт у складі.
 */
@Slf4j
@Epic("Resource Viewer")
@Feature("BOM decomposer")
@DynamicResourceViewer
public class ResourceViewerBomApiTest extends BaseFunctionalTest {

    private static final double ALC_PER_UNIT = 2.0;
    private static final double SEMI_PER_PRODUCT = 3.0;
    private static final double SF1_PER_SF2 = 2.0;
    private static final double SF2_PER_PRODUCT = 3.0;
    private static final double PRODUCE_AMOUNT = 5.0;
    private static final double RELOCATE_AMOUNT = 5.0;
    private static final double STOCK_PAD = 200.0;

    private TechnologicalMapFixture techMapFixture;
    private ProductionFixture productionFixture;
    private RelocationFixture relocationFixture;
    private ResourceFixture resourceFixture;
    private InventoryFixture inventoryFixture;
    private LocationProfileFixture locationProfileFixture;
    private StorageFixture storageFixture;

    private Long productionStorageId;
    private Long tsukParentId;
    private Long receiverUnitId;

    private final List<TechnologicalMapResponse> createdMaps = new ArrayList<>();

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    @Step("Підготовка fixtures для Resource Viewer BOM")
    public void setupBomSuite() {
        productionFixture = new ProductionFixture(testContext, apiExecutor);
        techMapFixture = productionFixture.getTechMapFixture();
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        locationProfileFixture = new LocationProfileFixture(testContext, apiExecutor);
        storageFixture = new StorageFixture(testContext, apiExecutor);

        techMapFixture.prepareContext();
        resourceFixture.prepareContext();
        relocationFixture.prepareContext();
        inventoryFixture.prepareContext();

        var productionSet = locationProfileFixture.create(LocationProfile.TSUK_PRODUCTION, 1);
        productionStorageId = productionSet.locations().getFirst().getId();
        tsukParentId = productionSet.parent().getId();
        techMapFixture.setMode(productionStorageId, StorageTechnologicalMapMode.EDIT_ALLOWED);
        SchemaRegistry.logSchemaCoverage();
    }

    @BeforeMethod(alwaysRun = true)
    public void prepareReceiver() {
        // The viewer caches a movement snapshot by receiver, independently of tracked resources.
        // Separate methods create new movements and must not inherit a previous snapshot.
        receiverUnitId = locationProfileFixture.createViewerReceiver().getId();
        log.info("Viewer route: production={} receiver={}", productionStorageId, receiverUnitId);
    }

    @AfterClass(alwaysRun = true)
    public void teardown() {
        for (TechnologicalMapResponse map : createdMaps) {
            try {
                techMapFixture.deactivateTechMap(UserRole.ADMIN, map.getId(), productionStorageId);
            } catch (RuntimeException e) {
                log.warn("Tech map deactivate failed id={}: {}", map.getId(), e.getMessage());
            }
        }
        if (techMapFixture != null && productionStorageId != null) {
            try {
                techMapFixture.setMode(productionStorageId, StorageTechnologicalMapMode.READ_ONLY);
            } catch (RuntimeException e) {
                log.warn("Restore READ_ONLY mode failed for storage {}: {}",
                        productionStorageId, e.getMessage());
            }
        }
        if (storageFixture != null) {
            storageFixture.deactivateTrackedStorages(UserRole.ADMIN);
        }
        if (locationProfileFixture != null) {
            locationProfileFixture.cleanup();
        }
    }

    // ───────────────────────────── Origin ─────────────────────────────

    @Test(priority = 5)
    @TestCaseId("TC-RVW-BOM-037")
    @Story("BOM route eligibility does not depend on location capabilities")
    @Severity(SeverityLevel.BLOCKER)
    @Description("""
            Один продукт і один BOM переміщуються з двох джерел:
            unit-like LOCATION усередині TSUK та warehouse-like LOCATION поза TSUK.
            Journal і sums мають розкласти лише перше переміщення.
            """)
    public void testBomUsesHierarchyBoundaryRegardlessOfLocationCapabilities() {
        String suffix = uniqueSuffix();
        ResourceResponse component = resourceFixture.createUniqueResource("RVW-BOM-HIER-C-" + suffix);
        ResourceResponse product = resourceFixture.createUniqueResource("RVW-BOM-HIER-P-" + suffix);
        TechnologicalMapResponse map = createMap(
                "RVW-BOM-HIER",
                List.of(new ResourceUsageRequest(component.getId(), ALC_PER_UNIT)),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)));

        StorageResponse allowedUnitLikeSource = storageFixture.createStorage(
                StorageDataFactory.childStorage(tsukParentId, "rvw-bom-tsuk-unit-like-")
                        .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.ORDERS))
                        .build());
        StorageResponse outsideWarehouseLikeSource = locationProfileFixture
                .create(LocationProfile.BATTALION_WARENHAUSE_UNIT, 1)
                .locations().getFirst();

        double movedAmount = 4.0;
        ManufacturingItemResponse produced = produce(map, movedAmount * 2);
        for (StorageResponse sender : List.of(allowedUnitLikeSource, outsideWarehouseLikeSource)) {
            RelocationResponse seed = relocationFixture.createSendWithBatch(UserRole.ADMIN,
                    productionStorageId, sender.getId(), product.getId(), movedAmount,
                    produced.getBatchNumber(), true);
            if (seed.getState() == RelocationState.CREATED) {
                relocationFixture.resolve(UserRole.ADMIN, seed.getId(), sender.getId(), RelocationState.FINISHED);
            }
        }
        RelocationResponse allowed = relocationFixture.createSendWithBatch(
                UserRole.ADMIN,
                allowedUnitLikeSource.getId(),
                receiverUnitId,
                product.getId(),
                movedAmount, produced.getBatchNumber(), true);
        RelocationResponse excluded = relocationFixture.createSendWithBatch(
                UserRole.ADMIN,
                outsideWarehouseLikeSource.getId(),
                receiverUnitId,
                product.getId(),
                movedAmount, produced.getBatchNumber(), true);

        List<ResourceRelocationViewerResponse> rows = fetchJournal(List.of(component.getId()));
        assertThat(rows.stream().map(ResourceRelocationViewerResponse::getRelocationId))
                .as("BOM journal uses hierarchy instead of unit-like/warehouse-like capabilities")
                .contains(allowed.getId())
                .doesNotContain(excluded.getId());
        assertThat(totallyUsageOf(findByRelocationId(rows, allowed.getId()), component.getId()))
                .isCloseTo(movedAmount * ALC_PER_UNIT, within(0.001));
        assertAmount(fetchSums(List.of(component.getId())), component.getId(), movedAmount * ALC_PER_UNIT);
    }

    @Test(priority = 10)
    @TestCaseId("TC-RVW-BOM-001")
    @Story("Direct issue of tracked resource")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Пряма видача Alcohol з TSUK до зовнішньої структури: journal isProduct=false; sum == sendAmount")
    public void testDirectIssueOfTrackedResource() {
        String suffix = uniqueSuffix();
        ResourceResponse alcohol = resourceFixture.createUniqueResource("RVW-ALC-D1-" + suffix);

        relocationFixture.ensureStock(productionStorageId, alcohol.getId(), STOCK_PAD, UserRole.ADMIN);
        RelocationResponse sent = relocationFixture.createSend(
                UserRole.ADMIN, productionStorageId, receiverUnitId, alcohol.getId(), RELOCATE_AMOUNT);

        List<ResourceRelocationSumViewerResponse> sums = fetchSums(List.of(alcohol.getId()));
        assertAmount(sums, alcohol.getId(), RELOCATE_AMOUNT);

        List<ResourceRelocationViewerResponse> rows = fetchJournal(List.of(alcohol.getId()));
        ResourceRelocationViewerResponse row = findByRelocationId(rows, sent.getId());
        assertThat(row.getIsProduct()).as("direct Alcohol row isProduct=false").isFalse();
        assertThat(row.getProduct().getId()).isEqualTo(alcohol.getId());
        assertThat(totallyUsageOf(row, alcohol.getId()))
                .isCloseTo(RELOCATE_AMOUNT, within(0.001));
    }

    private final List<ResourceResponse> producedRetestResources = new ArrayList<>();
    private TechnologicalMapResponse producedRetestMap;
    private RelocationResponse producedRetestMovement;

    @Test(priority = 20)
    @TestCaseId("TC-RVW-BOM-002")
    @Story("Self-produced product with tracked component")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Виробили Product(Alcohol@2) → видача партії → sum = relocate × 2; ingredient у journal")
    public void testSelfProducedProductWithTrackedComponent() {
        String suffix = uniqueSuffix();
        ResourceResponse alcohol = resourceFixture.createUniqueResource("RVW-ALC-P-" + suffix);
        producedRetestResources.add(alcohol);
        ResourceResponse product = resourceFixture.createUniqueResource("RVW-P-P-" + suffix);
        producedRetestResources.add(product);
        ResourceResponse control = resourceFixture.createUniqueResource("RVW-CTRL-P-" + suffix);
        producedRetestResources.add(control);
        var map = createMap("RVW-BOM-D1",
                List.of(new ResourceUsageRequest(alcohol.getId(), ALC_PER_UNIT)),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)));
        producedRetestMap = map;
        double producedAmount = 10.0;
        double movedAmount = 4.0;
        var produced = produce(map, producedAmount);
        var sent = relocateProduced(product.getId(), movedAmount, produced.getBatchNumber());
        producedRetestMovement = sent;
        evidence("BOM-002 produced batch movement", sent);
        assertThat(sent.getItems().getFirst().getBatches()).singleElement().satisfies(batch -> {
            assertThat(batch.getBatchNumber()).isEqualTo(produced.getBatchNumber());
            assertThat(batch.getBatchUuid()).isNotNull();
            assertThat(batch.getIsProduced()).isTrue();
        });
        var ordinary = readViewer(viewerParams(List.of(alcohol.getId())));
        var saved = productionFixture.getById(UserRole.ADMIN, produced.getId(), productionStorageId);
        var recipe = productionFixture.getBatchRecipe(UserRole.ADMIN, productionStorageId,
                product.getId(), produced.getBatchNumber());
        evidence("BOM-002 persisted production", saved);
        evidence("BOM-002 persisted batch recipe", recipe);
        assertThat(recipe.getTechMapId()).isEqualTo(map.getId());
        assertThat(saved.getInput()).singleElement().satisfies(input -> {
            assertThat(input.getResource().getId()).isEqualTo(alcohol.getId());
            assertThat(input.getTotalAmount()).isEqualTo(20.0);
        });
        assertThat(saved.getBatchNumber()).isEqualTo(produced.getBatchNumber());
        var exactParams = viewerParams(List.of(alcohol.getId()));
        exactParams.put("relocationIds", List.of(sent.getId()));
        var exact = readViewer(exactParams);
        var rootParams = viewerParams(List.of(product.getId()));
        rootParams.put("relocationIds", List.of(sent.getId()));
        var root = readViewer(rootParams);
        var excluded = readViewer(viewerParams(List.of(control.getId())));
        SoftAssertions softly = new SoftAssertions();
        for (var result : List.of(ordinary, exact)) {
            softly.assertThat(amountOf(result.getSums(), alcohol.getId())).as("component sum").isEqualTo(8.0);
            var rows = rowsForRelocation(result.getContent(), sent.getId());
            softly.assertThat(rows).as("exact produced relocation row").hasSize(1);
            if (rows.size() == 1) {
                softly.assertThat(rows.getFirst().getIsProduct()).isTrue();
                softly.assertThat(totallyUsageOf(rows.getFirst(), alcohol.getId())).isEqualTo(8.0);
            }
        }
        softly.assertThat(rowsForRelocation(root.getContent(), sent.getId())).hasSize(1);
        softly.assertThat(amountOf(root.getSums(), product.getId())).isEqualTo(movedAmount);
        softly.assertThat(excluded.getContent()).isEmpty();
        softly.assertThat(amountOf(excluded.getSums(), control.getId())).isZero();
        softly.assertThat(inventoryFixture.getResourceStock(productionStorageId, product.getId(), UserRole.ADMIN)).isEqualTo(6.0);
        softly.assertThat(inventoryFixture.getResourceStock(productionStorageId, alcohol.getId(), UserRole.ADMIN)).isEqualTo(STOCK_PAD - 20.0);
        softly.assertThat(inventoryFixture.getResourceStock(productionStorageId, control.getId(), UserRole.ADMIN)).isZero();
        softly.assertAll();
    }

    @org.testng.annotations.AfterMethod(alwaysRun = true)
    @Step("BOM-002 cleanup: finished movement, zero owned stock, inactive map/resources")
    public void cleanupProducedRetest() {
        if (producedRetestResources.isEmpty()) return;
        SoftAssertions softly = new SoftAssertions();
        if (producedRetestMovement != null) softly.check(() ->
                relocationFixture.resolve(UserRole.ADMIN, producedRetestMovement.getId(), receiverUnitId, RelocationState.FINISHED));
        if (producedRetestMap != null) softly.check(() -> {
            assertThat(techMapFixture.deactivateTechMap(UserRole.ADMIN, producedRetestMap.getId(), productionStorageId).statusCode()).isEqualTo(200);
            createdMaps.remove(producedRetestMap);
        });
        for (var resource : producedRetestResources) softly.check(() -> {
            for (var location : List.of(productionStorageId, receiverUnitId)) {
                if (inventoryFixture.getResourceStock(location, resource.getId(), UserRole.ADMIN) != 0)
                    inventoryFixture.resetResourceStock(location, resource.getId(), 0, UserRole.ADMIN);
            }
            assertThat(resourceFixture.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200);
            assertThat(resourceFixture.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        });
        producedRetestResources.clear(); producedRetestMap = null; producedRetestMovement = null;
        softly.assertAll();
    }

    @Test(priority = 30)
    @TestCaseId("TC-RVW-BOM-003")
    @Story("Confirmed external finished good remains atomic")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            REQ-RVW-BOM AC-03: підтверджена зовнішня партія атомарна навіть за наявності техкарти.
            UI send передає конкретну batchUuid, amount та isProduced=false.
            Відомий дефект: Resource Viewer застосовує внутрішню карту і додає її компоненти.
            """)
    public void testExternalFinishedGoodRemainsAtomic() {
        String suffix = uniqueSuffix();
        ResourceResponse fixed = resourceFixture.createUniqueResource("RVW-FIX-X-" + suffix);
        ResourceResponse defaultAlt = resourceFixture.createUniqueResource("RVW-DEF-X-" + suffix);
        ResourceResponse otherAlt = resourceFixture.createUniqueResource("RVW-OTH-X-" + suffix);
        ResourceResponse product = resourceFixture.createUniqueResource("RVW-P-X-" + suffix);

        createMapWithAlternativeGroup("RVW-BOM-EXT", fixed, defaultAlt, otherAlt, product);

        String externalBatch = "EXT-BOM-" + suffix;
        double receivedAmount = 10.0;
        double movedAmount = 4.0;
        relocationFixture.seedBatchOnStorage(
                productionStorageId, product.getId(), receivedAmount, externalBatch);

        RelocationResponse sent = relocationFixture.createSendWithBatch(
                UserRole.ADMIN, productionStorageId, receiverUnitId, product.getId(), movedAmount,
                externalBatch, false);

        assertThat(sent.getItems().getFirst().getBatches()).hasSize(1);
        assertThat(sent.getItems().getFirst().getBatches().getFirst().getIsProduced()).isFalse();
        var components = readViewer(viewerParams(List.of(fixed.getId(), defaultAlt.getId(), otherAlt.getId())));
        var root = readViewer(viewerParams(List.of(product.getId())));
        evidence("TC-RVW-BOM-003 — external relocation", sent);
        SoftAssertions softly = new SoftAssertions();
        for (Long id : List.of(fixed.getId(), defaultAlt.getId(), otherAlt.getId())) {
            softly.assertThat(amountOf(components.getSums(), id)).as("external component %s", id).isZero();
        }
        softly.assertThat(rowsForRelocation(components.getContent(), sent.getId())).isEmpty();
        var roots = rowsForRelocation(root.getContent(), sent.getId());
        softly.assertThat(roots).hasSize(1);
        if (roots.size() == 1) {
            softly.assertThat(roots.getFirst().getIsProduct()).isFalse();
            softly.assertThat(roots.getFirst().getAmount().doubleValue()).isCloseTo(movedAmount, within(0.001));
        }
        softly.assertAll();
    }

    @Test(priority = 40)
    @TestCaseId("TC-RVW-BOM-004")
    @Story("Mixed produced and external origin")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            REQ-RVW-BOM AC-04: UI send передає дві batchUuid з amount=5 та isProduced=true/false.
            Лише 5 вироблених одиниць дають fixed=5, actual alternative=15, default alternative=0;
            зовнішні 5 не додають компонентів; сам продукт має кількість 10.
            Відомий дефект: explodeItem масштабує витрати виробленої частини на всі 10 одиниць.
            """)
    public void testMixedProducedAndExternalProductUseIndependentAlgorithms() {
        String suffix = uniqueSuffix();
        ResourceResponse fixed = resourceFixture.createUniqueResource("RVW-FIX-M-" + suffix);
        ResourceResponse defaultAlt = resourceFixture.createUniqueResource("RVW-DEF-M-" + suffix);
        ResourceResponse otherAlt = resourceFixture.createUniqueResource("RVW-OTH-M-" + suffix);
        ResourceResponse product = resourceFixture.createUniqueResource("RVW-P-M-" + suffix);

        TechnologicalMapResponse map = createMapWithAlternativeGroup(
                "RVW-BOM-MIX", fixed, defaultAlt, otherAlt, product);

        productionFixture.ensureStockForTechMapInputs(productionStorageId, map, STOCK_PAD);
        Long groupId = map.getGroups().getFirst().getId();
        ManufacturingItemResponse produced = productionFixture.createAsWithAlternatives(
                UserRole.ADMIN,
                productionStorageId,
                map,
                PRODUCE_AMOUNT,
                ProductionDataFactory.alternativeInputsChoosing(map, groupId, otherAlt.getId()));
        String externalBatch = "EXT-" + suffix;
        relocationFixture.seedBatchOnStorage(
                productionStorageId, product.getId(), RELOCATE_AMOUNT, externalBatch);

        double relocateTotal = PRODUCE_AMOUNT + RELOCATE_AMOUNT; // 10
        RelocationResponse sent = relocationFixture.createSendWithBatches(
                UserRole.ADMIN,
                productionStorageId,
                receiverUnitId,
                product.getId(),
                relocateTotal,
                List.of(
                        RelocationItemBatchRequest.builder()
                                .batchUuid(com.erp.utils.helpers.ProductionStockAssertions.requireBatchUuid(
                                        apiExecutor, productionStorageId, UserRole.ADMIN,
                                        product.getId(), produced.getBatchNumber(), true))
                                .batchNumber(produced.getBatchNumber())
                                .amount(BigDecimal.valueOf(PRODUCE_AMOUNT))
                                .isProduced(true)
                                .build(),
                        RelocationItemBatchRequest.builder()
                                .batchUuid(com.erp.utils.helpers.ProductionStockAssertions.requireBatchUuid(
                                        apiExecutor, productionStorageId, UserRole.ADMIN,
                                        product.getId(), externalBatch, false))
                                .batchNumber(externalBatch)
                                .amount(BigDecimal.valueOf(RELOCATE_AMOUNT))
                                .isProduced(false)
                                .build()));

        evidence("TC-RVW-BOM-004 — persisted origin split", sent);
        var batches = sent.getItems().getFirst().getBatches();
        assertThat(batches).hasSize(2);
        assertThat(batches).filteredOn(b -> Boolean.TRUE.equals(b.getIsProduced()))
                .singleElement().satisfies(b -> assertThat(b.getAmount().doubleValue()).isEqualTo(PRODUCE_AMOUNT));
        assertThat(batches).filteredOn(b -> Boolean.FALSE.equals(b.getIsProduced()))
                .singleElement().satisfies(b -> assertThat(b.getAmount().doubleValue()).isEqualTo(RELOCATE_AMOUNT));
        assertThat(batches).extracting(b -> b.getBatchUuid()).doesNotHaveDuplicates().doesNotContainNull();
        var components = readViewer(viewerParams(List.of(fixed.getId(), defaultAlt.getId(), otherAlt.getId())));
        var root = readViewer(viewerParams(List.of(product.getId())));
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(amountOf(components.getSums(), fixed.getId())).as("fixed: only produced quantity")
                .isCloseTo(PRODUCE_AMOUNT, within(0.001));
        softly.assertThat(amountOf(components.getSums(), defaultAlt.getId())).as("unused default alternative").isZero();
        softly.assertThat(amountOf(components.getSums(), otherAlt.getId())).as("actual alternative: only produced quantity")
                .isCloseTo(PRODUCE_AMOUNT * 3.0, within(0.001));
        var rows = rowsForRelocation(components.getContent(), sent.getId());
        softly.assertThat(rows).hasSize(1);
        if (rows.size() == 1) {
            softly.assertThat(totallyUsageOf(rows.getFirst(), fixed.getId())).isCloseTo(PRODUCE_AMOUNT, within(0.001));
            softly.assertThat(totallyUsageOf(rows.getFirst(), otherAlt.getId())).isCloseTo(PRODUCE_AMOUNT * 3.0, within(0.001));
            softly.assertThat(totallyUsageOf(rows.getFirst(), defaultAlt.getId())).isZero();
        }
        var roots = rowsForRelocation(root.getContent(), sent.getId());
        softly.assertThat(roots).hasSize(1);
        if (roots.size() == 1) softly.assertThat(roots.getFirst().getAmount().doubleValue()).isEqualTo(relocateTotal);
        softly.assertAll();
    }

    // ───────────────────────────── Depth ─────────────────────────────

    @Test(priority = 60)
    @TestCaseId("TC-RVW-BOM-011")
    @Story("BOM depth 2")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Alcohol → Semi → Product; sum = relocate × semiPerProduct × alcPerSemi")
    public void testBomDepth2() {
        String suffix = uniqueSuffix();
        ResourceResponse alcohol = resourceFixture.createUniqueResource("RVW-ALC-D11-" + suffix);
        ResourceResponse semi = resourceFixture.createUniqueResource("RVW-SF-D11-" + suffix);
        ResourceResponse product = resourceFixture.createUniqueResource("RVW-P-D11-" + suffix);

        TechnologicalMapResponse mapSemi = createMap(
                "RVW-BOM-D11-SF",
                List.of(new ResourceUsageRequest(alcohol.getId(), ALC_PER_UNIT)),
                List.of(new ResourceUsageRequest(semi.getId(), 1.0)));
        TechnologicalMapResponse mapProduct = createMap(
                "RVW-BOM-D11-P",
                List.of(new ResourceUsageRequest(semi.getId(), SEMI_PER_PRODUCT)),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)));

        produce(mapSemi, PRODUCE_AMOUNT * SEMI_PER_PRODUCT + 10);
        ManufacturingItemResponse produced = produce(mapProduct, PRODUCE_AMOUNT);
        relocateProduced(product.getId(), RELOCATE_AMOUNT, produced.getBatchNumber());

        double expected = RELOCATE_AMOUNT * SEMI_PER_PRODUCT * ALC_PER_UNIT;
        assertAmount(fetchSums(List.of(alcohol.getId())), alcohol.getId(), expected);
    }

    @Test(priority = 70)
    @TestCaseId("TC-RVW-BOM-012")
    @Story("BOM depth 3")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Alcohol → SF1 → SF2 → Product")
    public void testBomDepth3() {
        String suffix = uniqueSuffix();
        ResourceResponse alcohol = resourceFixture.createUniqueResource("RVW-ALC-D12-" + suffix);
        ResourceResponse sf1 = resourceFixture.createUniqueResource("RVW-SF1-D12-" + suffix);
        ResourceResponse sf2 = resourceFixture.createUniqueResource("RVW-SF2-D12-" + suffix);
        ResourceResponse product = resourceFixture.createUniqueResource("RVW-P-D12-" + suffix);

        TechnologicalMapResponse mapSf1 = createMap(
                "RVW-BOM-D12-1",
                List.of(new ResourceUsageRequest(alcohol.getId(), ALC_PER_UNIT)),
                List.of(new ResourceUsageRequest(sf1.getId(), 1.0)));
        TechnologicalMapResponse mapSf2 = createMap(
                "RVW-BOM-D12-2",
                List.of(new ResourceUsageRequest(sf1.getId(), SF1_PER_SF2)),
                List.of(new ResourceUsageRequest(sf2.getId(), 1.0)));
        TechnologicalMapResponse mapProduct = createMap(
                "RVW-BOM-D12-3",
                List.of(new ResourceUsageRequest(sf2.getId(), SF2_PER_PRODUCT)),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)));

        double needSf2 = PRODUCE_AMOUNT * SF2_PER_PRODUCT + 10;
        double needSf1 = needSf2 * SF1_PER_SF2 + 10;
        produce(mapSf1, needSf1);
        produce(mapSf2, needSf2);
        ManufacturingItemResponse produced = produce(mapProduct, PRODUCE_AMOUNT);
        relocateProduced(product.getId(), RELOCATE_AMOUNT, produced.getBatchNumber());

        double expected = RELOCATE_AMOUNT * SF2_PER_PRODUCT * SF1_PER_SF2 * ALC_PER_UNIT;
        assertAmount(fetchSums(List.of(alcohol.getId())), alcohol.getId(), expected);
    }

    // ───────────────────────────── Extra ─────────────────────────────

    @Test(priority = 80)
    @TestCaseId("TC-RVW-BOM-020")
    @Story("Sum aggregates direct + nested issues")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Пряма видача Alcohol + видача Product зі Alcohol → одна sum = сума шляхів")
    public void testSumAggregatesDirectAndNestedIssues() {
        String suffix = uniqueSuffix();
        ResourceResponse alcohol = resourceFixture.createUniqueResource("RVW-ALC-A-" + suffix);
        ResourceResponse product = resourceFixture.createUniqueResource("RVW-P-A-" + suffix);

        TechnologicalMapResponse map = createMap(
                "RVW-BOM-AGG",
                List.of(new ResourceUsageRequest(alcohol.getId(), ALC_PER_UNIT)),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)));

        ManufacturingItemResponse produced = produce(map, PRODUCE_AMOUNT);
        relocateProduced(product.getId(), RELOCATE_AMOUNT, produced.getBatchNumber());

        relocationFixture.ensureStock(productionStorageId, alcohol.getId(), STOCK_PAD, UserRole.ADMIN);
        double directAmount = 4.0;
        relocationFixture.createSend(
                UserRole.ADMIN, productionStorageId, receiverUnitId, alcohol.getId(), directAmount);

        double expected = RELOCATE_AMOUNT * ALC_PER_UNIT + directAmount;
        assertAmount(fetchSums(List.of(alcohol.getId())), alcohol.getId(), expected);
    }

    @Test(priority = 90)
    @TestCaseId("TC-RVW-BOM-021")
    @Story("Mid-level resource as product and ingredient")
    @Severity(SeverityLevel.NORMAL)
    @Description("resourceIds=[Semi]: (a) видача Semi → product row; (b) видача Product → Semi ingredient")
    public void testMidLevelResourceAsProductAndIngredient() {
        String suffix = uniqueSuffix();
        ResourceResponse alcohol = resourceFixture.createUniqueResource("RVW-ALC-MID-" + suffix);
        ResourceResponse semi = resourceFixture.createUniqueResource("RVW-SF-MID-" + suffix);
        ResourceResponse product = resourceFixture.createUniqueResource("RVW-P-MID-" + suffix);

        TechnologicalMapResponse mapSemi = createMap(
                "RVW-BOM-MID-SF",
                List.of(new ResourceUsageRequest(alcohol.getId(), ALC_PER_UNIT)),
                List.of(new ResourceUsageRequest(semi.getId(), 1.0)));
        TechnologicalMapResponse mapProduct = createMap(
                "RVW-BOM-MID-P",
                List.of(new ResourceUsageRequest(semi.getId(), SEMI_PER_PRODUCT)),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)));

        produce(mapSemi, PRODUCE_AMOUNT * SEMI_PER_PRODUCT + 10);
        ManufacturingItemResponse producedProduct = produce(mapProduct, PRODUCE_AMOUNT);
        RelocationResponse sentProduct = relocateProduced(
                product.getId(), RELOCATE_AMOUNT, producedProduct.getBatchNumber());

        ManufacturingItemResponse producedSemiForIssue = produce(mapSemi, RELOCATE_AMOUNT + 5);
        RelocationResponse sentSemi = relocateProduced(
                semi.getId(), RELOCATE_AMOUNT, producedSemiForIssue.getBatchNumber());

        List<ResourceRelocationViewerResponse> rows = fetchJournal(List.of(semi.getId()));

        ResourceRelocationViewerResponse semiRow = findByRelocationId(rows, sentSemi.getId());
        assertThat(semiRow.getIsProduct()).as("Semi as tracked root → isProduct=false").isFalse();
        assertThat(semiRow.getProduct().getId()).isEqualTo(semi.getId());

        ResourceRelocationViewerResponse productRow = findByRelocationId(rows, sentProduct.getId());
        assertThat(productRow.getIsProduct()).as("Product containing Semi → isProduct=true").isTrue();
        assertThat(totallyUsageOf(productRow, semi.getId()))
                .isCloseTo(RELOCATE_AMOUNT * SEMI_PER_PRODUCT, within(0.001));

        double expectedSum = RELOCATE_AMOUNT + RELOCATE_AMOUNT * SEMI_PER_PRODUCT;
        assertAmount(fetchSums(List.of(semi.getId())), semi.getId(), expectedSum);
    }

    @Test(priority = 100)
    @TestCaseId("TC-RVW-BOM-022")
    @Story("Negative filter — unrelated product excluded")
    @Severity(SeverityLevel.NORMAL)
    @Description("Product без Alcohol не потрапляє в journal/sum при resourceIds=[Alcohol]")
    public void testUnrelatedProductExcludedByTrackedFilter() {
        String suffix = uniqueSuffix();
        ResourceResponse alcohol = resourceFixture.createUniqueResource("RVW-ALC-N-" + suffix);
        ResourceResponse unrelated = resourceFixture.createUniqueResource("RVW-P-N-" + suffix);

        relocationFixture.ensureStock(productionStorageId, unrelated.getId(), STOCK_PAD, UserRole.ADMIN);
        RelocationResponse sent = relocationFixture.createSend(
                UserRole.ADMIN, productionStorageId, receiverUnitId, unrelated.getId(), RELOCATE_AMOUNT);

        assertAmount(fetchSums(List.of(alcohol.getId())), alcohol.getId(), 0.0);

        List<ResourceRelocationViewerResponse> rows = fetchJournal(List.of(alcohol.getId()));
        assertThat(rows.stream().map(ResourceRelocationViewerResponse::getRelocationId))
                .as("unrelated Product relocation must not appear for Alcohol filter")
                .doesNotContain(sent.getId());
    }

    // ───────────────────────────── Edge cases ─────────────────────────────

    @Test(priority = 110)
    @TestCaseId("TC-RVW-BOM-030")
    @Story("Shared batch uses quantity-weighted factual consumption")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Два записи виробництва одного Product за тією самою техкартою і з однаковим batch number,
            але різними фактичними витратами Alcohol@2 та Alcohol@4.
            REQ-RVW-BOM AC-10: зважена норма (4×2 + 6×4)/(4+6) = 3.2;
            переміщення 10 одиниць дає 32, а не 40 за останнім записом.
            UI create передає amount кожного виробництва та per-unit inputs[].amount.
            """)
    public void testSharedBatchUsesWeightedProductionConsumption() {
        String suffix = uniqueSuffix();
        ResourceResponse alcohol = resourceFixture.createUniqueResource("RVW-ALC-BL-" + suffix);
        ResourceResponse product = resourceFixture.createUniqueResource("RVW-P-BL-" + suffix);

        TechnologicalMapResponse map = createMap(
                "RVW-BOM-BL",
                List.of(ResourceUsageRequest.builder()
                        .resourceId(alcohol.getId())
                        .amount(BigDecimal.valueOf(2))
                        .adjustableAmount(true)
                        .build()),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)));

        String sharedBatch = "BL-" + suffix;
        double qtyLow = 4.0;
        double qtyHigh = 6.0;
        productionFixture.ensureStockForTechMapInputs(productionStorageId, map, STOCK_PAD);
        var low = productionFixture.createAsWithInputTotals(
                UserRole.ADMIN, productionStorageId, map, qtyLow, sharedBatch,
                Map.of(alcohol.getId(), qtyLow * 2.0));
        var high = productionFixture.createAsWithInputTotals(
                UserRole.ADMIN, productionStorageId, map, qtyHigh, sharedBatch,
                Map.of(alcohol.getId(), qtyHigh * 4.0));

        double relocateTotal = qtyLow + qtyHigh;
        RelocationResponse sent = relocateProduced(product.getId(), relocateTotal, sharedBatch);

        assertStoredProduction(low.getId(), alcohol.getId(), qtyLow, qtyLow * 2.0, sharedBatch);
        assertStoredProduction(high.getId(), alcohol.getId(), qtyHigh, qtyHigh * 4.0, sharedBatch);
        evidence("TC-RVW-BOM-030 — shared-batch relocation", sent);
        assertThat(sent.getItems().getFirst().getBatches()).hasSize(1);
        double weightedUsage = (qtyLow * 2.0 + qtyHigh * 4.0) / (qtyLow + qtyHigh);
        double expected = relocateTotal * weightedUsage;
        var result = readViewer(viewerParams(List.of(alcohol.getId())));
        assertAmount(result.getSums(), alcohol.getId(), expected);

        ResourceRelocationViewerResponse row = findByRelocationId(
                result.getContent(), sent.getId());
        assertThat(totallyUsageOf(row, alcohol.getId())).isCloseTo(expected, within(0.001));
        assertThat(row.getIngredients().getFirst().getUsage().doubleValue()).isCloseTo(weightedUsage, within(0.001));
    }

    @Test(priority = 120)
    @TestCaseId("TC-RVW-BOM-031")
    @Story("Inventory-created product uses historical tech map")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Інвентаризація створює службову партію «Без №»; FIFO-видача розкладається за картою, що існувала на дату переміщення")
    public void testInventoryCreatedProductFallsBackToHistoricalTechMap() {
        verifyInventoryFallback(0);
    }

    @Test(priority = 121)
    @TestCaseId("TC-RVW-BOM-038")
    @Story("CPMA-1065 control: tech map three days before inventory")
    @Description("Карта B×2 → A з датою −3 дні; інвентаризація A=10; FIFO-видача 4; B=8, isProduct=true. Зміна created_at лише власної карти через БД.")
    public void testInventoryFallbackWithThreeDayOldMap() {
        requireDatabase("TC-RVW-BOM-038: контроль −3 дні потребує БД");
        verifyInventoryFallback(3);
    }

    private com.erp.fixtures.InventoryBomFallbackFixture inventoryBomScenario;

    private void verifyInventoryFallback(int ageDays) {
        inventoryBomScenario = new com.erp.fixtures.InventoryBomFallbackFixture(testContext, apiExecutor, productionStorageId);
        inventoryBomScenario.arrange(map -> {
            if (ageDays > 0) {
                createdMaps.add(map);
                var date = LocalDate.now(java.time.ZoneId.of("Europe/Kyiv")).minusDays(ageDays);
                backdateTechMap(map.getId(), date);
                var saved = apiExecutor.execute(ApiEndpointDefinition.TECH_MAP_GET_BY_ID,
                        UserRole.ADMIN, null, map.getId(), inventoryBomScenario.sender.getId());
                assertThat(saved.statusCode()).isEqualTo(200);
                assertThat(saved.as(TechnologicalMapResponse.class).getDateTime()
                        .atZone(java.time.ZoneId.of("Europe/Kyiv")).toLocalDate()).isEqualTo(date);
                createdMaps.remove(map);
            } else {
                assertThat(map.getDateTime().atZone(java.time.ZoneId.of("Europe/Kyiv")).toLocalDate())
                        .isEqualTo(LocalDate.now(java.time.ZoneId.of("Europe/Kyiv")));
            }
        });
        inventoryBomScenario.assertViewer();
    }

    @org.testng.annotations.AfterMethod(alwaysRun = true)
    public void cleanupInventoryBomScenario() {
        if (inventoryBomScenario != null) {
            try { inventoryBomScenario.cleanup(); } finally { inventoryBomScenario = null; }
        }
    }

    @Test(priority = 130)
    @TestCaseId("TC-RVW-BOM-032")
    @Story("Historical tech map version by relocation date")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Інвентаризаційний залишок без виробничих фактів.
            Для кожного переміщення використовується найновіша техкарта,
            яка вже існувала на його дату; новіші карти не змінюють історію.
            """)
    public void testTechMapLookupByRelocationDate() {
        requireDatabase("TC-RVW-BOM-032 потребує БД для керування історичними датами техкарт");

        String suffix = uniqueSuffix();
        ResourceResponse alcohol = resourceFixture.createUniqueResource("RVW-ALC-DT-" + suffix);
        ResourceResponse product = resourceFixture.createUniqueResource("RVW-P-DT-" + suffix);

        createInventoryStock(product.getId(), 20.0);

        TechnologicalMapResponse mapV1 = createMap(
                "RVW-BOM-DT-V1",
                List.of(new ResourceUsageRequest(alcohol.getId(), 2.0)),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)));
        TechnologicalMapResponse mapV2 = createMap(
                "RVW-BOM-DT-V2",
                List.of(new ResourceUsageRequest(alcohol.getId(), 5.0)),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)));

        LocalDate mapV1Date = LocalDate.now().minusDays(20);
        LocalDate firstMovementDate = LocalDate.now().minusDays(15);
        LocalDate mapV2Date = LocalDate.now().minusDays(10);
        LocalDate secondMovementDate = LocalDate.now().minusDays(5);
        backdateTechMap(mapV1.getId(), mapV1Date);
        backdateTechMap(mapV2.getId(), mapV2Date);

        double movedAmount = 4.0;
        RelocationResponse sentV1 = sendWithoutBatchAndDate(
                product.getId(), movedAmount, firstMovementDate);
        RelocationResponse sentV2 = sendWithoutBatchAndDate(
                product.getId(), movedAmount, secondMovementDate);

        Map<String, Object> params = viewerParams(List.of(alcohol.getId()));
        params.put("start", firstMovementDate.minusDays(1).toString());
        params.put("end", secondMovementDate.plusDays(1).toString());
        List<ResourceRelocationViewerResponse> rows = fetchJournalWithParams(params);
        assertThat(totallyUsageOf(findByRelocationId(rows, sentV1.getId()), alcohol.getId()))
                .as("перше переміщення використовує V1")
                .isCloseTo(movedAmount * 2.0, within(0.001));
        assertThat(totallyUsageOf(findByRelocationId(rows, sentV2.getId()), alcohol.getId()))
                .as("друге переміщення використовує V2")
                .isCloseTo(movedAmount * 5.0, within(0.001));

        techMapFixture.deactivateTechMap(UserRole.ADMIN, mapV1.getId(), productionStorageId);
        techMapFixture.deactivateTechMap(UserRole.ADMIN, mapV2.getId(), productionStorageId);
        createMap(
                "RVW-BOM-DT-V3",
                List.of(new ResourceUsageRequest(alcohol.getId(), 9.0)),
                List.of(new ResourceUsageRequest(product.getId(), 1.0)));
        Map<String, Object> afterNewMap = new HashMap<>(params);
        afterNewMap.put("end", secondMovementDate.plusDays(2).toString());
        List<ResourceRelocationViewerResponse> unchangedRows = fetchJournalWithParams(afterNewMap);
        assertThat(totallyUsageOf(findByRelocationId(unchangedRows, sentV1.getId()), alcohol.getId()))
                .as("архівація V1/V2 і створення V3 не змінюють перше історичне переміщення")
                .isCloseTo(movedAmount * 2.0, within(0.001));
        assertThat(totallyUsageOf(findByRelocationId(unchangedRows, sentV2.getId()), alcohol.getId()))
                .as("архівація V1/V2 і створення V3 не змінюють друге історичне переміщення")
                .isCloseTo(movedAmount * 5.0, within(0.001));
    }

    @Test(priority = 135)
    @TestCaseId("TC-RVW-BOM-035")
    @Story("Resource moved before its first tech map remains atomic")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            REQ-RVW-BOM AC-15: FIFO send із business date до появи карти залишається атомарним.
            Перед створенням карти перевірено порожні компоненти й атомарний root; після створення —
            та сама relocation, інший end для обходу BOM cache, без зміни історії через БД.
            Відомий дефект: lookupTmByDate повертає MIN(tm.id), якщо немає карти до referenceDate.
            """)
    public void testMovementBeforeFirstTechMapRemainsAtomic() {
        String suffix = uniqueSuffix();
        ResourceResponse component = resourceFixture.createUniqueResource("RVW-ALC-PRE-TM-" + suffix);
        ResourceResponse resource = resourceFixture.createUniqueResource("RVW-P-PRE-TM-" + suffix);

        double movedAmount = 5.0;
        LocalDate movementDate = LocalDate.now().minusDays(1);
        createInventoryStock(resource.getId(), movedAmount);
        RelocationResponse sent = sendWithoutBatchAndDate(
                resource.getId(), movedAmount, movementDate);

        assertHistoricalAtomicity(sent, resource.getId(), component.getId(), movedAmount,
                movementDate.plusDays(2), "TC-RVW-BOM-035 — before future map");

        TechnologicalMapResponse map = createMap(
                "RVW-BOM-AFTER-MOVE",
                List.of(new ResourceUsageRequest(component.getId(), ALC_PER_UNIT)),
                List.of(new ResourceUsageRequest(resource.getId(), 1.0)));
        assertThat(sent.getDate()).as("business date переміщення").isEqualTo(movementDate);
        assertThat(map.getDateTime())
                .as("техкарта має бути створена після історичного переміщення")
                .isAfter(sent.getCreatedAt());

        evidence("TC-RVW-BOM-035 — map created after movement", Map.of("relocation", sent, "map", map));
        // A distinct end date bypasses the single-slot BOM cache while keeping the same isolated movement.
        assertHistoricalAtomicity(sent, resource.getId(), component.getId(), movedAmount,
                movementDate.plusDays(3), "TC-RVW-BOM-035 — after future map");
    }

    @Test(priority = 137)
    @TestCaseId("TC-RVW-BOM-036")
    @Story("External batch moved before its first tech map remains atomic")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            REQ-RVW-BOM AC-03/AC-15: зовнішня batchUuid з isProduced=false атомарна до й після появи карти.
            UI send передає явну зовнішню партію та попередню business date.
            Відомий дефект: непідтверджене виробництво спрямовується до fallback карти,
            а lookupTmByDate обирає майбутню MIN(tm.id), змінюючи історичний результат.
            """)
    public void testExternalBatchMovedBeforeFirstTechMapRemainsAtomic() {
        String suffix = uniqueSuffix();
        ResourceResponse component = resourceFixture.createUniqueResource("RVW-ALC-EXT-PRE-TM-" + suffix);
        ResourceResponse resource = resourceFixture.createUniqueResource("RVW-P-EXT-PRE-TM-" + suffix);

        double movedAmount = 5.0;
        String externalBatch = "EXT-PRE-TM-" + suffix;
        LocalDate movementDate = LocalDate.now().minusDays(1);
        relocationFixture.seedBatchOnStorage(
                productionStorageId, resource.getId(), movedAmount, externalBatch);
        RelocationResponse sent = sendExternalBatchWithDate(
                resource.getId(), movedAmount, externalBatch, movementDate);

        assertHistoricalAtomicity(sent, resource.getId(), component.getId(), movedAmount,
                movementDate.plusDays(2), "TC-RVW-BOM-036 — before future map");

        TechnologicalMapResponse map = createMap(
                "RVW-BOM-EXT-AFTER-MOVE",
                List.of(new ResourceUsageRequest(component.getId(), ALC_PER_UNIT)),
                List.of(new ResourceUsageRequest(resource.getId(), 1.0)));
        assertThat(sent.getDate()).as("business date переміщення").isEqualTo(movementDate);
        assertThat(map.getDateTime())
                .as("техкарта має бути створена після історичного переміщення зовнішньої партії")
                .isAfter(sent.getCreatedAt());

        evidence("TC-RVW-BOM-036 — map created after movement", Map.of("relocation", sent, "map", map));
        // A distinct end date bypasses the single-slot BOM cache while keeping the same isolated movement.
        assertHistoricalAtomicity(sent, resource.getId(), component.getId(), movedAmount,
                movementDate.plusDays(3), "TC-RVW-BOM-036 — after future map");
    }

    @Test(priority = 140)
    @TestCaseId("TC-RVW-BOM-033")
    @Story("Recipe cycle does not hang or double-count")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Цикл ресурсу A←B←C←A у виробничих партіях: відвантаження виробленого A дає
            рівно A, B і C та не повторює компоненти після повернення до кореня.
            """)
    public void testRecipeCycleDoesNotInfiniteExpand() {
        String suffix = uniqueSuffix();
        ResourceResponse resourceA = resourceFixture.createUniqueResource("RVW-CYC-A-" + suffix);
        ResourceResponse resourceB = resourceFixture.createUniqueResource("RVW-CYC-B-" + suffix);
        ResourceResponse resourceC = resourceFixture.createUniqueResource("RVW-CYC-C-" + suffix);

        TechnologicalMapResponse mapA = createMap(
                "RVW-BOM-CYC-A",
                List.of(new ResourceUsageRequest(resourceB.getId(), 1.0)),
                List.of(new ResourceUsageRequest(resourceA.getId(), 1.0)));
        TechnologicalMapResponse mapB = createMap(
                "RVW-BOM-CYC-B",
                List.of(new ResourceUsageRequest(resourceC.getId(), 1.0)),
                List.of(new ResourceUsageRequest(resourceB.getId(), 1.0)));
        TechnologicalMapResponse mapC = createMap(
                "RVW-BOM-CYC-C",
                List.of(new ResourceUsageRequest(resourceA.getId(), 1.0)),
                List.of(new ResourceUsageRequest(resourceC.getId(), 1.0)));

        // Produce each input in dependency order so no fallback supply replaces a produced batch.
        produce(mapC, STOCK_PAD);
        produce(mapB, STOCK_PAD);
        ManufacturingItemResponse produced = produce(mapA, PRODUCE_AMOUNT);
        RelocationResponse sent = relocateProduced(resourceA.getId(), RELOCATE_AMOUNT, produced.getBatchNumber());

        List<ResourceRelocationViewerResponse> rows = fetchJournal(
                List.of(resourceA.getId(), resourceB.getId(), resourceC.getId()));
        ResourceRelocationViewerResponse row = findByRelocationId(rows, sent.getId());
        assertThat(row.getIsProduct()).isTrue();
        assertThat(row.getIngredients())
                .extracting(ResourceRelocationViewerResponse.ResourceIngredientResponse::getResourceId)
                .as("цикл A-B-C-A повертає A-B-C по одному разу")
                .containsExactlyInAnyOrder(resourceA.getId(), resourceB.getId(), resourceC.getId());
        assertThat(totallyUsageOf(row, resourceB.getId()))
                .as("B з'являється один раз з usage=1 × amount")
                .isCloseTo(RELOCATE_AMOUNT, within(0.001));
        assertThat(totallyUsageOf(row, resourceC.getId()))
                .as("C з'являється один раз з usage=1 × amount")
                .isCloseTo(RELOCATE_AMOUNT, within(0.001));
        assertThat(totallyUsageOf(row, resourceA.getId()))
                .as("кореневий A присутній у циклі один раз")
                .isCloseTo(RELOCATE_AMOUNT, within(0.001));
        List<ResourceRelocationSumViewerResponse> sums = fetchSums(
                List.of(resourceA.getId(), resourceB.getId(), resourceC.getId()));
        assertAmount(sums, resourceA.getId(), RELOCATE_AMOUNT * 2.0);
        assertAmount(sums, resourceB.getId(), RELOCATE_AMOUNT);
        assertAmount(sums, resourceC.getId(), RELOCATE_AMOUNT);
    }

    // ───────────────────────────── Helpers ─────────────────────────────

    private TechnologicalMapResponse createMap(
            String namePrefix,
            List<ResourceUsageRequest> inputs,
            List<ResourceUsageRequest> outputs) {
        TechnologicalMapRequest request = TechnologicalMapDataFactory
                .createProductionMapWithStorages(namePrefix, inputs, outputs, Set.of(productionStorageId))
                .build();
        TechnologicalMapResponse map = Allure.step(
                "Створити техкарту " + namePrefix,
                () -> techMapFixture.createTechMapWithRequest(UserRole.ADMIN, request));
        createdMaps.add(map);
        return map;
    }

    private TechnologicalMapResponse createMapWithAlternativeGroup(
            String namePrefix,
            ResourceResponse fixed,
            ResourceResponse defaultAlt,
            ResourceResponse otherAlt,
            ResourceResponse product) {
        var group = TechnologicalMapDataFactory.alternativeGroup(
                namePrefix + "-ALT",
                TechnologicalMapDataFactory.alternativeResource(defaultAlt.getId(), 2.0, true),
                TechnologicalMapDataFactory.alternativeResource(otherAlt.getId(), 3.0, false));
        TechnologicalMapRequest request = TechnologicalMapDataFactory
                .createProductionMapWithStorages(
                        namePrefix,
                        List.of(new ResourceUsageRequest(fixed.getId(), 1.0)),
                        List.of(new ResourceUsageRequest(product.getId(), 1.0)),
                        Set.of(productionStorageId))
                .groups(List.of(group))
                .build();
        TechnologicalMapResponse map = Allure.step(
                "Створити техкарту " + namePrefix + " з default alternative",
                () -> techMapFixture.createTechMapWithRequest(UserRole.ADMIN, request));
        createdMaps.add(map);
        return map;
    }

    private ManufacturingItemResponse produce(TechnologicalMapResponse map, double amount) {
        return Allure.step("Виробництво " + amount + " за TM " + map.getId(), () -> {
            productionFixture.ensureStockForTechMapInputs(productionStorageId, map, STOCK_PAD);
            ManufacturingItemResponse created = productionFixture.createWithUniqueBatch(
                    UserRole.ADMIN, productionStorageId, map, amount);
            assertThat(created.getBatchNumber()).isNotBlank();
            return created;
        });
    }

    private RelocationResponse relocateProduced(Long productId, double amount, String batchNumber) {
        return Allure.step("Видача продукції партії " + batchNumber, () ->
                relocationFixture.createSendWithBatch(
                        UserRole.ADMIN,
                        productionStorageId,
                        receiverUnitId,
                        productId,
                        amount,
                        batchNumber,
                        true));
    }

    private RelocationResponse sendWithoutBatchAndDate(
            Long productId, double amount, LocalDate date) {
        return Allure.step("FIFO-видача ресурсу " + productId + " датою " + date, () -> {
            var request = com.erp.data.factories.relocation.RelocationDataFactory
                    .buildSendRequest(productionStorageId, receiverUnitId, productId, amount)
                    .toBuilder()
                    .date(date)
                    .build();
            Response response = apiExecutor.execute(
                    ApiEndpointDefinition.RELOCATION_POST_SEND, UserRole.ADMIN, request);
            assertThat(response.statusCode()).isEqualTo(200);
            return response.as(RelocationResponse.class);
        });
    }

    private RelocationResponse sendExternalBatchWithDate(
            Long productId, double amount, String batchNumber, LocalDate date) {
        return Allure.step("Видача зовнішньої партії " + batchNumber + " датою " + date, () -> {
            var request = com.erp.data.factories.relocation.RelocationDataFactory
                    .buildSendWithBatch(
                            productionStorageId,
                            receiverUnitId,
                            productId,
                            amount,
                            com.erp.utils.helpers.ProductionStockAssertions.requireBatchUuid(
                                    apiExecutor, productionStorageId, UserRole.ADMIN,
                                    productId, batchNumber, false),
                            batchNumber,
                            false)
                    .toBuilder()
                    .date(date)
                    .build();
            Response response = apiExecutor.execute(
                    ApiEndpointDefinition.RELOCATION_POST_SEND, UserRole.ADMIN, request);
            assertThat(response.statusCode()).isEqualTo(200);
            return response.as(RelocationResponse.class);
        });
    }

    private void createInventoryStock(Long resourceId, double amount) {
        Allure.step("Інвентаризація: створити службовий залишок ресурсу " + resourceId, () -> {
            inventoryFixture.ensureClosed(productionStorageId);
            inventoryFixture.openSession(productionStorageId);
            try {
                inventoryFixture.setResourceAmount(
                        productionStorageId, UserRole.ADMIN, resourceId, amount);
            } finally {
                inventoryFixture.closeSession(productionStorageId);
            }
            assertThat(inventoryFixture.getResourceStock(
                    productionStorageId, resourceId, UserRole.ADMIN))
                    .isCloseTo(amount, within(0.001));
        });
    }

    private void requireDatabase(String reason) {
        if (getDbHelper() == null) {
            throw new SkipException(reason + " (use.database=true)");
        }
    }

    private void backdateTechMap(Long mapId, LocalDate date) {
        Allure.step("DB: встановити історичну дату техкарти " + mapId + " = " + date, () -> {
            assertThat(createdMaps).extracting(TechnologicalMapResponse::getId)
                    .as("only a tech map created by this test class may be backdated").contains(mapId);
            String updateSql = "UPDATE public.technological_map SET created_at = ? WHERE id = ?";
            try (PreparedStatement update = getDbHelper().getConnection().prepareStatement(updateSql)) {
                update.setTimestamp(1, Timestamp.from(date.atTime(12, 0).toInstant(java.time.ZoneOffset.UTC)));
                update.setLong(2, mapId);
                assertThat(update.executeUpdate())
                        .as("one owned tech map id=%s must be backdated", mapId).isEqualTo(1);
            } catch (SQLException e) {
                throw new IllegalStateException(
                        "Не вдалося змінити історичну дату техкарти id=" + mapId, e);
            }
        });
    }

    private List<ResourceRelocationSumViewerResponse> fetchSums(List<Long> resourceIds) {
        return fetchSumsWithParams(viewerParams(resourceIds));
    }

    private List<ResourceRelocationViewerResponse> fetchJournal(List<Long> resourceIds) {
        return fetchJournalWithParams(viewerParams(resourceIds));
    }

    private List<ResourceRelocationSumViewerResponse> fetchSumsWithParams(Map<String, Object> params) {
        return Allure.step("GET relocations → sums як wolf params=" + params, () -> {
            Response response = apiExecutor.executeWithQueryParams(
                    ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                    UserRole.RESOURCE_VIEWER,
                    params);
            assertThat(response.statusCode()).isEqualTo(200);
            SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET);
            PagedResourceRelocationViewerResponse page = response.as(PagedResourceRelocationViewerResponse.class);
            return page.getSums() != null ? page.getSums() : List.of();
        });
    }

    private List<ResourceRelocationViewerResponse> fetchJournalWithParams(Map<String, Object> params) {
        return Allure.step("GET relocations journal як wolf params=" + params, () -> {
            Response response = apiExecutor.executeWithQueryParams(
                    ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                    UserRole.RESOURCE_VIEWER,
                    params);
            assertThat(response.statusCode()).isEqualTo(200);
            SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET);
            PagedResourceRelocationViewerResponse page = response.as(PagedResourceRelocationViewerResponse.class);
            return page.getContent() != null ? page.getContent() : List.of();
        });
    }

    private Map<String, Object> viewerParams(List<Long> resourceIds) {
        Map<String, Object> params = new HashMap<>();
        params.put("resourceIds", resourceIds);
        params.put("receiverIds", receiverUnitId);
        return params;
    }

    private static void assertAmount(
            List<ResourceRelocationSumViewerResponse> sums, Long resourceId, double expected) {
        Allure.step("Assert sum for resourceId=" + resourceId + " == " + expected, () ->
                assertThat(amountOf(sums, resourceId))
                        .as("sum for resourceId=%s", resourceId)
                        .isCloseTo(expected, within(0.001)));
    }

    private static double amountOf(List<ResourceRelocationSumViewerResponse> sums, Long resourceId) {
        return sums.stream()
                .filter(s -> resourceId.equals(s.getResourceId()))
                .map(ResourceRelocationSumViewerResponse::getAmount)
                .filter(a -> a != null)
                .mapToDouble(BigDecimal::doubleValue)
                .sum();
    }

    private static ResourceRelocationViewerResponse findByRelocationId(
            List<ResourceRelocationViewerResponse> rows, Long relocationId) {
        return rows.stream()
                .filter(r -> relocationId.equals(r.getRelocationId()))
                .findFirst()
                .orElseThrow(() -> new AssertionError(
                        "Relocation " + relocationId + " not found in wolf journal"));
    }

    private static List<ResourceRelocationViewerResponse> rowsForRelocation(
            List<ResourceRelocationViewerResponse> rows, Long relocationId) {
        return rows.stream()
                .filter(r -> relocationId.equals(r.getRelocationId()))
                .toList();
    }

    private static double totallyUsageOf(ResourceRelocationViewerResponse row, Long resourceId) {
        if (row.getIngredients() == null) {
            return 0.0;
        }
        return row.getIngredients().stream()
                .filter(i -> resourceId.equals(i.getResourceId()))
                .map(ResourceRelocationViewerResponse.ResourceIngredientResponse::getTotallyUsage)
                .filter(u -> u != null)
                .map(u -> u.setScale(6, RoundingMode.HALF_UP))
                .mapToDouble(BigDecimal::doubleValue)
                .sum();
    }

    private PagedResourceRelocationViewerResponse readViewer(Map<String, Object> params) {
        Response response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                UserRole.RESOURCE_VIEWER, params);
        assertThat(response.statusCode()).isEqualTo(200);
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET);
        Allure.addAttachment("BOM viewer " + params, "application/json", response.asPrettyString(), ".json");
        return response.as(PagedResourceRelocationViewerResponse.class);
    }

    private void assertHistoricalAtomicity(RelocationResponse sent, Long resourceId, Long componentId,
                                            double amount, LocalDate end, String label) {
        Map<String, Object> componentParams = viewerParams(List.of(componentId));
        componentParams.put("end", end.toString());
        Map<String, Object> rootParams = viewerParams(List.of(resourceId));
        rootParams.put("end", end.toString());
        var component = readViewer(componentParams);
        var root = readViewer(rootParams);
        evidence(label, Map.of("relocation", sent, "components", component, "root", root));
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(rowsForRelocation(component.getContent(), sent.getId())).as(label + " component rows").isEmpty();
        softly.assertThat(amountOf(component.getSums(), componentId)).as(label + " component sum").isZero();
        var roots = rowsForRelocation(root.getContent(), sent.getId());
        softly.assertThat(roots).as(label + " root rows").hasSize(1);
        if (roots.size() == 1) {
            softly.assertThat(roots.getFirst().getIsProduct()).as(label + " atomic root").isFalse();
            softly.assertThat(roots.getFirst().getAmount().doubleValue()).isCloseTo(amount, within(0.001));
        }
        softly.assertThat(amountOf(root.getSums(), resourceId)).as(label + " root sum").isCloseTo(amount, within(0.001));
        softly.assertAll();
    }

    private void assertStoredProduction(Long id, Long inputId, double quantity, double totalUsage, String batch) {
        Response response = apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_GET_BY_ID, UserRole.ADMIN,
                null, id, productionStorageId);
        assertThat(response.statusCode()).isEqualTo(200);
        Allure.addAttachment("Stored production " + id, "application/json", response.asPrettyString(), ".json");
        var production = response.as(ManufacturingItemResponse.class);
        assertThat(production.getAmount()).isEqualTo(quantity);
        assertThat(production.getBatchNumber()).isEqualTo(batch);
        assertThat(production.getInput()).filteredOn(i -> inputId.equals(i.getResource().getId()))
                .singleElement().satisfies(i -> assertThat(i.getTotalAmount()).isEqualTo(totalUsage));
    }

    private void evidence(String label, Object value) {
        try {
            Allure.addAttachment(label, "application/json", new ObjectMapper().findAndRegisterModules()
                    .writerWithDefaultPrettyPrinter().writeValueAsString(value), ".json");
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    private static String uniqueSuffix() {
        return String.valueOf(System.currentTimeMillis());
    }
}
