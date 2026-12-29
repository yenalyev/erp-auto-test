package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.pages.*;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.assertions.LowValueWriteOffExportAssertions;
import com.erp.utils.helpers.XlsxWorkbookReader;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.time.LocalDate;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Inventory") @Feature("REQ-WRITEOFF-UX — Уніфікація списань")
@BrowserTimezone(BrowserTimezone.KYIV)
public class WriteOffUxUiTest extends BaseUITest {
    private ExpenseWriteOffFixture e;
    private LowValueWriteOffExportFixture m;
    private long expense,excluded,reason;
    private Long controlExpense;
    private boolean categoryChanged;
    private String longText;
    @BeforeClass(alwaysRun=true,dependsOnMethods="baseTestClassSetup") public void prepare() {
        e=new ExpenseWriteOffFixture(testContext,apiExecutor); e.prepare(true);
        m=new LowValueWriteOffExportFixture(testContext,apiExecutor); m.prepareExport();
        e.changeCategory(e.raw,m.categoryId);categoryChanged=true;
        longText="Український текст «ремонт» & <деталь> 50%\n".repeat(12)+"КІНЕЦЬ ОПИСУ";
        var body=e.body(1);body.put("description",e.marker+" needle "+longText);expense=e.create(body);
        body=e.body(2);body.put("description",e.marker+" excluded");excluded=e.create(body);
        var low=m.body(m.a.getId(),List.of(LowValueWriteOffFixture.asset(m.low.getId(),.25)));
        low.put("reason",m.marker+" needle "+longText);low.put("comment",m.marker+" notes "+longText);
        reason=m.create(UserRole.ADMIN,low);
    }
    @AfterClass(alwaysRun=true) public void cleanup() {
        try {
            if(categoryChanged)e.changeCategory(e.raw,e.raw.getCategory().getId());
        } finally {try {if(e!=null)e.cleanup();} finally {if(m!=null)m.cleanup();}}
    }
    private WriteOffJournalPage open(boolean expense) {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());
        page.navigate(ConfigProvider.getBaseUrl());
        page.evaluate("localStorage.clear()");
        new AppSidebarPage(page).selectWorkspaceByName(expense?e.a.getName():m.a.getName());
        return new WriteOffJournalPage(page,expense).open();
    }
    @Test @TestCaseId("TC-WOUX-UI-001")
    @Description("AC-01: real tabs, computed field dimensions, order and shared placeholders; reset tooltip, create name and target form; specific columns preserved.")
    public void sharedControlsAndCreation() {
        page.setViewportSize(1600,1000);
        var journal=open(true);var styles=journal.fieldStyles();
        var resourcePlaceholder=journal.control("filter-resource-name").getAttribute("placeholder");
        for(boolean expense:List.of(true,false)) {
            if(!expense) {
                page.getByRole(AriaRole.TAB,new Page.GetByRoleOptions().setName("Списання МШП").setExact(true)).click();
                journal=new WriteOffJournalPage(page,false);
                assertThat(journal.text()).isVisible();
                // The tab preserves the expense workspace. Only the MShP fixture has a row
                // for the second journal, and an empty journal renders no column headers.
                new AppSidebarPage(page).selectWorkspaceByName(m.a.getName());
                journal.open();
                assertThat(page.getByTestId(journal.rowPrefix()+"-row-"+reason)).isVisible();
            }
            assertThat(journal.fieldStyles()).as("Same control geometry and styling").isEqualTo(styles);
            assertThat(journal.control("filter-resource-name")).hasAttribute("placeholder",resourcePlaceholder);
            var panel=journal.text().locator("..").locator("..");
            var labels=panel.locator("label").allTextContents().stream().map(String::trim).toList();
            assertThat(labels).containsExactly(expense?"Пошук за описом":"Пошук за причиною","Назва ресурсу","Категорії","Період");
            assertThat(page.getByText("Фільтри",new Page.GetByTextOptions().setExact(true))).hasCount(0);
            assertThat(journal.control("create")).hasText("Нове списання");
            journal.tooltip(journal.control("filter-reset"),"Скинути фільтри","TC-WOUX-UI-001 — reset tooltip "+expense);
            assertThat(page.locator("th").filter(new Locator.FilterOptions().setHasText(expense?"Люди · люд-год":"Причина списання"))).isVisible();
            journal.control("create").click();
            if(expense) assertThat(page.getByTestId("expense-write-off-form-description")).isVisible();
            else assertThat(page.getByTestId("low-value-write-off-reason")).isVisible();
            journal.open();
        }
    }
    private void expenseExcel(WriteOffJournalPage journal,List<Long> ids) throws Exception {
        var rows=XlsxWorkbookReader.sheets(journal.download(),Locale.ROOT).values().iterator().next();
        assertThat(rows).hasSize(ids.size()+1);
        for(long id:ids) {
            boolean control=Objects.equals(controlExpense,id);
            String desc=e.get(id,control?e.b.getId():e.a.getId()).jsonPath().getString("description");
            assertThat(rows.subList(1,rows.size())).anySatisfy(row->assertThat(row).contains(desc,e.raw.getName(),control?e.b.getName():e.a.getName(),"1.5"));
        }
    }
    @Test @TestCaseId("TC-WOUX-UI-002")
    @Description("AC-02/03 expense: UI description+resource+category+today, exact rows/totals/XLSX, empty intersection, reset to initial period without leaving location. Reads preserve stock and records.")
    public void expenseFiltersSummaryAndExcel() throws Exception {
        var before=e.batches(); var snapshot=e.get(expense,e.a.getId()).jsonPath().getMap("");
        var journal=open(true);String period=journal.initialPeriod();
        journal.search("needle");journal.resource(e.raw.getName());journal.category(m.categoryId,m.marker+"-export-category");
        var today=LocalDate.parse(ExpenseWriteOffFixture.today());journal.dates(today,today);
        journal.expect(List.of(expense),1,1.5);journal.attachScreenshot("TC-WOUX-UI-002 — expense filters");expenseExcel(journal,List.of(expense));
        journal.search(e.marker+" missing");journal.expect(List.of(),0,0.0);expenseExcel(journal,List.of());
        journal.category(m.categoryId,m.marker+"-export-category");
        journal.category(m.controlCategoryId,m.marker+"-empty-category");
        journal.reset();assertThat(journal.text()).hasValue("");assertThat(journal.control("filter-resource-name")).hasValue("");
        assertThat(journal.control("filter-dates")).hasText(period);
        journal.expect(List.of(expense,excluded),2,3.0);expenseExcel(journal,List.of(expense,excluded));
        var body=e.body(1);body.put("storageId",e.b.getId());body.put("description",e.marker+" control-location");
        controlExpense=e.create(body);
        try {
            journal.open();journal.expect(List.of(expense,excluded),2,3.0);expenseExcel(journal,List.of(expense,excluded));
            new AppSidebarPage(page).selectAllLocations();journal.open();journal.search(e.marker);
            journal.expect(List.of(expense,excluded,controlExpense),3,4.5);
            expenseExcel(journal,List.of(expense,excluded,controlExpense));
            journal.attachScreenshot("TC-WOUX-UI-002 — all locations with control record");
        } finally {e.remove(controlExpense,e.b.getId());controlExpense=null;}
        assertThat(e.batches()).isEqualTo(before);assertThat(e.get(expense,e.a.getId()).jsonPath().getMap("")).isEqualTo(snapshot);e.assertStock(7,5);
    }
    private void lowVerify(WriteOffJournalPage journal,List<Map<String,Object>> rows,String label) throws Exception {
        int positions=rows.stream().mapToInt(r->((List<?>)r.get("assets")).size()).sum();
        journal.expect(rows.stream().map(r->((Number)r.get("id")).longValue()).toList(),positions,null);
        journal.attachScreenshot(label);LowValueWriteOffExportAssertions.assertMatches(journal.download(),rows);
    }
    @Test @TestCaseId("TC-WOUX-UI-003")
    @Description("AC-02/03 MShP: reason+resource+category+period intersection; exact zero/nonzero summary and Excel cells; reset restores all filters; location A excludes B; all-locations marker includes A/B. API snapshot verifies read isolation.")
    public void reasonFiltersSummaryAndExcel() throws Exception {
        var snapshot=m.snapshot();var journal=open(false);String period=journal.initialPeriod();
        var today=LocalDate.parse(LowValueWriteOffFixture.today());
        journal.search("needle");journal.resource(m.low.getName());journal.category(m.categoryId,m.marker+"-export-category");journal.dates(today,today);
        lowVerify(journal,List.of(m.record(reason,m.a.getId())),"TC-WOUX-UI-003 — combined reason filter");
        journal.resource(m.second.getName());lowVerify(journal,List.of(),"TC-WOUX-UI-003 — empty intersection");
        journal.category(m.categoryId,m.marker+"-export-category");journal.category(m.controlCategoryId,m.marker+"-empty-category");
        journal.reset();assertThat(journal.text()).hasValue("");assertThat(journal.control("filter-resource-name")).hasValue("");
        assertThat(journal.control("filter-dates")).hasText(period);
        lowVerify(journal,m.records(m.a.getId()),"TC-WOUX-UI-003 — reset retains location A");
        new AppSidebarPage(page).selectAllLocations();journal.open();journal.search(m.marker);
        var both=new ArrayList<>(m.records(m.a.getId()));both.addAll(m.records(m.b.getId()));
        lowVerify(journal,both,"TC-WOUX-UI-003 — all locations scoped by marker");
        assertThat(m.snapshot()).isEqualTo(snapshot);
    }
    @Test @TestCaseId("TC-WOUX-UI-004")
    @Description("AC-04: actual pointer movement over clipped long description, reason and notes, exact Unicode/newlines/symbols and tooltip close; persisted snapshots unchanged.")
    public void fullTextTooltips() {
        var journal=open(true);journal.search("needle");journal.expect(List.of(expense),1,1.5);
        var cell=page.getByTestId("expense-write-off-row-"+expense+"-description");
        assertThat((Boolean)cell.evaluate("e=>e.scrollHeight>e.clientHeight")).isTrue();
        journal.tooltip(cell,e.marker+" needle "+longText,"TC-WOUX-UI-004 — full expense description");
        journal=open(false);journal.search("needle");journal.expect(List.of(reason),1,null);
        var record=m.record(reason,m.a.getId());
        for(String field:List.of("reason","comment")) {
            cell=page.getByTestId("low-value-write-off-row-"+reason+"-"+field);
            assertThat((Boolean)cell.evaluate("e=>e.scrollHeight>e.clientHeight")).isTrue();
            journal.tooltip(cell,record.get(field).toString(),"TC-WOUX-UI-004 — full MShP "+field);
        }
        assertThat(m.record(reason,m.a.getId())).isEqualTo(record);
    }
    @Test @TestCaseId("TC-WOUX-UI-005")
    @Description("AC-05: 390/768px real viewport; visible filters inside viewport and pairwise non-overlapping; search/reset remains usable on both tabs.")
    public void narrowFilterLayout() {
        for(int width:List.of(390,768)) for(boolean expense:List.of(true,false)) {
            page.setViewportSize(1400,900);var journal=open(expense);
            page.setViewportSize(width,900);journal.assertLayout();
            journal.search("missing-"+(expense?e.marker:m.marker));journal.expect(List.of(),0,expense?0.0:null);
            journal.reset();assertThat(journal.text()).hasValue("");journal.assertLayout();
            journal.attachScreenshot("TC-WOUX-UI-005 — "+width+"px "+expense);
        }
    }
}
