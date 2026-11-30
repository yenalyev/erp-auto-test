package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.PdfTestData;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapPdfFixture;
import com.erp.pages.TechMapPdfPage;
import com.erp.pages.TechnologicalMapsListPage;
import com.microsoft.playwright.*;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.nio.file.Files;
import java.util.*;
import java.util.function.Consumer;

import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Technological Maps")
@Feature("PDF attachments")
@Severity(SeverityLevel.CRITICAL)
public class TechMapPdfUiTest extends BaseUITest {
    private TechMapPdfFixture pdf;
    private static final byte[] CONTENT = PdfTestData.document("UI quality instruction");

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        pdf = new TechMapPdfFixture(testContext, apiExecutor);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupPdf() { if (pdf != null) pdf.cleanup(); }

    @Test @TestCaseId("TC-TM-PDF-UI-001")
    @Description("Admin відкриває історію версій → додає PDF через multipart форму → одразу скачує його браузером; після reload файл зберігається. Перевіряються оригінальні байти та відсутність нової версії.")
    public void uploadAndDownloadThroughVersionsScreen() throws Exception {
        var map = pdf.createMap();
        loginAdmin();
        var view = new TechMapPdfPage(page).open(map.getGroupId());
        view.attachScreenshot("TC-TM-PDF-UI-001 — upload form entry");
        view.choosePdf(CONTENT, "quality.pdf");
        var response = view.submitPdf();
        assertThat(response.status()).isEqualTo(200);
        String id = io.restassured.path.json.JsonPath.from(response.text()).getString("id");
        pdf.trackAttachment(id);
        assertThat(view.downloadLink(id)).isVisible();
        assertThat(view.filenameLink(id)).hasText("quality.pdf");
        Download download = view.download(id);
        assertThat(download.suggestedFilename()).isEqualTo("quality.pdf");
        assertThat(Files.readAllBytes(download.path())).isEqualTo(CONTENT);
        page.reload();
        assertThat(view.downloadLink(id)).isVisible();
        assertThat(view.filenameLink(id)).hasText("quality.pdf");
        assertThat(pdf.maps.getVersionsByGroupId(UserRole.ADMIN, map.getGroupId(), pdf.storageId)).hasSize(1);
    }

    @Test @TestCaseId("TC-TM-PDF-UI-002")
    @Description("Свіжий користувач із tech-map.read і location.read для навігації бачить download і скачує оригінал, але не має tech-map-attachment.manage та не бачить додати/редагувати/видалити вкладення.")
    public void readerCanDownloadWithoutUploadControls() throws Exception {
        var map = pdf.createMap();
        var file = pdf.attach(map, CONTENT);
        var actor = pdf.actor(getPlaywrightSessionProvider(), List.of(), List.of(TechMapPdfFixture.READ, "location.read"));
        assertThat(pdf.access.hasEffectivePermission(actor.userId(), TechMapPdfFixture.MANAGE, null)).isFalse();
        browserContext.clearCookies();
        injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()), sessionCookieDomain());
        injectWorkspaceView(actor.username(), pdf.storageId);
        var view = new TechMapPdfPage(page).open(map.getGroupId());
        assertThat(view.downloadLink(file.getId())).isVisible();
        view.attachScreenshot("TC-TM-PDF-UI-002 — read only PDF controls");
        assertThat(view.addButton()).hasCount(0);
        assertThat(view.editButton(file.getId())).hasCount(0);
        assertThat(view.deleteButton(file.getId())).hasCount(0);
        assertThat(Files.readAllBytes(view.download(file.getId()).path())).isEqualTo(CONTENT);
    }

    @Test @TestCaseId("TC-TM-PDF-UI-003")
    @Description("Кнопка Вкладення у колонці Назва відкриває попап без переходу зі списку. Два PDF вибраної карти скачуються з точними байтами. Після відкриття іншої карти попап показує тільки її документ.")
    public void listAttachmentsPopupDownloadsOnlySelectedMapFiles() throws Exception {
        var map = pdf.createMap();
        var first = pdf.attach(map, CONTENT);
        byte[] secondContent = PdfTestData.document("Second file in list popup");
        var second = pdf.attach(map, secondContent);
        var sibling = pdf.createMap();
        var siblingFile = pdf.attach(sibling, PdfTestData.document("Other map file"));
        loginAdmin();
        var list = new TechnologicalMapsListPage(page).openForStorage(pdf.storageId).filterByName(map.getName());
        attachScreenshot("TC-TM-PDF-UI-003 — attachments action in list");
        assertThat(list.attachmentsButton(map.getId())).isVisible();
        assertThat(list.attachmentsColumnTitle(map.getId())).isEqualTo("Назва");
        String listUrl = page.url();
        list.openAttachments(map.getId());
        assertThat(list.attachmentsDialog().getByRole(com.microsoft.playwright.options.AriaRole.HEADING))
                .hasText("Вкладення: " + map.getName());
        assertThat(list.attachmentDownloadLink(first.getId())).isVisible();
        assertThat(list.attachmentDownloadLink(second.getId())).isVisible();
        assertThat(list.attachmentDownloadLink(siblingFile.getId())).hasCount(0);
        assertThat(list.attachmentDownloadControls()).hasCount(2);
        attachScreenshot("TC-TM-PDF-UI-003 — selected map popup with two PDFs");
        assertThat(Files.readAllBytes(list.downloadAttachment(first.getId()).path())).isEqualTo(CONTENT);
        assertThat(Files.readAllBytes(list.downloadAttachment(second.getId()).path())).isEqualTo(secondContent);
        assertThat(page.url()).isEqualTo(listUrl);
        list.closeAttachments();
        list.filterByName(sibling.getName()).openAttachments(sibling.getId());
        assertThat(list.attachmentsDialog().getByRole(com.microsoft.playwright.options.AriaRole.HEADING))
                .hasText("Вкладення: " + sibling.getName());
        assertThat(list.attachmentDownloadLink(siblingFile.getId())).isVisible();
        assertThat(list.attachmentDownloadLink(first.getId())).hasCount(0);
        assertThat(list.attachmentDownloadLink(second.getId())).hasCount(0);
        assertThat(list.attachmentDownloadControls()).hasCount(1);
        list.closeAttachments();
    }

    @Test @TestCaseId("TC-TM-PDF-UI-004")
    @Description("У карти без активних вкладень немає кнопки Вкладення. Попап не відкритий, кнопка перегляду історії версій доступна.")
    public void listWithoutAttachmentsHasNoPopupButton() {
        var map = pdf.createMap();
        loginAdmin();
        var list = new TechnologicalMapsListPage(page).openForStorage(pdf.storageId).filterByName(map.getName());
        var row = page.locator("table tbody tr").filter(new Locator.FilterOptions()
                .setHas(page.getByText(map.getName(), new Page.GetByTextOptions().setExact(true))));
        assertThat(row).isVisible();
        attachScreenshot("TC-TM-PDF-UI-004 — map without PDF");
        assertThat(list.attachmentsButton(map.getId())).hasCount(0);
        assertThat(list.attachmentsDialog()).hasCount(0);
        assertThat(row.getByTitle("Переглянути версії", new Locator.GetByTitleOptions().setExact(true))).isVisible();
    }

    @Test @TestCaseId("TC-TM-PDF-UI-005")
    @Description("Вибрати PDF і скасувати діалог. POST attachment не відправлено, список вкладень лишився порожнім після reload.")
    public void cancellingUploadDoesNotAttachFile() {
        var map = pdf.createMap();
        loginAdmin();
        var view = new TechMapPdfPage(page).open(map.getGroupId());
        List<Request> uploads = new ArrayList<>();
        Consumer<Request> listener = request -> {
            if (request.method().equals("POST") && request.url().endsWith(
                    ApiEndpointDefinition.TECH_MAP_ATTACHMENT_CREATE.getPath())) uploads.add(request);
        };
        page.onRequest(listener);
        try {
            view.choosePdf(CONTENT, "cancel.pdf");
            view.attachScreenshot("TC-TM-PDF-UI-005 — selected PDF before cancel");
            view.cancel();
            assertThat(page.getByTestId("technological-map-attachment-add-dialog")).hasCount(0);
            page.reload();
            assertThat(uploads).isEmpty();
            assertThat(pdf.list(UserRole.ADMIN, map.getGroupId())).isEmpty();
        } finally { page.offRequest(listener); }
    }

    @Test @TestCaseId("TC-TM-PDF-UI-006")
    @Description("Два PDF для однієї карти: історія версій одночасно показує обидва лінки; кожний браузерний download відповідає власному документу.")
    public void versionsScreenKeepsBothDocuments() throws Exception {
        var map = pdf.createMap();
        var first = pdf.attach(map, CONTENT);
        byte[] other = PdfTestData.document("Second PDF on same map");
        var second = pdf.attach(map, other);
        loginAdmin();
        var view = new TechMapPdfPage(page).open(map.getGroupId());
        assertThat(view.downloadLink(first.getId())).isVisible();
        assertThat(view.downloadLink(second.getId())).isVisible();
        view.attachScreenshot("TC-TM-PDF-UI-006 — both PDF documents");
        assertThat(Files.readAllBytes(view.download(first.getId()).path())).isEqualTo(CONTENT);
        assertThat(Files.readAllBytes(view.download(second.getId()).path())).isEqualTo(other);
    }

    @Test @TestCaseId("TC-TM-PDF-UI-007")
    @Description("Користувач лише з системною роллю Відділ якості має відкрити історію версій і завантажити PDF через UI. Відомий ризик: роль містить manage, але може не містити потрібного tech-map-list.read.")
    public void qualityDepartmentCanUploadThroughUi() {
        var map = pdf.createMap();
        var actor = pdf.actor(getPlaywrightSessionProvider(), List.of(TechMapPdfFixture.QUALITY), List.of());
        browserContext.clearCookies();
        injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()), sessionCookieDomain());
        injectWorkspaceView(actor.username(), pdf.storageId);
        attachScreenshot("TC-TM-PDF-UI-007 — quality actor before navigation");
        var view = new TechMapPdfPage(page).open(map.getGroupId());
        assertThat(view.addButton()).isVisible();
        view.choosePdf(CONTENT, "quality-role.pdf");
        var response = view.submitPdf();
        assertThat(response.status()).isEqualTo(200);
        String id = io.restassured.path.json.JsonPath.from(response.text()).getString("id");
        pdf.trackAttachment(id);
        assertThat(view.downloadLink(id)).isVisible();
    }

    private void loginAdmin() {
        browserContext.clearCookies();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, pdf.storageId);
    }
}
