# Документообіг накладних — dev, 2026-12-08

## Підсумок

За останніми виконаннями кожного сценарію: **фіча 21 PASS / 2 FAIL / 0 SKIP** (23 автотести); **суміжний Excel-імпорт 14 PASS / 1 FAIL / 0 SKIP** (15 тестів). Це зведення кількох фактичних прогонів, не новий синтетичний прогін. **Framework: 191 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest — PASS; [доказ](framework-verification.md).

Стан продукту: виявлено 3 дефекти; приймання фічі блокують AC-02 та AC-05. Вимоги не змінювалися під дефектну поведінку. Продуктовий код не редагувався.

Стан роботи агента: перевірки, тести, докази та TCM виконано; **cleanup частково завершено** — один історичний запис надходження не видалено через guard після інвентаризації. Активних залишків/локацій цього запису немає. Для повного видалення потрібен підтримуваний відкат пов’язаних inventory-операцій; пряме редагування БД/SUT не виконувалося.

## Середовище й код

- ERP API: `https://dev.cukerochka.sbs/server`; UI: `https://dev.cukerochka.sbs`. Production ERP не використовувався. Розгорнутий SHA dev не підтверджений.
- Backend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, `forgejo/develop` отримано й прочитано на `c2bd726b1300304520f436866ae8aebca2e465fc`. Fetch успішний. Checkout: `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево з локальними змінами; local develop 0 локальних / 400 віддалених комітів. Оновлення checkout пропущено через зміни.
- Frontend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, `forgejo/develop` отримано й прочитано на `5d9db7e9f85e4914ffac96d013d6cfbcd653ac20`. Fetch успішний. Checkout: `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево з локальними змінами; local develop 0 локальних / 506 віддалених комітів. Оновлення checkout пропущено через зміни.
- Очікування: [погоджений контракт](../../../REQ-SUPPLIER-INVOICE-FLOW.md). Старий контракт Excel-імпорту збережено, включно з оригінальним файлом.

## Покриття AC → TC → автотест → результат

### AC-01

  - TC-SIF-API-001 → `goodsAndInvoiceAreSavedTogether` → **PASS**, [supplier-invoice-flow-dev-20261208-r2](supplier-invoice-flow-dev-20261208-r2-evidence.md).
  - TC-SIF-UI-002 → `excelPreviewAndReceiveSaveInvoiceTogether` → **PASS**, [supplier-invoice-flow-dev-20261208-r3](supplier-invoice-flow-dev-20261208-r3-evidence.md).
  - TC-SIF-API-010 → `equipmentSerialAndAccountingNamePersistWithInvoice` → **PASS**, [supplier-invoice-flow-dev-20261208-r2](supplier-invoice-flow-dev-20261208-r2-evidence.md).
  - TC-SIF-UI-004 → `equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation` → **PASS**, [supplier-invoice-flow-dev-20261208-r3](supplier-invoice-flow-dev-20261208-r3-evidence.md).

### AC-02

  - TC-SIF-API-002 → `invoiceFromReceiptClosesBothImmediately` → **PASS**, [supplier-invoice-flow-dev-20261208-r2](supplier-invoice-flow-dev-20261208-r2-evidence.md).
  - TC-SIF-API-004 → `duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice` → **PASS**, [supplier-invoice-flow-dev-20261208-r2](supplier-invoice-flow-dev-20261208-r2-evidence.md).
  - TC-SIF-API-009 → `concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity` → **PASS**, [supplier-invoice-flow-dev-20261208-r3](supplier-invoice-flow-dev-20261208-r3-evidence.md).
  - TC-SIF-API-013 → `concurrentDuplicateCreationHasOnePersistedInvoice` → **PASS**, [supplier-invoice-flow-dev-20261208-r2](supplier-invoice-flow-dev-20261208-r2-evidence.md).
  - TC-SIF-UI-006 → `controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview` → **PASS**, [supplier-invoice-flow-dev-20261208-r3](supplier-invoice-flow-dev-20261208-r3-evidence.md).
  - TC-SIF-API-014 → `serialSelectsOnlyTheRequestedPreviouslyReceivedUnit` → **PASS**, [supplier-invoice-flow-dev-20261208-r2](supplier-invoice-flow-dev-20261208-r2-evidence.md).
  - TC-SIF-API-015 → `ambiguousEquipmentRequiresUserConfirmationBeforeMatching` → **FAIL**, [supplier-invoice-flow-dev-20261208-r5](supplier-invoice-flow-dev-20261208-r5-evidence.md).

### AC-03

  - TC-SIF-API-003 → `draftIsReadBackAndCoversReceiptsOnDifferentDays` → **PASS**, [supplier-invoice-flow-dev-20261208-r2](supplier-invoice-flow-dev-20261208-r2-evidence.md).
  - TC-SIF-UI-001 → `draftCreatedThroughUiReopensFromRegistry` → **PASS**, [supplier-invoice-flow-dev-20261208-r3](supplier-invoice-flow-dev-20261208-r3-evidence.md).
  - TC-SIF-UI-005 → `receivingFromInvoicePrefillsOnlyOutstandingQuantity` → **PASS**, [supplier-invoice-flow-dev-20261208-r4](supplier-invoice-flow-dev-20261208-r4-evidence.md).

### AC-04

  - TC-SIF-API-005 → `unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability` → **PASS**, [supplier-invoice-flow-dev-20261208-r4](supplier-invoice-flow-dev-20261208-r4-evidence.md).

### AC-05

  - TC-SIF-API-011 → `kitUsesReceivedTemplateVersionAndClosesAfterLatePart` → **PASS**, [supplier-invoice-flow-dev-20261208-r2](supplier-invoice-flow-dev-20261208-r2-evidence.md).
  - TC-SIF-API-012 → `kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart` → **FAIL**, [supplier-invoice-flow-dev-20261208-r2](supplier-invoice-flow-dev-20261208-r2-evidence.md).
  - TC-SIF-UI-008 → `kitCompositionPopupReturnsAndLatePartClosesInvoice` → **PASS**, [supplier-invoice-flow-dev-20261208-r6](supplier-invoice-flow-dev-20261208-r6-evidence.md).

### AC-06

  - TC-SIF-API-006 → `receiptAndInvoiceCloseIndependently` → **PASS**, [supplier-invoice-flow-dev-20261208-r2](supplier-invoice-flow-dev-20261208-r2-evidence.md).

### AC-07

  - TC-SIF-API-007 → `reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory` → **PASS**, [supplier-invoice-flow-dev-20261208-r4](supplier-invoice-flow-dev-20261208-r4-evidence.md).
  - TC-SIF-UI-003 → `reopenedCardSupportsAddingAndRemovingPositions` → **PASS**, [supplier-invoice-flow-dev-20261208-r3](supplier-invoice-flow-dev-20261208-r3-evidence.md).

### AC-08

  - TC-SIF-API-008 → `anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt` → **PASS**, [supplier-invoice-flow-dev-20261208-r2](supplier-invoice-flow-dev-20261208-r2-evidence.md).
  - TC-SIF-UI-007 → `registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow` → **PASS**, [supplier-invoice-flow-dev-20261208-r3](supplier-invoice-flow-dev-20261208-r3-evidence.md).

AC-01: кількості, назви з документа, serial, preview та атомарне приймання ресурсів/обладнання перевірено. AC-02: duplicate незалежно від дати, serial-кандидати й перегони пройшли; неоднозначне обладнання FAIL. AC-03/04/06/07: поетапне приймання, оригінальні невідомі назви, ідентифікація, unlink, окремі статуси, звільнення лише видаленого рядка та історія пройшли. AC-05: заморожена v1 після створення v2 і пізня складова через API/UI пройшли; погоджений склад без шаблону FAIL. AC-08: чотири статуси, причина уваги, дія кожного рядка, попапи й повернення перевірені. Стиль оглянуто на скріншотах чинних форм; pixel-порівняння не виконувалося.

Клієнтське HTTP-перекриття зафіксовано для 4+4 на залишок 5, сумісних 2+3 та одночасного внесення одного номера. Повторні GET підтвердили точні кількості й незмінні контрольні ресурси. Перекриття транзакцій БД окремо не вимірювалося.

## Дефекти

### 1. Неоднозначне обладнання зіставляється автоматично

Кроки: прийняти дві одиниці однієї моделі з різними serial; з цього надходження внести накладну на одну одиницю без serial/inventory.

Expected: ENTERED, matched=0 до вибору конкретної одиниці користувачем. Actual: matched=1, автоматично вибрано одиницю та закрито накладну. Вплив: помилкова документарна прив’язка конкретної одиниці, AC-02.

Доказ: TC-SIF-API-015, [r5](supplier-invoice-flow-dev-20261208-r5-evidence.md).

### 2. Комплект без шаблону не приймається з відкладеною складовою

Кроки: погодити склад із двох частин без шаблону; прийняти комплект з першою частиною, другу позначити очікуваною, прив’язати накладну.

Expected: приймання успішне, накладна відкрита до приймання другої частини в той самий комплект. Actual: HTTP 400, «Очікувати можна лише складову з шаблону комплекту. Прийміть її зараз або приберіть». Вплив: сценарій погодженого складу без шаблону заблоковано, AC-05.

Доказ: TC-SIF-API-012, [r2](supplier-invoice-flow-dev-20261208-r2-evidence.md). Шаблонний та UI сценарії перевірені окремо успішно.

### 3. Excel-імпорт втрачає оригінальний файл після підтвердження

Кроки: завантажити XLSX у прийманні ресурсів; зіставити SUGGESTED рядок; remember → apply → підтвердити; повторно прочитати надходження.

Expected: файл збережено, hasExternalInvoicePhoto=true, завантажений оригінал збігається з XLSX. Actual: hasExternalInvoicePhoto=false, files=[]; накладна й надходження створені. Вплив: відсутнє джерело документа для повторної перевірки. Регресія REQ-REL-INVOICE-IMPORT/AC-06.

Доказ: TC-REL-IP-UI-004, [фінальний UI ретест](supplier-invoice-flow-adjacent-ui-dev-20261208-r3-evidence.md). Assert не послаблено. Перевірка байтового вмісту download не досягнута через попередній FAIL на відсутності файла.

## Cleanup

- Окремі динамічні supplier/recipient/service/root/control, ADMIN для arrange; рольовий користувач створювався на власній локації. Фіксованих location ID та OWNER_1 у нових тестах немає.
- Для фінальних прогонів cleanup configuration failures немає. Накладні скасовано або чернетки видалено; зіставлення звільнено; обладнання/партії й надходження прибрано; власні довідники/локації архівовано з GET.
- Історичний виняток: receipt **32379**, marker **IPe9b802caaf10**, invoice **31**. Старий cleanup до адаптації спочатку не звільнив автоматично створену накладну й обнулив запас інвентаризацією. Після recovery invoice CANCELLED, matched=0; ресурс 17678 і локації 15616/15617/15618 inactive, залишок 0. Видалення receipt відхиляється через наступні inventory-операції. Запис лишився в історії. [Остаточний GET readback](cleanup-final-readback.md), [guard видалення](adjacent-cleanup-final.md).
- Невідстежених категорій після первинного помилкового category payload не знайдено; readbackVerified=true.

## Тести та запуск

- [API сценарії](../../../../src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java), [UI сценарії](../../../../src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java).
- [Fixture](../../../../src/main/java/com/erp/fixtures/SupplierInvoiceFlowFixture.java), [Page Object](../../../../src/main/java/com/erp/pages/SupplierInvoiceFlowPage.java), [оновлений cleanup імпорту](../../../../src/main/java/com/erp/fixtures/InvoiceImportFixture.java).
- Підтримуваний suite: `mvn test -Denv=dev -Dsuite=supplier-invoices`. Нові класи включено до supplier-invoices, ui та regression. Фінальні цільові ретести запускалися через підтримуваний `-Dtest` без одноразових XML; результати опубліковано AI API після перевірки.
- Суміжний suite invoice-import: 10 API PASS; після адаптації cleanup 4 UI PASS / 1 FAIL. Framework suite та completeness PASS.
- Первинні помилки тесту (формат scan, category.parameters, enter=false, порівняння обчисленого receiptCovered, DOM disabled та очікуваної назви ще не прийнятої частини) виправлені. OAuth UI-контекст оновлюється перед сценарієм; фільтр чекає фактичної відповіді. Історичні FAIL/SKIP та configuration failures збережено окремими прогонами; вони не вважаються дефектами ERP.

## TCM

Основна вимога й 23 виконувані кейси з 8 AC синхронізовані: [production REQ/AC/TC](http://tcm.local/features/219/detail), [stage REQ/AC/TC](http://localhost:18100/features/149/detail). Тексти, automation IDs, зв’язки й фактичні статуси перечитані GET. Суміжний імпорт також синхронізовано; його відсутню stage-вимогу відновлено з чинного погодженого контракту; production-редакцію доповнено раніше погодженим AC-08 про конкурентні ACCOUNTING mappings. Подробиці прогонів та перевірки всіх статусів — [TCM final verification](tcm-final-verification.md).
