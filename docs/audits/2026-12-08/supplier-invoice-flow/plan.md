# План перевірки документообігу накладних

ERP dev: https://dev.cukerochka.sbs/server; UI: https://dev.cukerochka.sbs. Endpoint перевірено; production ERP не використовується.

## Код Forgejo

- Backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git; checkout codex/planerka HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево з локальними змінами. Fetch успішний; отримано та прочитано `c2bd726b1300304520f436866ae8aebca2e465fc` (forgejo/develop). Local develop: 0 локальних, 400 віддалених комітів. Checkout не оновлювався через зміни.
- Frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git; checkout codex/planerka HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево з локальними змінами. Fetch успішний; отримано та прочитано `5d9db7e9f85e4914ffac96d013d6cfbcd653ac20` (forgejo/develop). Local develop: 0 локальних, 506 віддалених комітів. Checkout не оновлювався через зміни.

## AC → TC → метод → планований результат

- AC-01 → TC-SIF-API-001 → `goodsAndInvoiceAreSavedTogether`: заплановано; Ресурси й накладна зберігаються разом. CLOSED; matched=4; COVERED; оригінальна назва; sibling=0.
- AC-02 → TC-SIF-API-002 → `invoiceFromReceiptClosesBothImmediately`: заплановано; Внесення з надходження одразу закриває обидва записи. CLOSED та COVERED; sourceReceipt правильний.
- AC-03 → TC-SIF-API-003 → `draftIsReadBackAndCoversReceiptsOnDifferentDays`: заплановано; Чернетка й приймання за накладною в різні дні. Той самий invoice ID; matched 3/8; ENTERED/CLOSED; обидва надходження COVERED.
- AC-02 → TC-SIF-API-004 → `duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice`: заплановано; Дубль з надходження незалежно від дати. Дубль знайдений; 400/409; попередня накладна незмінна, кількість не покрита.
- AC-04 → TC-SIF-API-005 → `unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability`: заплановано; Невідомий рядок, ідентифікація та звільнення зв’язку. Оригінальна назва; NEEDS_IDENTIFICATION; 2/4; після unlink covered=0 available=4.
- AC-06 → TC-SIF-API-006 → `receiptAndInvoiceCloseIndependently`: заплановано; Надходження закривається раніше накладної. Receipt COVERED; invoice ENTERED matched=3; close відхилений без зміни стану.
- AC-07 → TC-SIF-API-007 → `reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory`: заплановано; Видалення після перевідкриття звільняє лише свій рядок. Збережений match=3 незмінний; receipt covered=3; історія REOPENED/LINE_ADDED/LINE_REMOVED/MATCH_REMOVED і причина.
- AC-08 → TC-SIF-API-008 → `anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt`: заплановано; Anonymous і користувач без документарних прав. Anonymous 401/403; owner 403/404; накладна й покриття незмінні.
- AC-02 → TC-SIF-API-009 → `concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity`: заплановано; Конкурентне й сумісне покриття спільного надходження. Рівно один конфліктний успіх; сумісні успішні; covered 4/5; stock=5; HTTP overlap>0.
- AC-03 → TC-SIF-UI-001 → `draftCreatedThroughUiReopensFromRegistry`: заплановано; Чернетка створюється та відкривається з реєстру. DRAFT після GET; оригінальна назва на картці; дія рядка має правильний підпис.
- AC-01 → TC-SIF-UI-002 → `excelPreviewAndReceiveSaveInvoiceTogether`: заплановано; Excel preview і підтвердження приймання з накладною. Кількість 1234.5; бухгалтерська назва; invoice CLOSED, receipt COVERED.
- AC-07 → TC-SIF-UI-003 → `reopenedCardSupportsAddingAndRemovingPositions`: заплановано; Додавання й видалення рядка на перевідкритій картці. Обидві кнопки доступні; попередження про звільнення; matched/covered=0 після GET.
- AC-01 → TC-SIF-API-010 → `equipmentSerialAndAccountingNamePersistWithInvoice`: заплановано; Обладнання з serial і бухгалтерською назвою приймається разом. CLOSED; одна конкретна equipment ID у match та units; оригінальна назва.
- AC-05 → TC-SIF-API-011 → `kitUsesReceivedTemplateVersionAndClosesAfterLatePart`: заплановано; Комплект зберігає версію шаблону та приймає пізню складову. Спочатку KIT_INCOMPLETE/ENTERED; після складової CLOSED; templateVersion=v1; PART_RECEIVED в історії.
- AC-05 → TC-SIF-API-012 → `kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart`: заплановано; Комплект без шаблону дотримується погодженого складу. Приймання дозволене; до повноти ENTERED; пізня складова закриває накладну.
- AC-02 → TC-SIF-API-013 → `concurrentDuplicateCreationHasOnePersistedInvoice`: заплановано; Конкурентне внесення одного номера не створює дубль. HTTP overlap>0; один 2xx, інший 400/409; рівно одна накладна; matched=covered=2.
- AC-01 → TC-SIF-UI-004 → `equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation`: заплановано; Excel обладнання переносить serial і назви та зберігає накладну. Дві одиниці з точними serial і бухгалтерськими назвами; invoice CLOSED.
- AC-03 → TC-SIF-UI-005 → `receivingFromInvoicePrefillsOnlyOutstandingQuantity`: заплановано; Приймання з картки підставляє тільки залишок. Номер підставлено; source заблокований; кількість 5; та сама накладна CLOSED.

## Суміжна регресія

Підтримуваний invoice-import suite (ресурсний Excel-імпорт), framework suite та RegressionSuiteCompletenessTest. Повна ERP-регресія не потрібна: продуктовий код не змінюється.

## Межі

Реальні HTTP-перегони не доводять перекриття транзакцій БД. Номер після скасування й семантика додавання без шаблону перевіряються за вимогою користувача, а не підганяються під код. Візуальний стиль — скріншоти ключових форм; автоматична pixel-equality не застосовується.
