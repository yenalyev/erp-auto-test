package com.erp.pages;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import java.net.URI;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

public class EquipmentEditDialog extends BasePage {
    private final Locator form;

    public EquipmentEditDialog(Page page) {
        super(page);
        form = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Редагування майна"));
    }

    @Step("Відкрити редагування та змінити назву з {oldName} на {newName}")
    public void changeName(String oldName, String newName) {
        page.getByTestId("equipment-detail-edit").click();
        var field = form.locator("input[required][autocomplete='off']");
        assertThat(field).hasValue(oldName);
        field.fill(newName);
        field.press("Tab");
        assertThat(field).hasValue(newName);
    }

    @Step("Зберегти одиницю {id} та повернутися до списку")
    public void save(long id) {
        String path = ApiEndpointDefinition.EQUIPMENT_UPDATE.getPath(id);
        var save = form.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Зберегти").setExact(true));
        var response = page.waitForResponse(r -> "PUT".equals(r.request().method())
                && URI.create(r.url()).getPath().endsWith(path), save::click);
        assertThat(response.status()).isEqualTo(200);
        assertThat(form).isHidden();
        var detail = page.getByTestId("equipment-detail-edit");
        assertThat(detail).isVisible();
        page.keyboard().press("Escape");
        assertThat(detail).isHidden();
    }
}
