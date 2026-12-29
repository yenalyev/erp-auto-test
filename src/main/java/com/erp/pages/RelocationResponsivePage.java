package com.erp.pages;

import com.erp.fixtures.RelocationResponsiveFixture;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;
import java.nio.file.*;
import java.util.*;
import java.util.regex.Pattern;
import static org.assertj.core.api.Assertions.assertThat;

public class RelocationResponsivePage extends BasePage {
    // useRelocationTableLayout with the open sidebar (248px) and page padding (24px).
    public static final int TABLE_MIN_WIDTH=1024;
    public static final int ROUTE_MIN_WIDTH=1280;
    public static final int COMPACT_MIN_WIDTH=1536;
    public static final int FULL_MIN_WIDTH=1920;
    private final RelocationResponsiveFixture data;
    public RelocationResponsivePage(Page page,RelocationResponsiveFixture data) { super(page); this.data=data; }

    @Step("UI: журнал {tab} на ширині {width} з власними фільтрами")
    public RelocationResponsivePage open(String tab,int width) {
        return open(tab, width, false);
    }

    @Step("UI: журнал {tab} на ширині {width} з точними локаціями відправника й отримувача")
    public RelocationResponsivePage openWithExactLocations(String tab, int width) {
        return open(tab, width, true);
    }

    private RelocationResponsivePage open(String tab, int width, boolean exactLocations) {
        page.setViewportSize(width,1000);
        var filters=new RelocationFiltersPage(page).open(tab);
        if (exactLocations) {
            filters.replaceLocation("Від кого", data.sender.getName(), data.sender.getId());
            filters.replaceLocation("Кому", data.recipient.getName(), data.recipient.getId());
        } else {
            // Clicking a workspace-prefilled option on its own would deselect it.
            if(!filters.field("Від кого").innerText().contains(data.sender.getName()))
                filters.location("Від кого",data.sender.getName(),data.sender.getId());
            if(!filters.field("Кому").innerText().contains(data.recipient.getName()))
                filters.location("Кому",data.recipient.getName(),data.recipient.getId());
        }
        // The desktop sidebar must stay expanded at all specified table breakpoints.
        var sidebar=page.locator("[data-slot='sidebar'][data-state='collapsed']");
        if(width>=1024 && sidebar.count()>0) page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Toggle Sidebar")).click();
        var invoice=panel().getByText(invoice(tab),new Locator.GetByTextOptions().setExact(true));
        invoice.first().waitFor();
        return this;
    }

    public String invoice(String tab) { return (tab.equals("active")?data.rich:data.history).getInvoiceNumber(); }
    public Locator panel() { return page.getByRole(AriaRole.TABPANEL); }
    public Locator row(String invoice) {
        var owned=data.transfers.stream().filter(r->invoice.equals(r.getInvoiceNumber())).findFirst();
        if(owned.isPresent()) return panel().getByTestId("relocation-row-"+owned.get().getId());
        var rows=panel().locator("tbody tr").filter(new Locator.FilterOptions().setHasText(invoice));
        if(rows.count()>0) return rows.first();
        return panel().locator("article,[data-slot='card']").filter(new Locator.FilterOptions().setHasText(invoice)).first();
    }
    public Locator header(String label) {
        // Chromium's inferred accessibility role differs for the narrow custom
        // table. The observed native TH nodes and their visible labels are stable.
        var name=label.equals("№ накладної")?Pattern.compile("^№ накладної"):Pattern.compile("^"+label+"$");
        return panel().locator("thead th").filter(new Locator.FilterOptions().setHasText(name));
    }
    public Locator button(Locator scope,String name) { return scope.getByRole(AriaRole.BUTTON,new Locator.GetByRoleOptions().setName(name).setExact(true)); }
    public Locator expander(Locator row) {
        return row.locator("[data-testid$='-expand']");
    }
    public Locator more(Locator row) {
        return row.locator("button[aria-haspopup='menu']").or(row.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName(Pattern.compile("Більше|Дії|⋯|…")))).first();
    }

    /** Classifies the visible UI, without consulting the product's layout hook or its constants. */
    @Step("Виміряти фактичний режим {tab} на {width} px")
    public String observeMode(String tab,int width) {
        return observeMode(tab,width,1000);
    }

    @Step("Режим {tab} на viewport {width} × {height}")
    public String observeMode(String tab,int width,int height) {
        page.setViewportSize(width,height);
        page.evaluate("() => new Promise(resolve => requestAnimationFrame(() => requestAnimationFrame(() => resolve(true))))");
        if(page.getByTestId("relocation-cards-sort").isVisible()) return "cards";
        if(header("Маршрут").isVisible()) return header("Примітки").isVisible()?"route":"routeNoNotes";
        var note=row(invoice(tab)).locator("[data-testid$='-notes']");
        assertThat(note.isVisible()).as("Довга примітка для розпізнавання full/compact").isTrue();
        String clamp=(String)note.evaluate("e=>getComputedStyle(e).webkitLineClamp");
        assertThat(clamp).as("Фактичний clamp примітки").isIn("2","3");
        return clamp.equals("3")?"full":"compact";
    }

    @Step("Знайти першу ширину режиму {target} на вкладці {tab}")
    public int firstWidthForMode(String tab,String target) {
        var modes=List.of("cards","routeNoNotes","route","compact","full");
        int targetRank=modes.indexOf(target),low=375,high=2200;
        assertThat(modes.indexOf(observeMode(tab,low))).isLessThan(targetRank);
        assertThat(modes.indexOf(observeMode(tab,high))).isGreaterThanOrEqualTo(targetRank);
        while(low<high) {
            int middle=(low+high)/2;
            if(modes.indexOf(observeMode(tab,middle))>=targetRank) high=middle;
            else low=middle+1;
        }
        return low;
    }

    @Step("Докази: {label}")
    public void evidence(String label) {
        attachScreenshot(label);
        var folder=Path.of(System.getProperty("responsive.evidence.dir","target/relocation-responsive-evidence"));
        try {
            Files.createDirectories(folder);
            String safe=label.replaceAll("[^a-zA-Z0-9_-]","_");
            page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(folder.resolve(safe+".png")));
            String geometry=(String)page.evaluate("""
                () => JSON.stringify({url:location.href,width:innerWidth,height:innerHeight,
                  documentWidth:document.documentElement.scrollWidth,
                  sidebar:[...document.querySelectorAll('[data-slot="sidebar"],[data-sidebar="sidebar"]')].map(e=>({state:e.dataset.state,width:e.getBoundingClientRect().width})),
                  tables:[...document.querySelectorAll('[role="tabpanel"] table')].map(e=>({width:e.getBoundingClientRect().width,headers:[...e.querySelectorAll('th')].map(h=>h.innerText),
                    containers:[...function*(n){while(n){yield n;n=n.parentElement;}}(e)].filter(n=>n.clientWidth>0&&n.scrollWidth>n.clientWidth+1).map(n=>({tag:n.tagName,slot:n.dataset.slot,client:n.clientWidth,scroll:n.scrollWidth,overflow:getComputedStyle(n).overflowX}))}))},null,2)
                """);
            Files.writeString(folder.resolve(safe+".json"),geometry);
            Allure.addAttachment(label+" — geometry", "application/json",geometry,".json");
        } catch(java.io.IOException e) { throw new IllegalStateException(e); }
    }

    public void assertNoOverflow(SoftAssertions softly) {
        var overflows=page.evaluate("""
            () => [...new Set([document.documentElement,document.body,...document.querySelectorAll('[role="tabpanel"] table,[role="tabpanel"] [data-slot="table-container"]')])]
              .flatMap(e=>{const a=[];for(let n=e;n;n=n.parentElement){if(n.clientWidth>0&&n.scrollWidth>n.clientWidth+1)a.push({tag:n.tagName,slot:n.dataset.slot,client:n.clientWidth,scroll:n.scrollWidth});}return a;})
            """);
        softly.assertThat((List<?>)overflows).as("Горизонтальний overflow документа/журналу на %s px",page.viewportSize().width).isEmpty();
        if(page.viewportSize().width>=1024) {
            Number sidebarWidth=(Number)page.evaluate("() => Math.max(0,...[...document.querySelectorAll('[data-sidebar=sidebar]')].map(e=>e.getBoundingClientRect().width))");
            softly.assertThat(sidebarWidth.doubleValue()).as("Відкрите бічне меню").isGreaterThan(150);
        }
    }

    public void assertTableMode(String tab,int width,SoftAssertions softly) {
        assertNoOverflow(softly);
        var row=row(invoice(tab));
        softly.assertThat(row.isVisible()).as("Власна накладна %s",invoice(tab)).isTrue();
        if(width<1024) {
            softly.assertThat(panel().getByRole(AriaRole.TABLE).isVisible()).as("Картки замість таблиці").isFalse();
            var cards=row;
            softly.assertThat(cards.count()).as("Окрема картка накладної").isEqualTo(1);
            softly.assertThat(cards.evaluate("e=>e.tagName")).as("Картка, а не рядок таблиці").isEqualTo("DIV");
            var sort=page.getByTestId("relocation-cards-sort");
            softly.assertThat(sort.count()).as("Select сортування").isEqualTo(1);
            if(sort.count()==1) {
                var before=sort.innerText(); sort.click();
                var option=page.getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasNotText(before)).first();
                var response=page.waitForResponse(r->java.net.URI.create(r.url()).getPath().endsWith("/api/v1/relocations")
                        &&r.url().contains("sort=")&&r.status()==200,option::click);
                response.finished(); softly.assertThat(sort.innerText()).isNotEqualTo(before);
                try {
                    var tree=new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.body());
                    var expected=new ArrayList<Long>(); tree.path("content").forEach(n->expected.add(n.path("id").asLong()));
                    page.waitForCondition(()->((Number)panel().locator("[data-testid]").evaluateAll("es=>es.filter(e=>/^relocation-row-\\d+$/.test(e.dataset.testid)).length")).intValue()==expected.size());
                    var actual=panel().locator("[data-testid]").evaluateAll("es=>es.filter(e=>/^relocation-row-\\d+$/.test(e.dataset.testid)).map(e=>Number(e.dataset.testid.split('-').pop()))");
                    softly.assertThat(((List<?>)actual).stream().map(n->((Number)n).longValue()).toList()).as("Порядок карток збігається з відповіддю сортування").containsExactlyElementsOf(expected);
                } catch(java.io.IOException e) { throw new IllegalStateException(e); }
            }
            if(tab.equals("active")&&cards.count()==1) for(String action:List.of("Інцидент","Прийняти","Скасувати")) {
                var b=button(cards.first(),action); softly.assertThat(b.isVisible()).as(action).isTrue();
                if(b.isVisible()) {
                    var box=b.boundingBox();
                    boolean atBottom=(Boolean)b.evaluate("e=>{const card=e.closest('div[data-testid^=\"relocation-row-\"]'); const area=card?.lastElementChild; return !!area&&area.contains(e)&&area.getBoundingClientRect().top>=card.firstElementChild.getBoundingClientRect().bottom-1}");
                    softly.assertThat(atBottom).as("Дія %s внизу картки",action).isTrue();
                    Allure.addAttachment("Mobile action geometry — "+action,"width="+box.width+"; height="+box.height);
                }
            }
            return;
        }
        boolean route=width<COMPACT_MIN_WIDTH;
        String dateHeader = tab.equals("received") ? "Отримано" : "Надіслано";
        for(String h:route?List.of("Маршрут","Ресурси","№ накладної"):List.of(dateHeader,"Від","До","Ресурси","№ накладної","Примітки"))
            softly.assertThat(header(h).isVisible()).as("Стовпець %s на %s",h,width).isTrue();
        if(route) {
            softly.assertThat(header("Від").isVisible()).isFalse(); softly.assertThat(header("До").isVisible()).isFalse();
            softly.assertThat(header(dateHeader).isVisible()).as("Дата перенесена під номер").isFalse();
            if(header("№ накладної").count()>0) {
                int index=((Number)header("№ накладної").evaluate("e=>[...e.parentElement.children].indexOf(e)")).intValue();
                var invoiceCell=row.locator("td").nth(index);
                softly.assertThat(invoiceCell.innerText()).as("Дата разом із номером накладної").containsPattern("\\d{2}\\.\\d{2}\\.\\d{4}");
            }
            if(header("Маршрут").count()>0) {
                int index=((Number)header("Маршрут").evaluate("e=>[...e.parentElement.children].indexOf(e)")).intValue();
                var routeCell=row.locator("td").nth(index);
                softly.assertThat(routeCell.innerText()).contains(data.sender.getName(),data.recipient.getName(),"→");
            }
        }
        // The full-table AC specifies all columns, but no resource count limit.
        int limit=width>=FULL_MIN_WIDTH?-1:width>=COMPACT_MIN_WIDTH?3:2;
        if(header("Ресурси").count()>0) {
            int index=((Number)header("Ресурси").evaluate("e=>[...e.parentElement.children].indexOf(e)")).intValue();
            var cell=row.locator("td").nth(index);
            for(int i=0;i<(limit<0?1:5);i++) softly.assertThat(cell.getByText(data.products.get(i).getName()).isVisible())
                    .as("Ресурс %s; ліміт %s",i,limit).isEqualTo(limit<0||i<limit);
            if(limit>0) softly.assertThat(cell.innerText()).as("Лічильник решти").containsIgnoringCase("ще "+(5-limit));
        }
        if(width<ROUTE_MIN_WIDTH) softly.assertThat(header("Примітки").isVisible()).as("Прихована колонка примітки").isFalse();
        else {
            var note=row.locator("[data-testid$='-notes']");
            softly.assertThat(note.isVisible()).as("Примітка видима").isTrue();
            if(note.count()==1) {
                Number lines=(Number)note.evaluate("e=>{const s=getComputedStyle(e);return e.getBoundingClientRect().height/parseFloat(s.lineHeight)}");
                softly.assertThat(lines.doubleValue()).as("Максимум рядків примітки").isLessThanOrEqualTo(width>=FULL_MIN_WIDTH?3.1:2.1);
            }
            if(width>=FULL_MIN_WIDTH && note.count()==1) {
                softly.assertThat(note.getAttribute("role")).as("Кнопка розгортання примітки").isEqualTo("button");
                softly.assertThat(note.getAttribute("title")).as("Дія Показати повністю").isEqualTo("Показати повністю");
                note.click();
                // The contract permits the full text in the expanded row, a
                // dialog, or inline. It must be visibly available without a clamp.
                var complete=panel().getByText(data.note+(tab.equals("active")?"":"-history"),
                        new Locator.GetByTextOptions().setExact(true));
                boolean fullVisible=(Boolean)complete.evaluateAll("es=>es.some(e=>{const b=e.getBoundingClientRect();return b.width>0&&b.height>0&&e.clientHeight>=e.scrollHeight-1})");
                evidence("TC-REL-RESP-UI-001-full-note-"+width+"-"+tab);
                softly.assertThat(fullVisible).as("Повний необрізаний текст доступний після кліку").isTrue();
            }
        }
        if(tab.equals("active")) {
            softly.assertThat(button(row,"Прийняти").isVisible()).isTrue();
            for(String action:List.of("Інцидент","Скасувати")) softly.assertThat(button(row,action).isVisible())
                    .as("Розміщення %s",action).isEqualTo(width>=FULL_MIN_WIDTH);
            if(width<FULL_MIN_WIDTH) softly.assertThat(more(row).isVisible()).as("Меню ⋯").isTrue();
        }
    }
}
