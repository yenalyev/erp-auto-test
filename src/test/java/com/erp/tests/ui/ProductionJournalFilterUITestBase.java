package com.erp.tests.ui;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.ProductionFixture;
import com.erp.fixtures.TechMapMultiOutputFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.common.ProductionJournalFilterScenario;
import com.erp.models.query.ProductionJournalQuery;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.ProductionPage;
import com.erp.utils.helpers.ProductionJournalFilterCatalog;
import com.erp.utils.helpers.ProductionJournalUiVerification;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

abstract class ProductionJournalFilterUITestBase extends BaseUITest {

    protected ProductionFixture productionFixture;
    protected ProductionJournalFilterCatalog catalog;
    protected long storageId;
    private TechMapMultiOutputFixture journalData;
    private UserFixture journalUsers;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        journalData = new TechMapMultiOutputFixture(testContext, apiExecutor);
        journalData.prepare();
        ResourceResponse controlProduct = journalData.first;
        journalData.useDailyReportStockCategory();
        journalData.seedStock();
        storageId = journalData.location.getId();
        assertThat(journalData.first.getCategory().getId()).isNotEqualTo(controlProduct.getCategory().getId());
        LocalDate today = LocalDate.now();
        long controlId = seedProduction("journal-control", controlProduct, today.minusDays(2));
        long targetId = seedProduction("journal", journalData.first, today);

        journalUsers = new UserFixture(testContext, apiExecutor);
        var owner = journalUsers.createBusinessActor(getPlaywrightSessionProvider(),
                BusinessRole.BUSINESS_UNIT_OWNER, List.of(journalData.location));
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, owner.username(), owner.password());
        productionFixture = new ProductionFixture(testContext, apiExecutor, UserRole.DYNAMIC_LOCATION_OWNER);
        assertThat(productionFixture.getJournalPage(ProductionJournalQuery.uiDefaults(storageId)))
                .extracting(ManufacturingItemResponse::getId).containsExactly(targetId, controlId);
        catalog = ProductionJournalFilterCatalog.load(productionFixture, storageId);

        injectSessionCookies(getPlaywrightSessionProvider().getSession(owner.username(), owner.password()),
                sessionCookieDomain());
        injectWorkspaceView(owner.username(), storageId);
        browserContext.addInitScript(
                "localStorage.setItem('" + ProductionPage.pageSizeStorageKey() + "', '"
                        + ProductionJournalQuery.DEFAULT_UI_PAGE_SIZE + "');");
    }

    private long seedProduction(String suffix, ResourceResponse product, LocalDate date) {
        var map = journalData.create(journalData.mapRequest(suffix, journalData.raw,
                List.of(new ResourceUsageRequest(product.getId(), 1.0))));
        var create = ProductionDataFactory.buildCreateRequest(map, 1, date, journalData.marker + "-" + suffix);
        var saved = apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_POST_CREATE, UserRole.ADMIN,
                create, String.valueOf(storageId));
        journalData.trackProductions(saved, storageId);
        assertThat(saved.statusCode()).as(saved.asString()).isEqualTo(200);
        return saved.jsonPath().getLong("[0].id");
    }

    @AfterClass(alwaysRun = true)
    public void cleanOwnJournal() {
        if (journalUsers != null) {
            apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER);
            journalUsers.deactivateTrackedUsers();
        }
        if (journalData != null) {
            journalData.cleanup();
        }
    }

    /**
     * Full UI flow: open journal, apply filters with visibility checks, attach screenshots,
     * then cross-verify table rows against API.
     */
    protected void runFilterUiScenario(String testCaseId, ProductionJournalFilterScenario scenario) {
        attachScenarioParameters(scenario);

        ProductionPage productionPage = Allure.step("Відкрити журнал виробництва (/production)", () -> {
            ProductionPage journal = new ProductionPage(page).open();
            assertJournalControlsVisible(journal);
            journal.attachScreenshot(testCaseId + " — journal initial");
            return journal;
        });

        Allure.step("Очистити фільтри", () -> {
            productionPage.clearFilters();
            productionPage.attachScreenshot(testCaseId + " — filters cleared");
        });

        Allure.step("Застосувати фільтри на UI: «" + scenario.name() + "»", () -> {
            applyFiltersOnUi(productionPage, scenario);
            assertFiltersReflectedOnUi(productionPage, scenario);
            productionPage.attachScreenshot(testCaseId + " — filters applied");
        });

        Allure.step("Перевірити таблицю журналу проти API", () -> {
            ProductionJournalUiVerification.assertJournalMatchesApi(
                    productionPage,
                    productionFixture,
                    scenario.query(),
                    scenario.anchor(),
                    "UI-таблиця має збігатися з GET /productions для фільтра «" + scenario.name() + "»");
            productionPage.attachScreenshot(testCaseId + " — verification passed");
        });
    }

    @Step("Перевірити наявність елементів журналу виробництва")
    private void assertJournalControlsVisible(ProductionPage productionPage) {
        assertThat(productionPage.isManufacturingButtonVisible())
                .as("Кнопка «Виготовлення» має бути видимою")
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
                .as("Таблиця журналу має бути видимою")
                .isTrue();
        assertThat(productionPage.isJournalLoadErrorVisible())
                .as("Помилка завантаження журналу не повинна відображатися")
                .isFalse();
    }

    private void applyFiltersOnUi(ProductionPage productionPage,
                                  ProductionJournalFilterScenario scenario) {
        ProductionPage.ProductionJournalFilterState filterState =
                new ProductionPage.ProductionJournalFilterState(
                        scenario.productTerm(),
                        scenario.categoryName(),
                        scenario.startDate(),
                        scenario.endDate());
        productionPage.applyFilters(filterState);
    }

    private void assertFiltersReflectedOnUi(ProductionPage productionPage,
                                            ProductionJournalFilterScenario scenario) {
        if (scenario.productTerm() != null) {
            assertThat(productionPage.getProductFilterValue())
                    .as("Значення поля «Продукт»")
                    .contains(scenario.productTerm());
        }
        if (scenario.startDate() != null) {
            assertThat(productionPage.getDateFromValue())
                    .as("Дата початку періоду")
                    .isEqualTo(scenario.startDate().toString());
        }
        if (scenario.endDate() != null) {
            assertThat(productionPage.getDateToValue())
                    .as("Дата кінця періоду")
                    .isEqualTo(scenario.endDate().toString());
        }
        if (scenario.categoryName() != null) {
            assertThat(productionPage.getSelectedCategoryLabel())
                    .as("Обрана категорія")
                    .contains(scenario.categoryName());
        }

        assertThat(productionPage.isJournalLoadErrorVisible())
                .as("Після застосування фільтрів не повинно бути помилки завантаження")
                .isFalse();
        assertThat(productionPage.isProductionTableVisible())
                .as("Таблиця журналу має залишатися видимою після фільтрації")
                .isTrue();
    }

    protected ProductionJournalFilterScenario requireCategoryScenario(
            Optional<ProductionJournalFilterScenario> scenario) {
        return scenario.orElseThrow(() ->
                new SkipException("Немає записів виробництва з відомою категорією для UI-тесту фільтра"));
    }

    private void attachScenarioParameters(ProductionJournalFilterScenario scenario) {
        Allure.parameter("filter", scenario.name());
        Allure.parameter("anchorProductionId", scenario.anchor().getId());
        if (scenario.productTerm() != null) {
            Allure.parameter("productTerm", scenario.productTerm());
        }
        if (scenario.startDate() != null) {
            Allure.parameter("startDate", scenario.startDate());
        }
        if (scenario.endDate() != null) {
            Allure.parameter("endDate", scenario.endDate());
        }
        if (scenario.categoryId() != null) {
            Allure.parameter("categoryId", scenario.categoryId());
            Allure.parameter("categoryName", scenario.categoryName());
        }
    }
}
