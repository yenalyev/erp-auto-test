package com.erp.tests.functional.defect;

import com.erp.annotations.TestCaseId;
import com.erp.api.clients.SessionClient.UploadFile;
import com.erp.fixtures.DefectAttachmentFixture;
import com.erp.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.*;
import java.util.concurrent.*;

import static com.erp.fixtures.DefectAttachmentFixture.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Defects")
@Feature("REQ-DEF-ATT: Multiple attachments")
/** Browser contract: multipart JSON request + repeated attachment parts, PUT replays the same business snapshot.
 * Expected: max 5 PDF/JPG/PNG and 50 MiB including stored files. Known source gaps: XLSX allowed,
 * no count guard, size validates only new parts. Tests assert the agreed requirements. */
public class DefectAttachmentsApiTest extends BaseTest {
    private DefectAttachmentFixture fixture;
    private com.erp.fixtures.UserFixture users;

    @BeforeClass(alwaysRun = true)
    public void prepareAttachments() {
        fixture = new DefectAttachmentFixture(testContext, apiExecutor);
        users = new com.erp.fixtures.UserFixture(testContext, apiExecutor);
        fixture.prepare();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupAttachments() {
        try { if (fixture != null) fixture.cleanup(); }
        finally { if (users != null) users.deactivateTrackedUsers(); }
    }

    @Test @TestCaseId("TC-DEF-ATT-API-01")
    @Description("Multipart JSON request + repeated attachment parts, exactly as defectApi.create; GET and compare bytes.")
    public void fiveFilesPersistAndDownloadUnchanged() {
        Allure.step("Create five ordered files; GET metadata and compare every download", () -> {
            String control = fixture.stock(fixture.control.getId());
            var files = files(5);
            long id = fixture.create(files);
            var stored = fixture.attachments(id);
            assertThat(stored).extracting(f -> f.get("name")).containsExactlyElementsOf(files.stream().map(UploadFile::name).toList());
            for (int i = 0; i < files.size(); i++) assertThat(fixture.download(id, stored.get(i))).isEqualTo(files.get(i).bytes());
            assertThat(fixture.stock(fixture.control.getId())).isEqualTo(control);
        });
    }

    @Test @TestCaseId("TC-DEF-ATT-API-02")
    @Description("Відомий дефект у source: немає count guard. Очікування: шість attachment parts відхилено атомарно.")
    public void sixFilesAreRejectedAtomically() { rejectCreate(files(6)); }

    @Test @TestCaseId("TC-DEF-ATT-API-03")
    public void aggregateAboveFiftyIsRejectedAtomically() {
        rejectCreate(List.of(pdf("first.pdf", 30 * MB), pdf("second.pdf", 21 * MB)));
    }

    @Test @TestCaseId("TC-DEF-ATT-API-04")
    @Description("Відомий дефект у source: XLSX дозволений. Очікування користувача: лише PDF/JPG/PNG.")
    public void unsupportedFormatIsRejectedAtomically() {
        // Valid XLSX signature/content prevents confusing format validation with corrupt file detection.
        try (var bytes = new java.io.ByteArrayOutputStream(); var workbook = new org.apache.poi.xssf.usermodel.XSSFWorkbook()) {
            workbook.createSheet("unsupported").createRow(0).createCell(0).setCellValue(fixture.marker);
            workbook.write(bytes);
            rejectCreate(List.of(new UploadFile("unsupported.xlsx",
                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", bytes.toByteArray())));
        } catch (java.io.IOException e) { throw new IllegalStateException(e); }
    }

    @Test @TestCaseId("TC-DEF-ATT-API-05")
    @Description("PUT повторює бізнес-payload; чотири збережені + два нові attachment parts повинні відхилятися.")
    public void editIncludesExistingCount() {
        long id = fixture.create(files(4));
        rejectUpdate(id, List.of(pdf("fifth.pdf", 128), pdf("sixth.pdf", 129)));
    }

    @Test @TestCaseId("TC-DEF-ATT-API-06")
    @Description("Відомий дефект у source: лише розмір нових parts. Очікування: stored30 + new21 відхилено атомарно.")
    public void editIncludesExistingBytes() {
        long id = fixture.create(List.of(pdf("stored.pdf", 30 * MB)));
        rejectUpdate(id, List.of(pdf("new.pdf", 21 * MB)));
    }

    @Test @TestCaseId("TC-DEF-ATT-API-07")
    public void editCanAppendWithoutChangingStockOrSibling() {
        long sibling = fixture.create(List.of());
        String siblingBefore = fixture.get(sibling).asString();
        long id = fixture.create(files(1));
        var stock = fixture.stockAmounts(fixture.location.getId());
        var response = fixture.save(id, fixture.request(), List.of(pdf("added.pdf", 256)));
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        assertThat(fixture.attachments(id)).extracting(f -> f.get("name")).containsExactly("акт-0.pdf", "added.pdf");
        assertThat(fixture.stockAmounts(fixture.location.getId())).isEqualTo(stock);
        assertThat(fixture.get(sibling).asString()).isEqualTo(siblingBefore);
    }

    @Test @TestCaseId("TC-DEF-ATT-API-08")
    public void concurrentAppendCannotExceedFive() throws Exception {
        long id = fixture.create(files(4));
        var stock = fixture.stockAmounts(fixture.location.getId());
        var barrier = new CyclicBarrier(2);
        var executor = Executors.newFixedThreadPool(2);
        record Attempt(long start, long end, int status) {}
        try {
            var futures = new ArrayList<Future<Attempt>>();
            for (int i = 0; i < 2; i++) {
                String name = "race-" + i + ".pdf";
                futures.add(executor.submit(() -> {
                    barrier.await(15, TimeUnit.SECONDS);
                    long start = System.nanoTime();
                    var response = fixture.save(id, fixture.request(), List.of(pdf(name, 128)));
                    return new Attempt(start, System.nanoTime(), response.statusCode());
                }));
            }
            var a = futures.get(0).get(60, TimeUnit.SECONDS);
            var b = futures.get(1).get(60, TimeUnit.SECONDS);
            Allure.addAttachment("Concurrent append intervals (client overlap only)", a + "\n" + b);
            assertThat(Math.max(a.start(), b.start())).isLessThan(Math.min(a.end(), b.end()));
            org.assertj.core.api.SoftAssertions.assertSoftly(s -> {
                s.assertThat(fixture.attachments(id)).hasSize(5);
                s.assertThat(List.of(a.status(), b.status())).contains(200).anyMatch(status -> status == 400 || status == 409 || status == 422);
                s.assertThat(fixture.stockAmounts(fixture.location.getId())).isEqualTo(stock);
            });
        } finally { executor.shutdownNow(); }
    }

    @Test @TestCaseId("TC-DEF-ATT-API-09")
    public void oneLargeFileHasNoSeparateLimit() {
        long id = fixture.create(List.of(pdf("large.pdf", 49 * MB)));
        assertThat(fixture.attachments(id)).hasSize(1);
        assertThat(fixture.download(id, fixture.attachments(id).getFirst())).hasSize(49 * MB);
    }

    @Test @TestCaseId("TC-DEF-ATT-API-10")
    public void exactlyFiftyMiBOfFileContentIsAllowed() {
        var file = pdf("exact-limit.pdf", 50 * MB);
        long id = fixture.create(List.of(file));
        assertThat(fixture.download(id, fixture.attachments(id).getFirst())).isEqualTo(file.bytes());
    }

    @Test @TestCaseId("TC-DEF-ATT-API-11")
    public void unrelatedLocationActorCannotReadOrAppendAttachments() {
        long id = fixture.create(files(1));
        var actor = users.createBusinessActor(getPlaywrightSessionProvider(),
                com.erp.enums.BusinessRole.BUSINESS_UNIT_OWNER, List.of(fixture.control));
        var role = com.erp.enums.UserRole.DYNAMIC_LOCATION_OWNER;
        apiExecutor.setSessionForRole(role, actor.username(), actor.password());
        String before = fixture.get(id).asString();
        String control = fixture.stock(fixture.control.getId());
        String url = fixture.attachments(id).getFirst().get("url").toString();
        var read = apiExecutor.execute(com.erp.api.endpoints.ApiEndpointDefinition.DEFECT_ATTACHMENT_GET,
                role, null, id, url.substring(url.lastIndexOf('/') + 1));
        var update = apiExecutor.executeDefectAttachments(id, fixture.request(), role, files(1));
        org.assertj.core.api.SoftAssertions.assertSoftly(s -> {
            s.assertThat(read.statusCode()).isIn(403, 404);
            s.assertThat(update.statusCode()).isEqualTo(403);
            s.assertThat(fixture.get(id).asString()).isEqualTo(before);
            s.assertThat(fixture.stock(fixture.control.getId())).isEqualTo(control);
        });
    }

    private void rejectCreate(List<UploadFile> files) {
        Allure.step("Rejected multipart must leave both defect list and stock unchanged", () -> {
            var ids = fixture.ids();
            String stock = fixture.stock(fixture.location.getId());
            String control = fixture.stock(fixture.control.getId());
            var response = fixture.save(null, fixture.request(), files);
            // Soft assertions expose partial commits as well as an incorrect status.
            org.assertj.core.api.SoftAssertions.assertSoftly(s -> {
                s.assertThat(response.statusCode()).as(response.asString()).isIn(400, 413, 422);
                s.assertThat(fixture.ids()).isEqualTo(ids);
                s.assertThat(fixture.stock(fixture.location.getId())).isEqualTo(stock);
                s.assertThat(fixture.stock(fixture.control.getId())).isEqualTo(control);
            });
        });
    }

    private void rejectUpdate(long id, List<UploadFile> files) {
        Allure.step("Stored attachments + new files must obey aggregate limits atomically", () -> {
            String before = fixture.get(id).asString();
            String stock = fixture.stock(fixture.location.getId());
            var response = fixture.save(id, fixture.request(), files);
            org.assertj.core.api.SoftAssertions.assertSoftly(s -> {
                s.assertThat(response.statusCode()).as(response.asString()).isIn(400, 413, 422);
                s.assertThat(fixture.get(id).asString()).isEqualTo(before);
                s.assertThat(fixture.stock(fixture.location.getId())).isEqualTo(stock);
            });
        });
    }
}
