package com.erp.tests.functional.resource_viewer;

import com.erp.annotations.DynamicResourceViewer;
import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceViewerInvoiceFixture;
import com.erp.models.response.PagedResourceRelocationViewerResponse;
import com.erp.models.response.ResourceRelocationViewerResponse;
import com.erp.models.response.ResourceViewerInvoiceResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.helpers.XlsxWorkbookReader;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Resource Viewer")
@Feature("CPMA-6658: invoice decomposition")
@DynamicResourceViewer
public class ResourceViewerInvoiceApiTest extends BaseFunctionalTest {
    private ResourceViewerInvoiceFixture fixture;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrangeInvoices() {
        fixture = new ResourceViewerInvoiceFixture(testContext, apiExecutor);
        fixture.arrange();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupInvoices() { if (fixture != null) fixture.cleanup(); }

    @Test
    @TestCaseId("TC-RVW-INV-API-001")
    @Description("GET invoice-numbers?query=fragment then invoices?number=exact, matching real UI lookup; unknown number is empty.")
    public void findInvoiceByNumber() {
        var before = fixture.snapshot();
        String number = fixture.getFirst().getInvoiceNumber();
        var numbers = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_INVOICE_NUMBERS_GET,
                UserRole.RESOURCE_VIEWER, Map.of("query", number.substring(0, number.length() - 1), "limit", 50));
        assertThat(numbers.statusCode()).isEqualTo(200);
        assertThat(numbers.jsonPath().getList("", String.class)).contains(number).doesNotHaveDuplicates();
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_INVOICES_GET,
                UserRole.RESOURCE_VIEWER, Map.of("number", number));
        assertThat(response.statusCode()).isEqualTo(200);
        var invoices = response.jsonPath().getList("", ResourceViewerInvoiceResponse.class);
        assertThat(invoices).filteredOn(i -> fixture.getFirst().getId().equals(i.getRelocationId()))
                .singleElement().satisfies(i -> {
                    assertThat(i.getInvoiceNumber()).isEqualTo(number);
                    assertThat(i.getSender().getId()).isEqualTo(fixture.getSender().getId());
                    assertThat(i.getRecipient().getId()).isEqualTo(fixture.getRecipient().getId());
                    assertThat(i.getState()).isEqualTo("CREATED");
                });
        var missing = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_INVOICES_GET,
                UserRole.RESOURCE_VIEWER, Map.of("number", "missing-rvw-" + System.nanoTime()));
        assertThat(missing.statusCode()).isEqualTo(200);
        assertThat(missing.jsonPath().getList("")).isEmpty();
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-INV-API-002")
    @Description("Real viewer query resourceIds=[raw], relocationIds=[picked], then [first,second], then replay first. BOM 2:1; unpicked control excluded from journal/sums and stock unchanged.")
    public void decomposeOnlyPickedInvoicesAndIsolateCache() {
        var before = fixture.snapshot();
        assertBom(query(fixture.query(fixture.getFirst().getId())), List.of(fixture.getFirst().getId()), 4);
        assertBom(query(fixture.query(fixture.getFirst().getId(), fixture.getSecond().getId())),
                List.of(fixture.getFirst().getId(), fixture.getSecond().getId()), 10);
        assertBom(query(fixture.query(fixture.getFirst().getId())), List.of(fixture.getFirst().getId()), 4);
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-INV-API-003")
    @Description("Approved contract: relocationIds replace configured sender scope, explicit sender/receiver and period. Resource target remains required; unrelated target is not added to BOM.")
    public void invoicesOverrideRouteAndPeriodButKeepTrackingTarget() {
        var before = fixture.snapshot();
        var params = fixture.query(fixture.getFirst().getId());
        params.put("senderIds", fixture.getControlLocation().getId());
        params.put("receiverIds", fixture.getControlLocation().getId());
        params.put("start", "2000-01-01"); params.put("end", "2000-01-02");
        assertBom(query(params), List.of(fixture.getFirst().getId()), 4);
        params.put("resourceIds", List.of(fixture.getUnrelated().getId()));
        var unrelated = query(params);
        assertThat(unrelated.getContent()).isEmpty();
        assertThat(unrelated.getSums()).allSatisfy(s -> assertThat(s.getAmount()).isEqualByComparingTo(BigDecimal.ZERO));
        params.remove("resourceIds");
        assertThat(query(params).getContent()).isEmpty();
        assertThat(query(params).getSums()).isEmpty();
        params.put("categoryIds", fixture.getIngredient().getCategory().getId());
        params.put("supplier", "rvw-invoice-supplier");
        assertBom(query(params), List.of(fixture.getFirst().getId()), 4);
        params.put("supplier", "missing-invoice-supplier");
        assertThat(query(params).getContent()).isEmpty();
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-INV-API-004")
    @Description("Export sends the same resourceIds + relocationIds as journal; read XLSX cells, invoice, product and BOM amount. No unpicked control invoice.")
    public void exportContainsPickedInvoiceAndBomAmounts() {
        var before = fixture.snapshot();
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_EXPORT,
                UserRole.RESOURCE_VIEWER, fixture.query(fixture.getFirst().getId()));
        assertThat(response.statusCode()).isEqualTo(200);
        byte[] workbook = response.asByteArray();
        Allure.addAttachment("TC-RVW-INV-API-004 — picked invoice.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(workbook), ".xlsx");
        var rows = XlsxWorkbookReader.firstSheet(workbook);
        assertThat(rows).hasSize(2);
        var headers = rows.getFirst(); var row = rows.get(1);
        assertThat(row.get(headers.indexOf("Номер накладної"))).isEqualTo(fixture.getFirst().getInvoiceNumber());
        assertThat(row.get(headers.indexOf("Виріб"))).isEqualTo(fixture.getProduct().getName());
        assertThat(row.get(headers.indexOf("Складові"))).isEqualTo(fixture.getIngredient().getName());
        assertThat(new BigDecimal(row.get(headers.indexOf("Кількість")).replace(',', '.'))).isEqualByComparingTo("4");
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-INV-API-005")
    public void anonymousCannotReadInvoiceData() {
        var before = fixture.snapshot();
        for (var endpoint : List.of(ApiEndpointDefinition.RESOURCE_VIEWER_INVOICE_NUMBERS_GET,
                ApiEndpointDefinition.RESOURCE_VIEWER_INVOICES_GET,
                ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                ApiEndpointDefinition.RESOURCE_VIEWER_EXPORT)) {
            var params = fixture.query(fixture.getFirst().getId());
            params.put("query", fixture.getFirst().getInvoiceNumber());
            params.put("number", fixture.getFirst().getInvoiceNumber());
            var response = apiExecutor.executeWithQueryParams(endpoint, UserRole.ANONYMOUS, params);
            assertThat(response.statusCode()).as("Anonymous %s", endpoint).isIn(401, 403);
        }
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-INV-API-006")
    @Description("Adjacent regression after invoice mode: ordinary explicit sender+receiver still uses period and receiver guard; ordinary export contains all three own movements.")
    public void ordinaryFiltersAndExportRemainScopedAfterInvoiceSearch() {
        var before = fixture.snapshot();
        assertBom(query(fixture.query(fixture.getFirst().getId())), List.of(fixture.getFirst().getId()), 4);
        var params = fixture.query(fixture.getFirst().getId());
        params.remove("relocationIds");
        params.put("senderIds", fixture.getSender().getId());
        params.put("receiverIds", fixture.getRecipient().getId());
        assertBom(query(params), List.of(fixture.getFirst().getId(), fixture.getSecond().getId(), fixture.getControl().getId()), 12);
        var exported = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_EXPORT, UserRole.RESOURCE_VIEWER, params);
        assertThat(exported.statusCode()).isEqualTo(200);
        var rows = XlsxWorkbookReader.firstSheet(exported.asByteArray());
        assertThat(rows).hasSize(4);
        int invoiceIndex = rows.getFirst().indexOf("Номер накладної");
        assertThat(rows.subList(1, rows.size())).extracting(r -> r.get(invoiceIndex)).containsExactlyInAnyOrder(
                fixture.getFirst().getInvoiceNumber(), fixture.getSecond().getInvoiceNumber(), fixture.getControl().getInvoiceNumber());
        params.put("start", "2000-01-01"); params.put("end", "2000-01-02");
        assertThat(query(params).getContent()).isEmpty();
        params.remove("start"); params.remove("end"); params.remove("receiverIds");
        assertThat(query(params).getContent()).isEmpty();
        fixture.assertUnchanged(before);
    }

    @Step("GET invoice decomposition with the UI filter payload")
    private PagedResourceRelocationViewerResponse query(Map<String, Object> params) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                UserRole.RESOURCE_VIEWER, params);
        assertThat(response.statusCode()).isEqualTo(200);
        return response.as(PagedResourceRelocationViewerResponse.class);
    }

    private void assertBom(PagedResourceRelocationViewerResponse result, List<Long> ids, int expected) {
        assertThat(result.getContent()).extracting(ResourceRelocationViewerResponse::getRelocationId)
                .containsExactlyInAnyOrderElementsOf(ids);
        assertThat(result.getPage().getTotalElements()).isEqualTo(ids.size());
        assertThat(result.getSums()).filteredOn(s -> fixture.getIngredient().getId().equals(s.getResourceId()))
                .singleElement().satisfies(s -> assertThat(s.getAmount()).isEqualByComparingTo(BigDecimal.valueOf(expected)));
        assertThat(result.getContent()).allSatisfy(row -> {
            assertThat(row.getProduct().getId()).isEqualTo(fixture.getProduct().getId());
            assertThat(row.getIngredients()).singleElement().satisfies(part -> {
                assertThat(part.getResourceId()).isEqualTo(fixture.getIngredient().getId());
                assertThat(part.getUsage()).isEqualByComparingTo("2");
                assertThat(part.getTotallyUsage()).isEqualByComparingTo(row.getAmount().multiply(BigDecimal.valueOf(2)));
            });
        });
    }
}
