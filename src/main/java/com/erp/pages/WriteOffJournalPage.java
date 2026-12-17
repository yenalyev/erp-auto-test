package com.erp.pages;

import com.erp.pages.components.AppliedDateRangePickerComponent;
import com.erp.pages.components.DateRangePickerComponent;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Common journal contract; real browser actions for both write-off types. */
public class WriteOffJournalPage extends BasePage {
    private final boolean expense;
    public WriteOffJournalPage(Page page, boolean expense) { super(page); this.expense=expense; }
    public String prefix() { return expense ? "expense-write-offs" : "low-value-write-off"; }
    public String rowPrefix() { return expense ? "expense-write-off" : prefix(); }
    public Locator control(String suffix) { return page.getByTestId(prefix()+"-"+suffix); }
    public Locator text() { return control("filter-"+(expense?"description":"reason")); }
    public List<Locator> fields() { return List.of(text(),control("filter-resource-name"),control("filter-categories"),control("filter-dates")); }
    @Step("Open write-off journal") public WriteOffJournalPage open() {
        page.navigate(ConfigProvider.getBaseUrl()+(expense?"/expense-write-offs":LowValueWriteOffPage.HISTORY));
        assertThat(control("export")).isVisible(); assertThat(text()).isVisible(); return this;
    }
    @Step("Search description or reason: {value}") public void search(String value) { text().fill(value); }
    @Step("Select resource: {value}") public void resource(String value) { control("filter-resource-name").fill(value); }
    @Step("Toggle category {id}") public void category(long id,String name) {
        control("filter-categories").click();
        // Matching text expands the path to nested categories as the real user does.
        control("filter-categories-input").fill(name);
        control("filter-categories-item-"+id).click(); page.keyboard().press("Escape");
    }
    @Step("Select period {from} — {to}") public void dates(LocalDate from, LocalDate to) {
        var picker=new DateRangePickerComponent(page,uiTimeoutMs());
        if(from.equals(to)&&from.equals(picker.browserToday())) {
            picker.selectPreset(DateRangePickerComponent.PRESET_1_DAY);
            org.assertj.core.api.Assertions.assertThat(picker.getFromIso()).isEqualTo(from.toString());
            org.assertj.core.api.Assertions.assertThat(picker.getToIso()).isEqualTo(to.toString());
        } else new AppliedDateRangePickerComponent(page,uiTimeoutMs()).setRange(from,to);
    }
    @Step("Reset filters") public void reset() { control("filter-reset").click(); }
    public String initialPeriod() { return control("filter-dates").innerText(); }
    @Step("Assert exact journal rows and totals") public void expect(List<Long> ids,int positions,Double hours) {
        Locator rows=page.locator("tbody tr[data-testid^='"+rowPrefix()+"-row-']");
        assertThat(rows).hasCount(ids.size());
        for(long id:ids) assertThat(page.getByTestId(rowPrefix()+"-row-"+id)).isVisible();
        Locator stats=control("statistics");
        assertThat(stats.locator(":scope > span").nth(0)).hasText("Списань: "+ids.size());
        assertThat(stats.locator(":scope > span").nth(1)).hasText("Позицій ресурсів: "+positions);
        if(hours!=null) assertThat(stats).containsText("Людино-годин: "+(hours%1==0?String.valueOf(hours.intValue()):hours.toString())+" год");
    }
    @Step("Download actual Excel from journal") public byte[] download() throws Exception {
        var file=page.waitForDownload(()->control("export").click());
        org.assertj.core.api.Assertions.assertThat(file.failure()).isNull();
        byte[] bytes=Files.readAllBytes(file.path());
        Allure.addAttachment(file.suggestedFilename(),"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",new java.io.ByteArrayInputStream(bytes),".xlsx");
        file.delete(); return bytes;
    }
    @Step("Hover and verify full text") public void tooltip(Locator target,String expected,String evidence) {
        move(control("create")); move(target);
        assertThat(page.getByRole(AriaRole.TOOLTIP)).hasText(expected);
        org.assertj.core.api.Assertions.assertThat(page.getByRole(AriaRole.TOOLTIP).textContent()).isEqualTo(expected);
        attachScreenshot(evidence); move(control("create"));
        assertThat(page.getByRole(AriaRole.TOOLTIP)).hasCount(0);
    }
    private void move(Locator target) {
        target.scrollIntoViewIfNeeded(); var b=target.boundingBox();
        page.mouse().move(b.x+b.width/2,b.y+b.height/2,new Mouse.MoveOptions().setSteps(10));
    }
    public List<Object> fieldStyles() {
        return fields().stream().map(l->l.evaluate("e=>{const s=getComputedStyle(e),p=getComputedStyle(e.parentElement); return {width:e.getBoundingClientRect().width,height:e.getBoundingClientRect().height,padding:s.padding,borderRadius:s.borderRadius,fontSize:s.fontSize,margin:p.margin,gap:p.gap}}" )).toList();
    }
    @Step("Verify filter controls do not overlap or leave the viewport") public void assertLayout() {
        List<Locator> controls=new ArrayList<>(fields()); controls.add(control("filter-reset"));
        int width=page.viewportSize().width;
        var boxes=controls.stream().map(l->{assertThat(l).isVisible();l.scrollIntoViewIfNeeded();return l.boundingBox();}).toList();
        for(var box:boxes) {
            org.assertj.core.api.Assertions.assertThat(box.x).isGreaterThanOrEqualTo(0);
            org.assertj.core.api.Assertions.assertThat(box.x+box.width).as("Control right edge in %s px viewport",width).isLessThanOrEqualTo(width+1);
        }
        for(int i=0;i<boxes.size();i++) for(int j=i+1;j<boxes.size();j++) {
            var a=boxes.get(i); var b=boxes.get(j);
            org.assertj.core.api.Assertions.assertThat(a.x<b.x+b.width-1&&b.x<a.x+a.width-1&&a.y<b.y+b.height-1&&b.y<a.y+a.height-1)
                    .as("Controls %s and %s must not overlap",i,j).isFalse();
        }
    }
}
