package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.models.response.StorageItemBatchResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Isolated parents, locations and resources; no configured location IDs. */
public class RelocationBatchQuickFillFixture extends ReceivedDateFixture {
    public final InventoryFixture inventory;
    private final Set<Long> sends = Collections.synchronizedSet(new LinkedHashSet<>());
    public List<StorageItemBatchResponse> batches;

    public RelocationBatchQuickFillFixture(TestContext context, ApiExecutor api) {
        super(context, api);
        inventory = new InventoryFixture(context, api);
    }

    @Step("Arrange own batches: 100, 12.5, 3.25; control stock unchanged")
    public void prepareQuickFill() {
        // The ordinary issue form lists produced batches; untracked external batches use FIFO.
        prepareOwned(true);
        createExternalReceive(UserRole.ADMIN, sender.getId(), product.getId(), 12.5, marker + "-B", true);
        createExternalReceive(UserRole.ADMIN, sender.getId(), product.getId(), 3.25, marker + "-C", true);
        batches = inventory.getBatchesByResource(sender.getId(), product.getId(), UserRole.ADMIN)
                .stream().sorted(Comparator.comparing(StorageItemBatchResponse::getAmount).reversed()).toList();
        assertThat(batches).extracting(StorageItemBatchResponse::getAmount).containsExactly(100.0, 12.5, 3.25);
        Allure.addAttachment("Owned quick-fill batches", batches.toString());
    }

    public void trackSend(long id) { sends.add(id); }

    public void assertIsolation() {
        assertThat(stock(control, product)).isEqualTo(7);
        assertThat(stock(recipient, untouchedProduct)).isEqualTo(11);
        assertThat(stock(control, untouchedProduct)).isZero();
    }

    @Step("Resolve every accepted own send; cleanup and verify archived locations")
    public void cleanupQuickFill() {
        List<Throwable> errors = new ArrayList<>();
        // Recover a successful UI POST even if the response waiter or a later assertion failed.
        if (sender != null) try {
            var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE,
                    UserRole.ADMIN, Map.of("senderIds", List.of(sender.getId()), "size", 100));
            assertThat(response.statusCode()).isEqualTo(200);
            response.jsonPath().getList("content", RelocationResponse.class).stream()
                    .filter(r -> r.getState() == RelocationState.CREATED)
                    .filter(r -> r.getSender().getId().equals(sender.getId()))
                    .forEach(r -> sends.add(r.getId()));
        } catch (Exception | AssertionError e) { errors.add(e); }
        for (long id : List.copyOf(sends)) {
            try { resolve(UserRole.ADMIN, id, recipient.getId(), RelocationState.FINISHED); }
            catch (Exception | AssertionError e) { errors.add(e); }
        }
        try { cleanupOwned(); } catch (Exception | AssertionError e) { errors.add(e); }
        if (!errors.isEmpty()) {
            AssertionError failure = new AssertionError("Quick-fill cleanup failed");
            errors.forEach(failure::addSuppressed); throw failure;
        }
    }
}
