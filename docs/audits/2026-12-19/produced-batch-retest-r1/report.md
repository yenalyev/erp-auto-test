# Вироблена партія B=0 замість 8 — повторна перевірка 19.12.2026

**На dev суміжний дефект більше не відтворюється.** R4: 2 PASS (вироблена партія та інвентаризаційний контроль); R5: 1 PASS (вироблена партія, початкова послідовність). У кожному прогоні 0 FAIL / 0 SKIP і 0 configuration failures. Попередні r2/r3 FAIL збережено в [первинному звіті](../cpma-1065-r1/report.md).

ERP runtime endpoint: `https://dev.cukerochka.sbs/server`. Production ERP не тестувався. Перевірка через API відповідає scope суміжної бізнес-логіки; UI цього разу не запускався.

## Що підтверджено

| AC → TC → метод | Доказ / результат |
|---|---|
| REQ-RVW-BOM AC-02 → TC-RVW-BOM-002 → ResourceViewerBomApiTest#testSelfProducedProductWithTrackedComponent | R4 і R5 PASS: 10 A з 20 B; та сама batchUuid в production batch та видачі 4 A; isProduced=true; звичайний журнал за B+отримувачем і пошук exact relocationId дають B=8, точний рядок та isProduct=true |
| AC-02, узгодженість походження | GET збереженого production: input totalAmount=20; GET batch-recipe: правильна техкарта; batchNumber збігається; у видачі непорожня batchUuid |
| AC-02, ізоляція | Пошук A дає 4; сторонній target без рядків/0; фізичні залишки після читань: A=6, B=180 (початково 200, виробництво спожило 20), контроль=0 |
| AC-11 → TC-RVW-BOM-031 → testInventoryCreatedProductFallsBackToHistoricalTechMap | R4 PASS: інвентаризаційна A без production, карта того самого дня, B=8 та isProduct=true |

R4 включав перевірку production/recipe перед видачею. Для виключення впливу цих читань R5 зберіг початковий flow **виробити → видати → одразу прочитати Viewer**, а GET production/recipe виконав після першої відповіді. Runtime-порядок у r5: send о 12:13:09, перший Viewer о 12:13:10, GET production о 12:13:10.984. Перший snapshot залишився окремим об'єктом і також перевірений на B=8. У тесті немає polling чи повторів для отримання PASS.

R5: production=17503; B=19094; A=19095; sender=20276; receiver=20278; relocation=34465; batch=AT-043a155d; batchUuid=ede5e79b-5cca-4685-ad91-94f3a720cfcb. Кількість видачі=4, isProduced=true.

[Статуси r4](r4/summary.md), [TestNG r4](r4/testng-results.md), [HTTP і snapshots r4](r4-produced-evidence.md); [статуси r5](r5/summary.md), [TestNG r5](r5/testng-results.md), [HTTP і snapshots r5](r5-produced-evidence.md).

Причину зміни результату між попереднім FAIL і поточним PASS **не встановлено**. Fetch локального коду не розгортає dev ERP. Новий PASS не доводить, що попередній FAIL був помилкою тесту, і не скасовує його історію. Продуктовий код не редагувався.

## Оновлення коду

Обидва `git fetch forgejo` успішні. Точні Forgejo URLs перевірено; джерелом не був GitLab origin. Отримані refs не змінили SHA відносно раніше cached ревізій:

| Repo | Робоча гілка / HEAD | Свіжо отримана та прочитана forgejo/develop | Checkout |
|---|---|---|---|
| https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 95fb2fcbca2021196264ed01b66856eb5e4164b7 | Не оновлено через dirty дерево; локальні зміни збережено |
| https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 41d25c31f4c184c614a2d65963ed42423e9506d6 | Не оновлено через dirty дерево; локальні зміни збережено |

Локальна develop не має окремих комітів поза отриманими refs (0/493 backend, 0/590 frontend), але dirty дерева не дозволяють безпечний checkout/fast-forward. Код читався через git show отриманих refs: BatchWalk, BatchTrace, ProductionProcessService; frontend ref доступний без зміни checkout. [Git provenance](source-refresh.md).

[Оновлений тест](../../../../src/test/java/com/erp/tests/functional/resource_viewer/ResourceViewerBomApiTest.java): додано snapshots, перевірки збережених даних, два незалежні відбори Viewer, сторонній ресурс і перевірки залишків. Assert B=8 збережено. Новий alwaysRun cleanup завершує власну видачу, обнуляє лише власні ресурсні рядки, деактивує власну карту й ресурси та читає active=false. Клас уже зареєстрований у regression.xml і resource-viewer.xml; одноразових suite XML не створено.

Ризик конкурентного спільного залишку відсутній: кожен arrange працює послідовно на динамічних локаціях із власними ресурсами. Перевірка негайного читання r5 оцінює видимість щойно створеного запису; багатопотоковий overship не входив до цього ретесту.

## TCM

AC-02 і TC-002 уточнені за погодженим прикладом B×2→A, видача 4 A → B=8; очікування не змінено під фактичну відповідь. Поля повторно прочитані: [production](tcm-ai-prod-contract-readback.md), [stage](tcm-ai-contract-readback.md).

| TCM | REQ/AC та кейс | R4 | Фінальний R5 |
|---|---|---|---|
| Production | [REQ-RVW-BOM](http://tcm.local/features/111), [TC-002](http://tcm.local/test-cases/623) | [828](http://tcm.local/test-runs/828) | [829](http://tcm.local/test-runs/829) |
| Stage | [REQ-RVW-BOM](http://localhost:18100/features/113), [TC-002](http://localhost:18100/test-cases/623) | [500](http://localhost:18100/test-runs/500) | [501](http://localhost:18100/test-runs/501) |

## Cleanup та статус

У R4/R5 alwaysRun cleanup без configuration failures. Додаткова перевірка охоплює лише точні ID/імена успішних POST цих виконань: [manifest](owned-manifest.md), 19 локацій, 9 ресурсів, 7 переміщень, 3 карти. [Фінальний readback](cleanup-final.md). Історію виробництва збережено на архівованих власних локаціях.

Framework suite після змін: **193 PASS / 0 FAIL / 0 SKIP**; RegressionSuiteCompletenessTest PASS. [Результат](framework.md).

Статус роботи агента: **завершено**. Cleanup: 19 локацій і 9 ресурсів неактивні; 7 переміщень у фінальних станах; 3 карти відсутні в активних списках; Errors=[]. Вимоги, кейс і обидва нові прогони синхронізовано та повторно прочитано в обох TCM. Стан продукту: у перевірених API-сценаріях вироблена партія й інвентаризаційний контроль PASS; попередній дефект зараз не відтворюється.

Фінальний статус кейса: [production](tcm-ai-prod-final-status.md), [stage](tcm-ai-final-status.md).
