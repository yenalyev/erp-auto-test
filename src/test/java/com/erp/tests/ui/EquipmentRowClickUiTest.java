package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentCommentFixture;
import com.erp.pages.EquipmentListPage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment")
@Feature("CPMA-1261 — Клікабельні рядки обладнання")
public class EquipmentRowClickUiTest extends BaseUITest {

    private EquipmentCommentFixture fixture;
    private Long kitId;

    @BeforeMethod(alwaysRun = true)
    public void prepareEquipmentWorkspace() {
        kitId = null;
        fixture = new EquipmentCommentFixture(testContext, apiExecutor);
        fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.source);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupEquipmentWorkspace() {
        try {
            if (kitId != null) {
                Allure.step("Розкомплектувати створений комплект і підтвердити його списання через GET", () -> {
                    var response = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_KIT_UNGROUP, UserRole.ADMIN,
                            Map.of("comment", fixture.marker + " cleanup", "resources", List.of()), kitId);
                    assertThat(response.statusCode()).isEqualTo(200);
                    var saved = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_KIT_GET_BY_ID,
                            UserRole.ADMIN, null, kitId);
                    assertThat(saved.statusCode()).isEqualTo(200);
                    assertThat(saved.jsonPath().getString("status")).isEqualTo("RETIRED");
                    Allure.addAttachment("Списаний комплект", "id=" + kitId + "; status=RETIRED");
                });
            }
        } finally {
            if (fixture != null) {
                fixture.cleanup();
            }
        }
    }

    @Test(groups = "equipment-row-click")
    @TestCaseId("TC-EQU-ROW-UI-001")
    @Description("Два окремі рядки. Клік по звичайній клітинці інвентарного номера відкриває картку вибраної одиниці з її номером. Після закриття можна відкрити сусідній рядок.")
    public void singleRowsOpenTheirOwnDetailsFromInventoryCells() {
        var first = fixture.create("single-first");
        var second = fixture.create("single-second");
        var firstBefore = fixture.item(first.getId());
        var secondBefore = fixture.item(second.getId());
        var firstHistory = fixture.history(first.getId());
        var secondHistory = fixture.history(second.getId());
        var list = openMatchingRows();

        Allure.step("Відкрити й закрити картку кожної одиниці кліком по клітинці інвентарного номера", () -> {
            assertThat(list.groupNameLabel(first.getName())).isVisible();
            assertThat(list.groupNameLabel(second.getName())).isVisible();
            list.attachScreenshot("TC-EQU-ROW-UI-001 — два окремі рядки");
            for (var unit : List.of(first, second)) {
                list.groupInventoryCell(unit.getName(), unit.getInventoryNumber()).click();
                assertDetailsInventoryNumber(unit.getInventoryNumber());
                list.attachScreenshot("TC-EQU-ROW-UI-001 — картка " + unit.getInventoryNumber());
                closeDetails();
            }
        });

        Allure.step("Перечитати обидві одиниці й перевірити, що перегляд їх не змінив", () -> {
            assertThat(fixture.item(first.getId())).isEqualTo(firstBefore);
            assertThat(fixture.item(second.getId())).isEqualTo(secondBefore);
            assertThat(fixture.history(first.getId())).containsExactlyInAnyOrderElementsOf(firstHistory);
            assertThat(fixture.history(second.getId())).containsExactlyInAnyOrderElementsOf(secondHistory);
        });
    }

    @Test(groups = "equipment-row-click")
    @TestCaseId("TC-EQU-ROW-UI-002")
    @Description("Клік по назві групи з двома одиницями розгортає і згортає групу. Клік по звичайній клітинці статусу внутрішнього рядка відкриває картку відповідної одиниці.")
    public void groupRowTogglesAndChildStatusCellOpensSelectedUnit() {
        var first = fixture.create("grouped");
        var second = fixture.create("grouped");
        var list = openMatchingRows();
        var groupLabel = list.groupNameLabel(first.getName());
        var firstRow = list.expandedUnitRow(first.getName(), first.getInventoryNumber());
        var secondRow = list.expandedUnitRow(first.getName(), second.getInventoryNumber());

        Allure.step("Розгорнути і згорнути групу кліком по назві групового рядка", () -> {
            assertThat(firstRow).isHidden();
            assertThat(secondRow).isHidden();
            list.attachScreenshot("TC-EQU-ROW-UI-002 — згорнута група");
            groupLabel.click();
            assertThat(firstRow).isVisible();
            assertThat(secondRow).isVisible();
            assertThat(detailsDialog()).isHidden();
            list.attachScreenshot("TC-EQU-ROW-UI-002 — розгорнута група з двома одиницями");
            groupLabel.click();
            assertThat(firstRow).isHidden();
            assertThat(secondRow).isHidden();
            groupLabel.click();
        });

        Allure.step("Відкрити картку другої одиниці кліком по її статусу", () -> {
            issuedStatusCell(secondRow).click();
            assertDetailsInventoryNumber(second.getInventoryNumber());
            list.attachScreenshot("TC-EQU-ROW-UI-002 — картка другої одиниці");
            closeDetails();
        });
    }

    @Test(groups = "equipment-row-click")
    @TestCaseId("TC-EQU-ROW-UI-003")
    @Description("Прапорці вибору окремого та вкладеного рядків перемикають вибір без відкриття картки. Штатна кнопка розгортання зберігає дію.")
    public void selectionAndExpandControlsKeepTheirOwnActions() {
        var single = fixture.create("single");
        var grouped = fixture.create("grouped");
        fixture.create("grouped");
        var list = openMatchingRows();

        Allure.step("Перемкнути прапорець окремого рядка без відкриття картки", () -> {
            assertSelectionDoesNotOpenDetails(list.groupSelection(single.getName()));
        });

        Allure.step("Розгорнути групу кнопкою і перемкнути прапорець вкладеного рядка", () -> {
            list.expandGroup(grouped.getName());
            assertThat(detailsDialog()).isHidden();
            var row = list.expandedUnitRow(grouped.getName(), grouped.getInventoryNumber());
            var checkbox = row.getByRole(AriaRole.CHECKBOX, new Locator.GetByRoleOptions().setName("Вибрати"));
            assertSelectionDoesNotOpenDetails(checkbox);
            assertThat(row).isVisible();
            list.attachScreenshot("TC-EQU-ROW-UI-003 — група розгорнута, картка закрита");
        });
    }

    @Test(groups = "equipment-row-click")
    @TestCaseId("TC-EQU-ROW-UI-004")
    @Description("Клік по груповому рядку з одним комплектом розгортає групу. Клік по звичайній клітинці статусу комплекту відкриває картку з його номером і складом.")
    public void kitGroupRowExpandsAndChildStatusCellOpensKitDetails() {
        var part = fixture.create("part");
        String name = fixture.marker + " kit";
        String inventoryNumber = "KIT-" + fixture.marker;
        Allure.step("Підготувати комплект без шаблону з однією власною складовою", () -> {
            var created = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_KIT_CREATE, UserRole.ADMIN,
                    Map.of("storageId", fixture.source, "name", name, "inventoryNumber", inventoryNumber,
                            "parts", List.of(Map.of("equipmentId", part.getId())), "resources", List.of(),
                            "provider", "GOVERNMENT"));
            assertThat(created.statusCode()).isEqualTo(201);
            kitId = created.jsonPath().getLong("id");
            assertThat(kitId).isNotNull();
        });
        var list = openMatchingRows();
        var kitRow = list.expandedUnitRow(name, inventoryNumber);

        Allure.step("Розгорнути групу комплектів і відкрити картку кліком по статусу комплекту", () -> {
            assertThat(kitRow).isHidden();
            list.groupNameLabel(name).click();
            assertThat(kitRow).isVisible();
            assertThat(detailsDialog()).isHidden();
            list.attachScreenshot("TC-EQU-ROW-UI-004 — розгорнута група комплекту");
            issuedStatusCell(kitRow).click();
            assertDetailsInventoryNumber(inventoryNumber);
            var section = detailsDialog().getByTestId("equipment-kit-section");
            assertThat(section).containsText("Склад комплекту");
            assertThat(section).containsText(part.getName());
            list.attachScreenshot("TC-EQU-ROW-UI-004 — картка комплекту зі складом");
            closeDetails();
        });
    }

    private EquipmentListPage openMatchingRows() {
        return new EquipmentListPage(page).openForStorage(fixture.source).filterBySearch(fixture.marker);
    }

    private Locator detailsDialog() {
        return page.getByRole(AriaRole.DIALOG);
    }

    private Locator issuedStatusCell(Locator row) {
        return row.getByRole(AriaRole.CELL, new Locator.GetByRoleOptions().setName("Видано").setExact(true));
    }

    private void assertDetailsInventoryNumber(String inventoryNumber) {
        var dialog = detailsDialog();
        assertThat(dialog).isVisible();
        assertThat(dialog.getByText(inventoryNumber, new Locator.GetByTextOptions().setExact(true)))
                .isVisible();
    }

    private void closeDetails() {
        page.keyboard().press("Escape");
        assertThat(detailsDialog()).isHidden();
    }

    private void assertSelectionDoesNotOpenDetails(Locator checkbox) {
        checkbox.click();
        assertThat(checkbox).isChecked();
        assertThat(detailsDialog()).isHidden();
        checkbox.click();
        assertThat(checkbox).not().isChecked();
        assertThat(detailsDialog()).isHidden();
    }
}
