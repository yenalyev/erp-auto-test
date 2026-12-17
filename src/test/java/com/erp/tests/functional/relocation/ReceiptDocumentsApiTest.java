package com.erp.tests.functional.relocation;

import com.erp.annotations.TestCaseId;
import com.erp.api.clients.*;
import com.erp.api.clients.SessionClient.UploadFile;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.zip.*;
import java.io.*;
import static com.erp.fixtures.DefectAttachmentFixture.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation") @Feature("REQ-REL-DOCS: receipt documents")
public class ReceiptDocumentsApiTest extends BaseFunctionalTest {
    private ReceiptDocumentsFixture f;
    @BeforeClass(alwaysRun=true) public void prepareDocuments() { f=new ReceiptDocumentsFixture(testContext,apiExecutor);f.prepare(); }
    @AfterClass(alwaysRun=true) public void cleanupDocuments() { if(f!=null) f.cleanup(); }

    public static List<UploadFile> supported() {
        try {
            var image=new java.awt.image.BufferedImage(1,1,java.awt.image.BufferedImage.TYPE_INT_RGB);
            var png=new ByteArrayOutputStream();var jpg=new ByteArrayOutputStream();
            javax.imageio.ImageIO.write(image,"png",png);javax.imageio.ImageIO.write(image,"jpg",jpg);
            return List.of(pdf("накладна.pdf",128),new UploadFile("фото.png","image/png",png.toByteArray()),
                    new UploadFile("рахунок.jpg","image/jpeg",jpg.toByteArray()),xlsx("сертифікат.xlsx"),pdf("ще.pdf",129));
        } catch(IOException e) { throw new UncheckedIOException(e); }
    }
    public static long fileId(Map<String,Object> row) { return ((Number)row.get("id")).longValue(); }
    public static void assertZip(byte[] bytes,List<UploadFile> files) throws IOException {
        var actual=new LinkedHashMap<String,byte[]>();
        try(var zip=new ZipInputStream(new ByteArrayInputStream(bytes))) {
            ZipEntry entry;while((entry=zip.getNextEntry())!=null) {
                assertThat(actual.put(entry.getName(),zip.readAllBytes())).as("No duplicate ZIP entries").isNull();
            }
        }
        assertThat(actual.keySet()).containsExactlyInAnyOrderElementsOf(files.stream().map(UploadFile::name).toList());
        for(var file:files) assertThat(actual.get(file.name())).as(file.name()).isEqualTo(file.bytes());
    }
    private void verify(long id,List<UploadFile> expected) {
        var stored=f.files(id);
        assertThat(stored).extracting(x->x.get("name")).containsExactlyInAnyOrderElementsOf(expected.stream().map(UploadFile::name).toList());
        for(var file:expected) {
            var saved=stored.stream().filter(x->file.name().equals(x.get("name"))).findFirst().orElseThrow();
            assertThat(ReceiptDocumentsFixture.ok(f.download(id,fileId(saved),f.recipient.getId(),UserRole.ADMIN)).asByteArray()).isEqualTo(file.bytes());
        }
        f.isolation();
    }
    private void rejectedCreate(List<UploadFile> files) {
        var before=f.rows();double stock=f.stock();var r=f.save(null,f.body(),files);
        Allure.step("Rejected creation is atomic",()->{
            assertThat(f.rows()).isEqualTo(before);assertThat(f.stock()).isEqualTo(stock);f.isolation();
            assertThat(r.statusCode()).as(r.asString()).isEqualTo(400);
        });
    }
    @Test @TestCaseId("TC-REL-DOCS-API-001")
    @Description("UI multipart: request(senderId,recipientId,date,items/batches,invoiceNumber) + repeated files; repeat GET and compare every downloaded byte and ZIP entry.")
    public void fiveFilesRoundTrip() throws Exception {
        var files=supported();double stock=f.stock();long id=f.create(files);verify(id,files);
        assertThat(f.stock()).isEqualTo(stock+1);assertZip(ReceiptDocumentsFixture.ok(f.zip(id)).asByteArray(),files);
    }
    @Test @TestCaseId("TC-REL-DOCS-API-002")
    public void sixFilesRejectedAtomically() { rejectedCreate(files(6)); }

    @Test @TestCaseId("TC-REL-DOCS-API-003")
    public void sizeBoundaryAndNoPerFileLimit() {
        var exact=List.of(pdf("рівно-50.pdf",50*MB));long id=f.create(exact);verify(id,exact);
        rejectedCreate(List.of(pdf("завеликий.pdf",50*MB+1)));
    }
    @Test @TestCaseId("TC-REL-DOCS-API-004")
    public void editRespectsCountAndRemovals() {
        var initial=files(5);long id=f.create(initial),sibling=f.create(List.of(pdf("control.pdf",128)));
        var siblingBefore=f.get(sibling);var before=f.get(id);double stock=f.stock();
        var extra=pdf("replacement.pdf",137);var rejected=f.save(id,f.edit(id,List.of()),List.of(extra));
        assertThat(f.get(id)).isEqualTo(before);assertThat(rejected.statusCode()).as(rejected.asString()).isEqualTo(400);
        var removedFile=f.files(id).getFirst();long removed=fileId(removedFile);
        ReceiptDocumentsFixture.ok(f.save(id,f.edit(id,List.of(removed)),List.of(extra)));
        var expected=new ArrayList<>(initial.stream().filter(x->!x.name().equals(removedFile.get("name"))).toList());expected.add(extra);verify(id,expected);
        assertThat(f.download(id,removed,f.recipient.getId(),UserRole.ADMIN).statusCode()).isEqualTo(404);
        assertThat(f.get(sibling)).isEqualTo(siblingBefore);assertThat(f.stock()).isEqualTo(stock);
    }
    @Test @TestCaseId("TC-REL-DOCS-API-005")
    public void editRespectsStoredBytes() {
        var initial=pdf("stored-30.pdf",30*MB);long id=f.create(List.of(initial));
        var before=f.get(id);double stock=f.stock();var next=pdf("added-21.pdf",21*MB);
        var rejected=f.save(id,f.edit(id,List.of()),List.of(next));
        assertThat(f.get(id)).isEqualTo(before);assertThat(rejected.statusCode()).as(rejected.asString()).isEqualTo(400);
        ReceiptDocumentsFixture.ok(f.save(id,f.edit(id,List.of(fileId(f.files(id).getFirst()))),List.of(next)));
        verify(id,List.of(next));assertThat(f.stock()).isEqualTo(stock);
    }
    @Test @TestCaseId("TC-REL-DOCS-API-006")
    public void fileIdsAndScopeAreIsolated() {
        long a=f.create(files(1)),b=f.create(List.of(pdf("sibling.pdf",129)));
        var beforeA=f.get(a);var beforeB=f.get(b);long foreign=fileId(f.files(b).getFirst());
        assertThat(f.download(a,foreign,f.recipient.getId(),UserRole.ADMIN).statusCode()).isIn(403,404);
        assertThat(f.download(b,foreign,f.control.getId(),UserRole.ADMIN).statusCode()).isIn(403,404);
        assertThat(f.download(b,foreign,f.recipient.getId(),UserRole.ANONYMOUS).statusCode()).isIn(401,403);
        var r=f.save(a,f.edit(a,List.of(foreign)),List.of());assertThat(r.statusCode()).as(r.asString()).isIn(400,403,404);
        assertThat(f.get(a)).isEqualTo(beforeA);assertThat(f.get(b)).isEqualTo(beforeB);f.isolation();
    }
    @Test @TestCaseId("TC-REL-DOCS-API-007")
    public void concurrentEditsPreserveLimit() throws Exception {
        var clients=List.of(apiExecutor,new ApiExecutor(new SessionClient(),authService));
        for(var client:clients) client.sessionCookies(UserRole.ADMIN);
        long id=f.create(files(4));var payload=f.edit(id,List.of());double stock=f.stock();
        var additions=List.of(pdf("left.pdf",128),pdf("right.pdf",129));
        var responses=race(clients,List.of(id,id),List.of(payload,payload),additions);
        long successes=responses.stream().filter(r->r.statusCode()==200).count();
        assertThat(f.files(id)).hasSize(5);assertThat(successes).as("One append wins, another must reject").isEqualTo(1);
        for(int i=0;i<2;i++) {
            assertThat(responses.get(i).statusCode()).isIn(200,400,409);
            if(responses.get(i).statusCode()==200) assertThat(f.files(id)).extracting(x->x.get("name")).contains(additions.get(i).name());
        }
        long a=f.create(files(1)),b=f.create(files(1));var controlBefore=f.get(id);
        var compatible=race(clients,List.of(a,b),List.of(f.edit(a,List.of()),f.edit(b,List.of())),additions);
        compatible.forEach(ReceiptDocumentsFixture::ok);
        assertThat(f.files(a)).extracting(x->x.get("name")).containsExactlyInAnyOrder("акт-0.pdf","left.pdf");
        assertThat(f.files(b)).extracting(x->x.get("name")).containsExactlyInAnyOrder("акт-0.pdf","right.pdf");
        assertThat(f.get(id)).isEqualTo(controlBefore);assertThat(f.stock()).isEqualTo(stock+2);f.isolation();
    }
    private List<Response> race(List<ApiExecutor> clients,List<Long> ids,List<Map<String,Object>> bodies,List<UploadFile> additions) throws Exception {
        var barrier=new CyclicBarrier(2);var pool=Executors.newFixedThreadPool(2);
        record Timed(long start,long end,Response r) {}
        try {
            List<Future<Timed>> calls=new ArrayList<>();
            for(int i=0;i<2;i++) { final int n=i;calls.add(pool.submit(()->{
                barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();
                var r=f.save(clients.get(n),ids.get(n),bodies.get(n),List.of(additions.get(n)),false);
                return new Timed(start,System.nanoTime(),r);
            })); }
            var a=calls.get(0).get(90,TimeUnit.SECONDS);var b=calls.get(1).get(90,TimeUnit.SECONDS);
            double overlap=(Math.min(a.end,b.end)-Math.max(a.start,b.start))/1e6;
            Allure.addAttachment("Receipt document race","overlapMs="+overlap+"; DB overlap unproven\n"+a.r.asString()+"\n"+b.r.asString());
            assertThat(overlap).isPositive();return List.of(a.r,b.r);
        } finally { pool.shutdownNow(); }
    }
    @Test @TestCaseId("TC-REL-DOCS-API-008")
    public void legacyMultipartStillDownloads() {
        var file=pdf("старе-фото.pdf",128);
        var r=ReceiptDocumentsFixture.ok(f.save(apiExecutor,null,f.body(),List.of(file),true));verify(r.jsonPath().getLong("id"),List.of(file));
    }
    @Test @TestCaseId("TC-REL-DOCS-API-009")
    public void concurrentEditsPreserveTotalBytes() throws Exception {
        var clients=List.of(apiExecutor,new ApiExecutor(new SessionClient(),authService));
        for(var client:clients) client.sessionCookies(UserRole.ADMIN);
        long id=f.create(List.of(pdf("base-30.pdf",30*MB)));var body=f.edit(id,List.of());double stock=f.stock();
        var additions=List.of(pdf("left-11.pdf",11*MB),pdf("right-11.pdf",11*MB));
        var responses=race(clients,List.of(id,id),List.of(body,body),additions);
        for(var response:responses) assertThat(response.statusCode()).as(response.asString()).isIn(200,400,409);
        var saved=f.files(id);
        Allure.addAttachment("Persisted race files",saved.toString());
        long bytes=saved.stream().mapToLong(x->((Number)x.get("size")).longValue()).sum();
        assertThat(bytes).isLessThanOrEqualTo(50L*MB);
        assertThat(responses.stream().filter(r->r.statusCode()==200).count()).isEqualTo(1);
        assertThat(saved).hasSize(2);assertThat(f.stock()).isEqualTo(stock);f.isolation();
    }
}
