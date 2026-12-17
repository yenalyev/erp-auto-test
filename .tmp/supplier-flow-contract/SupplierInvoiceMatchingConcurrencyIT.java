package org.pm.tk.controller.supplierinvoice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pm.tk.dto.request.RelocationInputRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceCandidateResponse;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceLineItemRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceMatchRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceResponse;
import org.pm.tk.entity.Storage;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceStatus;
import org.pm.tk.entity.resource.Resource;
import org.pm.tk.facade.supplierinvoice.SupplierInvoiceFacade;
import org.pm.tk.service.supplierinvoice.SupplierInvoiceMatchingService;
import org.pm.tk.testing.IntegrationTest;
import org.pm.tk.testing.TestUsers;
import org.pm.tk.testing.api.RelocationsApi;
import org.pm.tk.testing.api.Response;
import org.pm.tk.testing.api.SupplierInvoicesApi;
import org.pm.tk.testing.fixture.Db;
import org.pm.tk.testing.fixture.Resources;
import org.pm.tk.testing.fixture.Storages;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

import static org.assertj.core.api.Assertions.assertThat;
import static org.pm.tk.testing.ConcurrentTransactions.awaitTransactionWaiter;
import static org.pm.tk.testing.ConcurrentTransactions.commit;
import static org.pm.tk.testing.ConcurrentTransactions.holdInTransaction;
import static org.pm.tk.testing.fixture.Relocations.line;
import static org.pm.tk.testing.fixture.Relocations.newBatch;
import static org.pm.tk.testing.fixture.SupplierInvoices.invoice;
import static org.pm.tk.testing.fixture.SupplierInvoices.resourceLine;
import static org.pm.tk.utils.DateTimeUtil.todayInDefaultZone;

// Links take the receipt's row lock, so the later one sees the coverage the earlier one added.
@IntegrationTest
class SupplierInvoiceMatchingConcurrencyIT {

    @Autowired
    SupplierInvoicesApi invoicesApi;
    @Autowired
    RelocationsApi relocationsApi;
    @Autowired
    SupplierInvoiceMatchingService matchingService;
    @Autowired
    SupplierInvoiceFacade invoiceFacade;
    @Autowired
    TransactionTemplate transaction;
    @Autowired
    TestUsers users;
    @Autowired
    Storages storages;
    @Autowired
    Resources resources;
    @Autowired
    Db db;

    private Storage supplier;
    private Storage service;
    private Resource powerUnit;
    private Long receipt;

    @BeforeEach
    void setUp() {
        supplier = storages.newSupplier();
        service = storages.newService();
        powerUnit = resources.newResource();
        receipt = relocationsApi.receive(RelocationInputRequest.builder()
                .items(List.of(line(powerUnit, "12", newBatch(null, "12"))))
                .senderId(supplier.getId())
                .recipientId(storages.newWarehouse().getId())
                .date(todayInDefaultZone())
                .build()).getId();
    }

    @Test
    void twoLinksThatTogetherExceedTheReceiptLetOnlyOneThrough() throws Exception {
        SupplierInvoiceResponse first = entered("ВН-1");
        SupplierInvoiceResponse second = entered("ВН-2");
        SupplierInvoiceCandidateResponse candidate = invoicesApi.candidates(first.id(), first.lines().getFirst().id())
                .getFirst();

        Response racing = whileHeld(
                () -> users.runAs(users.admin(), () -> matchingService.addMatches(first.id(),
                        first.lines().getFirst().id(), request(candidate, "8"))),
                () -> invoicesApi.tryMatch(second.id(), second.lines().getFirst().id(), request(candidate, "8")));

        racing.expect(HttpStatus.BAD_REQUEST);
        assertThat(invoicesApi.get(first.id()).matched()).isEqualByComparingTo("8");
        assertThat(invoicesApi.get(second.id()).matched()).isEqualByComparingTo("0");
    }

    @Test
    void editWaitingBehindALinkIsRefusedAsStale() throws Exception {
        SupplierInvoiceResponse invoice = entered("ВН-1");
        Long lineId = invoice.lines().getFirst().id();
        SupplierInvoiceCandidateResponse candidate = invoicesApi.candidates(invoice.id(), lineId).getFirst();

        Response racing = whileHeld(
                () -> users.runAs(users.admin(), () -> matchingService.addMatches(invoice.id(), lineId,
                        request(candidate, "8"))),
                () -> invoicesApi.tryUpdate(invoice.id(), invoice(supplier, "ВН-1", service,
                        resourceLine(powerUnit, "5").toBuilder().id(lineId).build())
                        .version(invoice.version()).build()));

        racing.expect(HttpStatus.CONFLICT);
        SupplierInvoiceResponse stored = invoicesApi.get(invoice.id());
        assertThat(stored.lines().getFirst().amount()).isEqualByComparingTo("10");
        assertThat(stored.matched()).isEqualByComparingTo("8");
    }

    @Test
    void identifyWaitingBehindACancelIsRefused() throws Exception {
        SupplierInvoiceResponse invoice = entered("ВН-1");
        Long lineId = invoice.lines().getFirst().id();
        Resource other = resources.newResource();

        Response racing = whileHeld(
                () -> users.runAs(users.admin(), () -> invoiceFacade.cancel(invoice.id())),
                () -> invoicesApi.tryIdentify(invoice.id(), lineId,
                        new SupplierInvoiceLineItemRequest(SupplierInvoiceLineKind.RESOURCE, other.getId(), null)));

        assertThat(racing.expect(HttpStatus.BAD_REQUEST).errorMessages())
                .containsExactly("Накладну в статусі «Скасовано» змінювати не можна");
        SupplierInvoiceResponse stored = invoicesApi.get(invoice.id());
        assertThat(stored.status()).isEqualTo(SupplierInvoiceStatus.CANCELLED);
        assertThat(stored.lines().getFirst().resourceId()).isEqualTo(powerUnit.getId());
    }

    private SupplierInvoiceResponse entered(String number) {
        return invoicesApi.create(invoice(supplier, number, service, resourceLine(powerUnit, "10")).enter(true).build());
    }

    private Response whileHeld(Runnable holding, Supplier<Response> waiting) throws Exception {
        CountDownLatch release = new CountDownLatch(1);
        CompletableFuture<Void> holder = holdInTransaction(transaction, release, holding);
        CompletableFuture<Response> racing;
        try {
            racing = CompletableFuture.supplyAsync(waiting);
            assertThat(awaitTransactionWaiter(db.sql())).as("the second link never waited for the first").isTrue();
            assertThat(racing).isNotDone();
        } finally {
            commit(holder, release);
        }
        holder.get();
        return racing.get(10, TimeUnit.SECONDS);
    }

    private static SupplierInvoiceMatchRequest request(SupplierInvoiceCandidateResponse candidate, String amount) {
        return new SupplierInvoiceMatchRequest(List.of(new SupplierInvoiceMatchRequest.Entry(
                candidate.relocationId(), candidate.batchId(), null, new BigDecimal(amount))), null, false);
    }
}
