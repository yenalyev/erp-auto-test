package com.erp.tests.functional.invoice;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.ManualInvoiceFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.request.ManualInvoiceRequest;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.restassured.response.Response;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.text.PDFTextStripper;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

@Epic("Переміщення")
@Feature("Генерація накладних без переміщення")
public class ManualInvoiceApiTest extends BaseFunctionalTest {
    private ManualInvoiceFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrangeInvoiceStock() {
        data = new ManualInvoiceFixture(testContext, apiExecutor);
        data.arrange(2);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupInvoiceStock() {
        if (data != null) {
            data.cleanup();
        }
    }

    @Test
    @TestCaseId("TC-MAN-INV-API-001")
    @Description("POST створює DRAFT без issuedBy та returnResponsible. PUT зберігає довільний текст; повторний PUT очищає обидва поля. Перечитування й залишки звірено на кожному етапі.")
    public void draftPersistsOptionalFreeTextAndAllowsClearing() {
        var blank = data.request(null, true, null, 2.5);
        var draft = data.create(UserRole.ADMIN, blank);
        var saved = data.get(draft.id());
        assertThat(saved.status()).isEqualTo("DRAFT");
        assertThat(saved.number()).isNull();
        assertThat(saved.returnNumber()).isNull();
        assertThat(saved.date()).isEqualTo(blank.date().toString());
        assertThat(saved.returnDate()).isEqualTo(saved.date());
        assertThat(saved.issuedBy()).isNull();
        assertThat(saved.returnResponsible()).isNull();
        assertThat(saved.storage().getId()).isEqualTo(data.storage().getId());
        assertThat(saved.items()).singleElement().satisfies(line -> {
            assertThat(line.resourceId()).isEqualTo(blank.items().getFirst().resourceId());
            assertThat(line.amount()).isEqualByComparingTo("2.5");
            assertThat(line.unit()).isNotBlank();
        });
        data.assertStockUnchanged();

        var withNames = data.request("Черговий зміни № 12 / O’Ніл", true, "Повернення: команда Б-7", 2.5);
        data.read(apiExecutor.execute(MANUAL_INVOICE_UPDATE, UserRole.ADMIN, withNames, draft.id()), MANUAL_INVOICE_UPDATE);
        var updated = data.get(draft.id());
        assertThat(updated.issuedBy()).isEqualTo(withNames.issuedBy());
        assertThat(updated.returnResponsible()).isEqualTo(withNames.returnResponsible());
        assertThat(updated.items()).isEqualTo(saved.items());
        data.assertStockUnchanged();

        data.read(apiExecutor.execute(MANUAL_INVOICE_UPDATE, UserRole.ADMIN, blank, draft.id()), MANUAL_INVOICE_UPDATE);
        assertThat(data.get(draft.id())).isEqualTo(saved);
        data.assertStockUnchanged();
    }

    @Test
    @TestCaseId("TC-MAN-INV-API-002")
    @Description("Чернетку з кількістю 9 за залишку 8 видно в журналі за складом, автором і датою. Обидва PDF для DRAFT недоступні; залишки незмінні.")
    public void overstockDraftIsListedWithoutNumberOrPrint() {
        var request = data.request("Тестова видача " + data.storage().getId(), true, "Відповідальна особа", 9);
        var draft = data.create(UserRole.ADMIN, request);
        var saved = data.get(draft.id());
        assertThat(saved.status()).isEqualTo("DRAFT");
        assertThat(saved.number()).isNull();
        assertThat(saved.items().getFirst().amount()).isEqualByComparingTo("9");
        assertThat(data.journalIds(Map.of("issuedBy", request.issuedBy(), "resourceName", saved.items().getFirst().name(),
                "fromDate", saved.date(), "toDate", saved.date()))).containsExactly(draft.id());
        assertThat(data.journalIds(Map.of("issuedBy", request.issuedBy() + "-missing"))).isEmpty();
        long storage = data.storage().getId();
        assertThat(apiExecutor.execute(MANUAL_INVOICE_PDF, UserRole.ADMIN, null, draft.id(), storage).statusCode()).isEqualTo(404);
        assertThat(apiExecutor.execute(MANUAL_INVOICE_RETURN_PDF, UserRole.ADMIN, null, draft.id(), storage).statusCode()).isEqualTo(404);
        data.assertStockUnchanged();
    }

    @Test
    @TestCaseId("TC-MAN-INV-API-003")
    @Description("Керівник власної локації з наданими правами читає і створює чернетку свого складу; контрольний склад поза його доступом. Журнал іншого scope не можна прочитати.")
    public void invoicePermissionFollowsLocationScope() {
        var users = new UserFixture(testContext, apiExecutor);
        UserRole actorRole = UserRole.DYNAMIC_LOCATION_OWNER;
        try {
            var actor = users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER,
                    List.of(data.storage()), List.of("relocation-invoice.read", "relocation-invoice.create"));
            apiExecutor.setSessionForRole(actorRole, actor.username(), actor.password());
            var own = data.create(actorRole, data.request(null, false, null, 1));
            long storage = data.storage().getId();
            assertThat(apiExecutor.execute(MANUAL_INVOICE_GET, actorRole, null, own.id(), storage).statusCode()).isEqualTo(200);
            assertThat(apiExecutor.executeWithQueryParams(MANUAL_INVOICE_LIST, actorRole,
                    Map.of("parentStorageId", data.control().getId())).statusCode()).isEqualTo(403);
            var request = data.request(null, false, null, 1);
            var foreign = new ManualInvoiceRequest(data.control().getId(), request.date(), null, false, null, null, request.items());
            Response rejected = apiExecutor.execute(MANUAL_INVOICE_CREATE, actorRole, foreign);
            if (rejected.statusCode() / 100 == 2) {
                data.track(rejected.jsonPath().getLong("id"), foreign.storageId());
            }
            assertThat(rejected.statusCode()).isEqualTo(403);
            data.assertStockUnchanged();
        } finally {
            apiExecutor.restoreDefaultSessionForRole(actorRole);
            users.deactivateTrackedUsers();
        }
    }

    @Test
    @TestCaseId("TC-MAN-INV-API-004")
    @Description("POST /generate відхиляє чернетку з 9 за запасу 8. PUT до рівно 8 і повторний POST генерують той самий id із номером НК; поля осіб можуть бути порожні.")
    public void generationRechecksStockAndKeepsInvoiceAtExactBalance() {
        var draft = data.create(UserRole.ADMIN, data.request(null, true, null, 9));
        Response rejected = generate(draft.id());
        assertThat(rejected.statusCode()).as(rejected.asString()).isEqualTo(400);
        var reread = data.get(draft.id());
        assertThat(reread.status()).isEqualTo("DRAFT");
        assertThat(reread.number()).isNull();
        assertThat(reread.items().getFirst().amount()).isEqualByComparingTo("9");
        data.assertStockUnchanged();

        var exact = data.request(null, true, null, ManualInvoiceFixture.STOCK);
        data.read(apiExecutor.execute(MANUAL_INVOICE_UPDATE, UserRole.ADMIN, exact, draft.id()), MANUAL_INVOICE_UPDATE);
        var issued = data.read(generate(draft.id()), MANUAL_INVOICE_GENERATE);
        assertThat(issued.id()).isEqualTo(draft.id());
        assertThat(issued.status()).isEqualTo("GENERATED");
        assertThat(issued.number()).matches("НК-\\d{4,}");
        assertThat(issued.returnNumber()).isEqualTo(issued.number() + "-П");
        assertThat(issued.issuedBy()).isNull();
        assertThat(issued.returnResponsible()).isNull();
        assertThat(data.get(draft.id())).isEqualTo(issued);
        data.assertStockUnchanged();
    }

    @Test
    @TestCaseId("TC-MAN-INV-API-005")
    @Description("Генерація без повернення, окремий POST /return із довільним відповідальним та типовою датою, повторний POST дає конфлікт. Обидва A4 містять збережені назви; лише перший містить кількість.")
    public void lateReturnPersistsFreeTextAndPrintsA4WithoutQuantity() throws IOException {
        var request = data.request("Видача: зміна Б-12", false, null, 7.625);
        var draft = data.create(UserRole.ADMIN, request);
        var issued = data.read(generate(draft.id()), MANUAL_INVOICE_GENERATE);
        assertThat(issued.returnNumber()).isNull();
        long storage = data.storage().getId();
        assertThat(apiExecutor.execute(MANUAL_INVOICE_RETURN_PDF, UserRole.ADMIN, null, draft.id(), storage).statusCode()).isEqualTo(404);

        var payload = new ManualInvoiceRequest.Return(null, "Повернення: група Р-42");
        var returned = data.read(apiExecutor.execute(MANUAL_INVOICE_RETURN, UserRole.ADMIN, payload, draft.id(), storage),
                MANUAL_INVOICE_RETURN);
        assertThat(returned.number()).isEqualTo(issued.number());
        assertThat(returned.returnNumber()).isEqualTo(issued.number() + "-П");
        assertThat(returned.returnDate()).isEqualTo(issued.date());
        assertThat(returned.returnResponsible()).isEqualTo(payload.returnResponsible());
        assertThat(returned.items()).isEqualTo(issued.items());
        assertThat(data.get(draft.id())).isEqualTo(returned);
        assertThat(apiExecutor.execute(MANUAL_INVOICE_RETURN, UserRole.ADMIN, payload, draft.id(), storage).statusCode()).isEqualTo(409);
        data.assertStockUnchanged();

        String resource = issued.items().getFirst().name();
        String issuePdf = readA4(apiExecutor.execute(MANUAL_INVOICE_PDF, UserRole.ADMIN, null, draft.id(), storage), "Накладна");
        String returnPdf = readA4(apiExecutor.execute(MANUAL_INVOICE_RETURN_PDF, UserRole.ADMIN, null, draft.id(), storage), "Зворотня накладна");
        assertThat(issuePdf).contains(resource, request.issuedBy(), "7.625");
        assertThat(returnPdf).contains(resource, payload.returnResponsible()).doesNotContain("7.625");
    }

    @Test
    @TestCaseId("TC-MAN-INV-API-006")
    @Description("Два одночасні POST /generate на різні DRAFT з одного запасу дають різні наскрізні номери. Для подвійного кліку по одному DRAFT лише один POST успішний, інший отримує 409.")
    public void concurrentGenerationUsesUniqueNumbersAndRejectsDoubleSubmit() throws Exception {
        var payload = data.request(null, false, null, ManualInvoiceFixture.STOCK);
        long first = data.create(UserRole.ADMIN, payload).id();
        long second = data.create(UserRole.ADMIN, payload).id();
        var distinct = concurrentGenerate(first, second);
        for (var attempt : distinct) {
            data.read(attempt.response(), MANUAL_INVOICE_GENERATE);
        }
        assertThat(data.get(first).number()).matches("НК-\\d{4,}").isNotEqualTo(data.get(second).number());
        assertThat(data.get(second).number()).matches("НК-\\d{4,}");
        data.assertStockUnchanged();

        long repeated = data.create(UserRole.ADMIN, payload).id();
        var same = concurrentGenerate(repeated, repeated);
        assertThat(same.stream().map(attempt -> attempt.response().statusCode()).toList()).containsExactlyInAnyOrder(200, 409);
        var saved = data.get(repeated);
        assertThat(saved.status()).isEqualTo("GENERATED");
        assertThat(saved.number()).matches("НК-\\d{4,}").isNotIn(data.get(first).number(), data.get(second).number());
        assertThat(saved.items().getFirst().amount()).isEqualByComparingTo("8");
        data.assertStockUnchanged();
    }

    @Test
    @TestCaseId("TC-MAN-INV-API-007")
    @Description("Редагування GENERATED через клієнтський PUT: дата, особи та заміна ресурсу/кількості. Той самий id/номер/статус; обидва PDF містять нові дані. Сусідня накладна й запаси незмінні.")
    public void generatedEditKeepsNumberAndRegeneratesBothDocuments() throws IOException {
        var original = data.request("Видавець до редагування", true, "Відповідальний до редагування", 1.125);
        var issued = data.read(generate(data.create(UserRole.ADMIN, original).id()), MANUAL_INVOICE_GENERATE);
        var sibling = data.get(data.create(UserRole.ADMIN, original).id());
        String oldResource = issued.items().getFirst().name();
        assertThat(pdf(issued.id(), false)).contains(oldResource, original.issuedBy(), "1.125");
        assertThat(pdf(issued.id(), true)).contains(oldResource, original.returnResponsible());

        var changed = new ManualInvoiceRequest(original.storageId(), original.date().minusDays(1),
                "Новий видавець Ж-27", true, original.date().plusDays(2), "Новий відповідальний Ф-38",
                List.of(new ManualInvoiceRequest.Item(data.resources().get(1).getId(), new java.math.BigDecimal("3.625"))));
        var updated = update(issued.id(), changed);
        assertThat(updated.id()).isEqualTo(issued.id());
        assertThat(updated.number()).isEqualTo(issued.number());
        assertThat(updated.returnNumber()).isEqualTo(issued.returnNumber());
        assertThat(updated.status()).isEqualTo("GENERATED");
        assertPayload(updated, changed);
        assertSameInvoice(data.get(issued.id()), updated);
        assertThat(data.journalIds(Map.of("issuedBy", changed.issuedBy()))).contains(issued.id());
        String resource = data.resources().get(1).getName();
        String issue = pdf(issued.id(), false);
        String returned = pdf(issued.id(), true);
        var documentDate = java.time.format.DateTimeFormatter.ofPattern("«dd» MMMM yyyy", java.util.Locale.forLanguageTag("uk-UA"));
        assertThat(issue).contains(resource, changed.issuedBy(), "3.625", changed.date().format(documentDate))
                .doesNotContain(oldResource, original.issuedBy(), "1.125");
        assertThat(returned).contains(resource, changed.returnResponsible(), changed.returnDate().format(documentDate))
                .doesNotContain(oldResource, original.returnResponsible(), "3.625");
        assertThat(data.get(sibling.id())).isEqualTo(sibling);
        data.assertStockUnchanged();
    }

    @Test
    @TestCaseId("TC-MAN-INV-API-008")
    @Description("GENERATED: PUT вимикає повернення, GET і return PDF підтверджують видалення; повторний PUT додає нове повернення з тим самим номером -П. Запаси й номер видачі незмінні.")
    public void generatedEditRemovesAndRecreatesReturnDocument() throws IOException {
        var original = data.request("Видавець Е-19", true, "Повернення до зміни", 2);
        var issued = data.read(generate(data.create(UserRole.ADMIN, original).id()), MANUAL_INVOICE_GENERATE);
        assertThat(pdf(issued.id(), true)).contains(original.returnResponsible());
        var without = data.request(original.issuedBy(), false, null, 2);
        var cleared = update(issued.id(), without);
        assertThat(cleared.returnRequired()).isFalse();
        assertThat(cleared.returnDate()).isNull();
        assertThat(cleared.returnResponsible()).isNull();
        assertThat(cleared.returnNumber()).isNull();
        assertThat(cleared.number()).isEqualTo(issued.number());
        assertSameInvoice(data.get(issued.id()), cleared);
        assertThat(apiExecutor.execute(MANUAL_INVOICE_RETURN_PDF, UserRole.ADMIN, null, issued.id(), original.storageId()).statusCode()).isEqualTo(404);
        assertThat(pdf(issued.id(), false)).contains(original.issuedBy());
        var restored = update(issued.id(), data.request(original.issuedBy(), true, "Нове повернення М-52", 2));
        assertThat(restored.returnNumber()).isEqualTo(issued.returnNumber());
        assertThat(restored.number()).isEqualTo(issued.number());
        assertSameInvoice(data.get(issued.id()), restored);
        assertThat(pdf(issued.id(), true)).contains("Нове повернення М-52").doesNotContain(original.returnResponsible());
        data.assertStockUnchanged();
    }

    @Test
    @TestCaseId("TC-MAN-INV-API-009")
    @Description("Невалідний PUT GENERATED: перевищення запасу, нуль, порожні/дубльовані рядки, порожня дата, особа >255. Після кожної відмови GET, обидва PDF та сусідня чернетка незмінні. Рівно запас 8 дозволено.")
    public void invalidEditsPreserveSnapshotDocumentsAndSibling() throws IOException {
        var original = data.request("Незмінний видавець", true, "Незмінне повернення", 1.75);
        var issued = data.read(generate(data.create(UserRole.ADMIN, original).id()), MANUAL_INVOICE_GENERATE);
        var sibling = data.get(data.create(UserRole.ADMIN, original).id());
        byte[] issue = document(issued.id(), false).asByteArray();
        byte[] returned = document(issued.id(), true).asByteArray();
        var empty = new ManualInvoiceRequest(original.storageId(), original.date(), "Зміна", true, null, "Зміна", List.of());
        var duplicate = new ManualInvoiceRequest(original.storageId(), original.date(), "Зміна", true, null, "Зміна",
                List.of(original.items().getFirst(), original.items().getFirst()));
        var noDate = new ManualInvoiceRequest(original.storageId(), null, "Зміна", true, null, "Зміна", original.items());
        for (var invalid : List.of(data.request("Зміна", true, "Зміна", 9), data.request("Зміна", true, "Зміна", 0),
                empty, duplicate, noDate, data.request("X".repeat(256), true, "Зміна", 1))) {
            Response rejected = Allure.step("Відхилити невалідний PUT без часткового збереження",
                    () -> apiExecutor.execute(MANUAL_INVOICE_UPDATE, UserRole.ADMIN, invalid, issued.id()));
            assertThat(rejected.statusCode()).as(rejected.asString()).isEqualTo(400);
            assertThat(data.get(issued.id())).isEqualTo(issued);
            assertThat(document(issued.id(), false).asByteArray()).isEqualTo(issue);
            assertThat(document(issued.id(), true).asByteArray()).isEqualTo(returned);
            assertThat(data.get(sibling.id())).isEqualTo(sibling);
            data.assertStockUnchanged();
        }
        var exact = update(issued.id(), data.request(original.issuedBy(), true, original.returnResponsible(), ManualInvoiceFixture.STOCK));
        assertThat(exact.items().getFirst().amount()).isEqualByComparingTo("8");
        assertThat(exact.number()).isEqualTo(issued.number());
        assertSameInvoice(data.get(issued.id()), exact);
        data.assertStockUnchanged();
    }

    @Test
    @TestCaseId("TC-MAN-INV-API-010")
    @Description("Оператор із update на власну динамічну локацію редагує свій DRAFT. Чужий invoice ID зі своїм storageId та чужий storageId відхилені; обидві накладні й запаси незмінні після відмов.")
    public void editingCannotCrossAssignedLocationScope() {
        var users = new UserFixture(testContext, apiExecutor);
        UserRole role = UserRole.DYNAMIC_LOCATION_OWNER;
        var original = data.request("Власний документ", false, null, 1);
        var own = data.create(UserRole.ADMIN, original);
        var foreignStorage = data.createInvoiceLocation("manual-invoice-foreign");
        var foreignRequest = new ManualInvoiceRequest(foreignStorage.getId(), original.date(), "Чужий документ", false, null, null, original.items());
        var sibling = data.get(data.create(UserRole.ADMIN, original).id());
        var actualForeign = data.create(UserRole.ADMIN, foreignRequest);
        try {
            var actor = users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER,
                    List.of(data.storage()), List.of("relocation-invoice.read", "relocation-invoice.update"));
            apiExecutor.setSessionForRole(role, actor.username(), actor.password());
            var changed = data.request("Оновлений власний документ", false, null, 3);
            var saved = data.read(apiExecutor.execute(MANUAL_INVOICE_UPDATE, role, changed, own.id()), MANUAL_INVOICE_UPDATE);
            assertPayload(saved, changed);
            assertSameInvoice(data.get(own.id()), saved);
            assertThat(apiExecutor.execute(MANUAL_INVOICE_UPDATE, role, changed, actualForeign.id()).statusCode()).isIn(403, 404);
            assertThat(apiExecutor.execute(MANUAL_INVOICE_UPDATE, role, foreignRequest, actualForeign.id()).statusCode()).isEqualTo(403);
            assertSameInvoice(data.read(apiExecutor.execute(MANUAL_INVOICE_GET, UserRole.ADMIN, null, actualForeign.id(), foreignStorage.getId()), MANUAL_INVOICE_GET), actualForeign);
            assertSameInvoice(data.get(own.id()), saved);
            assertThat(data.get(sibling.id())).isEqualTo(sibling);
            data.assertStockUnchanged();
        } finally {
            apiExecutor.restoreDefaultSessionForRole(role);
            users.deactivateTrackedUsers();
        }
    }

    @Test
    @TestCaseId("TC-MAN-INV-API-011")
    @Description("Два прогріті клієнти змінюють один GENERATED зі спільного snapshot через barrier; дозволено контрольований конфлікт або цілісний останній запис. GET і обидва PDF відповідають одному успішному payload; різні накладні також редагуються незалежно. Клієнтське overlap не доводить overlap транзакцій БД.")
    public void concurrentEditsKeepOneCompleteSnapshotAndMatchingDocuments() throws Exception {
        var original = data.request("Початковий видавець", true, "Початкове повернення", 1);
        var first = data.read(generate(data.create(UserRole.ADMIN, original).id()), MANUAL_INVOICE_GENERATE);
        var second = data.read(generate(data.create(UserRole.ADMIN, original).id()), MANUAL_INVOICE_GENERATE);
        var a = data.request("Конкурентний видавець А-17", true, "Конкурентне повернення А-17", 2.125);
        var b = data.request("Конкурентний видавець Б-39", true, "Конкурентне повернення Б-39", 3.375);
        var distinct = concurrentUpdate(first.id(), a, second.id(), b);
        assertThat(distinct).allSatisfy(attempt -> assertThat(attempt.response().statusCode()).isEqualTo(200));
        assertPayload(data.get(first.id()), a);
        assertPayload(data.get(second.id()), b);
        var sibling = data.get(second.id());
        var same = concurrentUpdate(first.id(), a, first.id(), b);
        assertThat(same).anySatisfy(attempt -> assertThat(attempt.response().statusCode()).isEqualTo(200));
        assertThat(same).allSatisfy(attempt -> assertThat(attempt.response().statusCode()).isIn(200, 409));
        var saved = data.get(first.id());
        var winner = saved.issuedBy().equals(a.issuedBy()) ? a : b;
        assertPayload(saved, winner);
        int winnerIndex = winner == a ? 0 : 1;
        assertThat(same.get(winnerIndex).response().statusCode()).isEqualTo(200);
        assertThat(saved.number()).isEqualTo(first.number());
        assertThat(saved.returnNumber()).isEqualTo(first.returnNumber());
        assertThat(pdf(first.id(), false)).contains(winner.issuedBy(), winner.items().getFirst().amount().toPlainString());
        assertThat(pdf(first.id(), true)).contains(winner.returnResponsible());
        assertThat(data.get(second.id())).isEqualTo(sibling);
        data.assertStockUnchanged();
    }

    private List<Attempt> concurrentUpdate(long first, ManualInvoiceRequest a, long second, ManualInvoiceRequest b) throws Exception {
        data.get(first);
        data.get(second);
        var barrier = new CyclicBarrier(2);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var one = pool.submit(() -> timedUpdate(first, a, barrier));
            var two = pool.submit(() -> timedUpdate(second, b, barrier));
            var attempts = List.of(one.get(90, TimeUnit.SECONDS), two.get(90, TimeUnit.SECONDS));
            Allure.addAttachment("Concurrent PUT intervals", "text/plain", attempts.stream()
                    .map(attempt -> attempt.start() + "-" + attempt.finish() + " HTTP " + attempt.response().statusCode())
                    .collect(java.util.stream.Collectors.joining("\n")));
            assertThat(Math.min(attempts.getFirst().finish(), attempts.getLast().finish())
                    - Math.max(attempts.getFirst().start(), attempts.getLast().start())).as("Client PUT overlap").isPositive();
            return attempts;
        }
    }

    private Attempt timedUpdate(long id, ManualInvoiceRequest payload, CyclicBarrier barrier) throws Exception {
        barrier.await(15, TimeUnit.SECONDS);
        long start = System.nanoTime();
        Response response = apiExecutor.execute(MANUAL_INVOICE_UPDATE, UserRole.ADMIN, payload, id);
        return new Attempt(response, start, System.nanoTime());
    }

    private com.erp.models.response.ManualInvoiceResponse update(long id, ManualInvoiceRequest payload) {
        return Allure.step("Зберегти зміни накладної через PUT",
                () -> data.read(apiExecutor.execute(MANUAL_INVOICE_UPDATE, UserRole.ADMIN, payload, id), MANUAL_INVOICE_UPDATE));
    }

    private void assertSameInvoice(com.erp.models.response.ManualInvoiceResponse actual,
                                   com.erp.models.response.ManualInvoiceResponse expected) {
        assertThat(actual).usingRecursiveComparison()
                .withComparatorForType(java.math.BigDecimal::compareTo, java.math.BigDecimal.class)
                .isEqualTo(expected);
    }

    private void assertPayload(com.erp.models.response.ManualInvoiceResponse saved, ManualInvoiceRequest payload) {
        assertThat(saved.storage().getId()).isEqualTo(payload.storageId());
        assertThat(saved.date()).isEqualTo(payload.date().toString());
        assertThat(saved.issuedBy()).isEqualTo(payload.issuedBy());
        assertThat(saved.returnRequired()).isEqualTo(payload.returnRequired());
        assertThat(saved.returnResponsible()).isEqualTo(payload.returnResponsible());
        assertThat(saved.returnDate()).isEqualTo(payload.returnRequired()
                ? (payload.returnDate() == null ? payload.date() : payload.returnDate()).toString() : null);
        assertThat(saved.items()).hasSize(payload.items().size());
        for (int i = 0; i < payload.items().size(); i++) {
            assertThat(saved.items().get(i).resourceId()).isEqualTo(payload.items().get(i).resourceId());
            assertThat(saved.items().get(i).amount()).isEqualByComparingTo(payload.items().get(i).amount());
        }
    }

    private Response document(long id, boolean returned) {
        Response response = apiExecutor.execute(returned ? MANUAL_INVOICE_RETURN_PDF : MANUAL_INVOICE_PDF,
                UserRole.ADMIN, null, id, data.storage().getId());
        assertThat(response.statusCode()).isEqualTo(200);
        return response;
    }

    private String pdf(long id, boolean returned) throws IOException {
        return readA4(document(id, returned), returned ? "Зворотня після редагування" : "Накладна після редагування");
    }

    private Response generate(long id) {
        return apiExecutor.execute(MANUAL_INVOICE_GENERATE, UserRole.ADMIN, null, id, data.storage().getId());
    }

    private List<Attempt> concurrentGenerate(long first, long second) throws Exception {
        data.get(first);
        data.get(second);
        var barrier = new CyclicBarrier(2);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var requestOne = pool.submit(() -> timedGenerate(first, barrier));
            var requestTwo = pool.submit(() -> timedGenerate(second, barrier));
            var one = requestOne.get(75, TimeUnit.SECONDS);
            var two = requestTwo.get(75, TimeUnit.SECONDS);
            Allure.addAttachment("Client requests in ns", "text/plain", "%s: %s-%s (%s)%n%s: %s-%s (%s)".formatted(
                    first, one.start(), one.finish(), one.response().statusCode(),
                    second, two.start(), two.finish(), two.response().statusCode()));
            assertThat(Math.min(one.finish(), two.finish()) - Math.max(one.start(), two.start()))
                    .as("Client generation requests overlap").isPositive();
            return List.of(one, two);
        }
    }

    private Attempt timedGenerate(long id, CyclicBarrier barrier) throws Exception {
        barrier.await(15, TimeUnit.SECONDS);
        long start = System.nanoTime();
        Response response = generate(id);
        return new Attempt(response, start, System.nanoTime());
    }

    private String readA4(Response response, String label) throws IOException {
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.getContentType()).contains("application/pdf");
        byte[] pdf = response.asByteArray();
        Allure.addAttachment(label, "application/pdf", new ByteArrayInputStream(pdf), ".pdf");
        try (var document = Loader.loadPDF(pdf)) {
            assertThat(document.getNumberOfPages()).isPositive();
            document.getPages().forEach(page -> {
                assertThat(page.getMediaBox().getWidth()).isCloseTo(PDRectangle.A4.getWidth(), within(1.5f));
                assertThat(page.getMediaBox().getHeight()).isCloseTo(PDRectangle.A4.getHeight(), within(1.5f));
            });
            return new PDFTextStripper().getText(document);
        }
    }

    private record Attempt(Response response, long start, long finish) {}
}
