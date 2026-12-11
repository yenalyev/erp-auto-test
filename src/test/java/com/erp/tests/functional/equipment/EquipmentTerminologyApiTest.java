package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.models.response.AccessPermissionResponse;
import com.erp.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.Test;
import org.assertj.core.api.SoftAssertions;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment")
@Feature("Обладнання → Майно")
public class EquipmentTerminologyApiTest extends BaseTest {
    @Override protected boolean shouldInitializeDatabase() { return false; }

    @Test @TestCaseId("TC-EQU-NAME-API-001")
    @Description("Канонічний каталог прав — користувацькі module/name/description обліку Майна. Технічні equipment keys зберігаються; planning-equipment не включається.")
    public void accessCatalogUsesPropertyNameForEquipmentPermissions() {
        Allure.step("Прочитати назви прав обліку майна через ADMIN", () -> {
            var response = apiExecutor.execute(ApiEndpointDefinition.ACCESS_GET_CATALOG, UserRole.ADMIN, null);
            assertThat(response.statusCode()).isEqualTo(200);
            var permissions = response.jsonPath().getList("$", AccessPermissionResponse.class).stream()
                    .filter(p -> p.getKey().startsWith("equipment.") || p.getKey().startsWith("equipment-category."))
                    .toList();
            Allure.addAttachment("TC-EQU-NAME-API-001 — фактичні назви прав", permissions.toString());
            assertThat(permissions).isNotEmpty();
            assertThat(permissions).extracting(AccessPermissionResponse::getKey)
                    .contains("equipment.read", "equipment.create", "equipment.update", "equipment.assign",
                            "equipment-category.read", "equipment-category.manage")
                    .doesNotHaveDuplicates();
            var softly = new SoftAssertions();
            assertThat(permissions).allSatisfy(permission -> {
                softly.assertThat(permission.getModule()).as(permission.getKey() + " module").isEqualTo("Майно");
                softly.assertThat(permission.getName() + " " + permission.getDescription()).as(permission.getKey() + " copy")
                        .doesNotContainPattern("(?iu)обладнан[\\p{L}]*");
            });
            softly.assertThat(permissions.stream().filter(p -> p.getKey().equals("equipment.read"))
                    .findFirst().orElseThrow().getName()).isEqualTo("Переглядати майно");
            softly.assertAll();
        });
    }
}
