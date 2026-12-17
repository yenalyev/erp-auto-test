# SUBTREE: історія обладнання та доступність Excel на dev

**Такий самий дефект повноти XLSX обладнання не підтверджено: у перевіреному SUBTREE-сценарії на табі «Обладнання» немає кнопки Excel. Вміст Excel обладнання не перевірений, оскільки файл цим UI-flow не генерується.**

Історія обладнання P коректно включає P, дітей A/B та онука D. JSON і видима таблиця містять рівно **4 операції ADDED / «Додано»**, без сторонньої C. Кнопка Excel доступна після явного переходу в «Ресурси»; її файл містить ресурси й не є експортом обладнання.

Початкова вимога явно зазначає: «новий Excel-експорт обладнання цією задачею не визначені й не перевіряються». Відсутність кнопки не класифіковано як дефект реалізації цієї вимоги. Оцінка повноти окремого XLSX обладнання потребує появи відповідної функціональності та її контракту.

## Регресія 023

Додано `TC-HIST-TABS-UI-023`, метод `OperationHistoryTabsAccessUiTest#parentSubtreeEquipmentScopeAndExportAvailability` — **PASS**.

1. Створено власні P, дітей A/B, онука D під A та сторонню C; окреме обладнання на кожній локації. Ресурс P=7 — позитивний контроль ресурсного експорту.
2. Ізольований користувач без ADMIN має SUBTREE на P для location.read, inventory.history.read, relocation.read, resource.read та equipment.read. Effective permissions підтверджені на P/A/B/D; equipment.read на C відсутнє.
3. На активному табі «Обладнання» запит має parentStorageId=P. Усі 4 JSON-записи звірені з UI за обладнанням, локацією, операцією, повідомленням та коментарем; дублікати та C відсутні.
4. Кнопки Excel на цьому табі немає; export-запитів — **0**. Збережено скріншот і JSON.
5. Після явного переходу в «Ресурси» натиснуто справжню кнопку Excel. Отримано один ресурсний файл із storage=P, start=2026-10-27, end=2026-10-28. Перевірено позитивний рядок P=7, відсутність обладнання та сторонньої C.
6. Після повернення до «Обладнання» всі 4 операції залишилися видимими, кнопки Excel немає, додаткових export-запитів немає.

Кейс включено в підтримуваний `operation-history-export`; клас зареєстрований також у `operation-history-tabs`, `ui` та `regression`. Вимогу доповнено AC-12. Запити та файли реальні, без mocks. SUT не змінювався.

## Результати виконання

ERP **dev**, https://dev.cukerochka.sbs, Chrome headless, **27.10.2026 14:29:04–14:31:15 Europe/Kyiv**.

- **021 PASS:** LOCATION Excel-ізоляція ресурсів.
- **022 FAIL:** відомий дефект ресурсного SUBTREE-експорту; JSON/таблиця 4 операції / 24, Excel батька лише 1 / 7.
- **023 PASS:** SUBTREE-історія обладнання й доступність експорту лише в ресурсному табі.
- Разом **2 PASS / 1 FAIL / 0 SKIP**. Maven exit 1 через продуктовий FAIL 022. Framework — **112 PASS / 0 FAIL / 0 SKIP**, включно з RegressionSuiteCompletenessTest.
- Усі конфігураційні методи та cleanup — PASS: користувачі деактивовані, активні гранти відсутні, створені отримання прибрані, ресурси й п’ять локацій деактивовані з readback. Тестові IDs після прогону очищені.

Фінальний запуск — `history-equipment-export-dev-20261027-r4`. Для повтору використано вже скомпільовані main-класи r3; виконано `resources:testResources compiler:testCompile surefire:test` з `suite=operation-history-export`, `env=dev`, вимкненими JDBC/SSH, sweep та автоматичними TCM/Sheets listeners. Нові test-класи скомпільовано; Allure та докази r4 збережено окремо, фактичний TestNG XML скопійовано після завершення процесу. Стандартне повторення:

```powershell
./scripts/run_operation_history_tabs_dev.ps1 -Suite operation-history-export
```

Проміжні спроби не публікувалися як продуктові результати: перша зупинилася через сторонню зміну fixture під час компіляції; наступна виявила помилкове очікування RECEIVED замість ADDED; перевірка наявності кнопки уточнена за початковою вимогою й фактичним UI. [Проміжний XML з недоступною кнопкою](history-equipment-export-unavailable-attempt-testng.xml) збережений для трасування. Фінальний PASS не означає перевірку неіснуючого в цьому flow XLSX обладнання.

## Докази

![Обладнання P: чотири операції на всіх рівнях і відсутня кнопка Excel](history-equipment-export-evidence/equipment-table-no-export.png)

- [JSON чотирьох операцій обладнання](history-equipment-export-evidence/equipment-history.json), [очікувані обладнання та локації](history-equipment-export-evidence/equipment-expected-locations.json).
- [Повернення до обладнання без кнопки Excel](history-equipment-export-evidence/equipment-return-no-export.png).
- [Ресурси: кнопка Excel та контрольне завантаження](history-equipment-export-evidence/resources-export-control.png).
- [Ресурсний контрольний XLSX — не файл обладнання](history-equipment-export-evidence/equipment-tab-resource-export-control.xlsx), [розібрані рядки](history-equipment-export-evidence/equipment-tab-resource-export-control.xlsx.rows.json).
- [Фактичний export URL](history-equipment-export-evidence/resource-control-export-url.txt), [журнал export-запитів](history-equipment-export-evidence/export-requests.txt), [зведення й SHA-256](history-equipment-export-evidence.json).
- [Фактичні результати та скріншоти](history-equipment-export-dev-results.json), [фінальний TestNG XML](history-equipment-export-dev-20261027-r4-testng.xml), [framework XML](history-equipment-export-framework-testng.xml).

## TCM

[Документація вимоги](../../REQ-OPER-HIST-TABS.md) містить 12 AC та 23 автоматизовані кейси. У цьому запуску виконано лише 021/022/023.

- [Prod feature 183](http://tcm.lab/projects/1?feature=183), [run 199](http://tcm.lab/test-runs/199): COMPLETED, environment=dev, 021 PASS / 022 FAIL / 023 PASS. [Metadata readback](history-equipment-export-tcm-prod-sync.json), [run readback](history-equipment-export-tcm-prod-run.json).
- [Stage feature 178](http://localhost:18100/projects/1?feature=178), [run 260](http://localhost:18100/test-runs/260): ті самі фактичні статуси та environment=dev. [Metadata readback](history-equipment-export-tcm-stage-sync.json), [run readback](history-equipment-export-tcm-stage-run.json).

Обидва імпорти: matched=3, unmatched=0, outOfScope=0. Документація, AC-12, кейс 023 та UI automation ID перевірені повторним читанням; історичні прогони збережені.
