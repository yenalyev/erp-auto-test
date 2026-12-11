# Залишки — ретест з алертами лише в дефолтному сортуванні

Дата: 2026-12-08, Europe/Kyiv. ERP dev: `https://dev.cukerochka.sbs`; API `https://dev.cukerochka.sbs/server`.

## Погоджений контракт

Уточнення користувача: «при дефолтному сортування - так, при кастомному - ні».

- Дефолт: «0 / відсутній» → «менше норми» → звичайні ресурси; A–Z усередині груп.
- Кастомне «Ресурс» ASC/DESC або «Всього» ASC/DESC: увесь список, без пріоритету алертів.
- Перший клік «Всього»: DESC.

Попередній INV-SORT-01 **відкликано**: пріоритет алерту в дефолті є очікуваною поведінкою. [Історія попереднього прогону](../inventory-sorting-r1/report.md) збережена; вона не є поточною оцінкою.

## Результати та покриття AC → TC → автотест

- **PASS** — AC-15 → TC-INV-SORT-UI-001 → `defaultResourceAscending`: B=0/Y=0 з алертами, N=4/Z=10 нижче порога 20, A=2.5/M=100 без алертів; фактично B/Y/N/Z/A/M та відповідні бейджі. Нулі видимі при showZeroStock=false. [Екран](TC-INV-SORT-UI-001-0.png).
- **PASS** — AC-14 → TC-INV-SORT-UI-002 → `resourceBothDirections`: ASC A/B/M/N/Y/Z, DESC Z/Y/N/M/B/A; алерти не підняті вгору. [ASC](TC-INV-SORT-UI-002-0.png), [DESC](TC-INV-SORT-UI-002-1.png).
- **FAIL** — AC-16 → TC-INV-SORT-UI-003 → `firstTotalClickDescending`: очікувався один клік total,desc і 100/10/4/2.5/0/0; фактично total,asc і зворотний порядок. [Екран](TC-INV-SORT-UI-003-0.png), [запит/відповідь](TC-INV-SORT-UI-003-request-2.md).
- **PASS** — AC-14 → TC-INV-SORT-UI-004 → `totalBothDirectionsAndSearch`: ASC 0/0/2.5/4/10/100, DESC навпаки, пошук M=100 і повернення всіх рядків після очищення; контрольний Z=99 незмінний. [ASC](TC-INV-SORT-UI-004-0.png), [DESC](TC-INV-SORT-UI-004-1.png), [пошук](TC-INV-SORT-UI-004-2.png), [очищення](TC-INV-SORT-UI-004-3.png).

Порядок двох рівних нулів при сортуванні кількості не задано — перевіряються значення і повний набір ресурсів. У дефолті дві нульові й дві низькі позиції перевіряють A–Z усередині груп.

Фактичний `inventory-sorting-alerts-dev-20261208-r4`: **3 PASS / 1 FAIL / 0 SKIP**; configuration failures — **0**. Усі три AC виконано в описаному scope: AC-14/15 пройшли, AC-16 не пройшов.

Framework на остаточних скомпільованих класах: **191 PASS / 0 FAIL / 0 SKIP**; `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [Доказ](framework-evidence.md), [TestNG](framework-testng.xml).

`cleanupSorting` — **PASS**: власні алерти видалено і перевірено відсутність GET; створені залишки обнулені; чотири локації та шість ресурсів архівовані з повторними GET `active=false`. Усі перевірки target/control до cleanup пройшли. [Конфігурації, cleanup і повідомлення FAIL](execution-evidence.md), [TestNG](sorting-testng.xml), [індекс скріншотів/запитів](evidence-index.md). Вихідні Allure JSON/PNG — `target/inventory-sorting-alerts-dev-20261208-r4/allure-results`.

## Єдиний підтверджений дефект — INV-SORT-02

Назва: перший клік «Всього» сортує ASC замість DESC. Вплив: перше сортування показує найменші залишки замість найбільших; Major.

Кроки:

1. Як ADMIN відкрити «Залишки» ізольованої локації з A=2.5, M=100, N=4, Z=10, B=0, Y=0; N/Z мають алерти нижче норми, B/Y — нульові алерти.
2. Натиснути «Всього» рівно один раз.

Очікується: `sort=total,desc`; 100 → 10 → 4 → 2.5 → 0 → 0, без пріоритету алертів.

Фактично: `sort=total,asc`; **0 → 0 → 2.5 → 4 → 10 → 100**. Підтверджено і запитом, і видимими значеннями. Target цього прогону 15770, control 15771; дані вже прибрано. [Доказ](TC-INV-SORT-UI-003-request-2.md).

Незмінний продуктовий збій повторно не проганявся після встановлення причини. INV-SORT-01 попереднього контракту не є дефектом; історичні FAIL не переписані.

## Активи та межі

[Контракт](../../../REQ-WMS-007-sorting.md), [тести](../../../../src/test/java/com/erp/tests/ui/InventorySortingUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/InventorySortingFixture.java), [suite](../../../../src/test/resources/suites/inventory-sorting.xml), [runner](../../../../scripts/run_inventory_sorting_dev.ps1), [TCM sync](../../../../scripts/sync_tcm_inventory_sorting.py).

ADMIN, власні root/target/control/supplier і шість ресурсів; supplier ID задається явно. Cleanup видаляє власні алерти, прибирає залишки, архівує локації й ресурси та перевіряє повторними GET. Масовий sweep вимкнений. Перегони не застосовуються: сортування є читанням.

Рольова матриця, усі локації, UI-пагінація на великому наборі, повна локалізована абетка і всі види локацій не перевірялися цим ретестом. Leaf/parent-регресія попереднього прогону мала 4 PASS; новий прогін перевірив змінені сценарії сортування та пошуку. Framework і повнота regression suite перевірені на остаточному коді.

Продуктовий код не змінюється. У межах цього завдання Forgejo раніше успішно fetch; SUT dirty checkout не оновлювався, читано лише refs. [URL, гілки, HEAD, отримані/прочитані SHA та причини](../inventory-sorting-r1/sut-revisions.md). Ревізія розгорнутого dev окремо не підтверджена.

## TCM та завершення

Оновлено існуючі AC-14–16 і TC-INV-SORT-UI-001–004 зі збереженням стабільних ID, automation та зв'язків. У REQ-ALERT/AC-03 і TC-UI-ALERT-002 уточнено, що підняття алертів стосується дефолтного перегляду; legacy API-кейс TC-ALERT-003 не змінювався. Існуючий UI-тест алертів отримав узгоджений опис без зміни assert; окремо він у цьому ретесті не виконувався, потрібний сценарій перевірено TC-INV-SORT-UI-001.

- Вимоги й кейси: [production REQ-WMS-007](http://tcm.local/features/62), [stage REQ-WMS-007](http://localhost:18100/features/62). Конкретні кейси: production [001](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-001), [002](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-002), [003](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-003), [004](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-004); stage [001](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-001), [002](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-002), [003](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-003), [004](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-004).
- Нові прогони уточненого контракту: [production 535](http://tcm.local/test-runs/535), [stage 237](http://localhost:18100/test-runs/237); ERP environment=dev, 3 PASS / 1 FAIL. Історичні прогони збережено.
- Контракти й усі поля кейсів перевірено повторними GET: [production](production-contract-verified.md), [stage](stage-contract-verified.md); уточнення старої вимоги алертів: [production](production-alert-default-verified.md), [stage](stage-alert-default-verified.md).
- Нові результати та актуальні executionStatus кейсів звірені GET: [production](inventory-sorting-alerts-dev-20261208-r4-production-run-verified.md), [stage](inventory-sorting-alerts-dev-20261208-r4-stage-run-verified.md).

**Статус роботи агента: завершено, виявлено один дефект.** Стан продукту: дефолт та кастомне сортування з урахуванням погодженого впливу алертів пройшли; вимога першого кліку «Всього» DESC не виконана. Cleanup і синхронізація обох TCM завершені та перевірені. Незавершених блокувань немає.
