package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.ResourceTrackerActorScope;
import com.erp.fixtures.ResourceViewerDisassemblyFixture;
import com.erp.pages.ResourceRelocationViewerPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.XlsxWorkbookReader;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.net.URI;
import java.nio.file.Files;

import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Resource Viewer")
@Feature("Відстеження ресурсів після розбору")
public class ResourceViewerDisassemblyUiTest extends BaseUITest {
    private ResourceViewerDisassemblyFixture fixture;
    private ResourceTrackerActorScope actor;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new ResourceViewerDisassemblyFixture(testContext, apiExecutor);
        fixture.arrange();
        if (!Boolean.getBoolean("rvw.reassembly.only")) fixture.arrangeExtended();
        fixture.arrangeReassembly();
        actor = new ResourceTrackerActorScope(testContext, apiExecutor, getPlaywrightSessionProvider(), fixture.getSender());
        var user = actor.acquire();
        injectSessionCookies(getPlaywrightSessionProvider().getSession(user.username(), user.password()),
                URI.create(ConfigProvider.getBaseUrl()).getHost());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupDisassembly() {
        try { if (fixture != null) fixture.cleanup(); }
        finally { if (actor != null) actor.release(); }
    }

    @Test
    @TestCaseId("TC-RVW-DIS-UI-005")
    @Description("A(3P+2Q) disassembled, recovered P/Q used in B(2P+Q), B moved 2/4/3. Real UI resource selection and invoice search must show B with both components, exact sums, and downloaded XLSX cells.")
    public void reassembledProductShowsItsConstituents() throws Exception {
        var before=fixture.snapshot();int[] amounts={2,4,3};
        var viewer=new ResourceRelocationViewerPage(page).open();
        for(int i=0;i<amounts.length;i++) {
            int n=amounts[i];viewer.clearFilters().selectResource(fixture.getComponentP().getName())
                    .selectResource(fixture.getComponentQ().getName()).openInvoiceSearch()
                    .addInvoice(fixture.getReassemblyMovements().get(i).getInvoiceNumber()).applyInvoices();
            page.waitForCondition(()->Double.valueOf(n*2).equals(viewer.summaryAmountForResource(fixture.getComponentP().getName()))
                    &&Double.valueOf(n).equals(viewer.summaryAmountForResource(fixture.getComponentQ().getName())));
            assertThat(page.locator("table")).containsText(fixture.getAssembledB().getName());
            assertThat(page.locator("table")).containsText(fixture.getComponentP().getName());
            assertThat(page.locator("table")).containsText(fixture.getComponentQ().getName());
            page.locator("table").evaluate("t => { t.parentElement.scrollLeft = t.parentElement.scrollWidth; }");
            viewer.attachScreenshot("TC-RVW-DIS-UI-005 — B="+n+", recovered P="+(n*2)+", Q="+n);
            var rows=XlsxWorkbookReader.firstSheet(Files.readAllBytes(viewer.exportCurrentResult().path()));
            assertThat(rows).hasSize(3);var h=rows.getFirst();
            for(var row:rows.subList(1,rows.size())) {
                String component=row.get(h.indexOf("Складові"));
                assertThat(component).isIn(fixture.getComponentP().getName(),fixture.getComponentQ().getName());
                assertThat(new java.math.BigDecimal(row.get(h.indexOf("Кількість")).replace(',','.')))
                        .isEqualByComparingTo(java.math.BigDecimal.valueOf(component.equals(fixture.getComponentP().getName())?2*n:n));
            }
        }
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-UI-006")
    @Description("Display comparison for B shipments 2,4,3: original A API equivalents 4/3,8/3,2 display as 1,3,2 in rows while summaries retain fractions. All cases and integer control are captured before aggregate assertions.")
    public void alternativeNumbersUiUsesAcceptedRounding() {
        var before=fixture.snapshot();int[] amounts={2,4,3};String[] expected={"1","3","2"};
        double[] sums={1.33333,2.66667,2};var softly=new org.assertj.core.api.SoftAssertions();
        var viewer=new ResourceRelocationViewerPage(page).open();
        for(int i=0;i<amounts.length;i++) {
            int index=i;viewer.clearFilters().selectResource(fixture.getOriginalA().getName()).openInvoiceSearch()
                    .addInvoice(fixture.getReassemblyMovements().get(i).getInvoiceNumber()).applyInvoices();
            page.waitForCondition(()->Double.valueOf(sums[index]).equals(viewer.summaryAmountForResource(fixture.getOriginalA().getName())));
            page.locator("table").evaluate("t => { t.parentElement.scrollLeft = t.parentElement.scrollWidth; }");
            viewer.attachScreenshot("TC-RVW-DIS-UI-006 — B="+amounts[i]+", expected A="+expected[i]);
            softly.assertThat(page.locator("table").innerText()).as("B=%s",amounts[i]).contains("≈ "+expected[i]);
        }
        fixture.assertUnchanged(before);softly.assertAll();
    }

    @Test
    @TestCaseId("TC-RVW-DIS-UI-003")
    @Description("Approved UI rounding: whole=1/3 displays 0.33333; whole=1.5 displays 2 in the row and 1.5 in summary; nested 4.5 displays 5. Capture before assertions; API/Excel do not replace the UI steps.")
    public void fractionalWholeAmountsUseAcceptedRounding() {
        var before=fixture.snapshot();
        var viewer=new ResourceRelocationViewerPage(page).open().clearFilters()
                .selectResource(fixture.getNestedWhole().getName()).openInvoiceSearch()
                .addInvoice(fixture.getNestedThird().getInvoiceNumber()).applyInvoices();
        page.waitForCondition(() -> Double.valueOf(0.33333).equals(viewer.summaryAmountForResource(fixture.getNestedWhole().getName())));
        viewer.attachScreenshot("TC-RVW-DIS-UI-003 — nested whole=1/3");
        assertThat(page.locator("table")).containsText("≈ 0,33333");
        viewer.clearFilters().selectResource(fixture.getNestedWhole().getName()).openInvoiceSearch()
                .addInvoice(fixture.getNestedLarge().getInvoiceNumber()).applyInvoices();
        page.waitForCondition(() -> Double.valueOf(1.5).equals(viewer.summaryAmountForResource(fixture.getNestedWhole().getName())));
        viewer.attachScreenshot("TC-RVW-DIS-UI-003 — accepted rounded row=2, precise summary=1.5");
        fixture.assertUnchanged(before);
        assertThat(page.locator("table")).containsText("≈ 2");
        assertThat(page.locator("table")).containsText("≈ 5");
    }

    @Test
    @TestCaseId("TC-RVW-DIS-UI-004")
    @Description("Real UI shows nested used parts after two disassemblies and mixed batch share only. Search original nested whole; then original whole in movement selecting one recovered plus one ordinary part. Summary=1, moved item=2 with one matching part.")
    public void nestedAndMixedOriginsRemainVisible() {
        var before=fixture.snapshot();
        var viewer=new ResourceRelocationViewerPage(page).open().clearFilters()
                .selectResource(fixture.getNestedWhole().getName()).openInvoiceSearch()
                .addInvoice(fixture.getNestedSmall().getInvoiceNumber()).applyInvoices();
        assertThat(page.locator("table")).containsText(fixture.getNestedMiddle().getName());
        assertThat(page.locator("table")).containsText(fixture.getNestedLeaf().getName());
        viewer.attachScreenshot("TC-RVW-DIS-UI-004 — two nested disassemblies");
        viewer.clearFilters().selectResource(fixture.getWhole().getName()).openInvoiceSearch()
                .addInvoice(fixture.getMixedMovement().getInvoiceNumber()).applyInvoices();
        page.waitForCondition(() -> Double.valueOf(1).equals(viewer.summaryAmountForResource(fixture.getWhole().getName())));
        assertThat(page.locator("table")).containsText(fixture.getPart().getName());
        viewer.attachScreenshot("TC-RVW-DIS-UI-004 — mixed origins, whole share=1");
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-UI-001")
    @Description("Resource tracker selects recovered component, opens invoice search, applies the actual invoice and downloads Excel through UI. Table, summary and workbook must count exactly two recovered parts.")
    public void searchAndDownloadRecoveredParts() throws Exception {
        var before = fixture.snapshot();
        var viewer = new ResourceRelocationViewerPage(page).open().clearFilters()
                .selectResource(fixture.getPart().getName()).openInvoiceSearch()
                .addInvoice(fixture.getRecoveredMovement().getInvoiceNumber());
        viewer.attachScreenshot("TC-RVW-DIS-UI-001 — recovered invoice selected");
        viewer.applyInvoices();
        assertThat(page.locator("table")).containsText(fixture.getPart().getName());
        assertThat(page.locator("table")).not().containsText(fixture.getOrdinaryMovement().getInvoiceNumber());
        page.waitForCondition(() -> Double.valueOf(2).equals(viewer.summaryAmountForResource(fixture.getPart().getName())));
        assertThat(viewer.journalRowCountContaining(fixture.getPart().getName())).isEqualTo(1);
        viewer.attachScreenshot("TC-RVW-DIS-UI-001 — recovered parts summary=2");
        var download = viewer.exportCurrentResult();
        var rows = XlsxWorkbookReader.firstSheet(Files.readAllBytes(download.path()));
        com.erp.tests.functional.resource_viewer.ResourceViewerDisassemblyApiTest.assertWorkbook(rows, fixture);
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-UI-002")
    @Description("Approved entire ancestry through real UI: original whole finds recovered part and rebuilt output, summary=3, used parts and 'З розбору' visible, downloaded Excel contains both paths. Then raw search for rebuilt shows exact historical usage=2.")
    public void showOriginalItemAndRawAfterReuse() throws Exception {
        var before = fixture.snapshot();
        var viewer = new ResourceRelocationViewerPage(page).open().clearFilters()
                .selectResource(fixture.getWhole().getName()).openInvoiceSearch()
                .addInvoice(fixture.getRecoveredMovement().getInvoiceNumber())
                .addInvoice(fixture.getRebuiltMovement().getInvoiceNumber()).applyInvoices();
        page.waitForCondition(() -> Double.valueOf(3).equals(viewer.summaryAmountForResource(fixture.getWhole().getName())));
        assertThat(page.locator("table")).containsText(fixture.getWhole().getName());
        assertThat(page.locator("table")).containsText(fixture.getPart().getName());
        assertThat(page.locator("table")).containsText(fixture.getRebuilt().getName());
        assertThat(page.locator("table").getByText("З розбору", new com.microsoft.playwright.Locator.GetByTextOptions().setExact(true))).hasCount(2);
        viewer.attachScreenshot("TC-RVW-DIS-UI-002 — whole ancestry via recovered and rebuilt, sum=3");
        var rows = XlsxWorkbookReader.firstSheet(Files.readAllBytes(viewer.exportCurrentResult().path()));
        assertThat(rows).hasSize(3);
        var headers = rows.getFirst();
        int invoice = headers.indexOf("Номер накладної");
        assertThat(rows.subList(1, rows.size()).stream().map(row -> row.get(invoice)).toList())
                .containsExactlyInAnyOrder(fixture.getRecoveredMovement().getInvoiceNumber(), fixture.getRebuiltMovement().getInvoiceNumber());
        for (var row : rows.subList(1, rows.size())) {
            assertThat(row.get(headers.indexOf("Складові"))).isEqualTo(fixture.getWhole().getName());
            assertThat(row.get(headers.indexOf("З розбору"))).contains(fixture.getWhole().getName());
            assertThat(row.get(headers.indexOf("Використані частини"))).contains(fixture.getPart().getName());
            String expected = row.get(invoice).equals(fixture.getRecoveredMovement().getInvoiceNumber()) ? "2" : "1";
            assertThat(new java.math.BigDecimal(row.get(headers.indexOf("Кількість")).replace(',', '.'))).isEqualByComparingTo(expected);
        }
        viewer.clearFilters().selectResource(fixture.getRaw().getName()).openInvoiceSearch()
                .addInvoice(fixture.getRebuiltMovement().getInvoiceNumber()).applyInvoices();
        page.waitForCondition(() -> Double.valueOf(2).equals(viewer.summaryAmountForResource(fixture.getRaw().getName())));
        assertThat(page.locator("table")).containsText(fixture.getRaw().getName());
        viewer.attachScreenshot("TC-RVW-DIS-UI-002 — original raw in reused output, sum=2");
        fixture.assertUnchanged(before);
    }
}
