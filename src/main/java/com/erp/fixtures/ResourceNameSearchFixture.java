package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.enums.UserRole;
import com.erp.models.response.ResourceResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/** Isolated dictionary data preserving the punctuation and spacing from the reported names. */
public class ResourceNameSearchFixture {
    private final ResourceFixture resources;
    private final StorageFixture storages;
    private final StorageRegionFixture regions;
    private final List<ResourceResponse> owned = new ArrayList<>();
    public final String marker = "res-name-search-" + UUID.randomUUID().toString().substring(0, 8);
    private Long storageId;

    public ResourceNameSearchFixture(TestContext context, ApiExecutor api) {
        resources = new ResourceFixture(context, api);
        storages = new StorageFixture(context, api);
        regions = new StorageRegionFixture(context, api);
    }

    @Step("Підготувати дві назви кришки з різним пробілом перед мм і контрольний ресурс")
    public void prepare() {
        storageId = storages.createRootStorage(marker).getId();
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        for (String name : List.of("Кришка ОЯБ-125 3,0 мм", "Кришка ОЯБ-125 3,0мм (з нарізаною різьбою)",
                "Шайба контрольна 999")) {
            owned.add(resources.createUniqueResource(name + " " + marker + "-"));
        }
    }

    public Long storageId() { return storageId; }
    public List<ResourceResponse> owned() { return List.copyOf(owned); }

    /** Required literal matches; extra matches from any future normalization are allowed. */
    public List<ResourceResponse> expected(String query) {
        String term = query.toLowerCase(Locale.ROOT);
        return owned.stream().filter(r -> r.getName().toLowerCase(Locale.ROOT).contains(term)).toList();
    }

    public List<ResourceResponse> search(String query) {
        return resources.getPageForStorage(UserRole.ADMIN, storageId, query, true, null);
    }

    @Step("Перевірити, що пошук не змінив тестові ресурси")
    public void assertUnchanged() {
        for (var resource : owned) {
            var actual = resources.getById(UserRole.ADMIN, resource.getId());
            assertThat(actual).usingRecursiveComparison().isEqualTo(resource);
        }
    }

    @Step("Деактивувати лише власні ресурси й архівувати створену локацію з повторним читанням")
    public void cleanup() {
        List<Throwable> failures = new ArrayList<>();
        for (var resource : owned) {
            try {
                assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isIn(200, 204);
                assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
            } catch (Exception | AssertionError failure) { failures.add(failure); }
        }
        try {
            TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages);
            if (storageId != null) assertThat(storages.getById(UserRole.ADMIN, storageId).getActive()).isFalse();
        } catch (Exception | AssertionError failure) { failures.add(failure); }
        if (!failures.isEmpty()) {
            AssertionError error = new AssertionError("Resource name search cleanup failed");
            failures.forEach(error::addSuppressed);
            throw error;
        }
    }
}
