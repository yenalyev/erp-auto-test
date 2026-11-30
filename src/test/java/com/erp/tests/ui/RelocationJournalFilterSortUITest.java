package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.fixtures.RelocationFixture;
import com.erp.models.query.RelocationJournalQuery;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.RelocationPage;
import com.erp.test_context.ContextKey;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.RelocationJournalUiVerification;
import com.microsoft.playwright.Response;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Relocation")
@Feature("Relocation journal — filter and sort UI")
public class RelocationJournalFilterSortUITest extends BaseUITest {

    private static final String SENT_RELOCATIONS_TABLE_ID = "sent-relocations";

    private RelocationFixture fixture;
    private long storageId;
    private long secondaryTestLocationId;
    private Long unitStorageId;
    private Long resourceId;
    private String resourceName;
    private String productSearchTerm;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new RelocationFixture(testContext, apiExecutor);
        fixture.prepareContext();
        storageId = ConfigProvider.getPrimaryTestLocationId();
        secondaryTestLocationId = ConfigProvider.getSecondaryTestLocationId();
        unitStorageId = testContext.get(ContextKey.RELOCATION_UNIT_STORAGE_ID);
        resourceId = testContext.get(ContextKey.RELOCATION_RESOURCE_ID);
        List<ResourceResponse> resources = testContext.get(ContextKey.SHARED_AVAILABLE_RESOURCES);
        ResourceResponse resource = resources.get(0);
        resourceName = resource.getName();
        productSearchTerm = resourceName.length() >= 4
                ? resourceName.substring(0, Math.min(resourceName.length(), 8))
                : resourceName;

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
    }

    private void injectRoleSession(UserRole role, long selectedStorageId) {
        injectSessionCookies(cachedSessionCookies(role), sessionCookieDomain());
        injectWorkspaceView(role, selectedStorageId);
        browserContext.addInitScript(
                "localStorage.setItem('" + RelocationPage.pageSizeStorageKey(SENT_RELOCATIONS_TABLE_ID) + "', '25');");
    }

    @Test
    @TestCaseId({
            "TC-UI-REL-009",
            "TC-WMS-007"
    })
    @Story("Filter and sort on sent history")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Видано: фільтр за продуктом + сортування за «До».
            Два нові переміщення (різні отримувачі) мають потрапити у повний відфільтрований набір,
            а перша сторінка UI — відображатися у тому ж порядку, що й GET /relocations.
            """)
    public void sentHistoryProductFilterAndRecipientSort() {
        long timestamp = System.currentTimeMillis();
        String markerToOwner2 = "ui-rel-flt-sort-A-" + timestamp;
        String markerToUnit = "ui-rel-flt-sort-B-" + timestamp;
        double amount = 3.0;

        fixture.ensureStock(storageId, resourceId, 50.0);

        RelocationResponse sendToOwner2 = Allure.step("API: видати ресурс на другий створений склад", () ->
                fixture.createSendWithDescription(
                        UserRole.PRIMARY_LOCATION_OWNER, storageId, secondaryTestLocationId, resourceId, amount, markerToOwner2));

        Allure.step("API: підтвердити видачу (FINISHED)", () ->
                fixture.resolve(
                        UserRole.SECONDARY_LOCATION_OWNER, sendToOwner2.getId(), secondaryTestLocationId,
                        RelocationState.FINISHED, markerToOwner2));

        RelocationResponse sendToUnit = Allure.step("API: видача на UNIT", () ->
                fixture.createSendWithDescription(
                        UserRole.PRIMARY_LOCATION_OWNER, storageId, unitStorageId, resourceId, amount, markerToUnit));

        assertThat(sendToUnit.getState()).as("EXTERNAL recipient does not require confirmation")
                .isEqualTo(RelocationState.AUTO_FINISHED);

        String recipientOwner2 = sendToOwner2.getRecipient().getName();
        String recipientUnit = sendToUnit.getRecipient().getName();
        Allure.parameter("secondRecipientMarker", markerToOwner2);
        Allure.parameter("markerToUnit", markerToUnit);
        Allure.parameter("secondRecipient", recipientOwner2);
        Allure.parameter("recipientUnit", recipientUnit);
        Allure.parameter("productSearchTerm", productSearchTerm);

        RelocationPage relocationPage = Allure.step("Відкрити журнал переміщень → Видано", () -> {
            RelocationPage journal = new RelocationPage(page).open().openSentTab();
            assertThat(journal.isJournalLoadErrorVisible())
                    .as("Журнал не повинен показувати помилку завантаження")
                    .isFalse();
            journal.attachScreenshot("TC-UI-REL-009 — sent tab initial");
            return journal;
        });

        Allure.step("Застосувати фільтр продукту «" + productSearchTerm + "»", () -> {
            relocationPage.filterByProduct(productSearchTerm);
            relocationPage.attachScreenshot("TC-UI-REL-009 — product filter applied");
        });

        RelocationJournalQuery filteredQuery = RelocationJournalQuery.sentHistoryUi(storageId)
                .toBuilder()
                .productId(resourceId)
                .build();

        Allure.step("Перевірити, що тестові переміщення є у повному відфільтрованому наборі", () -> {
            RelocationJournalUiVerification.assertFilteredRowsContainRelocationIds(
                    fixture, filteredQuery, UserRole.PRIMARY_LOCATION_OWNER,
                    List.of(sendToOwner2.getId(), sendToUnit.getId()));
        });

        Response sorted = Allure.step("Сортувати за колонкою «До» (recipient.name ASC)", () -> {
            var response = relocationPage.sortByRecipientAscending();
            relocationPage.attachScreenshot("TC-UI-REL-009 — sorted by recipient ASC");
            return response;
        });

        var requestParams = Arrays.stream(URI.create(sorted.url()).getQuery().split("&"))
                .map(pair -> pair.split("=", 2))
                .collect(Collectors.toMap(pair -> pair[0], pair -> pair.length == 2 ? pair[1] : "", (first, next) -> first));
        var sortedQuery = filteredQuery.toBuilder()
                .sortField(RelocationJournalQuery.SortField.RECIPIENT_NAME)
                .pageSize(Integer.parseInt(requestParams.get("size")));
        if (requestParams.containsKey("startDate")) sortedQuery.startDate(LocalDate.parse(requestParams.get("startDate")));
        if (requestParams.containsKey("endDate")) sortedQuery.endDate(LocalDate.parse(requestParams.get("endDate")));
        List<Long> expectedOrder = fixture.getJournalPage(sortedQuery.build(),
                UserRole.PRIMARY_LOCATION_OWNER).stream().map(RelocationResponse::getId).toList();
        assertThat(expectedOrder).isNotEmpty();
        page.waitForCondition(() -> relocationPage.getDisplayedRelocationIds().equals(expectedOrder));
        assertThat(relocationPage.getDisplayedRelocationIds())
                .as("Порядок переміщень у журналі «Видано» збігається з API після сортування за отримувачем")
                .containsExactlyElementsOf(expectedOrder);
    }
}
