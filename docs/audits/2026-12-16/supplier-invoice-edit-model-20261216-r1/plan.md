# Ретест створення моделі під час редагування накладної

Дата: 2026-12-16, Europe/Kyiv. ERP: dev, UI `https://dev.cukerochka.sbs/supplier-invoices`, API `https://dev.cukerochka.sbs/server/api/v1`.

## Заплановане покриття

| AC / перевірка | TC | Метод | Статус до запуску |
|---|---|---|---|
| AC-11: UNKNOWN → EQUIPMENT, нова модель, зв’язок і повторний GET, бухгалтерська назва та сусідній ресурсний рядок незмінні | TC-SIF-API-026 | SupplierInvoiceFlowApiTest.editCreatesNewModelWithoutChangingSiblings | Заплановано |
| AC-11: повний UI flow, save, reload картки та повторне відкриття редактора; модель, бухгалтерська назва та інший рядок збережені | TC-SIF-UI-017 | SupplierInvoiceFlowUiTest.editNewModelThroughInvoiceUi | Заплановано |
| Створення й нормалізоване повторне використання моделі | TC-SIF-API-024 | newModelPersistsAndExistingNameIsReused | Заплановано |
| Невалідні/архівні назви, атомарність відмов | TC-SIF-API-025 | invalidNewModelRequestsAreAtomic | Заплановано |
| Унікальність спільної назви, ізоляція різних назв; незалежні клієнти й overlap | TC-SIF-API-027 | concurrentNewModelNamesRemainUniqueAndIsolated | Заплановано |
| Права anonymous і створеного scoped actor | TC-SIF-API-028 | newModelNameCannotBypassInvoicePermissions | Заплановано |
| Окрема ідентифікація UNKNOWN | TC-SIF-API-029 / TC-SIF-UI-018 | identifyCreatesNewModelWithoutChangingControlInvoice / identifyNewModelThroughInvoiceUi | Заплановано |
| Створення, повторне відкриття, скасування та вибір наявної моделі через UI | TC-SIF-UI-015 / TC-SIF-UI-016 | newModelCanBeCreatedAndReopenedThroughInvoiceUi / cancelNewModelDoesNotPersistAndExistingModelRemainsSelectable | Заплановано |
| Суміжна AC-09/10: редагування зі збереженням matched receipt/сусіднього рядка; конфліктні й незалежні конкурентні редагування без lost update | TC-SIF-API-018 / TC-SIF-API-020 | editingDocumentFieldsPreservesMatchedReceiptAndSibling / concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices | Заплановано |

Runner: підтримуваний `supplier-invoices`, group `supplier-invoice-new-model`. Повна ERP регресія поза scope. Після доповнення UI assert — suite `framework`, включно з RegressionSuiteCompletenessTest.

Дві точкові суміжні перевірки API-018/020 запускаються окремо через підтримуваний `-Dtest=Class#method+method`, без тимчасового suite XML. Suite TCM listeners при такому запуску не завантажуються; фактичні результати будуть імпортовані й прочитані окремо в обох TCM.

Ризик перегонів: спільна унікальна назва моделі. Застосовано чинний API-027; процедура concurrency.md прочитана. HTTP overlap не доводить перекриття транзакцій БД. Конкурентне редагування/залишки не змінені цією задачею.

Дані: ADMIN arrange, власні динамічні root/supplier/recipient/service локації, ресурси й маркер; чинний tracked cleanup із GET-перевіркою. Глобальний orphan sweep вимкнений. Всі історичні прогони збережені; нове виконання матиме окремий remoteRunId. TCM синхронізується через явні production `http://tcm.local` і stage `http://localhost:18100` endpoints, результати ERP `dev`.
