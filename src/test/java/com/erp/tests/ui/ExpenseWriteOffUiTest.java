package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.request.ResourceBatchSelectionRequest;
import com.erp.pages.*;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.data.TestPng;
import com.erp.utils.helpers.XlsxWorkbookReader;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.Pattern;
import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Inventory") @Feature("REQ-WMS-EXPENSE — Списання витрат")
@BrowserTimezone(BrowserTimezone.KYIV)
public class ExpenseWriteOffUiTest extends BaseUITest {
    private ExpenseWriteOffFixture f;
    private ExpenseWriteOffPage journal;
    @BeforeClass(alwaysRun=true) public void prepareExpense() {f=new ExpenseWriteOffFixture(testContext,apiExecutor);f.prepare();}
    @AfterClass(alwaysRun=true) public void cleanupExpense() {if(f!=null) f.cleanup();}
    private void openLocation() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());
        page.navigate(ConfigProvider.getBaseUrl());
        new AppSidebarPage(page).selectWorkspaceByName(f.a.getName());
        journal=new ExpenseWriteOffPage(page).open();assertThat(page.getByTestId("expense-write-offs-export")).isVisible();
    }
    private long createDescription(String description) {
        var body=f.body(1);body.put("description",description);return f.create(body);
    }
    private void assertDescriptionTooltip(long id,String description,String testId) {
        Allure.step("Real pointer hover exposes the complete persisted description",()->{
            journal.hoverDescription(id);
            journal.attachScreenshot(testId+" — full description on hover");
            assertThat(page.getByRole(AriaRole.TOOLTIP)).hasText(description);
            assertThat(page.getByRole(AriaRole.TOOLTIP).textContent()).as("Exact text including line breaks and symbols").isEqualTo(description);
        });
        journal.leaveDescription();
    }
    @Test @TestCaseId("TC-EXP-UI-007")
    @Description("AC-11. API multipart prepares an isolated expense with Ukrainian multiline text. Real UI hover must show its full description, including the clipped tail; hover must not mutate records, batches or control stock.")
    public void fullDescriptionTooltip() {
        String description=f.marker+" — повний звіт\n"+
                "Монтаж та перевірка матеріалів: «корпус» & <деталь>, 50% + 2 = готово. ".repeat(8)+
                "\nКІНЕЦЬ ОПИСУ — останній рядок";
        long id=createDescription(description);
        try {
            var snapshot=f.get(id,f.a.getId()).jsonPath().getMap("");var batches=f.batches();
            openLocation();journal.filter(f.marker);assertThat(journal.row(id)).isVisible();
            assertThat(journal.descriptionCell(id)).hasText(description);
            assertThat((Boolean)journal.descriptionCell(id).evaluate("e => e.scrollHeight > e.clientHeight"))
                    .as("Long description is actually clipped in the journal cell").isTrue();
            assertDescriptionTooltip(id,description,"TC-EXP-UI-007");
            Allure.step("Hover preserves persisted record, batches and control location",()->{
                assertThat(f.get(id,f.a.getId()).jsonPath().getMap("")).isEqualTo(snapshot);
                assertThat(f.batches()).isEqualTo(batches);f.assertStock(9,5);
            });
        } finally {f.remove(id,f.a.getId());}
        f.assertBaseline();
    }
    @Test @TestCaseId("TC-EXP-UI-008")
    @Description("AC-11. Hover two neighbouring records with distinct short descriptions. Each tooltip shows only its own text, closes on pointer leave, and leaves both records and stock unchanged.")
    public void shortDescriptionTooltipAndRowIsolation() {
        String first=f.marker+" Коротко",second=f.marker+" Інший опис";
        long id=createDescription(first);Long other=null;
        try {
            other=createDescription(second);
            var before=f.get(id,f.a.getId()).jsonPath().getMap("");var control=f.get(other,f.a.getId()).jsonPath().getMap("");
            openLocation();journal.filter(f.marker);assertThat(journal.row(id)).isVisible();assertThat(journal.row(other)).isVisible();
            assertDescriptionTooltip(id,first,"TC-EXP-UI-008");
            assertDescriptionTooltip(other,second,"TC-EXP-UI-008");
            assertDescriptionTooltip(id,first,"TC-EXP-UI-008");
            assertThat(f.get(id,f.a.getId()).jsonPath().getMap("")).isEqualTo(before);
            assertThat(f.get(other,f.a.getId()).jsonPath().getMap("")).isEqualTo(control);f.assertStock(8,5);
        } finally {
            try {if(other!=null)f.remove(other,f.a.getId());} finally {f.remove(id,f.a.getId());}
        }
        f.assertBaseline();
    }
    @Test @TestCaseId("TC-EXP-UI-009")
    @Description("AC-11. Open an existing expense, change only description through the real UI (JSON PUT with unchanged materials/date/people/hours), reread GET, reopen the journal and hover: the tooltip must contain the saved new text.")
    public void editedDescriptionTooltip() {
        String original=f.marker+" Початковий опис",edited=f.marker+" Оновлено\n«Ремонт» & <монтаж> завершено";
        long id=createDescription(original);
        try {
            openLocation();assertThat(journal.descriptionCell(id)).hasText(original);
            Allure.step("Edit description in UI and reread the saved record",()->{
                journal.edit(id);journal.description().fill(edited);
                assertThat(journal.save("PUT").status()).isEqualTo(200);
                var persisted=f.get(id,f.a.getId());assertThat(persisted.statusCode()).isEqualTo(200);
                assertThat(persisted.jsonPath().getString("description")).isEqualTo(edited);
            });
            journal.open();journal.filter(f.marker);assertThat(journal.row(id)).isVisible();
            assertDescriptionTooltip(id,edited,"TC-EXP-UI-009");f.assertStock(9,5);
        } finally {f.remove(id,f.a.getId());}
        f.assertBaseline();
    }
    @Test @TestCaseId("TC-EXP-UI-006")
    public void deniedUserCannotOpenExpense() {
        UserFixture users=new UserFixture(testContext,apiExecutor);
        var actor=users.createPermissionActor(getPlaywrightSessionProvider(),List.of(),List.of());
        try {
            new AccessFixture(testContext,apiExecutor).ensureGrants(actor.userId(),List.of(),List.of("location.read","inventory.read","resource.read"),com.erp.models.access.GrantScopeKind.LOCATION,f.a.getId());
            apiExecutor.setSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR,actor.username(),actor.password());
            assertThat(new AccessFixture(testContext,apiExecutor).hasEffectivePermission(actor.userId(),"expense-write-off.read",f.a.getId())).isFalse();
            browserContext.clearCookies();injectSessionCookies(cachedSessionCookies(UserRole.DYNAMIC_GLOBAL_ACTOR),sessionCookieDomain());
            // A single allowed location is selected automatically; its workspace selector is hidden.
            page.navigate(ConfigProvider.getBaseUrl()+"/inventory");
            assertThat(page.getByText(f.a.getName(),new Page.GetByTextOptions().setExact(false)).first()).isVisible();
            assertThat(new AppSidebarPage(page).isNavItemVisible("Списання")).isFalse();
            page.navigate(ConfigProvider.getBaseUrl()+"/expense-write-offs");
            assertThat(page.getByText("403",new Page.GetByTextOptions().setExact(true))).isVisible();
            assertThat(page.getByTestId("expense-write-offs-create")).hasCount(0);
            attachScreenshot("TC-EXP-UI-006 — direct route denied");f.assertBaseline();
        } finally {
            browserContext.clearCookies();apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR);users.deactivateTrackedUsers();
            assertThat(users.getUser(UserRole.ADMIN,actor.userId()).isEnabled()).isFalse();
        }
    }
    @Test @TestCaseId("TC-EXP-UI-001")
    public void navigationFeatureAndColumns() {
        openLocation();var sidebar=new AppSidebarPage(page);assertThat(sidebar.isNavItemVisible("Списання")).isTrue();
        page.locator("[data-sidebar='menu-button']").filter(new Locator.FilterOptions().setHasText("Списання")).first().click();
        assertThat(page.getByRole(AriaRole.TAB,new Page.GetByRoleOptions().setName("Списання витрат").setExact(true))).isVisible();
        assertThat(page.getByRole(AriaRole.TAB,new Page.GetByRoleOptions().setName("Списання МШП").setExact(true))).isVisible();
        assertThat(page.getByTestId("expense-write-offs-create")).isEnabled();
        // The empty state replaces the table. Verify headers against our own persisted row.
        long id = createDescription(f.marker + " columns");
        try {
            journal.open();
            assertThat(journal.row(id)).isVisible();
            for (String col : List.of("Дата", "Локація", "Ресурси", "Створив", "Опис", "Люди · люд-год", "Дії"))
                assertThat(page.locator("thead th").filter(new Locator.FilterOptions().setHasText(col))).isVisible();
            attachScreenshot("TC-EXP-UI-001 — expense journal and columns");
        } finally {
            f.remove(id, f.a.getId());
        }
        f.assertBaseline();
        sidebar.selectWorkspaceByName(f.b.getName());
        // A workspace change redirects to the first allowed page. Reopen the write-off group.
        sidebar.openGroup("Списання");
        page.waitForURL("**/inventory/low-value-write-offs");
        assertThat(page.getByTestId("low-value-write-off-filter-resource-name")).isVisible();
        assertThat(page.getByRole(AriaRole.TAB,new Page.GetByRoleOptions().setName("Списання витрат").setExact(true))).hasCount(0);
        assertThat(page.getByTestId("low-value-write-off-create")).isVisible();
        attachScreenshot("TC-EXP-UI-001 — MShP accessible without expense feature");
    }
    @Test @TestCaseId("TC-EXP-UI-002")
    public void formValidationAndTimeControls() {
        openLocation();journal.createForm();assertThat(journal.submit()).isDisabled();
        assertThat(page.getByText("Локація: "+f.a.getName(),new Page.GetByTextOptions().setExact(false))).isVisible();
        assertThat(page.getByTestId("expense-write-off-form-date")).containsText(java.time.LocalDate.parse(ExpenseWriteOffFixture.today()).format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")));
        journal.description().fill(f.marker+" ui-validation");assertThat(journal.submit()).isDisabled();
        journal.material(f.raw.getName());journal.amount().fill("1");journal.workers().fill("2");
        for(int preset:new int[]{4,6,8,12}) {
            page.getByTestId("expense-write-off-form-hours-preset-"+preset).click();
            assertThat(journal.hours()).hasValue(String.valueOf(preset));
            assertThat(page.getByTestId("expense-write-off-form-labor-hours")).hasText((2*preset)+" год");
        }
        page.getByTestId("expense-write-off-form-workers-increase").click();assertThat(journal.workers()).hasValue("3");
        page.getByTestId("expense-write-off-form-workers-decrease").click();assertThat(journal.workers()).hasValue("2");
        for(String h:List.of("0","0.25","")) {journal.hours().fill(h);assertThat(journal.submit()).isDisabled();}
        journal.hours().fill("0.5");assertThat(page.getByTestId("expense-write-off-form-labor-hours")).hasText("1 год");
        for(String q:List.of("0","-1","10.5")) {journal.amount().fill(q);assertThat(journal.submit()).isDisabled();}
        assertThat(page.getByText("Перевищує залишок на локації")).isVisible();
        attachScreenshot("TC-EXP-UI-002 — exceeding stock blocks save");journal.amount().fill("10");assertThat(journal.submit()).isEnabled();
        page.getByTestId("expense-write-off-form-add-row").click();assertThat(page.locator("input[data-testid$='-amount']")).hasCount(2);
        page.locator("button[data-testid$='-remove'][data-testid^='expense-write-off-form-row-']").last().click();
        journal.description().fill("");assertThat(journal.submit()).isDisabled();page.getByTestId("expense-write-off-form-cancel").click();f.assertBaseline();
    }
    @Test @TestCaseId("TC-EXP-UI-003")
    public void createEditDeleteAndAttachment() throws Exception {
        openLocation();journal.createForm();journal.description().fill(f.marker+" ui-work");journal.workers().fill("2");journal.hours().fill("0.5");
        journal.material(f.raw.getName());journal.amount().fill("2");byte[] bytes=TestPng.onePixel();
        page.getByTestId("expense-write-off-form-file-input").setInputFiles(new FilePayload(f.marker+".png","image/png",bytes));
        attachScreenshot("TC-EXP-UI-003 — completed work and attachment");var response=journal.save("POST");
        assertThat(response.status()).as(response.text()).isEqualTo(200);var saved=new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.body());long id=saved.path("id").asLong();f.track(id,f.a.getId());
        try {
            assertThat(page.getByTestId("expense-write-off-view-edit")).isVisible();
            assertThat(page.getByTestId("expense-write-off-view-resource-"+f.raw.getId()+"-0")).containsText(f.raw.getName());
            assertThat(page.getByText(f.marker+" ui-work",new Page.GetByTextOptions().setExact(true))).isVisible();
            f.assertStock(8,5);var persisted=f.get(id,f.a.getId());assertThat(persisted.jsonPath().getDouble("laborHours")).isEqualTo(1);
            long file=persisted.jsonPath().getLong("files[0].id");
            var content=apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EXPENSE_WRITE_OFF_FILE,UserRole.ADMIN,Map.of("storageId",f.a.getId()),id,file);
            assertThat(content.statusCode()).isEqualTo(200);assertThat(content.asByteArray()).isEqualTo(bytes);
            journal.open();assertThat(journal.row(id)).isVisible();
            var documents=page.getByTestId("expense-write-off-row-"+id+"-files");
            assertThat(documents).hasAttribute("title",f.marker+".png");
            var downloaded=page.waitForDownload(()->documents.click());
            assertThat(downloaded.suggestedFilename()).isEqualTo(f.marker+".png");
            assertThat(java.nio.file.Files.readAllBytes(downloaded.path())).isEqualTo(bytes);
            attachScreenshot("TC-EXP-UI-003 — persisted journal attachment");journal.edit(id);journal.amount().fill("10");
            assertThat(journal.submit()).isEnabled();journal.description().fill(f.marker+" edited-ui");assertThat(journal.save("PUT").status()).isEqualTo(200);
            f.assertStock(0,5);assertThat(f.get(id,f.a.getId()).jsonPath().getString("description")).isEqualTo(f.marker+" edited-ui");
            journal.open();assertThat(journal.row(id)).isVisible();assertThat(journal.delete(id).status()).isIn(200,204);
            f.verifyDeleted(id,f.a.getId());f.assertBaseline();
        } finally {if(f.get(id,f.a.getId()).statusCode()==200) f.remove(id,f.a.getId());}
    }
    @Test @TestCaseId("TC-EXP-UI-004")
    public void descriptionFiltersAndExcel() throws Exception {
        var one=f.body(1);one.put("description",f.marker+" needle-ui");long id=f.create(one);
        var two=f.body(2);two.put("description",f.marker+" excluded-ui");long other=f.create(two);
        try {
            openLocation();journal.filter("needle-ui");assertThat(journal.row(id)).isVisible();assertThat(journal.row(other)).hasCount(0);
            var stats=page.getByTestId("expense-write-offs-statistics");assertThat(stats).containsText("Списань: 1");assertThat(stats).containsText("Позицій ресурсів: 1");assertThat(stats).containsText("Людино-годин: 1.5 год");
            page.getByTestId("expense-write-offs-filter-resource-name").fill(f.raw.getName());
            attachScreenshot("TC-EXP-UI-004 — combined filter and summary");
            Download file=page.waitForDownload(()->page.getByTestId("expense-write-offs-export").click());
            Path destination=Path.of(System.getProperty("test.output.directory","target"),"expense-filtered.xlsx");file.saveAs(destination);
            var rows=XlsxWorkbookReader.sheets(Files.readAllBytes(destination),Locale.ROOT).values().iterator().next();assertThat(rows).hasSize(2);assertThat(rows.get(1)).contains(f.marker+" needle-ui",f.raw.getName(),"1.5");
            page.getByTestId("expense-write-offs-filter-reset").click();assertThat(journal.row(id)).isVisible();assertThat(journal.row(other)).isVisible();
            page.getByRole(AriaRole.TAB,new Page.GetByRoleOptions().setName("Списання МШП").setExact(true)).click();
            page.waitForURL("**/inventory/low-value-write-offs");
            assertThat(page.getByTestId("low-value-write-off-filter-resource-name")).isVisible();
            attachScreenshot("TC-EXP-UI-004 — MShP description filter after completed navigation");
            assertThat(page.getByText("Пошук за причиною",new Page.GetByTextOptions().setExact(true))).isVisible();
        } finally {f.remove(id,f.a.getId());f.remove(other,f.a.getId());}f.assertBaseline();
    }
    @Test @TestCaseId("TC-EXP-UI-005")
    public void explicitBatchSelection() throws Exception {
        var before=f.batches();String uuid=before.entrySet().stream().filter(e->e.getValue()==4).findFirst().orElseThrow().getKey();
        assertThat(apiExecutor.execute(ApiEndpointDefinition.RESOURCE_BATCH_SELECTION_PUT,UserRole.ADMIN,new ResourceBatchSelectionRequest(true),f.a.getId(),f.raw.getId()).statusCode()).isIn(200,204);
        Long id=null;
        try {
            openLocation();journal.createForm();journal.description().fill(f.marker+" batch-ui");journal.material(f.raw.getName());journal.amount().fill("2");
            assertThat(journal.submit()).isDisabled();
            Locator batch = page.locator("button[data-testid^='expense-write-off-row-'][data-testid$='-batch']");
            batch.click();
            page.getByTestId(batch.getAttribute("data-testid") + "-" + uuid).click();
            attachScreenshot("TC-EXP-UI-005 — explicitly selected batch");assertThat(journal.submit()).isEnabled();
            var response=journal.save("POST");assertThat(response.status()).as(response.text()).isEqualTo(200);
            id=new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.body()).path("id").asLong();f.track(id,f.a.getId());
            var after=f.batches();for(var e:before.entrySet()) assertThat(after.get(e.getKey())).isEqualTo(e.getValue()-(e.getKey().equals(uuid)?2:0));
            assertThat(f.get(id,f.a.getId()).jsonPath().getString("resources[0].batchUuid")).isEqualTo(uuid);f.assertStock(8,5);
        } finally {
            if(id!=null)f.remove(id,f.a.getId());
            assertThat(apiExecutor.execute(ApiEndpointDefinition.RESOURCE_BATCH_SELECTION_PUT,UserRole.ADMIN,new ResourceBatchSelectionRequest(false),f.a.getId(),f.raw.getId()).statusCode()).isIn(200,204);
        }assertThat(f.batches()).isEqualTo(before);f.assertBaseline();
    }
}
