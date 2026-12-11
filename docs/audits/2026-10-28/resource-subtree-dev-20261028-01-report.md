# Ресурсна історія: SUBTREE Excel — dev — 28.10.2026

Run ID: `resource-subtree-dev-20261028-01`, 13:13–13:15 Europe/Kyiv. Dev: **3 PASS / 0 FAIL / 0 SKIP**, configuration failures: 0. Початковий дефект у цьому прогоні **не відтворено**: JSON, таблиця та обидва Excel батька містять 4 операції / 24 одиниці. Cleanup і TCM підтверджено. Framework: **142 PASS / 0 FAIL / 0 SKIP**, зокрема RegressionSuiteCompletenessTest. Статус роботи агента: **виконано**; стан продукту: AC-11 PASS у перевіреному scope dev.

## Контракт і scope

Джерело очікувань — опис користувача, REQ-OPER-HIST-TABS AC-11 та активний TC-HIST-TABS-UI-022. Один `storage=P` має експортувати P=7, A=3, B=3, D=11: рівно 4 операції / 24 одиниці, без сторонньої C. Явні P+A+B+D — позитивний контроль, не основний запит. Права location.read, inventory.history.read, relocation.read, resource.read надані як SUBTREE P користувачу без ADMIN; кожне право перевіряється на всіх дозволених локаціях і на C.

ERP endpoint перевірено в конфігурації: `https://dev.cukerochka.sbs/server`. Тестові дані створює ADMIN; локації, ресурси та користувачі динамічні. Набір запускається без JDBC/SSH і без глобального orphan sweep. Продуктовий код не змінюється.

Race condition не є ризиком цього контракту: порівнюється читання незмінного ізольованого набору; експорт не змінює залишки, нумерацію, резервування чи спільний стан. Конкурентна підготовка отримань не є предметом дефекту.

## Простежуваність (план → фактичний результат)

- AC-11 → TC-HIST-TABS-UI-022 → `OperationHistoryTabsAccessUiTest#parentSubtreeExcelExportMatchesHistoryIncludingDescendants` → **PASS**, 30 735 ms: JSON, видимі рядки, явний API XLSX, API storage=P, реальний UI Download storage=P; кожен містить точні P=7/A=3/B=3/D=11, без пропусків, дублів та C. Усі чотири effective permissions на P/A/B/D=true, C=false; isAdmin=false. Докази: [спільне порівняння JSON](resource-subtree-dev-20261028-01-evidence/fc79a88d-a2fe-4302-8208-efc65cd10099-attachment.json), [таблиця](resource-subtree-dev-20261028-01-evidence/a0d07d94-fe89-4fb8-95dc-47336d2b5ffc-attachment.png), XLSX нижче.
- Суміжний AC-10 → TC-HIST-TABS-UI-021 → `parentLocationExcelExportDoesNotLeakUngrantedChildren` → **PASS**, 32 967 ms: LOCATION P, API/UI XLSX P=7; сторонніх A/B/C немає в листах і XML XLSX; прямі A та P+A дають 403; SUBTREE explicit A+B дає рівно 2 рядки / 6 одиниць.
- Суміжний AC-09 → TC-HIST-TABS-UI-019 → `subtreeGrantsIncludeChildrenButExcludeForeignLocation` → **PASS**, 23 025 ms: дозволені A/B, заборонена C, API/UI ресурсів та обладнання. AC-09 покрито цим сценарієм частково; ALL і LOCATION JSON не входять у цей прогін.
- Framework suite → **142 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest`. Клас уже зареєстровано в ui.xml та regression.xml. Перший framework-прогін: 141 PASS / 1 FAIL через TechMapGraphApiTest без реєстрації на момент сканування. Паралельна зміна workspace додала реєстрацію; агент не редагував сторонній клас чи regression.xml. Після фактичної зміни повторено повний framework: [первинний результат](resource-subtree-framework-20261028-01-initial-testng.xml), [остаточний результат](resource-subtree-framework-20261028-01-final-testng.xml). Configuration failures відсутні.

Повна ERP-регресія та інші AC табів/обладнання поза scope ресурсного дефекту; цей прогін не підтверджує їхній стан.

## Прочитаний SUT

Для обох репозиторіїв `git fetch origin` завершився успішно. Обидва мають незбережені сторонні зміни на `codex/planerka`; checkout/merge не виконувались. Локальна develop відстає від origin/develop на 4 коміти, без власних комітів develop поза remote (0/4). Свіжість робочого коду не підтверджена; локальна ревізія не доводить стан розгорнутого dev.

- tk: HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, origin/develop `f3373f71b0e795650452a341cc601c98ff33bb7b`.
- tk-ui: HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, origin/develop `787b0a24a264a344173f922b2cdd8515a0bc6dd0`.

Клієнт `operationHistoryApi.exportData` передає storage/start/end у GET `/export-analytics/export-operation-history`; JSON використовує storageIds/from/to. `ResourceOperationHistoryFacade.search` розкриває нащадків через getAllChildren. У прочитаному `ExportDbFacade.createSheetOperationHistory` список storages передається в пошук без розкриття нащадків. Ця локальна реалізація пояснює історичний дефект, але не відображає фактичну поведінку dev на час ретесту: нові файли повні. SHA розгорнутого dev не встановлено; не стверджуємо конкретний коміт виправлення.

## Файли й результат ретесту

- [API XLSX storage=P](resource-subtree-dev-20261028-01-evidence/subtree-parent-api.xlsx): 4 записи / 24 одиниці.
- [UI XLSX storage=P](resource-subtree-dev-20261028-01-evidence/subtree-parent-ui.xlsx): 4 записи / 24 одиниці. Реальна кнопка, HTTP 200, storage=P, start=2026-10-28, end=2026-10-29; файл непорожній та валідний.
- [Явний P+A+B+D контроль](resource-subtree-dev-20261028-01-evidence/subtree-explicit-descendants-control.xlsx): 4 записи / 24 одиниці.
- [LOCATION API](resource-subtree-dev-20261028-01-evidence/location-parent-api.xlsx), [LOCATION UI](resource-subtree-dev-20261028-01-evidence/location-parent-ui.xlsx): по 1 запису / 7 одиниць.
- [TestNG](resource-subtree-dev-20261028-01-testng.xml), [фактичні результати](resource-subtree-dev-20261028-01-results.json), [підсумок рядків та cleanup](resource-subtree-dev-20261028-01-evidence/verification.json).

Баг зі звернення: «Excel батька пропускає A/B/D при SUBTREE». Відтворення: створити P/A/B/D, надати SUBTREE P, відкрити історію P за 28–29.10.2026, звірити чотири рядки та завантажити XLSX кнопкою й API з одним storage=P. Expected: 4/24. Actual ретесту: **4/24**, без C. Раніше наведені 1/7 та пропуск 3/17 у новому прогоні не спостерігаються. Нових продуктових дефектів у перевіреному scope не виявлено. Історичні FAIL/прогони TCM не змінювалися.

## Cleanup

`restoreActorSlot` — PASS після кожного методу, `cleanupAccessData` — PASS, `globalTeardown` — PASS. Власні користувачі деактивовані, повторний GET підтвердив enabled=false та відсутність активних грантів. Отримання ресурсів/обладнання видалені; ресурсні складські рядки прибрані; ресурси та всі 5 локацій архівовані з GET active=false. Обладнання не переміщувалося: historicalEquipment порожній, незмінні anchors не залишалися. [Підтвердження fixture](resource-subtree-dev-20261028-01-evidence/cleanup.txt). Невідомі/сторонні дані не очищувалися.

## TCM

MCP tcm-ai налаштований на localhost:8100, тому для local використано прямий AI API 18100. Вимогу AC-11 уточнено за погодженим контрактом, дублікати REQ/TC не створювались. Local sync перевірив 16 AC, 28 кейсів та automation links; TC-022 доповнено перевіркою всіх прав і посиланням на ресурсний набір. До документації додано новий ретест, історію збережено.

- Production: [REQ/AC](http://tcm.lab/projects/1?feature=183), кейси [019](http://tcm.lab/test-cases/2186), [021](http://tcm.lab/test-cases/2188), [022](http://tcm.lab/test-cases/2194), [новий прогін 244](http://tcm.lab/test-runs/244) — 3 PASS. [Readback](resource-subtree-dev-20261028-01-production-final.json).
- Local: [REQ/AC](http://localhost:18100/projects/1?feature=178), кейси [019](http://localhost:18100/test-cases/2095), [021](http://localhost:18100/test-cases/2097), [022](http://localhost:18100/test-cases/2103), [новий прогін 305](http://localhost:18100/test-runs/305) — 3 PASS. [Readback](resource-subtree-dev-20261028-01-local-final.json).

В обох TCM повторно перевірено документацію, AC-11, automation=true, зв'язки кейсів, environment=dev, COMPLETED та фактичні статуси/час виконання. Несинхронізованих результатів цього dev-прогону немає.

## Зміни тестових активів і перевірки

Розширено існуючий [OperationHistoryTabsAccessUiTest](../../../src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java), без дублювання сценарію: для 022 перевіряються всі чотири права на P/A/B/D/C та додається спільний JSON snapshot перед assert. Додано підтримуваний [ресурсний suite](../../../src/test/resources/suites/operation-history-resource-export.xml) з 019/021/022, вибір у runner і точний suite у скрипті публікації результатів. Для зміненого Python-скрипта py_compile PASS; git diff --check PASS для зміненого тесту/runner/скрипта. Немає вимкнених assert, mocks основного flow або змін SUT.

Запуск dev: `./scripts/run_operation_history_tabs_dev.ps1 -Suite operation-history-resource-export -RunId resource-subtree-dev-20261028-01`. Перевірку framework виконано через той самий підтримуваний runner з `-Suite framework`. Повна ERP-регресія не запускалась: зміни стосуються одного експортного сценарію й підтримуваного ресурсного набору, суміжні SUBTREE/LOCATION перевірено. Невиконаних перевірок у погодженому scope дефекту немає.
