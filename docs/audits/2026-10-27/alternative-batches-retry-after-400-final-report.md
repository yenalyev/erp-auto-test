# Повторне відкриття форми після 400 — 27.10.2026

ERP dev: **1 PASS / 0 FAIL / 0 SKIP**, configuration failures 0, BUILD SUCCESS. Розширено наявний TC-PROD-ALT-DAY-UI-004. Framework після зміни: **130 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest — PASS.

[Фактичний прогін, TestNG XML і всі докази](alternative-batches-dev-20261027-retry-after-400.md), [framework та XML](alternative-batches-retry-after-400-framework.md).

## Фактичний UI-шлях

1. Дві форми отримали автоматичний номер `27.10.2026-6193-1`, обрано A/A і B/A. Підтверджене перекриття оригінальних browser POST; A/A збережено з 200, B/A отримало запланований 400 з видимим поясненням.
2. У вкладці B/A натиснуто «Скасувати», а з журналу — «Виготовлення». Для тієї самої дати, продукту й техкарти знову обрано B/A. Форма сама запропонувала **27.10.2026-6193-2**; номер вручну не вводився.
3. Відкриття форми та вибір альтернативи не змінили запаси. Повторний UI Save отримав **200**. Послідовність відповідей цієї вкладки — **400 → 200**, без зайвого POST.
4. GET підтвердив два різні productionId: **16235** і **16236**, дві різні партії кількістю 1. Перший запис незмінний. Інспектор під ADMIN показав власні рецепти й вихідні сировинні партії обох записів.

[Повторно відкрита форма з новим номером](alternative-batches-dev-20261027-retry-after-400-evidence/3a19db29-d936-4fb8-b0ad-eb3ba7d79c16-attachment.png), [успішний повтор у журналі](alternative-batches-dev-20261027-retry-after-400-evidence/73566f01-f21c-4862-a073-8227832473ed-attachment.png), [snapshot до/після та productionId](alternative-batches-dev-20261027-retry-after-400-evidence/8c01de22-e6a3-49ce-a28d-2b1ae880d0c1-attachment.txt).

## Відсутність подвійного списання

Після 400 залишки відповідали лише A/A. Після повторного успішного збереження вони відповідали точно одному A/A та одному B/A:

- Фіксований компонент: 100 → 98, сумарне списання 2.
- Перша група A: 100 → 98; B: 100 → 97.5, списання 2 та 2.5 відповідно.
- Друга група A: 100 → 97, списання 3; невибраний B залишився 100.
- Готовий продукт: 0 → 2; у кожній партії по 1. Журнал: 0 → 1 після перегонів → 2 після успішного повтору.

Точні дельти перевірено для всіх шести ресурсів на кожному етапі; контрольна локація незмінна. Подвійного списання або запису через 400 немає.

## Автотест, cleanup і TCM

[UI-автотест](../../../src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java) тепер продовжує сценарій перегонів до повторного успішного збереження. [Page Object](../../../src/main/java/com/erp/pages/ProductionCreateFormPage.java) має дію «Скасувати»; повторне відкриття виконується кнопкою журналу. Клас уже включений у feature/production/ui/regression suites. [Вимога й кейс](../../REQ-MFG-002-03-alternative-batches.md) та TCM-manifest оновлені.

Усі успішні відповіді відстежено до бізнес-assert. Створені production і отримання видалено, власні складські рядки прибрано, локації архівовано з повторним GET, ресурси й користувач деактивовані; configuration failures 0. [Cleanup PASS](alternative-batches-dev-20261027-retry-after-400-evidence/928d614b-b5f7-4123-b32c-63cb3e4662bd-attachment.txt). Захищена остання зміна залишилася на архівованій тестовій локації.

Оновлено REQ-MFG-002-03, AC-04 і TC-PROD-ALT-DAY-UI-004; додано кроки повторного відкриття й очікування 200 з новою партією. Попередню домовленість про запланований 400 збережено. Фактичний результат записано окремими прогонами зі збереженням історії:

- Production: [вимога та кейси](http://tcm.lab/projects/1?feature=118), [прогін 224 — dev, COMPLETED, 1 PASS](http://tcm.lab/test-runs/224), [read-back](alternative-batches-retry-after-400-prod-verification.md).
- Local: [вимога та кейси](http://localhost:18100/projects/1?feature=118), [прогін 285 — dev, COMPLETED, 1 PASS](http://localhost:18100/test-runs/285), [read-back](alternative-batches-retry-after-400-local-verification.md).

Відтворення: `mvn -o test -Denv=dev -Dtest=ProductionAlternativeBatchUiTest#twoOpenFormsSaveDifferentRecipesConcurrently -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsuite.artifact.sweep=false -Duse.database=false`. Потрібен мережевий доступ до dev та loopback для framework mock-серверів.

Межа перевірки: один контрольований UI-раунд і один повтор у вкладці, що отримала 400. Внутрішні транзакції БД та навантаження не вимірювалися. Нових продуктових дефектів у цьому сценарії не виявлено.
