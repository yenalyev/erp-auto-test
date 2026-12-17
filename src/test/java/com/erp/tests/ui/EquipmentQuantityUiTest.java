package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentQuantityFixture;
import com.erp.models.response.EquipmentSimpleResponse;
import com.erp.pages.EquipmentCreatePage;
import com.erp.pages.EquipmentListPage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@Epic("Equipment")
@Feature("REQ-EQU-002 — Кількість обладнання")
public class EquipmentQuantityUiTest extends BaseUITest {
    private static final String QUANTITY_HINT = "Доступно при внесенні без серійного номера";
    private EquipmentQuantityFixture fixture;

    @BeforeClass(alwaysRun = true)
    public void prepareQuantityWorkspace() {
        fixture = new EquipmentQuantityFixture(testContext, apiExecutor);
        fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.targetId);
    }

    @AfterClass(alwaysRun = true)
    public void cleanQuantityWorkspace() {
        if (fixture != null) {
            fixture.cleanup();
        }
    }

    private EquipmentCreatePage openForm() {
        return Allure.step("Відкрити форму нового обладнання у власній локації",
                () -> new EquipmentCreatePage(page).openForStorage(null));
    }

    @Test
    @TestCaseId("TC-EQU-QTY-UI-001")
    public void defaultsToOneAndIsDisabledBesideSerialNumber() {
        var form = openForm();
        form.attachScreenshot("TC-EQU-QTY-UI-001 — початковий стан форми");
        assertThat(form.quantityLabel(0)).isVisible();
        assertThat(form.serialNumber(0)).isVisible();
        assertThat(form.quantity(0)).isDisabled();
        assertThat(form.quantity(0)).hasAttribute("type", "number");
        assertThat(form.quantity(0)).hasValue("1");
        var serial = form.serialNumber(0).boundingBox();
        var quantity = form.quantity(0).boundingBox();
        assertThat(quantity.x).isGreaterThan(serial.x);
        assertThat(Math.abs(quantity.y - serial.y)).isLessThan(Math.max(quantity.height, serial.height));
    }

    @Test
    @TestCaseId("TC-EQU-QTY-UI-002")
    public void showsAvailabilityTooltipFromInfoIcon() {
        var form = openForm();
        assertThat(form.quantity(0)).isDisabled();
        Locator info = form.quantityInfo(0);
        if (!info.isVisible()) {
            form.quantity(0).locator("xpath=..").hover();
            assertThat(form.tooltip(QUANTITY_HINT)).isVisible();
            form.attachScreenshot("TC-EQU-QTY-UI-002 — тултіп на полі «Кількість»");
        }
        assertThat(info).isVisible();
        info.hover();
        assertThat(form.tooltip(QUANTITY_HINT)).isVisible();
        form.attachScreenshot("TC-EQU-QTY-UI-002 — тултіп інфозначка");
    }

    @Test
    @TestCaseId("TC-EQU-QTY-UI-003")
    public void enablesCountWithoutSerialAndEnforcesMinimum() {
        var form = openForm().ensureSupplier(fixture.supplierName)
                .fillItem(0, fixture.marker + "-boundary", fixture.marker).selectProvider(0, "МОУ");
        var quantity = form.quantity(0);
        assertThat(quantity).isEnabled();
        assertThat(quantity).hasAttribute("min", "1");
        assertThat(quantity).hasValue("1");
        assertThat(form.inventoryNumber(0)).isEnabled();
        assertThat(form.saveButton(1)).isEnabled();
        for (String value : List.of("0", "-1")) {
            Allure.step("Ввести кількість " + value + " і залишити поле", () -> {
                quantity.fill(value);
                assertThat(quantity.evaluate("input => input.validity.rangeUnderflow")).isEqualTo(true);
                form.attachScreenshot("TC-EQU-QTY-UI-003 — кількість " + value);
                assertThatThrownBy(() -> page.waitForRequest(
                        request -> "POST".equals(request.method())
                                && request.url().endsWith(ApiEndpointDefinition.EQUIPMENT_POST_RECEIPTS.getPath()),
                        new Page.WaitForRequestOptions().setTimeout(1000),
                        () -> quantity.press("Enter"))).isInstanceOf(TimeoutError.class);
                assertThat(quantity).hasValue(value);
                quantity.press("Tab");
                assertThat(quantity).hasValue("1");
                assertThat(form.saveButton(1)).isEnabled();
            });
        }
        quantity.fill("2");
        form.setNoSerial(0, false);
        assertThat(quantity).isDisabled();
        assertThat(quantity).hasValue("1");
        assertThat(form.inventoryNumber(0)).isEnabled();
    }

    @Test
    @TestCaseId("TC-EQU-QTY-UI-004")
    public void savesQuantityAndSerialCardsInTheSameReceipt() {
        String batchName = fixture.marker + "-ui-batch";
        String singleName = fixture.marker + "-ui-serial";
        String manual = "INV-" + fixture.marker;
        String serial = "SN-" + fixture.marker;
        var before = fixture.stock(fixture.targetId);
        var control = fixture.stock(fixture.controlId);
        var form = openForm().ensureSupplier(fixture.supplierName).fillItem(0, batchName, fixture.marker)
                .selectProvider(0, "МОУ");
        form.inventoryNumber(0).fill("CLEARED-" + fixture.marker);
        form.quantity(0).fill("3");
        assertThat(form.inventoryNumber(0)).isDisabled();
        assertThat(form.inventoryNumber(0)).hasValue("");
        form.inventoryNumber(0).locator("xpath=..").hover();
        assertThat(page.getByRole(com.microsoft.playwright.options.AriaRole.TOOLTIP,
                new Page.GetByRoleOptions().setName(Pattern.compile("інвентарні.*автоматично")))).isVisible();
        form.attachScreenshot("TC-EQU-QTY-UI-004 — заблокований інвентарний номер і тултіп");

        form.addAnotherItem().fillItemDetails(1, singleName, fixture.marker);
        form.selectProvider(1, "МОУ");
        form.serialNumber(1).fill(serial);
        form.inventoryNumber(1).fill(manual);
        assertThat(form.quantity(1)).isDisabled();
        assertThat(form.quantity(1)).hasValue("1");
        form.attachScreenshot("TC-EQU-QTY-UI-004 — три копії та одна серійна одиниця");

        Allure.step("Зберегти обидві позиції з форми", () -> {
            String createPath = ApiEndpointDefinition.EQUIPMENT_POST_RECEIPTS.getPath();
            var created = page.waitForResponse(
                    r -> r.url().endsWith(createPath) && "POST".equals(r.request().method()),
                    () -> form.saveButton(2).click());
            assertThat(created.status()).as(created.text()).isBetween(200, 299);
            page.waitForURL(url -> url.endsWith("/equipment"));
            new EquipmentListPage(page).waitForLoaded()
                    .attachScreenshot("TC-EQU-QTY-UI-004 — журнал після створення");
        });

        var after = fixture.stock(fixture.targetId);
        assertThat(after).containsAll(before).hasSize(before.size() + 4);
        var added = after.stream().filter(item -> !before.contains(item)).toList();
        var batch = added.stream().filter(item -> batchName.equals(item.getName())).toList();
        assertThat(batch).hasSize(3).allSatisfy(item -> {
            assertThat(item.getSerialNumber()).isNullOrEmpty();
            assertThat(item.getCategory().getId()).isEqualTo(fixture.categoryId);
            assertThat(item.getInventoryNumber()).doesNotStartWith("CLEARED-").isNotBlank();
        });
        assertThat(added).extracting(EquipmentSimpleResponse::getInventoryNumber).doesNotHaveDuplicates();
        assertThat(added).filteredOn(item -> singleName.equals(item.getName())).singleElement()
                .satisfies(item -> {
                    assertThat(item.getSerialNumber()).isEqualTo(serial);
                    assertThat(item.getInventoryNumber()).isEqualTo(manual);
                });
        assertThat(fixture.receipts(fixture.targetId)).singleElement().satisfies(receipt -> {
            assertThat(receipt.getSender().getId()).isEqualTo(fixture.supplierId);
            assertThat(receipt.getEquipmentItems()).extracting(EquipmentSimpleResponse::getId)
                    .containsExactlyInAnyOrderElementsOf(added.stream().map(EquipmentSimpleResponse::getId).toList());
        });
        assertThat(fixture.stock(fixture.controlId)).containsExactlyElementsOf(control);
    }
}
