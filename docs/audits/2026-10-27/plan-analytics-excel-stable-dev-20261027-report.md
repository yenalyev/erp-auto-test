# Ретест трьох Excel-перевірок на стабільній вибірці

27.10.2026, Europe/Kyiv. Середовище ERP **dev**, `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`, ADMIN. Production ERP не тестувався.

## Результат

**Усі три раніше невдалі кейси мають PASS.** Підтверджено **11 різних сценаріїв**: API-001, дев’ять варіантів API-002, API-003. Це зведення двох окремих виконань:

- `plan-analytics-excel-stable-dev-20261027-01`: **10 PASS / 1 FAIL / 0 SKIP**, configuration failures — 0. API-001 та всі дев’ять варіантів API-002 пройшли. API-003 виявив зміну каталогу під час експорту.
- `plan-analytics-excel-stable-dev-20261027-02`: лише API-003, **1 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0.
- Після зміни тестового коду `framework`: **112 PASS / 0 FAIL / 0 SKIP**; `RegressionSuiteCompletenessTest` — PASS.

Нових продуктових дефектів Excel не підтверджено. Повний ERP suite у цьому ретесті не запускався. Історичні FAIL, включно з початковими прогонами №187 production / №245 local, не змінено й не видалено.

## Доказ стабільності

Повний каталог не підмінявся невеликим набором ресурсів. Початкова вибірка перевірялася двічі з інтервалом п’ять секунд; перед кожним експортом і після нього порівнювалися всі IDs, метадані, сім показників кожного рядка, усі підсумки за одиницею та перелік категорій.

- **API-001:** повна вибірка **1958 → 1958**, 18 груп одиниць. Запит export зберіг `page=1&size=1`, але XLSX містив усі ресурси та підсумки. Значення кожної числової комірки звірено.
- **API-002, три місяці:** **2053 → 2053**, 18 груп одиниць; повний вміст XLSX відповідав API. Також пройшли resource, resources, category, resource AND category, supplier, suppliers OR, empty supplier, empty factory AND supplier.
- **API-003, фінальний ретест:** **1956 → 1956**, 18 груп одиниць. Без resourceIds/categoryIds rows залишився порожнім, export повернув повний каталог за періодом. Вміст XLSX звірено з усіма рядками повного довідника категорій.

Ці кількості описують конкретні виконання, а не константи тестів. У першій спробі API-003 до набору додалися **resourceId 6073 та 6074**, тому контроль стабільності зафіксував **1956 → 1958** і не дозволив PASS. Пізніший API-001 уже підтвердив незмінні 1958 рядків. На початку окремого повтору каталог знову містив 1956 рядків; передстартове вікно й перевірка до/після експорту підтвердили саме цей актуальний стабільний набір.

Reporter незалежно прочитав вкладені snapshots, порівняв повні дані та зберіг SHA-256 обох нормалізованих знімків. Перша спроба має 12 порівнянь, з яких одне зафіксувало зміну; друга — два незмінні знімки (preflight і export). Усі 11 успішних сценаріїв мають докази незмінності власної вибірки.

## Зміни тестів

- [PlanAnalyticsExcelExportApiTest](../../../src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsExcelExportApiTest.java): додано режим `-Dplan.analytics.export.requireStableDataset=true`; baseline API-001 тепер читається безпосередньо перед експортом, а не береться зі стану початку класу. Бібліотека перевірки XLSX та очікувані значення не послаблювалися.
- У стабільному режимі rows читається сторінками по 2000, із контролем усіх фактичних сторінок; перевірено цілі файли та сім числових метрик.
- Усі справжні XLSX та повні before/after snapshots збережено в Allure.
- [Reporter](../../../scripts/report_plan_analytics_usage_split.py) зберігає варіанти data provider, окремі результати й докази зміни джерела; публікація ідемпотентна за remoteRunId.
- [Умови та команда ретесту](../../PLAN_ANALYTICS_EXCEL_STABLE_RETEST.md). Клас уже входить у `functional`, `regression`, `plan-analytics-usage-split`; одноразовий suite XML не створювався.

## Звіти та файли

- Спроба 1: [TestNG](plan-analytics-excel-stable-dev-20261027-01-testng.xml), [результати й SHA-256 snapshots](plan-analytics-excel-stable-dev-20261027-01-results.json), [Allure/XLSX/snapshots](plan-analytics-excel-stable-dev-20261027-01-evidence/).
- Фінальний повтор API-003: [TestNG](plan-analytics-excel-stable-dev-20261027-02-testng.xml), [результати й SHA-256 snapshots](plan-analytics-excel-stable-dev-20261027-02-results.json), [Allure та snapshots](plan-analytics-excel-stable-dev-20261027-02-evidence/), [фактичний XLSX повного каталогу](plan-analytics-excel-stable-dev-20261027-02-evidence/1da4d27a-4411-4545-8133-1af50d94630f-attachment.xlsx).
- [Framework TestNG](plan-analytics-excel-stable-framework-20261027-01-testng.xml).
- [Попередня перевірка фічі](plan-analytics-usage-split-dev-report.md).

## TCM і cleanup

В обох TCM актуалізовано документацію `REQ-PLAN-ANL-EXCEL` та описи трьох існуючих кейсів із збереженням AC, ID, automation та посилань на код. Нові прогони імпортують лише фактичні результати ERP **dev**. Збережені поля, результати прогонів і актуальні статуси кейсів прочитано повторно.

- Production: [вимога](http://tcm.lab/features/152/detail), [API-001](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-XLSX-API-001), [API-002](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-XLSX-API-002), [API-003](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-XLSX-API-003); [спроба №195](http://tcm.lab/test-runs/195), [успішний повтор №198](http://tcm.lab/test-runs/198).
- Local: [вимога](http://localhost:18100/features/152/detail), [API-001](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-XLSX-API-001), [API-002](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-XLSX-API-002), [API-003](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-XLSX-API-003); [спроба №255](http://localhost:18100/test-runs/255), [успішний повтор №259](http://localhost:18100/test-runs/259).

API-001, API-002, API-003 зараз **PASS** в обох TCM. Незавершеної синхронізації немає.

ERP лише читався; дані й складські операції не створювалися, sweep вимкнений. Cleanup даних не потрібен. Жоден сторонній запуск не зупинявся; backend/frontend SUT не змінювалися.
