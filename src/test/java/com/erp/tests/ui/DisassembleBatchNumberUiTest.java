package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.response.DisassembleItemResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.DisassembleCreateFormPage;
import com.erp.utils.helpers.ProductionStockAssertions;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Production")
@Feature("Розбір — автоматичний номер партії")
public class DisassembleBatchNumberUiTest extends BaseUITest {
    private DisassembleFixture fixture;
    private StorageFixture storages;
    private ResourceFixture resources;
    private UserFixture users;
    private TechnologicalMapFixture maps;
    private ShiftFixture shifts;
    private Long shiftId;
    private final List<ResourceResponse> createdResources = new ArrayList<>();
    private final List<TechnologicalMapResponse> createdMaps = new ArrayList<>();
    private final List<Long> createdItems = new ArrayList<>();
    private long storageId;
    private String storageName;
    private StorageResponse otherStorage;
    private ResourceResponse input, output, singleInput, singleOutput;
    private TechnologicalMapResponse firstMap, secondMap, thirdMap;
    private UserFixture.BusinessActor ownerActor;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new DisassembleFixture(testContext, apiExecutor);
        resources = new ResourceFixture(testContext, apiExecutor);
        resources.prepareContext();
        storages = new StorageFixture(testContext, apiExecutor);
        StorageResponse storage = storages.createProductionStorage(
                storages.resolveParentUnit().getId(), "ui-dis-batch-");
        storageId = storage.getId();
        storageName = storage.getName();
        shifts = new ShiftFixture(testContext, apiExecutor);
        shiftId = shifts.create(UserRole.ADMIN, storageId, shifts.uniqueRequest("ui-dis-batch-")).getId();
        otherStorage = storages.createProductionStorage(
                storages.resolveParentUnit().getId(), "ui-dis-batch-other-");
        input = resource("ui-dis-batch-in-");
        output = resource("ui-dis-batch-out-");
        singleInput = resource("ui-dis-single-in-");
        singleOutput = resource("ui-dis-single-out-");
        maps = new TechnologicalMapFixture(testContext, apiExecutor);
        firstMap = fixture.createDisassembleTechMapAs(UserRole.ADMIN, storageId, List.of(input, output));
        createdMaps.add(firstMap);
        secondMap = maps.createAlternateActiveTechMap(UserRole.ADMIN, firstMap);
        createdMaps.add(secondMap);
        thirdMap = maps.createAlternateActiveTechMap(UserRole.ADMIN, firstMap);
        createdMaps.add(thirdMap);
        createdMaps.add(fixture.createDisassembleTechMapAs(UserRole.ADMIN, storageId,
                List.of(singleInput, singleOutput)));
        fixture.seedInputStock(UserRole.ADMIN, storageId, input.getId());
        users = new UserFixture(testContext, apiExecutor);
        var actor = users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER,
                List.of(storage, otherStorage));
        ownerActor = actor;
        apiExecutor.setSessionForRole(UserRole.PRIMARY_LOCATION_OWNER, actor.username(), actor.password());
    }

    private ResourceResponse resource(String prefix) {
        var value = resources.createUniqueResource(prefix);
        createdResources.add(value);
        return value;
    }

    @BeforeMethod(alwaysRun = true)
    public void prepareSession() {
        var cookies = getPlaywrightSessionProvider().getSession(ownerActor.username(), ownerActor.password());
        injectSessionCookies(cookies, sessionCookieDomain());
        injectWorkspaceView(ownerActor.username(), storageId);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupItems() {
        Collections.reverse(createdItems);
        for (Long id : createdItems) {
            var deleted = fixture.deleteRaw(UserRole.ADMIN, id, storageId);
            assertThat(deleted.statusCode()).as(deleted.asString()).isIn(200, 204);
        }
        createdItems.clear();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupFixture() {
        if (shifts != null && shiftId != null) {
            shifts.deleteRaw(UserRole.ADMIN, shiftId, storageId);
        }
        if (maps != null) {
            for (var map : createdMaps) { maps.deactivateTechMap(UserRole.ADMIN, map.getId(), storageId); }
        }
        if (resources != null && storageId != 0) {
            var inventory = new InventoryFixture(testContext, apiExecutor);
            for (var resource : createdResources) {
                inventory.removeResourceFromStorage(storageId, resource.getId(), UserRole.ADMIN);
                resources.deactivate(UserRole.ADMIN, resource.getId());
            }
        }
        if (storages != null) { storages.deactivateTrackedStorages(UserRole.ADMIN); }
        apiExecutor.restoreDefaultSessionForRole(UserRole.PRIMARY_LOCATION_OWNER);
        if (users != null) { users.deactivateTrackedUsers(); }
    }

    @TestCaseId("TC-DIS-008")
    @Test(priority = 10)
    @Severity(SeverityLevel.NORMAL)
    @Description("Р- prefix; дата-локація-ресурс-ID карти за кількох карт. Зміна дати перегенеровує і ручний номер зі збереженням ID карти.")
    public void disassembleBatchNumberFollowsDateLocationItemAndTechMap() {
        var form = new DisassembleCreateFormPage(page).open();
        form.waitForBatchNumber(expectedNumber(form, null, null));
        form.selectProduct(input.getName()).waitForBatchNumber(expectedNumber(form, input.getId(), null));
        form.selectTechMap(firstMap.getId()).waitForBatchNumber(expectedNumber(form, input.getId(), firstMap.getId()));
        form.fillBatchNumber("manual-dis-" + System.nanoTime());
        form.fillDate(LocalDate.parse(form.getDate()).minusDays(1).toString());
        form.waitForBatchNumber(expectedNumber(form, input.getId(), firstMap.getId()));
        form.attachScreenshot("TC-DIS-008 — changed date keeps map ID and Р prefix");
    }

    @TestCaseId("TC-UI-DIS-BATCH-001")
    @Test(priority = 11)
    @Severity(SeverityLevel.CRITICAL)
    @Description("А→Б→В→А; три карти з унікальними назвами за контрактом API. Суфікс визначається ID і не накопичується.")
    public void switchingMapsReplacesSuffix() {
        var form = openForInput();
        for (var map : List.of(firstMap, secondMap, thirdMap, firstMap)) {
            form.selectTechMap(map.getId()).waitForBatchNumber(expectedNumber(form, input.getId(), map.getId()));
            assertThat(form.getBatchNumber()).isEqualTo(expectedNumber(form, input.getId(), map.getId()));
        }
        form.attachScreenshot("TC-UI-DIS-BATCH-001 — three map IDs produce separate numbers");
    }

    @TestCaseId("TC-UI-DIS-BATCH-002")
    @Test(priority = 12)
    @Severity(SeverityLevel.NORMAL)
    @Description("Ручний номер зберігається при виборі ресурсу, А→Б та зміні ресурсу на інший.")
    public void manualNumberSurvivesProductAndMapSelection() {
        var form = new DisassembleCreateFormPage(page).open();
        String manual = "manual-dis-" + System.nanoTime();
        form.fillBatchNumber(manual).selectProduct(input.getName()).selectTechMap(firstMap.getId());
        assertThat(form.getBatchNumber()).isEqualTo(manual);
        form.selectTechMap(secondMap.getId());
        assertThat(form.getBatchNumber()).isEqualTo(manual);
        form.selectProduct(singleInput.getName());
        assertThat(form.getBatchNumber()).isEqualTo(manual);
        form.attachScreenshot("TC-UI-DIS-BATCH-002 — manual number preserved");
    }

    @TestCaseId("TC-UI-DIS-BATCH-003")
    @Test(priority = 13)
    @Severity(SeverityLevel.CRITICAL)
    @Description("Два реальні UI POST розбору одного ресурсу за А та Б в один день. GET перевіряє номер, техкарту, окремі партії output і точні залишки; інша локація незмінна.")
    public void twoTechMapsOnSameDayPersistSeparateDisassembles() {
        Set<Long> ids = new LinkedHashSet<>(createdResources.stream().map(ResourceResponse::getId).toList());
        var before = ProductionStockAssertions.capture(apiExecutor, storageId, UserRole.ADMIN, ids, "до розборів");
        var otherBefore = ProductionStockAssertions.capture(apiExecutor, otherStorage.getId(), UserRole.ADMIN, ids, "інша локація до");
        List<DisassembleItemResponse> saved = new ArrayList<>();
        for (var map : List.of(firstMap, secondMap)) {
            var form = openForInput().selectTechMap(map.getId()).fillAmount("2")
                    .fillOutputTotal(output.getName(), "1");
            String expected = expectedNumber(form, input.getId(), map.getId());
            form.waitForBatchNumber(expected).attachScreenshot("TC-UI-DIS-BATCH-003 — before save " + map.getId());
            var response = form.submitAndCapture();
            assertThat(response.ok()).as(response.text()).isTrue();
            List<DisassembleItemResponse> items = io.restassured.path.json.JsonPath.from(response.text())
                    .getList("", DisassembleItemResponse.class);
            items.forEach(item -> createdItems.add(item.getId()));
            assertThat(items).hasSize(1);
            var fetched = fixture.getById(UserRole.ADMIN, items.getFirst().getId(), storageId);
            assertThat(fetched.getBatchNumber()).isEqualTo(expected);
            assertThat(fetched.getTechnologicalMap().getId()).isEqualTo(map.getId());
            assertThat(fetched.getItemForDisassemble().getId()).isEqualTo(input.getId());
            assertThat(ProductionStockAssertions.queryBatches(apiExecutor, storageId, UserRole.ADMIN,
                    output.getId(), null, expected)).anySatisfy(batch -> {
                        assertThat(batch.getBatchNumber()).isEqualTo(expected);
                        assertThat(batch.getAmount()).isEqualTo(1.0);
                    });
            saved.add(fetched);
        }
        assertThat(saved.get(0).getBatchNumber()).isNotEqualTo(saved.get(1).getBatchNumber());
        var after = ProductionStockAssertions.capture(apiExecutor, storageId, UserRole.ADMIN, ids, "після розборів");
        ProductionStockAssertions.assertDelta(before, after,
                Map.of(input.getId(), -4.0, output.getId(), 2.0, singleInput.getId(), 0.0, singleOutput.getId(), 0.0), output.getId());
        var otherAfter = ProductionStockAssertions.capture(apiExecutor, otherStorage.getId(), UserRole.ADMIN, ids, "інша локація після");
        assertThat(otherAfter.amounts()).isEqualTo(otherBefore.amounts());
    }

    @TestCaseId("TC-UI-DIS-BATCH-004")
    @Test(priority = 14)
    @Severity(SeverityLevel.NORMAL)
    @Description("Ресурс із кількома картами→ресурс з однією картою прибирає суфікс; повернення до кількох додає актуальний ID.")
    public void singleMapAndResourceChangeRemoveObsoleteSuffix() {
        var form = openForInput().selectTechMap(firstMap.getId());
        form.waitForBatchNumber(expectedNumber(form, input.getId(), firstMap.getId()));
        form.selectProduct(singleInput.getName()).waitForBatchNumber(expectedNumber(form, singleInput.getId(), null));
        assertThat(form.getBatchNumber()).isEqualTo(expectedNumber(form, singleInput.getId(), null));
        form.selectProduct(input.getName()).selectTechMap(secondMap.getId());
        form.waitForBatchNumber(expectedNumber(form, input.getId(), secondMap.getId()));
        form.attachScreenshot("TC-UI-DIS-BATCH-004 — obsolete map ID removed");
    }

    @TestCaseId("TC-UI-DIS-BATCH-005")
    @Test(priority = 15)
    @Severity(SeverityLevel.NORMAL)
    @Description("Зміна локації оновлює автоматичний номер; ручний номер зберігається. Відомий дефект dev: після зміни локації в номері лишається ID попередньої локації; очікується актуальний ID.")
    public void changingLocationUpdatesOnlyAutomaticNumber() {
        var form = new DisassembleCreateFormPage(page).open();
        String original = expectedNumber(form, null, null);
        form.waitForBatchNumber(original);
        new AppSidebarPage(page).selectWorkspaceByName(otherStorage.getName());
        form.waitForBatchNumber(original.replaceFirst("-" + storageId + "$", "-" + otherStorage.getId()));
        String manual = "manual-dis-location-" + System.nanoTime();
        form.fillBatchNumber(manual);
        new AppSidebarPage(page).selectWorkspaceByName(storageName);
        assertThat(form.getBatchNumber()).isEqualTo(manual);
        form.attachScreenshot("TC-UI-DIS-BATCH-005 — manual number survives location change");
    }

    private DisassembleCreateFormPage openForInput() {
        return new DisassembleCreateFormPage(page).open().selectProduct(input.getName());
    }

    private String expectedNumber(DisassembleCreateFormPage form, Long resourceId, Long mapId) {
        return "Р-" + LocalDate.parse(form.getDate()).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
                + "-" + storageId + (resourceId == null ? "" : "-" + resourceId)
                + (mapId == null ? "" : "-" + mapId);
    }
}
