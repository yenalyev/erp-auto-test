package com.erp.tests.functional.disassemble;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.access.GrantScopeKind;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

@Epic("Production") @Feature("CPMA-1277 — окремі партії складових розбору")
public class DisassembleComponentBatchApiTest extends BaseFunctionalTest {
    private DisassembleComponentBatchFixture data;
    private UserFixture users;
    private UserFixture.BusinessActor reader;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrange() {
        data = new DisassembleComponentBatchFixture(testContext, apiExecutor); data.prepare();
    }
    @AfterClass(alwaysRun = true)
    public void cleanup() {
        try {
            if (users != null) {
                try {
                    users.deactivateTrackedUsers();
                    if (reader != null) assertThat(users.getUser(UserRole.ADMIN, reader.userId()).isEnabled()).isFalse();
                } finally { apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER); }
            }
        } finally { if (data != null) data.cleanup(); }
    }

    @Description("Payload useDisassembleCreate.handleSubmit: inputs per run, outputs resourceId/amount/totalAmount/batchNumber. "
        + "Два компоненти 0.5/1.5; лише власні динамічні локації; GET партій і точні залишки.")
    @Test @TestCaseId("TC-DIS-COMP-001") @Severity(SeverityLevel.CRITICAL)
    public void eachComponentHasSeparatePersistedBatchAndExactStock() {
        var before = data.stock(); var control = data.stock(data.controlId);
        String a = data.batch("create-A"), b = data.batch("create-B");
        long id = data.createdId(data.create(data.request(data.techMap, 2.5, a, b), UserRole.ADMIN));
        data.assertBatches(id, a, b, 1.25, 3.75);
        data.assertDelta(before, control, 2.5);
    }

    @Description("Payload useDisassembleCreate.handleSubmit: inputs per run, outputs resourceId/amount/totalAmount/batchNumber. "
        + "Два компоненти 0.5/1.5; лише власні динамічні локації; GET партій і точні залишки.")
    @Test @TestCaseId("TC-DIS-COMP-002")
    public void updateAndDeleteKeepComponentBatchIdentityAndReverseStock() {
        var before = data.stock(); var control = data.stock(data.controlId);
        String a = data.batch("edit-A"), b = data.batch("edit-B");
        var body = data.request(data.techMap, 2, a, b);
        long id = data.createdId(data.create(body, UserRole.ADMIN));
        data.assertBatches(id, a, b, 1, 3);
        var uuidA = data.matching(data.first.getId(), a).getBatchUuid();
        var uuidB = data.matching(data.second.getId(), b).getBatchUuid();
        // Mutate the saved client payload, keeping component names exactly as persisted.
        assertThat(data.update(id, data.request(data.techMap, 3, a, b)).statusCode()).isEqualTo(200);
        data.assertBatches(id, a, b, 1.5, 4.5);
        assertThat(data.matching(data.first.getId(), a).getBatchUuid()).isEqualTo(uuidA);
        assertThat(data.matching(data.second.getId(), b).getBatchUuid()).isEqualTo(uuidB);
        data.assertDelta(before, control, 3);
        data.delete(id);
        data.assertDelta(before, control, 0);
        assertThat(data.batches(data.first.getId()).stream().filter(x -> a.equals(x.getBatchNumber()))
                .mapToDouble(x -> x.getAmount()).sum()).isZero();
        assertThat(data.batches(data.second.getId()).stream().filter(x -> b.equals(x.getBatchNumber()))
                .mapToDouble(x -> x.getAmount()).sum()).isZero();
    }

    @Description("Payload useDisassembleCreate.handleSubmit: inputs per run, outputs resourceId/amount/totalAmount/batchNumber. "
        + "Два компоненти 0.5/1.5; лише власні динамічні локації; GET партій і точні залишки.")
    @Test @TestCaseId("TC-DIS-COMP-003")
    public void missingAndCrossResourceBatchNamesAreRejectedAtomically() {
        var before = data.snapshot();
        for (String missing : new String[]{null, " "}) {
            var response = data.create(data.request(data.techMap, 2, data.batch("valid"), missing), UserRole.ADMIN);
            assertThat(response.statusCode()).as("Missing component batch: %s", response.asString()).isEqualTo(400);
            assertThat(response.asString()).contains("outputs[1].batchNumber");
            assertThat(data.snapshot()).isEqualTo(before);
        }
        var response = data.create(data.request(data.techMap, 2, data.batch("collision"), data.batch("collision")), UserRole.ADMIN);
        assertThat(response.statusCode()).as("Cross-resource batch collision").isEqualTo(400);
        assertThat(data.snapshot()).isEqualTo(before);
    }

    @Description("Payload useDisassembleCreate.handleSubmit: inputs per run, outputs resourceId/amount/totalAmount/batchNumber. "
        + "Два компоненти 0.5/1.5; лише власні динамічні локації; GET партій і точні залишки.")
    @Test @TestCaseId("TC-DIS-COMP-004")
    public void readerCannotCreateComponentBatches() {
        users = new UserFixture(testContext, apiExecutor);
        reader = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        var access = new AccessFixture(testContext, apiExecutor);
        access.ensureGrants(reader.userId(), List.of(), List.of("disassembly.read"), GrantScopeKind.LOCATION, data.storageId);
        assertThat(access.hasEffectivePermission(reader.userId(), "disassembly.read", data.storageId)).isTrue();
        assertThat(access.hasEffectivePermission(reader.userId(), "disassembly.create", data.storageId)).isFalse();
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, reader.username(), reader.password());
        var before = data.snapshot();
        var response = data.create(data.request(data.techMap, 2, data.batch("denied-A"), data.batch("denied-B")), UserRole.DYNAMIC_LOCATION_OWNER);
        assertThat(response.statusCode()).isEqualTo(403);
        assertThat(data.snapshot()).isEqualTo(before);
    }

    @Description("Payload useDisassembleCreate.handleSubmit: inputs per run, outputs resourceId/amount/totalAmount/batchNumber. "
        + "Два компоненти 0.5/1.5; лише власні динамічні локації; GET партій і точні залишки.")
    @Test @TestCaseId("TC-DIS-COMP-005") @Severity(SeverityLevel.CRITICAL)
    public void concurrentCompatibleRecordsShareOnlyTheirOwnComponentBatches() throws Exception {
        var before = data.stock(); var control = data.stock(data.controlId);
        String a = data.batch("race-ok-A"), b = data.batch("race-ok-B");
        var payloadA = data.request(data.techMap, 2, a, b);
        var payloadB = data.request(data.techMap, 3, a, b);
        var results = data.concurrent(payloadA, payloadB);
        for (var result : results) {
            long id = data.createdId(result.response());
            data.assertBatches(id, a, b, 2.5, 7.5);
        }
        data.assertDelta(before, control, 5);
    }

    @Description("Payload useDisassembleCreate.handleSubmit: inputs per run, outputs resourceId/amount/totalAmount/batchNumber. "
        + "Два компоненти 0.5/1.5; лише власні динамічні локації; GET партій і точні залишки.")
    @Test @TestCaseId("TC-DIS-COMP-006") @Severity(SeverityLevel.CRITICAL)
    public void concurrentDifferentMapsCannotMixRecipesInComponentBatch() throws Exception {
        var before = data.stock(); var control = data.stock(data.controlId);
        String a = data.batch("race-conflict-A"), b = data.batch("race-conflict-B");
        var results = data.concurrent(data.request(data.techMap, 2, a, b), data.request(data.alternateMap, 2, a, b));
        assertThat(results.stream().map(x -> x.response().statusCode()).toList()).containsExactlyInAnyOrder(200, 400);
        for (var result : results) if (result.response().statusCode() == 200) {
            long id = data.createdId(result.response());
            data.assertBatches(id, a, b, 1, 3);
            assertThat(data.get(id).jsonPath().getLong("technologicalMap.id")).isIn(data.techMap.getId(), data.alternateMap.getId());
        }
        data.assertDelta(before, control, 2);
    }
}
