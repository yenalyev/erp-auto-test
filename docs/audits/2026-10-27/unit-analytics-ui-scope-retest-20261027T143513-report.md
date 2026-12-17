# Аналітика підрозділів — ретест TC-UI-UA-001–004 на dev

Дата: 2026-10-27, 14:35–14:38 Kyiv. UI: https://dev.cukerochka.sbs.
Результат фактичного виконання: **4 PASS / 0 FAIL / 0 SKIP**, configuration failures: **0**.
Дефектів у перевірених сценаріях не виявлено.

## Актор і підготовка

Створено ізольованого неадміністративного користувача `autotest-business-unit-owner-45e42e59ea97`,
ID `25b8e22f-5e00-40af-bf6a-fb1500f2f81e`.
Надано `unit-analytics.read` GLOBAL (API read та UI view) і «Керівник локації»
SUBTREE для ID 65, «ПМ Назік (3 бат)». API та браузер працювали від цього актора.

До UI перевірено `/users/me`: `isAdmin=false`, потрібні permissions та allowedStorageIds.
Кожен дозволений ID незалежно звірено через API-ланцюжок батьків із коренем 65.
Область: 65, 2088 («1 рота 3 Бат»), 476 («Привоз (3 Бат)»), 477 («Гніздо (3 Бат)»).
Негативний контроль: ID 77, «ПМ Аргумент (1 бат)», поза деревом і поза дозволеними ID.
Oracle не будується з результату аналітичної таблиці.

[Стан актора й grants](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/unit-analytics-ui-scope-retest-20261027T143513-evidence/d55fb9f2-b623-44c8-a9ef-42084a9d0eec-attachment.json).

## Фактичні результати

- **TC-UI-UA-001 — PASS**, REQ-UA-001 / AC-02.
  Вкладки «За період», «По місяцях», «По ресурсах» відкриваються реальними UI-діями;
  очікуваний вміст доступний, банери помилок завантаження відсутні.
- **TC-UI-UA-002 — PASS**, REQ-UA-001 / AC-03.
  Через селектор обрано «Всі локації», збережений per-user вибір дорівнює `all`.
  Непорожні місячні рядки належать незалежно визначеному дереву; сторонній батальйон відсутній.
- **TC-UI-UA-003 — PASS**, REQ-UA-001 / AC-03.
  Подання по ресурсах у «Всі локації» непорожнє; всі показані підрозділи належать дереву,
  сторонній батальйон відсутній.
- **TC-UI-UA-004 — PASS**, REQ-UA-002 / AC-01.
  Після реального вибору «1 день» і відповіді API 200 рядки та кількості поточних залишків
  збігаються з початковими. Пояснення «Стан на зараз, період не враховується» видиме.
  На скріншоті залишок підрозділу й підсумок — **29 718**.

[Скріншот залишків після зміни періоду](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/unit-analytics-ui-scope-retest-20261027T143513-evidence/16370019-c338-42db-939e-248029bd66e7-attachment.png).
Повний перелік скріншотів та Allure-вкладень містить [машинний звіт](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/unit-analytics-ui-scope-retest-20261027T143513-results.json).

## Cleanup і перевірки тестів

Тестові локації та облікові операції не створювалися.
Після виконання відновлено початковий рольовий binding, grants власного актора відкликано,
акаунт деактивовано. Повторне API-читання підтвердило `enabled=false`, активних grants — **0**.
Grants спільного UNIT_ANALYST / `3bat` ідентичні до та після прогону.

- [Cleanup readback](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/unit-analytics-ui-scope-retest-20261027T143513-evidence/7313f57f-7628-4960-86e7-461e5173f1d7-attachment.txt).
- [Контроль незмінності спільного користувача](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/unit-analytics-ui-scope-retest-20261027T143513-evidence/6b8c6339-704e-42ca-8c11-0b4837f38cea-attachment.txt).
- [Збережений TestNG UI XML](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/unit-analytics-ui-scope-retest-20261027T143513-testng.xml): 4 PASS, configuration failures 0.
- [Framework TestNG XML](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/unit-analytics-ui-scope-retest-framework-testng.xml):
  **112 PASS / 0 FAIL / 0 SKIP**, configuration failures 0;
  `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.
- Обидва Python-скрипти збереження результатів та синхронізації пройшли `py_compile`.

Автотести: [UnitAnalyticsUiTest](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/UnitAnalyticsUiTest.java).
Підготовка й cleanup: [UnitAnalyticsActorFixture](C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/UnitAnalyticsActorFixture.java).
[Опис контракту та кроків](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/REQ-UA-UI-REGRESSION.md).

Фактичний запуск:

```powershell
$env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD='1'
mvn test "-Denv=dev" "-Dsuite=unit-analytics" "-Dgroups=unit-analytics-ui-regression" "-Dtcm.enabled=false" "-Dgoogle.sheets.enabled=false" "-Dsuite.artifact.sweep=false" "-Duse.database=false" "-Dframework.browser.channel=chrome" "-Dtest.output.directory=target/unit-analytics-ui-regression-20261027T142627" "-Dallure.results.directory=target/unit-analytics-ui-regression-20261027T142627/allure-results"
mvn test "-Denv=dev" "-Dsuite=framework" "-Dtcm.enabled=false" "-Dgoogle.sheets.enabled=false" "-Dtest.output.directory=target/unit-analytics-ui-regression-20261027T142627" "-Dallure.results.directory=target/unit-analytics-ui-regression-20261027T142627/framework-allure-results"
```

## Синхронізація обох TCM

- **Production:** [прогін №200](http://tcm.lab/test-runs/200), COMPLETED, environment=`dev`, чотири PASS.
  [REQ-UA-001](http://tcm.lab/projects/1?feature=92), [REQ-UA-002](http://tcm.lab/projects/1?feature=94).
  [Повторне читання прогону, кейсів і документації](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/unit-analytics-ui-regression-20261027T142627-production-verified.json).
- **Local:** [прогін №261](http://localhost:18100/test-runs/261), COMPLETED, environment=`dev`, чотири PASS.
  [REQ-UA-001](http://localhost:18100/projects/1?feature=92), [REQ-UA-002](http://localhost:18100/projects/1?feature=94).
  [Повторне читання після імпорту](C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-27/unit-analytics-ui-regression-20261027T142627-local-synced.json).

В обох системах executionStatus усіх чотирьох існуючих кейсів — PASS, automation=true.
Передумови, кроки й automation ID узгоджено з виконуваними тестами;
стабільні TC/REQ/AC ID та попередні прогони збережено.
Спільний remoteRunId нового виконання: `unit-analytics-ui-scope-retest-20261027T143513`.

Production записано через `tcm-ai-prod` MCP.
Local синхронізовано через API `http://localhost:18100`: налаштований `tcm-ai` веде на інший порт.
AI import на local повертає 405, тому застосовано підтримуваний autotest fallback
після попереднього створення scope-плану; зіставлення всіх чотирьох ID та кінцеві статуси перевірено.
Несинхронізованих результатів цього прогону немає.

