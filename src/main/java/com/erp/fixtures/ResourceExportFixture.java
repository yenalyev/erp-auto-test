package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.ResourceDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.request.ResourcePropertyRequest;
import com.erp.models.response.ResourceResponse;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/** Global catalogue export needs no location or stock. Tracks only this fixture's resources. */
public class ResourceExportFixture extends ResourceFixture {
    private final List<Long> ids = new ArrayList<>();
    private final Map<Long, Map<String, Object>> snapshots = new LinkedHashMap<>();
    private final List<List<String>> rows = new ArrayList<>();

    public ResourceExportFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
    }

    @Step("Створити активний та архівований ресурс із контрольними властивостями")
    public void arrange() {
        fetchSharedUnit(0);
        fetchSharedResourceCategory();
        create(false);
        create(true);
    }

    private void create(boolean archived) {
        String marker = archived ? "RES-XLS-ARCH-" : "RES-XLS-ACT-";
        var propertyNames = List.of("Тип дії", "Тип носія", "Завод", "Вага, г", "Постачальник");
        var propertyValues = archived ? List.of("", "", "", "", "")
                : List.of("Тестова дія", "Тестовий носій", "Завод експорту", "12.75", "Постачальник експорту");
        var properties = new ArrayList<ResourcePropertyRequest>();
        if (!archived) {
            for (int i = 0; i < propertyNames.size(); i++) {
                properties.add(ResourcePropertyRequest.builder().name(propertyNames.get(i))
                        .value(propertyValues.get(i)).build());
            }
        }
        var request = ResourceDataFactory.uniqueResource(marker,
                testContext.get(ContextKey.SHARED_UNIT_ID), testContext.get(ContextKey.SHARED_RESOURCE_CATEGORY_ID))
                .toBuilder().properties(properties).build();
        var response = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_CREATE, UserRole.ADMIN, request);
        assertThat(response.statusCode()).isEqualTo(200);
        var resource = response.as(ResourceResponse.class);
        ids.add(resource.getId());
        if (archived) assertThat(deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200);
        var snapshot = read(resource.getId());
        assertThat(snapshot.get("active")).isEqualTo(!archived);
        snapshots.put(resource.getId(), snapshot);
        var expected = new ArrayList<String>();
        expected.add(resource.getId().toString());
        expected.add(resource.getName());
        expected.add(resource.getUnit().getShortName());
        expected.add(resource.getCategory().getName());
        expected.addAll(propertyValues);
        expected.add(archived ? "Архівований" : "Активний");
        expected.add(""); // Legacy POST defaults to NONE; export displays an empty service cell.
        rows.add(List.copyOf(expected));
        Allure.addAttachment("Resource export fixture " + resource.getId(), snapshot.toString());
    }

    private Map<String, Object> read(Long id) {
        var response = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, null, id.toString());
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getMap("");
    }

    public List<List<String>> expectedRows() { return List.copyOf(rows); }

    @Step("Контрольний каталог API: усі активні й архівовані ID, sort=name,asc")
    public Set<String> catalogueIds() {
        var result = new LinkedHashSet<String>();
        Long total = null;
        for (int page = 0; page < 1000; page++) {
            var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_GET_ALL,
                    UserRole.ADMIN, Map.of("page", page, "size", 2000, "sort", "name,asc"));
            assertThat(response.statusCode()).isEqualTo(200);
            var content = response.jsonPath().getList("content", ResourceResponse.class);
            long currentTotal = response.jsonPath().getLong("page.totalElements");
            if (total == null) total = currentTotal;
            assertThat(currentTotal).as("Control catalogue count remains stable").isEqualTo(total);
            assertThat(content).as("Paged control catalogue content").isNotNull();
            for (var resource : content) {
                assertThat(result.add(resource.getId().toString()))
                        .as("Control catalogue itself must not duplicate ID %s", resource.getId()).isTrue();
            }
            int totalPages = response.jsonPath().getInt("page.totalPages");
            if (page + 1 >= totalPages) {
                assertThat((long) result.size()).as("Complete control catalogue").isEqualTo(total);
                Allure.addAttachment("Control catalogue IDs", String.join(",", result));
                return Set.copyOf(result);
            }
        }
        throw new AssertionError("Control catalogue exceeded pagination guard");
    }

    /** A changing or inconsistently paged reference cannot prove an export defect. */
    public Optional<Set<String>> stableCatalogueIds() {
        try {
            return Optional.of(catalogueIds());
        } catch (AssertionError error) {
            Allure.addAttachment("Control catalogue unavailable — completeness blocked", error.getMessage());
            return Optional.empty();
        }
    }

    @Step("Повторний GET: експорт не змінює обидва контрольні ресурси")
    public void assertUnchanged() {
        snapshots.forEach((id, before) -> assertThat(read(id)).as("Resource %s unchanged", id).isEqualTo(before));
    }

    @Step("Cleanup: архівувати лише власні ресурси та перевірити повторним GET")
    public void cleanup() {
        var failures = new ArrayList<Throwable>();
        for (Long id : ids) {
            try {
                if (Boolean.TRUE.equals(read(id).get("active"))) {
                    assertThat(deactivate(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
                }
                assertThat(read(id).get("active")).as("Cleanup resource %s", id).isEqualTo(false);
                Allure.addAttachment("Cleanup verified resource " + id, "active=false; repeated GET 200");
            } catch (Throwable error) { failures.add(error); }
        }
        if (!failures.isEmpty()) {
            var failure = new AssertionError("Resource export cleanup failed");
            failures.forEach(failure::addSuppressed);
            throw failure;
        }
    }
}
