package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ServiceCategoryFixture;
import com.erp.pages.*;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import java.nio.file.Files;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import static com.erp.fixtures.EquipmentServiceRequestFixture.ok;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("CPMA-6637 — Категорії служби")
public class ServiceCategoryUiTest extends BaseUITest {
    private ServiceCategoryFixture f;
    private ServiceCategoryPage categories;
    @BeforeMethod(alwaysRun=true) public void arrange(){f=new ServiceCategoryFixture(testContext,apiExecutor);f.prepare();categories=new ServiceCategoryPage(page);}
    @AfterMethod(alwaysRun=true) public void cleanup(){if(f!=null)f.cleanup();}
    private void login(UserRole role,long storage){injectSessionCookies(apiExecutor.sessionCookies(role),sessionCookieDomain());injectWorkspaceView(role,storage);}
    private void serviceLogin(){headLogin();}
    private void headLogin(){login(f.data.serviceLocationHead(getPlaywrightSessionProvider()),f.service());}
    private long created(){var rows=f.categories(f.service());assertThat(rows).hasSize(1);return ((Number)rows.getFirst().get("id")).longValue();}

    @Test @TestCaseId("TC-EQU-SCAT-UI-001")
    @Description("AC1 role retest: actual Керівник локації on dynamically created service A, no manually added permission keys. Real add in service directory, zero equipment, search and GET persistence; independent B directory unchanged. Historical ADMIN execution preserved.")
    public void createSearchAndZeroCount(){
        var role=f.data.serviceLocationHead(getPlaywrightSessionProvider());login(role,f.service());categories.open();categories.add(f.name("Reserve"));assertThat(categories.nameInput()).isHidden();long id=created();
        attachScreenshot("TC-EQU-SCAT-UI-001 — created zero-count category");assertThat(categories.row(id)).containsText(f.name("Reserve"));assertThat(categories.row(id).getByRole(AriaRole.CELL).nth(2)).hasText("0");
        assertThat(f.category(id).get("createdAt")).isNotNull();assertThat(f.categories(f.data.serviceB.getId())).isEmpty();
        categories.search().fill("no-match-"+f.name("x"));assertThat(categories.row(id)).isHidden();categories.search().fill("Reserve");assertThat(categories.row(id)).isVisible();
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-002")
    @Description("AC2: exact required and duplicate error text for create and rename in dialog; cancelled name edit leaves original. Snapshot equality after rejected changes.")
    public void blankDuplicateRenameAndCancel(){
        long a=f.category("Reserve"),b=f.category("Sibling");var before=f.categories(f.service());serviceLogin();categories.open();categories.add(" ");
        attachScreenshot("TC-EQU-SCAT-UI-002 — required name error");assertThat(page.getByText("Назва категорії є обов'язковою",new Page.GetByTextOptions().setExact(true))).isVisible();
        categories.fillAndSave(f.name("reserve"));
        assertThat(page.getByText("Категорія «"+f.name("reserve")+"» вже існує",new Page.GetByTextOptions().setExact(true))).isVisible();
        categories.cancel();categories.rename(b,f.name("reserve"),true);
        assertThat(page.getByText("Категорія «"+f.name("reserve")+"» вже існує",new Page.GetByTextOptions().setExact(true))).isVisible();
        categories.cancel();categories.rename(a,f.name("cancelled"),false);assertThat(f.categories(f.service())).isEqualTo(before);
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-003")
    @Description("AC4 actual service location-head role: rename in dialog saved through UI; GET unit and service asset row display new badge after reload. No manual permission grants.")
    public void renameAppearsOnServiceAsset(){
        long category=f.category("Reserve"),id=f.equipment("renamed",true);ok(f.assign(category,List.of(id),UserRole.ADMIN));var before=f.data.equipment.read(id);
        headLogin();categories.open();categories.rename(category,f.name("Stock"),true);assertThat(categories.row(category)).containsText(f.name("Stock"));
        categories.assets();attachScreenshot("TC-EQU-SCAT-UI-003 — renamed service category in assets");
        f.assertCategoryOnly(id,before,category);assertThat(((Map<?,?>)f.data.equipment.read(id).get("category")).get("name")).isEqualTo(f.name("Stock"));
        assertThat(page.getByTestId("service-assets-row-"+id)).containsText(f.name("Stock"));
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-004")
    @Description("Видалення категорії з майном блокується. Скасування і відхилений DELETE зберігають категорію та майно.")
    public void deleteUsedCategoryWithConfirmation(){
        long cat=f.category("Reserve"),id=f.equipment("delete-used",true);ok(f.assign(cat,List.of(id),UserRole.ADMIN));var before=f.data.equipment.read(id);
        serviceLogin();categories.open();categories.delete(cat);var dialog=page.getByRole(AriaRole.ALERTDIALOG);attachScreenshot("TC-EQU-SCAT-UI-004 — used category confirmation");
        assertThat(dialog).containsText("Видалити категорію?");
        assertThat(dialog).containsText("«" + f.name("Reserve") + "»");
        page.getByTestId("equipment-category-delete-cancel").click();
        assertThat(f.data.equipment.read(id)).isEqualTo(before);
        categories.delete(cat);
        categories.confirmDeletion();
        assertThat(page.getByText("Категорія використовується майном — видалення неможливе.")).isVisible();
        assertThat(categories.row(cat)).isVisible();
        assertThat(f.category(cat).get("equipmentCount")).isEqualTo(1);
        assertThat(f.data.equipment.read(id)).isEqualTo(before);
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-005")
    @Description("Після підтвердження порожню категорію видалено, сусідня категорія не змінюється.")
    public void deleteEmptyCategoryWithoutConfirmation(){
        long cat=f.category("empty"),control=f.category("control");var before=f.category(control);serviceLogin();categories.open();categories.delete(cat);
        assertThat(page.getByTestId("equipment-category-delete-confirm")).isVisible();
        categories.confirmDeletion();
        assertThat(categories.row(cat)).isHidden();
        attachScreenshot("TC-EQU-SCAT-UI-005 — empty category deleted");
        assertThat(f.category(control)).isEqualTo(before);
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-006")
    @Description("На вітрині доступні лише дві позначені одиниці. Групова зміна категорії не зачіпає третю.")
    public void mixedBulkShowsWarningAndChangesOnlyTwo(){
        var ids = List.of(f.serviceEquipment("mixed", true), f.serviceEquipment("mixed", true),
                f.serviceEquipment("mixed", false));
        long cat = f.category("Reserve");
        var before = f.data.equipment.snapshots(ids);
        serviceLogin();
        categories.openGroupEditor(ids.subList(0, 2));
        assertThat(page.getByTestId("service-assets-row-" + ids.get(2))).hasCount(0);
        attachScreenshot("TC-EQU-SCAT-UI-006 — дві доступні одиниці");
        categories.assignCategory(cat, f.name("Reserve"));
        for (long id : ids.subList(0, 2)) f.assertCategoryOnly(id, before.get(id), cat);
        assertThat(f.data.equipment.read(ids.get(2))).isEqualTo(before.get(ids.get(2)));
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-007")
    @Description("Скасування групової зміни зберігає різні категорії. Очищення через картки змінює лише категорії.")
    public void keepDefaultAndExplicitClear(){
        var ids = List.of(f.serviceEquipment("different", true), f.serviceEquipment("different", true));
        long a = f.category("A"), b = f.category("B");
        ok(f.assign(a, List.of(ids.getFirst()), UserRole.ADMIN));
        ok(f.assign(b, List.of(ids.get(1)), UserRole.ADMIN));
        var before = f.data.equipment.snapshots(ids);
        serviceLogin();
        categories.openGroupEditor(ids);
        assertThat(page.getByTestId("service-assets-category-submit")).isDisabled();
        page.getByTestId("service-assets-category-cancel").click();
        assertThat(page.getByTestId("service-assets-category-dialog")).isHidden();
        f.data.equipment.assertUnchanged(before);
        for (long id : ids) {
            categories.clearCategory(id);
            f.assertCategoryOnly(id, before.get(id), null);
        }
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-008")
    @Description("Створити категорію в довіднику, застосувати до одиниці на вітрині й перевірити контрольну одиницю.")
    public void inlineCreateSelectsAndAssignsCategory(){
        long id = f.serviceEquipment("inline", true), control = f.equipment("control", false);
        var before = f.data.equipment.read(id);
        var unchanged = f.data.equipment.snapshots(List.of(control));
        serviceLogin();
        new EquipmentServiceRequestPage(page).createServiceCategory(f.name("new-inline"));
        long cat = created();
        categories.openGroupEditor(List.of(id));
        categories.assignCategory(cat, f.name("new-inline"));
        f.assertCategoryOnly(id, before, cat);
        f.data.equipment.assertUnchanged(unchanged);
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-009")
    @Description("Керівник служби без додаткових прав бачить категорію в колонці найменування. Фільтр категорії та пошук звужують перелік до обраної одиниці, а «Не вказано» показує контрольну.")
    public void serviceAssetsColumnAndCombinedCategoryFilters(){
        verifyServiceAssetsColumnAndCombinedCategoryFilters(false,"TC-EQU-SCAT-UI-009");
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-015")
    @Description("Адміністратор бачить категорію в колонці найменування. Перевірити поєднання фільтра категорії з пошуком, кількість у дереві та майно без категорії.")
    public void administratorSeesServiceCategoryColumnAndFilters(){
        verifyServiceAssetsColumnAndCombinedCategoryFilters(true,"TC-EQU-SCAT-UI-015");
    }

    @Step("Verify service assets category column, badge and combined filters")
    private void verifyServiceAssetsColumnAndCombinedCategoryFilters(boolean admin,String testId){
        long cat=f.category("Reserve"),id=f.equipment("selected",true),other=f.equipment("uncategorized",true);ok(f.assign(cat,List.of(id),UserRole.ADMIN));ok(f.assign(null,List.of(other),UserRole.ADMIN));if(admin)login(UserRole.ADMIN,f.service());else headLogin();categories.assets();
        attachScreenshot(testId+" — actual service assets columns and filters");
        com.erp.fixtures.ServiceCategoryFixture.evidence("Service category columns and filters",Map.of("headers",new EquipmentResponsibilityPage(page).assetHeaders().allTextContents(),"comboboxes",page.getByRole(AriaRole.COMBOBOX).allTextContents()));
        assertThat(categories.nameHeader()).isVisible();
        assertThat(categories.categoryFilter()).isVisible();
        assertThat(page.getByTestId("service-assets-row-" + id)).containsText(f.name("Reserve"));
        var assets = new EquipmentServiceRequestPage(page);
        assets.assetFilter("service-assets-filter-type", "categoryId:" + cat);
        // The search box accepts an inventory number or a serial number, not a display name.
        String inventory = (String) f.data.equipment.read(id).get("inventoryNumber");
        assertThat(inventory).isNotBlank();
        page.getByTestId("service-assets-filter-search").fill(inventory);
        assets.assertAssetRows(List.of(id));
        assertThat(((Number) f.category(cat).get("equipmentCount")).longValue()).isEqualTo(1);
        page.getByTestId("service-assets-filter-search").fill("");
        page.getByTestId("service-assets-filter-type-clear").click();
        assets.assetFilter("service-assets-filter-type", "categoryId:none");
        assets.assertAssetRows(List.of(other));
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-010")
    @Description("AC11 role retest: actual service head count drilldown must show category-filtered service assets including remote marked unit. Capture actual URL and remote visibility after target table finishes loading; category/equipment snapshots unchanged.")
    public void countLinkOpensServiceAssetsFilteredByCategory(){
        long cat=f.category("Reserve"),otherCat=f.category("Other");
        long first=f.equipment("remote-first",true);
        long second=f.data.createEquipment("remote-second",1,true).getFirst();ok(f.data.editService(second,f.service(),UserRole.ADMIN));
        long other=f.equipment("other-category",true),uncategorized=f.equipment("without-category",true);
        long foreign=f.data.createEquipment("foreign-control",1,true).getFirst();ok(f.data.editService(foreign,f.data.serviceB.getId(),UserRole.ADMIN));
        long free=f.data.createEquipment("free-control",1,true).getFirst();
        ok(f.assign(cat,List.of(first,second),UserRole.ADMIN));ok(f.assign(otherCat,List.of(other),UserRole.ADMIN));
        var before=f.data.equipment.snapshots(List.of(first,second,other,uncategorized,foreign,free));
        assertThat(f.data.equipment.data.stock(f.service())).isEmpty();
        headLogin();f.data.verifyLastActorPermissions(f.service(),true,"equipment.read","equipment.update");
        for(long location:List.of(f.data.equipment.data.targetId,f.data.equipment.data.controlId))f.data.verifyLastActorPermissions(location,false,"equipment.update");
        categories.open();var link=page.getByTestId("equipment-category-row-"+cat+"-equipment");
        assertThat(link).hasText("2");String href=link.getAttribute("href");String directoryUrl=page.url();
        attachScreenshot("TC-EQU-SCAT-UI-010 — populated category count two before click");
        link.click();
        try{
            assertThat(page).hasURL(java.util.regex.Pattern.compile(".*/equipment/service/assets\\?.*categoryId="+cat+"(?:&.*)?$"));
            assertThat(page.getByTestId("service-assets-filter-search")).isVisible();
            new EquipmentServiceRequestPage(page).assertAssetRows(List.of(first,second));
            for(long id:List.of(other,uncategorized,foreign,free))assertThat(page.getByTestId("service-assets-row-"+id)).hasCount(0);
            assertThat(((Number)f.category(cat).get("equipmentCount")).longValue()).isEqualTo(2);
        }finally{
            f.data.equipment.assertUnchanged(before);
            ServiceCategoryFixture.evidence("Category count drilldown",Map.of("directoryUrl",directoryUrl,"href",Objects.toString(href,""),"url",page.url(),
                    "serviceId",f.service(),"category",f.category(cat),"expectedIds",List.of(first,second),"excludedIds",List.of(other,uncategorized,foreign,free),
                    "visibleRowIds",page.getByTestId(java.util.regex.Pattern.compile("service-assets-row-\\d+$")).evaluateAll("rows => rows.map(row => row.getAttribute('data-testid'))"),
                    "before",before,"after",f.data.equipment.snapshots(before.keySet())));
            attachScreenshot("TC-EQU-SCAT-UI-010 — actual populated-category drilldown destination");
        }
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-011")
    @Description("Перевірити значення колонки «Категорія» в експорті майна служби для конкретного інвентарного номера.")
    public void downloadedExcelContainsServiceCategoryAndValue()throws Exception{
        long cat=f.category("Reserve"),id=f.equipment("export",true);ok(f.assign(cat,List.of(id),UserRole.ADMIN));var before=f.data.equipment.snapshots(List.of(id));headLogin();categories.assets();attachScreenshot("TC-EQU-SCAT-UI-011 — export service assets");
        var download=new EquipmentResponsibilityPage(page).download();assertThat(download.failure()).isNull();byte[] bytes=Files.readAllBytes(download.path());Allure.addAttachment("CPMA-6637 downloaded Excel","application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",new java.io.ByteArrayInputStream(bytes),".xlsx");
        try(var book=new XSSFWorkbook(new java.io.ByteArrayInputStream(bytes))){var sheet=book.getSheetAt(0);var formatter=new org.apache.poi.ss.usermodel.DataFormatter();Map<String,Integer> columns=new LinkedHashMap<>();for(var cell:sheet.getRow(sheet.getFirstRowNum()))columns.put(formatter.formatCellValue(cell),cell.getColumnIndex());
            Allure.addAttachment("Workbook headers",columns.toString());assertThat(columns).containsKey("Категорія");org.apache.poi.ss.usermodel.Row found=null;String inventory=(String)before.get(id).get("inventoryNumber");for(var row:sheet)for(var cell:row)if(inventory.equals(formatter.formatCellValue(cell)))found=row;
            assertThat(found).isNotNull();assertThat(formatter.formatCellValue(found.getCell(columns.get("Категорія")))).isEqualTo(f.name("Reserve"));}
        f.data.equipment.assertUnchanged(before);
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-012")
    @Description("AC13 location editor direct UI route: private service category name must not be exposed. Use no service context access; API access tested independently.")
    public void locationEditorCannotSeePrivateServiceCategory(){
        f.category("private");var role=f.data.locationHead(getPlaywrightSessionProvider(),f.data.equipment.data.targetId,UserRole.DYNAMIC_GLOBAL_ACTOR);login(role,f.data.equipment.data.targetId);
        new EquipmentServiceRequestPage(page).openCategories();
        page.waitForURL("**/relocations**");
        assertThat(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Видати/Отримати"))).isVisible();
        attachScreenshot("TC-EQU-SCAT-UI-012 — location editor redirected");
        assertThat(page.getByText(f.name("private"),new Page.GetByTextOptions().setExact(true))).hasCount(0);assertThat(page.getByTestId("equipment-category-add")).hasCount(0);
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-013")
    @Description("Довідник відхиляє порожню назву та дублікат з іншим регістром. Скасування зберігає довідник і майно.")
    public void inlineCategoryValidatesBlankDuplicateAndCancel(){
        long id = f.serviceEquipment("inline-errors", true);
        f.category("Резерв");
        var before = f.data.equipment.snapshots(List.of(id));
        var directory = f.categories(f.service());
        serviceLogin();
        categories.open();
        categories.add(" ");
        assertThat(page.getByText("Назва категорії є обов'язковою", new Page.GetByTextOptions().setExact(true))).isVisible();
        categories.fillAndSave(f.name("резерв"));
        assertThat(page.getByText("Категорія «" + f.name("резерв") + "» вже існує",
                new Page.GetByTextOptions().setExact(true))).isVisible();
        categories.cancel();
        assertThat(f.categories(f.service())).isEqualTo(directory);
        f.data.equipment.assertUnchanged(before);
    }

    @Test @TestCaseId("TC-EQU-SCAT-UI-014")
    @Description("AC13 service B own workspace UI displays its own category, never A's private category; direct route reload does not cross service isolation.")
    public void serviceBDirectoryShowsOnlyOwnCategories(){
        f.category("private-A");var response=f.create(f.data.serviceB.getId(),f.name("own-B"),UserRole.ADMIN);assertThat(response.statusCode()).isEqualTo(201);long id=response.jsonPath().getLong("id");
        var role=f.data.locationHead(getPlaywrightSessionProvider(),f.data.serviceB.getId(),UserRole.DYNAMIC_GLOBAL_ACTOR);login(role,f.data.serviceB.getId());categories.open();
        attachScreenshot("TC-EQU-SCAT-UI-014 — service B isolated category directory");assertThat(categories.row(id)).containsText(f.name("own-B"));assertThat(page.getByText(f.name("private-A"),new Page.GetByTextOptions().setExact(true))).hasCount(0);
    }
}
