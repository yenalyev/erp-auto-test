package com.erp.tests.functional.statistics;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.enums.BusinessRole;
import com.erp.fixtures.GlobalPlanImprovementsFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.PlanNeededResourcesResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Production Planning")
@Feature("Потрібні ресурси — вибір продукції")
public class PlanProductSelectionApiTest extends BaseFunctionalTest {
    private GlobalPlanImprovementsFixture fixture;
    private UserFixture users;
    private UserFixture.BusinessActor controlOwner;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrange() {
        fixture = new GlobalPlanImprovementsFixture(testContext, apiExecutor);
        fixture.prepare();
        users = new UserFixture(testContext, apiExecutor);
        var control = new StorageFixture(testContext, apiExecutor).getById(UserRole.ADMIN, fixture.getControlStorageId());
        controlOwner = users.createBusinessActor(getPlaywrightSessionProvider(),
                BusinessRole.BUSINESS_UNIT_OWNER, List.of(control));
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, controlOwner.username(), controlOwner.password());
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() {
        try {
            if (users != null) {
                users.deactivateTrackedUsers();
                if (controlOwner != null)
                    assertThat(users.getUser(UserRole.ADMIN, controlOwner.userId()).isEnabled()).isFalse();
            }
        } finally {
            apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER);
            if (fixture != null) fixture.cleanup();
        }
    }

    @Test
    @TestCaseId("TC-PLN-SELECT-API-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Реальний UI payload POST needed-resources: month/year/includeStock/includeProduced/resourceIds. "
            + "A=10 (2 shared), B=4 (3 shared+5 onlyB), C=2 (7 shared). "
            + "Один → кілька → всі → один: сторонній C та план контрольної локації не входять у потребу.")
    public void oneMultipleAndClearedSelectionRecalculateWithoutChangingPlans() {
        var all = fixture.calculate(List.of());
        quantities(all, 46, true);
        quantities(fixture.calculate(List.of(fixture.getA().getId())), 20, false);
        var selected = fixture.calculate(List.of(fixture.getA().getId(), fixture.getB().getId()));
        quantities(selected, 32, true);
        String sources = selected.getNeededResources().stream().flatMap(r -> r.getSources().stream())
                .flatMap(s -> s.getPath().stream()).map(s -> s.getName()).collect(Collectors.joining("\n"));
        assertThat(sources).contains(fixture.getA().getName(), fixture.getB().getName())
                .doesNotContain(fixture.getC().getName());
        assertThat(fixture.calculate(List.of())).usingRecursiveComparison().isEqualTo(all);
        quantities(fixture.calculate(List.of(fixture.getC().getId())), 14, false);
        fixture.assertUnchanged();
    }

    @Test
    @TestCaseId("TC-PLN-SELECT-API-002")
    @Severity(SeverityLevel.NORMAL)
    @Description("Фільтр невиробом (сировиною) повертає порожні потреби; "
            + "невибрані вироби не домішуються. Запит ролі без прав до створеної локації → 403.")
    public void nonProductSelectionIsEmptyAndLocationPermissionIsRequired() {
        assertThat(fixture.calculate(List.of(fixture.getShared().getId())).getNeededResources()).isEmpty();
        var allowedControl = fixture.getNeeded().requestNeeded(UserRole.DYNAMIC_LOCATION_OWNER,
                fixture.getControlStorageId(), fixture.filter(List.of(fixture.getA().getId())));
        assertThat(allowedControl.getNeededResources()).singleElement()
                .satisfies(row -> assertThat(row.getNeeded()).isEqualTo(200.0));
        var denied = fixture.getNeeded().requestNeededRaw(UserRole.DYNAMIC_LOCATION_OWNER, fixture.getStorageId(),
                fixture.filter(List.of(fixture.getA().getId(), fixture.getB().getId())));
        assertThat(denied.statusCode()).isEqualTo(403);
        quantities(fixture.calculate(List.of(fixture.getA().getId())), 20, false);
        fixture.assertUnchanged();
    }

    private void quantities(PlanNeededResourcesResponse body, double shared, boolean hasB) {
        Map<Long, Double> amounts = body.getNeededResources().stream()
                .collect(Collectors.toMap(r -> r.getResource().getId(), r -> r.getNeeded()));
        assertThat(amounts).containsExactlyInAnyOrderEntriesOf(hasB
                ? Map.of(fixture.getShared().getId(), shared, fixture.getOnlyB().getId(), 20.0)
                : Map.of(fixture.getShared().getId(), shared));
        body.getNeededResources().forEach(r -> {
            assertThat(r.getInStock()).isZero();
            assertThat(r.getShortage()).isEqualTo(r.getNeeded());
        });
    }
}
