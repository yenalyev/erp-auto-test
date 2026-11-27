package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.*;
import com.erp.fixtures.NonSeriesOutputFixture;
import com.erp.models.response.NonSeriesProductionResponse;
import com.erp.pages.NonSeriesOutputPage;
import io.qameta.allure.*;
import io.restassured.builder.ResponseBuilder;
import org.testng.annotations.*;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Несерійне виробництво") @Feature("Місце збереження результату UI")
public class NonSeriesOutputUiTest extends BaseUITest {
    private NonSeriesOutputFixture data;
    @AfterMethod(alwaysRun = true) public void cleanupOutputs() { if (data != null) { try { data.cleanup(); } finally { data = null; } } }
    private void prepare() {
        data = new NonSeriesOutputFixture(testContext, apiExecutor); data.prepare();
        page.setViewportSize(1920, 1080);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.a.getId());
        page.onResponse(response -> {
            if (response.url().endsWith("/api/v1/non-series-production") && "POST".equals(response.request().method()) && response.status() == 200)
                data.track(new ResponseBuilder().setStatusCode(response.status()).setContentType("application/json").setBody(response.body()).build());
        });
    }
    @Test @TestCaseId("TC-NSP-OUT-UI-001")
    @Description("Локація має EQUIPMENT/PRODUCE. У видимій картці «Деталі» рівно одна радіогрупа з трьома точними назвами. Реальні натискання кожної опції залишають вибраною лише одну. Жодне збереження не виконується.")
    public void radioOptionsAreExclusive() {
        prepare(); var form = new NonSeriesOutputPage(page).open();
        form.attachScreenshot("TC-NSP-OUT-UI-001 — output options"); form.assertOptions();
        form.attachScreenshot("TC-NSP-OUT-UI-001 — switched all three options");
    }
    @Test @TestCaseId("TC-NSP-OUT-UI-002")
    @Description("API готує існуючий ресурс без витрати сировини. UI обирає STOCK, виріб, amount=2, raw=3 і зберігає. Перевірка productKind у фактичному payload, повторний GET, output stock=4/raw=14/control=9.")
    public void stockThroughUi() { saveThroughUi(NonSeriesProductKind.STOCK, "TC-NSP-OUT-UI-002"); }
    @Test @TestCaseId("TC-NSP-OUT-UI-003")
    @Description("UI обирає EQUIPMENT, власну категорію, модель, два серійні номери, raw=3 і зберігає. GET виробництва й реєстру обладнання, без складського результату; контрольна локація незмінна.")
    public void equipmentThroughUi() { saveThroughUi(NonSeriesProductKind.EQUIPMENT, "TC-NSP-OUT-UI-003"); }
    @Test @TestCaseId("TC-NSP-OUT-UI-004")
    @Description("UI обирає NONE, назву, amount=2, raw=3 та submit. Фактичний payload NONE не містить productResourceId/newProduct/equipment. GET запису без ресурсу/партії/обладнання; raw=14/control=9.")
    public void noneThroughUi() { saveThroughUi(NonSeriesProductKind.NONE, "TC-NSP-OUT-UI-004"); }
    private void saveThroughUi(NonSeriesProductKind kind, String id) {
        prepare(); String name = kind == NonSeriesProductKind.NONE ? data.marker + "-name" : data.marker;
        if (kind == NonSeriesProductKind.STOCK) {
            var seed = data.post(data.request(kind).toBuilder().resourceUsageList(List.of()).build(), UserRole.ADMIN);
            NonSeriesOutputFixture.ok(seed); name = seed.as(NonSeriesProductionResponse.class).getProduct();
        }
        var form = new NonSeriesOutputPage(page).open().product(kind, name, data.category.getName(), data.marker).raw(data.raw.getName());
        form.attachScreenshot(id + " — selected output and raw material");
        var response = form.save();
        var actual = new ResponseBuilder().setStatusCode(response.status()).setContentType("application/json").setBody(response.body()).build();
        data.track(actual); NonSeriesOutputFixture.ok(actual);
        assertThat(response.request().postData()).contains("\"productKind\":\"" + kind + "\"");
        if (kind == NonSeriesProductKind.NONE) assertThat(response.request().postData()).doesNotContain("productResourceId", "newProduct", "equipment");
        data.assertResult(actual.as(NonSeriesProductionResponse.class), kind, 14, kind == NonSeriesProductKind.STOCK ? 4 : 2);
        form.attachScreenshot(id + " — saved production");
    }
}
