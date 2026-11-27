package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.enums.UserRole;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.models.request.RelocationOutputRequest;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.RelocationCreateInputPage;
import com.erp.pages.RelocationCreateOutputPage;
import com.erp.pages.RelocationPage;
import com.erp.tests.support.ReceivedDateJournalLookup;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Current receipt date without modal")
public class RelocationReceivedDateUiTest extends BaseUITest {

    private static final ZoneId KYIV = ZoneId.of("Europe/Kyiv");

    private com.erp.fixtures.ReceivedDateFixture fixture;
    private ResourceFixture resources;
    private StorageFixture storages;
    private Long senderId;
    private Long recipientId;
    private String recipientName;
    private Long resourceId;
    private Long supplierId;
    private String resourceName;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new com.erp.fixtures.ReceivedDateFixture(testContext, apiExecutor);
        fixture.prepareOwned();
        storages = new StorageFixture(testContext, apiExecutor);
        senderId = fixture.sender.getId(); recipientId = fixture.recipient.getId();
        recipientName = fixture.recipient.getName(); supplierId = fixture.supplier.getId();
        resourceId = fixture.product.getId(); resourceName = fixture.product.getName();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, recipientId);
        browserContext.setDefaultTimeout(20000);
    }

    @BeforeMethod(alwaysRun = true)
    @Override
    public void testSetup() {
        super.testSetup();
        new RelocationPage(page).open();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.selectWorkspaceByName(recipientName);
        assertThat(sidebar.getSelectedLocationName()).contains(recipientName);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupReceivedDateUiStorages() {
        if (fixture != null) fixture.cleanupOwned();
    }

    @Test
    @TestCaseId("TC-UI-REL-RECEIVED-DATE-002")
    @Description("Форма «Отримано» зберігає обрану вчорашню дату в журналі, а не сьогоднішню.")
    public void receiveFormUsesChosenDateInReceivedJournal() {
        LocalDate selected = LocalDate.now(KYIV).minusDays(1);
        String marker = "ui-receive-selected-date-" + System.nanoTime();
        String supplierName = storages.getById(UserRole.ADMIN, supplierId).getName();

        RelocationCreateInputPage form = new RelocationPage(page).open().clickReceive();
        form.attachScreenshot("Received date — external form");
        form.fillDate(selected.toString())
                .selectSourceByName(supplierName)
                .selectResourceByName(resourceName)
                .fillQuantity(0, "1")
                .fillDescription(marker)
                .submit();
        page.waitForURL("**/relocations");

        RelocationResponse received = ReceivedDateJournalLookup.byDescription(
                fixture, UserRole.ADMIN, recipientId, resourceId, marker);
        assertThat(received).as("Отримання після submit форми").isNotNull();
        assertThat(received.getReceivedAt()).isNotNull();
        assertThat(received.getReceivedAt().atZone(KYIV).toLocalDate()).isEqualTo(selected);
    }

    @Test
    @TestCaseId("TC-UI-REL-RECEIVED-DATE-003")
    @Description("Форма видачі назовні зберігає обрану дату в журналі «Отримано» отримувача.")
    public void externalSendFormUsesChosenDateInReceivedJournal() {
        LocalDate selected = LocalDate.now(KYIV).minusDays(1);
        String marker = "ui-send-external-selected-date-" + System.nanoTime();
        Long externalId = supplierId;
        String externalName = storages.getById(UserRole.ADMIN, externalId).getName();
        fixture.seedBatchOnStorage(recipientId, resourceId, 5.0, fixture.marker + "-external-send");

        RelocationCreateOutputPage form = new RelocationPage(page).open().clickSend();
        form.attachScreenshot("Received date — external form");
        form.fillDate(selected.toString())
                .selectRecipientByLabel(externalName)
                .selectOutputResourceByName(resourceName)
                .fillOutputQuantity("1")
                .fillInvoiceIssuerDefaults()
                .fillDescription(marker)
                .confirmSend();

        RelocationResponse received = ReceivedDateJournalLookup.byDescription(
                fixture, UserRole.ADMIN, externalId, resourceId, marker);
        assertThat(received).as("Зовнішня видача після submit форми").isNotNull();
        assertThat(received.getReceivedAt()).isNotNull();
        assertThat(received.getReceivedAt().atZone(KYIV).toLocalDate()).isEqualTo(selected);
    }

    @Test
    @TestCaseId("TC-UI-REL-RECEIVED-DATE-001")
    @Description("Один UI-клік «Прийняти» без модалки/вибору дати; FINISHED сьогодні, дата надсилання збережена. Відомий дефект dev 29.10.2026: відкривається модалка з коментарем і підтвердженням, хоча поля вибору дати вже немає.")
    public void recipientAcceptsImmediatelyWithCurrentDate() {
        LocalDate today = LocalDate.now(KYIV);
        var sent = fixture.sendOwned(today.minusDays(2));
        var sibling = fixture.sendOwned(today.minusDays(1));
        double before = fixture.stock(fixture.recipient, fixture.product);
        RelocationPage journal = new RelocationPage(page).open().openInTransitTab();
        journal.selectPageSize(500);
        journal.attachScreenshot("TC-UI-REL-RECEIVED-DATE-001 — before acceptance");
        journal.clickAcceptWithoutDateDialog(sent.getDescription());
        journal.attachScreenshot("TC-UI-REL-RECEIVED-DATE-001 — after one click");
        assertThat(journal.hasAcceptDateDialog()).as("Модалка прийому має бути відсутня").isFalse();
        page.waitForCondition(() -> fixture.saved(sent.getId()).getState() == com.erp.enums.RelocationState.FINISHED,
                new com.microsoft.playwright.Page.WaitForConditionOptions().setTimeout(15000));
        var received = fixture.saved(sent.getId());
        assertThat(received.getState()).isEqualTo(com.erp.enums.RelocationState.FINISHED);
        assertThat(received.getDate()).isEqualTo(sent.getDate());
        assertThat(received.getReceivedAt()).isNotNull();
        assertThat(received.getReceivedAt().atZone(KYIV).toLocalDate()).isEqualTo(today);
        assertThat(fixture.stock(fixture.recipient, fixture.product)).isEqualTo(before + 1);
        assertThat(fixture.saved(sibling.getId()).getState()).isEqualTo(com.erp.enums.RelocationState.CREATED);
        assertThat(fixture.stock(fixture.control, fixture.product)).isEqualTo(7);
        journal.open().openInTransitTab();
        assertThat(journal.isRowWithTextVisible(sent.getDescription())).isFalse();
        journal.openReceivedHistoryTab();
        assertThat(journal.isRowWithTextVisible(sent.getDescription())).isTrue();
        journal.attachScreenshot("TC-UI-REL-RECEIVED-DATE-001 — received after reload");
    }
}
