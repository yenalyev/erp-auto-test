# Багаторазовий розбір, змішані партії та дроби — dev

> Зміна контракту: користувач згодом підтвердив округлення як очікувану поведінку. Оцінка округлення як дефекту в цьому історичному звіті більше не чинна; фактичні результати старого прогону збережено. [Новий контракт і ретест](../resource-viewer-rounding-accepted-r1/report.md).

> Уточнення: попередній висновок про загальну втрату сировини був помилкою arrange. Виправлений API-008 з незмінним raw=0,4 пройшов. Див. [новий звіт і ретест](../resource-viewer-reassembly-r1/report.md). Історичні результати нижче збережено.

Робота агента завершена: тести й документація розширені, прогони виконані, докази збережені, cleanup підтверджений, обидва TCM синхронізовані. Стан продукту: **виявлено три дефекти**, фіча не має повного PASS.

Підтримуваний suite `resource-viewer-disassembly`: **12 PASS / 3 FAIL / 0 SKIP**, configuration failures — 0. Окремий ретест виправленого за погодженим контрактом XLSX assert: **0 PASS / 1 FAIL / 0 SKIP** — збережений продуктовий дефект втрати 0,5. Поточний стан 15 кейсів у кожному TCM: **12 PASS / 3 FAIL**. Framework final: **193 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest — PASS.

ERP: dev, `https://dev.cukerochka.sbs/server`; UI `https://dev.cukerochka.sbs`. Endpoint звірено з конфігурацією й фактичними запитами runner. Production ERP не тестувався.

## Погоджені очікування

Користувач включив багаторазовий розбір, змішані партії та дробові округлення. Уточнення: «Показувати дроби без округлення до цілого». Окремо для Excel: «До 5 знаків у Excel прийнятно». Тому 1/15 → 0,06667 є коректним Excel-відображенням, але 1,5 → 1 або 2 — дефект. API перевіряється з допуском 10^-12.

[REQ-RVW-DIS](../../../REQ-RVW-DIS.md): дев'ять AC, 15 ACTIVE автоматизованих кейсів. Історичний [початковий звіт](../resource-viewer-disassembly-r1/report.md) збережений.

## Джерела SUT

Обидва fetch Forgejo у цій спробі завершилися Authentication failed (credentials incorrect/expired); свіжість коду цього разу не підтверджено. URL backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git; frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git. Читалися попередньо отримані `forgejo/develop`: backend `fd207a5f7134a607eccdc8442c3c9552c9264094`, frontend `4b2dbcc4712361db80da59e513691b5a934f024f`.

Checkout backend `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; frontend `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Дерева мають локальні зміни (102 та 78 entries), не змінювалися; develop відстає від збереженого ref на 486/587 комітів, локальних комітів поза ref немає. SUT не редагувався.

## AC → TC → метод → фактичний результат

[Suite TestNG](ext-r1/testng-results.xml), [suite results](ext-r1/results.md), [suite API/скріншоти/XLSX](ext-r1/evidence.md). [Ретест XLSX](ext-r2/results.md), [його докази](ext-r2/evidence.md), [значення клітинок](ext-r2/workbook-cells.md). Методи містяться в наявних класах: [API](../../../../src/test/java/com/erp/tests/functional/resource_viewer/ResourceViewerDisassemblyApiTest.java), [UI](../../../../src/test/java/com/erp/tests/ui/ResourceViewerDisassemblyUiTest.java); [fixture](../../../../src/main/java/com/erp/fixtures/ResourceViewerDisassemblyFixture.java).

| AC | TC | Метод | Фактичний результат |
|---|---|---|---|
| AC-01/02 | API-001 | recoveredPartsRemainTrackableAndIsolated | PASS: recovered=2 → ordinary=1 → recovered=2 |
| AC-02 | API-002 | unrelatedTargetDoesNotLeakRecoveredParts | PASS: сторонній target порожній; replay та ізоляція |
| AC-03 | API-003 | exportContainsRecoveredComponentAndExactAmount | PASS: базова накладна/ресурс/кількість=2 у XLSX |
| AC-04 | API-004 | anonymousCannotReadRecoveredComponent | PASS: анонімний журнал та export заборонені |
| AC-05 | API-005 | rawMaterialsSurviveDisassemblyAndReuse | PASS: один розбір та повторне виробництво, raw=4/2/2/4 |
| AC-05 | API-006 | originalItemIsFoundThroughRecoveredAndReusedParts | PASS: початковий whole=2/1, ordinary без предка |
| AC-06 | API-007 | ancestryTotalsStayExactAcrossPagesAndPaths | PASS: дві сторінки, raw sum=6, whole sum=3 |
| AC-07 | API-008 | traceTwoDisassembliesWithNestedParts | **FAIL**: whole=1/15 і middle=0,2 та вкладені parts правильні; первинний raw очікується 0,4, отримано 0 і порожній журнал |
| AC-08 | API-009 | mixedBatchesKeepOnlyTheirOwnAncestry | PASS: змішана передача й виробництво whole=1/raw=4; matched amount=1, itemAmount=2; ordinary не набуває предка |
| AC-09 | API-010 | fractionalAmountsRemainPreciseInRowsAndSums | PASS: API whole=1/3 та 1,5; sum(1/15+1/3)=0,4 |
| AC-09 | API-011 | exportPreservesFractionalAncestry | **FAIL після ретесту**: 0,06667 і 0,33333 правильні; 1,5 експортується як 1 |
| AC-03/04 | UI-001 | searchAndDownloadRecoveredParts | PASS: базовий UI і download XLSX під системною роллю tracker |
| AC-05 | UI-002 | showOriginalItemAndRawAfterReuse | PASS: початковий whole й raw після одного розбору/повторного виробництва |
| AC-09 | UI-003 | fractionalWholeAmountsAreNeverRoundedToIntegers | **FAIL**: 1/3 показано 0,33333; whole 1,5 у рядку стає ≈2, вкладений middle 4,5 стає ≈5; підсумки залишають 1,5/4,5 |
| AC-07/08 | UI-004 | nestedAndMixedOriginsRemainVisible | PASS: вкладені middle/leaf та частка змішаного походження видимі |

TC IDs у таблиці мають префікс `TC-RVW-DIS-`. AC-01–06 пройшли близьку регресію. AC-07 має FAIL для первинної сировини попри PASS вкладених предків; AC-08 пройшов обидва нові варіанти змішування; AC-09 має API PASS та UI/Excel FAIL. PASS частини AC не вважається PASS всього AC.

## Відтворювані дефекти та докази

1. **API втрачає первинну сировину після двох послідовних розборів.** Підготувати raw 12 → whole 2; розібрати whole 2 → middle 6 → leaf 30; передати leaf 1; шукати raw за цією накладною. Expected: raw=12/30=0,4, один відповідний рядок. Actual: content=[], sums raw=0. При пошуку whole система повертає 1/15 і правильні вкладені parts. Вплив: недооблік первинних ресурсів. [Повторний GET, збережена техкарта та факти виробництва](persisted-source-probe.md) підтверджують process 17385, source batch `rvw-dis-187a45a4-nested-source`, raw totalAmount=12, output totalAmount=2. Це не відсутній виробничий факт і не помилка норми fixture. Причина всередині розгорнутого backend не встановлена; SUT не змінювався.

2. **UI округлює дробові предки до цілих.** Для того самого співвідношення 1 whole → 15 leaf передати leaf 22,5; у UI вибрати whole та накладну, застосувати пошук. Expected: whole 1,5 та middle 4,5 у рядку й підсумках. Actual: у рядку ≈2 і ≈5, тоді як підсумки ≈1,5 та ≈4,5. Вплив: журнал суперечить підсумкам, кількості завищено. [Скріншот стану й текст отриманого рядка](ext-r1/evidence.md), [TestNG assertion](ext-r1/testng-results.xml). На збереженій frontend-ревізії wholeItems використовує Math.round для amount≥1; це пояснює симптом, але fetch цієї спроби не підтвердив актуальність коду.

3. **Excel відкидає дробову частину кількості початкового виробу понад одиницю.** Експортувати накладні з leaf 1, 5, 22,5 при відстеженні whole. Expected: числові клітинки 0,06667; 0,33333; 1,5. Actual: 0,06667; 0,33333; **1**. Вплив: занижений підсумок у завантаженому файлі. [Workbook та прочитані значення](ext-r2/workbook-cells.md). Test assert залишено FAIL; перше падіння на зайвій точності було помилкою тестового очікування і виправлено лише після явної відповіді користувача. Ретест виявив інший, погоджений контрактом продуктовий дефект.

## Прогони, cleanup та регресія

Перша компіляція мала синтаксичну помилку в новому XLSX assert, виправлену перед ERP-прогоном. `ext-r1`: 15 методів, 12 PASS, 3 FAIL, конфігураційних FAIL/SKIP немає. `ext-r2`: лише API-011 після погодження Excel 5 знаків, один фактичний FAIL на 1,5→1; cleanup PASS. Незмінні продуктові збої не повторювалися заради зеленого результату.

[Framework final](framework/results.md) — 193 PASS; обидва класи вже включені до `resource-viewer-disassembly`, `resource-viewer` і `regression`. Повна ERP-регресія не запускалася.

Cleanup у suite обох класів і в ретесті PASS. Для трьох fixture завершено 24 власні накладні, архівовано 12 власних локацій, 24 ресурси й 21 карту. Локації та ресурси перевірено повторним GET active=false; гранти відкликано й користувачів деактивовано. Виробнича історія лишилася на ізольованих архівних локаціях. Усі ID створені цими спробами; сторонні дані не змінювалися. [Маніфести та archived-ID докази](ext-r1/evidence.md), [ретест cleanup](ext-r2/results.md).

Race-сценарій не потрібний: предмет перевірки — читання журналу, сум та export. Запаси й контрольна накладна перевірялися через snapshots; для API-008 assert зупинив метод на дефекті раніше фінального assertUnchanged, тому цей завершальний підкрок конкретно в ньому не виконано. Інші методи й cleanup підтвердили доступні інваріанти.

## Межі перевірки

Перевірено два послідовні розбори; змішування двох явних UUID у передачі та двох походжень у виробництві. Не охоплено довільну глибину/цикли, legacy злиття різних походжень під одним UUID, кілька різних виходів одного розбору та правило максимуму між ними, категорійне групування, fallback без виробничого факту. Свіжість Forgejo не підтверджена через auth; функціональні висновки спираються на фактичний dev і збережені дані.

## TCM — синхронізовано й перевірено повторним читанням

Production [REQ/AC](http://tcm.local/features/243): [suite run 803](http://tcm.local/test-runs/803), [XLSX retest 804](http://tcm.local/test-runs/804). Stage [REQ/AC](http://localhost:18100/features/176): [suite run 475](http://localhost:18100/test-runs/475), [XLSX retest 476](http://localhost:18100/test-runs/476). Попередню історію не переписано. В обох TCM 9 AC і 15 ACTIVE автоматизованих кейсів; latest execution statuses — 12 PASS / 3 FAIL. Збережена документація збігається з локальною; погоджений Excel-контракт повторно прочитано. [Production readback](tcm-ai-prod-final.md), [stage readback](tcm-ai-final.md).

| Кейс | Production | Stage | Останній результат |
|---|---|---|---|
| TC-RVW-DIS-API-001 | [TC 3090](http://tcm.local/test-cases/3090) | [TC 2035](http://localhost:18100/test-cases/2035) | PASS |
| TC-RVW-DIS-API-002 | [TC 3091](http://tcm.local/test-cases/3091) | [TC 2036](http://localhost:18100/test-cases/2036) | PASS |
| TC-RVW-DIS-API-003 | [TC 3092](http://tcm.local/test-cases/3092) | [TC 2037](http://localhost:18100/test-cases/2037) | PASS |
| TC-RVW-DIS-API-004 | [TC 3093](http://tcm.local/test-cases/3093) | [TC 2038](http://localhost:18100/test-cases/2038) | PASS |
| TC-RVW-DIS-API-005 | [TC 3095](http://tcm.local/test-cases/3095) | [TC 2040](http://localhost:18100/test-cases/2040) | PASS |
| TC-RVW-DIS-API-006 | [TC 3096](http://tcm.local/test-cases/3096) | [TC 2041](http://localhost:18100/test-cases/2041) | PASS |
| TC-RVW-DIS-API-007 | [TC 3097](http://tcm.local/test-cases/3097) | [TC 2042](http://localhost:18100/test-cases/2042) | PASS |
| TC-RVW-DIS-API-008 | [TC 3099](http://tcm.local/test-cases/3099) | [TC 2044](http://localhost:18100/test-cases/2044) | FAIL |
| TC-RVW-DIS-API-009 | [TC 3100](http://tcm.local/test-cases/3100) | [TC 2045](http://localhost:18100/test-cases/2045) | PASS |
| TC-RVW-DIS-API-010 | [TC 3101](http://tcm.local/test-cases/3101) | [TC 2046](http://localhost:18100/test-cases/2046) | PASS |
| TC-RVW-DIS-API-011 | [TC 3102](http://tcm.local/test-cases/3102) | [TC 2047](http://localhost:18100/test-cases/2047) | FAIL |
| TC-RVW-DIS-UI-001 | [TC 3094](http://tcm.local/test-cases/3094) | [TC 2039](http://localhost:18100/test-cases/2039) | PASS |
| TC-RVW-DIS-UI-002 | [TC 3098](http://tcm.local/test-cases/3098) | [TC 2043](http://localhost:18100/test-cases/2043) | PASS |
| TC-RVW-DIS-UI-003 | [TC 3103](http://tcm.local/test-cases/3103) | [TC 2048](http://localhost:18100/test-cases/2048) | FAIL |
| TC-RVW-DIS-UI-004 | [TC 3104](http://tcm.local/test-cases/3104) | [TC 2049](http://localhost:18100/test-cases/2049) | PASS |

## Уточнення після аналізу реалізації та нового запиту

Подальший аналіз BatchWalk.resolveDisassembled встановив: попередній API-008 створював whole прямо з raw, а потім розбір створював нові middle/leaf, яких не було в первісній рецептурі. Це інший контракт, ніж відновлення реально використаних складових. Тому твердження цього звіту про загальний дефект втрати сировини після багаторазового розбору було надто широким. Історичний FAIL і відповідь raw=0 збережені; це не доведення збою нового типового сценарію A(P,Q) → розбір → B(P,Q). Детальний новий аналіз і результати: [повторне складання іншого виробу](../resource-viewer-reassembly-r1/report.md).
