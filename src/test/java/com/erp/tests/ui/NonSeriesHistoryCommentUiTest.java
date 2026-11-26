package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.NonSeriesProductionStatus;
import com.erp.enums.UserRole;
import com.erp.fixtures.NonSeriesHistoryCommentFixture;
import com.erp.pages.OperationHistoryPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.net.URI;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

@Epic("Operation History")
@Feature("Non-series used operation comment UI")
public class NonSeriesHistoryCommentUiTest extends BaseUITest {
    private NonSeriesHistoryCommentFixture data;

    @AfterMethod(alwaysRun = true)
    public void cleanupCommentData() { if (data != null) { data.cleanup(); data = null; } }

    @Test
    @TestCaseId("TC-NSP-HIST-CMT-UI-001")
    @Description("ADMIN готує власні динамічні локації та POST клієнтського payload з description. Перевірка відкриває /history, вибирає операцію «Використано» та читає клітинку «Коментар».")
    public void descriptionSurvivesReloadAndUsedCardFilter() {
        prepare(NonSeriesProductionStatus.IN_PROGRESS, "Опис українською «NSP» <>& " + UUID.randomUUID());
        var history = new OperationHistoryPage(page).open();
        history.attachScreenshot("TC-NSP-HIST-CMT-UI-001 — own operations before reload");
        boolean initialMain = hasMainComments(history, data.main.getDescription());
        boolean initialSibling = history.resourceOperationHasComment(data.items.getFirst().getName(), "Використано", data.sibling.getDescription());
        history.open();
        history.attachScreenshot("TC-NSP-HIST-CMT-UI-001 — reopened history");
        boolean reloaded = hasMainComments(history, data.main.getDescription());
        Allure.step("Вибрати «Використано» у фільтрі операцій", () ->
                history.filterUsedOperations(data.items.getFirst().getName()));
        history.attachScreenshot("TC-NSP-HIST-CMT-UI-001 — filtered Comment column");
        assertSoftly(soft -> {
            soft.assertThat(initialMain).as("Exact description in both Comment cells").isTrue();
            soft.assertThat(initialSibling).as("Sibling operation has its own description").isTrue();
            soft.assertThat(reloaded).as("Description after reopening").isTrue();
            soft.assertThat(history.resourceOperationHasComment(data.items.getFirst().getName(), "Використано", data.main.getDescription()))
                    .as("Description after real Used card filter").isTrue();
            soft.assertThat(history.resourceOperationHasComment(data.items.getFirst().getName(), "Використано", data.sibling.getDescription()))
                    .as("Sibling description after filter").isTrue();
            soft.assertThat(history.resourceOperationHasComment(data.items.get(1).getName(), "Використано", data.sibling.getDescription()))
                    .as("Sibling description must not leak into the second resource").isFalse();
        });
    }

    @Test
    @TestCaseId("TC-NSP-HIST-CMT-UI-002")
    @Description("DONE з description=''; перевірка порожньої клітинки. PUT зі snapshot GET і зміненим description, повторне UI-відкриття; очікується новий текст, без HTML-інтерпретації.")
    public void emptyAndEditedDoneDescriptionAreRenderedAsText() {
        prepare(NonSeriesProductionStatus.DONE, "");
        var history = new OperationHistoryPage(page).open();
        history.attachScreenshot("TC-NSP-HIST-CMT-UI-002 — empty description");
        assertThat(hasMainComments(history, "")).as("Empty description must remain empty").isTrue();
        String description = "Змінений опис <b>текст</b> & «виріб» " + UUID.randomUUID();
        data.changeDescription(description);
        history.open();
        history.attachScreenshot("TC-NSP-HIST-CMT-UI-002 — edited DONE description");
        assertSoftly(soft -> {
            soft.assertThat(hasMainComments(history, description)).as("Updated DONE description in both Comment cells").isTrue();
            soft.assertThat(history.resourceOperationHasComment(data.items.getFirst().getName(), "Використано", data.sibling.getDescription()))
                    .as("Sibling comment unaffected").isTrue();
            soft.assertThat(history.resourceOperationHasComment(data.items.getFirst().getName(), "Використано", data.main.getProduct()))
                    .as("Product name does not replace description").isFalse();
        });
    }

    private boolean hasMainComments(OperationHistoryPage history, String comment) {
        // The second resource has exactly one USED operation, so an empty sibling cannot mask a failure.
        return history.resourceOperationHasComment(data.items.get(1).getName(), "Використано", comment)
                && history.resourceOperationHasComment(data.items.getFirst().getName(), "Використано", comment);
    }

    private void prepare(NonSeriesProductionStatus status, String description) {
        page.setViewportSize(1920, 1080);
        data = new NonSeriesHistoryCommentFixture(testContext, apiExecutor);
        data.prepare(status, description);
        var cookies = getPlaywrightSessionProvider().getSession(UserRole.ADMIN.getUsername(), UserRole.ADMIN.getPassword());
        injectSessionCookies(cookies, URI.create(ConfigProvider.getBaseUrl()).getHost());
        injectWorkspaceView(UserRole.ADMIN, data.storageId);
    }
}
