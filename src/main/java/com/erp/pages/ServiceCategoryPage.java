package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import io.qameta.allure.Step;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ServiceCategoryPage extends BasePage {
    public ServiceCategoryPage(Page page){super(page);}
    @Step("Відкрити дерево категорій майна")
    public void open() {
        navigateTo(ConfigProvider.getBaseUrl() + "/equipment-categories", "Категорії майна");
        assertThat(search()).isVisible();
    }

    public Locator search() {
        return page.getByTestId("equipment-category-filter-search");
    }

    public Locator row(long id) {
        return page.getByTestId("equipment-category-row-" + id);
    }

    public Locator nameInput() {
        return page.getByTestId("equipment-category-form-name");
    }

    public void fillAndSave(String name) {
        nameInput().fill(name);
        page.getByTestId("equipment-category-form-save").click();
    }

    public void cancel() {
        page.getByTestId("equipment-category-form-cancel").click();
        assertThat(nameInput()).isHidden();
    }

    public void add(String name) {
        page.getByTestId("equipment-category-add").click();
        fillAndSave(name);
    }

    public void rename(long id, String name, boolean save) {
        page.getByTestId("equipment-category-row-" + id + "-edit").click();
        if (save) {
            fillAndSave(name);
        } else {
            nameInput().fill(name);
            cancel();
        }
    }

    public void delete(long id) {
        page.getByTestId("equipment-category-row-" + id + "-delete").click();
    }

    public void confirmDeletion() {
        page.getByTestId("equipment-category-delete-confirm").click();
    }

    public void openGroupEditor(java.util.List<Long> ids) {
        assets();
        for (long id : ids) page.getByTestId("service-assets-row-" + id + "-check").click();
        page.getByTestId("service-assets-group").click();
        var action = page.getByTestId("service-assets-group-category");
        assertThat(action).containsText("Змінити категорію (" + ids.size() + ")");
        action.click();
        assertThat(page.getByTestId("service-assets-category-dialog")).isVisible();
    }

    public void assignCategory(long id, String name) {
        var field = page.getByTestId("service-assets-category-select");
        field.click();
        page.getByTestId("service-assets-category-select-" + id).click();
        assertThat(field).containsText(name);
        page.getByTestId("service-assets-category-submit").click();
        assertThat(page.getByTestId("service-assets-category-dialog")).isHidden();
    }

    public void clearCategory(long id) {
        assets();
        page.getByTestId("service-assets-row-" + id).click();
        assertThat(page.getByTestId("service-assets-card")).isVisible();
        var edit = page.getByTestId("service-assets-card-edit");
        if (!edit.isVisible()) page.getByTestId("service-assets-card-more").click();
        edit.click();
        page.getByTestId("equipment-form-category").click();
        page.getByTestId("equipment-form-category-none").click();
        page.getByTestId("equipment-form-submit").click();
        assertThat(page.getByTestId("equipment-form-submit")).isHidden();
    }

    public void assets() {
        new EquipmentResponsibilityPage(page).openAssets();
    }

    public Locator nameHeader() {
        return new EquipmentResponsibilityPage(page).assetHeader("Найменування");
    }

    public Locator categoryFilter() {
        return page.getByTestId("service-assets-filter-type");
    }
}
