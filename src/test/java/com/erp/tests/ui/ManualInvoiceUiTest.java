package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ManualInvoiceFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.request.ManualInvoiceRequest;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.ManualInvoicePage;
import com.erp.pages.components.DateRangePickerComponent;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Переміщення")
@Feature("Генерація накладних без переміщення")
@BrowserTimezone("Europe/Kyiv")
public class ManualInvoiceUiTest extends BaseUITest {
    private static final ObjectMapper JSON = new ObjectMapper();
    private static final DateTimeFormatter UI_DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private ManualInvoiceFixture data;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new ManualInvoiceFixture(testContext, apiExecutor);
        data.arrange(4);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupInvoiceStock() {
        if (data != null) {
            data.cleanup();
        }
    }

    private ManualInvoicePage open() {
        injectWorkspaceView(UserRole.ADMIN, data.storage().getId());
        var invoice = new ManualInvoicePage(page);
        invoice.openFromSidebar();
        return invoice;
    }

    @Test
    @TestCaseId("TC-MAN-INV-UI-001")
    @Description("Реальний sidebar/form flow: «Хто видав» і «Відповідальний» є textbox. Довільний текст зберігається, обидва поля очищаються при редагуванні через PUT.")
    public void draftFormSupportsFreeTextAndEmptyPeople() throws IOException {
        var form = open();
        form.createButton().click();
        assertThat(page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Хто видав"))).isEditable();
        assertThat(form.field("issued-by")).hasValue(currentUserName());
        form.field("return-required").check();
        assertThat(page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Відповідальний"))).isEditable();
        String issuer = "Черговий / № A-17";
        String responsible = "Команда повернення · Р-35";
        form.field("issued-by").fill(issuer);
        form.field("return-responsible").fill(responsible);
        form.chooseFirstResource(data.resources().getFirst().getId(), "2.5");
        form.attachScreenshot("TC-MAN-INV-UI-001 — довільний текст у полях");
        long id = trackCreated(form.submitNew("save-draft"));
        var saved = data.get(id);
        org.assertj.core.api.Assertions.assertThat(saved.issuedBy()).isEqualTo(issuer);
        org.assertj.core.api.Assertions.assertThat(saved.returnResponsible()).isEqualTo(responsible);

        form.action(id, "edit").click();
        assertThat(form.field("issued-by")).hasValue(issuer);
        assertThat(form.field("return-responsible")).hasValue(responsible);
        form.field("issued-by").clear();
        form.field("return-responsible").clear();
        assertThat(form.field("save-draft")).isEnabled();
        assertThat(form.field("generate")).isEnabled();
        form.attachScreenshot("TC-MAN-INV-UI-001 — опційні порожні поля");
        var updated = page.waitForResponse(r -> r.request().method().equals("PUT") && r.url().endsWith("/relocation-invoices/" + id),
                () -> form.field("save-draft").click());
        org.assertj.core.api.Assertions.assertThat(updated.status()).isEqualTo(200);
        var cleared = data.get(id);
        org.assertj.core.api.Assertions.assertThat(cleared.issuedBy()).isNull();
        org.assertj.core.api.Assertions.assertThat(cleared.returnResponsible()).isNull();
        org.assertj.core.api.Assertions.assertThat(cleared.items()).isEqualTo(saved.items());
        data.assertStockUnchanged();
    }

    @Test
    @TestCaseId("TC-MAN-INV-UI-002")
    @Description("Кількість 9 при запасі 8 показує повідомлення біля поля і блокує генерацію. Чернетка без номера зберігається й доступна в журналі без друку та догенерації.")
    public void overstockShowsValidationAndStillSavesDraft() throws IOException {
        var form = open();
        form.createButton().click();
        form.field("issued-by").clear();
        form.chooseFirstResource(data.resources().getFirst().getId(), "9");
        assertThat(page.getByText("Перевищує залишок на локації", new Page.GetByTextOptions().setExact(true))).isVisible();
        assertThat(form.field("exceeded")).containsText("доступне лише збереження чернетки");
        assertThat(form.field("generate")).isDisabled();
        assertThat(form.field("save-draft")).isEnabled();
        form.attachScreenshot("TC-MAN-INV-UI-002 — перевищення залишку");
        long id = trackCreated(form.submitNew("save-draft"));
        assertThat(form.row(id)).containsText("Чернетка");
        assertThat(form.row(id)).containsText("Друк недоступний для чернетки");
        assertThat(form.action(id, "add-return")).hasCount(0);
        assertThat(form.action(id, "print")).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(data.get(id).number()).isNull();
        data.assertStockUnchanged();
    }

    @Test
    @TestCaseId("TC-MAN-INV-UI-003")
    @Description("""
            Копіювання відкриває заповнену форму з типовими полями та перевіркою актуального запасу.
            Скасування повертає до журналу без нового запису. Повторне копіювання і збереження створюють
            одну чернетку з очікуваними даними. Вихідна накладна та залишки зберігають свої значення.
            """)
    public void copyDraftRebuildsDefaultsAndValidatesAvailableStock() throws IOException {
        var payload = data.request("Попередній видавець", true, "Попередній відповідальний", 9);
        var yesterday = LocalDate.now(ManualInvoiceFixture.KYIV).minusDays(1);
        var sourceRequest = new ManualInvoiceRequest(payload.storageId(), yesterday, payload.issuedBy(), true,
                yesterday.plusDays(2), payload.returnResponsible(), payload.items());
        var source = data.get(data.create(UserRole.ADMIN, sourceRequest).id());
        var baseline = Set.copyOf(data.journalIds(Map.of()));
        var form = open();
        form.action(source.id(), "copy").click();
        assertThat(form.firstAmount()).hasValue("9");
        String currentUser = currentUserName();
        assertThat(form.field("issued-by")).hasValue(currentUser);
        assertThat(form.field("return-responsible")).hasValue(currentUser);
        assertThat(form.field("return-required")).isChecked();
        assertThat(form.field("generate")).isDisabled();
        form.attachScreenshot("TC-MAN-INV-UI-003 — копія накладної");
        org.assertj.core.api.Assertions.assertThat(copyJournalIds(baseline))
                .as("Журнал одразу після відкриття копії").isEqualTo(baseline);

        form.field("cancel").click();
        assertThat(form.row(source.id())).isVisible();
        form.attachScreenshot("TC-MAN-INV-UI-003 — журнал після скасування");
        org.assertj.core.api.Assertions.assertThat(copyJournalIds(baseline))
                .as("Журнал після скасування").isEqualTo(baseline);
        data.assertStockUnchanged();

        form.action(source.id(), "copy").click();
        assertThat(form.field("save-draft")).isEnabled();
        long copyId = trackCreated(form.submitNew("save-draft"));
        assertThat(form.row(copyId)).containsText("Чернетка");
        form.attachScreenshot("TC-MAN-INV-UI-003 — збережена чернетка в журналі");

        var expectedIds = new HashSet<>(baseline);
        expectedIds.add(copyId);
        org.assertj.core.api.Assertions.assertThat(copyJournalIds(baseline))
                .as("Одна нова чернетка після збереження").isEqualTo(expectedIds);
        var copy = data.get(copyId);
        org.assertj.core.api.Assertions.assertThat(copy.id()).isNotIn(baseline);
        org.assertj.core.api.Assertions.assertThat(copy.status()).isEqualTo("DRAFT");
        org.assertj.core.api.Assertions.assertThat(copy.number()).isNull();
        org.assertj.core.api.Assertions.assertThat(copy.storage().getId()).isEqualTo(source.storage().getId());
        org.assertj.core.api.Assertions.assertThat(copy.items()).usingRecursiveComparison()
                .withComparatorForType(Comparator.<BigDecimal>naturalOrder(), BigDecimal.class).isEqualTo(source.items());
        org.assertj.core.api.Assertions.assertThat(copy.date()).isEqualTo(LocalDate.now(ManualInvoiceFixture.KYIV).toString());
        org.assertj.core.api.Assertions.assertThat(copy.issuedBy()).isEqualTo(currentUser);
        org.assertj.core.api.Assertions.assertThat(copy.returnRequired()).isTrue();
        org.assertj.core.api.Assertions.assertThat(copy.returnDate()).isEqualTo(copy.date());
        org.assertj.core.api.Assertions.assertThat(copy.returnResponsible()).isEqualTo(currentUser);
        org.assertj.core.api.Assertions.assertThat(data.get(source.id())).isEqualTo(source);
        data.assertStockUnchanged();
    }

    private Set<Long> copyJournalIds(Set<Long> baseline) {
        var ids = Set.copyOf(data.journalIds(Map.of()));
        ids.stream().filter(id -> !baseline.contains(id)).forEach(data::track);
        return ids;
    }

    @Test
    @TestCaseId("TC-MAN-INV-UI-004")
    @Description("Реальна генерація накладної з порожнім «Хто видав», догенерація з журналу з порожнім «Відповідальний», відкриття обох PDF і повторне читання запису.")
    public void emptyPeopleAllowGenerationAndBothPrintActions() throws IOException {
        var form = open();
        form.createButton().click();
        form.field("issued-by").clear();
        form.chooseFirstResource(data.resources().getFirst().getId(), "1");
        assertThat(form.field("generate")).isEnabled();
        long id = trackCreated(form.submitNew("generate"));
        assertThat(form.action(id, "add-return")).isVisible();
        var original = data.get(id);
        org.assertj.core.api.Assertions.assertThat(original.issuedBy()).isNull();
        form.action(id, "add-return").click();
        assertThat(form.dialogField("responsible")).isEditable();
        assertThat(form.dialogField("responsible")).hasValue("");
        assertThat(form.dialogField("submit")).isEnabled();
        form.attachScreenshot("TC-MAN-INV-UI-004 — зворотня без відповідального");
        form.dialogField("submit").click();
        assertThat(form.action(id, "print-return")).isVisible();
        var saved = data.get(id);
        org.assertj.core.api.Assertions.assertThat(saved.returnResponsible()).isNull();
        org.assertj.core.api.Assertions.assertThat(saved.returnNumber()).isEqualTo(original.number() + "-П");
        org.assertj.core.api.Assertions.assertThat(saved.returnDate()).isEqualTo(original.date());
        assertPdfResponse(form.waitForDocument(id, false));
        assertPdfResponse(form.waitForDocument(id, true));
        data.assertStockUnchanged();

        var beforeCopy = new HashSet<>(data.journalIds(Map.of()));
        form.action(id, "copy").click();
        assertThat(form.firstAmount()).hasValue("1");
        assertThat(form.field("issued-by")).hasValue(currentUserName());
        assertThat(form.field("return-required")).isChecked();
        var afterCopy = new HashSet<>(data.journalIds(Map.of()));
        afterCopy.removeAll(beforeCopy);
        afterCopy.forEach(data::track);
    }

    @Test
    @TestCaseId("TC-MAN-INV-UI-005")
    @Description("Журнал згортає четвертий ресурс, фільтрує за видавцем, назвою й датою, сортує за датою та очищає фільтри. На контрольній локації без фічефлага дії створення недоступні.")
    public void journalFiltersAndExpandsResources() {
        var payload = data.request("Зміна-рядки-" + data.storage().getId(), false, null, 2);
        var items = data.resources().stream().map(resource -> new ManualInvoiceRequest.Item(resource.getId(), BigDecimal.valueOf(2))).toList();
        var draft = data.create(UserRole.ADMIN, new ManualInvoiceRequest(payload.storageId(), payload.date(),
                payload.issuedBy(), false, null, null, items));
        var earlier = data.create(UserRole.ADMIN, new ManualInvoiceRequest(payload.storageId(), payload.date().minusDays(2),
                payload.issuedBy(), false, null, null, payload.items()));
        var journal = open();
        var row = journal.row(draft.id());
        assertThat(row).containsText(draft.items().getFirst().name());
        assertThat(row).containsText("2 " + draft.items().getFirst().unit());
        assertThat(row.getByText(draft.items().getLast().name(), new Locator.GetByTextOptions().setExact(true))).hasCount(0);
        var expand = row.getByText(Pattern.compile("Ще 1 позиці.*"));
        expand.click();
        var fourth = page.getByText(draft.items().getLast().name(), new Page.GetByTextOptions().setExact(true));
        assertThat(fourth).isVisible();
        journal.attachScreenshot("TC-MAN-INV-UI-005 — розгорнутий перелік ресурсів");
        row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Згорнути")).click();
        assertThat(fourth).isHidden();
        journal.journalFilter("resource-name").fill(draft.items().getFirst().name());
        journal.journalFilter("issued-by").fill(payload.issuedBy() + "-missing");
        assertThat(row).hasCount(0);
        journal.journalFilter("issued-by").fill(payload.issuedBy());
        assertThat(row).isVisible();
        assertThat(journal.row(earlier.id())).isVisible();

        var filteredRows = page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(payload.issuedBy()));
        assertThat(filteredRows.first()).containsText(LocalDate.parse(draft.date()).format(UI_DATE));
        org.assertj.core.api.Assertions.assertThat(journal.sortDateAscending()).as("Ascending date in list request").isTrue();
        assertThat(filteredRows.first()).containsText(LocalDate.parse(earlier.date()).format(UI_DATE));
        new DateRangePickerComponent(page, ConfigProvider.getUiTimeoutSeconds() * 1000).setRange(payload.date(), payload.date());
        assertThat(row).isVisible();
        assertThat(journal.row(earlier.id())).hasCount(0);
        journal.journalFilter("reset").click();
        assertThat(journal.journalFilter("issued-by")).hasValue("");
        assertThat(journal.journalFilter("resource-name")).hasValue("");
        assertThat(row).isVisible();
        assertThat(journal.row(earlier.id())).isVisible();
        new AppSidebarPage(page).selectWorkspaceByName(data.control().getName());
        assertThat(journal.createButton()).hasCount(0);
        assertThat(journal.navLink()).hasCount(0);
    }

    private long trackCreated(Response response) throws IOException {
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isIn(200, 201);
        long id = JSON.readTree(response.body()).path("id").asLong();
        data.track(id);
        return id;
    }

    private static void assertPdfResponse(Response response) {
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        org.assertj.core.api.Assertions.assertThat(response.headers().get("content-type")).contains("application/pdf");
        org.assertj.core.api.Assertions.assertThat(response.body().length).isGreaterThan(100);
    }

    private String currentUserName() {
        var user = new UserFixture(testContext, apiExecutor).getMe(UserRole.ADMIN);
        return user.getName() == null || user.getName().isBlank() ? user.getUsername() : user.getName();
    }
}
