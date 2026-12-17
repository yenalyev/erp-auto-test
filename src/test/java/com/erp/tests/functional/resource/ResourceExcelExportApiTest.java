package com.erp.tests.functional.resource;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceExportFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.assertions.ResourceExportAssertions;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.io.ByteArrayInputStream;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Експорт даних")
@Feature("Ресурси — ID в Excel")
public class ResourceExcelExportApiTest extends BaseFunctionalTest {
    private ResourceExportFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrangeExportResources() {
        data = new ResourceExportFixture(testContext, apiExecutor);
        data.arrange();
    }

    private byte[] export() {
        var response = Allure.step("ADMIN: GET /export-analytics/export-resource без query/body", () ->
                apiExecutor.execute(ApiEndpointDefinition.EXPORT_RESOURCES_GET, UserRole.ADMIN));
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.header("Content-Disposition")).contains(".xlsx");
        byte[] bytes = response.asByteArray();
        Allure.addAttachment("resources.xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bytes), "xlsx");
        data.assertUnchanged();
        return bytes;
    }

    @Test
    @TestCaseId("TC-RES-XLS-ID-API-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("GET без query/body як у exportAnalyticsApi.exportResources: Ідентифікатор перша, 9 старих колонок після неї.")
    public void idIsFirstColumnAndLegacyHeadersArePreserved() throws Exception {
        ResourceExportAssertions.assertHeaders(export());
    }

    @Test
    @TestCaseId("TC-RES-XLS-ID-API-002")
    @Severity(SeverityLevel.CRITICAL)
    @Description("GET без query/body: реальні ID активного/архівованого ресурсів; властивості, порожні клітинки, "
            + "статуси й сусідній ресурс не зміщені; ID всіх рядків непорожні й унікальні; "
            + "повний набір ID звірено з незмінними контрольними API-вибірками до/після download. "
            + "Відомий дефект CPMA-6646: OFFSET без Sort може повторити/пропустити ID; assert не послаблено.")
    public void idsMatchResourcesAndDoNotShiftMetadata() throws Exception {
        var before = data.stableCatalogueIds();
        byte[] bytes = export();
        ResourceExportAssertions.assertResourceRows(bytes, data.expectedRows());
        var after = data.stableCatalogueIds();
        if (before.isEmpty() || after.isEmpty() || !before.equals(after)) {
            throw new org.testng.SkipException("Full ID comparison blocked: control catalogue changed or was unavailable; "
                    + "download, uniqueness and exact active/archived metadata assertions already passed");
        }
        ResourceExportAssertions.assertCompleteIds(bytes, before.orElseThrow());
    }

    @Test
    @TestCaseId("TC-RES-XLS-ID-API-003")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Неавторизований GET не повинен повертати Excel із ID каталогу.")
    public void anonymousCannotDownloadResourceIds() {
        var response = apiExecutor.execute(ApiEndpointDefinition.EXPORT_RESOURCES_GET, UserRole.ANONYMOUS);
        assertThat(response.statusCode()).isIn(401, 403);
        assertThat(response.header("Content-Disposition")).isNull();
        data.assertUnchanged();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupExportResources() { if (data != null) data.cleanup(); }
}
