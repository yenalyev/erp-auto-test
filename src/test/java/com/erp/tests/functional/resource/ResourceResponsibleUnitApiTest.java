package com.erp.tests.functional.resource;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceResponsibleUnitFixture;
import com.erp.fixtures.EntityChangeRequestFixture;
import com.erp.models.request.ResourceRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.fixtures.TechMapMultiOutputFixture;
import com.erp.fixtures.PlanNeededResourcesFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.*;

import java.io.ByteArrayInputStream;
import java.util.*;
import java.util.concurrent.*;

import static com.erp.fixtures.ResourceResponsibleUnitFixture.ids;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Master Data")
@Feature("Ресурси — відповідальна служба")
public class ResourceResponsibleUnitApiTest extends BaseFunctionalTest {
    private ResourceResponsibleUnitFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareServices() { data = new ResourceResponsibleUnitFixture(testContext, apiExecutor); data.prepare(); }

    @AfterClass(alwaysRun = true)
    public void cleanupServices() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-RES-SERVICE-API-001")
    @Description("Legacy POST без служби або з null дає NONE. Повний payload з SZU зберігається; GET і autocomplete читають точне значення.")
    public void createDefaultAndExplicitService() {
        var r = data.create("create");
        assertThat(data.raw(r.getId()).get("responsibleUnit")).isEqualTo("NONE");
        var body = data.payload(r.getId());
        body.put("name", data.marker + "-explicit"); body.put("responsibleUnit", "SZU");
        var created = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_CREATE, UserRole.ADMIN, body);
        assertThat(created.statusCode()).isEqualTo(200);
        long id = created.jsonPath().getLong("id");
        // ApiExecutor's artifact registry also tracks this POST if a later assertion fails.
        try {
            assertThat(data.raw(id).get("responsibleUnit")).isEqualTo("SZU");
            assertThat(data.resources.autocomplete(UserRole.ADMIN, body.get("name").toString(), false))
                    .filteredOn(x -> x.getId() == id).singleElement()
                    .satisfies(x -> assertThat(x.getResponsibleUnit()).isEqualTo("SZU"));
        } finally {
            assertThat(data.resources.deactivate(UserRole.ADMIN, id).statusCode()).isIn(200, 204);
            assertThat(data.raw(id).get("active")).isEqualTo(false);
        }
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-RES-SERVICE-API-002")
    @Description("PUT як useResourceForm: name, measurementUnitId, categoryId, properties, notes, assetCategory, responsibleUnit, removeImage. SZU → legacy omitted/null → NONE; PATCH notes та архівація не скидають SZU.")
    public void updatePreservesMetadataAndLegacyFlows() {
        long id = data.create("update").getId();
        var before = data.raw(id);
        data.set(id, "SZU");
        assertThat(data.raw(id)).containsAllEntriesOf(without(before, "responsibleUnit", "updatedAt"));
        var body = data.payload(id); body.remove("responsibleUnit");
        assertThat(data.update(id, UserRole.ADMIN, body).statusCode()).isEqualTo(200);
        assertThat(data.raw(id).get("responsibleUnit")).isEqualTo("SZU");
        body.put("responsibleUnit", null);
        assertThat(data.update(id, UserRole.ADMIN, body).statusCode()).isEqualTo(200);
        data.resources.updateNotes(UserRole.ADMIN, id, data.marker + " notes");
        assertThat(data.raw(id).get("responsibleUnit")).isEqualTo("SZU");
        assertThat(data.resources.deactivate(UserRole.ADMIN, id).statusCode()).isIn(200, 204);
        assertThat(data.raw(id)).containsEntry("active", false).containsEntry("responsibleUnit", "SZU");
        assertThat(data.resources.unarchive(UserRole.ADMIN, id).statusCode()).isIn(200, 204);
        assertThat(data.raw(id)).containsEntry("active", true).containsEntry("responsibleUnit", "SZU");
        data.set(id, "NONE");
        data.assertSiblingUnchanged();
    }

    @DataProvider public Object[][] invalidServices() { return new Object[][]{{"unknown"}, {"szu"}, {""}}; }

    @Test(dataProvider = "invalidServices") @TestCaseId("TC-RES-SERVICE-API-003")
    public void invalidServiceCannotMutateResource(String invalid) {
        var before = data.raw(data.target.getId());
        var body = data.payload(data.target.getId()); body.put("responsibleUnit", invalid);
        assertThat(data.update(data.target.getId(), UserRole.ADMIN, body).statusCode()).isEqualTo(400);
        assertThat(data.raw(data.target.getId())).isEqualTo(before);
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-RES-SERVICE-API-004")
    public void readerAndAnonymousCannotEditService() {
        var reader = data.reader(getPlaywrightSessionProvider());
        var readable = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_GET_ALL, reader,
                Map.of("storageId", data.scope.getId(), "name", data.target.getName()));
        assertThat(readable.statusCode()).isEqualTo(200);
        assertThat(ids(readable)).containsExactly(data.target.getId());
        var before = data.raw(data.target.getId());
        var body = data.payload(data.target.getId()); body.put("responsibleUnit", "SZU");
        for (var role : List.of(reader, UserRole.ANONYMOUS)) {
            assertThat(data.update(data.target.getId(), role, body).statusCode()).isIn(401, 403);
            assertThat(data.raw(data.target.getId())).isEqualTo(before);
        }
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-RES-SERVICE-API-005")
    @Description("SZU/NONE + name + isActive + pagination у JPA та native restricted query; жодного витоку hidden у scope/control.")
    public void serviceFilterPreservesVisibilityAndPagination() {
        data.set(data.target.getId(), "SZU"); data.set(data.hidden.getId(), "SZU");
        var unfiltered = data.list(null, null, 0, 100);
        List<Map<String, Object>> all = unfiltered.jsonPath().getList("content");
        var expected = all.stream().filter(r -> "SZU".equals(r.get("responsibleUnit")))
                .map(r -> ((Number) r.get("id")).longValue()).toList();
        assertThat(ids(data.list("SZU", null, 0, 100))).containsExactlyInAnyOrderElementsOf(expected);
        assertThat(ids(data.list("SZU", data.scope.getId(), 0, 1))).containsExactly(data.target.getId());
        assertThat(data.list("SZU", data.scope.getId(), 0, 1).jsonPath().getInt("page.totalElements")).isEqualTo(1);
        assertThat(ids(data.list("SZU", data.scope.getId(), 1, 1))).isEmpty();
        assertThat(ids(data.list("NONE", data.scope.getId(), 0, 100))).containsExactly(data.sibling.getId());
        assertThat(ids(data.list(null, data.scope.getId(), 0, 100))).containsExactlyInAnyOrder(data.target.getId(), data.sibling.getId());
        assertThat(ids(data.list("SZU", data.control.getId(), 0, 100))).isEmpty();
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-RES-SERVICE-API-006")
    @Description("Два одночасних PUT зі спільного snapshot. Перевіряється атомарність пари service/notes, валідність enum, сталість інших полів і sibling; порядок переможця не визначено контрактом.")
    public void concurrentEditsPersistWholePayload() throws Exception {
        long id = data.create("race").getId();
        var a = data.payload(id); var b = new LinkedHashMap<>(a);
        a.put("responsibleUnit", "SZU"); a.put("notes", data.marker + "-A");
        b.put("responsibleUnit", "NONE"); b.put("notes", data.marker + "-B");
        apiExecutor.sessionCookies(UserRole.ADMIN);
        var barrier = new CyclicBarrier(2);
        Set<String> committed = new HashSet<>();
        try (var pool = Executors.newFixedThreadPool(2)) {
            Callable<long[]> first = () -> concurrentPut(id, a, barrier);
            Callable<long[]> second = () -> concurrentPut(id, b, barrier);
            var fa = pool.submit(first); var fb = pool.submit(second);
            long[] ta = fa.get(60, TimeUnit.SECONDS), tb = fb.get(60, TimeUnit.SECONDS);
            Allure.addAttachment("Concurrent intervals nanoTime", Arrays.toString(ta) + " / " + Arrays.toString(tb));
            assertThat(Math.max(ta[0], tb[0])).isLessThan(Math.min(ta[1], tb[1]));
            if (ta[2] == 200) committed.add("SZU:" + data.marker + "-A");
            if (tb[2] == 200) committed.add("NONE:" + data.marker + "-B");
        }
        assertThat(committed).as("At least one concurrent edit must commit").isNotEmpty();
        var after = data.raw(id);
        assertThat(after.get("responsibleUnit") + ":" + after.get("notes")).isIn(committed);
        var finalPayload = data.payload(id);
        assertThat(without(finalPayload, "responsibleUnit", "notes")).isEqualTo(without(a, "responsibleUnit", "notes"));
        data.assertSiblingUnchanged();
    }

    private long[] concurrentPut(long id, Map<String, Object> body, CyclicBarrier barrier) throws Exception {
        barrier.await(15, TimeUnit.SECONDS);
        long start = System.nanoTime();
        var r = data.update(id, UserRole.ADMIN, body);
        long end = System.nanoTime();
        assertThat(r.statusCode()).isIn(200, 409);
        if (r.statusCode() == 409) {
            assertThat(r.jsonPath().getString("errors[0].messages[0]"))
                    .contains("Дані змінив інший користувач");
        }
        return new long[]{start, end, r.statusCode()};
    }

    @Test @TestCaseId("TC-RES-SERVICE-API-007")
    public void excelContainsServiceWithoutShiftingLegacyColumns() throws Exception {
        long id = data.create("export").getId(); data.set(id, "SZU");
        var before = data.raw(id);
        var response = apiExecutor.execute(ApiEndpointDefinition.EXPORT_RESOURCES_GET, UserRole.ADMIN);
        assertThat(response.statusCode()).isEqualTo(200);
        byte[] bytes = response.asByteArray();
        Allure.addAttachment("service-resources.xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", new ByteArrayInputStream(bytes), "xlsx");
        try (Workbook book = WorkbookFactory.create(new ByteArrayInputStream(bytes))) {
            Sheet sheet = book.getSheet("Словник ресурсів"); var format = new DataFormatter();
            assertThat(sheet).isNotNull();
            List<String> headers = new ArrayList<>();
            sheet.getRow(0).forEach(c -> headers.add(format.formatCellValue(c)));
            assertThat(headers).containsExactly("Ідентифікатор", "Назва", "Одиниця виміру", "Категорія", "Тип дії", "Тип носія", "Завод", "Вага, гр", "Постачальник", "Статус", "Відповідальна служба");
            Map<Long, Row> rows = new HashMap<>();
            for (Row row : sheet) if (row.getRowNum() > 0) rows.put((long) row.getCell(0).getNumericCellValue(), row);
            Row row = rows.get(id);
            assertThat(format.formatCellValue(row.getCell(1))).isEqualTo(before.get("name"));
            assertThat(format.formatCellValue(row.getCell(9))).isEqualTo("Активний");
            assertThat(format.formatCellValue(row.getCell(10))).isEqualTo("СЗУ");
            assertThat(format.formatCellValue(rows.get(data.sibling.getId()).getCell(10))).isEmpty();
        }
        assertThat(data.raw(id)).isEqualTo(before); data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-RES-SERVICE-API-008")
    @Description("Пропозиція UPDATE з єдиною зміною responsibleUnit: base/current/proposed diff, apply, persisted GET і replay 409. Окремий NONE proposal відхилено без зміни ресурсу.")
    public void changeRequestSnapshotsApplyAndRejectService() {
        var f = new EntityChangeRequestFixture(testContext, apiExecutor, true);
        try {
            f.prepare();
            var body = f.payload(true, "Служба " + f.marker);
            var proposed = (ResourceRequest) body.get("proposed");
            proposed.setName(f.sourceName()); proposed.setResponsibleUnit("SZU");
            var response = f.submit(body); EntityChangeRequestFixture.success(response);
            long id = response.jsonPath().getLong("id");
            var pending = f.read(id);
            assertThat(pending.jsonPath().getString("base.responsibleUnit")).isEqualTo("NONE");
            assertThat(pending.jsonPath().getString("proposed.responsibleUnit")).isEqualTo("SZU");
            assertThat(pending.jsonPath().getList("changedFields", String.class)).contains("responsibleUnit");
            assertThat(f.rawEntity(f.sourceId()).jsonPath().getString("responsibleUnit")).isEqualTo("NONE");
            EntityChangeRequestFixture.success(f.decide(id, true, "Погоджено"));
            assertThat(f.read(id).jsonPath().getString("applied.responsibleUnit")).isEqualTo("SZU");
            assertThat(f.rawEntity(f.sourceId()).jsonPath().getString("responsibleUnit")).isEqualTo("SZU");
            assertThat(f.decide(id, true, "replay").statusCode()).isEqualTo(409);
            proposed.setResponsibleUnit("NONE");
            var rejected = f.submit(body); EntityChangeRequestFixture.success(rejected);
            long rejectedId = rejected.jsonPath().getLong("id");
            EntityChangeRequestFixture.success(f.decide(rejectedId, false, "Залишити СЗУ"));
            assertThat(f.rawEntity(f.sourceId()).jsonPath().getString("responsibleUnit")).isEqualTo("SZU");
            f.assertSiblingUnchanged();
        } finally { f.cleanup(); }
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-RES-SERVICE-API-009")
    @Description("Отримання 30 сировини → зміна служби у сировини й output → техкарта/план → 3 виготовлення → rollback. Служба не змінює stock, рецепт, ціни чи контрольну локацію; повторний GET каталогу зберігає SZU.")
    public void serviceChangePreservesStockRecipePlanAndProduction() {
        var f = new TechMapMultiOutputFixture(testContext, apiExecutor);
        var plans = new PlanNeededResourcesFixture(testContext, apiExecutor);
        Long planId = null;
        try {
            f.prepare(); f.ensureSource(); f.seedStock();
            var before = f.stock(f.location.getId());
            var controlBefore = f.stock(f.control.getId());
            var recipe = f.maps.getById(UserRole.ADMIN, f.source.getId(), f.location.getId());
            var prices = data.resources.getResourcePrices(UserRole.ADMIN, true, f.marker);
            data.set(f.raw.getId(), "SZU"); data.set(f.first.getId(), "SZU");
            assertThat(f.stock(f.location.getId()).amounts()).isEqualTo(before.amounts());
            assertThat(f.stock(f.control.getId()).amounts()).isEqualTo(controlBefore.amounts());
            assertThat(f.maps.getById(UserRole.ADMIN, f.source.getId(), f.location.getId()))
                    .usingRecursiveComparison().ignoringFieldsMatchingRegexes(".*responsibleUnit").isEqualTo(recipe);
            assertThat(data.resources.getResourcePrices(UserRole.ADMIN, true, f.marker)).isEqualTo(prices);
            var plan = plans.createCurrentMonthPlan(f.location.getId(), List.of(
                    new ResourceUsageRequest(f.first.getId(), 6.0), new ResourceUsageRequest(f.second.getId(), 6.0)));
            planId = plan.getId();
            var query = plans.currentMonth().toBuilder().includeStock(false).includeProduced(false).build();
            var needs = plans.requestNeeded(UserRole.ADMIN, f.location.getId(), query);
            assertThat(needs.getNeededResources()).filteredOn(r -> r.getResource().getId().equals(f.raw.getId()))
                    .singleElement().satisfies(r -> assertThat(r.getNeeded()).isEqualTo(3.0));
            var request = f.request("service", 3);
            var produced = f.post(request, UserRole.ADMIN, f.location.getId());
            assertThat(produced.statusCode()).isEqualTo(200);
            f.assertSaved(produced.jsonPath().getLong("[0].id"), request); f.assertDelta(before, 3);
            assertThat(f.stock(f.location.getId()).amounts()).containsAllEntriesOf(Map.of(
                    f.raw.getId(), 27.0, f.first.getId(), 6.0, f.second.getId(), 9.0));
            assertThat(data.raw(f.raw.getId()).get("responsibleUnit")).isEqualTo("SZU");
            assertThat(data.raw(f.first.getId()).get("responsibleUnit")).isEqualTo("SZU");
            assertThat(data.raw(f.second.getId()).get("responsibleUnit")).isEqualTo("NONE");
            f.cleanupProductions();
            assertThat(f.stock(f.location.getId()).amounts()).isEqualTo(before.amounts());
            assertThat(f.stock(f.control.getId()).amounts()).isEqualTo(controlBefore.amounts());
            f.assertSiblingUnchanged();
        } finally {
            try { if (planId != null) {
                f.maps.deleteLocationPlan(planId);
                final Long removed = planId;
                assertThat(f.maps.getLocationPlans(f.location.getId())).noneMatch(p -> p.getId().equals(removed));
            } } finally { f.cleanup(); }
        }
        data.assertSiblingUnchanged();
    }

    private static Map<String, Object> without(Map<String, Object> map, String... fields) {
        var copy = new LinkedHashMap<>(map); for (String field : fields) copy.remove(field); return copy;
    }
}
