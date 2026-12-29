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
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Production")
@Feature("Розбір — автоматичний номер партії")
@BrowserTimezone(BrowserTimezone.KYIV)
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
    @Description("Автоматичний номер виходу містить дату, ID складової та індекс. Зміна дати оновлює номер.")
    public void disassembleBatchNumberFollowsDateLocationItemAndTechMap() {
        var form = openForInput().selectTechMap(firstMap.getId());
        String original = form.automaticBatch(output.getName(), output.getId());
        var yesterday = LocalDate.parse(form.getDate()).minusDays(1);
        form.fillDate(yesterday.toString());
        assertThat(form.getDate()).isEqualTo(yesterday.toString());
        assertThat(form.automaticBatch(output.getName(), output.getId())).isNotEqualTo(original);
        form.attachScreenshot("TC-DIS-008 — номер складової за зміненою датою");
    }

    @TestCaseId("TC-UI-DIS-BATCH-001")
    @Test(priority = 11)
    @Severity(SeverityLevel.CRITICAL)
    @Description("А→Б→В→А. Для кожної карти звірити автоматичний номер із відповіддю сервера.")
    public void switchingMapsReplacesSuffix() {
        var form = openForInput();
        for (var map : List.of(firstMap, secondMap, thirdMap, firstMap)) {
            verifySuggestion(form, storageId, () -> form.selectTechMap(map.getId()));
        }
        form.attachScreenshot("TC-UI-DIS-BATCH-001 — номер після перемикання карт");
    }

    @TestCaseId("TC-UI-DIS-BATCH-002")
    @Test(priority = 12)
    @Severity(SeverityLevel.NORMAL)
    @Description("Ручний номер зберігається при зміні дати. Вихід іншої карти отримує власний номер.")
    public void manualNumberSurvivesProductAndMapSelection() {
        var form = openForInput().selectTechMap(firstMap.getId());
        form.automaticBatch(output.getName(), output.getId());
        String manual = "manual-dis-" + System.nanoTime();
        form.fillBatchNumber(output.getName(), manual);
        form.fillDate(LocalDate.parse(form.getDate()).minusDays(1).toString());
        assertThat(form.componentBatchNumber(output.getName())).isEqualTo(manual);
        form.selectProduct(singleInput.getName());
        assertThat(form.automaticBatch(singleOutput.getName(), singleOutput.getId())).isNotEqualTo(manual);
        form.attachScreenshot("TC-UI-DIS-BATCH-002 — незалежний номер іншого виходу");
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
            String expected = form.automaticBatch(output.getName(), output.getId());
            form.attachScreenshot("TC-UI-DIS-BATCH-003 — before save " + map.getId());
            var response = form.submitAndCapture();
            assertThat(response.ok()).as(response.text()).isTrue();
            List<DisassembleItemResponse> items = io.restassured.path.json.JsonPath.from(response.text())
                    .getList("", DisassembleItemResponse.class);
            items.forEach(item -> createdItems.add(item.getId()));
            assertThat(items).hasSize(1);
            var fetched = fixture.getById(UserRole.ADMIN, items.getFirst().getId(), storageId);
            assertThat(fetched.getOutputs()).singleElement().satisfies(row -> assertThat(row.getBatchNumber()).isEqualTo(expected));
            assertThat(fetched.getTechnologicalMap().getId()).isEqualTo(map.getId());
            assertThat(fetched.getItemForDisassemble().getId()).isEqualTo(input.getId());
            assertThat(ProductionStockAssertions.queryBatches(apiExecutor, storageId, UserRole.ADMIN,
                    output.getId(), null, expected)).anySatisfy(batch -> {
                        assertThat(batch.getBatchNumber()).isEqualTo(expected);
                        assertThat(batch.getAmount()).isEqualTo(1.0);
                    });
            saved.add(fetched);
        }
        assertThat(saved.get(0).getOutputs().getFirst().getBatchNumber())
                .isNotEqualTo(saved.get(1).getOutputs().getFirst().getBatchNumber());
        var after = ProductionStockAssertions.capture(apiExecutor, storageId, UserRole.ADMIN, ids, "після розборів");
        ProductionStockAssertions.assertDelta(before, after,
                Map.of(input.getId(), -4.0, output.getId(), 2.0, singleInput.getId(), 0.0, singleOutput.getId(), 0.0), output.getId());
        var otherAfter = ProductionStockAssertions.capture(apiExecutor, otherStorage.getId(), UserRole.ADMIN, ids, "інша локація після");
        assertThat(otherAfter.amounts()).isEqualTo(otherBefore.amounts());
    }

    @TestCaseId("TC-UI-DIS-BATCH-004")
    @Test(priority = 14)
    @Severity(SeverityLevel.NORMAL)
    @Description("Ресурс з однією картою має іншу складову. При поверненні перевірити номер початкової складової.")
    public void singleMapAndResourceChangeRemoveObsoleteSuffix() {
        var form = openForInput().selectTechMap(firstMap.getId());
        String initial = form.automaticBatch(output.getName(), output.getId());
        form.selectProduct(singleInput.getName());
        String other = form.automaticBatch(singleOutput.getName(), singleOutput.getId());
        assertThat(other).isNotEqualTo(initial);
        form.selectProduct(input.getName()).selectTechMap(secondMap.getId());
        assertThat(form.automaticBatch(output.getName(), output.getId())).isNotEqualTo(other);
        form.attachScreenshot("TC-UI-DIS-BATCH-004 — актуальна складова");
    }

    @TestCaseId("TC-UI-DIS-BATCH-005")
    @Test(priority = 15)
    @Severity(SeverityLevel.NORMAL)
    @Description("Запит автоматичного номера враховує нову локацію. Ручний номер зберігається при поверненні.")
    public void changingLocationUpdatesOnlyAutomaticNumber() {
        var form = openForInput().selectTechMap(firstMap.getId());
        form.automaticBatch(output.getName(), output.getId());
        verifySuggestion(form, otherStorage.getId(),
                () -> new AppSidebarPage(page).selectWorkspaceByName(otherStorage.getName()));
        String manual = "manual-dis-location-" + System.nanoTime();
        form.fillBatchNumber(output.getName(), manual);
        new AppSidebarPage(page).selectWorkspaceByName(storageName).waitForSelectedLocation(storageName);
        assertThat(form.componentBatchNumber(output.getName())).isEqualTo(manual);
        form.attachScreenshot("TC-UI-DIS-BATCH-005 — manual number survives location change");
    }

    private DisassembleCreateFormPage openForInput() {
        return new DisassembleCreateFormPage(page).open().selectProduct(input.getName());
    }

    private void verifySuggestion(DisassembleCreateFormPage form, long locationId, Runnable action) {
        var response = page.waitForResponse(r -> r.request().method().equals("POST")
                && java.net.URI.create(r.url()).getPath().endsWith("/disassemble/batch-number")
                && r.url().contains("storageId=" + locationId), action);
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        var suggestion = io.restassured.path.json.JsonPath.from(response.text());
        assertThat(suggestion.getLong("[0].resourceId")).isEqualTo(output.getId());
        assertThat(form.automaticBatch(output.getName(), output.getId())).isEqualTo(suggestion.getString("[0].batchNumber"));
    }
}
