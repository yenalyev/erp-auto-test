# План тестування декомпозера Resource Viewer

## Область

Фіча охоплює чотири семантики:

1. Якщо вибрана лише категорія, пов'язані рівні BOM мають згортатися, щоб одне фізичне переміщення не дублювалося у журналі й не враховувалося двічі в підсумках.
2. Якщо користувач явно вибрав кінцевий виріб і його напівфабрикат, обидва вибрані рівні мають залишитися у результаті.
3. Journal, sums, BOM і export відбирають переміщення за reporting boundary: джерело має належати дереву `TSUK_PARENT_UNITS`, а одержувач — бути поза ним. `kind`, `features` і legacy storage type на це рішення не впливають.
4. Після розбору A на його складові та виготовлення з них іншого виробу B відстеження переданого B показує фактично використані складові та їхню сировину. Контракт, приклад і покриття: [REQ-RVW-DIS — розбір та повторне складання](REQ-RVW-DIS.md), AC-10.

## Перевірений стан реалізації

- Backend застосовує групування, тільки коли `categoryIds` не порожній, а `resourceIds` порожній.
- `groupByLowestComponents=true` залишає нижній компонент; `false` залишає верхній рівень.
- За явного вибору ресурсів групування вимикається.
- Frontend передає `groupByLowestComponents`, вимикає перемикач за наявності явно вибраних ресурсів і показує маркер `Згруповано` для `groupedFrom`.
- Reporting boundary перевіряє весь parent-chain. Прямий і вкладений unit-like source в TSUK входять до звіту, warehouse-like source поза TSUK — ні.
- Backend і frontend unit-тести не входять до цього плану та не запускаються в межах перевірки на dev.

## Виявлені прогалини

- `REQ-RVW-FILTER / AC-11` заявляє унікальність `relocationId` без обмеження category-only і конфліктує з режимом явного вибору ресурсів.
- Немає наскрізного API-тесту для `resourceIds=[кінцевий виріб, напівфабрикат]`.
- Наявний `TC-RVW-API-018` перевіряє лише простий ланцюг з одним компонентом.
- DTO і JSON Schema автотестів не містять `groupedFrom`.
- UI page object не підтримує перевірку перемикача групування, badge і tooltip.
- Export-тест не перевіряє дедуплікацію та колонку `Згруповано з`.
- Одна relocation з кількома позиціями може створити кілька рядків з однаковим `relocationId`; цей контракт треба перевірити окремо.

## Тестові дані

Базовий ланцюг:

- кінцевий виріб `A`, кількість переміщення — 5;
- напівфабрикат `B`, норма — 2 на `A`;
- сировина `C`, норма — 3 на `B`;
- очікувано `B=10`, `C=30`;
- `A`, `B`, `C` належать до однієї категорії.

Додаткові набори:

- два незалежні компоненти однієї категорії;
- дві позиції в одній relocation;
- циклічний BOM;
- кілька relocation на різних сторінках;
- direct і nested переміщення одного ресурсу.
- unit-like `LOCATION` з `features=[RELOCATIONS, ORDERS]` усередині TSUK;
- вкладений unit-like нащадок цієї локації;
- warehouse-like `LOCATION` з `features=[RELOCATIONS, EQUIPMENT]` поза TSUK;
- unit-like одержувач усередині TSUK.

## P0 — Backend та API

### Reporting boundary без storage types

- `TSUK → outside`: relocation входить до journal і sums незалежно від `features` джерела.
- Вкладений нащадок TSUK має ту саму семантику, що й прямий child.
- `outside → outside` виключається, навіть якщо джерело має warehouse-like features.
- `TSUK → TSUK` виключається, навіть якщо одержувач має unit-like features.
- Journal і `sums` повертають однаковий набір relocation.
- BOM розкладається лише для relocation, яка пройшла reporting boundary.
- Excel export використовує той самий відбір, що journal.

### Category-only, групування до нижнього рівня

- Запит: `categoryIds=[category]`, без `resourceIds`, `groupByLowestComponents=true` або параметр відсутній.
- У `content` relocation присутня один раз.
- У рядку присутній `C=30`.
- `groupedFrom` містить згорнуті верхні компоненти.
- У `sums` немає подвійного врахування `A`, `B`, `C`.

### Category-only, групування до верхнього рівня

- Запит з `groupByLowestComponents=false`.
- У `content` relocation присутня один раз.
- Залишається верхній відстежуваний рівень.
- Нижні компоненти перелічені в `groupedFrom`.

### Явний вибір кінцевого виробу і напівфабрикату

- Запит: `resourceIds=[A,B]`.
- Групування не застосовується незалежно від `groupByLowestComponents`.
- У результаті присутні обидва явно вибрані рівні.
- Кількості: `A=5`, `B=10`.
- `groupedFrom` порожній.
- Окремо перевірити контрольні запити `[A]` і `[B]`.

### Категорія разом з explicit resources

- Запит: `categoryIds=[category]`, `resourceIds=[A,B]`.
- Незалежні фільтри (ресурси/категорії, постачальник, дата, відправник) звужують результат. Усередині дерева отримувачів `receiverIds` та групи об’єднуються (OR), після чого `excludedReceiverIds` віднімає виключені піддерева.
- Через наявність `resourceIds` жоден явно вибраний ресурс не згортається.

### Унікальність журналу

- Перевірити унікальність `relocationId` не лише для цільового продукту, а для всього `content` category-only відповіді.
- Повторити перевірку для багаторівневого BOM, sibling-компонентів і багатопозиційної relocation.
- Перевірити `page.totalElements`, `totalPages` і перехід між сторінками.
- Зафіксувати окремий очікуваний контракт для repeated `relocationId` в explicit-режимі.

### Підсумки

- Journal та `sums` використовують однакову семантику згортання.
- Пряме і вкладене переміщення агрегуються без втрати та без double count.
- Зміна lowest/highest змінює представлення, але не додає зайву фізичну кількість.

## P1 — Frontend

- Для category-only перемикач `Групувати по нижніх компонентах` активний і за замовчуванням увімкнений.
- Перемикання checkbox надсилає відповідне значення `groupByLowestComponents`.
- Обидва стани повертають один рядок на relocation.
- Badge `Згруповано` і tooltip показують правильні назви компонентів.
- Після явного вибору `A` і `B` checkbox disabled.
- UI показує обидва явно вибрані рівні з правильними кількостями.
- Для explicit-режиму badge групування відсутній.
- Результат і суми UI збігаються з API.
- Перевірити очищення фільтрів і відновлення стану з `localStorage`.

## P1 — Excel export

- Category-only export не дублює фізичне переміщення.
- Значення і згортання відповідають journal API.
- Колонка `Згруповано з` містить ті самі назви, що й `groupedFrom`.
- Explicit `A+B` експортує обидва вибрані рівні.
- Порожні mandatory filters повертають чинний guard-result.
- Export включає unit-like source в TSUK і виключає warehouse-like source поза TSUK.

## Автоматизація

Додати або розширити:

- backend `ResourceViewerServiceBomTest` — assertions для рядків explicit `A+B`, multi-item relocation і глобальної унікальності;
- backend `ResourceViewerFacadeTest` — category-only та explicit export;
- `TC-RVW-API-018` — багаторівневий category-only сценарій;
- новий `TC-RVW-API-019` — explicit кінцевий виріб + напівфабрикат;
- новий API-кейс для lowest/highest і пагінації;
- `TC-RVW-API-022` — mixed route matrix, nested ancestry і capabilities/type counterexamples;
- `TC-RVW-BOM-037` — BOM для unit-like source в TSUK проти warehouse-like source поза TSUK;
- `TC-RVW-API-023` — та сама hierarchy semantics в Excel export;
- `ResourceRelocationViewerResponse` та schema — поле `groupedFrom`;
- `ResourceRelocationViewerPage` — методи для checkbox, badge і tooltip;
- нові UI-кейси для category-only та explicit-режиму.

## Документація

- Звузити AC-11 до category-only пошуку.
- Додати окремий AC для explicit resource selection.
- Описати `groupByLowestComponents`, `groupedFrom` і поведінку Excel.
- Визначити допустимість repeated `relocationId` у режимі explicit.
- Синхронізувати generator, TCM workbook, DTO і JSON Schema.
- Замінити формулювання `STORAGE/PRODUCTION → UNIT` на `TSUK hierarchy → outside hierarchy` з явною незалежністю від `kind/features`.

## Критерії завершення

- Профільні API та UI автотести зелені на dev; backend/frontend unit-тести поза межами прогону.
- Suite `resource-viewer` зелений на dev і staging.
- Для category-only journal, pagination, sums та export не мають double count.
- Для explicit `A+B` обидва рівні присутні з точними кількостями.
- UI та Excel відповідають API.
- Type/capability counterexamples доводять, що reporting boundary залежить від parent-chain, а не від storage type.
- TCM, generator, DTO і schema описують однаковий контракт.

## Реалізація та результати — 2026-09-22

### Реалізовано

- DTO журналу та підсумків доповнено полем `groupedFrom`; JSON Schema приймають масив назв або `null`.
- `TC-RVW-API-018` посилено перевірками одного рядка за `relocationId`, `groupedFrom` та відсутності подвійної суми.
- Додано `TC-RVW-API-019` для явного вибору готового виробу й напівфабрикату.
- Додано `TC-RVW-API-021` для `groupByLowestComponents=false`.
- Page Object доповнено перевірками стану перемикача, маркера `Згруповано`, кількості рядків і відновлення фільтрів.
- Додано `TC-UI-RVW-004` для category-only групування та `TC-UI-RVW-005` для explicit-вибору двох рівнів.
- Наявні `TC-UI-RVW-002/003` переведено на детерміноване відновлення фільтрів, оскільки autocomplete динамічного ресурсу на dev не повертав створений fixture.
- Генератор TCM-імпорту синхронізовано з AC-11..13, UI AC-04..06 і новими тест-кейсами.
- `TC-RVW-API-022` перевіряє direct/nested TSUK sources, outside warehouse-like source і внутрішній TSUK route в одній матриці.
- `TC-RVW-BOM-037` перевіряє, що декомпозиція і sums використовують hierarchy boundary.
- `TC-RVW-API-023` перевіряє той самий контракт у XLSX export.
- Описи `TC-RVW-API-002/003`, generator і workbook переведено зі storage-type на hierarchy термінологію.

### TCM

- Prod TCM: оновлено `REQ-RVW`, `REQ-RVW-FILTER`, `REQ-RVW-UI`; створено AC-12, AC-13, UI AC-05, UI AC-06; оновлено `TC-RVW-API-018`; створено `TC-RVW-API-019`, `TC-RVW-API-021`, `TC-UI-RVW-004`, `TC-UI-RVW-005`.
- Dev TCM: виконано ту саму синхронізацію; контрольне читання підтвердило три вимоги, потрібні AC та всі п'ять automation links.
- Prod і dev перевірено повторним читанням після запису.

### Прогони на dev

- Backend/frontend unit-тести не запускалися і не враховуються у звіті.
- Storage-type independence: `TC-RVW-API-022`, `TC-RVW-BOM-037`, `TC-RVW-API-023` — 3/3 пройшли на dev 22.09.2026.
- Нові/змінені API: `TC-RVW-API-018`, `TC-RVW-API-019`, `TC-RVW-API-021` — 3/3 пройшли.
- UI: у фінальній редакції `TC-UI-RVW-001/002/003/005` пройшли в одному class-run; після виправлення auto-fetch `TC-UI-RVW-004` пройшов окремим контрольним запуском — сумарно 5/5 сценаріїв підтверджено.
- Компіляція тестів — успішна.
- Попередній повний suite `resource-viewer`: 37 виконано, 6 failures, 2 skipped. Дві UI-помилки autocomplete усунено й повторно перевірено; залишилися 4 розбіжності наявних BOM-сценаріїв dev, не пов'язані з доданими hierarchy-кейсами:
  - `testMixedProducedAndExternalProductUseIndependentAlgorithms`: очікувано 10, фактично 0;
  - `testSharedBatchUsesLatestProductionRecord`: очікувано 40, фактично 32;
  - `testMovementBeforeFirstTechMapRemainsAtomic`: компонент несподівано присутній;
  - `testExternalBatchMovedBeforeFirstTechMapRemainsAtomic`: компонент несподівано присутній.

### Залишкові перевірки

- Виправити або погодити контракт чотирьох наявних BOM-сценаріїв і повторити повний suite.
- Окремо автоматизувати export-перевірки колонки `Згруповано з` та explicit `A+B` у XLSX.
- Синхронізувати оновлені AC і `TC-RVW-API-022/023`, `TC-RVW-BOM-037` із зовнішніми prod/dev TCM.
- Повторити регресію на staging після стабілізації dev suite.

## Розбір BOM-падінь — 22.10.2026

Джерело очікувань: прочитані через production TCM `REQ-RVW-BOM` (feature DB id 111), документація та AC-03, AC-04, AC-10, AC-11, AC-15. Вони мають пріоритет над старими текстами локального генератора. Backend `tk` і frontend `tk-ui` використано лише для читання.

### TC-RVW-BOM-030 — помилка тесту

Чинний AC-10 вимагає зважену середню витрату, а не останній запис. Для двох виробництв однієї партії: 4 одиниці з нормою 2 і 6 одиниць з нормою 4, норма `(4×2 + 6×4)/10 = 3.2`. Видача 10 одиниць повинна мати суму 32. Попередня відповідь dev 32 була правильною, старе очікування 40 — помилковим.

Тест перейменовано на `testSharedBatchUsesWeightedProductionConsumption`, збережено TestCaseId. Тепер перевіряються journal, sums та usage=3.2; контрольні GET виробництва підтверджують збережені кількості 4/6 та норми 2/4. Payload відповідає `useProductionCreate.ts`: `items[].amount` та per-unit `inputs[].amount`. У backend `ResourceViewerService.buildActualByBatch` накопичує фактичні витрати й ділить на загальну кількість виробленої партії.

### TC-RVW-BOM-004 — застаріле очікування тесту плюс баг продукту

Чинний AC-04: розкладається лише власно вироблена частина, зовнішня атомарна. Для 5 вироблених і 5 зовнішніх одиниць очікувано: fixed=5, фактично обрана alternative=15, default alternative=0, сам продукт=10.

Старий тест помилково очікував default=10 для зовнішньої частини; dev default=0 відповідає вимозі. Після корекції тесту виявляється справжній дефект: dev fixed=10 та actual alternative=30 у journal і sums, тобто витрати подвоєно. Перед цим assert перевіряє дві різні batchUuid, amount=5 у кожній та збережені isProduced=true/false; змішаний origin не є припущенням fixture.

Локалізація: `ResourceViewerService.explodeItem`, приблизно рядки 650–695. Гілка з виробничими фактами множить витрати на `ctx.amount / producedQty` (10/5), поширюючи виробничі витрати на зовнішню кількість. Коментар у коді описує саме цю поведінку, але вона суперечить чинному AC-04.

### TC-RVW-BOM-035 — баг продукту, історичний fallback

До створення карти: для інвентаризаційного ресурсу компонентів немає, сам ресурс=5 та isProduct=false. Після створення карти на наступний business day: та сама relocation отримує компонент=10 замість 0. Дата переміщення — 21.10.2026, карта створюється 22.10.2026; guards підтверджують і business date, і порядок timestamp. Дані через БД не змінюються.

Зміна `end` між контрольними читаннями змушує перерахувати BOM, зберігаючи те саме ізольоване переміщення. Тест більше не може хибно пройти завдяки кешу попереднього результату.

Локалізація: `ResourceViewerService.lookupTmByDate`, приблизно рядки 890–918. Якщо немає карти з `createdAt <= referenceDate`, код повертає `MIN(tm.id)` із майбутніх карт замість відсутньої карти. Це суперечить AC-15.

### TC-RVW-BOM-036 — баг продукту, зовнішній origin та історичність

Явно отримана від SUPPLIER зовнішня партія видається з isProduced=false. До створення карти вона атомарна, після створення майбутньої карти компонент стає 10 замість 0. Чинні AC-03 і AC-15 забороняють таку зміну.

Є два порушені правила: `explodeItem` направляє зовнішню кількість без виробничих фактів до tech-map fallback, а `lookupTmByDate` дозволяє майбутню карту. Навіть виправлення вибору історичної дати не усуває загальний дефект зовнішнього походження.

### Додаткові контрольні сценарії

- `TC-RVW-BOM-003` виправлено відповідно до AC-03: підтверджена зовнішня партія атомарна навіть коли карта існувала до видачі. Старий зелений тест очікував неправильне розкладання. На dev новий контроль отримує fixed=4 та default=8 замість 0/0 — окреме підтвердження дефекту зовнішнього origin, без участі майбутньої карти.
- `TC-RVW-BOM-031` не змінено: інвентаризаційний залишок без виробничих фактів і без підтвердженого зовнішнього origin використовує карту, що вже існувала. Контроль пройшов.

Перевірки відомих дефектів залишені активними й червоними; помилкова поведінка продукту не приймається як PASS. У `@Description` додано відповідні AC та блоки «Відомий дефект». Генератор TCM-імпорту узгоджено з AC-03/04/10; зовнішні TCM-записи й XLSX не перепубліковувалися.

### Докази dev

- [Прогін чотирьох кейсів і двох контролів](../target/resource-viewer-bom-diagnosis-20261022/maven.log).
- [Контрольний перепрогін shared batch](../target/resource-viewer-bom-diagnosis-20261022/weighted-recheck.log).
- [Allure JSON: fixture guards, origin split, фактичні journal/sums, до/після карти](../target/resource-viewer-bom-diagnosis-20261022/allure-results).
- [Framework suite](../target/resource-viewer-bom-framework-20261022/maven.log).

Перший діагностичний прогін виявив у новому контрольному GET виробництва пропущений null body аргумент API executor для двох path parameters. Виклик виправлено; результат `030` береться з окремого перепрогону, а не з цієї технічної помилки.

### Підсумок перепрогону

На dev 22.10.2026 виконано 6 пов’язаних сценаріїв; після виправлення контрольного GET і повторного запуску `030`: **2 PASS, 4 FAIL, 0 SKIP**.

- Початкові чотири падіння: `030` PASS (помилка очікування тесту усунена); `004`, `035`, `036` FAIL через описані порушення AC продуктом.
- Контролі: `031` PASS; `003` FAIL після усунення застарілого очікування, яке маскувало дефект зовнішнього origin.
- Framework suite: **100 PASS, 0 FAIL, 0 SKIP**, включно з повнотою regression suite.
- [Об’єднані результати діагностики](../target/resource-viewer-bom-diagnosis-20261022/verified-results.json) містять шлях до Allure result JSON кожного сценарію. Для `030` використано `allure-weighted-recheck`; для решти — `allure-results` основного діагностичного прогону.

Зміни внесено лише в автоматизацію й локальні описи; помилки backend залишено для продуктового виправлення. Фінальне очікування жодного регресійного тесту не підлаштовано під неправильну відповідь dev.
