package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.clients.SessionClient.UploadFile;
import com.erp.enums.UserRole;
import com.erp.fixtures.ReceiptDocumentsFixture;
import com.erp.pages.*;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import java.nio.file.Files;
import static com.erp.fixtures.DefectAttachmentFixture.*;
import static com.erp.tests.functional.relocation.ReceiptDocumentsApiTest.*;
import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Relocation") @Feature("REQ-REL-DOCS: receipt documents UI")
@BrowserTimezone(BrowserTimezone.KYIV)
public class ReceiptDocumentsUiTest extends BaseUITest {
    private ReceiptDocumentsFixture f;
    private ReceiptDocumentsPage d;
    @BeforeClass(alwaysRun=true) @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();f=new ReceiptDocumentsFixture(testContext,apiExecutor);f.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN,f.recipient.getId());
    }
    @BeforeMethod(alwaysRun=true) @Override public void testSetup() { super.testSetup();d=new ReceiptDocumentsPage(page); }
    @AfterClass(alwaysRun=true) public void cleanupDocuments() { if(f!=null) f.cleanup(); }
    private void screenshot(String suffix,String label) { d.attachScreenshot("TC-REL-DOCS-UI-"+suffix+" — "+label); }
    @Test @TestCaseId("TC-REL-DOCS-UI-001")
    public void formLayoutAndLongName() {
        d.open();screenshot("001","initial form");
        assertThat(page.getByText("Документи",new Page.GetByTextOptions().setExact(true))).isVisible();
        // Explicitly accepted by the user on 2026-12-15: X МБ з 50 МБ.
        String initialCounter=d.counter().innerText();
        String name="дуже-довга-назва-накладної-".repeat(6)+".pdf";d.choose(List.of(pdf(name,128)));
        assertThat(d.badge(name)).hasAttribute("title",name);
        assertThat((Boolean)d.badge(name).locator("span").first().evaluate("e=>e.scrollWidth>e.clientWidth")).isTrue();
        var heading=page.getByText("Документи",new Page.GetByTextOptions().setExact(true));
        var cash=page.getByText("Оплата готівкою",new Page.GetByTextOptions().setExact(true));
        assertThat(Math.abs(heading.boundingBox().y-cash.boundingBox().y)).isLessThan(12);
        screenshot("001","long filename and cash checkbox");
        assertThat(initialCounter).isEqualTo("Разом: 0 МБ з 50 МБ");
    }
    @Test @TestCaseId("TC-REL-DOCS-UI-002")
    public void sequentialSelectionsAndRemoval() {
        d.open();d.choose(files(2));var more=List.of(pdf("third.pdf",128),pdf("fourth.pdf",128),pdf("fifth.pdf",128),pdf("sixth.pdf",128));d.choose(more);
        screenshot("002","five selected from two choices");
        assertThat(d.count()).isEqualTo(5);assertThat(d.add()).isDisabled();
        assertThat(page.getByText("Можна додати не більше 5 файлів",new Page.GetByTextOptions().setExact(true))).isVisible();
        assertThat(d.remove("sixth.pdf")).hasCount(0);
        for(String name:List.of("акт-0.pdf","акт-1.pdf","third.pdf","fourth.pdf","fifth.pdf")) d.remove(name).click();
        assertThat(d.count()).isZero();assertThat(d.add()).isEnabled();
    }
    @Test @TestCaseId("TC-REL-DOCS-UI-003")
    public void dropStopsAtFive() {
        d.open();d.drop(files(5));d.drop(List.of(pdf("sixth.pdf",128)));screenshot("003","drop at limit");
        assertThat(d.count()).isEqualTo(5);assertThat(d.add()).isDisabled();assertThat(d.remove("sixth.pdf")).hasCount(0);
        assertThat(page.getByText("Можна додати не більше 5 файлів",new Page.GetByTextOptions().setExact(true))).isVisible();
    }
    @Test @TestCaseId("TC-REL-DOCS-UI-004")
    public void unsupportedFormatIsRejected() {
        d.open();d.choose(List.of(new UploadFile("unsupported.txt","text/plain",new byte[]{1}),pdf("valid.pdf",128)));
        screenshot("004","unsupported format");assertThat(d.count()).isEqualTo(1);
        assertThat(page.getByText("Формат не підтримується: unsupported.txt",new Page.GetByTextOptions().setExact(true))).isVisible();
        assertThat(d.remove("unsupported.txt")).hasCount(0);assertThat(d.remove("valid.pdf")).isVisible();
    }
    @Test @TestCaseId("TC-REL-DOCS-UI-005")
    public void overflowBlocksUntilRemoved() {
        long id=f.create(List.of());d.edit(id);assertThat(d.save()).isEnabled();
        d.choose(List.of(pdf("within.pdf",30*MB),pdf("overflow.pdf",21*MB)));screenshot("005","51 MB overflow");
        assertThat(d.counter()).containsText("51");assertThat(d.counter().getAttribute("class")).contains("text-red");
        assertThat(d.badge("within.pdf").getAttribute("class")).doesNotContain("text-red");
        assertThat(d.badge("overflow.pdf").getAttribute("class")).contains("text-red");
        assertThat(page.getByText("Перевищено загальний розмір на 1 МБ.",new Page.GetByTextOptions().setExact(true))).isVisible();
        assertThat(d.save()).isDisabled();d.remove("overflow.pdf").click();assertThat(d.save()).isEnabled();
        assertThat(d.counter().getAttribute("class")).doesNotContain("text-red");
    }
    @Test @TestCaseId("TC-REL-DOCS-UI-006")
    public void uiCreatePersistsSupportedFormats() {
        var form=d.open();form.selectSourceByName(f.supplier.getName()).selectResourceByName(f.resource.getName()).fillQuantity(0,"1").fillDescription(f.marker);
        var files=supported().subList(0,4);d.choose(files);screenshot("006","four supported files ready");double stock=f.stock();
        var response=page.waitForResponse(r->r.request().method().equals("POST")&&r.url().endsWith("/relocations/receive"),()->d.save().click());
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        long id=io.restassured.path.json.JsonPath.from(response.text()).getLong("id");var saved=f.files(id);
        assertThat(saved).extracting(x->x.get("name")).containsExactlyInAnyOrderElementsOf(files.stream().map(UploadFile::name).toList());
        for(var file:files) {
            var stored=saved.stream().filter(x->file.name().equals(x.get("name"))).findFirst().orElseThrow();
            assertThat(ReceiptDocumentsFixture.ok(f.download(id,fileId(stored),f.recipient.getId(),UserRole.ADMIN)).asByteArray()).isEqualTo(file.bytes());
        }
        assertThat(f.stock()).isEqualTo(stock+1);f.isolation();
    }
    @Test @TestCaseId("TC-REL-DOCS-UI-007")
    public void singleDownloadAndEmptyState() throws Exception {
        long empty=f.create(List.of());var file=pdf("одна-накладна.pdf",128);long id=f.create(List.of(file));d.journal();
        assertThat(d.row(empty).getByText("без документів",new Locator.GetByTextOptions().setExact(true))).isVisible();
        assertThat(d.button(id)).hasAttribute("title",file.name());screenshot("007","single attachment and empty row");
        var download=page.waitForDownload(()->d.button(id).click());assertThat(download.suggestedFilename()).isEqualTo(file.name());
        assertThat(Files.readAllBytes(download.path())).isEqualTo(file.bytes());assertThat(d.dialog(id)).hasCount(0);
    }
    @Test @TestCaseId("TC-REL-DOCS-UI-008")
    public void popupOpensAndDownloadsAll() throws Exception {
        var files=List.of(pdf("накладна.pdf",128),xlsx("сертифікат.xlsx"));
        long id=f.create(files);var row=f.get(id);var saved=f.files(id);d.journal();
        assertThat(d.button(id)).containsText("2");d.button(id).click();screenshot("008","documents popup");
        assertThat(d.dialog(id)).containsText("Документи · 2");
        assertThat(d.dialog(id)).containsText(row.get("invoiceNumber")+" · "+f.supplier.getName());
        var pdfFile=saved.stream().filter(x->x.get("name").equals("накладна.pdf")).findFirst().orElseThrow();
        var link=d.openFile(id,fileId(pdfFile));assertThat(link.getAttribute("class")).contains("text-blue");
        var popup=page.waitForPopup(()->link.click());
        try { assertThat(popup).hasURL(java.util.regex.Pattern.compile("^blob:.*")); } finally { popup.close(); }
        for(var file:files) {
            var stored=saved.stream().filter(x->file.name().equals(x.get("name"))).findFirst().orElseThrow();
            var download=page.waitForDownload(()->d.download(id,fileId(stored)).click());
            assertThat(download.suggestedFilename()).isEqualTo(file.name());assertThat(Files.readAllBytes(download.path())).isEqualTo(file.bytes());
        }
        var zip=page.waitForDownload(()->d.zip(id).click());assertThat(zip.suggestedFilename()).endsWith(".zip");assertZip(Files.readAllBytes(zip.path()),files);
        var excel=saved.stream().filter(x->x.get("name").equals("сертифікат.xlsx")).findFirst().orElseThrow();
        var tabs=new ArrayList<Page>();var downloads=new ArrayList<Download>();
        java.util.function.Consumer<Page> onPopup=tabs::add;
        java.util.function.Consumer<Download> onDownload=downloads::add;
        page.onPopup(onPopup);page.onDownload(onDownload);
        try {
            d.openFile(id,fileId(excel)).click();
            page.waitForCondition(()->!tabs.isEmpty()||!downloads.isEmpty());
            Allure.addAttachment("Receipt XLSX name click","newTabs="+tabs.size()+"; downloads="+downloads.stream().map(Download::suggestedFilename).toList());
            screenshot("008","XLSX name click after verified separate downloads and ZIP");
            // Explicitly accepted by the user on 2026-12-15: XLSX downloads, PDF opens in a tab.
            assertThat(tabs).as("XLSX name downloads the file without opening a tab").isEmpty();
            assertThat(downloads).hasSize(1);
            assertThat(downloads.getFirst().suggestedFilename()).isEqualTo("сертифікат.xlsx");
            assertThat(Files.readAllBytes(downloads.getFirst().path())).isEqualTo(files.get(1).bytes());
        } finally {
            page.offPopup(onPopup);page.offDownload(onDownload);tabs.forEach(Page::close);
        }
    }
    @Test @TestCaseId("TC-REL-DOCS-UI-009")
    public void uiEditAddsAndRemoves() {
        long id=f.create(files(2)),sibling=f.create(List.of(pdf("sibling.pdf",128)));var before=f.get(sibling);double stock=f.stock();
        d.edit(id);d.remove("акт-0.pdf").click();d.choose(List.of(pdf("new.pdf",129)));screenshot("009","edit replacement ready");
        var response=page.waitForResponse(r->r.request().method().equals("PUT")&&r.url().contains("/relocations/"+id+"/receive"),()->d.save().click());
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        assertThat(f.files(id)).extracting(x->x.get("name")).containsExactlyInAnyOrder("акт-1.pdf","new.pdf");
        d.edit(id);assertThat(d.count()).isEqualTo(2);assertThat(d.remove("new.pdf")).isVisible();
        assertThat(f.get(sibling)).isEqualTo(before);assertThat(f.stock()).isEqualTo(stock);f.isolation();
    }
    @Test @TestCaseId("TC-REL-DOCS-UI-010")
    public void actualPreMigrationReceiptDownloads() throws Exception {
        // Historical migration is the one read-only exception to owned scenario data.
        // Historical rows whose object was already lost cannot prove preservation of file bytes.
        // Keep all such probes as evidence and exercise an unchanged historical file that is available.
        ReceiptDocumentsFixture.Legacy legacy=null;byte[] expected=null;
        for(var candidate:f.discoverLegacyCandidates()) {
            var probe=f.download(candidate.id(),candidate.fileId(),candidate.recipientId(),UserRole.ADMIN);
            Allure.addAttachment("Historical receipt availability",candidate+"; HTTP="+probe.statusCode());
            assertThat(probe.statusCode()).isIn(200,404);
            if(probe.statusCode()==200) { legacy=candidate;expected=probe.asByteArray();break; }
        }
        assertThat(legacy).as("An actual pre-V251 file must be available for the UI migration check").isNotNull();
        var chosen=legacy;
        injectWorkspaceView(UserRole.ADMIN,legacy.recipientId());
        try {
            d.journal();
            // Legacy dates can be outside the journal's default period.
            new com.erp.pages.components.DateRangePickerComponent(page,20000).clear();
            assertThat(d.button(legacy.id())).hasAttribute("title",legacy.name());
            screenshot("010","actual pre-V251 receipt");
            var downloaded=page.waitForDownload(()->d.button(chosen.id()).click());
            assertThat(Files.readAllBytes(downloaded.path())).isEqualTo(expected);assertThat(expected).isNotEmpty();
        } finally { injectWorkspaceView(UserRole.ADMIN,f.recipient.getId()); }
    }
}
