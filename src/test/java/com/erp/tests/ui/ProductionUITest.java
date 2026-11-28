package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.ProductionFixture;
import com.erp.fixtures.ProductionLocationColumnFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.query.ProductionJournalQuery;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.pages.ProductionPage;
import com.erp.utils.helpers.ProductionJournalUiVerification;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI smoke tests for the Production Journal page.
 *
 * TC-UI-PROD-001 — the generated location owner opens the production journal, verifies key UI sections
 * and that production records are displayed in the table.
 */
@Slf4j
@Epic("Production")
@Feature("Production Journal UI")
public class ProductionUITest extends BaseUITest {

    private static final UserRole JOURNAL_OWNER = UserRole.DYNAMIC_LOCATION_OWNER;

    private ProductionFixture productionFixture;
    private ProductionLocationColumnFixture journalData;
    private UserFixture users;
    private boolean ownerBound;
    private long storageId;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        journalData = new ProductionLocationColumnFixture(testContext, apiExecutor);
        journalData.prepareSingleLocation();
        var location = journalData.getLocations().getFirst();
        storageId = location.getId();

        users = new UserFixture(testContext, apiExecutor);
        var owner = users.createBusinessActor(getPlaywrightSessionProvider(),
                BusinessRole.BUSINESS_UNIT_OWNER, List.of(location));
        apiExecutor.setSessionForRole(JOURNAL_OWNER, owner.username(), owner.password());
        ownerBound = true;
        productionFixture = new ProductionFixture(testContext, apiExecutor, JOURNAL_OWNER);
        injectSessionCookies(cachedSessionCookies(JOURNAL_OWNER), sessionCookieDomain());
        injectWorkspaceView(JOURNAL_OWNER, storageId);
        browserContext.addInitScript(
                "localStorage.setItem('" + ProductionPage.pageSizeStorageKey() + "', '"
                        + ProductionJournalQuery.DEFAULT_UI_PAGE_SIZE + "');");
        log.info("Generated owner session injected for isolated production storage {}", storageId);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupJournal() {
        try {
            if (journalData != null) journalData.cleanup();
        } finally {
            try {
                if (ownerBound) apiExecutor.restoreDefaultSessionForRole(JOURNAL_OWNER);
            } finally {
                if (users != null) users.deactivateTrackedUsers();
            }
        }
    }

    @Test
    @TestCaseId("TC-UI-PROD-001")
    @Story("Production Journal — page structure and data smoke")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Створений керівник відкриває журнал виробництва власної тестової локації (/production).
            Підготовка створює один серійний запис через техкарту й штатний запуск виробництва.
            Перевіряється наявність:
            — кнопок «Виготовлення» та «Розбір»
            — фільтрів: поле «Продукт», «Період» (DateRangePicker), кнопка «Очистити»
            — таблиці з записами виробництва (не порожній стан «Нічого не знайдено»)
            — відповідність відображених рядків останнім записам з API (перша сторінка, сортування за датою)
            Додатково робиться скріншот сторінки.
            """)
    public void productionJournalPageSmokeTest() {
        log.info("TC-UI-PROD-001: Opening Production Journal");

        ProductionPage productionPage = new ProductionPage(page);
        productionPage.open();

        productionPage.attachScreenshot("Production Journal — initial load");

        assertThat(productionPage.isManufacturingButtonVisible())
                .as("Кнопка «Виготовлення» має бути видимою")
                .isTrue();

        assertThat(productionPage.isDisassembleButtonVisible())
                .as("Кнопка «Розбір» має бути видимою")
                .isTrue();

        assertThat(productionPage.isProductFilterVisible())
                .as("Поле фільтру «Продукт» має бути видимим")
                .isTrue();

        assertThat(productionPage.isPeriodFilterVisible())
                .as("Фільтр «Період» має бути видимим")
                .isTrue();

        assertThat(productionPage.isClearButtonVisible())
                .as("Кнопка «Очистити» має бути видимою")
                .isTrue();

        assertThat(productionPage.isProductionTableVisible())
                .as("Контейнер таблиці виробництва має бути видимим")
                .isTrue();

        assertThat(productionPage.isJournalLoadErrorVisible())
                .as("Помилка завантаження журналу виробництва не повинна відображатися")
                .isFalse();

        assertThat(productionPage.isEmptyStateVisible())
                .as("Порожній стан «Нічого не знайдено» не повинен відображатися")
                .isFalse();

        assertThat(productionPage.hasProductionRecords())
                .as("Журнал виробництва має містити принаймні один запис у таблиці")
                .isTrue();

        assertThat(productionPage.getProductionRecordCount())
                .as("Кількість рядків у таблиці виробництва")
                .isGreaterThan(0);

        Allure.step("Перевірити опорний запис журналу проти API (перша сторінка)", () -> {
            int pageSize = productionPage.getSelectedPageSize();
            ProductionJournalQuery query = ProductionJournalQuery.uiDefaults(storageId)
                    .toBuilder()
                    .pageSize(pageSize)
                    .build();

            List<ManufacturingItemResponse> apiPage = productionFixture.getJournalPage(query);
            Long createdProductionId = journalData.getRecords().getFirst().getId();
            assertThat(apiPage)
                    .as("API має повернути створений запис виробництва для storageId=%s", storageId)
                    .extracting(ManufacturingItemResponse::getId)
                    .containsExactly(createdProductionId);

            ManufacturingItemResponse anchor = apiPage.getFirst();
            ProductionJournalUiVerification.assertJournalMatchesApi(
                    productionPage,
                    productionFixture,
                    query,
                    anchor,
                    "Опорний запис (перший на сторінці API) має відображатися на UI");

            Allure.parameter("storageId", storageId);
            Allure.parameter("pageSize", pageSize);
            Allure.parameter("anchorProductionId", anchor.getId());
            Allure.parameter("anchorBatchNumber", anchor.getBatchNumber());
            if (anchor.getProduct() != null) {
                Allure.parameter("anchorProduct", anchor.getProduct().getName());
            }
        });

        productionPage.attachScreenshot("Production Journal — all assertions passed");

        Allure.parameter("User", apiExecutor.usernameForRole(JOURNAL_OWNER));
        Allure.parameter("URL", productionPage.currentUrl());

        log.info("TC-UI-PROD-001 PASSED — url: {}", productionPage.currentUrl());
    }
}
