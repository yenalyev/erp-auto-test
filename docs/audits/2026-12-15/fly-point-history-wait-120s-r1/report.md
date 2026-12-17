# Історія точки — погоджене очікування 120 секунд

Історичний прогін із лімітом 120 секунд. Під час його виконання користувач збільшив актуальний timeout до 300 секунд; [чинне уточнення і окремий ретест](../fly-point-history-wait-300s-r1/report.md). Цей документ зберігає фактичні параметри попереднього виконання.

Дата: 15.12.2026, Europe/Kyiv. ERP dev: `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Поточний scope: документація асинхронних поправок і очікування до 2 хвилин у п'яти зачеплених API/UI сценаріях. Продуктовий код не змінюється; для цього уточнення джерела SUT повторно не читалися.

## Погоджена зміна

Користувач явно погодив час очікування 2 хвилини. Оновлено AC-04/05/07 та окремий розділ [контракту](../../../REQ-FLY-POINT-HISTORY.md): сервіс поправок щохвилини, фактична затримка первинного прогону не виміряна, 120 секунд — тестовий таймаут, а не підтверджена максимальна затримка production.

Polling завершується раніше після збігу всіх точних очікуваних залишків, інтервал до 2 секунд. Перевірка лише наявності balanceStart/balanceEnd замінена звіркою чисел. Зберігаються перша/остання відповіді й elapsedMs від початку polling; це не вимірювання загального часу від початку бізнес-операції. Після таймауту — FAIL з останньою відповіддю. HTTP-помилка не перетворюється на очікуваний проміжний стан. Запаси, ізоляція, кількість рухів, фільтри та реальне перекриття конкурентних запитів перевіряються як раніше.

## Заплановані перевірки

| AC | TC | Метод | Очікування | Статус |
|---|---|---|---|---|
| AC-04 | TC-FP-HIST-API-002 | backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder | Залишки 10/15/22 після надходження заднім числом | [PASS](dev/TC-FP-HIST-API-002.md), polling 51,669 с |
| AC-04 | TC-FP-HIST-API-008 | backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock | Залишки 10/6/13 після видачі заднім числом | [PASS](dev/TC-FP-HIST-API-008.md), polling 5,266 с |
| AC-05 | TC-FP-HIST-API-004 | simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock | Паралельні +3/+5 до +10, залишки 3/13/18; контрольна точка незмінна | [FAIL](dev/TC-FP-HIST-API-004.md), timeout після 120,002 с |
| AC-07 | TC-FP-HIST-API-011 | dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements | Денна формула 15+20−7=28 та наступний день 28−3=25 | [PASS](dev/TC-FP-HIST-API-011.md), polling 53,931 с |
| AC-07 | TC-FP-HIST-UI-004 | dailySummaryMatchesExpandedMovementsAndCurrentStock | Реальна вкладка й розгортання, підсумок 28 і деталі 35/28 | [PASS](dev/TC-FP-HIST-UI-004.md), polling 21,027 с |

Виконується один діагностичний прогін п'яти зачеплених методів через підтримуваний `-Dtest`, без одноразового XML; listeners публікації не завантажуються, фактичні результати синхронізуються окремо за TestNG XML. Додатково виконується framework suite, включно з RegressionSuiteCompletenessTest. UI-сортування та колишній контракт плоскої таблиці не змінювалися й повторно не запускаються: їхні первинні FAIL залишаються у [попередньому звіті](../fly-point-daily-balance-r1/report.md). Production ERP, нічний cron та міграція історичних production даних не входять у цей повторний запуск.

## Результати, cleanup та TCM

Dev прогін `target/fp-wait120-dev-20261215-r1`: **4 PASS / 1 FAIL / 0 SKIP**, без configuration failures. [Фактичні результати](dev-results.md), [TestNG XML](dev-testng.xml). Обидва alwaysRun cleanup hooks — PASS; **16 локацій та 6 ресурсів** підтверджені GET active=false: [readback](cleanup-readback.md).

Framework: **191 PASS / 0 FAIL / 0 SKIP**, без configuration failures, включно з RegressionSuiteCompletenessTest. [Результати](framework-results.md), [XML](framework-testng.xml).

Після 120 секунд у TC-004: операція +3 за 13.12 має balanceAfter=13 замість 3, balanceStart цього дня null. Наступні дні вже правильні: +10 за 14.12 → 13, +5 за 15.12 → 18. Отже, для найранішого рядка доведено незбіг після двохвилинного очікування; це не можна пояснити лише початковим негайним читанням. Після timeout звичайні assert запасів/ізоляції цього методу не виконувалися — метод завершився на перевірці узгодження історії. Cleanup виконаний незалежно.

Production і stage TCM зберегли контракт зі 120 секундами та п'ять кейсів: [production readback](production-contract-readback.md), [stage readback](stage-contract-readback.md). Пізніше користувач погодив 300 секунд; актуальний контракт синхронізовано окремо. Фактичний історичний прогін 4 PASS / 1 FAIL опублікований і прочитаний повторно: [production 601](http://tcm.local/test-runs/601), [readback](production-dev-REQ-FLY-POINT-HISTORY.md); [stage 279](http://localhost:18100/test-runs/279), [readback](stage-dev-REQ-FLY-POINT-HISTORY.md). Статуси всіх п'яти кейсів звірені з XML. ERP environment=dev. Прогони 594/595 production TCM та 273 stage TCM не переписуються.
