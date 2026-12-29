package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for technological map create/update form (tk-ui {@code TechnologicalMapForm.tsx}).
 * URLs: /technological-maps/create, /technological-maps/update/{id}
 */
@Slf4j
public class TechnologicalMapFormPage extends BasePage {

    public static final String PATH_CREATE = "/technological-maps/create";
    public static final String TYPE_PRODUCTION = "Виготовлення";
    public static final String TYPE_DISASSEMBLE = "Розбирання";
    public static final String TYPE_CUTTING = "Карта розкрою";

    private static final String INPUT_SECTION_TITLE = "Вхідні ресурси (Витрати)";
    private static final String CUTTING_INPUT_SECTION_TITLE = "Вхідний ресурс (лист, кг)";
    private static final String OUTPUT_SECTION_TITLE = "Вихідні ресурси (Готова продукція)";
    private static final String ALT_GROUPS_SECTION_TITLE = "Групи альтернативних (взаємозамінних) ресурсів";
    private static final String RESOURCE_PLACEHOLDER = "Оберіть ресурс...";
    private static final String SEARCH_PLACEHOLDER = "Пошук...";
    private static final String SUBMIT_BUTTON_TEXT = "Зберегти";
    private static final String NAME_PLACEHOLDER = "Наприклад: ПТМ-3 (з ТГА)";

    public TechnologicalMapFormPage(Page page) {
        super(page);
    }

    public TechnologicalMapFormPage openCreate() {
        navigateTo(ConfigProvider.getBaseUrl() + PATH_CREATE, "Нова технологічна карта");
        return waitForLoaded();
    }

    public TechnologicalMapFormPage openUpdate(long techMapId) {
        return openUpdate(techMapId, null);
    }

    public TechnologicalMapFormPage openUpdate(long techMapId, Long storageId) {
        String path = "/technological-maps/update/" + techMapId;
        if (storageId != null) {
            path += "?storageId=" + storageId;
        }
        navigateTo(ConfigProvider.getBaseUrl() + path, "Редагування тех. карти");
        return waitForUpdateLoaded();
    }

    public TechnologicalMapFormPage openClone(long techMapId) {
        String path = PATH_CREATE + "?cloneId=" + techMapId;
        navigateTo(ConfigProvider.getBaseUrl() + path, "Клонування тех. карти");
        return waitForCloneLoaded();
    }

    public TechnologicalMapFormPage waitForCloneLoaded() {
        waitForLoaded();
        try {
            page.waitForCondition(
                    this::isTypeValueLoaded,
                    new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        } catch (PlaywrightException e) {
            throw new AssertionError(
                    "Clone form never loaded type. error='%s'".formatted(
                            isErrorVisible() ? getErrorText() : ""),
                    e);
        }
        return waitForAlternativeGroupsSection();
    }

    /** After clone/update load: type becomes PRODUCTION and alt-groups section appears. */
    public TechnologicalMapFormPage waitForAlternativeGroupsSection() {
        page.locator("h3")
                .filter(new Locator.FilterOptions().setHasText(ALT_GROUPS_SECTION_TITLE))
                .first()
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public TechnologicalMapFormPage waitForLoaded() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Нова технологічна карта"))
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        page.getByPlaceholder(NAME_PLACEHOLDER).waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public TechnologicalMapFormPage waitForUpdateLoaded() {
        page.waitForURL("**/technological-maps/update/**",
                new Page.WaitForURLOptions().setTimeout(uiTimeoutMs()));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Редагування тех. карти"))
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        // First paint is an empty form (loading starts false). Wait until GET fills the type
        // or the fetch error banner appears — otherwise input comboboxes stay disabled.
        try {
            page.waitForCondition(
                    this::isTypeValueLoaded,
                    new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        } catch (PlaywrightException e) {
            throw new AssertionError(
                    "Update form never loaded type. error='%s' %s".formatted(
                            isErrorVisible() ? getErrorText() : "",
                            describeSectionComboboxes(INPUT_SECTION_TITLE)),
                    e);
        }
        return this;
    }

    public TechnologicalMapFormPage selectType(String typeLabel) {
        // After a type is chosen the placeholder "Оберіть тип…" is replaced by the selected label.
        typeCombobox().first().click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(typeLabel).setExact(true))
                .click();
        page.waitForTimeout(300);
        return this;
    }

    public TechnologicalMapFormPage fillName(String name) {
        page.getByPlaceholder(NAME_PLACEHOLDER).fill(name);
        return this;
    }

    public TechnologicalMapFormPage clickAddInputRow() {
        sectionCard(INPUT_SECTION_TITLE)
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Додати"))
                .click();
        page.waitForTimeout(200);
        return this;
    }

    public TechnologicalMapFormPage selectInputResource(int rowIndex, String resourceName) {
        selectResourceInSection(INPUT_SECTION_TITLE, rowIndex, resourceName);
        return this;
    }

    public TechnologicalMapFormPage selectOutputResource(int rowIndex, String resourceName) {
        selectResourceInSection(OUTPUT_SECTION_TITLE, rowIndex, resourceName);
        return this;
    }

    public TechnologicalMapFormPage clickAddOutputRow() {
        page.getByTestId("technological-map-output-add").click();
        return this;
    }

    public TechnologicalMapFormPage selectBoundLocation(String locationName) {
        var search = page.getByPlaceholder("Виберіть підрозділи");
        search.fill(locationName.trim());
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(locationName.trim()).setExact(true)).click();
        page.getByPlaceholder(NAME_PLACEHOLDER).click();
        return this;
    }

    public Locator outputRow(int index) {
        return page.getByTestId("technological-map-output-row-" + index);
    }

    public boolean isOutputResourceEnabled(int rowIndex) {
        return resourceCombobox(OUTPUT_SECTION_TITLE, rowIndex).isEnabled();
    }

    public TechnologicalMapFormPage waitUntilOutputResourceEnabled(int rowIndex) {
        page.waitForCondition(
                () -> resourceCombobox(OUTPUT_SECTION_TITLE, rowIndex).isEnabled(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public TechnologicalMapFormPage waitUntilInputResourceEnabled(int rowIndex) {
        try {
            page.waitForCondition(
                    () -> isResourceComboboxEnabled(INPUT_SECTION_TITLE, rowIndex),
                    new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        } catch (PlaywrightException e) {
            throw new AssertionError(
                    "Input resource combobox row %d never enabled. type='%s' error='%s' %s"
                            .formatted(
                                    rowIndex,
                                    typeComboboxText(),
                                    isErrorVisible() ? getErrorText() : "",
                                    describeSectionComboboxes(INPUT_SECTION_TITLE)),
                    e);
        }
        return this;
    }

    public TechnologicalMapFormPage fillInputAmount(int rowIndex, String amount) {
        fillAmountInSection(INPUT_SECTION_TITLE, rowIndex, amount);
        return this;
    }

    public TechnologicalMapFormPage fillOutputAmount(int rowIndex, String amount) {
        fillAmountInSection(OUTPUT_SECTION_TITLE, rowIndex, amount);
        return this;
    }

    public boolean isAlternativeGroupsSectionVisible() {
        return page.locator("h3")
                .filter(new Locator.FilterOptions().setHasText(ALT_GROUPS_SECTION_TITLE))
                .first()
                .isVisible();
    }

    public TechnologicalMapFormPage clickAddAlternativeGroup() {
        page.getByTestId("technological-map-group-add").click();
        return this;
    }

    public TechnologicalMapFormPage fillAlternativeGroupName(int groupIndex, String name) {
        page.getByTestId("technological-map-group-" + groupIndex + "-name").fill(name);
        return this;
    }

    public TechnologicalMapFormPage clickAddResourceInAlternativeGroup(int groupIndex) {
        page.getByTestId("technological-map-group-" + groupIndex + "-add-resource").click();
        return this;
    }

    public TechnologicalMapFormPage selectAlternativeGroupResource(int groupIndex, int resourceIndex, String resourceName) {
        Locator combobox = alternativeResourceRow(groupIndex, resourceIndex).getByRole(AriaRole.COMBOBOX);
        combobox.click();

        String term = autocompleteSearchTerm(resourceName);
        Locator searchInput = page.getByPlaceholder(SEARCH_PLACEHOLDER);
        searchInput.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        waitForComboboxOptionsSettled();
        searchInput.fill(term);

        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(resourceName.trim()))
                .first()
                .click();
        page.waitForTimeout(200);
        return this;
    }

    public TechnologicalMapFormPage fillAlternativeGroupAmount(int groupIndex, int resourceIndex, String amount) {
        page.getByTestId(alternativeResourceTestId(groupIndex, resourceIndex) + "-amount").fill(amount);
        return this;
    }

    public TechnologicalMapFormPage setAlternativeGroupDefault(int groupIndex, int resourceIndex) {
        page.getByTestId(alternativeResourceTestId(groupIndex, resourceIndex) + "-default").check();
        return this;
    }

    public boolean isAlternativeGroupDefaultChecked(int groupIndex, int resourceIndex) {
        return page.getByTestId(alternativeResourceTestId(groupIndex, resourceIndex) + "-default").isChecked();
    }

    public TechnologicalMapFormPage submit() {
        try {
            page.waitForResponse(
                    response -> response.url().contains("technological-map")
                            && ("POST".equals(response.request().method())
                            || "PUT".equals(response.request().method())),
                    new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                    () -> page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(SUBMIT_BUTTON_TEXT))
                            .click());
        } catch (Exception e) {
            log.warn("Tech map submit response wait: {}", e.getMessage());
        }
        return this;
    }

    public Response saveNewVersion(long techMapId, String comment) {
        requestStructuralUpdateConfirmation(techMapId);
        return confirmNewVersion(techMapId, comment);
    }

    public TechnologicalMapFormPage requestStructuralUpdateConfirmation(long techMapId) {
        String path = "/api/v1/technological-maps/" + techMapId;
        var preview = page.waitForResponse(
                response -> "POST".equals(response.request().method())
                        && java.net.URI.create(response.url()).getPath().equals(path + "/changes-preview"),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                () -> page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
                        .setName(SUBMIT_BUTTON_TEXT).setExact(true)).click());
        if (!preview.ok()) {
            throw new AssertionError("Tech map changes preview failed with HTTP " + preview.status());
        }

        saveDialog().waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public Response confirmNewVersion(long techMapId, String comment) {
        var saved = submitNewVersion(techMapId, comment);
        if (!saved.ok()) {
            throw new AssertionError("Tech map version update failed with HTTP " + saved.status());
        }
        return saved;
    }

    public Response submitNewVersion(long techMapId, String comment) {
        String path = "/api/v1/technological-maps/" + techMapId;
        Locator dialog = saveDialog();
        dialog.getByTestId("technological-map-save-mode-major").click();
        dialog.getByTestId("technological-map-save-comment").fill(comment);
        var saved = page.waitForResponse(
                response -> "PUT".equals(response.request().method())
                        && java.net.URI.create(response.url()).getPath().equals(path),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                () -> dialog.getByTestId("technological-map-save-submit").click());
        return saved;
    }

    public TechnologicalMapFormPage waitForLiveGlobalPlanWarning(String planDescription) {
        liveGlobalPlanWarning()
                .filter(new Locator.FilterOptions().setHasText(planDescription))
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public String getLiveGlobalPlanWarningText() {
        return liveGlobalPlanWarning().innerText().trim();
    }

    public boolean isLiveGlobalPlanWarningVisible() {
        return liveGlobalPlanWarning().isVisible();
    }

    public String getGlobalPlanLinkHref(long globalPlanId) {
        return liveGlobalPlanWarning()
                .locator("a[href='/global-plans/" + globalPlanId + "']")
                .getAttribute("href");
    }

    public boolean isReassignConfirmationVisible() {
        return planWarningInDialog().isVisible();
    }

    public String getReassignConfirmationText() {
        return saveDialog().innerText().trim();
    }

    public String getReassignConfirmationTitle() {
        return saveDialog().getByRole(AriaRole.HEADING).innerText().trim();
    }

    public String getReassignConfirmationDescription() {
        return planWarningInDialog().innerText().trim();
    }

    public boolean isReassignConfirmationButtonVisible(String label) {
        return saveDialog().getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions()
                .setName(label).setExact(true)).isVisible();
    }

    public void dismissReassignConfirmation() {
        saveDialog().getByTestId("technological-map-save-back").click();
        saveDialog().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(uiTimeoutMs()));
    }

    private Locator typeCombobox() {
        return page.getByRole(AriaRole.COMBOBOX).filter(new Locator.FilterOptions()
                .setHasText(java.util.regex.Pattern.compile("Оберіть тип|Виготовлення|Розбирання|Карта розкрою")));
    }

    private Locator liveGlobalPlanWarning() {
        return page.locator("div.bg-amber-50")
                .filter(new Locator.FilterOptions().setHasText("Ця техкарта використовується в глобальних планах"))
                .first();
    }

    private Locator saveDialog() {
        return page.getByTestId("technological-map-save-dialog");
    }

    private Locator planWarningInDialog() {
        return saveDialog().getByText("Розподіл у глобальних планах");
    }

    private boolean isTypeValueLoaded() {
        Locator type = page.getByRole(AriaRole.COMBOBOX).filter(new Locator.FilterOptions()
                .setHasText(java.util.regex.Pattern.compile("Виготовлення|Розбирання|Карта розкрою")));
        return type.count() > 0 && type.first().isVisible();
    }

    private String typeComboboxText() {
        Locator type = typeCombobox();
        return type.count() == 0 ? "" : type.first().innerText().trim().replace('\n', ' ');
    }

    private Locator errorMessage() {
        return page.locator(".bg-red-50 span").or(saveDialog().locator(".text-red-600")).first();
    }

    public boolean isErrorVisible() {
        return errorMessage().isVisible();
    }

    public TechnologicalMapFormPage waitForErrorVisible() {
        errorMessage().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    public String getErrorText() {
        return errorMessage().innerText().trim();
    }

    public boolean isOnCreatePage() {
        return page.url().contains(PATH_CREATE);
    }

    public boolean isOnUpdatePage() {
        return page.url().contains("/technological-maps/update/");
    }

    /**
     * Section root that owns both resource rows and the «Додати» button.
     * Do not use {@code contains(@class,'p-4')} — that also matches {@code gap-4}/{@code px-4}
     * ancestors and then {@code combobox} nth(0) is the disabled type Select on update.
     */
    private Locator sectionCard(String sectionTitle) {
        String heading = INPUT_SECTION_TITLE.equals(sectionTitle) && TYPE_CUTTING.equals(typeComboboxText())
                ? CUTTING_INPUT_SECTION_TITLE : sectionTitle;
        return page.locator("h3")
                .filter(new Locator.FilterOptions().setHasText(heading))
                .locator("xpath=ancestor::div[.//div[contains(@class,'space-y-3') or contains(@class,'space-y-2')]][1]");
    }

    private Locator alternativeResourceRow(int groupIndex, int resourceIndex) {
        return page.getByTestId(alternativeResourceTestId(groupIndex, resourceIndex));
    }

    private static String alternativeResourceTestId(int groupIndex, int resourceIndex) {
        return "technological-map-group-" + groupIndex + "-resource-" + resourceIndex;
    }

    private Locator resourceCombobox(String sectionTitle, int rowIndex) {
        var row = page.getByTestId((sectionTitle.equals(INPUT_SECTION_TITLE)
                ? "technological-map-input-row-" : "technological-map-output-row-") + rowIndex);
        if (row.count() > 0) return row.getByRole(AriaRole.COMBOBOX);
        return sectionCard(sectionTitle).getByRole(AriaRole.COMBOBOX).nth(rowIndex);
    }

    private boolean isResourceComboboxEnabled(String sectionTitle, int rowIndex) {
        Locator box = resourceCombobox(sectionTitle, rowIndex);
        if (box.count() == 0) {
            return false;
        }
        return Boolean.TRUE.equals(box.evaluate("el => !el.disabled && el.getAttribute('aria-disabled') !== 'true'"));
    }

    private String describeSectionComboboxes(String sectionTitle) {
        Locator heading = page.locator("h3")
                .filter(new Locator.FilterOptions().setHasText(sectionTitle));
        Locator boxes = sectionCard(sectionTitle).getByRole(AriaRole.COMBOBOX);
        List<String> rows = new ArrayList<>();
        int n = boxes.count();
        for (int i = 0; i < n; i++) {
            Locator box = boxes.nth(i);
            rows.add("nth=%d text='%s' disabled=%s".formatted(
                    i,
                    box.innerText().trim().replace('\n', ' '),
                    box.evaluate("el => el.disabled || el.getAttribute('aria-disabled') === 'true'")));
        }
        return "url=%s headingCount=%d comboboxes=%d %s".formatted(
                page.url(), heading.count(), n, rows);
    }

    private void selectResourceInSection(String sectionTitle, int rowIndex, String resourceName) {
        Locator combobox = resourceCombobox(sectionTitle, rowIndex);
        combobox.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        if (!combobox.isEnabled()) {
            throw new IllegalStateException(
                    "Resource combobox disabled in «" + sectionTitle + "» row " + rowIndex);
        }
        combobox.click();

        String term = autocompleteSearchTerm(resourceName);
        Locator searchInput = page.getByPlaceholder(SEARCH_PLACEHOLDER);
        searchInput.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        // Opening a new row loads the unfiltered list. Let that request settle before typing.
        waitForComboboxOptionsSettled();
        searchInput.fill(term);

        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(resourceName.trim()))
                .first()
                .click();
        page.waitForTimeout(200);
    }

    private void fillAmountInSection(String sectionTitle, int rowIndex, String amount) {
        Locator section = sectionCard(sectionTitle);
        var identified = page.getByTestId((sectionTitle.equals(INPUT_SECTION_TITLE)
                ? "technological-map-input-row-" : "technological-map-output-row-") + rowIndex + "-amount");
        Locator amountInput = identified.count() > 0 ? identified : section.locator("input[type='number']").nth(rowIndex);
        amountInput.fill(amount);
        page.waitForTimeout(200);
    }

    private static String autocompleteSearchTerm(String resourceName) {
        return resourceName.trim();
    }
}
