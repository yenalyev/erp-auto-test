# CPMA-1259 — документообіг накладних — dev — 2026-12-18

## Контракт і scope

Джерело: повний текст CPMA-1259, наданий користувачем 2026-12-18; reporter vector, дата задачі 2026-12-03. Базові сім критеріїв та інтерфейс відповідають стабільним AC-01…08 у [вимогах](../../../REQ-SUPPLIER-INVOICE-FLOW.md). AC-09…12 — чинна суміжна регресія. Очікування не адаптуються до фактичної відповіді ERP.

ERP: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`. До запуску GET frontend=200, неавторизований GET `/api/v1/users/me`=401. Перші мережеві спроби sandbox не дозволяли DNS; перевірка поза sandbox підтвердила доступ. Production ERP не тестується.

Підтримуваний suite: `supplier-invoices`, 30 API + 20 UI тестів; `framework` — перевірки тестового коду та повноти `regression.xml`. Обидва класи вже включені до domain suite і `regression.xml`. Повна ERP-регресія поза scope: зміна стосується лише тестових даних і незалежної перевірки постачальників.

## План → фактичні результати

До запуску всі наведені нижче перевірки заплановано. Фінальні статуси й докази будуть внесені після аналізу TestNG/Allure; наявність методу не означає PASS критерію.

| AC | TC / метод у SupplierInvoiceFlowApiTest або SupplierInvoiceFlowUiTest | До запуску |
|---|---|---|
| AC-01: разом, Excel, назви, serial, атомарне збереження | API-001 `goodsAndInvoiceAreSavedTogether`, API-010 `equipmentSerialAndAccountingNamePersistWithInvoice`; UI-002 `excelPreviewAndReceiveSaveInvoiceTogether`, UI-004 `equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation` | Заплановано |
| AC-02: товар перший, дубль будь-якої дати, кандидати, serial, неоднозначність | API-002/004/013/014/015/030; UI-006 `controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview` | Заплановано |
| AC-03: документ перший, чернетка, залишок, різні дні | API-003 `draftIsReadBackAndCoversReceiptsOnDifferentDays`; UI-001 `draftCreatedThroughUiReopensFromRegistry`, UI-005 `receivingFromInvoicePrefillsOnlyOutstandingQuantity` | Заплановано |
| AC-04: невідомий рядок, ідентифікація, зняття, частковість | API-005 `unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability`; API-029 / UI-018 — суміжна ідентифікація моделі | Заплановано |
| AC-05: конкретний комплект, версія шаблону, без шаблону, пізня частина | API-011 `kitUsesReceivedTemplateVersionAndClosesAfterLatePart`, API-012 `kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart`; UI-008 `kitCompositionPopupReturnsAndLatePartClosesInvoice` | Заплановано |
| AC-06: незалежне закриття | API-002/003/006, API-011/012 — комплектація | Заплановано |
| AC-07: перевідкриття, додати/видалити, точне звільнення, історія | API-007 `reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory`, API-005 — MATCH_REMOVED; UI-003 `reopenedCardSupportsAddingAndRemovingPositions` | Заплановано |
| AC-08: статуси, причини уваги, дія рядка, попапи | UI-001/006/007/008; API-008 — права | Заплановано |
| Конкурентні інваріанти | API-009: конфліктне 4+4 та сумісне 2+3 покриття 5; API-013: один supplier+number; API-020/027: редагування/каталог | Заплановано |
| Суміжні AC-09…12 | API-016…029; UI-009…020 | Заплановано |

Префікс усіх ідентифікаторів таблиці — `TC-SIF-`. Повний зв'язок TC → метод → результат буде у файлі доказів.

Додано `TC-SIF-API-030`: два динамічні постачальники, однаковий номер, виключення чужих кандидатів/пропозицій, відхилення прямого чужого match, повторний GET обох документів і покриття, наступний валідний match, перевірка запасів. Власний додатковий постачальник відстежується чинним cleanup фікстури. Замінено застарілий `FUND` на чинний `VOLUNTEER` у API-підготовці та UI-виборі; бізнес-assert незмінні.

## Код SUT та свіжість

| SUT | Forgejo URL | Checkout / HEAD | Отриманий і прочитаний ref | Результат |
|---|---|---|---|---|
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | `codex/planerka`, `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `forgejo/develop`, `1fa6154832c65495bfa6e598225488bc08f5fbcc` | Fetch успішний поза sandbox. Локальна develop: 0 власних / 485 відсутніх комітів. Checkout не оновлено: брудне дерево. |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | `codex/planerka`, `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `forgejo/develop`, `4b2dbcc4712361db80da59e513691b5a934f024f` | Fetch успішний поза sandbox. Локальна develop: 0 власних / 587 відсутніх комітів. Checkout не оновлено: брудне дерево. |

Прочитано через `git show` / `git grep forgejo/develop`: EquipmentReceiptRequest, EquipmentValidator, EquipmentProvider, SupplierInvoiceMatchRequest, SupplierInvoiceMatchingService; useEquipmentCreate, ProviderPicker, SupplierInvoiceFormDialog. `FUND` відсутній у enum; провайдер обов'язковий, `VOLUNTEER` підтримується. Пошук кандидатів обмежено supplier ID; match перевіряє належність надходження. Джерело очікуваної ізоляції — AC-02, не реалізація. Розгорнуту ревізію dev не підтверджено.

## Запуск, cleanup і TCM

Основний прогін: `cpma-1259-dev-20261218-r1`. Параметри: `env=dev`, `suite=supplier-invoices`, `tcm.enabled=false`, `tcm.outbox.only=true`, `suite.artifact.sweep=false`; окремі каталоги TestNG, Allure та outbox у `target/cpma-1259-dev-20261218-r1`. Listener зберігає фактичні результати локально; публікація обох TCM виконується після перевірки.

Глобальний sweep вимкнено, щоб cleanup обмежувався сутностями цього прогону. Чинні alwaysRun hooks скасовують власні документи, видаляють чернетки/надходження, архівують власні локації/ресурси/моделі з GET. Скасовані накладні зберігаються як історія. Конкурентні запити мають barrier, прогріті клієнти й вимір HTTP overlap; це не доводить перекриття транзакцій БД.

TCM connectors налаштовані на застарілі адреси; використовується прямий AI API з окремими токенами без їх виведення. До змін прочитано feature і 49 кейсів у кожному endpoint: production `http://tcm.local` (feature DB 219), stage `http://localhost:18100` (feature DB 149), project 1. Знімки до змін: [production](tcm-production-before.md), [stage](tcm-stage-before.md). Результат синхронізації й посилання на прогони буде додано після readback.

Статус роботи: виконується. Стан продукту: висновок очікує фактичного прогону.

Проміжна верифікація: [framework](framework.md) — 193 PASS, 0 FAIL, 0 SKIP; `RegressionSuiteCompletenessTest` PASS. Синхронізацію визначень обох TCM перевірено: [production](tcm-production-definitions.md), [stage](tcm-stage-definitions.md), по 24 актуалізовані базові кейси, 12 збережених AC; раніше додані суміжні кейси не видалялись. Новий `TC-SIF-API-030` пов'язаний з AC-02 та CPMA-1259 (DB 3074 / 2014).
