package com.erp.pages;

import com.erp.fixtures.RegionArchiveMarkingFixture.Scenario;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;
import java.util.regex.Pattern;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

public class RegionArchiveMarkingPage extends BasePage {
    public RegionArchiveMarkingPage(Page page) { super(page); }
    private void selectTab(Scenario s) {
        String label = switch(s.type()) { case "members" -> "Учасники"; case "resources" -> "Ресурси"; default -> "Локації"; };
        page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName(Pattern.compile("^"+label)))
                .or(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(Pattern.compile("^"+label))))
                .first().click();
        assertThat(row(s.targetName())).isVisible();
    }
    @Step("UI: відкрити регіон та вибрати вкладку {s.type}")
    public void open(Scenario s) {
        navigateTo(ConfigProvider.getBaseUrl() + "/storage-regions/" + s.region(), "Регіон");
        selectTab(s);
    }
    public Locator row(String name) {
        return page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions()
                .setHas(page.getByText(name, new Page.GetByTextOptions().setExact(true))));
    }
    @Step("UI: пошук архівного запису")
    public void filter(Scenario s) {
        page.getByPlaceholder("Фільтр за назвою").fill(s.targetName());
        assertThat(row(s.controlName())).hasCount(0);
        assertThat(row(s.targetName())).isVisible();
    }
    @Step("UI: скинути пошук")
    public void reset(Scenario s) {
        page.getByTestId(s.type().equals("resources") ? "region-resources-filter-reset" : "region-storage-filter-reset").click();
        assertThat(row(s.controlName())).isVisible();
    }
    @Step("UI: повторне завантаження та вибір вкладки")
    public void reload(Scenario s) { page.reload(); selectTab(s); }

    @Step("UI: перевірити погоджене оформлення {type} — {name}")
    public void checkAppearance(SoftAssertions softly, String type, String name, boolean archived, String phase) {
        Locator row = row(name); assertThat(row).isVisible();
        Locator text = row.getByText(name, new Locator.GetByTextOptions().setExact(true));
        boolean crossed = (Boolean) text.evaluate("el => { for(let n=el; n && n.tagName!=='TR'; n=n.parentElement) { if(getComputedStyle(n).textDecorationLine.includes('line-through')) return true; } return false; }");
        Locator badge = row.locator("[data-slot='badge']").filter(new Locator.FilterOptions()
                .setHasText(Pattern.compile("^архів$", Pattern.CASE_INSENSITIVE)));
        Locator inactiveBadge = row.locator("[data-slot='badge']").filter(new Locator.FilterOptions()
                .setHasText(Pattern.compile("^неактивн(а|ий)$", Pattern.CASE_INSENSITIVE)));
        boolean location = !type.equals("resources");
        String inactiveLabel = location ? "Неактивна" : "Неактивний";
        Locator expectedInactiveBadge = row.locator("[data-slot='badge']").filter(new Locator.FilterOptions()
                .setHasText(Pattern.compile("^" + inactiveLabel + "$", Pattern.CASE_INSENSITIVE)));
        // Resolve the theme token in the browser to compare actual computed colors.
        boolean muted = (Boolean) text.evaluate("el => { const probe=document.createElement('span'); "
                + "probe.style.color='var(--muted-foreground)'; el.parentElement.appendChild(probe); "
                + "try { return getComputedStyle(el).color===getComputedStyle(probe).color; } finally { probe.remove(); } }");
        Allure.addAttachment("RAM appearance " + phase, "text/plain", "name="+name+"; archived="+archived
                +"; crossed="+crossed+"; muted="+muted+"; archiveBadges="+badge.count()
                +"; inactiveBadges="+inactiveBadge.count()+"; row="+row.innerText()+"\n"+row.evaluate("el => el.outerHTML"));
        softly.assertThat(crossed).as(phase + " / " + name + " / перекреслення").isFalse();
        softly.assertThat(badge.count()).as(phase + " / " + name + " / бейдж Архів").isZero();
        softly.assertThat(inactiveBadge.count()).as(phase + " / " + name + " / кількість статусних бейджів")
                .isEqualTo(archived ? 1 : 0);
        softly.assertThat(expectedInactiveBadge.count()).as(phase + " / " + name + " / бейдж " + inactiveLabel)
                .isEqualTo(archived ? 1 : 0);
        softly.assertThat(muted).as(phase + " / " + name + " / приглушена назва").isEqualTo(archived);
    }
    @Step("UI: вибрати архівний рядок і вилучити його")
    public void remove(Scenario s) {
        row(s.targetName()).getByRole(AriaRole.CHECKBOX).click();
        var response = page.waitForResponse(r -> r.request().method().equals("DELETE")
                        && r.url().contains("/regions/"+s.region()+"/"+s.type()),
                () -> page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(Pattern.compile("^Видалити "))).click());
        assertThat(response.status()).isEqualTo(200);
        assertThat(row(s.targetName())).hasCount(0); assertThat(row(s.controlName())).isVisible();
    }
}
