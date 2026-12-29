package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Global catalog only: no locations, imported events or existing aliases are mutated. */
public class FaitaMappingCategoryFixture implements AutoCloseable {
    public final String marker = "fmap-cat-" + UUID.randomUUID().toString().substring(0, 8);
    public final Map<String, ResourceCategoryResponse> categories = new LinkedHashMap<>();
    public final Map<String, ResourceResponse> resources = new LinkedHashMap<>();
    private final Map<Long, ResourceCategoryResponse> byId = new HashMap<>();
    private final ResourceFixture catalog;
    private final ApiExecutor executor;

    public FaitaMappingCategoryFixture(TestContext context, ApiExecutor executor) {
        this.executor = executor;
        catalog = new ResourceFixture(context, executor);
    }

    @Step("Створити власні контрольні ресурси у двох погоджених категоріях")
    public void prepare() {
        var response = executor.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_GET_ALL, UserRole.ADMIN);
        assertThat(response.statusCode()).isEqualTo(200);
        var all = DatabaseIntegrityValidator.extractList(response, ResourceCategoryResponse.class);
        all.forEach(category -> byId.put(category.getId(), category));
        var unitsResponse = executor.execute(ApiEndpointDefinition.MEASUREMENT_UNIT_GET_ALL, UserRole.ADMIN);
        assertThat(unitsResponse.statusCode()).isEqualTo(200);
        var units = DatabaseIntegrityValidator.extractList(unitsResponse, MeasurementUnitResponse.class);
        assertThat(units).as("Existing measurement unit required; no shared units are created").isNotEmpty();
        for (String name : List.of("Боєприпас", "Ініціатори")) {
            var matches = all.stream().filter(c -> name.equals(c.getName())).toList();
            assertThat(matches).as("Unique agreed category: %s", name).hasSize(1);
            categories.put(name, matches.getFirst());
            var resource = catalog.createUniqueResource(marker + "-" + name + "-",
                    units.getFirst().getId(), matches.getFirst().getId());
            resources.put(name, resource);
        }
        Allure.addAttachment("Owned catalog IDs", resources.toString());
    }

    @Step("Звірити початковий вибір категорій із налаштуваннями {group}")
    public List<String> configuredChips(String group) throws java.io.IOException {
        var response = executor.execute(ApiEndpointDefinition.APP_CONFIG_GET_ALL, UserRole.ADMIN);
        assertThat(response.statusCode()).isEqualTo(200);
        var entries = new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.asByteArray());
        Set<Long> ids = new LinkedHashSet<>();
        for (var entry : entries) {
            if (!"unit_analytics_categories".equals(entry.path("name").asText())) continue;
            for (var option : entry.path("value")) {
                if (!group.equals(option.path("name").asText())) continue;
                for (var value : option.path("values")) ids.add(value.asLong());
            }
        }
        assertThat(ids).isNotEmpty();
        assertThat(byId.keySet()).containsAll(ids);
        return ids.stream().map(byId::get).filter(category -> {
            // A selected ancestor represents its selected descendants in the collapsed picker.
            var parent = category.getParent();
            Set<Long> seen = new HashSet<>();
            while (parent != null && seen.add(parent.getId())) {
                if (ids.contains(parent.getId())) return false;
                var ancestor = byId.get(parent.getId());
                parent = ancestor == null ? null : ancestor.getParent();
            }
            return true;
        }).map(ResourceCategoryResponse::getName).toList();
    }

    @Step("Повторним GET перевірити незмінність ресурсів після фільтрування")
    public void assertUnchanged() {
        for (var before : resources.values()) {
            assertThat(catalog.getById(UserRole.ADMIN, before.getId())).isEqualTo(before);
        }
    }

    @Override @Step("Cleanup: деактивувати лише власні ресурси й підтвердити GET")
    public void close() {
        List<Throwable> failures = new ArrayList<>();
        for (var resource : resources.values()) {
            try {
                assertThat(catalog.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200, 299);
                assertThat(catalog.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
            } catch (Throwable failure) { failures.add(failure); }
        }
        Allure.addAttachment("Category filter cleanup", "ownedResourceIds=" + resources.values().stream()
                .map(ResourceResponse::getId).toList() + "; readbackFailures=" + failures.size());
        if (!failures.isEmpty()) {
            AssertionError error = new AssertionError("Owned category filter resources cleanup failed");
            failures.forEach(error::addSuppressed);
            throw error;
        }
    }
}
