# Погоджене округлення Resource Viewer

Остання явна домовленість користувача: «округлення — це очікувана поведінка так і залишаємо». Вона замінює попередню вимогу не округлювати дроби до цілих. Код продукту не змінювався.

## Контракт і план

API й підсумки зберігають точні частки. Для предків із parts UI округлює кількості ≥1 через Math.round до цілого, Excel — HALF_UP до цілого; кількості <1 мають до п'яти десяткових знаків. Звичайні складові без parts не підлягають цьому правилу. Excel працює з фактичним збереженим DECIMAL128 без подвійного округлення на половинній межі.

AC-09 → TC-RVW-DIS-API-011 (`exportRoundsAncestorAmounts`), API-014 (`alternativeNumbersExportUsesAcceptedRounding`), UI-003 (`fractionalWholeAmountsUseAcceptedRounding`), UI-006 (`alternativeNumbersUiUsesAcceptedRounding`). До запуску: заплановано.

План: порівняти 1/15, 1/3 та near-1,5 у Excel; UI 1/3→0,33333 і 1,5→2, вкладене 4,5→5; матриця 4/3→1, 8/3→3, 2→2 в UI та Excel. API/підсумки, точні накладні, частини та stock isolation лишаються під контролем.

ERP dev: `https://dev.cukerochka.sbs/server`, UI `https://dev.cukerochka.sbs`; endpoint перевірено фактичним runner. Тести використовують власні локації/ресурси й системну роль tracker; cleanup після класів. Ризику конкурентної мутації у фічі читання немає.

Підтримуваний suite `resource-viewer-disassembly`; цільове виконання через `-Dtest=Class#method`, тому TCM імпорт виконується окремо. Історичні FAIL не переписуються. Framework suite та RegressionSuiteCompletenessTest — обов'язкова перевірка тестового коду.

## Фактичний результат

Робота агента завершена в погодженому обсязі. Округлення є очікуваною поведінкою, а не продуктовим дефектом. Продуктовий код залишено чинним. Поточні результати чотирьох оновлених перевірок: **4 PASS / 0 FAIL / 0 SKIP** за останнім виконанням кожного кейсу.

| AC → TC | Метод | Доказ і останній результат |
|---|---|---|
| AC-09 → API-011 | exportRoundsAncestorAmounts | PASS у r2: Excel для предків <1 зберігає п'ять знаків; для ≥1 застосовує HALF_UP до фактичного API BigDecimal, без подвійного округлення; вкладені частини й точні накладні збережені |
| AC-09 → API-014 | alternativeNumbersExportUsesAcceptedRounding | PASS у r1: Excel 4/3→1, 8/3→3, 2→2; stock isolation |
| AC-09 → UI-003 | fractionalWholeAmountsUseAcceptedRounding | PASS у r1: рядок 1/3→0,33333; рядок 1,5→2, підсумок 1,5; вкладений рядок 4,5→5 |
| AC-09 → UI-006 | alternativeNumbersUiUsesAcceptedRounding | PASS у r1: рядки 1/3/2 при точних підсумках 1,33333/2,66667/2; усі три стани збережено |

TC IDs мають префікс `TC-RVW-DIS-`. Оновлено ті самі runnable методи в існуючих класах, стабільні automation IDs збережено. Розрахунок API та перевірки фактичних складових не послаблювалися. Нових класів або допоміжних функцій відображення не додано.

## Історія та перевірка тестового коду

- `rounding-accepted-r1`: фактично 3 PASS / 1 FAIL / 0 SKIP, configuration failures — 0. FAIL API-011 був помилкою тестового JSON-парсера: він перетворював точний DECIMAL128 біля 1,5 на float 1,5 до перевірки Excel. Cleanup обох класів PASS.
- Виправлено тільки читання числа в цьому assert на `JsonPathConfig.NumberReturnType.BIG_DECIMAL`. `rounding-accepted-r2`: 1 PASS / 0 FAIL / 0 SKIP, cleanup PASS. Не було повторного незмінного збою чи зміни продукту заради PASS.
- [Фінальний framework](framework/results.md): 193 PASS / 0 FAIL / 0 SKIP; RegressionSuiteCompletenessTest PASS.

[Перший прогін](rounding-accepted-r1/results.md), [TestNG](rounding-accepted-r1/testng-results.xml), [скріншоти, API та XLSX](rounding-accepted-r1/evidence.md). [Ретест BigDecimal](rounding-accepted-r2/results.md), [його докази](rounding-accepted-r2/evidence.md).

Cleanup усіх трьох fixture підтверджено: власні накладні завершені, залишки очищені, локації й ресурси архівовані та перевірені повторним GET active=false, карти архівовані, гранти відкликані й тестові користувачі деактивовані. Виробничі факти лишаються в історії ізольованих архівних локацій. Докази — manifest та archived-ID attachments відповідних прогонів.

## Документація та TCM

[Чинна вимога](../../../REQ-RVW-DIS.md) й README оновлені: округлення позначено як погоджену функціональність. У попередніх звітах додано явне повідомлення про зміну контракту; їхні фактичні FAIL та прогони не переписані. Новий PASS підтверджений тільки новим фактичним виконанням.

У production та stage TCM оновлено AC-09 і чотири наявні кейси: назви, описи методів, кроки й очікування. REQ/AC/TC ID та automation IDs збережені. [Production контракт](tcm-ai-prod-contract-readback.md), [stage контракт](tcm-ai-contract-readback.md).

Production: [REQ/AC](http://tcm.local/features/243), [перший прогін](rounding-accepted-r1/tcm-ai-prod-run.md), [ретест](rounding-accepted-r2/tcm-ai-prod-run.md), [фінальні статуси](tcm-ai-prod-final.md).
Stage: [REQ/AC](http://localhost:18100/features/176), [перший прогін](rounding-accepted-r1/tcm-ai-run.md), [ретест](rounding-accepted-r2/tcm-ai-run.md), [фінальні статуси](tcm-ai-final.md).

Фінальне повторне читання перевіряє збіг збереженої документації та останні статуси всіх 20 кейсів. Це історія останніх результатів різних прогонів; у поточному виклику повторно виконувалися лише чотири зачеплені округленням кейси, а не повний feature/ERP regression suite.


Перевірені TCM прогони: production [813](http://tcm.local/test-runs/813) і [814](http://tcm.local/test-runs/814); stage [485](http://localhost:18100/test-runs/485) і [486](http://localhost:18100/test-runs/486). Остаточний readback обох TCM: 20 останніх статусів PASS.
