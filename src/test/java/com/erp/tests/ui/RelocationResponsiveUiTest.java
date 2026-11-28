package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.*;
import com.erp.fixtures.RelocationResponsiveFixture;
import com.erp.pages.RelocationResponsivePage;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;
import java.util.*;
import java.util.regex.Pattern;
import static org.assertj.core.api.Assertions.assertThat;
import static com.erp.pages.RelocationResponsivePage.*;

@Epic("Переміщення")
@Feature("REQ-REL-RESP — адаптивна таблиця Видано/Отримано")
public class RelocationResponsiveUiTest extends BaseUITest {
    private RelocationResponsiveFixture data;
    @BeforeClass(alwaysRun=true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data=new RelocationResponsiveFixture(testContext,apiExecutor); data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN,data.recipient.getId());
    }
    @AfterClass(alwaysRun=true) public void cleanupResponsiveData() { if(data!=null) data.cleanup(); }
    @BeforeMethod(alwaysRun=true)
    @Override public void testSetup() {
        // Each case owns its preferences. Reloads inside a case keep the same
        // context, so persistence checks still exercise the real application.
        if(browserContext!=null) browserContext.close();
        browserContext=getPlaywrightSessionProvider().getBrowser().newContext(
                new Browser.NewContextOptions().setIgnoreHTTPSErrors(true).setAcceptDownloads(true));
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN,data.recipient.getId());
        super.testSetup();
    }
    @DataProvider public Object[][] full() { return widths(FULL_MIN_WIDTH,1919,2048); }
    @DataProvider public Object[][] compact() { return widths(COMPACT_MIN_WIDTH,1535,FULL_MIN_WIDTH-1); }
    @DataProvider public Object[][] route() { return widths(ROUTE_MIN_WIDTH,1279,COMPACT_MIN_WIDTH-1); }
    @DataProvider public Object[][] narrow() { return widths(TABLE_MIN_WIDTH,ROUTE_MIN_WIDTH-1); }
    @DataProvider public Object[][] cards() { return widths(375,768,1023); }
    @DataProvider public Object[][] actions() { return widths(1920,1536,768); }
    private Object[][] widths(int... values) { return Arrays.stream(values).mapToObj(v->new Object[]{v}).toArray(Object[][]::new); }

    @Test(groups={"relocation-responsive","relocation-responsive-boundaries"}) @TestCaseId("TC-REL-RESP-UI-011")
    @Description("Погоджений контракт 2026-10-28: переходи на 1024/1264/1520/1904 CSS px з відкритим sidebar; B-1/B/B+1 у двох напрямах на трьох вкладках і висотах 720/1000.")
    public void exactModeSwitchWidths() throws Exception {
        var modes=List.of("cards","routeNoNotes","route","compact","full");
        var findings=new LinkedHashMap<String,Map<String,Integer>>();
        var samples=new ArrayList<Map<String,Object>>();
        for(String tab:List.of("sent","received","active")) {
            var journal=new RelocationResponsivePage(page,data).openWithExactLocations(tab, 2048);
            var boundaries=new LinkedHashMap<String,Integer>();
            for(int rank=1;rank<modes.size();rank++) {
                String target=modes.get(rank);
                int boundary=journal.firstWidthForMode(tab,target);
                boundaries.put(target,boundary);
                for(int height:new int[]{1000,720}) for(int width:new int[]{boundary-1,boundary,boundary+1,boundary,boundary-1}) {
                    String actual=journal.observeMode(tab,width,height);
                    String expected=modes.get(width<boundary?rank-1:rank);
                    assertThat(actual).as("%s, межа %s, ширина %s",tab,target,width).isEqualTo(expected);
                    var softly=new SoftAssertions(); journal.assertNoOverflow(softly); softly.assertAll();
                    samples.add(Map.of("tab",tab,"target",target,"width",width,"height",height,"mode",actual));
                    journal.evidence("TC-REL-RESP-UI-011-"+tab+"-"+target+"-"+width+"-h"+height+"-sample"+samples.size());
                }
            }
            findings.put(tab,boundaries);
        }
        var result=Map.of("boundaries",findings,"samples",samples);
        var json=new com.fasterxml.jackson.databind.ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(result);
        var folder=java.nio.file.Path.of(System.getProperty("responsive.evidence.dir","target/relocation-responsive-evidence"));
        java.nio.file.Files.createDirectories(folder);
        java.nio.file.Files.writeString(folder.resolve("exact-mode-switch-widths.json"),json);
        Allure.addAttachment("Точні межі режимів","application/json",json,".json");
        assertThat(findings.get("received")).isEqualTo(findings.get("sent"));
        assertThat(findings.get("active")).isEqualTo(findings.get("sent"));
        assertThat(findings.get("sent")).as("Погоджені користувачем точні межі")
                .isEqualTo(Map.of("routeNoNotes",TABLE_MIN_WIDTH,"route",ROUTE_MIN_WIDTH,
                        "compact",COMPACT_MIN_WIDTH,"full",FULL_MIN_WIDTH));
    }

    @Test(groups={"relocation-responsive","relocation-responsive-notes"},dataProvider="full") @TestCaseId("TC-REL-RESP-UI-001")
    public void fullTable(int width) { modes("001",width); }
    @Test(groups="relocation-responsive",dataProvider="compact") @TestCaseId("TC-REL-RESP-UI-002")
    @Description("Погоджено 2026-10-28: compact на 1520–1903 px. Колишній BUG-REL-RESP-01 прийнятий зміною контракту; історичні FAIL збережені.")
    public void compactActions(int width) { modes("002",width); }
    @Test(groups="relocation-responsive",dataProvider="route") @TestCaseId("TC-REL-RESP-UI-003")
    @Description("Погоджено 2026-10-28: Маршрут на 1264–1519 px; дата під номером, два ресурси та два рядки примітки.")
    public void combinedRoute(int width) { modes("003",width); }
    @Test(groups="relocation-responsive",dataProvider="narrow") @TestCaseId("TC-REL-RESP-UI-004")
    @Description("Погоджено 2026-10-28: Маршрут без приміток на 1024–1263 px; примітка тільки в деталях.")
    public void routeWithoutNotes(int width) { modes("004",width); }
    @Test(groups={"relocation-responsive","relocation-responsive-cards"},dataProvider="cards") @TestCaseId("TC-REL-RESP-UI-005")
    @Description("Уточнення користувача 2026-10-28: перевірити видимість і розміщення кнопок внизу картки без числового порога висоти.")
    public void mobileCards(int width) { modes("005",width); }

    private void modes(String id,int width) {
        var softly=new SoftAssertions();
        for(String tab:List.of("sent","received","active")) Allure.step("Режим на "+width+" px, вкладка "+tab,()-> {
            var journal=new RelocationResponsivePage(page,data).openWithExactLocations(tab, width);
            journal.evidence("TC-REL-RESP-UI-"+id+"-"+width+"-"+tab);
            journal.assertTableMode(tab,width,softly);
        });
        softly.assertAll();
    }

    @Test(groups={"relocation-responsive","relocation-responsive-details"}) @TestCaseId("TC-REL-RESP-UI-006")
    public void expandedRowPreservesHiddenContentsAndNoteIndicator() {
        var journal=new RelocationResponsivePage(page,data).open("active",1024);
        var row=journal.row(data.rich.getInvoiceNumber());
        journal.evidence("TC-REL-RESP-UI-006-hidden-note");
        var softly=new SoftAssertions();
        softly.assertThat(row.getByText("Примітка",new Locator.GetByTextOptions().setExact(true)).isVisible()).as("Мітка біля номера").isTrue();
        var expand=journal.expander(row);
        softly.assertThat(expand.count()).as("Розгортання за прихованого вмісту").isEqualTo(1);
        if(expand.count()==1) {
            softly.assertThat(expand.locator("[data-testid$='-note-indicator']").isVisible()).as("Індикатор прихованої примітки").isTrue();
            expand.click();
            var details=row.locator("xpath=following-sibling::tr[1]");
            softly.assertThat(details.isVisible()).isTrue();
            softly.assertThat(details.innerText()).contains(data.note);
            for(var product:data.products) softly.assertThat(details.innerText()).contains(product.getName());
            journal.evidence("TC-REL-RESP-UI-006-expanded"); expand.click();
            softly.assertThat(details.isVisible()).isFalse();
        }
        softly.assertAll();
    }

    @Test(groups={"relocation-responsive","relocation-responsive-details"}) @TestCaseId("TC-REL-RESP-UI-007")
    @Description("Погоджено 2026-10-28: назва меню Колонки. Кожне приховане значення доступне в деталях, вибір зберігається після reload.")
    public void everyInformationColumnCanBeHiddenAndChoiceSurvivesReload() {
        var journal=new RelocationResponsivePage(page,data).open("active",1920);
        var softly=new SoftAssertions();
        var toggle=page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Колонки").setExact(true));
        softly.assertThat(toggle.isVisible()).as("Меню Колонки").isTrue();
        toggle.click(); journal.evidence("TC-REL-RESP-UI-007-column-options");
        int columnIndex=0;
        for(String name:List.of("Надіслано","Від","До","Ресурси","№ накладної","Примітки")) {
            var option=page.getByRole(AriaRole.MENUITEMCHECKBOX,new Page.GetByRoleOptions().setName(name).setExact(true));
            softly.assertThat(option.count()).as("Будь-який інформаційний стовпець: %s",name).isEqualTo(1);
            if(option.count()!=1) continue;
            option.click(); page.keyboard().press("Escape");
            journal.header(name).waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
            softly.assertThat(journal.header(name).isVisible()).as("Прихований %s",name).isFalse();
            var row=journal.row(data.rich.getInvoiceNumber());
            // When the invoice itself is hidden the stable note identifies the same record.
            if(row.count()==0) row=journal.panel().locator("tbody tr").filter(new Locator.FilterOptions().setHasText(data.note)).first();
            var expand=journal.expander(row);
            try { expand.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(3000)); }
            catch(com.microsoft.playwright.TimeoutError ignored) { /* The expected-content assertion below must fail. */ }
            journal.evidence("TC-REL-RESP-UI-007-hidden-"+columnIndex++);
            softly.assertThat(expand.count()).as("Приховане поле %s доступне у деталях",name).isEqualTo(1);
            if(expand.count()==1) {
                expand.click(); var details=row.locator("xpath=following-sibling::tr[1]");
                softly.assertThat(details.innerText()).contains(name);
                switch(name) {
                    case "Примітки" -> softly.assertThat(details.innerText()).contains(data.note);
                    case "Від" -> softly.assertThat(details.innerText()).contains(data.sender.getName());
                    case "До" -> softly.assertThat(details.innerText()).contains(data.recipient.getName());
                    case "№ накладної" -> softly.assertThat(details.innerText()).contains(data.rich.getInvoiceNumber());
                    case "Надіслано" -> softly.assertThat(details.innerText()).contains(data.rich.getDate().format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")));
                    case "Ресурси" -> data.products.forEach(product->softly.assertThat(details.innerText()).contains(product.getName()));
                    default -> throw new IllegalArgumentException(name);
                }
            }
            page.reload(); page.getByRole(AriaRole.TABPANEL).waitFor(); toggle.click();
            softly.assertThat(option.getAttribute("aria-checked")).as("Збережено %s після reload",name).isEqualTo("false");
            option.click();
        }
        page.keyboard().press("Escape"); journal.evidence("TC-REL-RESP-UI-007-restored"); softly.assertAll();
    }

    @Test(groups="relocation-responsive") @TestCaseId("TC-REL-RESP-UI-008")
    public void actionMenuDismissesAndStaysInsideViewport() {
        var journal=new RelocationResponsivePage(page,data).open("active",1536);
        page.setViewportSize(1536,520);
        var row=journal.row(data.rich.getInvoiceNumber()); row.scrollIntoViewIfNeeded();
        journal.evidence("TC-REL-RESP-UI-008-actions");
        var more=journal.more(row);
        assertThat(more.count()).as("Меню ⋯ для компактних дій").isEqualTo(1);
        for(String dismissal:List.of("Escape","outside","scroll")) {
            more.click(); var menu=page.getByRole(AriaRole.MENU); menu.waitFor();
            assertThat(menu.getByText("Інцидент").isVisible()).isTrue();
            assertThat(menu.getByText("Скасувати").isVisible()).isTrue();
            var box=menu.boundingBox();
            assertThat(box.x).isGreaterThanOrEqualTo(0); assertThat(box.y).isGreaterThanOrEqualTo(0);
            assertThat(box.x+box.width).isLessThanOrEqualTo(1536); assertThat(box.y+box.height).isLessThanOrEqualTo(520);
            journal.evidence("TC-REL-RESP-UI-008-menu-"+dismissal);
            switch(dismissal) {
                case "Escape" -> page.keyboard().press("Escape");
                case "outside" -> page.getByText("Дата відправки",new Page.GetByTextOptions().setExact(true)).click();
                default -> {
                    var scroll=page.locator("[data-sidebar='content']");
                    assertThat((Boolean)scroll.evaluate("e=>e.scrollHeight>e.clientHeight")).as("Реально прокручуваний контейнер").isTrue();
                    Number before=(Number)scroll.evaluate("e=>e.scrollTop");
                    var bounds=scroll.boundingBox(); page.mouse().move(bounds.x+bounds.width/2,bounds.y+bounds.height/2); page.mouse().wheel(0,500);
                    page.waitForCondition(()->((Number)scroll.evaluate("e=>e.scrollTop")).doubleValue()!=before.doubleValue());
                }
            }
            menu.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN).setTimeout(3000));
        }
    }

    @Test(groups="relocation-responsive",dataProvider="actions") @TestCaseId("TC-REL-RESP-UI-009")
    @Description("UI Інцидент без збереження; Прийняти посилає state=FINISHED, receivedDate і version зі snapshot; "
            +"Скасувати — state=CANCELLED. GET і точні залишки після кожної дії; контрольна передача незмінна.")
    public void actionsRetainBusinessBehaviour(int width) {
        var control=data.saved(data.simple.getId());
        var journal=new RelocationResponsivePage(page,data).open("active",width);
        invoke(journal,journal.row(data.rich.getInvoiceNumber()),"Інцидент");
        page.waitForURL(Pattern.compile(".*/relocation/create-incident/"+data.rich.getId()+".*"));
        page.getByRole(AriaRole.HEADING,new Page.GetByRoleOptions().setName("Надзвичайна подія під час переміщення").setExact(true)).waitFor();
        journal.evidence("TC-REL-RESP-UI-009-incident-"+width);
        assertThat(data.saved(data.rich.getId()).getState()).isEqualTo(RelocationState.CREATED);

        var accepted=data.send(false,data.marker+"-accept-"+width);
        journal.open("active",width);
        double source=data.stock(data.sender,0), dest=data.stock(data.recipient,0), other=data.stock(data.recipient,4);
        invoke(journal,journal.row(accepted.getInvoiceNumber()),"Прийняти");
        page.getByTestId("relocation-receive-confirm").click();
        page.waitForCondition(()->data.saved(accepted.getId()).getState()==RelocationState.FINISHED);
        assertThat(data.stock(data.sender,0)).isEqualTo(source); assertThat(data.stock(data.recipient,0)).isEqualTo(dest+1);
        assertThat(data.stock(data.recipient,4)).isEqualTo(other);
        journal.evidence("TC-REL-RESP-UI-009-accepted-"+width);

        var cancelled=data.send(false,data.marker+"-cancel-"+width);
        journal.open("active",width); source=data.stock(data.sender,0); dest=data.stock(data.recipient,0);
        invoke(journal,journal.row(cancelled.getInvoiceNumber()),"Скасувати");
        var dialog=page.getByRole(AriaRole.ALERTDIALOG); dialog.waitFor();
        var reason=dialog.locator("textarea"); if(reason.count()>0) reason.fill(data.marker+"-UI-cancel");
        dialog.getByRole(AriaRole.BUTTON,new Locator.GetByRoleOptions().setName("Підтвердити").setExact(true)).click();
        page.waitForCondition(()->data.saved(cancelled.getId()).getState()==RelocationState.CANCELLED);
        assertThat(data.stock(data.sender,0)).isEqualTo(source); assertThat(data.stock(data.recipient,0)).isEqualTo(dest);
        assertThat(data.stock(data.recipient,4)).isEqualTo(other);
        assertThat(data.saved(data.simple.getId())).usingRecursiveComparison().isEqualTo(control);
        journal.evidence("TC-REL-RESP-UI-009-cancelled-"+width);
    }

    private void invoke(RelocationResponsivePage journal,Locator row,String action) {
        row.waitFor(); var inline=journal.button(row,action);
        if(inline.isVisible()) inline.click();
        else {
            journal.more(row).click(); page.getByRole(AriaRole.MENU).getByText(action,new Locator.GetByTextOptions().setExact(true)).click();
        }
    }

    @Test(groups={"relocation-responsive","relocation-responsive-details"}) @TestCaseId("TC-REL-RESP-UI-010")
    public void expanderAppearsOnlyForHiddenContent() {
        var journal=new RelocationResponsivePage(page,data).open("active",1920);
        journal.evidence("TC-REL-RESP-UI-010-no-hidden-content");
        assertThat(journal.expander(journal.row(data.simple.getInvoiceNumber())).count()).as("Один ресурс без примітки: немає прихованого вмісту").isZero();
        journal.open("active",1536);
        assertThat(journal.expander(journal.row(data.rich.getInvoiceNumber())).count()).as("П'ять ресурсів: прихований вміст має розгортання").isEqualTo(1);
    }
}
