# Повернення обладнання зі списання — тестування 29.10.2026

## Висновок

На dev ERP звичайне повернення зі списання створює запис, видимий в історії одиниці та Історії операцій. **Виявлено дефект конкурентного повернення: два одночасні запити можуть створити два записи замість одного.** Найпізніший доступний мережевий ретест: **6 PASS / 1 FAIL / 0 SKIP**, configuration failures — 0. Початковий прогін цього аудиту мав **7 PASS / 0 FAIL / 0 SKIP**; його успішна перевірка перегонів не спростовує пізніше зафіксований дефект.

Статус роботи агента: **завершено, виявлено дефект**. Стан продукту: звичайний сценарій AC-01 і UI AC-02 — PASS; AC-03 — FAIL через дублювання історії при конкурентному поверненні. Усі AC виконано в заявленому scope, але фіча не має загального PASS. Окремий UI-повтор після покращення скріншотів: **1 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0. Framework: **145 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0.

ERP: `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Фактичні endpoint підтверджено логом BaseTest. Production ERP не тестувався. Час виконання й дата — Europe/Kyiv.

## Контракт і реалізація

Джерело очікувань — два пункти запиту користувача; деталізація в [REQ-EQU-RESTORE-HISTORY](../../REQ-EQU-RESTORE-HISTORY.md). Повернення виконується PUT `equipment/{id}/status` з `{status: AVAILABLE, comment}`.

Фактично повернення записується з `operation=ADDED` і повідомленням «Основний засіб … повернено після списання». Вимоги не задають окремого enum або конкретної назви badge. Тест відрізняє новий запис від початкового надходження за snapshot/delta, обладнанням, локацією, часом і змістом повідомлення. Попереднє списання залишається.

Приклад: одиниця `2620`, локація `6487`, повернення `2026-10-29T09:31:08.549Z`, `ADDED`, окремий коментар. [Збережена відповідь](equipment-restore-history-dev-20261029-01-evidence/54230479-c708-4a33-a05e-1365b5d4770b-attachment.json).

## AC → TC → автотест → результат

- **AC-01 → TC-EQRH-API-001 → EquipmentRestoreHistoryApiTest#restorePersistsInBothHistories:** 2 PASS (без коментаря та з українським багаторядковим текстом). Один новий запис в обох історіях; повторні GET, точний коментар, AVAILABLE, незмінний контроль.
- **AC-01 → TC-EQRH-API-002 → #repeatedCyclesPreserveHistory:** PASS. Два повні цикли списання/повернення, збереження попередніх записів; регресія WRITE_OFF.
- **AC-02 → TC-EQRH-UI-001 → EquipmentRestoreHistoryUiTest#restoreVisibleAfterReopen:** PASS. Реальні UI-дії «Зняти зі списання», скасування та підтвердження; запис у деталях та Історії операцій до/після reload; контроль незмінний.
- **AC-03 → TC-EQRH-API-003 → #anonymousRestoreCannotMutate:** PASS. Неавторизований PUT відхиляється; RETIRED та обидві історії незмінні.
- **AC-03 → TC-EQRH-API-004 → #restoreDoesNotLeakAcrossLocations:** PASS. Запис видно на source та її батьківській локації; target і сусідня одиниця незмінні.
- **AC-03 → TC-EQRH-API-005 → #concurrentRestoreHasOneTransition:** PASS. Два запити з одного RETIRED snapshot, barrier та підтверджене перекриття. HTTP **200 і 400**, рівно один новий запис у кожній історії; контроль незмінний. [Часові інтервали](equipment-restore-history-dev-20261029-01-evidence/69c73dfd-64a9-4d9b-940e-33afb7255791-attachment.txt). Клієнтське перекриття не доводить перекриття транзакцій БД.

Оновлення за пізнішим паралельним ретестом `equipment-restore-history-dev-20261029-1142`: **TC-EQRH-API-005 — FAIL**, решта шість TestNG-виконань — PASS. Його фактичний [TestNG summary](equipment-restore-history-dev-20261029-1142-summary.json), [TestNG XML](equipment-restore-history-dev-20261029-1142-evidence/testng-results.xml) і [Allure-докази](equipment-restore-history-dev-20261029-1142-evidence/attachments.json) прочитано й звірено з production TCM №295. Цей аудит не запускав той процес; висновок оновлено за доступними первинними доказами, історію запусків збережено.

## Дефект: дубль повернення при одночасному знятті зі списання

Пріоритет: P2. Кроки: створити обладнання → списати → зберегти RETIRED snapshot → одночасно відправити два PUT `equipment/{id}/status` з `{status: AVAILABLE, comment}` через barrier → прочитати історію одиниці й локації.

**Expected:** один перехід RETIRED → AVAILABLE, один новий запис повернення в кожній історії; другий запит відхиляється або є ідемпотентним без додаткового запису.

**Actual:** обладнання `2625`, локація `6505`, маркер `eqcomment-908285e6`; відповіді **200/200**, перекриття **387.655 мс**. Історія одиниці **2→4**, локації **3→5**. Два ADDED з повідомленням повернення о `2026-10-29T09:42:09.675Z` та `.685Z`. Статус AVAILABLE і контрольна одиниця незмінні. Вплив — дублювання журналу й викривлення кількості операцій. [Інтервали](equipment-restore-history-dev-20261029-1142-evidence/e6ac2074-23f2-4259-b066-1e3afaaed0ae-attachment.txt). Клієнтське перекриття не встановлює механізм гонки на рівні БД; дубль підтверджений повторними GET.

Первинні відповіді дефекту: [історія одиниці після повернення](equipment-restore-history-dev-20261029-1142-evidence/b7cfb256-7085-4dbd-b0d2-7cf49378aa60-attachment.json), [історія локації після повернення](equipment-restore-history-dev-20261029-1142-evidence/74193df5-2f50-4bd8-85f7-9313897552ee-attachment.json). [Повторно прочитаний local TCM №356](equipment-restore-history-tcm-local-later-retest-356.json).

Очікування й assert не послаблювали; відомий дефект зазначений у `@Description` тесту. SUT не виправляли, зовнішній issue не створювали. Після доказового FAIL незмінний конкурентний сценарій цим аудитом не повторювався.

Методи/параметри/тривалість: [фактичний TestNG summary](equipment-restore-history-dev-20261029-01-summary.json), [TestNG XML](equipment-restore-history-dev-20261029-01-evidence/testng-results.xml). [Індекс 86 Allure-доказів](equipment-restore-history-dev-20261029-01-evidence/attachments.json).

## Тестові активи та запуск

- [API-тести](../../../src/test/java/com/erp/tests/functional/equipment/EquipmentRestoreHistoryApiTest.java).
- [UI-тест](../../../src/test/java/com/erp/tests/ui/EquipmentRestoreHistoryUiTest.java).
- [Fixture](../../../src/main/java/com/erp/fixtures/EquipmentRestoreHistoryFixture.java), [assertions](../../../src/main/java/com/erp/utils/assertions/EquipmentRestoreHistoryAssertions.java), [Page Object](../../../src/main/java/com/erp/pages/EquipmentRestoreHistoryPage.java).
- Підтримуваний suite `equipment-restore-history`; класи також включені до `equipment-history`, `equipment`, `regression`, UI-клас — до `ui`.
- [Runner](../../../scripts/run_equipment_restore_history_dev.ps1): `powershell -File scripts/run_equipment_restore_history_dev.ps1`. Для локальних перевірок `-Suite framework`; для окремого UI-повтору `-UiOnly` (`-Dtest`, без suite listeners; TCM імпортується окремо).
- [Архівація результатів](../../../scripts/report_equipment_restore_history.py), [local TCM sync](../../../scripts/sync_tcm_equipment_restore_history.py).

Framework: **145 PASS**, включно з `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`, який підтвердив відсутність пропущених runnable-класів. [Фактичний TestNG XML](equipment-restore-history-framework-02-testng-results.xml). Перший sandbox-прогін зупинено після тривалого виконання в `CleanupIsolationTest`; його exit code не використовується як доказ PASS. [Діагностичний лог](equipment-restore-history-framework-sandbox-interrupted.log). Повторний прогін виконано поза sandbox та завершився успішно; окремий продуктовий дефект на підставі перерваного запуску не заявляється. Продуктовий код не змінювався.

UI-повтор `equipment-restore-history-ui-20261029-02`: **1 PASS**, [TestNG XML](equipment-restore-history-ui-20261029-02-evidence/testng-results.xml), [summary](equipment-restore-history-ui-20261029-02-summary.json). У скріншотах запис повернення прокручений у видиму область, обидва зображення перевірено візуально: [деталі після reload](equipment-restore-history-ui-20261029-02-evidence/150c8d85-792e-40d8-bb1e-c0927803fc56-attachment.png), [Історія операцій після reload](equipment-restore-history-ui-20261029-02-evidence/3fc713c0-a5c6-47a6-adb4-c212401990e1-attachment.png).

## Cleanup

Основний прогін: **7/7 cleanup hooks PASS**, 7 маркерів `eqcomment-*`, **12 одиниць обладнання**, **28 локацій**. Усі cleanup attachments мають `errors=0`. Обладнання переведене в RETIRED перед видаленням власних надходжень; порожні моделі архівовано, співробітників та категорії прибрано; кожна локація перевірена повторним GET (`active=false`). Історичних пересилань не створювали. Глобальний orphan sweep вимкнено; cleanup обмежений створеними ID.

Маркери: `eqcomment-a73b1736`, `eqcomment-053d6f79`, `eqcomment-581ac694`, `eqcomment-a3abd836`, `eqcomment-0b046974`, `eqcomment-42388460`, `eqcomment-8e0238f1`. ID та кожен результат — у cleanup attachments [індексу](equipment-restore-history-dev-20261029-01-evidence/attachments.json).

UI-повтор: cleanup PASS; `eqcomment-884be531`, локації `[6493,6494,6495,6496]`, обладнання `[2622,2623]`, `errors=0`. [Доказ](equipment-restore-history-ui-20261029-02-evidence/e393832f-58fe-4049-b4bb-9fcccf4341c1-attachment.txt). Разом для двох виконань: **8 успішних cleanup hooks, 14 одиниць обладнання, 32 локації**.

Пізніший ретест 1142: усі 7 cleanup attachments прочитано, `errors=0`; 12 одиниць та 28 локацій прибрано, зокрема дефектний сценарій `eqcomment-908285e6`. Окремий sandbox-запуск `dev-20261029-02` не створив ERP-даних (`locations=[]; items=[]`); його cleanup GET блокував DNS, тому його configuration failures не видаються за успішний cleanup.

## TCM

В обох TCM створено/повторно прочитано узгоджену вимогу, 3 AC та 6 ACTIVE кейсів з `automation=true`; кожен кейс має стабільний automation ID та посилання на клас/метод.

- Production: [вимога та AC](http://tcm.lab/projects/1?feature=191), [прогін №292](http://tcm.lab/test-runs/292) — 6 кейсів PASS (7 TestNG-виконань, TC-EQRH-API-001 має два параметри). [Readback](equipment-restore-history-tcm-prod-run-01.json).
- Local: [вимога та AC](http://localhost:18100/projects/1?feature=186), [прогін №353](http://localhost:18100/test-runs/353) — ті самі 6 кейсів PASS. [Readback](equipment-restore-history-tcm-local-run-01.json).
- Окремий UI-повтор: [production №293](http://tcm.lab/test-runs/293), [local №354](http://localhost:18100/test-runs/354) — TC-EQRH-UI-001 PASS в обох; [production readback](equipment-restore-history-tcm-prod-run-02.json), [local readback](equipment-restore-history-tcm-local-run-02.json). Основні прогони збережені.
- Кейси production: [API-001](http://tcm.lab/test-cases/by-test-id/TC-EQRH-API-001), [API-002](http://tcm.lab/test-cases/by-test-id/TC-EQRH-API-002), [API-003](http://tcm.lab/test-cases/by-test-id/TC-EQRH-API-003), [API-004](http://tcm.lab/test-cases/by-test-id/TC-EQRH-API-004), [API-005](http://tcm.lab/test-cases/by-test-id/TC-EQRH-API-005), [UI-001](http://tcm.lab/test-cases/by-test-id/TC-EQRH-UI-001).
- Кейси local: [API-001](http://localhost:18100/test-cases/by-test-id/TC-EQRH-API-001), [API-002](http://localhost:18100/test-cases/by-test-id/TC-EQRH-API-002), [API-003](http://localhost:18100/test-cases/by-test-id/TC-EQRH-API-003), [API-004](http://localhost:18100/test-cases/by-test-id/TC-EQRH-API-004), [API-005](http://localhost:18100/test-cases/by-test-id/TC-EQRH-API-005), [UI-001](http://localhost:18100/test-cases/by-test-id/TC-EQRH-UI-001).

Endpoint production MCP звірено з конфігурацією (`http://tcm.lab`). `tcm-ai` налаштований на `8100`, тому для local використано явний AI API `http://localhost:18100`. Історичні прогони збережені; remoteRunId відповідає конкретному виконанню.

Пізніший мережевий ретест: [production №295](http://tcm.lab/test-runs/295), [local №356](http://localhost:18100/test-runs/356) — **5 кейсів PASS / 1 FAIL**, тобто 6 PASS / 1 FAIL TestNG з урахуванням двох параметрів API-001. TC-EQRH-API-005 містить опис фактичного дефекту й докази; попередній PASS не перезаписано. [Production readback](equipment-restore-history-tcm-prod-later-retest-295.json). Окремий sandbox DNS-збій збережено як [production №294](http://tcm.lab/test-runs/294) / [local №355](http://localhost:18100/test-runs/355): 7 TestNG SKIP та 14 configuration failures; це не оцінка продукту.

## Свіжість SUT і межі висновку

`git fetch origin` виконано для обох SUT. Оновлення checkout до develop пропущено через локальні зміни. Обидва checkout на `codex/planerka`; локальні develop не мають власних комітів поза origin/develop. Контракт прочитано безпосередньо з fetched origin/develop через `git show`.

- `tk`: checkout HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; fetched/read origin/develop `bee70e71e208bc56bbed08dd77197574b05cf1a7`; local develop відстає на 15 комітів; 67 dirty entries.
- `tk-ui`: checkout HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; fetched/read origin/develop `89b17bb131ee24e541f16bdce28b14fba76e9e3c`; local develop відстає на 13 комітів; 51 dirty entry.

[Збережені метадані](equipment-restore-history-sut-revisions.json). SHA deployment не перевірено; функціональні висновки ґрунтуються на фактичних відповідях dev ERP та UI.

Усі релевантні AC покрито в заявленому scope. Не виконувалися: повна ERP-регресія, експорт і широка матриця бізнес-ролей. Перевірено ADMIN та неавторизований доступ; ізоляція локацій перевірена фільтрами історії, не заявляється як повна RBAC-матриця.
