package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.clients.SessionClient.UploadFile;
import com.erp.enums.UserRole;
import com.erp.fixtures.DefectAttachmentFixture;
import com.erp.pages.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import java.nio.file.Files;
import java.util.zip.ZipInputStream;

import static com.erp.fixtures.DefectAttachmentFixture.*;
import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Defects") @Feature("REQ-DEF-ATT: Multiple attachments UI")
/** Contract revision 2: no five-file cap, XLSX allowed, no file-type label on form badges.
 * Remaining copy, 50 MiB, editing and download requirements retain their agreed expectations. */
public class DefectAttachmentsUiTest extends BaseUITest {
    private DefectAttachmentFixture fixture;
    private DefectAttachmentsPage documents;

    @BeforeClass(alwaysRun = true)
    public void prepareAttachments() {
        fixture = new DefectAttachmentFixture(testContext, apiExecutor); fixture.prepare();
    }
    @BeforeMethod(alwaysRun = true)
    public void prepareSession(java.lang.reflect.Method method) {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        if (!method.getName().equals("migratedLegacyAttachmentIsVisibleAndDownloadable"))
            injectWorkspaceView(UserRole.ADMIN, fixture.location.getId());
        documents = new DefectAttachmentsPage(page);
    }
    @AfterClass(alwaysRun = true)
    public void cleanupAttachments() { if (fixture != null) fixture.cleanup(); }

    @Test @TestCaseId("TC-DEF-ATT-UI-01")
    public void emptyCounterAndLimitHintAreAlwaysVisible() {
        Allure.step("Open new defect and inspect attachment counter and hover hint", () -> {
            new DefectFormPage(page).open();
            documents.attachScreenshot("TC-DEF-ATT-UI-01 — empty block");
            var softly = new org.assertj.core.api.SoftAssertions();
            softly.assertThat(documents.text()).containsPattern("Разом:\\s*0\\s*(?:МБ\\s*)?з\\s*50\\s*МБ");
            documents.addButton().hover();
            String hint = Objects.toString(documents.addButton().getAttribute("title"), "")
                    + page.getByRole(AriaRole.TOOLTIP).allTextContents();
            softly.assertThat(hint).contains("50", "PDF", "JPG", "PNG", "XLSX");
            softly.assertAll();
        });
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-02")
    public void multipleSelectionsAllowMoreThanFiveAndRemoval() {
        new DefectFormPage(page).open();
        documents.choose(files(2));
        documents.choose(List.of(pdf("third.pdf", 128), pdf("fourth.pdf", 128), pdf("fifth.pdf", 128), pdf("sixth.pdf", 128)));
        documents.attachScreenshot("TC-DEF-ATT-UI-02 — six selected across two choices");
        var softly = new org.assertj.core.api.SoftAssertions();
        softly.assertThat(documents.badgeCount()).isEqualTo(6);
        softly.assertThat(documents.addButton().isEnabled()).isTrue();
        softly.assertThat(documents.text()).doesNotContain("Можна додати не більше 5 файлів");
        for (String name : List.of("акт-0.pdf", "акт-1.pdf", "third.pdf", "fourth.pdf", "fifth.pdf", "sixth.pdf"))
            if (documents.remove(name).count() > 0) documents.remove(name).click();
        assertThat(documents.badgeCount()).isZero();
        assertThat(documents.addButton()).isEnabled();
        softly.assertAll();
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-03")
    public void dragDropAllowsSixSmallFiles() {
        new DefectFormPage(page).open();
        documents.drop(files(5));
        documents.drop(List.of(pdf("excess.pdf", 128)));
        documents.attachScreenshot("TC-DEF-ATT-UI-03 — sixth file dropped");
        org.assertj.core.api.SoftAssertions.assertSoftly(s -> {
            s.assertThat(documents.badgeCount()).isEqualTo(6);
            s.assertThat(documents.text()).contains("excess.pdf").doesNotContain("Можна додати не більше 5 файлів");
            s.assertThat(documents.addButton().isEnabled()).isTrue();
        });
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-04")
    public void unsupportedFilesAreNotAdded() {
        new DefectFormPage(page).open();
        documents.choose(List.of(new UploadFile("unsupported.txt", "text/plain", new byte[]{1})));
        documents.attachScreenshot("TC-DEF-ATT-UI-04 — unsupported formats");
        org.assertj.core.api.SoftAssertions.assertSoftly(s -> {
            s.assertThat(documents.badgeCount()).isZero();
            s.assertThat(documents.text()).contains("Формат не підтримується: unsupported.txt");
        });
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-05")
    public void overflowIsRedAndBlocksSaveUntilRemoved() {
        long id = fixture.create(List.of());
        var form = new DefectFormPage(page).openEdit(id);
        assertThat(documents.save()).isEnabled();
        documents.choose(List.of(pdf("within.pdf", 30 * MB), pdf("overflow.pdf", 21 * MB)));
        documents.attachScreenshot("TC-DEF-ATT-UI-05 — size overflow");
        var softly = new org.assertj.core.api.SoftAssertions();
        softly.assertThat(documents.text()).contains("Перевищено загальний розмір на 1 МБ.");
        softly.assertThat(documents.save().isDisabled()).isTrue();
        softly.assertThat(documents.badge("within.pdf").getAttribute("class")).doesNotContain("text-red");
        softly.assertThat(documents.badge("overflow.pdf").getAttribute("class")).contains("text-red");
        var counter = page.getByText(java.util.regex.Pattern.compile("^Разом:.*51.*50.*"));
        softly.assertThat(counter.getAttribute("class")).contains("text-red");
        documents.remove("overflow.pdf").click();
        assertThat(documents.save()).isEnabled();
        softly.assertAll();
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-06")
    public void createThroughUiPersistsAllSupportedTypes() throws Exception {
        var form = new DefectFormPage(page).open();
        form.selectType(DefectFormPage.TYPE_STORAGE).selectResourceByName(fixture.resource.getName()).fillAmount("1");
        byte[] png = Base64.getDecoder().decode("iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+jD1sAAAAASUVORK5CYII=");
        var image = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_RGB);
        var jpeg = new java.io.ByteArrayOutputStream(); javax.imageio.ImageIO.write(image, "jpg", jpeg);
        var files = List.of(pdf("акт.pdf", 128), new UploadFile("дефект.png", "image/png", png),
                new UploadFile("маркування.jpg", "image/jpeg", jpeg.toByteArray()), xlsx("вимірювання.xlsx"));
        documents.choose(files);
        documents.attachScreenshot("TC-DEF-ATT-UI-06 — ready to save four allowed formats");
        var response = page.waitForResponse(r -> r.request().method().equals("POST") && r.url().endsWith("/defects"),
                () -> documents.save().click());
        assertThat(response.status()).as(response.text()).isIn(200, 201);
        long id = io.restassured.path.json.JsonPath.from(response.text()).getLong("id");
        var stored = fixture.attachments(id);
        assertThat(stored).extracting(f -> f.get("name")).containsExactlyElementsOf(files.stream().map(UploadFile::name).toList());
        for (int i = 0; i < files.size(); i++) assertThat(fixture.download(id, stored.get(i))).isEqualTo(files.get(i).bytes());
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-07")
    public void singleFileClickImmediatelyDownloads() throws Exception {
        var file = pdf("single.pdf", 128); long id = fixture.create(List.of(file));
        new DefectsPage(page).open().revealResource(fixture.resource.getName());
        documents.attachScreenshot("TC-DEF-ATT-UI-07 — single attachment button");
        var download = documents.download(() -> documents.rowButton(id).click());
        assertThat(download.suggestedFilename()).isEqualTo(file.name());
        assertThat(Files.readAllBytes(download.path())).isEqualTo(file.bytes());
        assertThat(documents.dialog()).hasCount(0);
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-08")
    public void multipleFilesShowMetadataAndDownloadIndividualAndZip() throws Exception {
        var files = files(2); long id = fixture.create(files);
        new DefectsPage(page).open().revealResource(fixture.resource.getName());
        documents.rowButton(id).click();
        documents.attachScreenshot("TC-DEF-ATT-UI-08 — attachment popup");
        var softly = new org.assertj.core.api.SoftAssertions();
        softly.assertThat(documents.dialog().innerText()).contains("Вкладення · 2", fixture.resource.getName(),
                "PDF", "Завантажити всі (.zip)");
        String date = fixture.request().getDate().format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy"));
        softly.assertThat(documents.dialog().innerText()).containsPattern("(" + date.replace(".", "\\.")
                + "|" + fixture.request().getDate() + ")");
        for (int i = 0; i < files.size(); i++) {
            int index = i;
            var download = documents.download(() -> page.getByTestId("defect-attachments-" + index + "-download").click());
            softly.assertThat(download.suggestedFilename()).isEqualTo(files.get(i).name());
            softly.assertThat(Files.readAllBytes(download.path())).isEqualTo(files.get(i).bytes());
            softly.assertThat(page.getByTestId("defect-attachments-row-" + i).innerText())
                    .as("Attachment size shown").containsPattern("(128|129|0[,.]1).*([Бб]|KB|кБ|МБ)");
        }
        var zipButton = documents.dialog().getByRole(AriaRole.BUTTON,
                new com.microsoft.playwright.Locator.GetByRoleOptions().setName("Завантажити всі (.zip)").setExact(true));
        softly.assertThat(zipButton.count()).isEqualTo(1);
        if (zipButton.count() == 1) {
            var download = documents.download(zipButton::click);
            Map<String, byte[]> entries = new LinkedHashMap<>();
            try (var zip = new ZipInputStream(Files.newInputStream(download.path()))) {
                java.util.zip.ZipEntry entry;
                while ((entry = zip.getNextEntry()) != null) entries.put(entry.getName(), zip.readAllBytes());
            }
            softly.assertThat(entries.keySet()).containsExactlyInAnyOrderElementsOf(files.stream().map(UploadFile::name).toList());
            for (var file : files) softly.assertThat(entries.get(file.name())).isEqualTo(file.bytes());
        }
        softly.assertAll();
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-10")
    public void badgesShowFullNameWithoutTypeOrProgress() {
        new DefectFormPage(page).open();
        String name = "дуже-довга-назва-документа-для-перевірки-обрізання-".repeat(2) + ".pdf";
        documents.choose(List.of(pdf(name, 128)));
        documents.attachScreenshot("TC-DEF-ATT-UI-10 — long attachment badge");
        org.assertj.core.api.SoftAssertions.assertSoftly(s -> {
            s.assertThat(documents.badge(name).getAttribute("title")).isEqualTo(name);
            s.assertThat(documents.badge(name).innerText()).isEqualTo(name);
            s.assertThat(documents.badge(name).locator(".truncate").evaluate("e => e.scrollWidth > e.clientWidth")).isEqualTo(true);
            s.assertThat(page.getByRole(AriaRole.PROGRESSBAR).count()).isZero();
            s.assertThat(documents.text().toLowerCase()).doesNotContain("завантажено");
        });
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-11")
    public void rowWithoutFilesHasEmptyFirstCell() {
        String description = fixture.marker + "-empty-row";
        var response = fixture.save(null, fixture.request().toBuilder().description(description).build(), List.of());
        assertThat(response.statusCode()).isIn(200, 201);
        long id = response.jsonPath().getLong("id");
        new DefectsPage(page).open().revealResource(fixture.resource.getName());
        documents.attachScreenshot("TC-DEF-ATT-UI-11 — row without attachment actions");
        var row = page.locator("tr").filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText(description));
        assertThat(documents.rowButton(id)).hasCount(0);
        assertThat(row).hasCount(1);
        assertThat(row.locator("td").first()).hasText(java.util.regex.Pattern.compile("\\d{2}\\.\\d{2}\\.\\d{4}"));
        assertThat(row.locator("svg.lucide-paperclip")).hasCount(0);
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-12")
    public void editCanAddSixthStoredFile() {
        var original = files(5);
        long id = fixture.create(original);
        new DefectFormPage(page).openEdit(id);
        documents.attachScreenshot("TC-DEF-ATT-UI-12 — five stored files do not block adding");
        assertThat(documents.addButton()).isEnabled();
        var stock = fixture.stockAmounts(fixture.location.getId());
        String control = fixture.stock(fixture.control.getId());
        var added = pdf("sixth.pdf", 128);
        documents.choose(List.of(added));
        new DefectFormPage(page).submitAndWaitForList();
        var stored = fixture.attachments(id);
        var all = new ArrayList<>(original); all.add(added);
        assertThat(stored).extracting(file -> file.get("name"))
                .containsExactlyElementsOf(all.stream().map(UploadFile::name).toList());
        for (int i = 0; i < all.size(); i++) assertThat(fixture.download(id, stored.get(i))).isEqualTo(all.get(i).bytes());
        assertThat(fixture.stockAmounts(fixture.location.getId())).isEqualTo(stock);
        assertThat(fixture.stock(fixture.control.getId())).isEqualTo(control);
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-13")
    @Description("AC-08: discover an actual pre-V252 row through read-only DB; compare old and migrated JSON, "
            + "then verify real journal visibility/download. Never create a substitute or modify the historical record.")
    public void migratedLegacyAttachmentIsVisibleAndDownloadable() throws Exception {
        var legacy = fixture.discoverLegacyAttachment();
        injectWorkspaceView(UserRole.ADMIN, legacy.storageId());
        var before = apiExecutor.execute(com.erp.api.endpoints.ApiEndpointDefinition.DEFECT_GET_BY_ID,
                UserRole.ADMIN, null, legacy.id(), legacy.storageId());
        assertThat(before.statusCode()).isEqualTo(200);
        assertThat(before.jsonPath().getList("attachments.name", String.class)).containsExactly(legacy.filename());
        var expected = apiExecutor.execute(com.erp.api.endpoints.ApiEndpointDefinition.DEFECT_ATTACHMENT_GET,
                UserRole.ADMIN, null, legacy.id(), legacy.filename());
        assertThat(expected.statusCode()).isEqualTo(200);
        assertThat(expected.asByteArray()).isNotEmpty();
        new DefectsPage(page).open().revealResource(legacy.resourceName());
        assertThat(documents.rowButton(legacy.id())).isVisible();
        documents.attachScreenshot("TC-DEF-ATT-UI-13 — historical attachment in journal");
        // AC-08 concerns historical visibility; AC-07 separately asserts immediate single-file download.
        var downloads = new ArrayList<com.microsoft.playwright.Download>();
        java.util.function.Consumer<com.microsoft.playwright.Download> listener = downloads::add;
        page.onDownload(listener);
        com.microsoft.playwright.Download download;
        try {
            documents.rowButton(legacy.id()).click();
            page.waitForCondition(() -> !downloads.isEmpty() || documents.dialog().count() > 0);
            if (!downloads.isEmpty()) download = downloads.getFirst();
            else {
                assertThat(documents.dialog()).containsText(legacy.filename());
                documents.attachScreenshot("TC-DEF-ATT-UI-13 — migrated file visible");
                download = documents.download(() -> page.getByTestId("defect-attachments-0-download").click());
            }
        } finally { page.offDownload(listener); }
        assertThat(download.suggestedFilename()).isEqualTo(legacy.filename());
        assertThat(Files.readAllBytes(download.path())).isEqualTo(expected.asByteArray());
        assertThat(apiExecutor.execute(com.erp.api.endpoints.ApiEndpointDefinition.DEFECT_GET_BY_ID,
                UserRole.ADMIN, null, legacy.id(), legacy.storageId()).asString()).isEqualTo(before.asString());
    }

    @Test @TestCaseId("TC-DEF-ATT-UI-09")
    public void editCanRemoveStoredAttachmentAndAddAnother() {
        long id = fixture.create(files(2));
        new DefectFormPage(page).openEdit(id);
        documents.attachScreenshot("TC-DEF-ATT-UI-09 — stored attachments in edit");
        assertThat(documents.remove("акт-0.pdf")).isVisible();
        documents.remove("акт-0.pdf").click();
        documents.choose(List.of(pdf("replacement.pdf", 128)));
        new DefectFormPage(page).submitAndWaitForList();
        assertThat(fixture.attachments(id)).extracting(f -> f.get("name")).containsExactly("акт-1.pdf", "replacement.pdf");
    }
}
