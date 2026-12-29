package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.EquipmentProvider;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentBulkEditFixture;
import com.erp.models.response.EquipmentModelPageResponse;
import com.erp.models.response.EquipmentModelResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.*;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Майно")
@Feature("CPMA-6748 Регістр назви майна")
@Severity(SeverityLevel.CRITICAL)
public class EquipmentNameCaseApiTest extends BaseFunctionalTest {
    private EquipmentBulkEditFixture fixture;

    @Override protected boolean shouldInitializeDatabase() { return false; }

    @BeforeMethod(alwaysRun = true)
    public void prepare() {
        fixture = new EquipmentBulkEditFixture(testContext, apiExecutor);
        fixture.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        if (fixture != null) fixture.cleanup();
    }

    @Test
    @Story("Написання спільної моделі")
    @TestCaseId("TC-EQU-CASE-API-001")
    @Description("Multipart PUT request зі знімка форми, змінено лише name. Раніше DELTA лишалась без змін. " +
            "Очікується Delta на тому самому ID моделі. Повторне надходження dELTa не створює дубля.")
    public void preservesSpellingAndModel() {
        long id = create("DELTA", false);
        var control = fixture.snapshots(List.of(create("OTHER", false)));
        long modelId = model("DELTA", 1);
        var before = fixture.read(id);
        save(id, before, "Delta", UserRole.ADMIN, 200);
        assertNameOnly(id, before, "Delta");
        assertThat(model("Delta", 1)).isEqualTo(modelId);
        fixture.assertUnchanged(control);

        long second = create("dELTa", false);
        assertNameOnly(id, before, "dELTa");
        assertThat(fixture.read(second)).containsEntry("name", name("dELTa"));
        assertThat(model("dELTa", 2)).isEqualTo(modelId);
        fixture.assertUnchanged(control);
    }

    @Test
    @Story("Права редагування локації")
    @TestCaseId("TC-EQU-CASE-API-002")
    @Description("Два multipart PUT зі збереженими полями форми і новим name. Без equipment.update GET незмінний, " +
            "з правом редагування зберігається точний регістр кирилиці.")
    public void respectsLocationPermissions() {
        long own = create("МАЯК", false);
        long other = create("PHILIPS", true);
        var before = fixture.snapshots(List.of(own, other));
        var editor = fixture.bindActor(getPlaywrightSessionProvider(), true);
        save(other, before.get(other), "Philips", editor, 403);
        fixture.assertUnchanged(before);
        save(own, before.get(own), "Маяк", editor, 200);
        assertNameOnly(own, before.get(own), "Маяк");
        fixture.assertUnchanged(Map.of(other, before.get(other)));
    }

    @Test
    @Story("Одночасне редагування")
    @TestCaseId("TC-EQU-CASE-API-003")
    @Description("Два multipart PUT з одного GET, змінюється лише name. Перекриття HTTP, одна модель і точне " +
            "написання одного з успішних запитів для однакових та різних варіантів.")
    public void concurrentEditsPreserveOneSpelling() throws Exception {
        long id = create("PHILIPS", false);
        long modelId = model("PHILIPS", 1);
        var control = fixture.snapshots(List.of(create("OTHER", false)));
        apiExecutor.sessionCookies(UserRole.ADMIN);
        for (var variants : List.of(List.of("Philips", "Philips"), List.of("pHILIPS", "philips"))) {
            var before = fixture.read(id);
            var barrier = new CyclicBarrier(2);
            List<Attempt> attempts = new ArrayList<>();
            try (var pool = Executors.newFixedThreadPool(2)) {
                var jobs = new ArrayList<Future<Attempt>>();
                for (var suffix : variants) {
                    var body = form(before, suffix);
                    jobs.add(pool.submit(() -> {
                        barrier.await(10, TimeUnit.SECONDS);
                        long start = System.nanoTime();
                        var response = apiExecutor.executeEquipmentUpdate(id, body, UserRole.ADMIN);
                        return new Attempt(suffix, start, System.nanoTime(), response.statusCode());
                    }));
                }
                for (var job : jobs) attempts.add(job.get(60, TimeUnit.SECONDS));
            }
            Allure.addAttachment("Concurrent PUT intervals (ns)", attempts.toString());
            var a = attempts.getFirst();
            var b = attempts.getLast();
            assertThat(Math.max(a.start, b.start)).isLessThan(Math.min(a.end, b.end));
            assertThat(attempts).extracting(Attempt::status).contains(200).isSubsetOf(200, 409);
            var saved = (String) fixture.read(id).get("name");
            var winner = attempts.stream().filter(t -> t.status == 200 && name(t.suffix).equals(saved))
                    .findFirst().orElseThrow(() -> new AssertionError("Unexpected persisted spelling " + saved));
            assertNameOnly(id, before, winner.suffix);
            assertThat(model(winner.suffix, 1)).isEqualTo(modelId);
            fixture.assertUnchanged(control);
        }
    }

    private record Attempt(String suffix, long start, long end, int status) {}

    private long create(String suffix, boolean control) {
        return fixture.create(suffix, 1, EquipmentProvider.GOVERNMENT, control).getFirst();
    }

    private String name(String suffix) { return fixture.data.marker + "-" + suffix; }

    private Map<String, Object> form(Map<String, Object> old, String suffix) {
        Map<String, Object> body = new LinkedHashMap<>();
        for (String field : List.of("inventoryNumber", "description", "provider", "parameters", "accountingMode")) {
            body.put(field, old.get(field));
        }
        body.put("serialNumber", Objects.toString(old.get("serialNumber"), ""));
        body.put("categoryId", ((Map<?, ?>) old.get("category")).get("id"));
        body.put("serviceId", null);
        body.put("removeImage", false);
        body.put("senderStorageId", 0);
        body.put("name", name(suffix));
        return body;
    }

    @Step("Зберегти написання {suffix} для одиниці {id}")
    private void save(long id, Map<String, Object> old, String suffix, UserRole role, int expected) {
        var response = apiExecutor.executeEquipmentUpdate(id, form(old, suffix), role);
        Allure.addAttachment("Equipment PUT", id + " " + name(suffix) + " HTTP " + response.statusCode());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(expected);
    }

    @Step("Звірити всі бізнес-поля одиниці {id} після зміни регістру")
    private void assertNameOnly(long id, Map<String, Object> before, String suffix) {
        var actual = fixture.read(id);
        var expected = new LinkedHashMap<>(before);
        expected.put("name", name(suffix));
        expected.put("modelName", name(suffix));
        Allure.addAttachment("Equipment GET", id + " " + before.get("name") + " → " + actual.get("name"));
        assertThat(actual).isEqualTo(expected);
    }

    @Step("Перевірити єдину модель {suffix} і кількість одиниць")
    private long model(String suffix, int count) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_MODELS_GET_PAGE,
                UserRole.ADMIN, Map.of("modelName", fixture.data.marker, "size", 100));
        assertThat(response.statusCode()).isEqualTo(200);
        var matches = response.as(EquipmentModelPageResponse.class).getContent().stream()
                .filter(m -> m.getName().equalsIgnoreCase(name(suffix))).toList();
        assertThat(matches).singleElement().satisfies(m -> {
            assertThat(m.getName()).isEqualTo(name(suffix));
            assertThat(m.getEquipmentCount()).isEqualTo((long) count);
        });
        EquipmentModelResponse model = matches.getFirst();
        Allure.addAttachment("Model GET", model.getId() + " " + model.getName() + " × " + count);
        return model.getId();
    }
}
