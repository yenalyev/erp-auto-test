package com.erp.pages;

import com.erp.models.response.StorageResponse;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

/** Real workspace selection and plans navigation, without injecting the tested selection. */
public class GroupingPlanExecutionPage extends BasePage {
    private final AppSidebarPage sidebar;

    public GroupingPlanExecutionPage(Page page) {
        super(page);
        sidebar = new AppSidebarPage(page);
    }

    @Step("Вибрати {location.name} у workspace та відкрити виробничі плани")
    public GroupingPlanExecutionPage selectAndOpenPlans(StorageResponse location) {
        sidebar.waitForSidebarLoaded();
        page.locator("[data-sidebar='sidebar']").getByRole(AriaRole.COMBOBOX).first().click();
        Locator popover = page.locator("[data-radix-popper-content-wrapper]");
        // Non-empty search expands matching ancestors; exact names cannot select a similarly named fixture.
        popover.getByPlaceholder("Пошук...", new Locator.GetByPlaceholderOptions().setExact(true))
                .fill(location.getName());
        // The parent button also announces its expand/collapse control.
        popover.locator("button[type='button']").filter(new Locator.FilterOptions().setHas(
                page.getByText(location.getName(), new Page.GetByTextOptions().setExact(true)))).click();
        sidebar.waitForSelectedLocation(location.getName());
        sidebar.openGroup(AppSidebarPage.GROUP_PLANS);
        page.waitForURL(ConfigProvider.getBaseUrl() + "/global-plans");
        new GlobalPlansPage(page).waitForLoaded();
        return this;
    }

    public Locator executionTab() {
        return page.getByRole(AriaRole.TAB,
                new Page.GetByRoleOptions().setName(AppSidebarPage.TAB_PLAN_EXECUTION).setExact(true));
    }

    @Step("Відкрити видиму вкладку виконання плану та отримати реальну API-відповідь")
    public com.microsoft.playwright.Response openExecution(StorageResponse location) {
        var response = page.waitForResponse(r -> java.net.URI.create(r.url()).getPath().endsWith("/statistics/execution")
                        && java.util.Arrays.asList(java.net.URI.create(r.url()).getQuery().split("&"))
                                .contains("storageId=" + location.getId())
                        && "POST".equals(r.request().method()),
                new Page.WaitForResponseOptions().setTimeout(ConfigProvider.getUiTimeoutSeconds() * 1000),
                () -> executionTab().click());
        new PlanExecutionPage(page).waitForLoaded();
        return response;
    }
}
