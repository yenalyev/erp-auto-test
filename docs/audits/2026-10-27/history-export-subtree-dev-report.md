# SUBTREE: Excel батька та таблиця історії

**На dev підтверджено дефект: Excel батьківської локації пропускає дозволені операції нащадків і не відповідає таблиці.**

Новий `TC-HIST-TABS-UI-022` — **FAIL**. Суміжний LOCATION-кейс `021` — **PASS**. Framework — **112 PASS**. Прогін має 1 PASS / 1 FAIL / 0 SKIP; помилок конфігурації та cleanup немає.

## Очікування та фактичні дані

Ізольований користувач без ADMIN отримав SUBTREE-гранти читання на P. Права на P, дітей A/B та онука D підтверджено через effective permissions; на сторонню C права відсутні.

- P=`5282`: власне отримання **7**.
- A=`5283`, дитина P: отримання **3**.
- B=`5284`, дитина P: отримання **3**.
- D=`5286`, дитина A: отримання **11**.
- C=`5285`: стороння локація, негативний контроль.

JSON історії з одним storageIds=P і видимі рядки таблиці містять **4 операції, разом 24**. Для кожного рядка перевірені ресурс, локація, вид операції, кількість і коментар. C не показується.

Очікується, що експорт при виборі P містить той самий набір дозволених операцій, включно з усіма рівнями нащадків.

Фактично:

- API Excel, **storage=P** — HTTP 200, **1 операція / 7**, тільки P.
- Реальна кнопка UI «Експорт в Excel», **storage=P** — HTTP 200, **1 операція / 7**, тільки P.
- Контрольний API Excel, явно задані **P+A+B+D** — HTTP 200, **4 операції / 24**, повністю збігається зі snapshot історії.

Отже, у двох файлах батьківського експорту відсутні **3 дозволені операції на 17 одиниць**: A=3, B=3, D=11. Права, наявність даних, діапазон дат і читання XLSX підтверджені незалежними позитивними контролями.

## Відтворення

1. Створити P з дітьми A/B, онуком D під A та операціями на кожній локації.
2. Надати ізольованому користувачу права `location.read`, `inventory.history.read`, `relocation.read`, `resource.read` зі scope SUBTREE на P.
3. Вибрати P у workspace, відкрити «Історія операцій» → «Ресурси» та період операцій. Переконатися, що таблиця показує P/A/B/D.
4. Натиснути «Експорт в Excel». Фактичний клієнтський запит має storage=P, start=2026-10-27, end=2026-10-28.
5. Порівняти XLSX із таблицею: операції нащадків відсутні. Запит із явно переліченими P/A/B/D повертає всі записи.

Ймовірна причина в локальному коді: JSON-історія розширює батьківські storageIds через getAllChildren, тоді як `ExportDbFacade.createSheetOperationHistory` вибирає лише передані storages. Поведінку розгорнутого dev доводять фактичні файли нижче. Код продукту не змінювався.

## Докази

- [Зведені параметри, permissions, кількості, суми та SHA-256 файлів](history-export-subtree-evidence.json).
- [JSON історії P з чотирма операціями](history-export-subtree-evidence/subtree-parent-history.json).
- [Snapshot, перевірений за видимою таблицею](history-export-subtree-evidence/subtree-expected-snapshot.json).
- [API XLSX батька: 1 рядок](history-export-subtree-evidence/subtree-parent-api.xlsx), [розібрані рядки](history-export-subtree-evidence/subtree-parent-api.xlsx.rows.json).
- [UI XLSX батька: 1 рядок](history-export-subtree-evidence/subtree-parent-ui.xlsx), [розібрані рядки](history-export-subtree-evidence/subtree-parent-ui.xlsx.rows.json).
- [Контрольний XLSX явного P+A+B+D: 4 рядки](history-export-subtree-evidence/subtree-explicit-descendants-control.xlsx), [розібрані рядки](history-export-subtree-evidence/subtree-explicit-descendants-control.xlsx.rows.json).
- [Результати та скріншоти](history-export-subtree-dev-results.json), [TestNG XML](history-export-subtree-dev-20261027-testng.xml), [framework XML](history-export-subtree-framework-testng.xml).

![SUBTREE P: таблиця показує власну операцію, двох дітей та онука](history-export-subtree-dev-20261027-evidence/7ee2f1fd-d711-49f5-88ea-2fa4beaa0453-attachment.png)

## Регресійний тест і запуск

Метод `OperationHistoryTabsAccessUiTest#parentSubtreeExcelExportMatchesHistoryIncludingDescendants`, ID `TC-HIST-TABS-UI-022`. Використано справжні UI, завантаження XLSX, API, гранти й ієрархію; підміни відповідей немає. Порівнюються повні набори записів незалежно від порядку, пропуски й дублікати заборонені.

Кейс включено в підтримуваний `operation-history-export` разом із 021; клас уже зареєстрований у `operation-history-tabs`, `ui` та `regression`. Спільну логіку Download повторно використано; LOCATION-регресія після цього пройшла.

```powershell
./scripts/run_operation_history_tabs_dev.ps1 -Suite operation-history-export -RunId history-export-subtree-dev-20261027
```

27.10.2026, **13:23:42–13:25:49, Europe/Kyiv**, ERP dev, Chrome headless. Усі два сценарії виконано; Maven повернув код 1 через продуктовий FAIL 022. Тест активний, очікування не послаблено, відомий дефект зазначено в Description та вимозі.

Cleanup — PASS: створені користувачі деактивовані, активні гранти відкликані; власні отримання та складські рядки прибрані, ресурси й усі п’ять локацій деактивовані з повторним читанням станів. Runtime IDs після прогону очищені.

## TCM

[Вимога](../../REQ-OPER-HIST-TABS.md) містить 11 AC та 22 автоматизовані кейси; новий AC-11 і кейс 022 задокументовані й перевірені повторним читанням.

- [Prod, feature 183](http://tcm.lab/projects/1?feature=183): прогін **180**, environment=dev, COMPLETED, **021 PASS / 022 FAIL**. [Синхронізація](history-export-subtree-tcm-prod-sync.json), [readback прогону](history-export-subtree-tcm-prod-run.json).
- [Stage, feature 178](http://localhost:18100/projects/1?feature=178): прогін **241**, environment=dev, COMPLETED, **021 PASS / 022 FAIL**. [Синхронізація](history-export-subtree-tcm-stage-sync.json), [readback прогону](history-export-subtree-tcm-stage-run.json).

В обох імпортах matched=2, unmatched=0, outOfScope=0. Цей запуск охоплює два Excel-кейси.
