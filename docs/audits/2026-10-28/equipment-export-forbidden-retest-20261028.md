# Ретест 403 для Excel історії обладнання — 28.10.2026

Статус роботи агента: **завершено**. Стан продукту: **початковий дефект на dev не відтворюється**. Фінальний цільовий прогін: **9 PASS, 0 FAIL, 0 SKIP**; framework: **142 PASS, 0 FAIL, 0 SKIP**. Configuration failures відсутні; cleanup та синхронізацію обох TCM підтверджено. ERP: dev, `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`. Production ERP не тестувалася. Джерело очікувань — запит користувача: LOCATION equipment.read лише на P не дозволяє прямі експорти A/D/C; обов’язковий HTTP 403 навіть за відсутності витоку рядків.

## Контракт, код і зміни тестів

- Ієрархія створюється ADMIN динамічно: P → A/B, A → D; C незалежна. По операції обладнання на кожній. Рольовий actor без ADMIN має LOCATION на P; effective equipment.read на A/B/D/C відсутні.
- Позитивний GET P: 200, JSON має рівно одну операцію P; усі сім полів XLSX збігаються з JSON. Негативні GET A/D/C: кожен 403. Resource-only actor: 403 для експорту; UI приховує equipment tab. Без inventory.history.read маршрут history закритий.
- Реальний клієнт надсилає один parentStorageId, fromDate, toDate: `src/api/equipmentHistory.ts`, `OperationHistoryPage.tsx#exportEquipmentHistory` у frontend origin/develop. Варіанти повторених scalar параметрів — лише діагностика попереднього контракту, поза оцінкою цього дефекту.
- Розширено наявний `OperationHistoryTabsAccessUiTest#equipmentExportEnforcesPermissionsAndRequestedLocations`, TC-HIST-TABS-UI-027; дубль кейсу не створюється. Додано явні precondition asserts прав A/B/D/C та однієї операції P, структуровані статуси/content type/розібрані рядки помилкових XLSX. Assert 403 не послаблено.
- Клас зареєстрований у regression, ui та operation-history-equipment-export. Продуктовий код не змінюється.
- Race condition не є релевантним ризиком: GET експорту читає історію, не генерує спільні бізнес-номери й не змінює залишків або резервів. Підготовка переміщень у суміжному TC-028 послідовна.

## Ревізії SUT

- Backend: поточна гілка `codex/planerka`, checkout HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Є сторонні незбережені зміни; checkout/merge не виконано. Fetch успішний. Прочитаний origin/develop `914e2653ed026e9c3df76b76a6435b14d7c7ab27`; develop має 0 власних комітів, відстає на 5.
- Frontend: поточна гілка `codex/planerka`, checkout HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Є сторонні незбережені зміни; checkout/merge не виконано. Fetch успішний. Прочитаний origin/develop `53642b685a849816b00c1b8539847cea1fc3da09`; develop має 0 власних комітів, відстає на 5.
- Backend origin/develop вже містить зміну `EquipmentController.export`: `@PreAuthorize("hasPermission(#parentStorageId, 'equipment', 'read')")`. Це свідчить про зміну джерельного коду, а не доводить розгортання на dev. Фактичний результат встановлюється новим прогоном.

## Фактичне покриття AC → TC → метод → доказ

- AC-16 → TC-HIST-TABS-UI-027 → equipmentExportEnforcesPermissionsAndRequestedLocations → **PASS перевіреної частини**: P=5679 дає 200 та одну власну операцію, відсутність прав A/B/D/C підтверджена, A=5680 / D=5686 / C=5682 дають 403 application/json, resource-only 403 та UI route/tab checks PASS. Доказ: `equipment-export-forbidden-statuses-20261028.json`, новий TestNG і Allure structured observations. Неформалізований змішаний payload не оцінюється.
- AC-06 → TC-009/011 → resourceReaderCannotAccessEquipmentOrForeignResources / directHistoryLinkDoesNotBypassMissingPermissions → **PASS**: суміжна регресія прав. Докази: TestNG dev-03, скріншоти TC-009/011 в safe-attachment-index.
- AC-10 → TC-021 → parentLocationExcelExportDoesNotLeakUngrantedChildren → **PASS**: ресурсний експорт та ізоляція. Докази: location-parent-api/ui.xlsx, TestNG dev-03.
- AC-12 → TC-023 → parentSubtreeEquipmentScopeAndExportAvailability → **PASS у межах сценарію**: позитивний SUBTREE P/A/B/D, виключення C, окремий ресурсний експорт. Докази: subtree-equipment-api/ui.xlsx, TestNG dev-03. Повторна перевірка всіх решти варіантів AC-12 не є предметом цього ретесту.
- AC-13 → TC-024/028 → parentLocationEquipmentExcelContainsOnlyParent / equipmentExportUsesHistoricalOperationLocation → **PASS**: LOCATION P, історична локація події, JSON/UI/API XLSX/UI Download. Докази: location-equipment-api/ui.xlsx та historical-location-equipment-api/ui.xlsx, їхні rows.json і TestNG dev-03.
- AC-14/15 → TC-025/026 → emptyEquipmentPeriodDownloadsHeadersOnly / equipmentExcelShowsLoadingAndGenerationError → **PASS**: дозволена порожня вибірка та UI generation/error. Докази: empty-equipment-api/ui.xlsx та скріншоти TC-026; HTTP503 у цьому тесті — контрольована UI-ін’єкція.
- Framework → framework suite, включно з RegressionSuiteCompletenessTest → **PASS**, TestNG framework-03.

Усі зазначені файли XLSX/rows.json та 74 безпечних вкладення доступні в `equipment-export-forbidden-dev-20261028-03-evidence/`; індекс `safe-attachment-index.json` зв’язує назву вкладення з TC. Остаточний TestNG: `equipment-export-forbidden-dev-20261028-03-testng.xml`; lifecycle: `equipment-export-forbidden-dev-20261028-03-execution-summary.json`. HTTP-вкладення з авторизацією або створенням користувачів до цього safe-каталогу не копіювалися.

Framework-03 завершено: **142 PASS, 0 FAIL, 0 SKIP**, configuration failures відсутні; RegressionSuiteCompletenessTest PASS. TestNG збережено в `equipment-export-forbidden-framework-20261028-03-testng.xml`. Попередній framework-01 також збережений окремо; framework-02 — compilation-only failure стороннього тесту.

Повна ERP-регресія та інші AC фічі не входять до ретесту вузького дефекту. Попередні результати зберігаються в `equipment-history-excel-dev-20261028.md` та попередніх TCM-прогонах.

## Виконання, cleanup і TCM

Остаточні виконання: `equipment-export-forbidden-dev-20261028-03` (suite operation-history-equipment-export, 14:31–14:39 Europe/Kyiv) та `equipment-export-forbidden-framework-20261028-03` (suite framework). Runner вимикає JDBC/SSH, масовий artifact sweep та автоматичну публікацію TCM/Sheets. Фактичні результати опубліковано окремо після перевірки TestNG/Allure і cleanup.

Перші спроби збережено без зміни історії: dev-01 не дійшов до TestNG через відсутні під час компіляції залежності стороннього ProductionLocationColumnUiTest; ERP-дані цим запуском не створені. Framework-01: 141 PASS, 1 FAIL, 0 SKIP; RegressionSuiteCompletenessTest виявив той самий паралельно доданий клас поза regression.xml. На момент повторної перевірки page/fixture та suite registration вже були присутні, тому запущено окремі dev-02 і framework-02 без редагування сторонніх активів.

Framework-02 не дійшов до TestNG через сторонній AriaRole.MENUCHECKBOXITEM; dev-02 — через сторонній GetByRoleOptions.getExact(). Обидві помилки виправлено паралельним процесом; ці джерельні файли агент не редагував. Framework-03 виконав повну нову збірку. Для dev-03 використано `mvn surefire:test` з підтримуваним suite та копією classes/test-classes з framework-01. Перед запуском javap підтвердив, що цей snapshot містить саме посилені asserts однієї операції P, відсутності effective permissions і structured observations. Це ізолює ретест від сторонніх незавершених редагувань; звичайний testCompile цього snapshot вже успішний у framework-01, фінальний актуальний testCompile також успішний у framework-03. Окремі каталоги результатів не перезаписані. Compilation-only спроби не публікувалися як вигадані ERP-прогони.

Вимоги: [production REQ/AC](http://tcm.lab/projects/1?feature=183), [local REQ/AC](http://localhost:18100/projects/1?feature=178). Кейс: [production TC-027](http://tcm.lab/test-cases/2257), [local TC-027](http://localhost:18100/test-cases/2166). Production AC-16, документацію та кроки TC-027 оновлено й повторно прочитано. Local sync виконано через AI API localhost:18100; MCP tcm-ai має TCM_BASE_URL localhost:8100 і для local не використовувався.

Local sync підтверджено: 16 AC, 28 кейсів, 28 automation links; документація SHA256 `e43a3e742e25b1775121d97cf2ae14d186e5bed8c0ebfbc0637d03f746cbb12b`. Доказ: `equipment-export-forbidden-local-sync-20261028.json`.

**Cleanup PASS:** усі lifecycle hooks PASS, configuration failures/skips відсутні. Відстежено 9 локацій, 7 ресурсів, 8 одиниць обладнання, 11 користувачів та 7 ресурсних отримань: `equipment-export-forbidden-dev-20261028-03-ownership.json`. Fixtures деактивували власних users/grants, видалили незалежні отримання, архівували ресурси й локації з GET readback. Для суміжного TC-028 чинна процедура зберегла незмінну історію двох FINISHED-переміщень та їхні receipt anchors, дві власні переміщені одиниці переведено в RETIRED із повторним GET. Інші 6 отримань обладнання видалено успішними API-відповідями. Окреме повторне GET підтвердження видалення всіх 6 одиниць не додавалося; GET архівації локацій та ресурсів і видалення grants підтверджені fixtures. Cleanup recovery не знадобився.

Нові прогони: [production №250](http://tcm.lab/test-runs/250), [local №310](http://localhost:18100/test-runs/310). Обидва повторно прочитані: COMPLETED, environment=dev, рівно 9 PASS; unmatched/outOfScope відсутні. TC-027 має фінальний PASS та automation=true в обох TCM. RemoteRunId однаковий: equipment-export-forbidden-dev-20261028-03. Історичні FAIL не змінювалися. Докази readback: `equipment-export-forbidden-dev-20261028-03-tcm-prod-run.json`, `equipment-export-forbidden-dev-20261028-03-tcm-local-run.json`, `equipment-export-forbidden-prod-final-case-20261028.json`, `equipment-export-forbidden-local-final-readback-20261028.json`.

Висновок щодо дефекту: запити з початкового відтворення тепер відхиляються 403; позитивний експорт P збережено. Нових продуктових дефектів у погодженому scope не виявлено. Ревізію розгорнутого dev не встановлено; висновок стосується фактичної поведінки середовища під час цього прогону. Усі перевірки поточного запиту виконано; повну відповідність усієї фічі всім AC поза scope не заявлено.
