# Історія точки — актуальне очікування 300 секунд

15.12.2026, Europe/Kyiv. ERP dev: `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.

Користувач замінив попередню домовленість про 120 секунд на **5 хвилин (300 секунд)** під час виконання двохвилинного прогону. Оновлено спільний timeout fixture, описи API-тестів, AC-04/05/07, окремий розділ документації та кроки п'яти пов'язаних кейсів TCM. Числа залишків, перевірки ізоляції й конкуренції збережено. Polling завершується раніше після точного збігу всіх перевірюваних чисел; пауза між GET — до 2 секунд. Фактична затримка production/SLA не встановлені.

## Перевірки

- Повторний framework suite після зміни timeout — **191 PASS / 0 FAIL / 0 SKIP**, без configuration failures. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [Результати](framework-results.md), [XML](framework-testng.xml).
- AC-05 → TC-FP-HIST-API-004 → `FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock`: новий прогін із **timeoutMs=300000**, **FAIL після elapsedMs=300003**. Точні залишки 3/13/18 не досягнуті. [Відповіді, інтервали запитів і таймер](dev/TC-FP-HIST-API-004.md).
- Інші чотири зачеплені сценарії з [двохвилинного прогону](../fly-point-history-wait-120s-r1/report.md) пройшли зі старим, суворішим лімітом: API-002 (51,669 с polling), API-008 (5,266 с), API-011 (53,931 с), UI-004 (21,027 с). Вони не оголошуються виконаними з 300 секундами. Збільшення спільного ліміту не змінює їхні числові assert. Ці часи відраховані від початку polling, не від початку бізнес-операції, і не є гарантією затримки production.

Продуктовий код не редагується. У цьому уточненні джерела SUT повторно не читалися. Нічний cron, історичний production та UI-сортування не входять до повторного запуску. Попередні історичні FAIL і докази збережені.

## Результати, cleanup та TCM

Dev прогін `target/fp-wait300-dev-20261215-r1`: **0 PASS / 1 FAIL / 0 SKIP**, без configuration failures. [Фактичні результати](dev-results.md), [XML](dev-testng.xml). Метод завершився на timeout polling; наступні assert фізичного запасу й ізоляції контрольної точки не виконані в цьому ретесті. Перевірка перекриття клієнтських викликів виконана до polling. Перекриття транзакцій БД не доведено.

Після повних п'яти хвилин API повернув:

| Дата | Надходження | Очікуваний balanceAfter | Фактичний balanceAfter | balanceStart |
|---|---|---|---|---|
| 13.12.2026 | +3 | 3 | **13** | null |
| 14.12.2026 | +10 | 13 | 13 | 3 |
| 15.12.2026 | +5 | 18 | 18 | 13 |

Отже, збільшення очікування з 120 до 300 секунд не виправило найраніший рядок. Наступні дні вже узгоджені. Це доведений незбіг після п'яти хвилин, а не лише дефект негайного читання; конкретна причина неправильного earliest balanceAfter не ізольована окремим послідовним сценарієм. Втрата кількості чи причина саме у конкурентності цим результатом не доведені.

AlwaysRun cleanup — PASS: **5 власних локацій і 1 ресурс** підтверджені повторними GET active=false. [Readback](cleanup-readback.md). Старі прогони та докази збережено. Фактичний FAIL після 300 секунд опублікований з окремим remoteRunId та прочитаний повторно: [production прогін 602](http://tcm.local/test-runs/602), [readback](production-dev-REQ-FLY-POINT-HISTORY.md); [stage прогін 280](http://localhost:18100/test-runs/280), [readback](stage-dev-REQ-FLY-POINT-HISTORY.md). ERP environment=dev; статус TC-FP-HIST-API-004 у кожному TCM звірено з XML. Історичний двохвилинний прогін з 4 PASS / 1 FAIL — production 601 / stage 279; його не підмінено п'ятихвилинним виконанням одного методу.

Актуальний контракт і п'ять кейсів прочитані після запису та містять **300 секунд** у production і stage TCM: [production вимога й кейси](http://tcm.local/projects/1?feature=214), [readback](production-contract-readback.md); [stage вимога й кейси](http://localhost:18100/projects/1?feature=139), [readback](stage-contract-readback.md). Зв'язки REQ-FLY-POINT-HISTORY → AC-04/05/07 → стабільні TC ID збережені.

## Змінені активи

- [Контракт і пояснення затримки](../../../REQ-FLY-POINT-HISTORY.md).
- [Спільне очікування Duration.ofMinutes(5)](../../../../src/main/java/com/erp/fixtures/FlyPointDailyBalanceFixture.java): точні значення, раннє завершення, початкова/остання відповіді та elapsedMs у Allure; HTTP помилки не приховуються polling.
- [API сценарії](../../../../src/test/java/com/erp/tests/functional/storage/FlyPointOperationHistoryApiTest.java) і [UI сценарій](../../../../src/test/java/com/erp/tests/ui/FlyPointsUiTest.java) використовують спільний helper; assert чисел і решта сценарію не послаблені.
- Підтримувані suites не змінювалися: класи вже присутні в domain suite, ui і regression; completeness — PASS. Діагностичний ретест одного методу виконано через `-Dtest`, без одноразового suite XML; публікація фактичного XML — окремим скриптом.

## Статус завершення

Подальше read-only розслідування підтвердило причину: немає opening snapshot, pending corrections=0, API повертає збережений на час проведення balance_after=13 через fallback. Деталі та напрям виправлення — [аналіз причини](../fly-point-earliest-balance-cause-r1/report.md).

Запит користувача виконано: актуальна документація й TCM фіксують 5 хвилин, усі п'ять зачеплених сценаріїв використовують спільний timeout=300 секунд; framework пройшов, окремий 300-секундний ретест завершений, cleanup і TCM підтверджені. Стан продукту: залишається FAIL найранішого залишку в конкурентному сценарії; чотири інші сценарії пройшли у попередньому прогоні зі 120 секундами. Повний PASS історії операцій, UI-сортування, нічний cron і історичний production цими змінами не підтверджені. Продуктовий дефект не виправлявся в SUT.
