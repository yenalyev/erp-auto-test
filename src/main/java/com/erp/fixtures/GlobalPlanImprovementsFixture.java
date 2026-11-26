package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import io.qameta.allure.Step;
import lombok.Getter;
import org.assertj.core.api.SoftAssertions;

import java.time.YearMonth;
import java.time.ZoneId;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Three independent products with a shared ingredient; every location belongs to this run. */
public class GlobalPlanImprovementsFixture extends BaseFixture {
    @Getter private final PlanNeededResourcesFixture needed;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final List<PlanResponse> plans = new ArrayList<>();
    private final List<GlobalPlanResponse> globalPlans = new ArrayList<>();
    private final List<TechnologicalMapResponse> maps = new ArrayList<>();
    private final List<Long> storageIds = new ArrayList<>();
    @Getter private Long storageId;
    @Getter private Long controlStorageId;
    @Getter private ResourceResponse a, b, c, shared, onlyB;
    @Getter private final YearMonth period = YearMonth.now(ZoneId.of("Europe/Kyiv"));

    public GlobalPlanImprovementsFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        needed = new PlanNeededResourcesFixture(context, executor);
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
    }

    @Step("Ізольовані локації та план A=10, B=4, C=2: спільна сировина 20+12+14, лише B=20")
    public void prepare() {
        needed.prepareContext();
        Long root = storages.createRootStorage("gp-imp-root-").getId();
        storageIds.add(root);
        storageId = storages.createProductionStorage(root, "gp-imp-main-").getId();
        storageIds.add(storageId);
        controlStorageId = storages.createProductionStorage(root, "gp-imp-control-").getId();
        storageIds.add(controlStorageId);
        a = needed.createResource("GP-IMP-A-");
        b = needed.createResource("GP-IMP-B-");
        c = needed.createResource("GP-IMP-C-");
        shared = needed.createResource("GP-IMP-shared-");
        onlyB = needed.createResource("GP-IMP-only-B-");
        map(a, List.of(usage(shared, 2)));
        map(b, List.of(usage(shared, 3), usage(onlyB, 5)));
        map(c, List.of(usage(shared, 7)));
        plans.add(needed.createCurrentMonthPlan(storageId,
                List.of(usage(a, 10), usage(b, 4), usage(c, 2))));
        plans.add(needed.createCurrentMonthPlan(controlStorageId, a.getId(), 100));
    }

    private ResourceUsageRequest usage(ResourceResponse resource, double amount) {
        return new ResourceUsageRequest(resource.getId(), amount);
    }

    private void map(ResourceResponse product, List<ResourceUsageRequest> inputs) {
        maps.add(needed.techMaps().createTechMapWithRequest(UserRole.ADMIN,
                TechnologicalMapDataFactory.createProductionMapWithStorages("GP-IMP-map", inputs,
                        List.of(usage(product, 1)), Set.of(storageId, controlStorageId)).build()));
    }

    public ExecutionFilterRequest filter(List<Long> ids) {
        return ExecutionFilterRequest.builder().month(period.getMonthValue()).year(period.getYear())
                .resourceIds(ids).includeStock(true).includeProduced(true).build();
    }

    @Step("API: потреби тільки для виробів {ids} на ізольованій локації")
    public PlanNeededResourcesResponse calculate(List<Long> ids) {
        return needed.requestNeeded(UserRole.ADMIN, storageId, filter(ids));
    }

    @Step("Створити ізольований глобальний план за місяць {month} у вільному році")
    public GlobalPlanResponse createGlobalPlan(int month) {
        var response = apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_ALL, UserRole.ADMIN);
        validateSuccess(response, "List global plans");
        List<GlobalPlanResponse> existing = DatabaseIntegrityValidator.extractList(response, GlobalPlanResponse.class);
        int year = period.getYear() + 2;
        while (true) {
            final int candidate = year;
            if (existing.stream().noneMatch(p -> p.getMonth() == month && p.getYear() == candidate)) break;
            year++;
        }
        GlobalPlanRequest request = GlobalPlanRequest.builder().month(month).year(year)
                .description("GP-IMP-" + UUID.randomUUID()).output(List.of(usage(a, 10))).build();
        var created = apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_POST_CREATE, UserRole.ADMIN, request);
        validateSuccess(created, "Create global plan");
        GlobalPlanResponse plan = created.as(GlobalPlanResponse.class);
        globalPlans.add(plan);
        return plan;
    }

    @Step("Повторне читання: плани та залишки основної/контрольної локацій незмінні")
    public void assertUnchanged() {
        for (PlanResponse plan : plans) {
            var read = apiExecutor.execute(ApiEndpointDefinition.PLAN_GET_BY_ID, UserRole.ADMIN, null, plan.getId());
            validateSuccess(read, "Re-read location plan");
            assertThat(read.as(PlanResponse.class)).usingRecursiveComparison().isEqualTo(plan);
        }
        assertThat(needed.requestNeeded(UserRole.ADMIN, controlStorageId, filter(List.of()))
                .getNeededResources()).singleElement().satisfies(row -> {
                    assertThat(row.getResource().getId()).isEqualTo(shared.getId());
                    assertThat(row.getNeeded()).isEqualTo(200.0);
                    assertThat(row.getInStock()).isZero();
                });
    }

    @Step("Cleanup: видалення власних планів, архівація техкарт/ресурсів/локацій; контроль GET")
    public void cleanup() {
        SoftAssertions softly = new SoftAssertions();
        for (GlobalPlanResponse plan : globalPlans) softly.check(() -> {
            var deleted = apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_DELETE, UserRole.ADMIN, null, plan.getId());
            assertThat(deleted.statusCode()).isBetween(200, 299);
            assertThat(apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_BY_ID,
                    UserRole.ADMIN, null, plan.getId()).statusCode()).isEqualTo(404);
        });
        for (PlanResponse plan : plans) softly.check(() -> needed.techMaps().deleteLocationPlan(plan.getId()));
        for (TechnologicalMapResponse map : maps) softly.check(() ->
                assertThat(needed.techMaps().deactivateTechMap(UserRole.ADMIN, map.getId(), storageId)
                        .statusCode()).isBetween(200, 299));
        for (Long id : needed.createdResourceIds()) softly.check(() -> {
            assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isBetween(200, 299);
            String name = java.util.stream.Stream.of(a, b, c, shared, onlyB).filter(Objects::nonNull)
                    .filter(r -> r.getId().equals(id)).findFirst().orElseThrow().getName();
            assertThat(resources.isPresentInDeactivatedPage(UserRole.ADMIN, id, name)).isTrue();
        });
        List<Long> reverse = new ArrayList<>(storageIds);
        Collections.reverse(reverse);
        for (Long id : reverse) softly.check(() -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, id)).isTrue();
            var read = apiExecutor.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID, UserRole.ADMIN, null, id);
            validateSuccess(read, "Archived location GET");
            assertThat(read.as(StorageResponse.class).getActive()).isFalse();
        });
        softly.assertAll();
    }
}
