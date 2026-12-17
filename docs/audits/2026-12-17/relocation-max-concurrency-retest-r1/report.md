# Ретест HTTP 500 при конкурентній видачі максимуму партії

Дата: 17.12.2026, Europe/Kyiv. ERP dev: https://dev.cukerochka.sbs/server.
Перед запуском GET https://dev.cukerochka.sbs повернув 200. Production ERP не тестується.

## Контракт і заплановане покриття

Джерело очікувань — повідомлення користувача та REQ-WMS-001-01-03, AC-14.
Одна максимальна видача успішна, друга отримує змістовну бізнес-помилку
про недостатній/змінений залишок без HTTP 500. Партія списується один раз;
контрольні партії незмінні. Сумісні конкурентні видачі не втрачають зміни.

| AC | TC → метод | До запуску |
|---|---|---|
| AC-14: конфлікт максимумів, контрольована відмова, точне списання та ізоляція | TC-REL-QF-API-001 → concurrentMaximumCannotDoubleSpendBatch | Заплановано |
| AC-14: сумісні видачі 2.5 + 3.25 з партії 12.5, точні GET | TC-REL-QF-API-002 → compatibleConcurrentBatchIssuesBothPersist | Заплановано |
| AC-13: права на створені локації, відмова outsider без зміни складу | TC-REL-QF-API-003 → batchPayloadHonorsCreatedLocationPermissions | Заплановано, суміжна регресія |

Ризик race condition обов'язковий: два snapshot використовують один залишок.
Два різні створені користувачі отримують права лише на створені sender/recipient;
різні сесії прогріваються до CyclicBarrier. Зберігаються клієнтські інтервали,
відповіді та повторний GET. Клієнтське перекриття не доводить перекриття транзакцій БД.
Тест перевіряє API-поведінку двох форм; UI-кліки «макс» у цьому ретесті не виконуються.
Повторні незмінні запуски заради PASS не передбачені.

## Свіжість SUT

| Репозиторій / Forgejo URL | Робоча гілка / HEAD | Отримана і прочитана forgejo/develop | Fetch / checkout |
|---|---|---|---|
| backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 6a785ab31568c4b8fb0a4081110b111df5ad8d89 | Fetch PASS. Дерево має сторонні зміни; checkout не оновлено. Локальна develop: 0 власних / 481 відсутній коміт. |
| frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 16ab0c0f4f1a638f2df694fc5745e5461a208c22 | Fetch PASS. Дерево має сторонні зміни; checkout не оновлено. Локальна develop: 0 власних / 585 відсутніх комітів. |

Читання через git show/git grep отриманих refs. Перевірено RelocationController.send,
RelocationFacade.send, frontend src/api/relocation.ts (batchUuid, amount, isProduced, POST send).
Автотест використовує endpoint enum з generateInvoice=false за запитом користувача;
звичайний frontend викликає той самий send без цього параметра.
Продуктові файли не редагувалися. Ревізія коду не доводить розгортання на dev.

## Зміни тестів

Розширено наявний RelocationBatchQuickFillApiTest без дублювання TC ID.
Конкурентні запити виконують окремі ApiExecutor з різними авторизованими власниками,
а не спільна сесія ADMIN. Уся підготовка даних — ADMIN, локації динамічні.
Assert відхилення вимагає 400/409/412 та змістовну відповідь про залишок;
HTTP 500 залишається FAIL. Обидва успішні результати завжди відстежуються для cleanup.
Клас уже включено в regression.xml, relocations.xml та relocation-batch-quick-fill.xml.

Runner підтримує цільовий -Test без одноразового suite XML; TCM listener у такому
запуску обходиться, тому фактичні результати публікуються окремо з readback.
Suite orphan sweep вимкнений: cleanup стосується лише даних поточного запуску.

## TCM перед запуском

MCP конфігурація має застарілі endpoint: tcm-ai-prod → tcm.lab,
tcm-ai → localhost:8100. Використано AI API точних середовищ, project 1:
production http://tcm.local і stage http://localhost:18100.
AC-14 і два наявні конкурентні кейси оновлено та перевірено повторним читанням;
решту AC збережено. Докази: production-concurrency-readback.md, stage-concurrency-readback.md.

## Фактичний результат

Перший прогін `relocation-max-concurrency-dev-r1`: **2 PASS / 1 FAIL / 0 SKIP**,
configuration failures **0**, `cleanupQuickFill` **PASS**.
FAIL — помилка нового тестового шаблону, а не повторення HTTP 500: корінь
`залишк` не збігався зі словом `залишок`. Виправлено на `залиш`, без зміни
очікуваної бізнес-поведінки або допустимих статусів. Початковий FAIL збережено.

Фактична пара відповідей: **HTTP 400 + HTTP 200**, успішна видача **33893**.
Повідомлення 400: «Операція не може бути виконана, залишок буде менше нуля для …».
Sender **18692**, resource **18766**, batchUuid `970fbb7e-45f0-4965-8c42-47343963e06f`.
Клієнтське перекриття конфліктних запитів: **500.3433 мс**.
GET підтвердив нуль цільової партії та незмінні **12.5** і **3.25**.
Сумісні видачі **33895**, **33896**: два HTTP 200, перекриття **440.4821 мс**;
партія 12.5 стала 6.75, сторонні залишки незмінні. Перевірка прав PASS.

Докази першого прогону: [TestNG](relocation-max-concurrency-dev-r1-testng.md),
[Allure та вкладення](relocation-max-concurrency-dev-r1-allure.md).
Фактичні результати збережено й повторно прочитано:
[production 744](http://tcm.local/test-runs/744),
[stage 416](http://localhost:18100/test-runs/416).

Спроба r2 зупинилась до виконання: наявний compiled runner очікував
`TEST-TestSuite.xml`, тоді як -Dtest створив `TEST-com.erp.tests.functional.relocation.RelocationBatchQuickFillApiTest.xml`.
Runner виправлено для читання наявного `TEST-*.xml`; ERP-запитів r2 не було,
TCM-прогону для нього не створювали. Новий цільовий повтор — r3.

Перший framework-прогін: **193 PASS / 0 FAIL / 0 SKIP**;
`RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` PASS.
Після остаточного виправлення тестового шаблону виконується framework r3.

## Дані про продуктовий фікс

Отриманий backend develop містить **057a20a8d71cb6c526930bcdfb5e108199e78f38**,
CPMA-6677. У `StockLedger.lock` замість каскадного `em.refresh` при зміні
версії використано detach і повторне завантаження StorageItem: коментар пояснює,
що refresh міг звертатися до batch rows, видалених іншою транзакцією.
Додано backend `SendRelocationConcurrencyIT`.
Це пояснення зміни коду; точний серверний stack trace історичного HTTP 500
не перевірявся. Фактичний поточний HTTP 400 — незалежний доказ поведінки dev.

## Остаточний підсумок

**Статус роботи агента: виконано в погодженому scope ретесту дефекту.**
**Стан продукту: HTTP 500 не відтворено; очікування AC-14 у перевірених сценаріях виконані.**
Останні результати трьох API-кейсів: **3 PASS / 0 FAIL / 0 SKIP** за двома окремими
виконаннями. Це звірка останніх статусів, а не новий сукупний прогін.

| AC / перевірка | TC → метод | Фактичний результат | Доказ |
|---|---|---|---|
| AC-14: дві максимальні видачі, контрольована відмова та точне одноразове списання | TC-REL-QF-API-001 → concurrentMaximumCannotDoubleSpendBatch | PASS, dev r3 | [TestNG](relocation-max-concurrency-dev-r3-testng.md), [HTTP і перекриття](relocation-max-concurrency-dev-r3-ae172706-ed27-4db7-9b2f-8cb303351ab6-attachment.txt.md), [GET партій](relocation-max-concurrency-dev-r3-e6981553-0bbe-4398-99db-0dace990555f-attachment.txt.md) |
| AC-14: сумісні конкурентні видачі | TC-REL-QF-API-002 → compatibleConcurrentBatchIssuesBothPersist | PASS, dev r1 | [TestNG](relocation-max-concurrency-dev-r1-testng.md), [Allure та докази](relocation-max-concurrency-dev-r1-allure.md) |
| AC-13, частина про права та ізоляцію | TC-REL-QF-API-003 → batchPayloadHonorsCreatedLocationPermissions | PASS, dev r1 | [TestNG](relocation-max-concurrency-dev-r1-testng.md) |
| Framework та реєстрація runnable класів | RegressionSuiteCompletenessTest + framework suite | 193 PASS / 0 FAIL / 0 SKIP, configuration failures 0, фінальний framework r3 | [Результати framework](relocation-max-concurrency-framework-r3-testng.md) |

У цільовому dev r3 виконано **1 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**.
Дві незалежні сесії отримали **HTTP 400 + HTTP 200**, прийнята видача **33903**.
Клієнтське перекриття **447.3037 мс**. Sender **18697**, resource **18768**;
batchUuid `da16a4b4-e182-4f6e-a60e-fa5e7658828a`: 100 → 0.
Контрольні UUID залишилися **12.5** і **3.25**; загальний залишок **15.75**.
GET успішної видачі підтвердив точний batchUuid і кількість 100.
HTTP 400 містив бізнес-повідомлення про залишок нижче нуля, без Something went wrong.

### Cleanup

Обидва API-виконання: `cleanupQuickFill` **PASS**, без configuration failures.
У фінальному r3 усі п'ять власних локацій **18696–18700** архівовано та перевірено
повторним GET; залишки власних ресурсів **18768**, **18769** очищено,
ресурси деактивовано, успішну видачу завершено. Створених користувачів
деактивовано чинним UserFixture; попереджень про помилки їх cleanup у Maven logs немає.
Доказ: [Receipt cleanup verified](relocation-max-concurrency-dev-r3-14e4bf46-383c-4d69-8427-8dda09e31a33-attachment.txt.md).
Історичні завершені переміщення зберігаються відповідно до чинного fixture.

### TCM і історія

Вимогу, AC-14 та два наявні конкурентні кейси оновлено за бізнес-контрактом;
інші AC збережено. Автоматизація і стабільні TC ID збережені. Окремі фактичні
прогони r1 та r3 імпортовані з ERP environment=dev. Історичний r1 FAIL
через помилку тестового шаблону збережено, останній результат TC-REL-QF-API-001 PASS.

| TCM | Вимога, AC та кейси | Прогони | Перевірка збереженого |
|---|---|---|---|
| Production | [REQ-WMS-001-01-03 / AC-14 / TC-REL-QF-API-001, 002](http://tcm.local/projects/1?feature=17) | [r1: 744](http://tcm.local/test-runs/744), [r3: 745](http://tcm.local/test-runs/745) | [Контракт](production-concurrency-readback.md), [фінальна звірка](production-concurrency-final-readback.md) |
| Stage | [REQ-WMS-001-01-03 / AC-14 / TC-REL-QF-API-001, 002](http://localhost:18100/projects/1?feature=17) | [r1: 416](http://localhost:18100/test-runs/416), [r3: 417](http://localhost:18100/test-runs/417) | [Контракт](stage-concurrency-readback.md), [фінальна звірка](stage-concurrency-final-readback.md) |

### Змінені активи та межі перевірки

[API-тест](../../../../src/test/java/com/erp/tests/functional/relocation/RelocationBatchQuickFillApiTest.java),
[контракт](../../../../docs/REQ-RELOCATION-BATCH-QUICK-FILL.md).
Доповнено runner параметром -Test, виправлено вибір JUnit XML у compiled runner,
додано окремий audit-dir до збору доказів і цільову TCM-синхронізацію ретесту.
Python scripts скомпільовані через py_compile; нові Java-зміни скомпільовані
та перевірені фінальним framework. Maven logs і повні TestNG/Allure залишаються
в `target/relocation-max-concurrency-dev-r1`, `dev-r3`, `framework-r3`.

UI-кліки «макс», AC-10–AC-12 та UI-частина AC-13 у цьому ретесті не виконувалися:
предмет запиту — конкурентний POST та збережений стан. Їхні історичні результати
не видаються за нові перевірки. Окремі маршрути екіпажу/точки, редагування видач
та повна ERP-регресія поза scope; продукт повністю перевіреним не оголошено.
Додаткових продуктових дефектів у виконаному scope не виявлено.
