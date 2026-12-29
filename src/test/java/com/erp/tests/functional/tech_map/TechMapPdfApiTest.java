package com.erp.tests.functional.tech_map;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.PdfTestData;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapPdfFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.TechMapAttachmentResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.nio.charset.StandardCharsets;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Technological Maps")
@Feature("PDF attachments")
@Severity(SeverityLevel.CRITICAL)
public class TechMapPdfApiTest extends BaseFunctionalTest {
    private TechMapPdfFixture pdf;
    private static final byte[] CONTENT = PdfTestData.document("Tech map quality instruction");

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void setupPdf() { pdf = new TechMapPdfFixture(testContext, apiExecutor); }

    @AfterMethod(alwaysRun = true)
    public void cleanupPdf() { if (pdf != null) pdf.cleanup(); }

    @Test @TestCaseId("TC-TM-PDF-API-001")
    @Description("Каталог містить окреме глобальне право tech-map-attachment.manage; це не право перегляду техкарт.")
    public void uploadPermissionExists() {
        var permission = pdf.access.listCatalog().stream()
                .filter(p -> TechMapPdfFixture.MANAGE.equals(p.getKey())).findFirst();
        assertThat(permission).as("New PDF management permission").isPresent();
        assertThat(permission.orElseThrow().getScopeKind().name()).isEqualTo("GLOBAL");
    }

    @Test @TestCaseId("TC-TM-PDF-API-002")
    @Description("Системна роль Адміністратор містить новий upload/manage permission без зміни її призначень тестом.")
    public void administratorReceivesUploadPermission() {
        assertThat(pdf.access.roleByName(UserFixture.ADMINISTRATOR_ROLE_NAME).getPermissionKeys())
                .contains(TechMapPdfFixture.MANAGE);
    }

    @Test @TestCaseId("TC-TM-PDF-API-003")
    @Description("Відділ якості містить чотири задані права: аналітика, аналітика підрозділів, звіт Шефу, вкладення.")
    public void qualityRoleContainsRequiredPermissions() {
        var role = pdf.access.roleByName(TechMapPdfFixture.QUALITY);
        assertThat(role.getPermissionKeys()).containsAll(TechMapPdfFixture.QUALITY_KEYS);
        assertThat(role.getScopeKind().name()).isEqualTo("GLOBAL");
    }

    @Test @TestCaseId("TC-TM-PDF-API-004")
    @Description("Клієнтський multipart: request(application/json: technologicalMapGroupId, comment) + file(application/pdf). GET list і GET file повертають метадані та ідентичні байти; upload не створює версію й не змінює сусідню карту.")
    public void administratorUploadsAndDownloadsOriginalPdf() {
        var map = pdf.createMap();
        var sibling = pdf.createMap();
        var file = pdf.attach(map, CONTENT);
        assertThat(file.getTechnologicalMapGroupId()).isEqualTo(map.getGroupId());
        assertThat(file.getFileName()).isEqualTo("tech-map.pdf");
        assertThat(file.getComment()).isEqualTo("PDF automated check");
        assertThat(file.getCreatedBy()).isNotBlank();
        assertThat(file.getCreatedAt()).isNotBlank();
        assertThat(pdf.list(UserRole.ADMIN, map.getGroupId())).extracting(TechMapAttachmentResponse::getId)
                .containsExactly(file.getId());
        assertFile(UserRole.ADMIN, file.getId(), CONTENT);
        assertThat(pdf.maps.getVersionsByGroupId(UserRole.ADMIN, map.getGroupId(), pdf.storageId))
                .extracting(TechnologicalMapResponse::getId).containsExactly(map.getId());
        assertThat(pdf.list(UserRole.ADMIN, sibling.getGroupId())).isEmpty();
        assertThat(pdf.maps.getById(UserRole.ADMIN, sibling.getId(), pdf.storageId))
                .usingRecursiveComparison().isEqualTo(sibling);
    }

    @Test @TestCaseId("TC-TM-PDF-API-005")
    @Description("Завантажити PDF для M1; виконати повний UI-сумісний PUT зі зміненим input amount; M2 має той самий groupId і той самий PDF.")
    public void pdfSurvivesStructuralVersionChange() {
        var map = pdf.createMap();
        var file = pdf.attach(map, CONTENT);
        var request = TechnologicalMapDataFactory.fromExisting(map).saveMode("MINOR").build();
        request.setInput(new ArrayList<>(request.getInput()));
        request.getInput().set(0, new ResourceUsageRequest(map.getInput().getFirst().getResource().getId(),
                map.getInput().getFirst().getAmount() + 1));
        var response = pdf.maps.updateTechMap(UserRole.ADMIN, map.getId(), request);
        assertThat(response.statusCode()).isEqualTo(200);
        var version = response.as(TechnologicalMapResponse.class);
        pdf.trackMap(version);
        assertThat(version.getId()).isNotEqualTo(map.getId());
        assertThat(version.getGroupId()).isEqualTo(map.getGroupId());
        assertThat(version.getVersion()).isEqualTo(map.getVersion() + 1);
        assertThat(pdf.list(UserRole.ADMIN, version.getGroupId())).extracting(TechMapAttachmentResponse::getId)
                .containsExactly(file.getId());
        assertFile(UserRole.ADMIN, file.getId(), CONTENT);
    }

    @Test @TestCaseId("TC-TM-PDF-API-006")
    @Description("Свіжому актору призначена тільки системна роль Відділ якості. Перевірити ефективні чотири права та upload multipart; жодних додаткових ролей адміністратора/керівника.")
    public void qualityDepartmentCanUpload() {
        var map = pdf.createMap();
        var actor = pdf.actor(getPlaywrightSessionProvider(), List.of(TechMapPdfFixture.QUALITY), List.of());
        for (String key : TechMapPdfFixture.QUALITY_KEYS) {
            assertThat(pdf.access.hasEffectivePermission(actor.userId(), key, null)).as(key).isTrue();
        }
        var file = pdf.attach(UserRole.DYNAMIC_GLOBAL_ACTOR, map, CONTENT);
        assertFile(UserRole.ADMIN, file.getId(), CONTENT);
    }

    @Test @TestCaseId("TC-TM-PDF-API-007")
    @Description("Новий актор лише з tech-map-list.read: download=200 з точними байтами, upload=403. Список вкладень і збережений PDF після відмови не змінені.")
    public void readerDownloadsButCannotUpload() {
        var map = pdf.createMap();
        var file = pdf.attach(map, CONTENT);
        pdf.actor(getPlaywrightSessionProvider(), List.of(), List.of(TechMapPdfFixture.READ));
        assertFile(UserRole.DYNAMIC_GLOBAL_ACTOR, file.getId(), CONTENT);
        assertThat(pdf.upload(UserRole.DYNAMIC_GLOBAL_ACTOR, map.getGroupId(),
                PdfTestData.document("Denied"), "denied.pdf", "application/pdf").statusCode()).isEqualTo(403);
        assertThat(pdf.list(UserRole.ADMIN, map.getGroupId())).extracting(TechMapAttachmentResponse::getId)
                .containsExactly(file.getId());
        assertFile(UserRole.ADMIN, file.getId(), CONTENT);
    }

    @Test @TestCaseId("TC-TM-PDF-API-008")
    @Description("Новий актор лише з tech-map-attachment.manage без tech-map-list.read: прямі GET file/list=403. Це доводить, що download перевіряє саме право перегляду.")
    public void manageWithoutReadCannotDownload() {
        var map = pdf.createMap();
        var file = pdf.attach(map, CONTENT);
        pdf.actor(getPlaywrightSessionProvider(), List.of(), List.of(TechMapPdfFixture.MANAGE));
        assertThat(pdf.download(UserRole.DYNAMIC_GLOBAL_ACTOR, file.getId()).statusCode()).isEqualTo(403);
        assertThat(apiExecutor.execute(ApiEndpointDefinition.TECH_MAP_ATTACHMENT_LIST,
                UserRole.DYNAMIC_GLOBAL_ACTOR, map.getGroupId()).statusCode()).isEqualTo(403);
        assertFile(UserRole.ADMIN, file.getId(), CONTENT);
    }

    @Test @TestCaseId("TC-TM-PDF-API-009")
    @Description("Актор без read/manage отримує 403 при upload і download. Невдала спроба не додає файл і не змінює вже збережений PDF.")
    public void unprivilegedActorCannotAccessPdf() {
        var map = pdf.createMap();
        var file = pdf.attach(map, CONTENT);
        pdf.actor(getPlaywrightSessionProvider(), List.of(), List.of());
        assertThat(pdf.download(UserRole.DYNAMIC_GLOBAL_ACTOR, file.getId()).statusCode()).isEqualTo(403);
        assertThat(pdf.upload(UserRole.DYNAMIC_GLOBAL_ACTOR, map.getGroupId(), CONTENT,
                "denied.pdf", "application/pdf").statusCode()).isEqualTo(403);
        assertThat(pdf.list(UserRole.ADMIN, map.getGroupId())).extracting(TechMapAttachmentResponse::getId)
                .containsExactly(file.getId());
        assertFile(UserRole.ADMIN, file.getId(), CONTENT);
    }

    @Test @TestCaseId("TC-TM-PDF-API-010")
    @Description("Поточний контракт: порожній PDF відхилено як 400, без частково створеного вкладення.")
    public void emptyPdfIsRejected() { assertInvalid(new byte[0], "empty.pdf", "application/pdf"); }

    @Test @TestCaseId("TC-TM-PDF-API-011")
    @Description("Поточний контракт: текст із розширенням .pdf та MIME application/pdf відхилено; список не змінено.")
    public void forgedPdfIsRejected() {
        assertInvalid("this is not PDF".getBytes(StandardCharsets.UTF_8), "fake.pdf", "application/pdf");
    }

    @Test @TestCaseId("TC-TM-PDF-API-012")
    @Description("Поточний контракт: недозволені .txt/text/plain відхилено без часткового запису й без зміни попереднього PDF.")
    public void unsupportedFileIsRejected() { assertInvalid(CONTENT, "bad.txt", "text/plain"); }

    @Test @TestCaseId("TC-TM-PDF-API-013")
    @Description("Погоджений контракт ExternalStorage: PDF понад 10 MiB відхилено (400/413); попередній PDF збережено.")
    public void oversizedPdfIsRejected() { assertInvalid(Arrays.copyOf(CONTENT, 10 * 1024 * 1024 + 1), "large.pdf", "application/pdf"); }

    @Test @TestCaseId("TC-TM-PDF-API-014")
    @Description("Два послідовні upload не замінюють байти першого; поточна реалізація створює окремі вкладення для однієї групи.")
    public void secondUploadPreservesFirstFile() {
        var map = pdf.createMap();
        var first = pdf.attach(map, CONTENT);
        byte[] secondBytes = PdfTestData.document("Second instruction");
        var second = pdf.attach(map, secondBytes);
        assertThat(second.getId()).isNotEqualTo(first.getId());
        assertThat(pdf.list(UserRole.ADMIN, map.getGroupId())).extracting(TechMapAttachmentResponse::getId)
                .containsExactlyInAnyOrder(first.getId(), second.getId());
        assertFile(UserRole.ADMIN, first.getId(), CONTENT);
        assertFile(UserRole.ADMIN, second.getId(), secondBytes);
    }

    @Test @TestCaseId("TC-TM-PDF-API-015")
    @Description("Погоджений контракт: PNG додається до карти; скачаний image/png має оригінальні байти, PDF цієї ж карти не змінюється.")
    public void pngAttachmentPreservesPdf() { assertImage("png", "image/png"); }

    @Test @TestCaseId("TC-TM-PDF-API-016")
    @Description("Погоджений контракт: JPG додається до карти; скачаний image/jpeg має оригінальні байти, PDF цієї ж карти не змінюється.")
    public void jpgAttachmentPreservesPdf() { assertImage("jpg", "image/jpeg"); }

    @Test @TestCaseId("TC-TM-PDF-API-017")
    @Description("Погоджений контракт: розширення JPEG також підтримується; оригінальні байти JPEG і PDF збережені незалежно.")
    public void jpegAttachmentPreservesPdf() { assertImage("jpeg", "image/jpeg"); }

    @Test @TestCaseId("TC-TM-PDF-API-018")
    @Description("Погоджений ліміт включний: валідний PDF рівно 10 MiB завантажується та скачується без втрати байтів; попередній PDF не замінений.")
    public void exactSizeLimitPdfIsAccepted() {
        var map = pdf.createMap();
        var first = pdf.attach(map, CONTENT);
        byte[] large = Arrays.copyOf(CONTENT, 10 * 1024 * 1024);
        // Pad the PDF with whitespace before %%EOF rather than trailing binary NUL bytes.
        Arrays.fill(large, CONTENT.length - 6, large.length, (byte) ' ');
        System.arraycopy("%%EOF\n".getBytes(StandardCharsets.US_ASCII), 0, large, large.length - 6, 6);
        var second = pdf.attach(map, large);
        assertFile(UserRole.ADMIN, second.getId(), large);
        assertFile(UserRole.ADMIN, first.getId(), CONTENT);
        assertThat(pdf.list(UserRole.ADMIN, map.getGroupId())).extracting(TechMapAttachmentResponse::getId)
                .containsExactlyInAnyOrder(first.getId(), second.getId());
    }

    private void assertImage(String extension, String mime) {
        var map = pdf.createMap();
        var first = pdf.attach(map, CONTENT);
        byte[] image = PdfTestData.image(extension);
        var response = pdf.upload(UserRole.ADMIN, map.getGroupId(), image, "image." + extension, mime);
        assertThat(response.statusCode()).isEqualTo(200);
        var file = response.as(TechMapAttachmentResponse.class);
        assertThat(file.getFileName()).isEqualTo("image." + extension);
        var downloaded = pdf.download(UserRole.ADMIN, file.getId());
        assertThat(downloaded.statusCode()).isEqualTo(200);
        assertThat(downloaded.contentType()).startsWith(mime);
        assertThat(downloaded.asByteArray()).isEqualTo(image);
        assertThat(pdf.list(UserRole.ADMIN, map.getGroupId())).extracting(TechMapAttachmentResponse::getId)
                .containsExactlyInAnyOrder(first.getId(), file.getId());
        assertFile(UserRole.ADMIN, first.getId(), CONTENT);
    }

    private void assertInvalid(byte[] bytes, String name, String mime) {
        var map = pdf.createMap();
        var existing = pdf.attach(map, CONTENT);
        var before = pdf.list(UserRole.ADMIN, map.getGroupId());
        var response = pdf.upload(UserRole.ADMIN, map.getGroupId(), bytes, name, mime);
        assertThat(response.statusCode()).isIn(400, 413);
        assertThat(pdf.list(UserRole.ADMIN, map.getGroupId())).usingRecursiveComparison().isEqualTo(before);
        assertFile(UserRole.ADMIN, existing.getId(), CONTENT);
    }

    private void assertFile(UserRole role, String id, byte[] expected) {
        var response = pdf.download(role, id);
        assertThat(response.statusCode()).as("PDF download as %s", role).isEqualTo(200);
        assertThat(response.contentType()).startsWith("application/pdf");
        assertThat(response.header("Content-Disposition")).contains("attachment");
        assertThat(response.asByteArray()).isEqualTo(expected);
    }
}
