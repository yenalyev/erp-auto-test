# Ретест переповнення модалки масового редагування майна

Run: `equipment-bulk-overflow-20261214-01`, 14.12.2026 Europe/Kyiv.
Контракт: опис користувача; REQ-EQU-BULK-EDIT / AC-02.
ERP: dev, UI `https://dev.cukerochka.sbs/equipment`, API `https://dev.cukerochka.sbs/server`.

## Контракт і перевірки

Розширено існуючий `TC-EQU-BULK-UI-001` / `EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen`.
Chromium 1280×720: API-підготовка ADMIN на динамічній локації, 10 позицій / 11 одиниць, довга назва 120–130 символів.
UI-вибір → відкриття → «Ще 7 позицій…» → прокрутка → скасування → повторне відкриття.
Перевіряються ellipsis, горизонтальні межі рядків/кількостей/джерел/кнопок і відсутність горизонтального переповнення в чотирьох станах.
Повні GET snapshots мають залишитися незмінними; tracked cleanup підтверджує видалення власних одиниць і архівацію локацій.

До запуску всі наведені сценарії були заплановані. Фактичний стан після виконання:

| AC | TC / метод | Результат і доказ |
| --- | --- | --- |
| AC-02: назва, межі, розгортання, scroll, reopen | UI-001 / groupedCountCollapsedListScrollAndReopen | PASS у повторному прогоні; [результат](retest/execution-summary.md), [межі та скріншоти](retest/evidence/index.md) |
| AC-01: одиниці та дія, reader | UI-001 / groupedCountCollapsedListScrollAndReopen; UI-005 / readerCannotSeeBulkEditAction | PASS; retest/execution-summary.md, attempt-1/execution-summary.md |
| AC-03: спільні/різні джерела й dirty state | UI-002 / commonProviderPrefillAndDirtyState; UI-003 / mixedProvidersSaveAndPreserveFiltersAndSort | PASS; [перший прогін](attempt-1/execution-summary.md) |
| AC-04: збереження, GET, ізоляція, DESC | API-001 / changesOnlyProviderForEverySelectedUnit; UI-003 / mixedProvidersSaveAndPreserveFiltersAndSort | PASS; attempt-1/execution-summary.md |
| AC-05: відмова, права, error/retry | API-002 / invalidRequestChangesNoUnits; API-003 / scopedPermissionsRejectEntireMixedSelection; UI-004 / rejectedSaveKeepsDialogSelectionAndSupportsRetry | PASS; attempt-1/execution-summary.md |
| AC-06: атомарність конкурентних змін | API-004 / concurrentBatchesPreserveAtomicProvider | PASS; attempt-1/execution-summary.md, [HTTP intervals](attempt-1/evidence/index.md) |

Підтримуваний `equipment-bulk-edit` виконує 4 API + 5 UI; клас уже включений також у equipment, ui та regression.
Після змін запускається framework suite з RegressionSuiteCompletenessTest.
Для суто клієнтської геометрії немає ризику перегонів. Суміжне збереження provider має такий ризик; існуючий API-004 перевіряє barrier, HTTP overlap, фінальну атомарність та контрольні дані.
Процедуру concurrency.md прочитано. HTTP overlap не доводить перекриття транзакцій БД.

## Актуальність SUT

Fetch точних Forgejo remotes успішний. Робочі дерева обох SUT мають сторонні зміни на `codex/planerka`; checkout/merge не виконувались.
Локальна develop не має комітів поза Forgejo develop: backend 0/456, frontend 0/564.
Код читався через `git show` / `git grep forgejo/develop`; продуктові файли не редагувалися.

| SUT | Forgejo URL | Робоча гілка / HEAD | Отриманий і прочитаний develop SHA |
| --- | --- | --- | --- |
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `5606ab57170b2f1f6801de487ccf340aeaccf20e` |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `68eaf08ecae8827ea2b027bc9c1aca872c16f390` |

UI `BulkEditDialog.tsx`: список `min-w-0`, назва `truncate`, кількість `shrink-0`; джерела flex-wrap.
`equipmentBulkEdit.ts`: PUT `/equipment/provider` з `{ids,provider}`; backend EquipmentController → transactional EquipmentFacade.updateProvider.
Локальна реалізація не доводить розгортання; висновок визначає фактичний dev-прогін.

## Фактичне виконання

Початкові кроки дефекту повторено на dev у Chromium 1280×720. Створено 10 позицій / 11 одиниць; повна довга назва має 126 символів.
Назва збережена в `title` і тексті DOM; CSS `ellipsis`, `overflow-x:hidden`, `white-space:nowrap`, `scrollWidth > clientWidth` назви підтверджують обрізання.
Вибір, «Ще 7 позицій…», прокрутка, скасування та повторне відкриття виконані реальними UI-діями.

**Заявлений продуктовий дефект не відтворився.**

| Стан | Права межа модалки | Права межа довгого рядка | Права межа блоку джерел | clientWidth / scrollWidth модалки |
| --- | ---: | ---: | ---: | ---: |
| Згорнуто | 864 | 826 | 839 | 446 / 446 |
| Розгорнуто | 864 | 822 | 839 | 446 / 446 |
| Розгорнуто і прокручено | 864 | 822 | 839 | 446 / 446 |
| Повторно відкрито | 864 | 826 | 839 | 446 / 446 |

Числові докази охоплюють кожен рядок, span назви й кількості, radiogroup, кожен radio та кнопки, включно із закриттям.
Після скасування повні GET snapshots усіх 11 одиниць незмінні.

![Модалка: довга назва обрізається, кількість і джерела всередині](<retest/evidence/TC-EQU-BULK-UI-001 _ collapsed selection-f9c47da6-41bc-406b-9ea4-1f76f527b2c7-attachment.png>)

Перший підтримуваний suite: `mvn test -Denv=dev -Dsuite=equipment-bulk-edit -Dtcm.enabled=false`.
Фактично **8 PASS / 1 FAIL / 0 SKIP**, 48/48 configuration entries PASS. FAIL UI-001 спричинила помилка нового вимірювання тесту:
при повторному відкритті координати root і дочірніх елементів читались послідовно під час CSS-анімації.
Root встигав переміститися між читаннями (у доказі modalRight=680.79, пізніші елементи вже біля 839); перші три стани були коректні.
Це технічний FAIL тесту, а не підтверджений дефект продукту. [Перший результат та cleanup](attempt-1/execution-summary.md), [історичні докази](attempt-1/evidence/index.md).

Вимірювання виправлено: очікування завершення скінченних Web Animations без довільного sleep, потім усі координати читаються одним DOM snapshot.
Скріншоти згорнутого, розгорнутого й повторно відкритого станів робляться після стабілізації.
Assertions очікуваної геометрії збережені. Продуктовий код не змінювався.

Зачеплений сценарій повторено окремо дозволеним `-Dtest=EquipmentBulkEditUiTest#groupedCountCollapsedListScrollAndReopen`:
**1 PASS / 0 FAIL / 0 SKIP**, 9/9 configuration entries PASS, Maven завершено 18:18:20 Europe/Kyiv.
Цей runner не підключає suite listeners; фактичний результат публікується вручну через штатний import API з окремим remoteRunId.
Суміжні 8 сценаріїв не повторювалися без потреби: зміна торкнулася тільки вимірювання UI-001; їхні результати залишились у початковому прогоні.
Це 9 різних кейсів із фінальним PASS у двох фактичних виконаннях, а не один вигаданий прогін «9 PASS».
Не перевірялися інші браузери, viewport, всі довжини назв, повна матриця ролей або бізнес-операція запиту до служби; повна ERP-регресія поза scope ретесту геометрії.

Cleanup підтверджено **10/10**: у першому прогоні 9 `Equipment quantity cleanup` з `errors=0`, у повторному — 1 з `errors=0`.
Усі створені одиниці видалені з GET 404, моделі архівовані, категорії видалені, власні локації архівовані з повторним GET; scoped актори деактивовані з GET.
Не видалялися сторонні дані. Скриншоти та відібрані текстові докази збережені в Markdown/PNG; необроблені build/TestNG/Allure артефакти — у `target/equipment-bulk-overflow-20261214-01/`.

Framework після початкових змін і після виправлення вимірювання: обидва **191 PASS / 0 FAIL / 0 SKIP**;
RegressionSuiteCompletenessTest PASS. [Перший framework](framework-summary.md), [після виправлення](framework-r2/framework-summary.md).
Завершальний framework після перестановки скріншотів: **191 PASS / 0 FAIL / 0 SKIP**, 15/15 configuration entries PASS, Allure 191 passed.
RegressionSuiteCompletenessTest PASS; завершено 18:19:37 Europe/Kyiv. [Остаточний framework](framework-final/framework-summary.md).

## TCM

Публікацію listener вимкнено через `-Dtcm.enabled=false`; записи синхронізуються окремо з перевіреними endpoint.
MCP налаштовані на інші адреси (`tcm.lab`, порт 8100), тому використовуються AI API `http://tcm.local` та `http://localhost:18100`, project 1.
Початкові мережеві перевірки в пісочниці: DNS dev/production недоступний; stage відхиляє з'єднання. Для відокремлення обмежень пісочниці виконуються дозволені мережеві звернення поза нею.
Dev HTTP 200 підтверджено. Production TCM доступний поза пісочницею; readback AC-02 уже підтвердив вимогу 1280×720 (feature DB 221, AC DB 1182).
Production: [REQ-EQU-BULK-EDIT](http://tcm.local/features/221), 6 AC і 9 існуючих кейсів оновлено й перечитано; дублікати не створювалися.
[Верифікація визначень](production-definitions.md) підтверджує збереження документації та automation links.
Остаточно перечитано й точно зіставлено локальну документацію, повний текст AC-02 та [TC-EQU-BULK-UI-001](http://tcm.local/test-cases/2759):
title, expectedResult, feature/AC, automation=true, uiAutomationIds. [Фінальний readback](production-final-readback.md).
Перший import повернув HTTP 400: поле executedAt було передано з UTC offset, а DTO очікує LocalDateTime.
Колектор виправлено за контрактом TCM; використовується локальний timestamp із native TestNG XML (EET / Europe/Kyiv).
[HTTP 400](attempt-1/production-import-offset-error.md) збережено; повторна публікація використовує той самий remoteRunId.
Перший фактичний [прогін 589](http://tcm.local/test-runs/589) збережено: **8 PASS / 1 FAIL**, matched=9, unmatched=0, outOfScope=0.
Технічний FAIL UI-001 має пояснення помилки вимірювання в actualResult; історичний результат не переписано.
[Import і readback 589](attempt-1/production-equipment-bulk-overflow-20261214-01-results.md).

Окремий [прогін 590](http://tcm.local/test-runs/590): **1 PASS**, matched=1, unmatched=0, outOfScope=0;
remoteRunId `equipment-bulk-overflow-20261214-01-retest`, ERP environment `dev`.
[Import і readback 590](retest/production-equipment-bulk-overflow-20261214-01-retest-results.md).
Це реальний повтор після виправлення тесту, а не редагування статусу початкового прогону.

Stage `http://localhost:18100`: **WinError 10061**, з'єднання відхилено також поза пісочницею.
Вимога, AC, кейси та обидва прогони в stage **не синхронізовані**.
Докази: [definitions error](stage-sync-error.md), [перший import](attempt-1/stage-sync-error.md), [retest import](retest/stage-sync-error.md).
Для повторної синхронізації збережені [початковий payload](attempt-1/results-payload.md), [retest payload](retest/results-payload.md), локальна вимога й штатний sync script.
Потрібно відновити доступність погодженого endpoint, виконати definitions sync та імпорти з тими самими remoteRunId, потім readback; новий ERP-прогін не потрібен.

## Межі висновку

AC-02 перевірено за початковими кроками користувача й додатково після прокрутки та повторного відкриття.
Суміжні AC-01, AC-03–06 мають PASS наведених сценаріїв; це не повна матриця всіх можливих даних і прав.
Стан продукту: заявлений дефект на dev не відтворився, підтверджених нових продуктових дефектів немає.
**Робота агента: частково виконано.** Dev-ретест, 8 суміжних сценаріїв, framework, документація, докази, cleanup та production TCM завершені.
Єдина незавершена частина — синхронізація stage TCM через недоступний endpoint; умова продовження наведена вище.

Повторна спроба за окремим запитом користувача від 14.12.2026 також заблокована `WinError 10061`, включно зі зверненням поза пісочницею.
ERP-тести не запускалися, production TCM не змінювався. [Звіт повторної спроби](stage-resync/report.md).

## Завершення stage-синхронізації 15.12.2026

За явним запитом користувача відновлено PostgreSQL і stage TCM на `localhost:18100`.
Оновлено й перечитано [вимогу / 6 AC](http://localhost:18100/features/153), 9 кейсів,
зокрема [UI-001](http://localhost:18100/test-cases/1710).
Імпортовано з початковими remoteRunId [прогін 268: 8 PASS / 1 технічний FAIL](http://localhost:18100/test-runs/268)
та [прогін 269: 1 PASS](http://localhost:18100/test-runs/269).
Склад, статуси, executedAt та ERP environment `dev` перевірені повторним GET.
ERP-тести повторно не запускалися, production TCM не змінювався.
**Попереднє блокування усунено, роботу завершено.**
[Звіт і докази stage-синхронізації](../../2026-12-15/equipment-bulk-stage-sync-20261215-01/report.md).
