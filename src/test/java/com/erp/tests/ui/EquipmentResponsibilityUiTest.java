package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentResponsibilityFixture;
import com.erp.pages.*;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.nio.file.Files;
import java.util.*;
import static com.erp.fixtures.EquipmentServiceRequestFixture.ok;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("REQ-EQU-RESP — відповідальний та тимчасове використання")
public class EquipmentResponsibilityUiTest extends BaseUITest {
    private EquipmentResponsibilityFixture f;
    private EquipmentResponsibilityPage assets;
    @BeforeMethod(alwaysRun=true) public void arrange(){f=new EquipmentResponsibilityFixture(testContext,apiExecutor);f.prepare();assets=new EquipmentResponsibilityPage(page);}
    @AfterMethod(alwaysRun=true) public void cleanup(){if(f!=null)f.cleanup();}
    private void login(UserRole role,Long location){injectSessionCookies(apiExecutor.sessionCookies(role),sessionCookieDomain());injectWorkspaceView(role,location);}
    private EquipmentBulkEditDialog bulk(String... suffixes){
        var list=new EquipmentListPage(page);list.open();
        for(var suffix:suffixes)list.selectGroupByName(f.data.equipment.data.marker+"-"+suffix);
        return new EquipmentBulkEditDialog(page).open();
    }
    private Locator serviceBulk(long id){
        assets.openAssets();attachScreenshot("Service assets — before selected bulk edit");
        page.getByTestId("service-assets-row-" + id + "-check").click();
        page.getByTestId("service-assets-group").click();
        var edit = page.getByTestId("service-assets-group-responsible");
        assertThat(edit).hasText("Відповідальна особа (1)");
        edit.click();
        var dialog = page.getByTestId("service-assets-responsible-dialog");
        assertThat(dialog).isVisible();
        return dialog;
    }

    @Test @TestCaseId("TC-EQU-RESP-UI-001")
    @Description("Служба: вибір у вітрині→Групові дії. Відповідальна особа, Призначити/Зняти/Скасувати; Temporary use приховано. Запит нової особи виключено рішенням користувача 17.12.2026. Початковий readback незмінний; змішане UI попередження X/Y цим методом не покрите.")
    public void serviceBulkHasResponsibleAndMixedWarning(){
        long own=f.create("own",true),free=f.create("free",false);var before=f.data.equipment.snapshots(List.of(own,free));
        var role=f.serviceActor(getPlaywrightSessionProvider());f.data.grantLastActor(f.data.equipment.data.targetId,"equipment.read","location.read","equipment.update","relocation.create");
        login(role,f.data.serviceA.getId());
        // The service view contains only marked assets. Its editor must still expose the requested field.
        // Mixed eligibility is exercised directly through the API; its UI warning remains a separate coverage gap.
        var dialog=serviceBulk(own);attachScreenshot("TC-EQU-RESP-UI-001 — service bulk form");
        assertThat(assets.field(dialog,"Відповідальна особа")).isVisible();
        assertThat(assets.field(dialog,"У тимчасовому використанні")).hasCount(0);
        assertThat(dialog.getByTestId("service-assets-responsible-submit")).isDisabled();
        assertThat(dialog.getByTestId("service-assets-responsible-clear")).isEnabled();
        dialog.getByTestId("service-assets-responsible-cancel").click();
        assertThat(dialog).isHidden();
        f.data.equipment.assertUnchanged(before);
    }

    @Test @TestCaseId("TC-EQU-RESP-UI-002")
    @Description("Уточнення користувача 17.12.2026: Відповідальний не показується у bulk керівника. Власна позначена одиниця має збереженого відповідального; форма не містить цього поля/контролу, cancel зберігає весь snapshot та контроль. Видача у тимчасове використання — окремий UI-009.")
    public void ownerBulkOmitsResponsibleAndPreservesIt(){
        long id=f.create("owner",true),control=f.create("control",false);ok(f.responsible(List.of(id),f.remotePerson,UserRole.ADMIN));
        var before=f.data.equipment.snapshots(List.of(id,control));var role=f.ownerActor(getPlaywrightSessionProvider());login(role,f.data.equipment.data.targetId);
        var dialog=bulk("owner");attachScreenshot("TC-EQU-RESP-UI-002 — owner bulk fields");
        assertThat(assets.field(dialog.root(),"Відповідальний")).hasCount(0);
        assertThat(dialog.root().getByLabel("Відповідальний",new Locator.GetByLabelOptions().setExact(true))).hasCount(0);
        dialog.cancel();f.assertPerson(id,"responsiblePerson",f.remotePerson);f.data.equipment.assertUnchanged(before);
    }

    @Test @TestCaseId("TC-EQU-RESP-UI-009")
    @Description("Керівник власної динамічної локації через bulk видає непозначене майно у тимчасове використання, потім Прибрати. Не змінювати/Прибрати/особа, GET після збереження та незалежний контроль. Відповідальний у формі не очікується за уточненням користувача.")
    public void ownerBulkAssignsAndClearsTemporaryUse(){
        long id=f.create("temporary",false),control=f.create("control",false);var unchanged=f.data.equipment.snapshots(List.of(control));
        var role=f.ownerActor(getPlaywrightSessionProvider());login(role,f.data.equipment.data.targetId);
        var dialog=bulk("temporary");attachScreenshot("TC-EQU-RESP-UI-009 — temporary use bulk field");
        assertThat(assets.field(dialog.root(),"У тимчасовому використанні")).isVisible();
        var temporary=dialog.root().getByLabel("У тимчасовому використанні",new Locator.GetByLabelOptions().setExact(true));
        assertThat(temporary).isEnabled();temporary.click();
        assertThat(page.getByRole(AriaRole.OPTION,new Page.GetByRoleOptions().setName("Не змінювати").setExact(true))).isVisible();
        assertThat(page.getByRole(AriaRole.OPTION,new Page.GetByRoleOptions().setName("Прибрати").setExact(true))).isVisible();
        page.getByRole(AriaRole.OPTION,new Page.GetByRoleOptions().setName(f.localName).setExact(false)).click();dialog.submit().click();assertThat(dialog.root()).isHidden();
        f.assertPerson(id,"currentAssignee",f.localPerson);f.assertPerson(id,"responsiblePerson",null);f.data.equipment.assertUnchanged(unchanged);
        dialog=bulk("temporary");dialog.root().getByLabel("У тимчасовому використанні",new Locator.GetByLabelOptions().setExact(true)).click();
        page.getByRole(AriaRole.OPTION,new Page.GetByRoleOptions().setName("Прибрати").setExact(true)).click();dialog.submit().click();assertThat(dialog.root()).isHidden();
        f.assertPerson(id,"currentAssignee",null);f.assertPerson(id,"responsiblePerson",null);f.data.equipment.assertUnchanged(unchanged);
    }

    @Test @TestCaseId("TC-EQU-RESP-UI-003")
    @Description("Обидві особи у спільній колонці та реальні UI фільтри за кожною особою або її відсутністю незалежно по кожному полю. Кожен фільтр включає цільову одиницю і виключає контрольну.")
    public void columnsAndIndependentUiFilters(){
        long assigned=f.create("assigned",true);f.create("empty",true);ok(f.responsible(List.of(assigned),f.remotePerson,UserRole.ADMIN));ok(f.assign(assigned,UserRole.ADMIN));
        login(UserRole.ADMIN,f.data.serviceA.getId());assets.openAssets();attachScreenshot("TC-EQU-RESP-UI-003 — assignment columns");
        // Below 1440 px the responsible person moves into the name cell.
        page.setViewportSize(1536, 960);
        assertThat(assets.assetHeader("Відповідальна особа")).isVisible();
        var people = page.getByTestId("service-assets-row-" + assigned).locator("td")
                .filter(new Locator.FilterOptions().setHasText(f.remoteName));
        assertThat(people).containsText("Використовує: " + f.localName);
        page.setViewportSize(1280, 900);
        assertThat(people).containsText(f.data.equipment.data.marker + "-assigned");
        assertThat(people).containsText("Використовує: " + f.localName);
        for(String kind:List.of("responsible","assignee")){
            assets.chooseFilter(kind,kind.equals("responsible")?f.remoteName:f.localName);
            assertThat(page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(f.data.equipment.data.marker+"-assigned"))).isVisible();
            assertThat(page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(f.data.equipment.data.marker+"-empty"))).hasCount(0);
            assets.chooseFilter(kind,kind.equals("responsible")?"Без відповідальної особи":"Ніхто не користується");
            assertThat(page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(f.data.equipment.data.marker+"-empty"))).isVisible();
            assertThat(page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(f.data.equipment.data.marker+"-assigned"))).hasCount(0);
            page.getByTestId("service-assets-filter-reset").click();
        }
        attachScreenshot("TC-EQU-RESP-UI-003 — filters readback");
    }

    @Test @TestCaseId("TC-EQU-RESP-UI-004")
    @Description("Реальна кнопка Експорт в Excel. POI перевіряє заголовки й людей у відповідних комірках конкретного інвентарного номера; файл прикладений до Allure.")
    public void downloadedExcelContainsBothPeopleInTheirColumns()throws Exception{
        long id=f.create("excel",true);ok(f.responsible(List.of(id),f.remotePerson,UserRole.ADMIN));ok(f.assign(id,UserRole.ADMIN));
        login(UserRole.ADMIN,f.data.serviceA.getId());assets.openAssets();attachScreenshot("TC-EQU-RESP-UI-004 — export button");var download=assets.download();
        assertThat(download.failure()).isNull();byte[] bytes=Files.readAllBytes(download.path());Allure.addAttachment("Downloaded service assets","application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",new java.io.ByteArrayInputStream(bytes),".xlsx");
        try(var workbook=new XSSFWorkbook(new java.io.ByteArrayInputStream(bytes))){
            var sheet=workbook.getSheetAt(0);var formatter=new org.apache.poi.ss.usermodel.DataFormatter();Map<String,Integer> columns=new LinkedHashMap<>();
            for(var cell:sheet.getRow(sheet.getFirstRowNum()))columns.put(formatter.formatCellValue(cell),cell.getColumnIndex());
            Allure.addAttachment("Workbook headers",columns.toString());assertThat(columns).containsKeys("Відповідальна особа служби","Відповідальний");
            var inventory=String.valueOf(f.read(id).get("inventoryNumber"));org.apache.poi.ss.usermodel.Row found=null;
            for(var row:sheet)for(var cell:row)if(inventory.equals(formatter.formatCellValue(cell)))found=row;
            assertThat(found).as("Exported own inventory number %s",inventory).isNotNull();
            assertThat(formatter.formatCellValue(found.getCell(columns.get("Відповідальна особа служби")))).isEqualTo(f.remoteName);
            assertThat(formatter.formatCellValue(found.getCell(columns.get("Відповідальний")))).isEqualTo(f.localName);
        }
    }

}
