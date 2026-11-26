package com.erp.tests.functional.disassemble;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.AccessFixture;
import com.erp.fixtures.DisassembleExcelExportFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.assertions.DisassembleExportAssertions;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;

import static com.erp.api.endpoints.ApiEndpointDefinition.EXPORT_DISASSEMBLE_GET;
import static com.erp.api.endpoints.ApiEndpointDefinition.DISASSEMBLE_GET_PAGE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

@Epic("Production")
@Feature("Розбір — експорт в Excel")
public class DisassembleExcelExportApiTest extends BaseFunctionalTest {
    private DisassembleExcelExportFixture data;
    private UserFixture users;
    private UserFixture.BusinessActor reader;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrange() {
        data = new DisassembleExcelExportFixture(testContext, apiExecutor);
        data.prepare();
        users = new UserFixture(testContext, apiExecutor);
        reader = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        var access = new AccessFixture(testContext, apiExecutor);
        access.ensureGrants(reader.userId(), List.of(), List.of("disassembly.read"),
                GrantScopeKind.LOCATION, data.storageId);
        assertThat(access.hasEffectivePermission(reader.userId(), "disassembly.read", data.storageId)).isTrue();
        assertThat(access.hasEffectivePermission(reader.userId(), "disassembly.read", data.otherStorageId)).isFalse();
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, reader.username(), reader.password());
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() {
        try {
            if (users != null) {
                try {
                    users.deactivateTrackedUsers();
                    if (reader != null) assertThat(users.getUser(UserRole.ADMIN, reader.userId()).isEnabled())
                            .as("Owned reader deactivated").isFalse();
                } finally {
                    apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER);
                }
            }
        } finally {
            if (data != null) data.cleanup();
        }
    }

    @Test @TestCaseId("TC-DIS-XLSX-API-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Клієнт exportDisassembleList передає storageIds, product, startDate, endDate. "
            + "Ізольований читач disassembly.read на створеній локації завантажує XLSX з двома записами, "
            + "точними дробовими обсягами й багаторядковими примітками; інший ресурс та інша локація виключені. "
            + "Повторний GET доводить незмінність усіх чотирьох записів і залишків обох локацій.")
    public void scopedReaderExportsFilteredWorkbook() throws Exception {
        var before = data.snapshot();
        Allure.step("Підтвердити доступ читача до двох власних записів журналу", () -> {
            var journal = apiExecutor.executeWithQueryParams(DISASSEMBLE_GET_PAGE,
                    UserRole.DYNAMIC_LOCATION_OWNER, Map.of("storageIds", List.of(data.storageId),
                            "product", data.input.getName(), "page", 0, "size", 20));
            assertThat(journal.statusCode()).as("Reader can read the same disassembly journal").isEqualTo(200);
            assertThat(journal.jsonPath().getList("content.id", Long.class))
                    .containsExactlyInAnyOrder(data.first.getId(), data.second.getId());
        });
        var response = apiExecutor.executeWithQueryParams(EXPORT_DISASSEMBLE_GET,
                UserRole.DYNAMIC_LOCATION_OWNER, Map.of("storageIds", List.of(data.storageId),
                        "product", data.input.getName(), "startDate", data.first.getDate().toString(),
                        "endDate", data.first.getDate().toString()));
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.header("Content-Disposition")).contains("attachment").contains(".xlsx");
        byte[] bytes = response.asByteArray();
        Allure.addAttachment("API — Розбір.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bytes), ".xlsx");
        DisassembleExportAssertions.assertRecords(bytes, List.of(data.first, data.second),
                data.input.getCategory().getName());
        assertThat(data.snapshot()).as("Export does not mutate own or control records/stock").isEqualTo(before);
    }

    @Test @TestCaseId("TC-DIS-XLSX-API-002")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Той самий читач має disassembly.read лише на першій створеній локації. "
            + "GET зі storageIds і product: чужа локація повертає 403; змішані [A,B], [B,A], [A,A,B] "
            + "повертають 403 або 200 з точними записами лише A (2.5 і 4). "
            + "Записи, залишки та effective permissions перевіряються також при дефекті файла. "
            + "Відомий дефект dev 24.11.2026: змішаний запит повертає 200 і XLSX із чужим записом 7 од.; "
            + "очікується відсутність чужих записів. Assert не приймає витік незалежно від HTTP-статусу.")
    public void foreignAndMixedLocationExportsDoNotDiscloseData() {
        var before = data.snapshot();
        var access = new AccessFixture(testContext, apiExecutor);
        assertThat(access.hasEffectivePermission(reader.userId(), "disassembly.read", data.storageId)).isTrue();
        assertThat(access.hasEffectivePermission(reader.userId(), "disassembly.read", data.otherStorageId)).isFalse();
        assertSoftly(softly -> {
            for (var locations : List.of(List.of(data.otherStorageId),
                    List.of(data.storageId, data.otherStorageId),
                    List.of(data.otherStorageId, data.storageId),
                    List.of(data.storageId, data.storageId, data.otherStorageId))) {
                Allure.step("Перевірити ізоляцію експорту storageIds=" + locations, () -> {
                    var response = apiExecutor.executeWithQueryParams(EXPORT_DISASSEMBLE_GET,
                            UserRole.DYNAMIC_LOCATION_OWNER, Map.of("storageIds", locations,
                                    "product", data.input.getName()));
                    Allure.addAttachment("Export scope and HTTP status",
                            "storageIds=" + locations + "; status=" + response.statusCode());
                    boolean foreignOnly = locations.equals(List.of(data.otherStorageId));
                    if (foreignOnly) {
                        softly.assertThat(response.statusCode()).as("Foreign-only export %s", locations).isEqualTo(403);
                    } else {
                        softly.assertThat(response.statusCode()).as("Mixed export %s", locations).isIn(200, 403);
                    }
                    if (response.statusCode() == 200) {
                        byte[] bytes = response.asByteArray();
                        Allure.addAttachment("Scope " + locations + " export.xlsx",
                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                                new ByteArrayInputStream(bytes), ".xlsx");
                        softly.assertThat(response.header("Content-Disposition")).contains("attachment").contains(".xlsx");
                        softly.assertThatCode(() -> DisassembleExportAssertions.assertRecords(bytes,
                                        foreignOnly ? List.of() : List.of(data.first, data.second),
                                        data.input.getCategory().getName()))
                                .as("No foreign data or duplicates in XLSX for %s", locations).doesNotThrowAnyException();
                    }
                });
            }
            Allure.step("Перевірити незмінність записів, залишків і прав після всіх запитів", () -> {
                softly.assertThat(data.snapshot()).as("Exports do not mutate own or control records/stock").isEqualTo(before);
                softly.assertThat(access.hasEffectivePermission(reader.userId(), "disassembly.read", data.storageId)).isTrue();
                softly.assertThat(access.hasEffectivePermission(reader.userId(), "disassembly.read", data.otherStorageId)).isFalse();
            });
        });
    }
}
