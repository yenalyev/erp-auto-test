package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static com.erp.enums.UserRole.ADMIN;
import static org.assertj.core.api.Assertions.assertThat;

/** Owns every scenario location; named business groups are discovered read-only. */
public class GroupingPlanExecutionFixture {
    private final StorageFixture storages;
    private final List<StorageResponse> owned = new ArrayList<>();
    public StorageResponse root;
    public StorageResponse electronics;
    public StorageResponse nonmetals;
    public StorageResponse production;
    public StorageResponse control;

    public GroupingPlanExecutionFixture(TestContext context, ApiExecutor executor) {
        storages = new StorageFixture(context, executor);
    }

    @Step("Підготувати ізольовані групи й контрольні локації без конфігураційних ID")
    public void prepare() {
        root = own(storages.createRootStorage("plan-group-root"));
        // The business grouping parents have no own capabilities. PRODUCTION_GROUP is a
        // different routing capability and must not substitute for this observed hierarchy.
        electronics = own(storages.createStorage(StorageDataFactory.childStorage(root.getId(), "Електроніка")
                .features(Set.of()).build()));
        nonmetals = own(storages.createStorage(StorageDataFactory.childStorage(root.getId(), "Неметали")
                .features(Set.of()).build()));
        production = own(storages.createProductionStorage(electronics.getId(), "plan-group-production"));
        own(storages.createProductionStorage(nonmetals.getId(), "plan-group-second-production"));
        control = own(storages.createChildStorage(root.getId(), "plan-group-control"));
        Allure.addAttachment("Власні локації прогону", owned.toString());
    }

    private StorageResponse own(StorageResponse location) {
        owned.add(location);
        return location;
    }

    @Step("Знайти фактичну групу {name} через API без зміни її даних")
    public StorageResponse namedGroup(String name) {
        var matches = storages.getNames(ADMIN, true, name).stream()
                .filter(s -> name.equals(s.getName())).toList();
        if (matches.isEmpty()) {
            throw new IllegalStateException("Середовище не містить активної локації з точною назвою «" + name + "»");
        }
        assertThat(matches).as("Однозначна фактична група %s", name).hasSize(1);
        var group = storages.getById(ADMIN, matches.getFirst().getId());
        Allure.addAttachment("Фактична група «" + name + "» — лише читання", group.toString());
        return group;
    }

    @Step("Перечитати локації: навігація не змінює вибрану групу чи сусідні локації")
    public void assertUnchanged() {
        for (var location : owned) {
            var current = storages.getById(ADMIN, location.getId());
            assertThat(current.getName()).isEqualTo(location.getName());
            assertThat(current.getFeatures()).isEqualTo(location.getFeatures());
            assertThat(current.getParent()).isEqualTo(location.getParent());
            assertThat(current.getActive()).isTrue();
        }
    }

    @Step("Архівувати тільки власні локації та підтвердити повторним GET")
    public void cleanup() {
        // Empty grouping nodes cannot host inventory sessions. Archive children before parents.
        for (var location : owned.reversed()) storages.archiveOwnedEmptyStorage(location, owned);
        var results = new ArrayList<String>();
        for (var location : owned) {
            var saved = storages.getById(ADMIN, location.getId());
            results.add(saved.getId() + ": active=" + saved.getActive());
            assertThat(saved.getActive()).as("Cleanup location %s", saved.getId()).isFalse();
        }
        Allure.addAttachment("Cleanup підтверджено GET", String.join("\n", results));
    }
}
