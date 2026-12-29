package com.erp.tests.framework;

import com.erp.fixtures.StorageRegionArchiveFixture.Scenario;
import com.erp.models.response.StorageResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.BattalionInternalRequestPage;
import com.erp.pages.EquipmentDetailDialog;
import com.erp.pages.EquipmentDictionaryPage;
import com.erp.pages.LogisticsPage;
import com.erp.pages.LowValueWriteOffExportPage;
import com.erp.pages.NonSeriesTransferPage;
import com.erp.pages.OperationHistoryTabsPage;
import com.erp.pages.ProductionAnalyticsPage;
import com.erp.pages.ProjectProductionListPage;
import com.erp.pages.RelocationFiltersPage;
import com.erp.pages.RelocationPage;
import com.erp.pages.StorageRegionArchivePage;
import com.erp.pages.UnitManagementPage;
import com.erp.pages.UsersAdminPage;
import com.erp.tests.ui.BaseUITest;
import com.erp.tests.ui.DisassembleBatchNumberUiTest;
import com.erp.tests.ui.DisassembleComponentBatchUiTest;
import com.erp.tests.ui.DisassembleExcelExportUiTest;
import com.erp.tests.ui.ProductionResponsiveUiTest;
import com.erp.tests.ui.TechMapMultiOutputUiTest;
import com.erp.tests.ui.FlyPointsUiTest;
import com.erp.tests.ui.InventoryCommentUiTest;
import com.erp.tests.ui.LowValueWriteOffEditTest;
import com.erp.tests.ui.LowValueWriteOffExportUiTest;
import com.erp.tests.ui.LowValueWriteOffFormChangesTest;
import com.erp.tests.ui.LowValueWriteOffTest;
import com.erp.tests.ui.ProductionAlternativeBatchUiTest;
import com.erp.tests.ui.RelocationEditReturnFiltersUiTest;
import com.erp.tests.ui.RelocationFiltersUiTest;
import com.erp.tests.ui.RelocationFutureDateUiTest;
import com.erp.tests.ui.RelocationSupplierFiltersUiTest;
import com.erp.utils.helpers.XlsxWorkbookReader;
import com.microsoft.playwright.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.*;

import java.io.ByteArrayOutputStream;
import java.net.URI;
import java.nio.file.Files;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.*;

/** Local browser contracts: all requests are fulfilled in memory, without ERP credentials. */
public class PageObjectContractTest {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    @BeforeClass
    public void startBrowser() {
        playwright = Playwright.create();
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(true);
        String channel = System.getProperty("framework.browser.channel");
        if (channel != null && !channel.isBlank()) options.setChannel(channel);
        browser = playwright.chromium().launch(options);
    }

    @BeforeMethod
    public void createPage() {
        context = browser.newContext(new Browser.NewContextOptions().setAcceptDownloads(true));
        page = context.newPage();
        page.setDefaultTimeout(2_000);
        page.route("**/*", route -> route.fulfill(new Route.FulfillOptions()
                .setContentType("text/html; charset=utf-8").setBody("<html><body></body></html>")));
        page.navigate("https://framework.invalid/", new Page.NavigateOptions().setTimeout(10_000));
    }

    @AfterMethod(alwaysRun = true)
    public void closePage() {
        if (context != null) context.close();
    }

    @AfterClass(alwaysRun = true)
    public void stopBrowser() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    @DataProvider
    public Object[][] browserTimezones() {
        return new Object[][] {
                {DisassembleBatchNumberUiTest.class, "2026-11-28", "2026-07-01"},
                {DisassembleComponentBatchUiTest.class, "2026-11-28", "2026-07-01"},
                {DisassembleExcelExportUiTest.class, "2026-11-28", "2026-07-01"},
                {ProductionResponsiveUiTest.class, "2026-11-28", "2026-07-01"},
                {TechMapMultiOutputUiTest.class, "2026-11-28", "2026-07-01"},
                {FlyPointsUiTest.class, "2026-11-28", "2026-07-01"},
                {InventoryCommentUiTest.class, "2026-11-28", "2026-07-01"},
                {LowValueWriteOffEditTest.class, "2026-11-28", "2026-07-01"},
                {LowValueWriteOffExportUiTest.class, "2026-11-28", "2026-07-01"},
                {LowValueWriteOffFormChangesTest.class, "2026-11-28", "2026-07-01"},
                {LowValueWriteOffTest.class, "2026-11-28", "2026-07-01"},
                {ProductionAlternativeBatchUiTest.class, "2026-11-28", "2026-07-01"},
                {RelocationFiltersUiTest.class, "2026-11-28", "2026-07-01"},
                {RelocationEditReturnFiltersUiTest.class, "2026-11-28", "2026-07-01"},
                {RelocationSupplierFiltersUiTest.class, "2026-11-28", "2026-07-01"},
                {RelocationFutureDateUiTest.class, "2026-11-27", "2026-06-30"}
        };
    }

    @Test(dataProvider = "browserTimezones")
    public void browserContextUsesDeclaredCalendarAtMidnight(
            Class<? extends BaseUITest> testClass, String winterDate, String summerDate) {
        try (BrowserContext testContext = browser.newContext(BaseUITest.contextOptions(testClass))) {
            Page testPage = testContext.newPage();
            List<?> dates = (List<?>) testPage.evaluate("""
                    () => ['2026-11-27T22:00:00Z', '2026-06-30T21:00:00Z']
                        .map(timestamp => new Date(timestamp).toLocaleDateString('sv-SE'))
                    """);
            assertThat(dates).isEqualTo(List.of(winterDate, summerDate));
        }
    }

    @Test
    public void deletePermissionMustNotBeMistakenForEdit() {
        page.setContent("""
                <table><tbody><tr><td>serial-42</td><td>
                <button>Ресурси</button><button title="Видалити" onclick="window.deleted=true">X</button>
                </td></tr></tbody></table>
                """);
        assertThatThrownBy(() -> new ProjectProductionListPage(page).clickEditByRowText("serial-42"))
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("no edit action");
        assertThat(page.evaluate("window.deleted === true")).isEqualTo(false);
    }

    @Test
    public void editWorksEvenWhenActionOrderChanges() {
        page.route("**/project-production/update/42", route -> route.fulfill(new Route.FulfillOptions()
                .setContentType("text/html; charset=utf-8").setBody("""
                        <h1>Редагування проєктного виробництва</h1>
                        <form><div>Етапи виробництва<button>Додати етап</button></div></form>
                        """)));
        page.setContent("""
                <table><tbody><tr><td>serial-42</td><td>
                <button title="Редагувати" onclick="location.href='/project-production/update/42'">Edit</button>
                <button>Ресурси</button><button title="Видалити">Delete</button>
                </td></tr></tbody></table>
                """);
        new ProjectProductionListPage(page).clickEditByRowText("serial-42");
        assertThat(page.url()).endsWith("/project-production/update/42");
    }

    @Test
    public void equipmentAssignmentSelectsTheExactEmployeeFromThePickerPortal() {
        var assignment = new AtomicReference<String>();
        page.route("**/equipment/42/assignments", route -> {
            assignment.set(route.request().postData());
            route.fulfill(new Route.FulfillOptions().setStatus(200).setBody("{}"));
        });
        page.setContent("""
                <div role="dialog">
                  <h2>Майно</h2>
                  <button onclick="document.getElementById('assign').hidden = false">Закріпити за користувачем</button>
                  <p>QA Employee</p>
                  <section><h3>Історія</h3><table><tbody id="assignment-history"></tbody></table></section>
                </div>
                <div id="assign" role="dialog" hidden>
                  <h2>Закріпити майно</h2>
                  <button data-testid="equipment-assign-person" role="combobox"
                          onclick="document.getElementById('portal').hidden = false">Оберіть співробітника</button>
                  <textarea placeholder="Примітка (необовʼязково)"></textarea>
                  <button id="confirm" disabled onclick="submitAssignment()">Закріпити</button>
                </div>
                <div id="portal" hidden>
                  <input data-testid="equipment-assign-person-search" placeholder="Пошук..."
                         oninput="document.getElementById('options').hidden = this.value !== 'QA Employee'">
                  <div id="options" role="listbox" hidden>
                    <button role="option" data-testid="equipment-assign-person-option-72"
                            onclick="selectEmployee(72, this.textContent)">QA Employee backup</button>
                    <button role="option" data-testid="equipment-assign-person-option-73"
                            onclick="selectEmployee(73, this.textContent)">QA Employee</button>
                  </div>
                </div>
                <script>
                  let employee;
                  function selectEmployee(id, name) {
                    employee = {id, name};
                    document.getElementById('portal').hidden = true;
                    document.getElementById('confirm').disabled = false;
                  }
                  async function submitAssignment() {
                    const result = await fetch('/api/v1/equipment/42/assignments', {
                      method: 'POST', body: JSON.stringify({assigneeId: employee.id})
                    });
                    if (result.ok) {
                      document.getElementById('assign').hidden = true;
                      setTimeout(() => {
                        document.getElementById('assignment-history').innerHTML =
                          '<tr><td>Закріплено</td><td>' + employee.name + '</td></tr>';
                      }, 150);
                    }
                  }
                </script>
                """);

        var dialog = new EquipmentDetailDialog(page);
        assertThat(dialog.operationContains(EquipmentDetailDialog.OP_ASSIGNED, "QA Employee")).isFalse();
        dialog.assignTo("QA Employee");

        assertThat(assignment.get()).isEqualTo("{\"assigneeId\":73}");
        assertThat(dialog.operationContains(EquipmentDetailDialog.OP_ASSIGNED, "QA Employee")).isTrue();
    }

    @Test
    public void inventoryRejectionWaitsForTheStockOverlayAndTheRequestControls() {
        page.setContent("""
                <main data-page-fill>
                  <div id="loading" role="status" aria-busy="true">Завантаження...</div>
                  <section id="request" hidden>
                    <button data-testid="inventory-request-open">Запит на інвентаризацію</button>
                    <button data-testid="inventory-request-rejected-hint" onclick="
                      document.querySelector('[role=dialog]').hidden=false;
                    ">Попередній запит відхилено</button>
                  </section>
                  <div role="dialog" data-testid="inventory-request-rejected-dialog" hidden>
                    <div data-type="REJECTED">
                      <p data-testid="inventory-request-rejected-history-comment">Перевірку відкладено</p>
                    </div>
                  </div>
                </main>
                <script>
                  setTimeout(() => document.querySelector('#loading').remove(), 150);
                  setTimeout(() => document.querySelector('#request').hidden=false, 400);
                </script>
                """);

        var stock = new UnitManagementPage(page).waitForInventoryTableSettled().expectRejectedInventoryRequest();
        assertThat(stock.rejectedInventoryHintText()).isEqualTo("Перевірку відкладено");
    }

    @Test
    public void inventoryAllLocationsRetainsLocationColumnsWhenTotalHasAHint() {
        page.setContent("""
                <table>
                  <thead><tr>
                    <th>Ресурс</th>
                    <th>Всього <button data-testid="inventory-hint-total" aria-label="Підказка">i</button></th>
                    <th>Локація A</th><th>Локація B</th>
                  </tr></thead>
                  <tbody><tr><td>Тестовий ресурс</td><td>5 шт</td><td>2 шт</td><td>3 шт</td></tr></tbody>
                </table>
                """);

        var stock = new UnitManagementPage(page);
        assertThat(stock.isAllLocationsTableVisible()).isTrue();
        assertThat(stock.getLocationColumnHeaders()).containsExactly("Локація A", "Локація B");
        assertThat(stock.getResourceTotalAmount("Тестовий ресурс")).isEqualTo(5.0);
    }

    @Test
    public void writeOffExportSelectsItsCategoryAndTheJournalPageSize() {
        page.route("**/api/v1/storages/inventory/low-value-resources?*", route ->
                route.fulfill(new Route.FulfillOptions().setContentType("application/json").setBody("{}")));
        page.setContent("""
                <button role="combobox" data-testid="low-value-write-off-filter-categories"
                  onclick="document.querySelector('#categories').hidden=false">Категорії</button>
                <div id="categories" hidden>
                  <button data-testid="low-value-write-off-filter-categories-item-42" onclick="
                    window.categorySelected=true;
                    fetch('/api/v1/storages/inventory/low-value-resources?categoryIds=42');
                  ">Створена категорія</button>
                </div>
                <p id="page">Сторінка 1 з 1</p>
                <div><span>Показувати по:</span>
                  <button role="combobox" id="size" onclick="document.querySelector('#sizes').hidden=false">100</button>
                </div>
                <div id="sizes" role="listbox" hidden>
                  <button role="option" onclick="
                    document.querySelector('#size').textContent='25';
                    document.querySelector('#sizes').hidden=true;
                    document.querySelector('#page').textContent='Сторінка 1 з 2';
                    fetch('/api/v1/storages/inventory/low-value-resources?page=0&amp;size=25');
                  ">25</button>
                </div>
                <button aria-label="Наступна сторінка" onclick="
                  document.querySelector('#page').textContent='Сторінка 2 з 2';
                  document.querySelector('tbody').innerHTML='<tr><td>Створене списання</td></tr>';
                  fetch('/api/v1/storages/inventory/low-value-resources?page=1&amp;size=25');
                ">Далі</button>
                <button role="combobox" onclick="window.unrelatedPickerOpened=true">Інший фільтр</button>
                <table><tbody></tbody></table>
                <script>
                  window.addEventListener('keydown', event => {
                    if (event.key === 'Escape') document.querySelector('#categories').hidden=true;
                  });
                </script>
                """);

        new LowValueWriteOffExportPage(page).toggleCategory(42).secondPage();
        assertThat(page.evaluate("window.categorySelected === true")).isEqualTo(true);
        assertThat(page.evaluate("window.unrelatedPickerOpened === true")).isEqualTo(false);
    }

    @Test
    public void equipmentDictionaryReportsHeaderLabelsAndKeepsTheQuantityHint() {
        page.setContent("""
                <table><thead><tr>
                  <th><button>Назва моделі</button></th>
                  <th>Категорії</th>
                  <th><span>Кількість<button aria-label="Підказка" data-testid="equipment-models-hint-count"
                    onmouseenter="document.querySelector('[role=tooltip]').hidden=false">i</button></span></th>
                  <th><button>Створено</button></th>
                  <th>Автор</th>
                  <th></th>
                </tr></thead></table>
                <p role="tooltip" hidden>Кількість одиниць моделі</p>
                """);

        assertThat(new EquipmentDictionaryPage(page).headers())
                .containsExactly("Назва моделі", "Категорії", "Кількість", "Створено", "Автор", "");
        var hint = page.getByTestId("equipment-models-hint-count");
        assertThat(hint.innerText()).isEqualTo("i");
        hint.hover();
        assertThat(page.getByText("Кількість одиниць моделі").isVisible()).isTrue();
    }

    @Test
    public void logisticsUsesNativeTableRowsAndKeepsTheEmptyStateDistinctFromErrors() {
        page.setContent("""
                <h1>Логістика</h1>
                <button role="tab" aria-selected="true">В дорозі</button>
                <button role="tab" aria-selected="false" onclick="
                  this.setAttribute('aria-selected','true');
                  this.previousElementSibling.setAttribute('aria-selected','false');
                  document.querySelector('#active').hidden=true;
                  document.querySelector('#history').hidden=false;
                ">Історія переміщень</button>
                <section role="tabpanel" id="active">
                  <div id="loading">Завантаження...</div>
                  <table id="relocations" hidden><thead><tr>
                    <th><button onclick="window.sorted=true">Надіслано</button></th><th>Від</th>
                  </tr></thead><tbody>
                    <tr data-testid="relocation-row-42"><td>25.11.2026</td><td>Створений відправник</td></tr>
                    <tr data-state="expanded"><td data-testid="relocation-row-42-details">Приховані подробиці</td></tr>
                  </tbody></table>
                </section>
                <section role="tabpanel" id="history" hidden>
                  <table><thead><tr><th>Статус</th></tr></thead>
                    <tbody><tr><td data-testid="logistics-list-empty">Переміщень немає</td></tr></tbody></table>
                </section>
                <script>
                  setTimeout(() => {
                    document.querySelector('#loading').hidden=true;
                    document.querySelector('#relocations').hidden=false;
                  }, 150);
                </script>
                """);

        var journal = new LogisticsPage(page).waitForLoaded();
        assertThat(journal.rowTexts()).singleElement()
                .satisfies(row -> assertThat(row).contains("Створений відправник"));
        assertThat(journal.hasHeader("Від")).isTrue();
        assertThat(journal.hasHeader("Статус")).isFalse();
        journal.sortBy("Надіслано");
        assertThat(page.evaluate("window.sorted === true")).isEqualTo(true);

        journal.openHistory();
        assertThat(journal.rowTexts()).isEmpty();
        assertThat(journal.hasHeader("Статус")).isTrue();
        assertThat(journal.hasHeader("Від")).isFalse();
        page.evaluate("document.querySelector('#history').insertAdjacentHTML('afterbegin', '<p>Не вдалося завантажити дані</p>')");
        assertThatThrownBy(journal::waitForTable)
                .isInstanceOf(AssertionError.class).hasMessageContaining("Logistics journal could not load");
    }

    @Test
    public void battalionRequestReportsTheRenderedRouteDenial() {
        page.route(url -> "/relocations".equals(URI.create(url).getPath()), route ->
                route.fulfill(new Route.FulfillOptions().setContentType("text/html; charset=utf-8")
                        .setBody("<h1>403</h1><p>У вас немає прав для перегляду цієї сторінки.</p>")));

        assertThatThrownBy(() -> new BattalionInternalRequestPage(page).open(52, false))
                .isInstanceOf(AssertionError.class)
                .hasMessageContaining("403 for storage 52")
                .hasMessageContaining("tab=requests&dir=outgoing&storageId=52");
    }

    @Test
    public void relocationFiltersOpenTheCountedTabAndReplaceTheDefaultScope() {
        page.route(url -> "/api/v1/relocations".equals(URI.create(url).getPath()), route ->
                route.fulfill(new Route.FulfillOptions().setContentType("application/json").setBody("{}")));
        page.route(url -> "/relocations".equals(URI.create(url).getPath()), route ->
                route.fulfill(new Route.FulfillOptions().setContentType("text/html; charset=utf-8").setBody("""
                        <button role="tab" aria-selected="false"
                          onclick="this.setAttribute('aria-selected', 'true')">В дорозі <span>2</span></button>
                        <section role="tabpanel">
                          <div>
                            <label>Від кого</label>
                            <button role="combobox" id="location" data-testid="relocation-list-filter-from" aria-expanded="false"
                              onclick="document.querySelector('#tree').hidden=false; this.setAttribute('aria-expanded','true')">
                              <span>Попередня локація</span>
                            </button>
                          </div>
                        </section>
                        <div data-radix-popper-content-wrapper><div id="tree" data-state="open" hidden onkeydown="
                          if (event.key === 'Escape') {
                            this.hidden = true;
                            document.querySelector('#location').setAttribute('aria-expanded', 'false');
                          }">
                          <input placeholder="Пошук...">
                          <button onclick="document.querySelector('#location span').textContent='Від кого'; this.remove()">Скинути</button>
                          <button onclick="
                            const selection = document.querySelector('#location span');
                            const cleared = selection.textContent === 'Від кого';
                            selection.textContent = cleared ? this.textContent : selection.textContent + ' +1';
                            fetch('/api/v1/relocations?states=CREATED,CANCELLED&amp;fromIds=' + (cleared ? '52' : '1,52'));
                          "><span class="truncate">Динамічний відправник</span></button>
                        </div></div>
                        """)));

        var filters = new RelocationFiltersPage(page).open("active");
        filters.replaceLocation("Від кого", "Динамічний відправник", 52);
        assertThat(filters.field("Від кого").locator("span").innerText())
                .isEqualTo("Динамічний відправник");
    }

    @Test
    public void relocationTypeRestoresStoredFiltersAndOnlySendsTheActiveOnes() {
        page.route(url -> "/api/v1/relocations".equals(URI.create(url).getPath()), route ->
                route.fulfill(new Route.FulfillOptions().setContentType("application/json").setBody("{}")));
        page.route(url -> "/relocations".equals(URI.create(url).getPath()), route ->
                route.fulfill(new Route.FulfillOptions().setContentType("text/html; charset=utf-8").setBody("""
                        <button role="tab">В дорозі</button>
                        <button role="tab" onclick="this.setAttribute('aria-selected','true')">Видано</button>
                        <section role="tabpanel">
                          <button data-testid="relocation-list-filter-from">Від кого</button>
                          <div data-slot="toggle-group" aria-label="Тип">
                            <button data-slot="toggle-group-item" onclick="change('type','RESOURCE')">Ресурси</button>
                            <button data-slot="toggle-group-item" onclick="change('type','EQUIPMENT')">Майно</button>
                          </div>
                          <div data-testid="relocation-list-category-filter">
                            <input data-testid="relocation-list-category-filter-input">
                            <button data-testid="relocation-list-category-filter-item-42"
                              onclick="change('category','42')">Категорія A</button>
                          </div>
                          <div><label>Виріб</label><button data-testid="relocation-list-filter-product" onclick="openPicker()">Пошук виробу</button></div>
                          <div><label>Майно</label><button data-testid="relocation-list-filter-equipment" onclick="openPicker()">Пошук моделі</button></div>
                        </section>
                        <div data-radix-popper-content-wrapper><div id="picker" data-state="open" hidden>
                          <input role="combobox">
                          <button role="option" onclick="choose('productIds','52')">Виріб A</button>
                          <button role="option" onclick="choose('equipmentModelIds','62')">Модель A</button>
                        </div></div>
                        <script>
                          const stored = {type: 'RESOURCE'};
                          function openPicker() { document.querySelector('#picker').hidden = false; }
                          function choose(key, value) {
                            document.querySelector('#picker').hidden = true;
                            change(key, value);
                          }
                          function change(key, value) {
                            stored[key] = value;
                            const params = new URLSearchParams({type: stored.type, states: 'FINISHED,AUTO_FINISHED,RETURNED'});
                            const active = stored.type === 'RESOURCE' ? ['category','productIds'] : ['equipmentModelIds'];
                            active.forEach(name => { if (stored[name]) params.set(name, stored[name]); });
                            fetch('/api/v1/relocations?' + params);
                          }
                        </script>
                        """)));

        var filters = new RelocationFiltersPage(page).open("sent");
        filters.category("Категорія A", 42L);
        filters.product("Виріб A", 52L);
        filters.type("EQUIPMENT");
        filters.equipment("Модель A", 62L);
        filters.type("RESOURCE");
        filters.type("EQUIPMENT");
    }

    @Test
    public void journalResolvesPartiesByHeadersInWideAndCompactTables() {
        var journal = new RelocationPage(page);
        page.setContent("""
                <table><thead><tr><th></th><th>Маршрут</th><th>Ресурси</th><th>Статус</th></tr></thead>
                <tbody><tr data-testid="relocation-row-31"><td></td>
                  <td><div>Екіпаж А</div><div><span>→</span> Склад Б</div></td>
                  <td>Вантаж</td><td>Завершено</td></tr>
                  <tr><td colspan="4">Подробиці</td></tr></tbody></table>
                """);
        var compact = journal.getDisplayedJournalRows();
        assertThat(compact).hasSize(1);
        assertThat(compact.getFirst().getSenderName()).isEqualTo("Екіпаж А");
        assertThat(compact.getFirst().getRecipientName()).isEqualTo("Склад Б");
        assertThat(compact.getFirst().getInvoiceNumber()).isNull();
        assertThat(compact.getFirst().getDescription()).isNull();

        page.setContent("""
                <table><thead><tr><th></th><th>Дата</th><th>Від</th><th>До</th>
                  <th>№ накладної<br>Оплата</th><th>Примітки</th></tr></thead>
                <tbody><tr data-testid="relocation-row-32"><td></td><td>28.12.2026</td>
                  <td>Склад Б</td><td>Екіпаж А</td><td>INV-1</td><td>Контроль</td></tr></tbody></table>
                """);
        var wide = journal.getDisplayedJournalRows().getFirst();
        assertThat(wide.getSenderName()).isEqualTo("Склад Б");
        assertThat(wide.getRecipientName()).isEqualTo("Екіпаж А");
        assertThat(wide.getInvoiceNumber()).isEqualTo("INV-1");
        assertThat(wide.getDescription()).isEqualTo("Контроль");
    }

    @Test
    public void receivedTransferWaitsForItsOwnRowAndCrew() {
        page.setContent("""
                <section role="tabpanel">
                  <div data-testid="relocation-row-7">інший екіпаж</div>
                  <div data-testid="relocation-row-9" hidden>маркер-9</div>
                </section>
                <script>
                  const row = document.querySelector('[data-testid="relocation-row-9"]');
                  setTimeout(() => row.hidden = false, 120);
                  setTimeout(() => row.append(' екіпаж 9 → склад'), 250);
                </script>
                """);
        new RelocationPage(page).expectTransferRow(9L, "маркер-9", "екіпаж 9");
    }

    @Test
    public void inventoryWaitsForRequestActionAfterSessionCloses() {
        page.setContent("""
                <button data-testid="inventory-request-open" hidden>Запит на інвентаризацію</button>
                <script>setTimeout(() => document.querySelector('button').hidden = false, 180)</script>
                """);
        var stock = new UnitManagementPage(page).waitForSessionOpenState(false);
        assertThat(stock.isInventoryRequestButtonVisible()).isTrue();
        assertThat(stock.isConductInventoryButtonEnabled()).isFalse();
    }

    @Test
    public void relocationReadsCargoFromEachResponsiveRowById() {
        page.setContent("""
                <table><tbody>
                  <tr data-testid="relocation-row-41"><td>Створений А → Створений Б</td><td>Матеріал: 4.75 шт</td></tr>
                  <tr data-testid="relocation-row-42"><td>Створений А → Створений Б</td><td>Матеріал: 3,75 шт</td></tr>
                </tbody></table>
                """);
        var journal = new RelocationPage(page);
        assertThat(journal.getResourceAmountInRow(41, "Матеріал")).isEqualTo(4.75);
        assertThat(journal.getResourceAmountInRow(42, "Матеріал")).isEqualTo(3.75);
    }

    @Test
    public void relocationEditClicksTheCompactActionForTheExactRow() {
        page.route(url -> "/relocation/update-output/42".equals(URI.create(url).getPath()), route ->
                route.fulfill(new Route.FulfillOptions().setContentType("text/html; charset=utf-8").setBody("""
                        <h1>Редагування видачі</h1><button>Підтвердити</button>
                        """)));
        page.setContent("""
                <table><tbody>
                  <tr data-testid="relocation-row-41"><td>динамічна примітка</td><td>
                    <button data-testid="relocation-row-41-edit" onclick="window.wrongRow=true">Редагувати</button>
                  </td></tr>
                  <tr data-testid="relocation-row-42"><td>динамічна примітка</td><td>
                    <button data-testid="relocation-row-42-more" aria-label="Інші дії"
                      onclick="document.querySelector('[role=menu]').hidden=false">…</button>
                  </td></tr>
                </tbody></table>
                <div role="menu" hidden>
                  <button role="menuitem" data-testid="relocation-row-41-edit">Редагувати</button>
                  <button role="menuitem" data-testid="relocation-row-42-edit"
                    onclick="location.href='/relocation/update-output/42?back=/relocations'">Редагувати</button>
                </div>
                """);

        new RelocationPage(page).clickEditSendInRow(42, "динамічна примітка");
        assertThat(URI.create(page.url()).getPath()).isEqualTo("/relocation/update-output/42");
    }

    @Test
    public void relocationEditOpensTheExactReceiptThroughItsInlineAction() {
        page.route("**/relocation/update-input/53", route ->
                route.fulfill(new Route.FulfillOptions().setContentType("text/html; charset=utf-8")
                        .setBody("<h1>Редагування отримання</h1>")));
        page.setContent("""
                <table><tbody><tr data-testid="relocation-row-53"><td>приймання тестової партії</td><td>
                  <button data-testid="relocation-row-53-edit" title="Редагувати"
                    onclick="location.href='/relocation/update-input/53'">✎</button>
                </td></tr></tbody></table>
                """);

        new RelocationPage(page).clickEditInRow(53, "приймання тестової партії");
        assertThat(URI.create(page.url()).getPath()).isEqualTo("/relocation/update-input/53");
    }

    @Test
    public void transferPickerDistinguishesNonSeriesAndKeepsItsBatchWhileBrowsing() {
        page.setContent("""
                <input id="resource" placeholder="Оберіть ресурс..." oninput="
                  document.querySelectorAll('[data-slot=combobox-item]').forEach(option => {
                    option.hidden = !option.textContent.includes(this.value);
                  });
                " onkeydown="
                  if (event.key !== 'Escape') return;
                  this.value = this.dataset.selected || '';
                  document.querySelectorAll('[data-slot=combobox-item]').forEach(option => option.hidden = true);
                ">
                <button data-slot="combobox-item" hidden>Звичайна сировина (80 шт)</button>
                <button data-slot="combobox-item" hidden onclick="
                  const input = document.querySelector('#resource');
                  input.dataset.selected = input.value = 'Готовий виріб (10 шт)';
                  document.querySelector('#batch').hidden = false;
                  this.hidden = true;
                ">Готовий виріб (10 шт) · <span>несерійний виріб</span></button>
                <div id="batch" hidden><span>Партія: test-4</span><input type="number" value="6"></div>
                """);
        var transfer = new NonSeriesTransferPage(page);
        transfer.inspectRegularTransferOption("Звичайна сировина");
        transfer.selectNonSeriesTransferOption("Готовий виріб");
        String selected = transfer.selectedTransferLabel("Готовий виріб");

        transfer.inspectNonSeriesTransferOption("Готовий виріб");
        transfer.inspectRegularTransferOption("Звичайна сировина");
        assertThat(transfer.selectedTransferLabel("Готовий виріб")).isEqualTo(selected);
        assertThat(transfer.transferBatchAmount("test-4").inputValue()).isEqualTo("6");
    }

    @Test
    public void equipmentHistoryUsesTheDetailTableOnTheSelectedTab() {
        page.setContent("""
                <button role="tab" aria-selected="true">Ресурси</button>
                <button role="tab" aria-selected="false" onclick="
                  this.setAttribute('aria-selected','true');
                  this.previousElementSibling.setAttribute('aria-selected','false');
                  document.querySelector('#resources').hidden=true;
                  document.querySelector('#equipment').hidden=false;
                  setTimeout(() => {
                    document.querySelector('#equipment-details').hidden=false;
                    document.querySelector('#loading').hidden=true;
                  }, 100);
                ">Майно</button>
                <section id="resources" role="tabpanel">
                  <table><thead><tr><th>Ресурс</th><th>Операція</th></tr></thead>
                    <tbody><tr><td>Тільки ресурс</td><td>Відправлено</td></tr></tbody></table>
                </section>
                <section id="equipment" role="tabpanel" hidden>
                  <div data-slot="card"><div data-slot="card-title">Відправлено</div><span>Прилад А</span></div>
                  <table><thead><tr><th>Майно</th><th>Відправлено</th></tr></thead>
                    <tbody><tr><td>Тільки підсумок</td><td>1</td></tr></tbody></table>
                  <div id="loading">Завантаження...</div>
                  <table id="equipment-details" hidden>
                    <thead><tr><th>Майно</th><th>Операція</th><th>Повідомлення</th></tr></thead>
                    <tbody><tr><td>Прилад А</td><td>Відправлено</td><td>Інв. № 123-TEST</td></tr></tbody>
                  </table>
                  <p id="empty" data-testid="operation-history-equipment-empty" hidden>Немає даних за вибраний період</p>
                </section>
                """);
        var history = new OperationHistoryTabsPage(page);
        assertThat(history.equipmentTable().count()).isZero();

        history.select(OperationHistoryTabsPage.EQUIPMENT).waitForEquipmentHistory();
        assertThat(history.summaryCard("Відправлено").innerText()).contains("Прилад А");
        assertThat(history.equipmentRow("Прилад А").innerText()).contains("123-TEST");
        assertThat(history.equipmentRow("Тільки підсумок").count()).isZero();
        assertThat(history.equipmentRow("Тільки ресурс").count()).isZero();

        page.evaluate("document.querySelector('#equipment-details').hidden=true; document.querySelector('#empty').hidden=false");
        history.waitForEquipmentHistory();
        assertThat(history.equipmentRow("Прилад А").count()).isZero();
        assertThat(history.emptyMessage().isVisible()).isTrue();
    }

    @Test
    public void equipmentJournalSelectsTheEquipmentTypeBeforeReadingRows() {
        page.setContent("""
                <button data-slot="toggle-group-item" data-state="on">Ресурси</button>
                <button data-slot="toggle-group-item" data-state="off" onclick="
                  this.setAttribute('data-state','on');
                  this.previousElementSibling.setAttribute('data-state','off');
                  document.querySelector('tbody td').textContent='Динамічна одиниця';
                ">Майно</button>
                <table><tbody><tr><td>Немає записів</td></tr></tbody></table>
                """);
        new RelocationPage(page).selectEquipmentType();
        assertThat(page.locator("tbody td").innerText()).isEqualTo("Динамічна одиниця");
    }

    @Test
    public void regionLinkChecksTheDestinationWithoutWaitingForIrrelevantAssets() {
        page.route("**/slow-region-image.png", ignored -> { });
        page.route(url -> "/storage-regions/42".equals(URI.create(url).getPath()),
                route -> route.fulfill(new Route.FulfillOptions()
                        .setContentType("text/html; charset=utf-8")
                        .setBody("<h1>Тестовий регіон</h1><img src='/slow-region-image.png'>")));
        page.setContent("""
                <section data-testid="storage-regions-card">
                  <a data-testid="storage-regions-row-42-link" href="/storage-regions/42?tab=members">
                    Тестовий регіон
                  </a>
                </section>
                """);

        new StorageRegionArchivePage(page).openRegion(42, "Тестовий регіон");

        assertThat(page.url()).endsWith("/storage-regions/42?tab=members");
    }

    @Test
    public void storageListArchiveUsesItsRowMenuAndOpensTheDialog() {
        page.route(url -> "/storage".equals(URI.create(url).getPath()),
                route -> route.fulfill(new Route.FulfillOptions().setContentType("text/html; charset=utf-8").setBody("""
                        <div data-testid="storage-row-42">Тестовий склад
                          <button data-testid="storage-row-42-menu" aria-expanded="false"
                            onkeydown="if (event.key === 'ArrowDown') {
                              this.setAttribute('aria-expanded', 'true');
                              document.getElementById('archive').hidden = false;
                            }">
                            Дії з локацією
                          </button>
                        </div>
                        <button hidden id="archive" data-testid="storage-row-42-archive"
                          onclick="document.getElementById('dialog').hidden = false">Архівувати</button>
                        <section hidden id="dialog" data-testid="storage-archive-dialog">
                          <span data-testid="storage-archive-region-11">Учасник</span>
                        </section>
                        """)));
        var target = StorageResponse.builder().id(42L).name("Тестовий склад").build();
        var scenario = new Scenario(target, null, null, 11, 12);
        var view = new StorageRegionArchivePage(page);

        view.openArchive(scenario, "list");

        assertThat(view.dialog().isVisible()).isTrue();
        assertThat(page.url()).contains("view=list");
    }

    @Test
    public void sidebarExpandsOnlyTheRequestedSectionAndIgnoresSimilarLinks() {
        page.setContent("""
                <aside data-sidebar="sidebar">
                  <button data-testid="sidebar-section-production" aria-expanded="false">Виробництво</button>
                  <a href="/planning/resources"><span>Ресурси планування</span></a>
                  <button data-testid="sidebar-section-dictionaries" aria-expanded="false"
                    onclick="this.setAttribute('aria-expanded','true'); document.getElementById('dict').hidden=false">
                    Словники
                  </button>
                  <div id="dict" hidden><a href="/resources"><span>Ресурси</span><span>3</span></a></div>
                </aside>
                """);
        assertThat(sidebar().isNavItemVisible(AppSidebarPage.GROUP_RESOURCES)).isTrue();
        assertThat(page.getByTestId("sidebar-section-production").getAttribute("aria-expanded")).isEqualTo("false");
        sidebar().openGroup(AppSidebarPage.GROUP_RESOURCES);
        assertThat(URI.create(page.url()).getPath()).isEqualTo("/resources");
    }

    @Test
    public void usersNavigationOpensTheLinkWithinTheAccessGroup() {
        renderAccessMenu("<a href='/users' onclick='event.preventDefault()'>Old dictionary</a>",
                "<a href='/users'>Користувачі</a>");

        sidebar().openCollapsiblePath(AppSidebarPage.GROUP_ACCESS, UsersAdminPage.LIST_PATH);

        assertThat(URI.create(page.url()).getPath()).isEqualTo(UsersAdminPage.LIST_PATH);
    }

    @Test
    public void usersVisibilityCheckOpensAClosedGroupAndHandlesMissingLinks() {
        renderAccessMenu("", "<a href='/users'>Користувачі</a>");
        var sidebar = sidebar();
        assertThat(sidebar.isNavPathVisibleAfterExpandingGroup(AppSidebarPage.GROUP_ACCESS, UsersAdminPage.LIST_PATH))
                .isTrue();

        renderAccessMenu("", "<a href='/access/roles'>Ролі</a>");
        assertThat(sidebar.isNavPathVisibleAfterExpandingGroup(AppSidebarPage.GROUP_ACCESS, UsersAdminPage.LIST_PATH))
                .isFalse();
        assertThat(page.locator("[data-sidebar='menu-sub']").isVisible()).isTrue();

        page.setContent("<aside data-sidebar='sidebar'><a href='/production'>Виробництво</a></aside>");
        assertThat(sidebar.isNavPathVisibleAfterExpandingGroup(AppSidebarPage.GROUP_ACCESS, UsersAdminPage.LIST_PATH))
                .isFalse();
    }

    @Test
    public void fetchBlobMustProduceAnActualDownload() throws Exception {
        installExport(true);
        var download = analytics().exportStatisticsToExcel();
        try {
            assertThat(download.suggestedFilename()).isEqualTo("browser-export.xlsx");
            assertThat(download.sizeBytes()).isPositive();
            assertThat(XlsxWorkbookReader.sheetNames(Files.readAllBytes(download.path())))
                    .containsExactly("Export");
        } finally {
            Files.deleteIfExists(download.path());
        }
    }

    @Test
    public void successfulFetchWithoutDownloadFails() throws Exception {
        installExport(false);
        assertThatThrownBy(() -> analytics().exportStatisticsToExcel()).isInstanceOf(TimeoutError.class);
        assertThat(page.evaluate("window.fetched === true")).isEqualTo(true);
    }

    private ProductionAnalyticsPage analytics() {
        return new ProductionAnalyticsPage(page) {
            @Override protected int uiTimeoutMs() { return 2_000; }
        };
    }

    private AppSidebarPage sidebar() {
        return new AppSidebarPage(page) {
            @Override protected int uiTimeoutMs() { return 2_000; }
        };
    }

    private void renderAccessMenu(String otherLink, String accessLink) {
        page.setContent("""
                <aside data-sidebar="sidebar">
                  %s
                  <ul><li data-sidebar="menu-item">
                    <button aria-expanded="false" aria-controls="access"
                      onclick="this.setAttribute('aria-expanded', 'true'); document.getElementById('access').hidden = false">
                      Доступ
                    </button>
                    <div id="access" hidden><ul data-sidebar="menu-sub"><li>%s</li></ul></div>
                  </li></ul>
                </aside>
                """.formatted(otherLink, accessLink));
    }

    private void installExport(boolean download) throws Exception {
        byte[] bytes;
        try (var workbook = new XSSFWorkbook(); var out = new ByteArrayOutputStream()) {
            workbook.createSheet("Export").createRow(0).createCell(0).setCellValue("Amount");
            workbook.write(out);
            bytes = out.toByteArray();
        }
        page.route("**/api/v1/production/analytic/export", route -> route.fulfill(new Route.FulfillOptions()
                .setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
                .setBodyBytes(bytes)));
        page.setContent("""
                <button data-testid="production-analytics-export-excel" onclick="exportFile()">Експорт в Excel</button>
                <script>
                async function exportFile() {
                  const response = await fetch('/api/v1/production/analytic/export');
                  const blob = await response.blob();
                  window.fetched = true;
                  if (%s) {
                    const a = document.createElement('a');
                    a.href = URL.createObjectURL(blob);
                    a.download = 'browser-export.xlsx';
                    document.body.appendChild(a);
                    a.click();
                  }
                }
                </script>
                """.formatted(download));
    }
}
