# Аналітика для плану — розподіл використання

27.10.2026, Europe/Kyiv. ERP **dev**: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`, роль ADMIN. Production ERP не тестувався. SUT не змінювався.

## Оновлення після ретесту Excel

Три описані нижче суміжні Excel FAIL згодом перевірено на стабільних вибірках: усі три кейси зараз PASS в обох TCM. Підтверджено 11 різних сценаріїв; старі прогони збережено. Див. [окремий звіт ретесту](plan-analytics-excel-stable-dev-20261027-report.md). Наведені далі підсумки описують початкове виконання та UI-ретест.

Окремо завершено [незалежну первинну звірку FAITA](plan-analytics-faita-source-dev-report.md): 6 PASS за raw-подіями місяця й кварталу, без розбіжностей мапінгу, PM/SBS/OTHER або API/Totals. Зазначене нижче обмеження первинної перевірки стосується лише початкового прогону та згодом закрите для імпортованих даних dev.

## Результат початкового виконання

**П’ять нових кейсів фічі мають PASS:** три API-сценарії в повному прогоні `dev-20261027-03`, два UI-сценарії в окремому ретесті `ui-20261027-04`. Це зведення двох виконань, а не один повністю зелений suite.

- Повний feature/domain suite: **16 PASS / 5 FAIL / 0 SKIP**, configuration failures — 0.
- UI-ретест після виправлення власного локатора заголовків: **2 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0.
- Останні результати для 21 сценарію повного suite з урахуванням UI-ретесту: **18 PASS / 3 FAIL / 0 SKIP**. Три FAIL належать суміжному Excel-експорту на нестабільній вибірці; вони не замінені на PASS або SKIP.
- Фінальний `framework`: **112 PASS / 0 FAIL / 0 SKIP**. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.

Підтверджених продуктових дефектів саме розподілу «Використано» не виявлено. Повну суміжну регресію не можна вважати успішною через три невдалі Excel-перевірки.

## Що перевірено

- Totals: точні назви **Використано (всього)**, **Використано ПМ**, **Використано СБС**.
- Таблиця: **Використано → Використано ПМ → Використано СБС**, точний порядок заголовків і сім числових показників кожного видимого рядка.
- Реальний API: `used`, `usedPm`, `usedSbs` — числа; `used = usedPm + usedSbs`; ненульові дані обох груп; підсумки використання за одиницею дорівнюють сумам усіх сторінок вибірки.
- Ізоляція ресурсу, пагінація по одному рядку, сортування обох нових полів у двох напрямках; historical usage не змінюється через перегляд іншого фільтра.
- Місяць / три місяці, майбутній період із нульовим використанням, порожній вибір, неможливий постачальник, анонімний доступ 401/403.
- Реальні UI-дії: сайдбар → Для плану, зміна періоду, сортування ПМ і СБС; усі значення звірені з відповіддю backend.
- Контрольовані UI-відповіді: обидві складові нульові, лише ПМ, лише СБС, дроби `1.23456 + 2.34567 = 3.58023`; нулі показані тире. Це перевірка представлення, а не імпорту FAITA.
- Наявний кейс різних одиниць `TC-PLAN-ANL-UI-003` — PASS для семи підсумків.
- Суміжні UI-експорти — 3 PASS: відсутність вибору, усі сторінки та повторне завантаження після постачальників/періоду, початкова категорія. Перевірено вміст завантажених XLSX: сім метрик, нові колонки, числові комірки, окремі одиниці.

## Три невдалі суміжні перевірки

Каталог і складські дані dev змінювалися паралельно з прогоном. Докази нестабільної вибірки залишені у TestNG/Allure:

1. `TC-PLAN-ANL-XLSX-API-002`, варіант «three months»: `page.totalElements` змінився **2053 → 2054** під час читання сторінок.
2. `TC-PLAN-ANL-XLSX-API-003`: `page.totalElements` змінився **1957 → 1958** під час читання повного каталогу.
3. `TC-PLAN-ANL-XLSX-API-001`: збережений раніше baseline містив **1956** ресурсів, пізніший файл — **1958**.

Перші два збої прямо фіксують зміну набору між запитами; третій узгоджується з тією самою зміною каталогу. Помилку відповідності експорту на стабільному наборі цим прогоном не доведено. Ці три сценарії потребують повторення на стабільному dev-наборі; незмінний збій не повторювався. Решта 9 API-варіантів Excel пройшли.

## Історія спроб

- `dev-20261027-01`: sandbox заблокував DNS авторизації (`ERR_NAME_NOT_RESOLVED`); збережено [raw results](plan-analytics-usage-split-dev-20261027-01-results.json). Це не перевірка поведінки ERP.
- `dev-20261027-02`: часткове виконання перерване після **HTTP 503 / no available server**. До цього надмірно широка нова перевірка порівняла live stock між сторінками; stock змінився на 7.5, тоді як три usage-показники не змінилися. Цю власну помилку дизайну виправлено: перевірка pagination-invariance стосується historical usage. [Часткові результати](plan-analytics-usage-split-dev-20261027-02-partial-results.json) і [доказ надмірного порівняння](plan-analytics-usage-split-initial-totals-message.md) збережені. П’ять спроб позначено BLOCKED у TCM, без неперевірених PASS.
- `dev-20261027-03`: після відновлення backend — повний suite. Два UI FAIL спричинив власний локатор `columnheader`; звірки значень перед ним проходили. Локатор замінений на структуру `thead` та кнопки сортування. API-продуктовий контракт не послаблено.
- `ui-20261027-04`: початкові кроки обох UI-сценаріїв і близька регресія періоду/сортування повторені успішно. Повний suite після цього вузького ретесту не перезапускався.

## Тести та запуск

- [API](../../../src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsUsageSplitApiTest.java)
- [UI](../../../src/test/java/com/erp/tests/ui/PlanAnalyticsUsageSplitUiTest.java)
- [Перевірка сум використання](../../../src/main/java/com/erp/utils/assertions/PlanAnalyticsUsageAssertions.java)
- [Контракт](../../REQ-PLAN-ANL-USAGE-SPLIT.md)
- [Підтримуваний suite](../../../src/test/resources/suites/plan-analytics-usage-split.xml)
- [Runner](../../../scripts/run_plan_analytics_usage_split_dev.ps1)

Нові класи входять у `regression`, відповідно `functional` / `ui`. Підтримуваний feature suite включає також суміжний Excel та різні одиниці.

```powershell
./scripts/run_plan_analytics_usage_split_dev.ps1
./scripts/run_plan_analytics_usage_split_dev.ps1 -Suite framework
# Вузький UI-ретест: -Dtest=PlanAnalyticsUsageSplitUiTest; результати публікуються окремо.
```

## Докази

- [Повний TestNG](plan-analytics-usage-split-dev-20261027-03-testng.xml), [повні результати](plan-analytics-usage-split-dev-20261027-03-results.json), [Allure та вкладення](plan-analytics-usage-split-dev-20261027-03-evidence/).
- [UI-ретест TestNG](plan-analytics-usage-split-ui-20261027-04-testng.xml), [результати](plan-analytics-usage-split-ui-20261027-04-results.json), [Allure та вкладення](plan-analytics-usage-split-ui-20261027-04-evidence/).
- [Дробові підсумки](plan-analytics-usage-split-ui-20261027-04-evidence/1798db53-627f-4d08-927c-40fd31e89b67-attachment.png), [реальна сторінка після сортування СБС](plan-analytics-usage-split-ui-20261027-04-evidence/8cb48bd3-b4a1-4c84-8230-06d1556812bf-attachment.png).
- [Фінальний framework TestNG](plan-analytics-usage-split-framework-20261027-04-testng.xml).

## Cleanup та обмеження

ERP лише читався. Тести не створювали локацій, ресурсів, імпортованих подій або складських операцій; suite artifact sweep вимкнений. Browser contexts закриті, configuration/cleanup failures у завершених прогонах відсутні. Cleanup даних не потрібен.

Поточний SUT бере usage з FAITA для `PM` та `SBS`, виключаючи `OTHER`. Наявні автотести перевіряють публічний API, арифметику та представлення. **Класифікацію первинних FAITA-подій і правильність їх мапінгу незалежним джерелом у цьому завданні не підтверджено.**

## TCM

В обох TCM оновлено `REQ-PLAN-ANL` / AC-08 і п’ять нових кейсів, існуючий `TC-PLAN-ANL-UI-003`, документацію та AC-01/02 Excel. Збережено стабільні ID й automation-зв’язки. Після запису повторно прочитано документацію, критерії, кейси, статуси й результати прогонів. П’ять нових кейсів зараз PASS в обох TCM.

Production TCM, project 1:

- [Вимога та критерії/кейси](http://tcm.lab/features/115/detail), [Excel-вимога](http://tcm.lab/features/152/detail).
- [API-001](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-SPLIT-API-001), [API-002](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-SPLIT-API-002), [API-003](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-SPLIT-API-003), [UI-001](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-SPLIT-UI-001), [UI-002](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-SPLIT-UI-002).
- [Частковий BLOCKED №182](http://tcm.lab/test-runs/182), [основний №186](http://tcm.lab/test-runs/186), [Excel №187](http://tcm.lab/test-runs/187), [успішний UI-ретест №188](http://tcm.lab/test-runs/188).

Local TCM `http://localhost:18100`, project 1:

- [Вимога та критерії/кейси](http://localhost:18100/features/110/detail), [Excel-вимога](http://localhost:18100/features/152/detail).
- [API-001](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-SPLIT-API-001), [API-002](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-SPLIT-API-002), [API-003](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-SPLIT-API-003), [UI-001](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-SPLIT-UI-001), [UI-002](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-SPLIT-UI-002).
- [Частковий BLOCKED №243](http://localhost:18100/test-runs/243), [основний №244](http://localhost:18100/test-runs/244), [Excel №245](http://localhost:18100/test-runs/245), [успішний UI-ретест №246](http://localhost:18100/test-runs/246).

Local AI import endpoint повертав 405, fallback importer — 500 `TestPlan not found` через видимість ще не зафіксованого auto-plan. Застосовано наявний підтримуваний flow: окремий GET suite перед POST runs. Усі результати успішно синхронізовані та перевірені; незавершених записів для повторної синхронізації немає. Історичні прогони збережені. Імпорт використовує стабільні `remoteRunId`.
