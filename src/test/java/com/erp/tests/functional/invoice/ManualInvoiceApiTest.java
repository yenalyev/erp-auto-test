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
        data.arrange(1);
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
