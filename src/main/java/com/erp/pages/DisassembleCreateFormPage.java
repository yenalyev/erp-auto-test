package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;

/** Form interactions for batch-number tests; operates the same selectors as the real create flow. */
public class DisassembleCreateFormPage extends BasePage {
    public DisassembleCreateFormPage(Page page) {
        super(page);
    }

    @io.qameta.allure.Step("UI: відкрити журнал і натиснути Розбір")
    public DisassembleCreateFormPage openFromJournal() {
        page.navigate(ConfigProvider.getBaseUrl() + "/production");
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Розбір").setExact(true)).click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Запис про розбір")).waitFor();
        return this;
    }

    public String componentBatchNumber(String resourceName) {
        return componentBatchInput(resourceName).inputValue();
    }

    private Locator componentBatchInput(String resourceName) {
        return page.getByLabel("Номер партії: " + resourceName.trim(), new Page.GetByLabelOptions().setExact(true));
    }

    @io.qameta.allure.Step("UI: дочекатися окремого автоматичного номера для кожної складової")
    public DisassembleCreateFormPage waitForComponentBatches(String first, String second) {
        componentBatchInput(first).waitFor();
        componentBatchInput(second).waitFor();
        page.waitForCondition(() -> !componentBatchNumber(first).isBlank() && !componentBatchNumber(second).isBlank(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public void expectPersistedComponent(String resourceName, long resourceId, String batch, String total) {
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(componentBatchInput(resourceName)).hasValue(batch);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                page.getByTestId("resource-usage-row-" + resourceId + "-total")).hasValue(total);
    }

    public void waitForSelectedShift(String name) {
        page.getByRole(AriaRole.COMBOBOX).filter(new Locator.FilterOptions().setHasText(name)).waitFor();
    }

    @io.qameta.allure.Step("UI: Зберегти всі, дочекатися фактичного POST розбору на власній локації")
    public Response submitAndCapture(long storageId) {
        var save = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти всі"));
        page.waitForCondition(save::isEnabled, new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        String path = com.erp.api.endpoints.ApiEndpointDefinition.DISASSEMBLE_POST_CREATE.getPath(storageId);
        return page.waitForResponse(r -> "POST".equals(r.request().method())
                        && java.net.URI.create(r.url()).getPath().endsWith(path),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()), save::click);
    }

    @io.qameta.allure.Step("UI: перевірити обидва номери в журналі та відкрити збережений запис")
    public void openStoredFromJournal(long id, String first, String second) {
        var row = page.getByTestId("disassemble-row-" + id);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(row).containsText(first);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(row).containsText(second);
        attachScreenshot("TC-DIS-COMP-UI-001 — дві партії в журналі");
        page.getByTestId("disassemble-row-" + id + "-edit").click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Редагування запису розбирання")).waitFor();
    }

    public void expectComponentBatchLocked(String name, String batch) {
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(componentBatchInput(name)).hasValue(batch);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(componentBatchInput(name)).isDisabled();
    }

    @io.qameta.allure.Step("UI: зберегти редагування розбору й перехопити реальний PUT")
    public Response saveUpdateAndCapture(long id, long storageId) {
        String path = com.erp.api.endpoints.ApiEndpointDefinition.DISASSEMBLE_PUT_UPDATE.getPath(id, storageId);
        return page.waitForResponse(r -> "PUT".equals(r.request().method())
                        && java.net.URI.create(r.url()).getPath().endsWith(path),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                () -> page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти").setExact(true)).click());
    }

    private Locator openDeleteDialog(long id) {
        page.getByTestId("disassemble-row-" + id + "-delete").click();
        Locator dialog = page.getByTestId("disassemble-delete-dialog");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(dialog)
                .containsText("видалити запис про розбір");
        return dialog;
    }

    @io.qameta.allure.Step("UI: скасувати видалення розбору у вікні підтвердження")
    public void cancelDeleteFromJournal(long id) {
        var dialog = openDeleteDialog(id);
        dialog.getByTestId("disassemble-delete-dialog-cancel").click();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(dialog).isHidden();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("disassemble-row-" + id)).isVisible();
    }

    @io.qameta.allure.Step("UI: підтвердити видалення розбору й перехопити DELETE")
    public Response confirmDeleteAndCapture(long id, long storageId) {
        var expected = java.net.URI.create(com.erp.api.endpoints.ApiEndpointDefinition.DISASSEMBLE_DELETE.getPath(id, storageId));
        var dialog = openDeleteDialog(id);
        var response = page.waitForResponse(r -> "DELETE".equals(r.request().method())
                        && java.net.URI.create(r.url()).getPath().endsWith(expected.getPath())
                        && expected.getRawQuery().equals(java.net.URI.create(r.url()).getRawQuery()),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                () -> dialog.getByTestId("disassemble-delete-dialog-confirm").click());
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(dialog).isHidden();
        return response;
    }

    public void expectJournalRecordAbsent(long id) {
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("disassemble-row-" + id)).hasCount(0);
    }

    public DisassembleCreateFormPage open() {
        page.navigate(ConfigProvider.getBaseUrl() + "/production/createDisassemble");
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Запис про розбір"))
                .waitFor();
        return this;
    }

    private Locator input(String label) {
        return page.locator("label").filter(new Locator.FilterOptions().setHasText(label))
                .locator("xpath=following-sibling::input[1]").first();
    }

    private Locator techMapTrigger() {
        return page.locator("button[data-testid^='disassemble-create-'][data-testid$='-tech-map']").first();
    }

    private Locator techMap() {
        return techMapTrigger().locator("..").locator("select");
    }

    private Locator dateTrigger() {
        return page.locator("button[data-testid^='disassemble-create-'][data-testid$='-date']").first();
    }

    public String getDate() {
        return java.time.LocalDate.parse(dateTrigger().innerText().trim(),
                java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")).toString();
    }

    public DisassembleCreateFormPage fillDate(String value) {
        selectCalendarDate(dateTrigger(), java.time.LocalDate.parse(value));
        return this;
    }

    public DisassembleCreateFormPage fillBatchNumber(String resourceName, String value) {
        componentBatchInput(resourceName).fill(value);
        return this;
    }

    public DisassembleCreateFormPage fillAmount(String value) {
        input("Кількість").fill(value);
        return this;
    }

    /** Disassembly records the actual output quantity independently of the number of items taken apart. */
    public DisassembleCreateFormPage fillOutputTotal(String resourceName, String value) {
        page.getByText(resourceName.trim(), new Page.GetByTextOptions().setExact(true))
                .locator("xpath=ancestor::div[.//input[@type='number']][1]")
                .locator("input[type='number']").fill(value);
        return this;
    }

    public DisassembleCreateFormPage selectProduct(String name) {
        Locator product = page.getByPlaceholder("Оберіть продукт...");
        product.fill(name.substring(0, Math.min(12, name.length())));
        page.locator("[data-slot='combobox-item']")
                .filter(new Locator.FilterOptions().setHasText(name.trim())).first().click();
        page.waitForCondition(() -> techMap().locator("option").count() > 1
                        || !techMap().inputValue().isBlank(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public DisassembleCreateFormPage selectTechMap(long id) {
        var trigger = techMapTrigger();
        // The hidden native select can expose its first option while Radix still shows a placeholder.
        if (trigger.getAttribute("data-placeholder") == null && String.valueOf(id).equals(techMap().inputValue())) {
            return this;
        }
        trigger.click();
        page.waitForResponse(r -> r.request().method().equals("GET")
                        && java.net.URI.create(r.url()).getPath().endsWith("/technological-maps/" + id),
                () -> page.getByTestId(trigger.getAttribute("data-testid") + "-" + id).click());
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(techMap()).hasValue(String.valueOf(id));
        return this;
    }

    public String automaticBatch(String resourceName, long resourceId) {
        String prefix = "Р-" + dateTrigger().innerText().trim() + "-" + resourceId + "-";
        var field = componentBatchInput(resourceName);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(field).hasValue(
                java.util.regex.Pattern.compile("^" + prefix.replace(".", "[.]") + "[1-9][0-9]*$"));
        return field.inputValue();
    }

    public Response submitAndCapture() {
        Locator save = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти всі"));
        page.waitForCondition(save::isEnabled,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return page.waitForResponse(r -> r.request().method().equals("POST")
                        && r.url().contains("/disassemble/"),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()), save::click);
    }
}
