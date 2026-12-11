# Автономер партії: результати dev

Дата: 16.10.2026, Europe/Kyiv. [Вимога й повний план у TCM](http://tcm.lab/projects/1?feature=158). [Локальний тест-план](../../PRODUCTION_DISASSEMBLE_AUTO_BATCH_TEST_PLAN.md).


## Підсумок
Перевірено 28 унікальних кейсів: **27 PASS, 1 FAIL**, без пропусків у підсумковій вибірці. API-регресія 10/10 PASS, виготовлення UI 12/12 PASS, розбір UI 5/6 PASS.

Основні сценарії двох техкарт за день підтверджено для виготовлення (TC-UI-PROD-BATCH-011) і розбору (TC-UI-DIS-BATCH-003): реальні UI POST, окремі партії та точні залишки; інша локація й сторонні ресурси без змін.

**TC-UI-DIS-BATCH-005 — FAIL:** після перемикання локації 3662→3663 автономер лишився `Р-16.10.2026-3662` замість `Р-16.10.2026-3663`. Відтворено двічі. Очікування збережено; пояснення записано в кейсі та actualResult прогону. Через цю відмову наступний крок ручного номера саме цього кейсу не виконувався.

Результати опубліковано й перевірено повторним читанням:
- [Прогін 113 — розбір, початковий номер](http://tcm.lab/test-runs/113): 1 PASS.
- [Прогін 114 — рецепт партії, API та UI](http://tcm.lab/test-runs/114): 15 PASS.
- [Прогін 115 — нові сценарії автономера](http://tcm.lab/test-runs/115): 7 PASS, 1 FAIL; автоматичний test plan ID 25.
- [Прогін 116 — наявні сценарії номера виготовлення](http://tcm.lab/test-runs/116): 4 PASS.
Імпорт зіставив усі 28 automation IDs; unmatched/outOfScope — порожні.

Початковий sandbox-запуск був заблокований мережею. У наступних спробах виправлено тільки тестові передумови: унікальність назв карт, наявність виробничої зміни та явне введення фактичного виходу розбору. Підсумок використовує останній виконаний результат кожного ID. Backend tk і frontend tk-ui не змінювалися.


## Зміни тестів і TCM
- Переглянуто 20 наявних кейсів: 9 UI виготовлення, 1 UI розбору та 10 API рецепта партії.
- Оновлено 4 TCM-кейси під їхніми попередніми ID: TC-UI-PROD-BATCH-006/007/008 і TC-DIS-008.
- Додано 8 нових автоматизованих кейсів: TC-UI-PROD-BATCH-010–012, TC-UI-DIS-BATCH-001–005.
- Збережено 6 AC в REQ-MFG-AUTO-BATCH. Документацію й правила номера синхронізовано в REQ-MFG-002, REQ-MFG-002-01, REQ-MFG-DIS.
- DisassembleBatchNumberUiTest додано до ui.xml; обидва UI-класи вже є у production.xml і regression.xml.

## Докази й межі перевірки
- [Результати кожного кейсу](auto-batch-dev-results.json).
- [TCM sync](auto-batch-tcm-prod-sync.json), [прочитані назад прогони](auto-batch-tcm-runs.json).
- [Скриншот дефекту локації](auto-batch-evidence/disassemble-location-stale-number.png).
- Allure: target/batch-autonumber-ui-retry/allure-results, target/batch-autonumber-dis-final/allure-results, target/batch-autonumber-dis-e2e/allure-results. API-докази початкового мережевого прогону: target/allure-results.
- Surefire: target/batch-autonumber-dev-network, target/batch-autonumber-ui-retry, target/batch-autonumber-dis-final, target/batch-autonumber-dis-e2e.
- Нові UI fixtures виконали видалення записів, очищення залишків і деактивацію допоміжних ресурсів, карт, локацій та користувачів. Наявна API-регресія використовувала унікальні ресурси на налаштованій Owner1 dev-локації.
- Повторне збереження виробництва за А підтверджує сумування лише його партії; ручні номери перевірено окремими кейсами. Паралельні перші записи не запускалися.

## Повторення перевірки
`mvn -o test -Denv=dev -Duse.database=false -Dtest=ProductionBatchRecipeConsistencyUiTest,DisassembleBatchNumberUiTest,ProductionBatchRecipeConsistencyTest -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsuite.artifact.sweep=false`

Для оновлення підсумку використано scripts/report_auto_batch.py з чотирма фактичними testng-results.xml у порядку виконання; останній результат кожного ID замінює попередній. Компіляція успішна; git diff --check без помилок.

