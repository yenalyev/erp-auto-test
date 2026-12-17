# Отримання комплектів обладнання з шаблонами — 2026-12-15

Роботу агента завершено з висновком **«виявлено дефекти»**. За останнім фактичним виконанням кожного з 16 кейсів: **11 PASS / 5 FAIL / 0 SKIP**. П’ять FAIL доводять чотири продуктові дефекти. Фінальний framework suite: **192 PASS / 0 FAIL / 0 SKIP**, зокрема `RegressionSuiteCompletenessTest`.

ERP: **dev**, https://dev.cukerochka.sbs; backend https://dev.cukerochka.sbs/server. Production ERP не тестувався. Поточні статуси зведено з окремих справжніх прогонів r1–r6; синтетичний «зелений» прогін не створювався. Історичні помилки тестів і SKIP збережено.

Продукт не виконує AC-04 і частину AC-08. Фіча не оголошується повністю перевіреною: автоматичне збереження шаблону з наступним отриманням заблоковане відсутньою опцією; точна візуальна відповідність недоступному макету не перевірена.

## Контракт, тести та докази

- [Погоджений опис і всі 9 AC](../../../REQ-EQU-KIT-RECEIPT.md).
- [Початковий план і трасування](plan.md).
- [API-тести](../../../../src/test/java/com/erp/tests/functional/equipment/KitReceiptApiTest.java), [UI-тести](../../../../src/test/java/com/erp/tests/ui/KitReceiptUiTest.java).
- [Fixture](../../../../src/main/java/com/erp/fixtures/KitReceiptFixture.java), [Page Object](../../../../src/main/java/com/erp/pages/KitReceiptPage.java), [підтримуваний suite kit-receipt](../../../../src/test/resources/suites/kit-receipt.xml).
- Обидва класи включені до domain/UI suites та master regression у відповідних секціях обладнання.
- [Фінальні фактичні результати](final-results.json), [framework TestNG](framework-final-testng.xml).

API відтворює справжній multipart `POST /api/v1/equipment/receipts`: спільний header, kit cards, per-block parts, templateAction та assignee. Дані створюються ADMIN у власному дереві локацій; scoped owner має права тільки на створену recipient. Фіксовані environment ID та OWNER_1 не використовуються. Перечитуються kit, кожна складова, template versions, контрольний ordinary item та релевантні контрольні залишки.

## AC → TC → метод → фактичний результат

Префікс TC у таблиці: `TC-KIT-RCV-`.

| AC | Кейси | Фактичний висновок і доказ |
|---|---|---|
| 01 | API-001, UI-007 | PASS: ordinary receipt при вимкненому перемикачі; одна одиниця з inventory та правильною локацією після GET. [r4](kit-receipt-r4-evidence.md), [r5](kit-receipt-r5-evidence.md). |
| 02 | API-001, API-007, UI-003 | PASS: kit та кожна одиниця з власним inventory, kitId і recipient; чужа локація відхиляє scoped owner. UI submit створює два kit. [r2](kit-receipt-r2-evidence.md), [r4](kit-receipt-r4-evidence.md), [r5](kit-receipt-r5-evidence.md). |
| 03 | API-001, UI-001, UI-003 | PASS: незалежні блоки, різні kit serial, ручний/авто inventory; точні назви й кількості складових кожного блоку. [r4](kit-receipt-r4-evidence.md), [r5](kit-receipt-r5-evidence.md), [r6](kit-receipt-r6-evidence.md). |
| 04 | UI-002 | FAIL: опція «Зберегти як шаблон» відсутня. Поява автоматично збереженого шаблону при наступному отриманні не виконана через цей дефект. [r6](kit-receipt-r6-evidence.md). |
| 05 | API-002, UI-005 | PASS у перевіреному API-сценарії: v1 kit → однакові зміни UPDATE → отримання за v2; старий склад і v1 незмінні. UI показує вибір при однаковій зміні та KEEP за замовчуванням. [r2](kit-receipt-r2-evidence.md), [r6](kit-receipt-r6-evidence.md). |
| 06 | API-003, UI-001 | PASS: різні блоки не змінюють шаблон і не дають choice; видалення/повернення складової ізольоване; зміна лише моделі не вважається зміною складу. [r2](kit-receipt-r2-evidence.md), [r6](kit-receipt-r6-evidence.md). |
| 07 | API-004, UI-004 | PASS: NEW зберігає старий шаблон; create/edit/archive через реальний UI без receipt. Архівація створює наступну версію ARCHIVE; архівний badge зникає. [r3](kit-receipt-r3-evidence.md), [r5](kit-receipt-r5-evidence.md). |
| 08 | API-005/006/008/009, UI-005/006 | FAIL: глобальна заборона serial замість меж номенклатури kit; дубль назви із зайвими пробілами; HTTP 500 у гонці manual inventory. PASS підсценарії: внутрішній serial duplicate, зайнятий/повторений inventory, empty template/role, конфлікти ordinary/kit name. [r2](kit-receipt-r2-evidence.md), [r4](kit-receipt-r4-evidence.md), [r5](kit-receipt-r5-evidence.md), [r6](kit-receipt-r6-evidence.md). |
| 09 | API-001 | PASS: kit і всі 6 складових мають того самого employee; опис kit збережено, контрольна одиниця незмінна. [r5](kit-receipt-r5-evidence.md). |

Точні назви методів, статуси, скріншоти та body evidence кожного TC наведені нижче і в linked run evidence. PASS тут означає виконаний описаний сценарій, не повну матрицю всіх ролей та UX-комбінацій.

| TC | Метод | Останній результат | Доказ |
|---|---|---|---|
| TC-KIT-RCV-API-001 | `receivesIndependentKitsAndAssignsEveryPart` | PASS | [kit-receipt-r5](kit-receipt-r5-evidence.md) |
| TC-KIT-RCV-API-002 | `updatesTemplateOnlyForFutureReceipts` | PASS | [kit-receipt-r2](kit-receipt-r2-evidence.md) |
| TC-KIT-RCV-API-003 | `differingBlocksAndRenamedModelsKeepTemplate` | PASS | [kit-receipt-r2](kit-receipt-r2-evidence.md) |
| TC-KIT-RCV-API-004 | `createsNewTemplateAndEditsArchivesWithoutReceipt` | PASS | [kit-receipt-r3](kit-receipt-r3-evidence.md) |
| TC-KIT-RCV-API-005 | `rejectsDuplicateNumbersAtomically` | PASS | [kit-receipt-r2](kit-receipt-r2-evidence.md) |
| TC-KIT-RCV-API-006 | `serialsCanRepeatAcrossKitsAndTemplateNamesAreValidated` | FAIL | [kit-receipt-r2](kit-receipt-r2-evidence.md) |
| TC-KIT-RCV-API-007 | `locationOwnerCannotReceiveIntoOtherLocation` | PASS | [kit-receipt-r2](kit-receipt-r2-evidence.md) |
| TC-KIT-RCV-API-008 | `concurrentAutoAndManualNumbersPreserveUniqueness` | FAIL | [kit-receipt-r2](kit-receipt-r2-evidence.md) |
| TC-KIT-RCV-API-009 | `namesAreNormalizedAndTemplatesRequirePartsAndRoles` | FAIL | [kit-receipt-r5](kit-receipt-r5-evidence.md) |
| TC-KIT-RCV-UI-001 | `togglesFormAndKeepsBlocksIndependent` | PASS | [kit-receipt-r6](kit-receipt-r6-evidence.md) |
| TC-KIT-RCV-UI-002 | `plainKitDefaultsToSavingTemplate` | FAIL | [kit-receipt-r6](kit-receipt-r6-evidence.md) |
| TC-KIT-RCV-UI-003 | `receivesTwoKitsThroughUiAndReadsEveryUnit` | PASS | [kit-receipt-r4](kit-receipt-r4-evidence.md) |
| TC-KIT-RCV-UI-004 | `createsEditsAndArchivesTemplateWithoutReceiving` | PASS | [kit-receipt-r5](kit-receipt-r5-evidence.md) |
| TC-KIT-RCV-UI-005 | `rejectsRepeatedManualInventoryAndShowsTemplateChoiceForUniformChanges` | PASS | [kit-receipt-r6](kit-receipt-r6-evidence.md) |
| TC-KIT-RCV-UI-006 | `serialDuplicateScopeIsOneNomenclatureOfOneKit` | FAIL | [kit-receipt-r4](kit-receipt-r4-evidence.md) |
| TC-KIT-RCV-UI-007 | `ordinaryEquipmentStillReceivesWithKitSwitchOff` | PASS | [kit-receipt-r4](kit-receipt-r4-evidence.md) |

## Дефекти

1. **Відсутнє автоматичне збереження комплекту як шаблону (AC-04).** Форма отримання → «Це комплект» → «Без шаблону». Expected: видима увімкнена за замовчуванням опція «Зберегти як шаблон». Actual: лише кнопка ручного створення шаблону. Вплив: вимога автоматичного повторного використання складу не виконується. Доказ: TC-KIT-RCV-UI-002, r6, screenshot у run evidence.

2. **Serial перевіряється глобально замість номенклатури одного kit (AC-08).** Два блоки одного шаблону → той самий serial у кабелі кожного kit. Expected: збереження дозволене, лише попередження. Actual: UI submit disabled, прямий API повертає 400 `kits[0].kits[1].parts[0].serialNumbers[0]` із повідомленням, що serial уже існує. Вплив: валідне надходження не можна оформити. Докази: TC-KIT-RCV-API-006 r2, TC-KIT-RCV-UI-006 r4. При цьому заборонений дубль усередині однієї номенклатури та лічильники 2/2 → 1/2 перевірені успішно.

3. **Не нормалізуються зайві внутрішні пробіли в назві (AC-08).** Створити шаблон `<marker> template`; POST другого з назвою `  <MARKER>   TEMPLATE  `. Expected: 400, новий шаблон не створено. Actual: 200 і нові template/model ID. Вплив: дублікати назви всупереч погодженому порівнянню. Доказ: TC-KIT-RCV-API-009 r5; інші незалежні перевірки методу виконані через SoftAssertions і пройшли. Прийнятий дубль відстежений та прибраний fixture.

4. **HTTP 500 при одночасному отриманні з однаковим manual inventory (AC-08).** Два прогріті клієнти, однаковий snapshot, barrier, однаковий ручний inventory kit. Expected: один успіх, друга контрольована відмова 400/409. Actual: один успіх та 500 `Something went wrong`. Вплив: неконтрольована серверна помилка при конкурентних діях. Доказ: TC-KIT-RCV-API-008, r1 і r2. У r1 перекриття HTTP: auto 1070.0787 ms, manual conflict 586.5142 ms. Кожний успішний kit і його 3 складові перечитані; inventory не дублюються; контроль незмінний. Перекриття HTTP не доводить перекриття DB-транзакцій; точну причину 500 серверними логами не підтверджено. Повтори незмінного дефекту припинено.

## Справжні прогони й помилки тестової підготовки

| Прогін | TC PASS | TC FAIL | TC SKIP | Configuration failures |
|---|---:|---:|---:|---:|
| [kit-receipt-r1](kit-receipt-r1-evidence.md) | 3 | 7 | 3 | 1 |
| [kit-receipt-r2](kit-receipt-r2-evidence.md) | 5 | 3 | 7 | 15 |
| [kit-receipt-r3](kit-receipt-r3-evidence.md) | 1 | 0 | 0 | 0 |
| [kit-receipt-r4](kit-receipt-r4-evidence.md) | 2 | 3 | 0 | 1 |
| [kit-receipt-r5](kit-receipt-r5-evidence.md) | 2 | 1 | 0 | 0 |
| [kit-receipt-r6](kit-receipt-r6-evidence.md) | 2 | 1 | 0 | 0 |

Це counts бізнес-кейсів; конфігураційні методи наведено окремо. Оригінальні TestNG XML з фактичними total/failed/skipped збережено в каталогах відповідних прогонів.

Виправлені помилки тестів: включення змінних template stats до snapshot; читання історичної версії після archive замість нової версії ARCHIVE; `storageId` замість `storageIds`; два початкові UI-рядки шаблону; HTTP 201 замість 200; нестворена UI-категорія; cleanup призначених після ungroup складових та регістр marker у прийнятому дефектному дублі. У r2 одночасна перекомпіляція спричинила missing test class і UI SKIP. Зачеплені перевірки повторені послідовно; фінальні r5/r6 мають 0 configuration failures, а поточні статуси всіх 16 кейсів не містять SKIP.

Суміжний TC-SIF-API-011: r3 FAIL через застарілий тестовий provider FUND; замінено на VOLUNTEER за актуальним контрактом. [r4 PASS](kit-receipt-r4-adjacent-evidence.md): отримання kit за v1, публікація v2 та приймання пізньої складової; invoice CLOSED, templateVersion=v1, історія PART_RECEIVED. Зміна продуктового коду не виконувалася.

Фінальний framework suite: 192 PASS; `allRunnableErpTestsAreRegisteredInRegressionSuite` PASS. Попередній framework також 192 PASS. Тести framework працюють із локальними HTTP stubs; їхні контрольовані warning щодо id 71/72 не є змінами ERP dev. Повну ERP-регресію не запускали; суміжний scope: ordinary receipt, template versions/late part invoice, framework і suite completeness.

## Cleanup

Cleanup підтверджений. Успішні receipt та кожний прийнятий kit/unit відстежувалися до assertions; ungroup → return assignment за потреби → retire → видалення лише власних receipt → GET 404. Створені resources і locations архівовані з GET active=false; шаблони архівовані; моделі перевірені ARCHIVED та equipmentCount=0; scoped actor деактивований.

- [r1: належність точних ID і SHA відповідей](r1-cleanup-ownership.md), [live GET перед відновленням](r1-cleanup-live-ownership.md), [відновлення assigned cleanup](r1-cleanup-recovery.md), [фінальні GET моделей](r1-model-cleanup-readback.md).
- [r4: cleanup моделей прийнятого дефектного дубля](r4-model-cleanup-readback.md).
- Звичайний tracked cleanup і повторні GET кожного прогону збережені в run evidence; r5 та r6 cleanup без configuration failures.

Початкові відновлювальні дії двічі відхилив auto-review через недостатньо доведену належність пов’язаних ID. Після read-only звірки всіх записів і звуження маніфесту операції були дозволені та завершені. Невирішених approval-блокувань немає. Чужі записи не видалялися. Історія операцій та архівні тестові записи залишаються як очікувана модель cleanup ERP.

## Ревізії Forgejo

Fetch обох репозиторіїв успішний. Чистоти робочих дерев немає, тому checkout/merge не виконувалися; продуктові зміни користувача збережені. Контракт читався через `git show`/`git grep forgejo/develop`. Деталі: [source-revisions.json](source-revisions.json).

| Репозиторій | Forgejo URL | Гілка і HEAD робочого дерева | Отриманий і фактично прочитаний develop SHA |
|---|---|---|---|
| tk | https://forgejo.faita.army/CandyShop/candyshop-backend.git | `codex/planerka` / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `c81ebdd93f574d3ef46a4e7b40e164648de0fa8d` |
| tk-ui | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | `codex/planerka` / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `edca5f01d3c5f39cca6722cb7b4ddf1ddb938681` |

У локальних develop немає комітів поза отриманим Forgejo develop; відставання backend 464, frontend 571 коміт. Поточні checkout — dirty `codex/planerka`, їхні SHA та SHA прочитаного remote ref не ототожнюються. Локальний код не використовувався як доказ розгортання: висновки продукту спираються на dev responses/UI.

Підтвердження реалізації у прочитаних ревізіях: backend `EquipmentReceiptValidator.java:255,272` має спільний serial set і глобальний existsBySerialNumber; frontend `useEquipmentCreate.ts:279,840` збирає serial усієї форми і блокує submit; `KitReceiptSection.tsx:198,211` пропонує ручну кнопку створення шаблону. `EquipmentService.java:230` використовує trim та case-insensitive lookup без стискання внутрішніх пробілів.

## Межі перевірки

Макет Claude недоступний через web tool. Не виконано pixel-by-pixel звірку макета, повну матрицю ролей, навантаження, всі комбінації категорій і повторів serial між різними номенклатурами та окремими давніми отриманнями. Не виконано автоматичний save-template → наступне отримання через доведений дефект AC-04. Частина UX, зокрема прямий перехід «Оформити як комплект» із конфлікту ordinary назви та точний текст попередження про наявний serial, не перевірялася окремими UI-сценаріями. Ці межі не позначені PASS.

## TCM

- [Production: вимога, 9 AC, 16 TC](http://tcm.local/features/227/detail).
- [Stage: вимога, 9 AC, 16 TC](http://localhost:18100/features/158/detail).
- [Усі окремі прогони, точні статуси й фінальна GET-звірка](tcm-final-verification.md).

У кожному TCM збережено 6 прогонів фічі та 2 окремі суміжні прогони. Вимоги не змінювалися під дефекти. Після кожного імпорту повторно прочитані run items та executionStatus; фінальна звірка додатково перевіряє документацію, AC та всі 16 статусів. Обидва TCM містять environment=dev.
