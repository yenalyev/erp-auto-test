package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.models.query.RelocationJournalQuery;
import com.erp.models.response.EquipmentResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.RelocationPage;
import com.erp.test_context.ContextKey;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.BusinessCalendar;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI: журнал Видати/Отримати — фільтри Продукт/Обладнання та стабільність пагінації.
 */
@Slf4j
@Epic("Relocation")
@Feature("Relocation UI")
@Story("WMS journal filters and pagination")
public class RelocationWmsJournalUiTest extends BaseUITest {

    private static final String RESOURCE_PREFIX = "ui-wms-flt-";

    private RelocationFixture relocationFixture;
    private ResourceFixture resourceFixture;
    private EquipmentFixture equipmentFixture;

    private long storageId;
    private ResourceResponse activeResource;
    private ResourceResponse archivedResource;
    private EquipmentResponse equipment;
    private Long archivedResourceId;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        equipmentFixture = new EquipmentFixture(testContext, apiExecutor);

        relocationFixture.prepareContext();
        resourceFixture.fetchSharedUnit(3);
        resourceFixture.fetchSharedResourceCategory();
        equipmentFixture.prepareCategoryContext();

        storageId = ConfigProvider.getPrimaryTestLocationId();
        activeResource = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "act-");
        archivedResource = resourceFixture.createUniqueResource(RESOURCE_PREFIX + "arch-");
        archivedResourceId = archivedResource.getId();

        Long categoryId = testContext.get(ContextKey.EQUIPMENT_CATEGORY_ID);
        equipment = equipmentFixture.createEquipmentOnStorage(UserRole.ADMIN, storageId, categoryId);

        injectSessionCookies(cachedSessionCookies(UserRole.PRIMARY_LOCATION_OWNER), sessionCookieDomain());
        injectWorkspaceView(UserRole.PRIMARY_LOCATION_OWNER, storageId);
    }

    @AfterClass(alwaysRun = true)
    public void reactivateArchivedResource() {
        if (archivedResourceId != null) {
            try {
                resourceFixture.unarchive(UserRole.ADMIN, archivedResourceId);
            } catch (Exception e) {
                log.warn("Failed to unarchive resource {}: {}", archivedResourceId, e.getMessage());
            }
        }
    }

    @Test(priority = 10)
    @TestCaseId("TC-WMS-005")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            REQ-WMS-006 AC-04 / CPMA-430: фільтри «Продукт» (активні+архівні) та «Обладнання»
            на сторінці Видати/Отримати дозволяють обрати значення й застосувати фільтрацію.
            """)
    public void productAndEquipmentFiltersAcceptActiveArchivedAndEquipment() {
        assertThat(resourceFixture.deactivate(UserRole.ADMIN, archivedResourceId).statusCode())
                .as("deactivate archived resource")
                .isEqualTo(200);
        assertThat(resourceFixture.getPage(UserRole.ADMIN, false, shortName(archivedResource.getName()))
                        .stream()
                        .map(ResourceResponse::getId))
                .as("деактивований ресурс у словнику (isActive=false) — джерело для фільтра «Продукт»")
                .contains(archivedResourceId);

        RelocationPage journal = new RelocationPage(page).open().waitForJournalDataSettled();
        journal.attachScreenshot("TC-WMS-005 — journal filters initial");

        assertThat(journal.isProductFilterVisible()).as("Фільтр «Продукт» видимий").isTrue();
        journal.filterByProduct(shortName(activeResource.getName()));
        assertThat(journal.isJournalLoadErrorVisible()).as("Після фільтра активного продукту").isFalse();
        journal.attachScreenshot("TC-WMS-005 — active product filter");

        journal = new RelocationPage(page).open().waitForJournalDataSettled();
        journal.filterByExactProduct(archivedResource.getName());
        assertThat(journal.isJournalLoadErrorVisible()).as("Після фільтра архівного продукту").isFalse();
        journal.attachScreenshot("TC-WMS-005 — archived product filter");

        journal.selectEquipmentType();
        assertThat(journal.isEquipmentFilterVisible()).as("Фільтр «Обладнання» видимий у відповідному режимі").isTrue();
        journal.filterByEquipment(shortName(equipment.getName()));
        assertThat(journal.isJournalLoadErrorVisible()).as("Після фільтра обладнання").isFalse();
        journal.attachScreenshot("TC-WMS-005 — equipment filter");
    }

    @Test(priority = 20)
    @TestCaseId("TC-WMS-006")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            REQ-WMS-006 AC-03 / CPMA-463: на табі «Отримано» перші 25 елементів при pageSize=25
            збігаються з першими 25 при pageSize=100 (порядок стабільний).
            """)
    public void receivedTabPaginationKeepsStableFirstRows() {
        ensureReceivedRowsAtLeast(27);
        RelocationPage journal = new RelocationPage(page).open().openReceivedTab();
        if (journal.getSelectedPageSize() != 25) journal.selectPageSize(25);
        page.waitForCondition(() -> journal.getDisplayedRelocationIds().size() == 25);
        assertThat(journal.isJournalLoadErrorVisible()).isFalse();
        List<Long> firstPage = journal.getDisplayedRelocationIds();
        assertThat(firstPage).hasSize(25);
        journal.attachScreenshot("TC-WMS-006 — pageSize 25");

        journal.selectPageSize(100);
        page.waitForCondition(() -> journal.getDisplayedRelocationIds().size() > firstPage.size());
        List<Long> largerPage = journal.getDisplayedRelocationIds();
        journal.attachScreenshot("TC-WMS-006 — pageSize 100");

        assertThat(largerPage.size())
                .as("pageSize=100 показує більше рядків, ніж pageSize=25")
                .isGreaterThan(firstPage.size());
        assertThat(largerPage.subList(0, firstPage.size()))
                .as("Перші 25 ID при pageSize=100 збігаються з pageSize=25")
                .containsExactlyElementsOf(firstPage);
    }

    private void ensureReceivedRowsAtLeast(int minRows) {
        var today = BusinessCalendar.today();
        var query = RelocationJournalQuery.receivedHistoryUi(storageId).toBuilder()
                .startDate(today.minusMonths(1)).endDate(today).build();
        long current = relocationFixture.getJournalTotalElements(query,
                UserRole.PRIMARY_LOCATION_OWNER);
        if (current >= minRows) {
            return;
        }
        long toCreate = minRows - current + 2;
        Long resourceId = activeResource.getId();
        for (int i = 0; i < toCreate; i++) {
            String batch = RelocationDataFactory.uniqueBatchNumber();
            relocationFixture.createExternalReceive(UserRole.PRIMARY_LOCATION_OWNER, storageId, resourceId, 1.0, batch);
        }
    }

    private static String shortName(String name) {
        if (name == null) {
            return "";
        }
        return name.length() > 16 ? name.substring(0, 16) : name;
    }
}
