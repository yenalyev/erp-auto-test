# Повторне складання іншого виробу та інші числа — dev

> Зміна контракту: користувач згодом підтвердив округлення як очікувану поведінку. Оцінка округлення як дефекту в цьому історичному звіті більше не чинна; фактичні результати старого прогону збережено. [Новий контракт і ретест](../resource-viewer-rounding-accepted-r1/report.md).

Запит: перевірити реалізацію, інші числа та реальний ланцюг «виріб → розбір на складові → інший виріб → передача → відстеження складу». Під «розбором» переданого B перевіряється його BOM-декомпозиція у відстеженні; фізичний розбір B після отримання не виконується.

ERP endpoint підтверджено: `https://dev.cukerochka.sbs/server`, UI `https://dev.cukerochka.sbs`. Власні динамічні локації, ADMIN arrange, системна роль tracker для читання; відстежуються точні ID та cleanup.

## Джерела коду

Свіжий fetch успішний для https://forgejo.faita.army/CandyShop/candyshop-backend.git — `forgejo/develop` **41461522cb11667fa744c573a758236cb00ed688** та https://forgejo.faita.army/CandyShop/candyshop-frontend.git — **b90c0cc03f435b5cc2f157b9a776ca33ce32eb76**. Саме ці ревізії прочитані через `git show`.

Backend checkout: `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, 102 локально змінені/untracked entries; frontend checkout: `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, 78 entries. Локальні develop відстають від fetched ref на 489/589 комітів, локальних комітів поза ним немає. Через забруднені дерева checkout не оновлювалися. SUT не редагувався.

[Код із номерами рядків](implementation.md): UI застосовує `Math.round(amount)` для кількості предків ≥1; Excel застосовує `setScale(0, HALF_UP)` для таких самих значень. API розраховує DECIMAL128. Отже, відмінність дробових предків у UI/Excel може бути саме округленням відображення. Воно суперечить підтвердженому користувачем правилу «без округлення до цілого», але не доводить втрату фактичних складових.

`BatchWalk.resolveDisassembled` шукає ту саму складову на першому рівні рецептури початкового виробу; якщо її там немає, використовує невідому партію/fallback. Попередній тест `raw → nestedWhole → новий nestedMiddle → новий nestedLeaf` не зберігав ці складові в початковій рецептурі. Тому попередній висновок про загальну втрату сировини після двох розборів був надто широким; потрібне відокремлення такого перетворення від розбирання виробу на його реальні складові. Історичні FAIL не видаляються й не перетворюються на PASS.

## План і очікування

P виготовлено з 2 raw, Q — з 3 raw. A=3P+2Q, виготовлено 6A з 18P+12Q. Розібрано 6A назад на 18P+12Q. Із цих партій виготовлено 9B за B=2P+Q. Передано B кількостями 2, 4, 3 — лише цілі фізичні одиниці.

| B передано | P у B | Q у B | raw у B | A за формулою max(P/3,Q/2) |
|---|---|---|---|---|
| 2 | 4 | 2 | 14 | 4/3 = 1,33333… |
| 4 | 8 | 4 | 28 | 8/3 = 2,66666… |
| 3 | 6 | 3 | 21 | 2 — цілий контроль |

| AC → TC | Метод | До запуску |
|---|---|---|
| AC-10 → API-012 | differentProductRetainsRecoveredConstituents | Заплановано: точні P/Q/raw для всіх трьох накладних; сторонній target порожній |
| AC-10 → API-013 | alternativeNumbersSeparatePrecisionFromDisplay | Заплановано: точні A та використані P/Q; API допуск 10^-12 |
| AC-09 → API-014 | alternativeNumbersExportKeepsFractions | Заплановано: XLSX A=1,33333 / 2,66667 / 2, усі клітинки перевіряються |
| AC-10 → UI-005 | reassembledProductShowsItsConstituents | Заплановано: UI вибір P/Q й накладних; склад B, суми та реальний XLSX download |
| AC-09 → UI-006 | alternativeNumbersUiKeepsFractions | Заплановано: три пошуки A, порівняння рядка та підсумків; дроби та цілий контроль |

TC IDs мають префікс `TC-RVW-DIS-`. Код розширює наявні класи, що вже зареєстровані в підтримуваному domain suite та regression. Для цього цільового прогону використано дозволений `-Dtest=Class#method`; TCM-публікація виконується окремим явним імпортом фактичних результатів.

Ризик перегонів для читання BOM/експорту відсутній; виробництво — ізольований arrange. Власні snapshots і контрольна накладна перевіряються на незмінність.

## Фактичний підсумок

Робота агента завершена. Основний запитаний сценарій декомпозиції B до відновлених P/Q — **PASS**. API-походження й первинна сировина також PASS. Проблема дробових предків у UI/Excel — підтверджене округлення, а не втрата P/Q.

Новий цільовий прогін `reassembly-r1`: **3 PASS / 2 FAIL / 0 SKIP**, configuration failures — 0; cleanup обох класів PASS. Окремий `reassembly-r2` після виправлення arrange старого тесту: **2 PASS / 0 FAIL / 0 SKIP**, cleanup PASS. [Фінальний framework](framework/results.md): **193 PASS**, RegressionSuiteCompletenessTest PASS. Повні resource-viewer та ERP regression suites не запускалися.

| AC → TC | Метод | Фактичний результат |
|---|---|---|
| AC-10 → API-012 | differentProductRetainsRecoveredConstituents | PASS у r1 і r2: P=4/8/6, Q=2/4/3, raw=14/28/21, правильні B та relocationId, сторонній target порожній |
| AC-10 → API-013 | alternativeNumbersSeparatePrecisionFromDisplay | PASS: A=4/3,8/3,2 з точністю 10^-12; обидві використані складові й точні кількості |
| AC-09 → API-014 | alternativeNumbersExportKeepsFractions | FAIL: Excel 1,33333→1 та 2,66667→3; цілий контроль 2 PASS |
| AC-10 → UI-005 | reassembledProductShowsItsConstituents | PASS: три реальні UI пошуки показують B, P/Q, правильні суми; завантажені XLSX мають точні P/Q |
| AC-09 → UI-006 | alternativeNumbersUiKeepsFractions | FAIL: рядки округлено до 1/3, тоді як підсумки 1,33333/2,66667; контроль 2 PASS |
| AC-07 → API-008 | traceTwoDisassembliesWithNestedParts | PASS у r2 після виправлення лише arrange: raw 12→leaf30→middle6→whole2; зворотні два розбори; whole=1/15, middle=0,2, raw=0,4 і вкладені parts |

### Докази

[Результати нового прогону](reassembly-r1/results.md), [TestNG](reassembly-r1/testng-results.xml), [Allure-відповіді, скріншоти й XLSX](reassembly-r1/evidence.md), [прочитані Excel-клітинки](reassembly-r1/workbook-cells.md). [Ретест виправленого старого сценарію](reassembly-r2/results.md), [його докази](reassembly-r2/evidence.md).

API-клас: [ResourceViewerDisassemblyApiTest](../../../../src/test/java/com/erp/tests/functional/resource_viewer/ResourceViewerDisassemblyApiTest.java). UI-клас: [ResourceViewerDisassemblyUiTest](../../../../src/test/java/com/erp/tests/ui/ResourceViewerDisassemblyUiTest.java). [Fixture](../../../../src/main/java/com/erp/fixtures/ResourceViewerDisassemblyFixture.java).

![B зі складовими P=4 і Q=2](reassembly-r1/cb9c5c48-eebe-4427-ac7d-195b0be5ede6-attachment.png)

![API-підсумок A=2,66667, рядок UI A≈3](reassembly-r1/2cad9d40-1516-46d8-805f-b33961b54045-attachment.png)

## Виправлення попереднього висновку

Попередній API-008 помилково моделював перетворення raw→whole→нові middle/leaf. У первісній рецептурі whole не було відновлюваних middle/leaf. BatchWalk шукає ту саму складову в партіях початкової рецептури, а за її відсутності використовує unknown/fallback. Тому попередній висновок про загальну втрату сировини після двох розборів був хибним для запитаного сценарію реальних складових.

Виправлено **лише підготовку тесту**: спочатку raw→leaf→middle→whole, потім два зворотні розбори. Assert raw=0,4, вкладені кількості та критерій приймання не послаблювалися. API-008 пройшов. Історичні FAIL лишилися у своїх прогонах; його поточний статус у двох TCM — PASS. [Історичний звіт з явним уточненням](../resource-viewer-disassembly-extended-r1/report.md).

## Підтверджені дефекти округлення

1. **UI:** A=3P+2Q розібрати, з відновлених складових зробити B=2P+Q, передати B=2/4/3. За пошуком початкового A API й підсумки дають 1,33333/2,66667/2; рядки UI — 1/3/2. Expected: зберігати дроби до п'яти знаків відповідно до явного уточнення користувача. Actual: Math.round для значень ≥1, як і у свіжому коді. Вплив: рядки не узгоджені з підсумками; кількість предків то занижена, то завищена. Самі P/Q правильні.
2. **Excel:** той самий запит і три накладні. Expected: 1,33333/2,66667/2. Actual числові клітинки: 1/3/2. ResourceViewerFacade.wholeItems виконує setScale(0, HALF_UP) при parts і кількості ≥1. Вплив: дробові еквіваленти початкових виробів втрачаються в експорті. Це не похибка точного API-BOM. Цілий контроль пройшов.

У попередньому випадку 1,5→1 також можлива похибка граничного значення DECIMAL128 перед округленням до цілого. Нові 4/3 та 8/3 не лежать на половинній межі й незалежно підтверджують сам факт примусового округлення до цілих. Додаткової причини втрати складових у поточному реальному сценарії не виявлено.

## Cleanup і межі

Cleanup усіх трьох fixture PASS: завершено 23 власні накладні; архівовано 12 локацій, 33 ресурси та 32 карти. Повторними GET локацій/ресурсів підтверджено active=false; гранти відкликано й користувачів деактивовано. Виробничі факти лишилися в історії ізольованих архівних локацій. Сторонні дані не змінювалися. Manifest та archived-ID докази є в evidence.md кожного прогону.

AC-10 перевірено на трьох інших кількостях, з двома справжніми відновленими складовими, новим виробом, передачею, API/UI/Excel. AC-07 ретест пройшов після виправлення помилки тесту. AC-09 залишається FAIL у відображенні предків. Довільна глибина, цикли та фізичний розбір B після отримання не входили до цього прогону. SUT не редагувався.

## TCM

Оновлено наявну REQ-RVW-DIS: 10 AC та 20 ACTIVE автоматизованих кейсів. Додано п'ять кейсів нового flow, уточнено опис виправленого API-008; джерело очікувань збережено. В обох TCM останні статуси: 16 PASS / 4 FAIL — дві старі й дві нові перевірки округлення. Це чотири червоні тести двох видів проблеми, не чотири незалежні продуктові дефекти.

- Production: [REQ/AC](http://tcm.local/features/243), [новий прогін 805](http://tcm.local/test-runs/805), [ретест 806](http://tcm.local/test-runs/806), [фінальне повторне читання](tcm-ai-prod-final.md).
- Stage: [REQ/AC](http://localhost:18100/features/176), [новий прогін 477](http://localhost:18100/test-runs/477), [ретест 478](http://localhost:18100/test-runs/478), [фінальне повторне читання](tcm-ai-final.md).

Перший production import відбувся до завершення створення нових UI-кейсів. Повторний імпорт із тим самим remoteRunId доповнив той самий run 805; остаточно перевірено рівно п'ять потрібних items та фактичні статуси. Дублі не створено. Поточну документацію й опис виправлення API-008 повторно прочитано після збереження.


| Кейс | Production | Stage | Останній результат |
|---|---|---|---|
| TC-RVW-DIS-API-008 | [TC 3099](http://tcm.local/test-cases/3099) | [TC 2044](http://localhost:18100/test-cases/2044) | PASS |
| TC-RVW-DIS-API-012 | [TC 3105](http://tcm.local/test-cases/3105) | [TC 2050](http://localhost:18100/test-cases/2050) | PASS |
| TC-RVW-DIS-API-013 | [TC 3106](http://tcm.local/test-cases/3106) | [TC 2051](http://localhost:18100/test-cases/2051) | PASS |
| TC-RVW-DIS-API-014 | [TC 3107](http://tcm.local/test-cases/3107) | [TC 2052](http://localhost:18100/test-cases/2052) | FAIL |
| TC-RVW-DIS-UI-005 | [TC 3108](http://tcm.local/test-cases/3108) | [TC 2053](http://localhost:18100/test-cases/2053) | PASS |
| TC-RVW-DIS-UI-006 | [TC 3109](http://tcm.local/test-cases/3109) | [TC 2054](http://localhost:18100/test-cases/2054) | FAIL |
