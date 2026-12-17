# Повний supplier-invoices — dev, 2026-12-16

Статус роботи агента: **повний прогін виконано, фактичні результати синхронізовано й повторно прочитано в обох TCM**. Оцінка suite: **FAIL** — шість сценаріїв завершилися відмовою підготовки. PASS окремих кейсів не підтверджує весь бізнес-контракт.

ERP UI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server/api/v1`. Підтримуваний `supplier-invoices.xml`, без groups/method/TCM scope фільтрів; окремий чистий build `target/supplier-invoices-full-build-20261216-r1`. Продуктовий і тестовий Java-код у цьому запуску не змінювався.

**Фактично:** 41 PASS / 6 FAIL / 0 SKIP; 0 configuration failures. Виконано всі 47 унікальних TC (29 API + 18 UI), пропущених/зайвих/дубльованих немає.

API: 25 PASS / 4 FAIL. UI: 16 PASS / 2 FAIL. **TC-SIF-API-026 та TC-SIF-UI-017 — PASS** у цьому повному прогоні; початковий HTTP 500 редактора не відтворився. Загальний час Maven разом із чистим збиранням — 22:04; exit code 1 відповідає шести FAIL. [Команда, endpoints, час і перевірка свіжого bytecode](execution-metadata.md).

TestNG: `{'ignored': '0', 'total': '47', 'passed': '41', 'failed': '6', 'skipped': '0'}`. [Повні TestNG/Allure докази та UI-скріншоти](supplier-invoices-full-dev-20261216-r1-evidence.md), [перевірка повноти](suite-completeness.md).

## FAIL та межі висновків

Відмови підготовки через `provider`: **6**. Тести надсилають `FUND`, якого немає у прочитаному Forgejo enum EquipmentProvider; dev відповідає HTTP 400 з полем items[0].provider або kits[0].provider. Це несумісні тестові дані. Предметні перевірки цих сценаріїв не досягнуті, тому поведінка продукту для них залишається непідтвердженою. [Контракт, вихідні значення й фактичний параметр запиту](provider-contract.md).

Початкові FAIL збережено без послаблення assert або заміни на PASS. Повторів цих незмінних відмов не виконували. Для предметного ретесту потрібно актуалізувати provider у API/UI тестових даних і перевірити UI locator джерела; потім запустити зачеплені сценарії окремим прогоном.

| TC | Метод | Причина / доказ |
|---|---|---|
| TC-SIF-UI-004 | `equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation` | HTTP 400 у підготовці: застарілий provider=FUND; [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| TC-SIF-UI-008 | `kitCompositionPopupReturnsAndLatePartClosesInvoice` | HTTP 400 у підготовці: застарілий provider=FUND; [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| TC-SIF-API-010 | `equipmentSerialAndAccountingNamePersistWithInvoice` | HTTP 400 у підготовці: застарілий provider=FUND; [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| TC-SIF-API-015 | `ambiguousEquipmentRequiresUserConfirmationBeforeMatching` | HTTP 400 у підготовці: застарілий provider=FUND; [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| TC-SIF-API-012 | `kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart` | HTTP 400 у підготовці: застарілий provider=FUND; [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| TC-SIF-API-014 | `serialSelectsOnlyTheRequestedPreviouslyReceivedUnit` | HTTP 400 у підготовці: застарілий provider=FUND; [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |

Інших FAIL: 0. Configuration failures: 0. Бізнес-вимоги не переписувалися під результат. Зовнішніх баг-тікетів не створювали.

## AC → TC → метод → фактичний результат

AC наведено з наявних TCM прив’язок. Для FAIL на підготовці результат не підтверджує предметний AC. Для кожного PASS докази обмежені конкретним виконаним методом.

| AC | TC | Автотест / метод | Результат |
|---|---|---|---|
| AC-01 | TC-SIF-API-001 | `SupplierInvoiceFlowApiTest.goodsAndInvoiceAreSavedTogether` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-02 | TC-SIF-API-002 | `SupplierInvoiceFlowApiTest.invoiceFromReceiptClosesBothImmediately` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-03 | TC-SIF-API-003 | `SupplierInvoiceFlowApiTest.draftIsReadBackAndCoversReceiptsOnDifferentDays` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-02 | TC-SIF-API-004 | `SupplierInvoiceFlowApiTest.duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-04 | TC-SIF-API-005 | `SupplierInvoiceFlowApiTest.unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-06 | TC-SIF-API-006 | `SupplierInvoiceFlowApiTest.receiptAndInvoiceCloseIndependently` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-07 | TC-SIF-API-007 | `SupplierInvoiceFlowApiTest.reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-08 | TC-SIF-API-008 | `SupplierInvoiceFlowApiTest.anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-02 | TC-SIF-API-009 | `SupplierInvoiceFlowApiTest.concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-01 | TC-SIF-API-010 | `SupplierInvoiceFlowApiTest.equipmentSerialAndAccountingNamePersistWithInvoice` | [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-05 | TC-SIF-API-011 | `SupplierInvoiceFlowApiTest.kitUsesReceivedTemplateVersionAndClosesAfterLatePart` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-05 | TC-SIF-API-012 | `SupplierInvoiceFlowApiTest.kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart` | [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-02 | TC-SIF-API-013 | `SupplierInvoiceFlowApiTest.concurrentDuplicateCreationHasOnePersistedInvoice` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-02 | TC-SIF-API-014 | `SupplierInvoiceFlowApiTest.serialSelectsOnlyTheRequestedPreviouslyReceivedUnit` | [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-02 | TC-SIF-API-015 | `SupplierInvoiceFlowApiTest.ambiguousEquipmentRequiresUserConfirmationBeforeMatching` | [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-09 | TC-SIF-API-016 | `SupplierInvoiceFlowApiTest.documentFieldsAndDecimalPricePersistWithoutChangingCatalogue` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-10 | TC-SIF-API-017 | `SupplierInvoiceFlowApiTest.manualSumIsPersistedInsteadOfRecalculated` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-09 | TC-SIF-API-018 | `SupplierInvoiceFlowApiTest.editingDocumentFieldsPreservesMatchedReceiptAndSibling` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-09 | TC-SIF-API-019 | `SupplierInvoiceFlowApiTest.optionalDocumentFieldsAndZeroPriceRemainValid` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-09 | TC-SIF-API-020 | `SupplierInvoiceFlowApiTest.concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-10 | TC-SIF-API-021 | `SupplierInvoiceFlowApiTest.manualSumWithoutPriceSurvivesCreateAndFullEdit` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-10 | TC-SIF-API-022 | `SupplierInvoiceFlowApiTest.automaticSumUpdatesUntilManualOverrideIsSaved` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-10 | TC-SIF-API-023 | `SupplierInvoiceFlowApiTest.positionsManualSumWithoutPricePreservesCoverageAndSibling` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-11 | TC-SIF-API-024 | `SupplierInvoiceFlowApiTest.newModelPersistsAndExistingNameIsReused` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-11 | TC-SIF-API-025 | `SupplierInvoiceFlowApiTest.invalidNewModelRequestsAreAtomic` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-11 | TC-SIF-API-026 | `SupplierInvoiceFlowApiTest.editCreatesNewModelWithoutChangingSiblings` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-11 | TC-SIF-API-027 | `SupplierInvoiceFlowApiTest.concurrentNewModelNamesRemainUniqueAndIsolated` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-11 | TC-SIF-API-028 | `SupplierInvoiceFlowApiTest.newModelNameCannotBypassInvoicePermissions` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-11 | TC-SIF-API-029 | `SupplierInvoiceFlowApiTest.identifyCreatesNewModelWithoutChangingControlInvoice` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-03 | TC-SIF-UI-001 | `SupplierInvoiceFlowUiTest.draftCreatedThroughUiReopensFromRegistry` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-01 | TC-SIF-UI-002 | `SupplierInvoiceFlowUiTest.excelPreviewAndReceiveSaveInvoiceTogether` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-07 | TC-SIF-UI-003 | `SupplierInvoiceFlowUiTest.reopenedCardSupportsAddingAndRemovingPositions` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-01 | TC-SIF-UI-004 | `SupplierInvoiceFlowUiTest.equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation` | [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-03 | TC-SIF-UI-005 | `SupplierInvoiceFlowUiTest.receivingFromInvoicePrefillsOnlyOutstandingQuantity` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-02 | TC-SIF-UI-006 | `SupplierInvoiceFlowUiTest.controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-08 | TC-SIF-UI-007 | `SupplierInvoiceFlowUiTest.registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-05 | TC-SIF-UI-008 | `SupplierInvoiceFlowUiTest.kitCompositionPopupReturnsAndLatePartClosesInvoice` | [FAIL](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-10 | TC-SIF-UI-009 | `SupplierInvoiceFlowUiTest.manualSumCanBeEnteredAndSurvivesSaveAndReopen` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-09 | TC-SIF-UI-010 | `SupplierInvoiceFlowUiTest.documentFieldsRenderAndCanBeEditedThroughPositionsDialog` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-09 | TC-SIF-UI-011 | `SupplierInvoiceFlowUiTest.blankOptionalDocumentFieldsCanBeSavedThroughUi` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-10 | TC-SIF-UI-012 | `SupplierInvoiceFlowUiTest.manualSumWithoutPricePersistsAcrossUiCreateAndEdit` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-10 | TC-SIF-UI-013 | `SupplierInvoiceFlowUiTest.automaticSumRecalculatesThroughUiAndAfterReopen` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-10 | TC-SIF-UI-014 | `SupplierInvoiceFlowUiTest.positionsDialogSavesManualSumWithoutPrice` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-11 | TC-SIF-UI-015 | `SupplierInvoiceFlowUiTest.newModelCanBeCreatedAndReopenedThroughInvoiceUi` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-11 | TC-SIF-UI-016 | `SupplierInvoiceFlowUiTest.cancelNewModelDoesNotPersistAndExistingModelRemainsSelectable` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-11 | TC-SIF-UI-017 | `SupplierInvoiceFlowUiTest.editNewModelThroughInvoiceUi` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |
| AC-11 | TC-SIF-UI-018 | `SupplierInvoiceFlowUiTest.identifyNewModelThroughInvoiceUi` | [PASS](supplier-invoices-full-dev-20261216-r1-evidence.md) |

## Cleanup та перевірки коду

Cleanup fixtures: 47/47; перевірка всіх fixtures і GET active=false: **True**. [Докладний readback](cleanup.md). ADMIN arrange, власні динамічні локації, ресурси, моделі, накладні й унікальні маркери; global orphan sweep вимкнено. Чернетки видаляються; внесені документи скасовуються, моделі/ресурси/локації архівуються з повторним GET; історичні записи зберігаються за чинною політикою cleanup.

Конкурентні сценарії suite використовують незалежні клієнти, barrier і перевірку HTTP overlap; перекриття транзакцій БД цим не доводиться. Suite зібрано заново: 701 main і 520 test sources. Java-код не змінювався; додатковий framework прогін не запускався. [Свіжий framework попереднього ретесту: 193 PASS](../supplier-invoice-edit-model-20261216-r1/framework-verified.md). Виконані тести: [SupplierInvoiceFlowApiTest](../../../../src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java), [SupplierInvoiceFlowUiTest](../../../../src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java).

## TCM

Результати опубліковано з новим стабільним remoteRunId `supplier-invoices-full-dev-20261216-r1`, ERP environment=dev. Listener reporting вимкнено, імпорт виконано явно до обох endpoints; історія попередніх прогонів збережена. Статуси збігаються з фактичними TestNG/Allure, unmatched/outOfScope=0.

| TCM | Вимога / AC | Прогін | Перевірка збереження |
|---|---|---|---|
| production | [REQ/AC](http://tcm.local/features/219/detail) | [661](http://tcm.local/test-runs/661), 47 matched | [readback](supplier-invoices-full-dev-20261216-r1-tcm-production-run.md), [REQ незмінні](tcm-production-requirements-verified.md) |
| stage | [REQ/AC](http://localhost:18100/features/149/detail) | [336](http://localhost:18100/test-runs/336), 47 matched | [readback](supplier-invoices-full-dev-20261216-r1-tcm-stage-run.md), [REQ незмінні](tcm-stage-requirements-verified.md) |

У production перед запуском знайдено всі 47 кейсів. У stage бракувало API-021/022/023 та UI-012/013/014: перевірено точні ID (404), додано лише ці шість чинних автоматизованих визначень із production до наявного AC-10 і повторно прочитано. [Початковий lookup](tcm-stage-manual-sum-lookup.md), [створені кейси та ID](tcm-stage-missing-cases-synced.md). Після цього в обох TCM перевірено всі 47 прив’язок, без дублів: [production](tcm-production-before.md), [stage](tcm-stage-before.md).

Результат повного прогону не замінює [попередній ретест HTTP 500](../supplier-invoice-edit-model-20261216-r1/report.md); усі виконання мають окрему історію.
