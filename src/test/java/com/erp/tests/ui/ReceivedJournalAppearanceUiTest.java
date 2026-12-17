package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.SupplierInvoiceFlowFixture;
import com.erp.pages.ReceivedJournalPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Переміщення") @Feature("CPMA-1272 — журнал Отримано")
@BrowserTimezone(BrowserTimezone.KYIV)
public class ReceivedJournalAppearanceUiTest extends BaseUITest {
    private static final int[] WIDTHS = {1920, 1280, 768, 375};
    private static final Pattern KEEPER_LABEL = Pattern.compile("№\\s*від\\s*комірника", Pattern.CASE_INSENSITIVE);
    private static final Pattern OPTIONAL_BADGE = Pattern.compile("^Опці(?:йно|йна|йний)$", Pattern.CASE_INSENSITIVE);
    private SupplierInvoiceFlowFixture data;
    private long empty, partial, covered, partialInvoice, coveredInvoice;
    private final Map<Long, Map<String, Object>> receiptsBefore = new LinkedHashMap<>();
    private final Map<Long, Map<String, Object>> documentsBefore = new LinkedHashMap<>();
    private final Map<Long, Map<String, Object>> invoicesBefore = new LinkedHashMap<>();

    @BeforeClass(alwaysRun = true) @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new SupplierInvoiceFlowFixture(testContext, apiExecutor);
        data.arrange();
        empty = data.receive(3);
        partial = data.receive(4);
        covered = data.receive(2);
        partialInvoice = invoiceFor(partial, 2, "-partial");
        coveredInvoice = invoiceFor(covered, 2, "-covered");
        for (long id : List.of(empty, partial, covered)) {
            receiptsBefore.put(id, data.catalog.savedRelocation(id));
            documentsBefore.put(id, data.documents(id).jsonPath().getMap(""));
        }
        for (long id : List.of(partialInvoice, coveredInvoice)) invoicesBefore.put(id, data.get(id).jsonPath().getMap(""));
        org.assertj.core.api.Assertions.assertThat(data.documents(empty).jsonPath().getString("summary.status")).isEqualTo("OPTIONAL");
        org.assertj.core.api.Assertions.assertThat(data.documents(partial).jsonPath().getString("summary.status")).isEqualTo("OPTIONAL");
        org.assertj.core.api.Assertions.assertThat(data.documents(partial).jsonPath().getDouble("summary.covered")).isEqualTo(2);
        org.assertj.core.api.Assertions.assertThat(data.documents(covered).jsonPath().getString("summary.status")).isEqualTo("COVERED");
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.recipient());
        Allure.addAttachment("CPMA-1272 owned data", "recipient=" + data.recipient() + "; supplier=" + data.supplier()
                + "; receipts=" + receiptsBefore.keySet() + "; invoices=" + invoicesBefore.keySet());
    }

    private long invoiceFor(long receipt, double amount, String suffix) {
        var body = data.request(data.marker() + suffix, true, List.of(data.line(amount)));
        body.put("sourceRelocationId", receipt);
        return data.create(body);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupOwnedData() { if (data != null) data.cleanup(); }

    @Test(groups = "cpma-1272") @TestCaseId("TC-CPMA-1272-UI-001")
    @Description("Реальний журнал Отримано: основний номер збережено, № від комірника відсутній у рядках/картках і подробицях; чотири ширини, reload; API та stock незмінні.")
    public void keeperNumberIsNotRepeated() throws Exception {
        var softly = new SoftAssertions();
        try {
            for (int width : WIDTHS) {
                var ui = new ReceivedJournalPage(page).open(width);
                for (int iteration = 0; iteration < 2; iteration++) {
                    if (iteration == 1) { page.reload(); page.getByRole(AriaRole.TABPANEL).waitFor(); }
                    for (long id : receiptsBefore.keySet()) {
                        ui.row(id).waitFor();
                        String number = receiptsBefore.get(id).get("invoiceNumber").toString();
                        softly.assertThat(ui.row(id).innerText()).as("Основний номер %s на %s px", id, width).contains(number);
                        ui.expand(id);
                        assertNoText(softly, ui.row(id), KEEPER_LABEL, "№ від комірника, рядок " + id);
                        assertNoText(softly, ui.details(id), KEEPER_LABEL, "№ від комірника, подробиці " + id);
                    }
                    evidence("TC-CPMA-1272-UI-001-" + width + "-" + iteration);
                }
            }
            softly.assertAll();
        } finally { verifyUnchanged(); }
    }

    @Test(groups = "cpma-1272") @TestCaseId("TC-CPMA-1272-UI-002")
    @Description("OPTIONAL без links і з частковим зв’язком: бейдж прихований; меню документів/Деталі та посилання збережені. Без зміни статусів API.")
    public void optionalBadgeIsHiddenAndDocumentsRemainAccessible() throws Exception {
        var softly = new SoftAssertions();
        try {
            for (int width : WIDTHS) {
                var ui = new ReceivedJournalPage(page).open(width);
                for (long id : List.of(empty, partial)) {
                    ui.row(id).waitFor(); ui.expand(id);
                    assertNoText(softly, ui.row(id), OPTIONAL_BADGE, "OPTIONAL, рядок " + id);
                    assertNoText(softly, ui.details(id), OPTIONAL_BADGE, "OPTIONAL, подробиці " + id);
                    if (id == partial) assertThat(ui.documentLink(id, partialInvoice)).isVisible();
                    evidence("TC-CPMA-1272-UI-002-" + width + "-" + id);
                    ui.openDocumentsMenu(id);
                    assertThat(page.getByTestId("relocation-row-" + id + "-documents-details")).isVisible();
                    page.keyboard().press("Escape");
                }
            }
            softly.assertAll();
        } finally { verifyUnchanged(); }
    }

    @Test(groups = "cpma-1272") @TestCaseId("TC-CPMA-1272-UI-003")
    @Description("Суміжна регресія: COVERED зберігає бейдж Закрито за документами та робоче посилання на ту саму накладну на чотирьох ширинах.")
    public void coveredBadgeAndInvoiceLinkRemainVisible() throws Exception {
        try {
            for (int width : WIDTHS) {
                var ui = new ReceivedJournalPage(page).open(width);
                ui.row(covered).waitFor(); ui.expand(covered);
                Locator scope = ui.row(covered).or(ui.details(covered));
                assertThat(scope.getByText("Закрито за документами", new Locator.GetByTextOptions().setExact(true))).isVisible();
                assertThat(ui.documentLink(covered, coveredInvoice)).isVisible();
                evidence("TC-CPMA-1272-UI-003-" + width);
                ui.documentLink(covered, coveredInvoice).click();
                page.waitForURL(ConfigProvider.getBaseUrl() + "/supplier-invoices/" + coveredInvoice);
                assertThat(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions()
                        .setName("Накладна " + invoicesBefore.get(coveredInvoice).get("number")).setExact(false))).isVisible();
            }
        } finally { verifyUnchanged(); }
    }

    private void assertNoText(SoftAssertions softly, Locator scope, Pattern text, String label) {
        long visible = scope.getByText(text).all().stream().filter(Locator::isVisible).count();
        softly.assertThat(visible).as(label + " at " + page.viewportSize().width + "px").isZero();
    }

    @Step("GET: UI-перегляд не змінює надходження, документи, накладні та stock")
    private void verifyUnchanged() {
        receiptsBefore.forEach((id, before) -> org.assertj.core.api.Assertions.assertThat(data.catalog.savedRelocation(id)).isEqualTo(before));
        documentsBefore.forEach((id, before) -> org.assertj.core.api.Assertions.assertThat(data.documents(id).jsonPath().getMap("")).isEqualTo(before));
        invoicesBefore.forEach((id, before) -> org.assertj.core.api.Assertions.assertThat(data.get(id).jsonPath().getMap("")).isEqualTo(before));
        org.assertj.core.api.Assertions.assertThat(data.catalog.stock(data.recipient(), data.catalog.resource.getId())).isEqualTo(9);
        data.isolation();
    }

    private void evidence(String name) throws Exception {
        Path folder = Path.of(System.getProperty("cpma1272.evidence.dir", "target/cpma-1272-evidence"));
        Files.createDirectories(folder);
        page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(folder.resolve(name + ".png")));
        attachScreenshot(name);
    }
}
