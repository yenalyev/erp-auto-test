package com.erp.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;
import java.util.List;
import java.util.Map;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** CPMA-5854: real selection and dialog actions, with stable SUT test IDs. */
public class EquipmentBulkEditDialog extends BasePage {
    public EquipmentBulkEditDialog(Page page) { super(page); }
    public Locator trigger() { return page.getByTestId("equipment-edit-selected"); }
    public Locator root() { return page.getByTestId("equipment-bulk-provider-dialog"); }
    public Locator submit() { return page.getByTestId("equipment-bulk-provider-submit"); }
    public Locator toggle() { return page.getByTestId("equipment-bulk-provider-toggle-list"); }
    public Locator badge(String provider) { return page.getByTestId("equipment-bulk-provider-" + provider.toLowerCase()); }
    @Step("Перевірити горизонтальні межі модалки: {state}")
    @SuppressWarnings("unchecked")
    public void assertHorizontalBounds(SoftAssertions softly, String state) {
        // Dialog opening animates its transform. Compare one settled DOM snapshot,
        // rather than boxes read in different animation frames.
        root().evaluate("""
                async e => {
                    await Promise.all(e.getAnimations({subtree: true})
                        .filter(a => a.effect.getComputedTiming().iterations !== Infinity)
                        .map(a => a.finished.catch(() => {})));
                }
                """);
        Map<String, Object> snapshot = (Map<String, Object>) root().evaluate("""
                e => {
                    const modal = e.getBoundingClientRect();
                    const elements = [...e.querySelectorAll('ul, li, li span, [role=radiogroup], [role=radio], button')]
                        .map(el => {
                            const box = el.getBoundingClientRect();
                            return {label: el.tagName + ':' + (el.dataset.testid || el.getAttribute('role') || el.textContent.trim().slice(0, 40)),
                                left: box.left, right: box.right, width: box.width, height: box.height};
                        }).filter(box => box.width > 0 && box.height > 0);
                    return {left: modal.left, right: modal.right, clientWidth: e.clientWidth,
                        scrollWidth: e.scrollWidth, elements};
                }
                """);
        double left = ((Number) snapshot.get("left")).doubleValue();
        double right = ((Number) snapshot.get("right")).doubleValue();
        var evidence = new StringBuilder("state=" + state + ", viewport=" + page.viewportSize().width
                + "x" + page.viewportSize().height + ", modalLeft=" + left + ", modalRight=" + right);
        for (var element : (List<Map<String, Object>>) snapshot.get("elements")) {
            String label = (String) element.get("label");
            double elementLeft = ((Number) element.get("left")).doubleValue();
            double elementRight = ((Number) element.get("right")).doubleValue();
            evidence.append("\n").append(label).append(": left=").append(elementLeft)
                    .append(", right=").append(elementRight);
            softly.assertThat(elementLeft).as("%s / %s: ліва межа", state, label).isGreaterThanOrEqualTo(left);
            softly.assertThat(elementRight).as("%s / %s: права межа", state, label).isLessThanOrEqualTo(right);
        }
        double clientWidth = ((Number) snapshot.get("clientWidth")).doubleValue();
        double scrollWidth = ((Number) snapshot.get("scrollWidth")).doubleValue();
        evidence.append("\nmodalClientWidth=").append(clientWidth).append(", modalScrollWidth=").append(scrollWidth);
        softly.assertThat(scrollWidth).as("%s: модалка без горизонтального переповнення", state).isLessThanOrEqualTo(clientWidth);
        Allure.addAttachment("TC-EQU-BULK-UI-001 — horizontal bounds — " + state, evidence.toString());
    }
    public EquipmentBulkEditDialog open() {
        trigger().click(); assertThat(root()).isVisible();
        assertThat(root().getByRole(AriaRole.HEADING)).hasText("Редагування виділеного майна");
        return this;
    }
    public void cancel() {
        page.getByTestId("equipment-bulk-provider-cancel").click(); assertThat(root()).isHidden();
    }
}
