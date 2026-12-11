package com.erp.pages;

import com.erp.models.response.ResourceResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.assertions.LocatorAssertions;
import io.qameta.allure.Step;
import io.qameta.allure.Allure;
import java.util.Arrays;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TechMapGraphPage extends BasePage {
    public TechMapGraphPage(Page page) { super(page); }
    public Locator dialog() { return page.getByTestId("tech-map-graph-dialog"); }
    public Locator nodes() { return dialog().locator(".react-flow__node"); }
    public Locator resourceNodes() { return dialog().locator(".react-flow__node-resource"); }
    public Locator edges() { return dialog().locator(".react-flow__edge"); }

    @Step("Відкрити граф техкарти {map.name} з її рядка у списку")
    public TechMapGraphPage openGraphFromList(TechnologicalMapResponse map, long storageId) {
        new TechnologicalMapsListPage(page).openForStorage(storageId).filterByName(map.getName());
        var row = page.locator("table tbody tr").filter(new Locator.FilterOptions()
                .setHas(page.getByText(map.getName(), new Page.GetByTextOptions().setExact(true))));
        assertThat(row).isVisible();
        row.getByTestId("tech-map-graph-open-" + map.getId()).click();
        assertThat(dialog()).isVisible();
        assertThat(dialog().getByRole(AriaRole.HEADING)).hasText(map.getName());
        assertThat(nodes().first()).isVisible();
        return this;
    }

    @Step("Перевірити вузол {resource.name} і норму {amount}")
    public void assertResourceAmount(String nodeId, ResourceResponse resource, String amount) {
        var node = resourceNodes().and(dialog().locator("[data-id='" + nodeId + "']"));
        assertThat(node).isVisible();
        assertThat(node.locator("[title]")).hasText(resource.getName());
        assertThat(node.getByText(amount + " " + resource.getUnit().getShortName(),
                new Locator.GetByTextOptions().setExact(true))).isVisible();
    }

    @Step("Звірити, що легенда не перекриває назви вихідних виробів")
    public void assertOutputLabelsClearOfLegend(TechnologicalMapResponse map) {
        var legend = dialog().locator(".react-flow__panel");
        assertThat(legend).isVisible();
        var legendBounds = legend.boundingBox();
        java.util.List<String> obscured = new java.util.ArrayList<>();
        for (var output : map.getOutput()) {
            var label = resourceNodes().and(dialog().locator("[data-id='" + output.getResource().getId() + "']"))
                    .locator("[title]");
            assertThat(label).isVisible();
            var bounds = label.boundingBox();
            if (bounds.x < legendBounds.x + legendBounds.width && bounds.x + bounds.width > legendBounds.x
                    && bounds.y < legendBounds.y + legendBounds.height && bounds.y + bounds.height > legendBounds.y) {
                obscured.add(output.getResource().getName());
            }
        }
        Allure.addAttachment("Виходи, назви яких перекриває легенда", obscured.toString());
        org.assertj.core.api.Assertions.assertThat(obscured).as("Output labels obscured by the graph legend").isEmpty();
    }

    @Step("Знайти карту {map.name}, відкрити історію версій і граф")
    public TechMapGraphPage openVersionsGraphFromList(TechnologicalMapResponse map, long storageId) {
        new TechnologicalMapsListPage(page).openForStorage(storageId).filterByName(map.getName());
        var row = page.locator("table tbody tr").filter(new Locator.FilterOptions()
                .setHas(page.getByText(map.getName(), new Page.GetByTextOptions().setExact(true))));
        assertThat(row).isVisible();
        attachScreenshot("TC-TM-GRAPH-UI-004 — карта у списку");
        row.locator("a[href$='/versions/" + map.getGroupId() + "']").click();
        assertThat(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions()
                .setName(java.util.regex.Pattern.compile("Історія версій:")))).isVisible();
        attachScreenshot("TC-TM-GRAPH-UI-004 — історія версій");
        page.getByTestId("tech-map-graph-open-" + map.getId()).click();
        assertThat(dialog()).isVisible();
        assertThat(dialog().getByRole(AriaRole.HEADING)).hasText(map.getName());
        assertThat(nodes().first()).isVisible();
        return this;
    }

    @Step("Зберегти фактичні вузли й ребра графа")
    public void attachStructure(String label) {
        Allure.addAttachment(label + " — nodes", "text/plain", nodes().evaluateAll(
                "nodes => JSON.stringify(nodes.map(n => ({id:n.dataset.id,text:n.innerText})), null, 2)").toString());
        Allure.addAttachment(label + " — edges", "text/plain", edges().evaluateAll(
                "edges => JSON.stringify(edges.map(e => e.dataset.id), null, 2)").toString());
    }

    @Step("Перевірити видиму рамку вузла {resource.name} за кольором легенди")
    public void assertAlternativeBorder(String rootPath, ResourceResponse resource, java.util.List<Integer> groupColor,
                                        boolean alternative) {
        // Resource IDs in the React Flow path distinguish the same resource in different branches.
        var node = dialog().locator(".react-flow__node[data-id='" + rootPath + "']");
        assertThat(node).isVisible();
        // The default star is a separate span; compare the exact resource text independently.
        var label = node.locator(":scope > div").evaluate("""
                element => Array.from(element.childNodes).filter(n => n.nodeType === Node.TEXT_NODE)
                    .map(n => n.textContent).join('').trim()
                """);
        org.assertj.core.api.Assertions.assertThat(label).isEqualTo(resource.getName());
        var borders = (java.util.List<?>) node.locator(":scope > div").evaluate("""
                element => {
                  const style = getComputedStyle(element);
                  const canvas = document.createElement('canvas');
                  canvas.width = canvas.height = 1;
                  const context = canvas.getContext('2d', {willReadFrequently: true});
                  return ['Top', 'Right', 'Bottom', 'Left'].map(side => {
                    const color = style['border' + side + 'Color'];
                    context.clearRect(0, 0, 1, 1);
                    context.fillStyle = color;
                    context.fillRect(0, 0, 1, 1);
                    const rgba = Array.from(context.getImageData(0, 0, 1, 1).data);
                    return {side, color, rgba, width: style['border' + side + 'Width'],
                      style: style['border' + side + 'Style']};
                  });
                }
                """);
        Allure.addAttachment("Border " + rootPath + " — " + resource.getName(), borders.toString());
        for (Object value : borders) {
            var border = (java.util.Map<?, ?>) value;
            org.assertj.core.api.Assertions.assertThat(border.get("width")).isNotEqualTo("0px");
            org.assertj.core.api.Assertions.assertThat(border.get("style")).isEqualTo("solid");
            var rgba = ((java.util.List<?>) border.get("rgba")).stream()
                    .map(channel -> ((Number) channel).intValue()).toList();
            if (alternative) {
                org.assertj.core.api.Assertions.assertThat(rgba)
                        .as("%s matches group legend, computed=%s", border.get("side"), border.get("color"))
                        .isEqualTo(groupColor);
            } else {
                org.assertj.core.api.Assertions.assertThat(rgba)
                        .as("Ordinary node must keep its own border")
                        .isNotEqualTo(groupColor);
            }
        }
    }

    @Step("Прочитати видимий колір групи {groupName} у легенді")
    public java.util.List<Integer> legendColor(String groupName) {
        var item = dialog().locator(".react-flow__panel").getByText(groupName,
                new Locator.GetByTextOptions().setExact(true));
        assertThat(item).isVisible();
        var swatch = item.locator(":scope > span");
        assertThat(swatch).isVisible();
        var color = (java.util.List<?>) swatch.evaluate("""
                element => {
                  const canvas = document.createElement('canvas'); canvas.width = canvas.height = 1;
                  const ctx = canvas.getContext('2d', {willReadFrequently: true});
                  ctx.fillStyle = getComputedStyle(element).backgroundColor; ctx.fillRect(0, 0, 1, 1);
                  return Array.from(ctx.getImageData(0, 0, 1, 1).data);
                }
                """);
        var rgba = color.stream().map(channel -> ((Number) channel).intValue()).toList();
        org.assertj.core.api.Assertions.assertThat(rgba.get(3)).isEqualTo(255);
        Allure.addAttachment("Legend " + groupName, rgba.toString());
        return rgba;
    }

    public void assertDefaultMarker(String rootPath, boolean primary) {
        var marker = dialog().locator(".react-flow__node[data-id='" + rootPath + "']")
                .getByText("*", new Locator.GetByTextOptions().setExact(true));
        if (primary) assertThat(marker).isVisible();
        else assertThat(marker).hasCount(0);
    }

    @Step("В історії версій відкрити граф карти {map.name}")
    public TechMapGraphPage openVersionsGraph(TechnologicalMapResponse map) {
        new TechMapPdfPage(page).open(map.getGroupId());
        page.getByTestId("tech-map-graph-open-" + map.getId()).click();
        assertThat(dialog()).isVisible();
        assertThat(dialog().getByRole(AriaRole.HEADING)).hasText(map.getName());
        assertThat(nodes().first()).isVisible();
        return this;
    }

    @Step("Перевірити точний набір видимих вузлів дерева")
    public void assertNodes(ResourceResponse... resources) {
        assertThat(resourceNodes().locator("[title]")).hasText(
                Arrays.stream(resources).map(ResourceResponse::getName).toArray(String[]::new),
                new LocatorAssertions.HasTextOptions().setUseInnerText(true));
    }

    /** React Flow exposes the semantic path in data-id; no geometry or utility-class selectors. */
    public void assertEdge(String source, String target) {
        assertThat(dialog().locator(".react-flow__edge[data-id='" + source + "->" + target + "']"))
                .hasCount(1);
    }

    public void close() {
        dialog().getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Close")).click();
        assertThat(dialog()).hasCount(0);
    }
}
