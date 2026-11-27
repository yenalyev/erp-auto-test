package com.erp.tests.functional.relocation;

import com.erp.annotations.TestCaseId;
import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.models.request.RelocationInputRequest;
import com.erp.models.request.RelocationOutputRequest;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.test_context.ContextKey;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.tests.support.ReceivedDateJournalLookup;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Received date in relocation journal")
public class RelocationReceivedDateTest extends BaseFunctionalTest {

    private static final ZoneId KYIV = ZoneId.of("Europe/Kyiv");

    private com.erp.fixtures.ReceivedDateFixture fixture;
    private StorageFixture storages;
    private Long senderId;
    private Long recipientId;
    private Long supplierId;
    private Long resourceId;
    private com.erp.fixtures.UserFixture users;
    private final java.util.List<String> actorIds = new java.util.ArrayList<>();

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareRelocations() {
        fixture = new com.erp.fixtures.ReceivedDateFixture(testContext, apiExecutor);
        fixture.prepareOwned();
        users = new com.erp.fixtures.UserFixture(testContext, apiExecutor);
        senderId = fixture.sender.getId(); recipientId = fixture.recipient.getId();
        supplierId = fixture.supplier.getId(); resourceId = fixture.product.getId();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupReceivedDateStorages() {
        try {
            if (users != null) {
                users.deactivateTrackedUsers();
                for (var id : actorIds) assertThat(users.getUser(UserRole.ADMIN, id).isEnabled()).isFalse();
            }
        } finally {
            if (fixture != null) fixture.cleanupOwned();
        }
    }

    @Test
    @TestCaseId("TC-REL-RECEIVED-DATE-001")
    @Description("Зовнішнє отримання з датою в минулому показує цю дату в «Отримано».")
    public void externalReceiveUsesSelectedDate() {
        LocalDate selected = LocalDate.now(KYIV).minusDays(3);
        String marker = "receive-date-" + System.nanoTime();
        RelocationInputRequest request = RelocationDataFactory.buildReceiveRequest(
                        supplierId, senderId, resourceId, 1.0, RelocationDataFactory.uniqueBatchNumber())
                .toBuilder().date(selected).description(marker).build();

        Response response = apiExecutor.executeRelocationReceive(request, UserRole.ADMIN);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        RelocationResponse created = response.as(RelocationResponse.class);
        assertReceivedOn(created, selected);

        RelocationResponse inJournal = ReceivedDateJournalLookup.byDescription(
                fixture, UserRole.ADMIN, senderId, resourceId, marker);
        assertThat(inJournal).as("Запис у журналі «Отримано»").isNotNull();
        assertReceivedOn(inJournal, selected);
    }

    @Test
    @TestCaseId("TC-REL-RECEIVED-DATE-002")
    @Description("Видача зовнішньому отримувачу показує дату видачі в «Отримано».")
    public void externalSendUsesSelectedDateAsReceivedDate() {
        LocalDate selected = LocalDate.now(KYIV).minusDays(2);
        Long externalId = supplierId;
        String marker = "send-external-date-" + System.nanoTime();
        RelocationOutputRequest request = RelocationDataFactory.buildSendRequest(
                        senderId, externalId, resourceId, 1.0, marker)
                .toBuilder().date(selected).build();

        Response response = fixture.sendRaw(UserRole.ADMIN, request);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        RelocationResponse created = response.as(RelocationResponse.class);
        assertThat(created.getState()).isEqualTo(RelocationState.AUTO_FINISHED);
        assertReceivedOn(created, selected);

        RelocationResponse inJournal = ReceivedDateJournalLookup.byDescription(
                fixture, UserRole.ADMIN, externalId, resourceId, marker);
        assertThat(inJournal).as("Зовнішня видача у журналі «Отримано» отримувача").isNotNull();
        assertReceivedOn(inJournal, selected);
    }

    @Test
    @TestCaseId("TC-REL-RECEIVED-DATE-003")
    @Description("Прийняття FINISHED: receivedDate=сьогодні, version зі snapshot; давня дата надсилання не змінюється.")
    public void internalAcceptanceUsesCurrentDateWithoutChangingSendDate() {
        LocalDate today = LocalDate.now(KYIV);
        var sent = fixture.sendOwned(today.minusDays(4));
        double before = fixture.stock(fixture.recipient, fixture.product);
        double sender = fixture.stock(fixture.sender, fixture.product);
        var response = apiExecutor.executeRelocationResolve(sent.getId(), recipientId,
                fixture.currentReceipt(sent), UserRole.ADMIN);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        assertAccepted(sent, today);
        assertThat(fixture.stock(fixture.recipient, fixture.product)).isEqualTo(before + 1);
        assertThat(fixture.stock(fixture.sender, fixture.product)).isEqualTo(sender);
        assertIsolation();
    }

    @Test
    @TestCaseId("TC-REL-RECEIVED-DATE-004")
    @Description("Повтор FINISHED зі збереженим payload не зараховує залишок повторно й не змінює дату.")
    public void replayDoesNotCreditTwice() {
        var sent = fixture.sendOwned(LocalDate.now(KYIV));
        var request = fixture.currentReceipt(sent);
        double before = fixture.stock(fixture.recipient, fixture.product);
        var first = apiExecutor.executeRelocationResolve(sent.getId(), recipientId, request, UserRole.ADMIN);
        assertThat(first.statusCode()).as(first.asString()).isEqualTo(200);
        var accepted = fixture.saved(sent.getId());
        var replay = apiExecutor.executeRelocationResolve(sent.getId(), recipientId, request, UserRole.ADMIN);
        assertThat(replay.statusCode()).as("Повтор прийняття").isBetween(400,499);
        assertThat(fixture.stock(fixture.recipient, fixture.product)).isEqualTo(before + 1);
        assertThat(fixture.saved(sent.getId()).getReceivedAt()).isEqualTo(accepted.getReceivedAt());
        assertAccepted(sent, request.getReceivedDate());
        assertIsolation();
    }

    @Test
    @TestCaseId("TC-REL-RECEIVED-DATE-005")
    @Description("Два конкурентні FINISHED зі спільного snapshot: один успіх, контрольована відмова, рівно +1.")
    public void concurrentSameTransferCreditsOnce() throws Exception {
        var sent = fixture.sendOwned(LocalDate.now(KYIV).minusDays(2));
        double before = fixture.stock(fixture.recipient, fixture.product);
        double senderBefore = fixture.stock(fixture.sender, fixture.product);
        var results = race(sent, sent);
        var observed = readRaceOutcome(sent, sent, before, senderBefore);
        org.assertj.core.api.SoftAssertions.assertSoftly(soft -> {
            soft.assertThat(results.stream().filter(r -> r.status() == 200).count()).isEqualTo(1);
            soft.assertThat(results.stream().filter(r -> r.status() >= 400 && r.status() < 500).count()).isEqualTo(1);
            soft.assertThat(observed.recipient()).as("Recipient after conflicting requests").isEqualTo(before + 1);
            assertRaceOutcome(soft, observed, sent, sent, senderBefore, results.getFirst().receivedDate());
        });
    }

    @Test
    @TestCaseId("TC-REL-RECEIVED-DATE-006")
    @Description("Два PUT FINISHED + актуальні version + receivedDate=сьогодні через barrier. Після 409 користувач оновлює дані GET і повторює PUT лише відхиленого ID. До повтору +1/CREATED, після — два FINISHED і сумарно +2, без дублювання. До трьох власних пар для отримання 409; без конфлікту гілка повтору позначається SKIP.")
    public void concurrentDifferentTransfersBothPersist() throws Exception {
        for (int attempt = 1; attempt <= 3; attempt++) {
            Allure.step("Пара власних переміщень для перевірки 409: " + attempt);
            var one = fixture.sendOwned(LocalDate.now(KYIV).minusDays(1));
            var two = fixture.sendOwned(LocalDate.now(KYIV).minusDays(3));
            assertThat(one.getId()).isNotEqualTo(two.getId());
            double before = fixture.stock(fixture.recipient, fixture.product);
            double senderBefore = fixture.stock(fixture.sender, fixture.product);
            var results = race(one, two);
            // Read every invariant before assertions, including on an unexpected HTTP 500.
            var observed = readRaceOutcome(one, two, before, senderBefore);
            org.assertj.core.api.SoftAssertions.assertSoftly(soft -> {
                results.forEach(r -> soft.assertThat(r.status()).as("Resolve id=%s: %s", r.id(), r.body()).isIn(200, 409));
                soft.assertThat(results.stream().filter(r -> r.status() == 200).count())
                        .as("At least one concurrent receipt succeeds").isBetween(1L, 2L);
            });
            var conflicts = results.stream().filter(r -> r.status() == 409).toList();
            if (!conflicts.isEmpty()) {
                var rejected = conflicts.getFirst();
                var rejectedBeforeRetry = rejected.id().equals(one.getId()) ? observed.one() : observed.two();
                var acceptedBeforeRetry = rejected.id().equals(one.getId()) ? observed.two() : observed.one();
                var acceptedOriginal = rejected.id().equals(one.getId()) ? two : one;
                org.assertj.core.api.SoftAssertions.assertSoftly(soft -> {
                    soft.assertThat(observed.recipient()).as("Only the successful receipt credits stock").isEqualTo(before + 1);
                    soft.assertThat(rejectedBeforeRetry.getState()).as("409 leaves the transfer CREATED").isEqualTo(RelocationState.CREATED);
                    soft.assertThat(rejectedBeforeRetry.getReceivedAt()).as("409 does not persist a receipt date").isNull();
                    soft.assertThat(rejectedBeforeRetry.getVersion()).as("409 does not mutate the transfer version").isEqualTo(rejected.version());
                    assertRaceIsolation(soft, observed, senderBefore);
                    assertRaceRow(soft, acceptedBeforeRetry, acceptedOriginal, rejected.receivedDate());
                });

                var refreshed = Allure.step("Користувач оновлює дані відхиленого ID окремим GET", () -> fixture.saved(rejected.id()));
                assertThat(refreshed.getState()).isEqualTo(RelocationState.CREATED);
                assertThat(refreshed.getReceivedAt()).isNull();
                assertThat(refreshed.getVersion()).isNotNull();
                var request = fixture.currentReceipt(refreshed);
                var retry = Allure.step("Користувач повторно приймає тільки відхилене переміщення з актуальною version", () ->
                        apiExecutor.executeRelocationResolve(refreshed.getId(), recipientId, request, UserRole.ADMIN));
                var afterRetry = readRaceOutcome(one, two, before, senderBefore);
                Allure.addAttachment("User receipt retry request and response", "id=" + refreshed.getId()
                        + "; request=" + request + "; HTTP=" + retry.statusCode() + "; body=" + retry.asString());
                Allure.addAttachment("User retry branch coverage", "executed=true; attempt=" + attempt
                        + "; refreshedId=" + refreshed.getId() + "; refreshedVersion=" + refreshed.getVersion());
                org.assertj.core.api.SoftAssertions.assertSoftly(soft -> {
                    soft.assertThat(retry.statusCode()).as("Refreshed receipt retry: %s", retry.asString()).isEqualTo(200);
                    soft.assertThat(afterRetry.recipient()).as("Final recipient delta after user retry").isEqualTo(before + 2);
                    assertRaceOutcome(soft, afterRetry, one, two, senderBefore, request.getReceivedDate());
                    var acceptedAfterRetry = rejected.id().equals(one.getId()) ? afterRetry.two() : afterRetry.one();
                    soft.assertThat(acceptedAfterRetry).as("The first successful transfer is not received again")
                            .usingRecursiveComparison().isEqualTo(acceptedBeforeRetry);
                });
                assertAccepted(one, request.getReceivedDate());
                assertAccepted(two, request.getReceivedDate());
                return;
            }
            org.assertj.core.api.SoftAssertions.assertSoftly(soft -> {
                soft.assertThat(observed.recipient()).as("Two immediate receipts credit exactly two units").isEqualTo(before + 2);
                assertRaceOutcome(soft, observed, one, two, senderBefore, results.getFirst().receivedDate());
            });
            assertAccepted(one, results.getFirst().receivedDate());
            assertAccepted(two, results.getFirst().receivedDate());
        }
        Allure.addAttachment("User retry branch coverage", "executed=false; three pairs returned 200 + 200; no 409 to refresh/retry");
        throw new org.testng.SkipException("Three concurrent pairs passed with 200 + 200; the required 409 → refresh → user retry branch was not exercised");
    }

    private record TimedResult(Long id, Long version, LocalDate receivedDate,
                               java.time.Instant startedAt, long start, long end, int status, String body) {}

    private record RaceOutcome(RelocationResponse one, RelocationResponse two,
                               double recipient, double sender, double control, double untouched) {}

    private RaceOutcome readRaceOutcome(RelocationResponse one, RelocationResponse two,
                                        double recipientBefore, double senderBefore) {
        return Allure.step("Повторний GET обох переміщень та всіх залишків до assert", () -> {
            var observed = new RaceOutcome(fixture.saved(one.getId()), fixture.saved(two.getId()),
                    fixture.stock(fixture.recipient, fixture.product), fixture.stock(fixture.sender, fixture.product),
                    fixture.stock(fixture.control, fixture.product), fixture.stock(fixture.recipient, fixture.untouchedProduct));
            Allure.addAttachment("Concurrent receipt persisted outcome", "recipientBefore=" + recipientBefore
                    + "; senderBefore=" + senderBefore + "; observed=" + observed);
            return observed;
        });
    }

    private void assertRaceOutcome(org.assertj.core.api.SoftAssertions soft, RaceOutcome actual,
                                   RelocationResponse one, RelocationResponse two, double senderBefore, LocalDate day) {
        assertRaceIsolation(soft, actual, senderBefore);
        assertRaceRow(soft, actual.one(), one, day);
        assertRaceRow(soft, actual.two(), two, day);
    }

    private void assertRaceIsolation(org.assertj.core.api.SoftAssertions soft, RaceOutcome actual, double senderBefore) {
        soft.assertThat(actual.sender()).as("Sender is not debited again on receipt").isEqualTo(senderBefore);
        soft.assertThat(actual.control()).as("Control storage").isEqualTo(7);
        soft.assertThat(actual.untouched()).as("Sibling resource at recipient").isEqualTo(11);
    }

    private void assertRaceRow(org.assertj.core.api.SoftAssertions soft, RelocationResponse row,
                               RelocationResponse original, LocalDate day) {
        soft.assertThat(row.getState()).as("Persisted state id=%s", row.getId()).isEqualTo(RelocationState.FINISHED);
        soft.assertThat(row.getDate()).as("Send date id=%s", row.getId()).isEqualTo(original.getDate());
        soft.assertThat(row.getReceivedAt() == null ? null : row.getReceivedAt().atZone(KYIV).toLocalDate())
                .as("Receipt date id=%s", row.getId()).isEqualTo(day);
    }

    @Test
    @TestCaseId("TC-REL-RECEIVED-DATE-008")
    @Description("FINISHED + version без receivedDate: дату прийняття автоматично визначає сервер; date відправки зберігається. Відомий дефект dev 29.10.2026: HTTP 500 Something went wrong замість завершення прийняття поточною датою.")
    public void acceptanceWithoutClientDateUsesToday() {
        var sent = fixture.sendOwned(LocalDate.now(KYIV).minusDays(4));
        var owner = users.createBusinessActor(getPlaywrightSessionProvider(),
                com.erp.enums.BusinessRole.BUSINESS_UNIT_OWNER, List.of(fixture.recipient));
        actorIds.add(owner.userId());
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, owner.username(), owner.password());
        var snapshot = Allure.step("GET актуальної version CREATED перед прийняттям", () -> fixture.saved(sent.getId()));
        assertThat(snapshot.getState()).isEqualTo(RelocationState.CREATED);
        assertThat(snapshot.getReceivedAt()).isNull();
        assertThat(snapshot.getVersion()).isNotNull();
        double before = fixture.stock(fixture.recipient, fixture.product);
        double senderBefore = fixture.stock(fixture.sender, fixture.product);
        var request = fixture.currentReceipt(snapshot).toBuilder().receivedDate(null).build();
        LocalDate dayBefore = LocalDate.now(KYIV);
        var accepted = Allure.step("Власник отримувача: PUT FINISHED + актуальна version без receivedDate", () ->
                apiExecutor.executeRelocationResolve(sent.getId(), recipientId, request, UserRole.DYNAMIC_LOCATION_OWNER));
        LocalDate dayAfter = LocalDate.now(KYIV);
        String wire = com.erp.api.clients.RequestDiagnostics.lastRequest();
        Allure.addAttachment("Acceptance request without receivedDate", wire);
        // Collect persisted state even on HTTP 500, before cleanup changes the owned transfer.
        var saved = fixture.saved(sent.getId());
        double recipientAfter = fixture.stock(fixture.recipient, fixture.product);
        double senderAfter = fixture.stock(fixture.sender, fixture.product);
        double controlAfter = fixture.stock(fixture.control, fixture.product);
        double siblingAfter = fixture.stock(fixture.recipient, fixture.untouchedProduct);
        Allure.addAttachment("Missing date persisted outcome", "id=" + sent.getId()
                + "; snapshot=" + snapshot + "; status=" + accepted.statusCode() + "; body=" + accepted.asString()
                + "; saved=" + saved + "; Kyiv request days=" + dayBefore + ".." + dayAfter
                + "; recipient=" + before + "->" + recipientAfter + "; sender=" + senderBefore + "->" + senderAfter
                + "; control=" + controlAfter + "; sibling=" + siblingAfter);
        org.assertj.core.api.SoftAssertions.assertSoftly(soft -> {
            soft.assertThat(wire).as("Серіалізований JSON не містить receivedDate, навіть null")
                    .isNotNull().doesNotContain("receivedDate");
            soft.assertThat(accepted.statusCode()).as(accepted.asString()).isEqualTo(200);
            soft.assertThat(saved.getState()).isEqualTo(RelocationState.FINISHED);
            soft.assertThat(saved.getDate()).as("Дата надсилання незмінна").isEqualTo(snapshot.getDate());
            soft.assertThat(saved.getReceivedAt()).as("Сервер зберіг дату отримання").isNotNull();
            if (saved.getReceivedAt() != null) soft.assertThat(saved.getReceivedAt().atZone(KYIV).toLocalDate())
                    .isBetween(dayBefore, dayAfter);
            soft.assertThat(recipientAfter).as("Рівно одне зарахування").isEqualTo(before + 1);
            soft.assertThat(senderAfter).as("Відправник не списується повторно").isEqualTo(senderBefore);
            soft.assertThat(controlAfter).as("Контрольний склад").isEqualTo(7);
            soft.assertThat(siblingAfter).as("Сусідній ресурс отримувача").isEqualTo(11);
        });
        assertAccepted(sent, saved.getReceivedAt().atZone(KYIV).toLocalDate());
    }

    @Test
    @TestCaseId("TC-REL-RECEIVED-DATE-007")
    @Description("Власник сторонньої динамічної локації не приймає за ID; власник отримувача приймає сьогодні.")
    public void onlyRecipientOwnerCanAccept() {
        var sent = fixture.sendOwned(LocalDate.now(KYIV).minusDays(3));
        double before = fixture.stock(fixture.recipient, fixture.product);
        var outsider = users.createBusinessActor(getPlaywrightSessionProvider(),
                com.erp.enums.BusinessRole.BUSINESS_UNIT_OWNER, List.of(fixture.control));
        actorIds.add(outsider.userId());
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, outsider.username(), outsider.password());
        var denied = apiExecutor.executeRelocationResolve(sent.getId(), recipientId,
                fixture.currentReceipt(sent), UserRole.DYNAMIC_LOCATION_OWNER);
        assertThat(denied.statusCode()).as(denied.asString()).isEqualTo(403);
        assertThat(fixture.saved(sent.getId()).getState()).isEqualTo(RelocationState.CREATED);
        assertThat(fixture.saved(sent.getId()).getReceivedAt()).isNull();
        assertThat(fixture.stock(fixture.recipient, fixture.product)).isEqualTo(before);
        var owner = users.createBusinessActor(getPlaywrightSessionProvider(),
                com.erp.enums.BusinessRole.BUSINESS_UNIT_OWNER, List.of(fixture.recipient));
        actorIds.add(owner.userId());
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, owner.username(), owner.password());
        var accepted = apiExecutor.executeRelocationResolve(sent.getId(), recipientId,
                fixture.currentReceipt(sent), UserRole.DYNAMIC_LOCATION_OWNER);
        assertThat(accepted.statusCode()).as(accepted.asString()).isEqualTo(200);
        assertAccepted(sent, LocalDate.now(KYIV));
        assertThat(fixture.stock(fixture.recipient, fixture.product)).isEqualTo(before + 1);
        assertIsolation();
    }

    private java.util.List<TimedResult> race(RelocationResponse one, RelocationResponse two) throws Exception {
        // Separate request specifications and warmed auth; browser calls stay outside worker threads.
        var clients = List.of(new ApiExecutor(new SessionClient(), authService),
                new ApiExecutor(new SessionClient(), authService));
        for (var client : clients) assertThat(client.execute(ApiEndpointDefinition.USER_GET_ME, UserRole.ADMIN, null)
                .statusCode()).as("Warm ADMIN client").isEqualTo(200);
        var snapshots = List.of(fixture.saved(one.getId()), fixture.saved(two.getId()));
        snapshots.forEach(snapshot -> {
            assertThat(snapshot.getState()).isEqualTo(RelocationState.CREATED);
            assertThat(snapshot.getVersion()).isNotNull();
        });
        var first = fixture.currentReceipt(snapshots.get(0)); var second = fixture.currentReceipt(snapshots.get(1));
        assertThat(first.getReceivedDate()).isEqualTo(second.getReceivedDate());
        Allure.addAttachment("Concurrent receipt request snapshots", "ids=" + snapshots.stream().map(RelocationResponse::getId).toList()
                + "; first=" + first + "; second=" + second + "; recipient=" + recipientId);
        var gate = new java.util.concurrent.CyclicBarrier(2);
        try (var pool = java.util.concurrent.Executors.newFixedThreadPool(2)) {
            java.util.List<java.util.concurrent.Future<TimedResult>> futures = new java.util.ArrayList<>();
            for (int i = 0; i < 2; i++) {
                var snapshot = snapshots.get(i); var body = i == 0 ? first : second;
                var client = clients.get(i);
                futures.add(pool.submit(() -> {
                    gate.await(15, java.util.concurrent.TimeUnit.SECONDS);
                    var startedAt = java.time.Instant.now();
                    long start = System.nanoTime();
                    var response = client.executeRelocationResolve(snapshot.getId(), recipientId, body, UserRole.ADMIN);
                    return new TimedResult(snapshot.getId(), snapshot.getVersion(), body.getReceivedDate(), startedAt,
                            start, System.nanoTime(), response.statusCode(), response.asString());
                }));
            }
            var a = futures.get(0).get(45, java.util.concurrent.TimeUnit.SECONDS);
            var b = futures.get(1).get(45, java.util.concurrent.TimeUnit.SECONDS);
            Allure.addAttachment("Concurrent request intervals and responses", a + "\n" + b
                    + "\noverlapMs=" + (Math.min(a.end(), b.end()) - Math.max(a.start(), b.start())) / 1_000_000.0);
            assertThat(Math.max(a.start(), b.start())).as("Client request intervals overlap")
                    .isLessThan(Math.min(a.end(), b.end()));
            return List.of(a,b);
        }
    }

    private void assertAccepted(RelocationResponse sent, LocalDate day) {
        var saved = fixture.saved(sent.getId());
        assertThat(saved.getState()).isEqualTo(RelocationState.FINISHED);
        assertThat(saved.getDate()).isEqualTo(sent.getDate());
        assertReceivedOn(saved, day);
        var journal = ReceivedDateJournalLookup.byDescription(fixture, UserRole.ADMIN,
                recipientId, resourceId, sent.getDescription());
        assertThat(journal).isNotNull();
        assertThat(journal.getState()).isEqualTo(RelocationState.FINISHED);
        assertThat(journal.getDate()).isEqualTo(sent.getDate());
        assertReceivedOn(journal, day);
    }

    private void assertIsolation() {
        io.qameta.allure.Allure.step("Контрольний склад і сусідній ресурс не змінилися", () -> {
            assertThat(fixture.stock(fixture.control, fixture.product)).isEqualTo(7);
            assertThat(fixture.stock(fixture.recipient, fixture.untouchedProduct)).isEqualTo(11);
        });
    }

    private static void assertReceivedOn(RelocationResponse relocation, LocalDate expected) {
        assertThat(relocation.getReceivedAt()).as("receivedAt запису id=%s", relocation.getId()).isNotNull();
        assertThat(relocation.getReceivedAt().atZone(KYIV).toLocalDate())
                .as("Дата у колонці «Отримано» для id=%s", relocation.getId())
                .isEqualTo(expected);
    }
}
