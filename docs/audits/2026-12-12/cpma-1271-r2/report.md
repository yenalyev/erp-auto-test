# CPMA-1271 — повторна перевірка експорту назв накладних

Дата: 2026-12-12, Europe/Kyiv. Нове виконання r2 за повторним запитом користувача; історія r1 збережена. ERP dev: frontend https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server. Контракт: [REQ-INVNAME-EXPORT](../../../REQ-INVNAME-EXPORT.md).

## План до запуску

| AC | TC | Автотест | Запланована перевірка |
|---|---|---|---|
| AC-01 | TC-INVNAME-EXP-API-001 | InvoiceNameExportApiTest#resourceExportsKeepReceiptNamesAndBlankValues | Обидва endpoints, include_batches=false/true; назви Unicode А/Б/порожньо за ID отримання; кількості 1/2/3 |
| AC-01 | TC-INVNAME-EXP-UI-001 | InvoiceNameExportUiTest#receivedJournalDownloadsInvoiceNames | Реальні завантаження звичайного і попартійного XLSX зі сторінки Отримано |
| AC-01 | TC-INVNAME-EXP-UI-002 | InvoiceNameExportUiTest#globalExportDownloadsInvoiceNames | Реальні завантаження обох режимів зі сторінки Експорт даних |
| AC-02 | TC-INVNAME-EXP-UI-004 | InvoiceNameExportUiTest#renamedReceiptFieldSavesEnteredInvoiceName | Новий підпис поля, введення Unicode, submit, GET, reload, експорт |
| AC-03 | TC-INVNAME-EXP-API-002 | InvoiceNameExportApiTest#equipmentExportKeepsNamesPerInventoryNumber | Назви та порожнє значення за інвентарними номерами |
| AC-03 | TC-INVNAME-EXP-UI-003 | InvoiceNameExportUiTest#equipmentListDownloadsInvoiceNames | Реальна кнопка експорту майна та вміст XLSX |
| AC-04 | TC-INVNAME-EXP-API-003 | InvoiceNameExportApiTest#scopedAndAnonymousExportsDoNotLeakInvoiceNames | Порожня контрольна локація, anonymous для трьох endpoints, повторне читання без змін |

Усі результати до запуску — заплановані. Суміжна регресія: TC-REL-COL-API-001/002/005/006; перевірки тестового коду: framework suite з RegressionSuiteCompletenessTest. Повна ERP/RBAC-регресія не входить до цього прогону.

Використовуються наявні сім автотестів, стабільні ID та підтримуваний suite invoice-name-export; класи зареєстровані в regression, relocations та ui. Уточнено лише описи історичного дефекту без зміни очікувань.

Підготовка: ADMIN, власні динамічні root/source/control/supplier, ресурс і три отримання, три одиниці майна. Cleanup лише зареєстрованих ID; suite sweep вимкнений. Ризик перегонів відсутній у межах зміни: підпис поля та читання/серіалізація не змінюють алгоритм залишків, резервування або нумерації; arrange послідовний.

## Ревізії SUT

| Репозиторій | Forgejo URL | Робоче дерево | Отримана і прочитана ревізія |
|---|---|---|---|
| backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka; HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; незбережені зміни | forgejo/develop 71229514242d9e353d3d0c5b73610c1ef5d69b4b; fetch успішний; develop позаду на 446, локальних комітів поза ref 0 |
| frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka; HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; незбережені зміни | forgejo/develop 5fed7ef1d6890dfd8d75a4380c9cb892827f5453; fetch успішний; develop позаду на 551, локальних комітів поза ref 0 |

Початковий sandbox-fetch не міг записати FETCH_HEAD; повтор із дозволом виконався успішно. Checkout не оновлювався через незбережені зміни. Код прочитаний через git show/git grep отриманого ref: ExcelExportService (обидва заголовки та accountingName), EquipmentItemCard, useEquipmentCreate (items[].accResourceId = accountingName.trim() || null). Продуктові файли не редагувались. SHA розгорнутого dev не встановлено.

## Фактичні результати

Основний прогін: **7 PASS / 0 FAIL / 0 SKIP**, configuration failures 0; усі сім Allure results passed, Maven BUILD SUCCESS. [TestNG XML](cpma-1271-dev-20261212-r2/testng-results.xml), [результати та індекс доказів](cpma-1271-dev-20261212-r2-evidence.md): 14 XLSX-вкладень і 11 скріншотів, HTTP-відповіді та розібрані рядки. Кількість вкладень не прирівнюється до кількості незалежних перевірок.

| AC | TC і результат | Доказ та межі |
|---|---|---|
| AC-01 | API-001, UI-001, UI-002 — PASS | Обидва endpoints і обидві сторінки; звичайний та попартійний XLSX. Точні Unicode назви А/Б та порожня клітинка за ID отримання, кількості 1/2/3. Чотири API export calls повернули 200; обидва UI flow завантажили файли |
| AC-02 | UI-004 — PASS | Новий label видимий, старий відсутній; введення Unicode та submit через UI, GET отримання, reload і точна введена назва в XLSX |
| AC-03 | API-002, UI-003 — PASS | Колонка рівно одна; назви та порожнє значення відповідають інвентарним номерам; додаткова UI-одиниця також містить введену назву |
| AC-04 | API-003 і повторні GET fixture — PASS | Контрольна локація порожня; anonymous 401/403 для трьох endpoints; отримання, назви та кількості не змінені. Повна рольова матриця не запускалась |

Історичний HTTP 500 при попартійному експорті отримання без назв рядка і партії **не відтворено**. Нових продуктових дефектів у виконаному scope не виявлено. Свіжий код Forgejo перевірений, але SHA розгортання dev не встановлено.

Суміжна регресія: **4 PASS / 0 FAIL / 0 SKIP**, configuration failures 0: TC-REL-COL-API-001/002/005/006 — порядок колонок, тип отримувача, відповідність обом вкладкам журналу без дублювання партій, включення сьогодні та виключення завтра. [TestNG XML](cpma-1271-adjacent-dev-20261212-r2/testng-results.xml), [докази](cpma-1271-adjacent-dev-20261212-r2-evidence.md). Групові JDBC-сценарії виключені зі scope: фіча не змінює правила групування.

Framework: **191 PASS / 0 FAIL / 0 SKIP**, configuration failures 0; RegressionSuiteCompletenessTest PASS. [XML](framework-testng-results.xml). Основний Maven прогін скомпілював актуальні класи; framework та adjacent виконані через surefire:test на цих class-файлах із окремими каталогами результатів, без конкурентної перекомпіляції. Python sync/collector py_compile PASS. Нові runnable класи не створювались; стабільні TC ID та suite registration збережені.

## Cleanup

**PASS**. Обидві cleanupInvoiceExport конфігурації успішні: errors=[], equipment cleanup errors=0. Власні отримання видалено, equipment GET 404, ресурс і моделі архівовано; для всіх восьми локацій повторний GET active=false. Додаткова UI-одиниця 3551 прибрана. Маркери, ID та висновки: [verification.md](verification.md).

Суміжний cleanup PASS, configuration failures 0: прибрано власні запаси, вимкнено вибір партій, архівовано ресурси та локації, для локацій виконано GET active=false. Завершені переміщення залишені як історія ERP за контрактом наявної fixture.

## TCM

Конектори мають застарілі endpoints tcm.lab і localhost:8100; використано AI API погоджених tcm.local та localhost:18100. Результати r1 збережені окремо.

- Production http://tcm.local, project 1: [REQ-INVNAME-EXPORT і сім кейсів](http://tcm.local/projects/1?feature=216), AC-01–04 оновлено та перевірено повторним GET. [Readback](tcm-production-records.md). Автоматизація прив'язана до виконуваних методів зі стабільними ID.
- Основний [прогін 575](http://tcm.local/test-runs/575): 7 PASS; matched=7, unmatched/outOfScope порожні; run items і executionStatus усіх семи кейсів перевірені повторним GET. [Readback](cpma-1271-dev-20261212-r2-tcm-production-run.md).
- Суміжний [прогін 576](http://tcm.local/test-runs/576), [REQ-REL-COL і кейси](http://tcm.local/projects/1?feature=176): 4 PASS; matched=4, unmatched/outOfScope порожні; run items і executionStatus чотирьох кейсів перевірені GET. [Readback](cpma-1271-adjacent-dev-20261212-r2-tcm-production-run.md).
- Stage http://localhost:18100: **заблоковано**, WinError 10061 / connection refused до першого GET. REQ/AC/кейси й результати r2 не синхронізовані; поточний стан stage не підтверджений. [Причина та збережений план відновлення](tcm-stage-pending.md).

## Статус

Стан продукту: всі три вимоги користувача та суміжний AC-04 пройшли на dev у зазначеному scope. Повна ERP/RBAC-регресія не виконувалась.

Стан роботи агента: **частково виконано** через недоступний stage TCM; API/UI, суміжна регресія, framework, докази, cleanup та production TCM завершені. Для завершення stage-частини потрібний доступний localhost:18100, синхронізація збереженого контракту й обох фактичних payload r2 та повторний GET; ERP-тести для цього повторювати не потрібно.
