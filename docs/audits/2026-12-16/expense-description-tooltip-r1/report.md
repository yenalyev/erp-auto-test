# Списання витрат — tooltip повного опису

Роботу завершено. AC-11 перевірено на **dev**: **3 PASS / 0 FAIL / 0 SKIP**.
Суміжний сценарій TC-EXP-UI-004 залишається **FAIL** через раніше відсутній пошук
опису на МШП. Продуктовий дефект tooltip у фінальному прогоні не відтворився.

ERP: `https://dev.cukerochka.sbs`; backend `https://dev.cukerochka.sbs/server`.
Фактичні URL підтверджено конфігурацією runner та запитами виконаного suite.
Production ERP не тестувався. Дата: 16.12.2026, Europe/Kyiv.

## AC → TC → метод → результат і доказ

Вимога: [REQ-WMS-EXPENSE / AC-11](../../../REQ-WMS-EXPENSE.md).
Автотести: [ExpenseWriteOffUiTest](../../../../src/test/java/com/erp/tests/ui/ExpenseWriteOffUiTest.java).

| AC | TC | Метод | Фактичне покриття | Результат і доказ r4 |
|---|---|---|---|---|
| AC-11 | TC-EXP-UI-007 | fullDescriptionTooltip | Реальне скорочення комірки; повний український багаторядковий текст, спецсимволи і кінцевий рядок; закриття; незмінність GET, партій і контрольного складу | PASS; [tooltip](expense-tooltip-dev-20261216-r4/092f2a42-1309-410e-a87a-dc20d900518d-attachment.png) |
| AC-11 | TC-EXP-UI-008 | shortDescriptionTooltipAndRowIsolation | Короткий текст; перший → другий → перший запис; точні незалежні описи; закриття; незмінність обох записів і залишків | PASS; [tooltip](expense-tooltip-dev-20261216-r4/927cbc34-ef84-42d5-a789-7e5f43395b89-attachment.png) |
| AC-11 | TC-EXP-UI-009 | editedDescriptionTooltip | Реальне UI-редагування лише опису; PUT 200, повторний GET; повторне відкриття журналу; актуальний повний tooltip і закриття; незмінність складу | PASS; [tooltip](expense-tooltip-dev-20261216-r4/445725ba-7c2d-4ef2-8c63-7e012ff80daa-attachment.png) |

Усі релевантні аспекти AC-11 виконано. Порожній опис не готувався: він невалідний
за чинним AC-02. Нових прав tooltip не додає; суміжні API/UI заборони доступу
пройшли в r1. Повна ERP-регресія поза обсягом зміни відображення.

Tooltip читає дані й не має власного ризику перегонів. Наявні конкурентні сценарії
списань TC-EXP-API-006/007 також пройшли в r1; вони перевіряють клієнтське
перекриття запитів, без доведення перекриття транзакцій БД.

## Прогони та перевірки тестового коду

| Виконання | Обсяг | PASS / FAIL / SKIP | Configuration failures |
|---|---|---|---|
| r1 | Підтримуваний suite expense-write-off, усі 16 методів | 12 / 4 / 0 | 0 |
| r2 | Три tooltip-методи, діагностика | 0 / 3 / 0 | 0 |
| r3 | Три tooltip-методи та суміжний фільтр/Excel | 0 / 4 / 0 | 0 |
| r4 | Остаточні три tooltip-методи та суміжний фільтр/Excel | 3 / 1 / 0 | 0 |
| framework r4 | Усі перевірки фреймворку | 193 / 0 / 0 | 0 |

Фінальний стан покритих 16 кейсів: **15 PASS, 1 FAIL** за їх останніми виконаннями;
це сукупність r1 і r4, а не один прогін на 16 методів. Із r1 залишаються 7 API PASS
і 5 UI PASS, r4 дає 3 tooltip PASS і повторний FAIL МШП. Решта 12 методів
свідомо не повторювалася у цільовому r4; їх реалізацію не змінено.

r1 виконувався підтримуваним runner з suite expense-write-off. Цільові r2/r3/r4
виконані тим самим runner через -Dtest; XML listeners у цих запусках не завантажуються.
Автоматична публікація вимкнена; фактичні результати імпортовано до двох TCM через API.
Тимчасових suite XML не створено. Клас уже включено до expense-write-off.xml,
ui.xml і regression.xml.

RegressionSuiteCompletenessTest — PASS у фінальному [framework r4](framework-r4/testng-results.xml).
Попередні framework r1/r2/r3 теж мали 193 PASS. Компіляція Java 21 успішна;
Python-скрипти пройшли py_compile. Очікування повного тексту та закриття не послаблювалися.

У r1 зафіксовано невидимість tooltip; точну причину саме цього початкового спостереження
окремо не доведено. У r2 повний текст уже збігався з очікуваним, але тест падав
на невдалому локаторі заголовка при відведенні курсора. У r3 одиничний стрибок
курсорa не завершував pointer transit Radix. Локально прочитана реалізація
@radix-ui/react-tooltip створює grace area на pointerleave й закриває popup за
наступним pointermove поза нею. Фінальна взаємодія виконує плавний реальний рух миші
в 10 кроків до опису й назад; очікує завершення запиту фільтра перед наведенням.
Після цих виправлень тесту r4 пройшов усі перевірки tooltip. Історію FAIL збережено;
первинний збій не оголошується доведеним продуктовим дефектом.

## Підтверджений суміжний дефект

**Назва:** На вкладці «Списання МШП» немає пошуку за описом.

1. Увійти користувачем із доступом до списань.
2. Відкрити «Списання» → «Списання МШП».
3. Знайти поле «Пошук за описом».

Expected: поле доступне за чинним REQ-WMS-EXPENSE / AC-07.
Actual: поле відсутнє; TC-EXP-UI-004 FAIL у r1, r3 і r4 після завершеної навігації.
Вплив: неможливо відфільтрувати МШП за описом. Фільтри й вміст Excel списання витрат
в цьому ж сценарії проходять до кроку МШП. [Скриншоти та TestNG](evidence-index.md).
Продуктовий код не змінювався; зовнішнього issue не створено.

## Cleanup

У всіх чотирьох ERP-прогонах cleanupExpense — PASS; configuration failures — 0.
П'ять фікстур використовували 15 динамічних локацій і 10 ресурсів; підготовка через ADMIN,
без OWNER_1 або фіксованих ID локацій. Fixture перевіряє GET 404 видалених списань,
повернення залишків, видалення власних отримань, очищення нульових рядків та повторний
GET active=false після архівації кожної власної локації й ресурсу.
Фінальні маніфести мають порожні operations і receives.
[Підсумкова перевірка cleanup](cleanup-all-runs-verified.json).

## TCM

Використано фактичні AI API: production `http://tcm.local`, stage `http://localhost:18100`,
project 1. Налаштовані MCP адреси були застарілими (tcm.lab / localhost:8100), тому
ними не підміняли погоджені середовища.

- Вимога: [production REQ-WMS-EXPENSE](http://tcm.local/projects/1?feature=229), [stage REQ-WMS-EXPENSE](http://localhost:18100/projects/1?feature=141). Додано AC-11, документацію доповнено окремим розділом без перезапису попередніх домовленостей.
- Кейси: [production UI-007](http://tcm.local/test-cases/by-test-id/TC-EXP-UI-007), [UI-008](http://tcm.local/test-cases/by-test-id/TC-EXP-UI-008), [UI-009](http://tcm.local/test-cases/by-test-id/TC-EXP-UI-009); [stage UI-007](http://localhost:18100/test-cases/by-test-id/TC-EXP-UI-007), [UI-008](http://localhost:18100/test-cases/by-test-id/TC-EXP-UI-008), [UI-009](http://localhost:18100/test-cases/by-test-id/TC-EXP-UI-009). ACTIVE, automation=true, AC-11 і uiAutomationIds перевірено GET.
- У production бракувало 12 існуючих регресійних кейсів: додано зі сталими ID за наявними вимогами та runnable автотестами; чинні записи не дублювалися.
- Історія r1/r2/r3/r4: production [640](http://tcm.local/test-runs/640), [641](http://tcm.local/test-runs/641), [642](http://tcm.local/test-runs/642), [643](http://tcm.local/test-runs/643); stage [318](http://localhost:18100/test-runs/318), [319](http://localhost:18100/test-runs/319), [320](http://localhost:18100/test-runs/320), [321](http://localhost:18100/test-runs/321).
- Кожен прогін повторно прочитано: ERP environment=dev, точні фактичні статуси, без пропущених прив'язок і дублювання remoteRunId. Фінальний r4 — 3 PASS / 1 FAIL в обох TCM.

Машинні readback і результати збережено поруч зі звітом; [індекс доказів](evidence-index.md)
містить скриншоти кожного виконання. TestNG XML і маніфести лежать у підкаталогах прогонів.

## Ревізії SUT

Обидва fetch Forgejo успішні. Робочі дерева містять сторонні зміни, тому checkout
і fast-forward не виконувалися. Локальні develop не мають комітів поза Forgejo,
відставання backend 464, frontend 571. Читання — через git show forgejo/develop.

| SUT | Forgejo URL | Робоча гілка / HEAD | Отриманий і прочитаний SHA |
|---|---|---|---|
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | c81ebdd93f574d3ef46a4e7b40e164648de0fa8d |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | edca5f01d3c5f39cca6722cb7b4ddf1ddb938681 |

Прочитано ExpenseWriteOffListPage.tsx, ui/tooltip.tsx, ExpenseWriteOffController.java,
ExpenseWriteOffRequest.java. У Forgejo tooltip уже реалізований; розгортання перевіряється
лише фактичним UI-прогоном. Дані ізольовані через ExpenseWriteOffFixture: ADMIN,
динамічні A/B/постачальник, власні ресурси та операції; cleanup з повторним GET.
