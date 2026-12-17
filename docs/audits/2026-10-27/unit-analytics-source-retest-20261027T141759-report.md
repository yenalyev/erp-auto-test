# Ретест фільтрації отримань від Цукрарні — dev

2026-10-27, Europe/Kyiv. Backend: `https://dev.cukerochka.sbs/server`.

**Результат: 3 PASS / 0 FAIL / 0 SKIP; configuration failures — 0.**
Постійне обмеження джерела Цукрарнею підтверджено для трьох подань API:

- `GET /unit-analytics`: отримано **7**, використано **0**; сусідні батальйони — **0**.
- `GET /unit-analytics/by-month`: отримано **7**, використано **0**, рух лише цільового батальйону.
- `GET /unit-analytics/by-resource`: один власний ресурс цільового батальйону, отримано **7**, використано **0**.

У контрольній історії є **7 одиниць від дочірньої локації Цукрарні** та **5 від окремого кореня поза її деревом**. Сторонні 5 не додаються в жодному поданні. Обмеження діє у звичайних запитах за локаціями, категорією та періодом.

## Актуалізація аналітики й контроль даних

Початкове read-only читання після 14:00 все ще не знаходило контрольних рядків у матеріалізованому поданні, хоча завершені переміщення були збережені. Це підтверджено [API readback](unit-analytics-retest-20261027T140649-readback.json) та [read-only діагностикою БД](unit-analytics-retest-20261027T140649-db-readonly.json).

Для запитаного ретесту разово виконано штатний `REFRESH MATERIALIZED VIEW analytics.vw_relocation_by_batalions` **лише dev**: 14:13:00–14:13:06, з `lock_timeout=3s`, `statement_timeout=60s`. Після оновлення в поданні присутні обидва контролі — **7 і 5**. [Доказ актуалізації](unit-analytics-retest-20261027T140649-refresh.json). Визначення подання, бізнесові записи й продуктовий код не змінювалися.

Тест відтворив [попередній власний snapshot](unit-analytics-retest-20261027T140649-snapshot.json): ресурс **6042**, цільовий батальйон **5289**, відправники **5290/5291**, завершені переміщення **26137/26139**. Через API перевірено маркери, ієрархію джерел, категорію, кінцеві стани й кількості обох переміщень. [Валідовані контрольні дані](unit-analytics-source-retest-20261027T141759-evidence/8dec87a7-db74-4267-9f24-38b6343e9aa7-attachment.json).

Нові дані не створювалися. Ресурс та п’ять локацій залишилися архівованими, складські рядки — відсутніми. Поточний фізичний залишок **0** відповідає cleanup початкового прогону; історичне отримання від Цукрарні залишається **7**. Повторне читання в `AfterClass` підтвердило незмінність локацій, ресурсу, залишків та переміщень. [Доказ cleanup/незмінності](unit-analytics-source-retest-20261027T141759-evidence/6062dfe9-aa5d-4ee3-89c2-ac2f059a552e-attachment.txt).

## Тести й фактичні результати

- [API-тест](../../../src/test/java/com/erp/tests/functional/analytics/UnitAnalyticsCorrectionsApiTest.java): стабільний `TC-UA-API-001`, три DataProvider-виконання.
- [Фікстура](../../../src/main/java/com/erp/fixtures/UnitAnalyticsCorrectionsFixture.java): додано read-only replay через `unit.analytics.replay.snapshot`; у цьому режимі відсутність очікуваного отримання дає FAIL.
- [Вимоги й кроки](../../REQ-UA-001-cukrarnia-corrections.md), [підтримуваний suite](../../../src/test/resources/suites/unit-analytics.xml). API-клас залишається у `regression.xml`.
- [TestNG ретесту](unit-analytics-source-retest-20261027T141759-testng.xml), [зведення й усі Allure-вкладення](unit-analytics-source-retest-20261027T141759-results.json).
- API-відповіді: [за період](unit-analytics-source-retest-20261027T141759-evidence/72c45880-3ef1-4bc1-8322-82ac7db000a5-attachment.json), [по місяцях](unit-analytics-source-retest-20261027T141759-evidence/049cc201-1275-4438-a15d-442ed4520d81-attachment.json), [по ресурсах](unit-analytics-source-retest-20261027T141759-evidence/38536429-f4a1-4296-848d-d8bbcb22fe42-attachment.json).
- Framework після змін: **112 PASS / 0 FAIL / 0 SKIP**; `RegressionSuiteCompletenessTest` — PASS. [TestNG framework](unit-analytics-source-retest-framework-testng.xml).

Підтримуваний запуск:

```powershell
mvn test -Denv=dev -Dsuite=unit-analytics -Dgroups=unit-analytics-source -Dunit.analytics.replay.snapshot=docs/audits/2026-10-27/unit-analytics-retest-20261027T140649-snapshot.json
```

Цим запитом ретестували AC-05. Інші UI-кейси й раніше заблоковані сценарії під `3bat` повторно не запускалися.

## Синхронізація TCM

Вимоги, кроки replay та зв'язок `REQ-UA-001 → AC-05 → TC-UA-API-001 → автотест` оновлено без нових REQ/AC/TC ID. Після імпорту повторно прочитано прогін, кейс і документацію; фактичне ERP-середовище в обох TCM — **dev**. Три виконання агреговані в один кейс зі статусом PASS та сумарною тривалістю; повні результати кожного виконання збережені в TestNG/Allure.

- **Production:** [вимога й AC-05](http://tcm.lab/projects/1?feature=92), [TC-UA-API-001](http://tcm.lab/test-cases/2198), [новий прогін №197](http://tcm.lab/test-runs/197). [Перевірений readback](unit-analytics-source-retest-production-verified.json).
- **Local:** [вимога й AC-05](http://localhost:18100/projects/1?feature=92), [TC-UA-API-001](http://localhost:18100/test-cases/2112), [новий прогін №258](http://localhost:18100/test-runs/258). [Перевірений readback](unit-analytics-source-retest-local-verified.json).

Попередній local-блокер імпорту обійдено штатними API: перед імпортом окремим запитом отримується й зберігається тест-план, що усуває `TestPlan not found` у транзакції імпорту. Старий AI endpoint повертає 405, тому використано підтримуваний autotest endpoint із правильною авторизацією; код TCM не змінювали.

Попередню несинхронізовану історію також відновлено з початковими remoteRunId, без дублювання прогонів: [№252 — початковий](http://localhost:18100/test-runs/252), [№254 — cleanup retry](http://localhost:18100/test-runs/254), [№256 — попередня спроба](http://localhost:18100/test-runs/256). Їхні FAIL/SKIP/configuration failures не перетворювалися на PASS; новий PASS належить окремому ретесту.

Поточних блокувань AC-05 або синхронізації результатів немає. Підтверджених продуктових дефектів у перевірених сценаріях фільтрації не виявлено.
