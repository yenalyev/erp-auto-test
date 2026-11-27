package com.erp.tests.functional.analytics;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.RemainderExportFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.assertions.RemainderExportAssertions;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.RemainderExportParents;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.ByteArrayInputStream;

import static com.erp.api.endpoints.ApiEndpointDefinition.EXPORT_REMAINDER_GET;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Експорт даних")
@Feature("Залишки — тип локації та приналежність")
@Severity(SeverityLevel.CRITICAL)
public class RemainderExportColumnsApiTest extends BaseFunctionalTest {
    private RemainderExportFixture data;

    @Test
    @TestCaseId("TC-REM-COL-API-001")
    @Description("Як exportAnalyticsApi.exportRemainders: GET /export-analytics/export-remainder без query. "
            + "Аркуш Залишок зберігає старі колонки й містить рівно по одному заголовку Тип локації та Приналежність.")
    public void globalExportContainsNewAndLegacyHeaders() {
        RemainderExportAssertions.rows(export());
    }

    @Test
    @TestCaseId("TC-REM-COL-API-002")
    @Description("Глобальний GET без storageId, як UI. Той самий унікальний ресурс на трьох власних локаціях "
            + "LOCATION/FLY_POINT/CREW. Кожен рядок має відповідний підпис kind, окрему кількість 2.25/3.25/4.25, "
            + "одиницю та категорію. Наявність тексту десь у ZIP не вважається перевіркою рядка.")
    public void eachKindIsExportedOnItsOwnStockRow() {
        data = new RemainderExportFixture(testContext, apiExecutor);
        data.addKinds(ConfigProvider.getPrimaryTestLocationId(), null);
        RemainderExportAssertions.assertMatches(export(), data.expected());
    }

    @Test
    @TestCaseId("TC-REM-COL-API-003")
    @Description("Повна матриця 3 kind × 4 приналежності, той самий ресурс, 12 різних кількостей. "
            + "Parent визначено незалежно read-only з business_unit_filter і cukrarnia_storage; "
            + "Після першого експорту переносимо власну LOCATION із ПМ до СБС "
            + "і повторюємо той самий глобальний GET: змінюється тільки її приналежність, сусідні рядки зберігаються. "
            + "Прийняті підписи приналежності: ПМ без Цукрарня / СБС без ПМ / Цукрарня / Інші. "
            + "На dev: -Duse.database=true -Dssh.enabled=false, прямий JDBC через VPN.")
    public void affiliationMatrixAndParentChangeFollowCurrentHierarchy() throws Exception {
        if (getDbHelper() == null) throw new SkipException(
                "Read-only oracle приналежності потребує -Duse.database=true; це не підтверджує покриття груп");
        var parents = RemainderExportParents.resolve(getDbHelper().getValidatedConnection());
        data = new RemainderExportFixture(testContext, apiExecutor);
        for (var group : parents.entrySet()) data.addKinds(group.getValue(), group.getKey());
        var softly = new SoftAssertions();
        // Collect both checkpoints so an initial workbook mismatch does not hide the parent-change result.
        softly.check(() -> RemainderExportAssertions.assertMatches(export(), data.expected()));
        data.moveFirstLocation(parents.get("СБС без ПМ"), "СБС без ПМ");
        softly.check(() -> RemainderExportAssertions.assertMatches(export(), data.expected()));
        softly.assertAll();
    }

    private byte[] export() {
        var response = apiExecutor.execute(EXPORT_REMAINDER_GET, UserRole.ADMIN);
        assertThat(response.statusCode()).as("Глобальний Excel-експорт залишків").isEqualTo(200);
        byte[] bytes = response.asByteArray();
        Allure.addAttachment("Залишок.xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bytes), "xlsx");
        return bytes;
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupColumnsData() {
        try { if (data != null) data.cleanup(); }
        finally { data = null; }
    }
}
