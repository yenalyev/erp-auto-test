package com.erp.pages;

import com.erp.fixtures.TransportRequestFixture;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import java.util.Map;
import static com.erp.api.endpoints.ApiEndpointDefinition.LOGISTICS_CREATE;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TransportRequestsPage extends BasePage {
    public TransportRequestsPage(Page page){super(page);}
    public Locator testId(String id){return page.getByTestId(id);}
    @Step("Open transport request form")
    public TransportRequestsPage create(){navigateTo(ConfigProvider.getBaseUrl()+"/logistics/my-requests/create","Нова заявка на транспорт");assertThat(testId("logistics-form-submit")).isVisible();return this;}
    @Step("Open transport manager journal")
    public TransportRequestsPage manager(){navigateTo(ConfigProvider.getBaseUrl()+"/logistics/requests","Заявки на транспорт");assertThat(testId("logistics-tab-new")).isVisible();return this;}
    public TransportRequestsPage mine(){navigateTo(ConfigProvider.getBaseUrl()+"/logistics/my-requests","Мої заявки");assertThat(testId("logistics-my-create")).isVisible();return this;}
    @Step("Pick owned {side} location through the real search control")
    public void pick(String side,long id,String name){
        testId("logistics-place-"+side+"-trigger").click();testId("logistics-place-"+side+"-search").fill(name);
        testId("logistics-place-"+side+"-option-"+id).click();
    }
    @Step("Type free-text place {side}")
    public void typedPlace(String side,String name){testId("logistics-place-"+side+"-trigger").click();testId("logistics-place-"+side+"-search").fill(name);testId("logistics-place-"+side+"-type").click();}
    public Locator cargo(String suffix){return page.locator("[data-testid^='logistics-cargo-'][data-testid$='-"+suffix+"']").first();}
    public Locator pallet(String suffix){return page.locator("[data-testid^='logistics-pallet-'][data-testid$='-"+suffix+"']").first();}
    @Step("Choose resource with unit weight through cargo suggestions")
    public void resource(long id,String name){cargo("name").fill(name);page.locator("[data-testid^='logistics-cargo-'][data-testid$='-option-"+id+"']").click();}
    @Step("Search cargo through the real autocomplete and wait for the matching response and rendered options")
    public Response searchCargo(String name){
        // Radix returns focus after the location popover unmounts. Wait before focusing
        // cargo, otherwise that late focus restoration cancels the debounced lookup.
        assertThat(page.locator("[data-testid^='logistics-place-'][data-testid$='-search']")).hasCount(0);
        cargo("name").click();assertThat(cargo("name")).isFocused();
        var response=page.waitForResponse(r->r.url().contains(com.erp.api.endpoints.ApiEndpointDefinition.LOGISTICS_CARGO_OPTIONS.getPath())
                && java.net.URLDecoder.decode(r.url(),java.nio.charset.StandardCharsets.UTF_8).contains("q="+name),()->cargo("name").fill(name));
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isEqualTo(200);
        try {
            var actual=new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.text());
            assertThat(page.locator("[data-testid^='logistics-cargo-'][data-testid*='-option-']")).hasCount(actual.size());
            for(var row:actual)assertThat(cargoOption(row.get("resourceId").asLong())).isVisible();
        } catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new IllegalStateException("Invalid cargo options response",e);}
        return response;
    }
    public Locator cargoOption(long id){return page.locator("[data-testid^='logistics-cargo-'][data-testid$='-option-"+id+"']");}
    @Step("Search the {side} picker by exact owned control name")
    public void searchPlace(String side,long id,String name){
        testId("logistics-place-"+side+"-trigger").click();testId("logistics-place-"+side+"-search").fill(name);
        page.waitForCondition(()->testId("logistics-place-"+side+"-option-"+id).isVisible()
                || testId("logistics-place-"+side+"-type").isVisible()
                || page.getByText("У довідниках такого немає.",new Page.GetByTextOptions().setExact(true)).isVisible());
    }
    @Step("Select loading day and time through calendar and hour/minute controls")
    public void today(){testId("logistics-form-date").click();testId("logistics-form-date-today").click();testId("logistics-form-time-hour").click();page.getByRole(AriaRole.OPTION,new Page.GetByRoleOptions().setName("10").setExact(true)).click();testId("logistics-form-time-minute").click();page.getByRole(AriaRole.OPTION,new Page.GetByRoleOptions().setName("30").setExact(true)).click();}
    public void basic(TransportRequestFixture f){pick("from",f.from.getId(),f.from.getName());pick("to",f.to.getId(),f.to.getName());today();resource(f.resource.getId(),f.resource.getName());pallet("pieces").fill("600");}
    @Step("Submit form with real UI actions and retain returned ID for cleanup")
    public long submit(TransportRequestFixture f){return submitTracked(f.requestIds::add);}
    public long submitVisibility(com.erp.fixtures.TransportRequestVisibilityFixture f){return submitTracked(f.requestIds::add);}
    private long submitTracked(java.util.function.LongConsumer track){
        var response=page.waitForResponse(r->r.url().endsWith(LOGISTICS_CREATE.getPath()) && r.request().method().equals("POST"),()->testId("logistics-form-submit").click());
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isEqualTo(200);
        long id;
        try { id=new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.text()).get("id").asLong(); }
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new IllegalStateException("Invalid transport response",e);}
        track.accept(id);
        page.waitForURL("**/logistics/my-requests");return id;
    }
    @Step("Filter journal to this fixture's departure location")
    public void filterFrom(String name){
        Locator toggle = testId("logistics-filters-toggle");
        if (toggle.isVisible() && "false".equals(toggle.getAttribute("aria-expanded"))) {
            toggle.click();
        }
        searchManagerLocation("from", name);
        page.locator("[data-testid^='logistics-filter-from-option-']")
                .filter(new Locator.FilterOptions().setHasText(name)).click();
        page.keyboard().press("Escape");
    }
    @Step("Search the manager {side} filter through its real input: {name}")
    public void searchManagerLocation(String side,String name){
        testId("logistics-filter-"+side).click();
        testId("logistics-filter-"+side+"-search").fill(name);
    }
    public void select(long id){page.locator("[data-testid='logistics-row-"+id+"']:visible").first().click();assertThat(page.locator("[data-testid='logistics-details']:visible")).isVisible();}
}
