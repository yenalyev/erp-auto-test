package com.erp.tests.functional.resource;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceInvoiceNamesFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.*;

import static com.erp.fixtures.ResourceInvoiceNamesFixture.ids;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Master Data")
@Feature("Ресурси — назви з накладних")
public class ResourceInvoiceNamesApiTest extends BaseFunctionalTest {
    private ResourceInvoiceNamesFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareInvoiceNames() {
        data = new ResourceInvoiceNamesFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupInvoiceNames() { if (data != null) data.cleanup(); }

    @Test
    @TestCaseId("TC-RES-INAMES-API-001")
    @Description("Клієнт GET /resources: name, isActive, page, size. Пошук за назвою або ACCOUNTING externalName, без дублів від двох aliases; FLIGHT не є назвою накладної.")
    public void globalSearchReturnsCanonicalAndAccountingMatches() {
        for (String term : List.of(data.aliasTerm, data.aliasTerm.toLowerCase(Locale.ROOT), data.aliasTerm.toUpperCase(Locale.ROOT))) {
            var response = data.list(null, term, 0, 20);
            assertThat(ids(response)).containsExactlyInAnyOrder(data.aliasOnly.getId(), data.hidden.getId());
            assertThat(response.jsonPath().getInt("page.totalElements")).isEqualTo(2);
            List<Map<String, Object>> rows = response.jsonPath().getList("content");
            var row = rows.stream().filter(r -> ((Number) r.get("id")).longValue() == data.aliasOnly.getId()).findFirst().orElseThrow();
            @SuppressWarnings("unchecked") var aliases = (List<Map<String, Object>>) row.get("accountingReconciliations");
            assertThat(aliases).as("ACCOUNTING aliases are a JSON array").isNotNull();
            assertThat(aliases).extracting(a -> a.get("externalName")).containsExactlyInAnyOrderElementsOf(data.aliases);
        }
        assertThat(ids(data.list(null, data.bothTerm, 0, 20))).containsExactly(data.both.getId());
        assertThat(ids(data.list(null, data.plain.getName(), 0, 20))).containsExactly(data.plain.getId());
        assertThat(ids(data.list(null, data.flightTerm, 0, 20))).isEmpty();
        assertThat(ids(data.list(null, data.marker + "-missing", 0, 20))).isEmpty();
        data.assertUnchanged();
    }

    @Test
    @TestCaseId("TC-RES-INAMES-API-002")
    @Description("Native query обмеженої локації: name=ACCOUNTING alias, size=1. Недоступний ресурс з таким самим alias не потрапляє у content/count; контрольна локація порожня.")
    public void scopedSearchPreservesVisibilityAndPagination() {
        var first = data.list(data.restricted.getId(), data.aliasTerm.toLowerCase(Locale.ROOT), 0, 1);
        assertThat(ids(first)).containsExactly(data.aliasOnly.getId());
        assertThat(first.jsonPath().getInt("page.totalElements")).isEqualTo(1);
        assertThat(first.jsonPath().getInt("page.totalPages")).isEqualTo(1);
        assertThat(ids(data.list(data.restricted.getId(), data.aliasTerm, 1, 1))).isEmpty();
        assertThat(ids(data.list(data.control.getId(), data.aliasTerm, 0, 10))).isEmpty();
        assertThat(ids(data.list(data.restricted.getId(), data.bothTerm, 0, 10))).containsExactly(data.both.getId());
        assertThat(ids(data.list(data.restricted.getId(), data.plain.getName(), 0, 10))).containsExactly(data.plain.getId());
        assertThat(ids(data.list(data.restricted.getId(), data.flightTerm, 0, 10))).isEmpty();
        data.assertUnchanged();
    }

    @Test
    @TestCaseId("TC-RES-INAMES-API-003")
    @Severity(SeverityLevel.CRITICAL)
    public void anonymousCannotReadInvoiceAliases() {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_GET_ALL,
                UserRole.ANONYMOUS, Map.of("name", data.aliasTerm));
        assertThat(response.statusCode()).isIn(401, 403);
        assertThat(response.asString()).doesNotContain(data.aliases.getFirst(), data.aliasOnly.getName());
        data.assertUnchanged();
    }
}
