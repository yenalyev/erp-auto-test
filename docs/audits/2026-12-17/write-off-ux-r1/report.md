# Перевірка уніфікації списань — write-off-ux-r1

Статус роботи: **завершено**. Фінальний suite, релевантна регресія,
framework, cleanup і синхронізація обох TCM підтверджені.
Стан продукту: у перевіреному обсязі дефектів не виявлено.
ERP dev: https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server.
Production ERP не тестувався. Chrome headless, Europe/Kyiv, 17.12.2026.

## Контракт і фактичне покриття

Джерело очікувань: [REQ-WRITEOFF-UX](../../../REQ-WRITEOFF-UX.md), запит користувача.

| AC | TC / WriteOffUxUiTest | Результат r4 і доказ |
|---|---|---|
| 1 | TC-WOUX-UI-001 / sharedControlsAndCreation | PASS: порядок і розміри полів, відступи, спільний placeholder, без заголовка «Фільтри», tooltip скидання, назва кнопки й форма активного типу, специфічні колонки; скріншоти обох вкладок |
| 2, 3 | TC-WOUX-UI-002 / expenseFiltersSummaryAndExcel | PASS: опис + ресурс + категорія + поточний день; нульовий результат; скидання тексту, категорій і періоду; точні рядки/підсумки/вміст XLSX; вибрана A виключає B, всі локації включають контрольний запис B |
| 2, 3 | TC-WOUX-UI-003 / reasonFiltersSummaryAndExcel | PASS: причина + ресурс + категорія + день; порожній перетин, скидання; точні кількість списань/позицій і XLSX включно з причиною та приміткою; A/всі локації; API snapshot незмінний |
| 4 | TC-WOUX-UI-004 / fullTextTooltips | PASS: скорочення підтверджено через scrollHeight; реальний hover показує точний багаторядковий опис, причину та примітку із символами; tooltip закривається |
| 5 | TC-WOUX-UI-005 / narrowFilterLayout | PASS: обидві вкладки на 390/768 CSS px; фільтри в межах viewport, без попарних перетинів; пошук і скидання працюють; скріншоти переглянуто |

До запуску всі п'ять пунктів були позначені запланованими.
[Докази r4: скріншоти, завантажені Excel та TestNG XML](write-off-ux-r4-evidence.md).
Тести: [WriteOffUxUiTest](../../../../src/test/java/com/erp/tests/ui/WriteOffUxUiTest.java),
page object: [WriteOffJournalPage](../../../../src/main/java/com/erp/pages/WriteOffJournalPage.java),
suite: [write-off-ux.xml](../../../../src/test/resources/suites/write-off-ux.xml).

Підсумки позицій перевіряються як число рядків ресурсів, а не сума їхніх
фізичних кількостей. Початковий період — поточний стандартний 30-денний
діапазон чистого browser storage; після скидання він відновлюється.
Семантика МШП уточнена останнім запитом: «Пошук за причиною» замість
попереднього формулювання «Пошук за описом МШП».

## Результати та регресія

| Виконання | PASS | FAIL | SKIP | Configuration FAIL | Висновок |
|---|---:|---:|---:|---:|---|
| r1 | 0 | 0 | 10 | 16 записів у TestNG XML | Sandbox блокував ініціалізацію браузера; функціональність не виконувалась |
| r2 | 5 | 5 | 0 | 0 | Помилки нових локаторів/підготовки UI; один NoClassDefFoundError через одночасну компіляцію спільного build-каталогу |
| r3 | 5 | 5 | 0 | 0 | Виправлені згодом помилки тестів: root-категорія fixture не представлена в UI, межа тексту між span у підсумках, точне accessible name заголовка |
| r4 | 10 | 0 | 0 | 0 | PASS, усі cleanup hooks PASS; окремий build-каталог |
| framework, після останніх змін Java | 193 | 0 | 0 | 0 | PASS, включно з RegressionSuiteCompletenessTest |

[Історія фактичних результатів](results.md); окремі докази
[r1](write-off-ux-r1-evidence.md), [r2](write-off-ux-r2-evidence.md),
[r3](write-off-ux-r3-evidence.md),
[framework](write-off-ux-framework-final-evidence.md).

Суміжна регресія у тому ж підтримуваному suite: TC-EXP-UI-004 (фільтри,
Excel й перехід на МШП), TC-EXP-UI-007 (повний опис), TC-EXP-UI-006
(заборона доступу), TC-MSHP-XLSX-UI-003 (категорії/A/B/всі локації),
TC-MSHP-XLSX-UI-008 (прямий API/UI без права та дозволений експорт Бухгалтеру).
Всі п'ять у r4 — PASS.

Фінальний запуск: Maven offline, Java 21, `-Denv=dev -Dsuite=write-off-ux`,
`-Dframework.browser.channel=chrome`; database/SSH, сторонні звіти та
масовий orphan sweep вимкнено. TCM публікується окремо через AI API.
Новий runnable клас включено до ui.xml і regression.xml; компіляція,
framework suite, Python syntax check і git diff --check пройшли.

Повну ERP-регресію, інші браузери/мобільні ОС, усі варіанти вкладених
областей локацій і всі збережені користувацькі пресети періоду не запускали.
Це перевірка зміни журналів з релевантною регресією, а не всієї ERP.

## Cleanup

Fixtures створюють лише власні динамічні локації/ресурси/операції через ADMIN.
Операції та отримання видаляються, нульові складські рядки прибираються,
локації й ресурси архівуються з повторним GET. Для витрат використано
окрему доступну в UI категорію; перед cleanup початкову категорію відновлено.
Продуктовий код SUT не змінювався.

[Повторний GET r2/r3](cleanup-r2-r3.md): 24 локації та 24 ресурси active=false,
6 тестових користувачів enabled=false, усі manifests operations/receives порожні.
[Окреме відновлення власного користувача r2](recovered-user.md) виконано після
помилки спільного build-каталогу; ID та точний username перевірено до деактивації.
[Повторний GET r4](cleanup-r4.md): 12 локацій і 12 ресурсів active=false,
3 користувачі enabled=false, чотири manifests operations/receives порожні.
Загалом за всі виконані UI-спроби перевірено 36 архівованих локацій,
36 ресурсів і 9 вимкнених тестових користувачів. R1 не створював ERP-даних.

## TCM

Використано AI API production http://tcm.local і stage http://localhost:18100,
project 1. MCP мали старі фактичні адреси tcm.lab / localhost:8100, тому
не використовувалися. Вимоги й кейси прочитані перед зміною та перевірені GET.

- Вимоги: [production REQ-WRITEOFF-UX](http://tcm.local/projects/1?feature=238), [stage REQ-WRITEOFF-UX](http://localhost:18100/projects/1?feature=168). П'ять AC і документацію збережено.
- Кейси: [production TC-WOUX-UI-001](http://tcm.local/test-cases/by-test-id/TC-WOUX-UI-001), [002](http://tcm.local/test-cases/by-test-id/TC-WOUX-UI-002), [003](http://tcm.local/test-cases/by-test-id/TC-WOUX-UI-003), [004](http://tcm.local/test-cases/by-test-id/TC-WOUX-UI-004), [005](http://tcm.local/test-cases/by-test-id/TC-WOUX-UI-005); [stage 001](http://localhost:18100/test-cases/by-test-id/TC-WOUX-UI-001), [002](http://localhost:18100/test-cases/by-test-id/TC-WOUX-UI-002), [003](http://localhost:18100/test-cases/by-test-id/TC-WOUX-UI-003), [004](http://localhost:18100/test-cases/by-test-id/TC-WOUX-UI-004), [005](http://localhost:18100/test-cases/by-test-id/TC-WOUX-UI-005). ACTIVE, automation=true, стабільні UI IDs і зв'язки AC перевірено.
- Наявні REQ-WMS-EXPENSE AC-07 і TC-EXP-UI-004 уточнено за останнім запитом; попередні домовленості й ID збережено. [Production readback](prod-expense-refinement-verified.md), [stage readback](stage-expense-refinement-verified.md).
- Історія r1: production 732/733/734; stage 404/405/406. r2: production 735/736/737; stage 407/408/409. r3: production 738/739/740; stage 410/411/412. Кожен запуск має три окремі feature scopes (нова фіча, витрати, МШП Excel); збережено фактичні статуси та причини.
- Фінальний r4: production [741 — UX](http://tcm.local/test-runs/741), [742 — витрати](http://tcm.local/test-runs/742), [743 — МШП Excel](http://tcm.local/test-runs/743); stage [413 — UX](http://localhost:18100/test-runs/413), [414 — витрати](http://localhost:18100/test-runs/414), [415 — МШП Excel](http://localhost:18100/test-runs/415). Разом по 10 PASS у кожному TCM. ERP environment — dev; remoteRunId стабільний, попередні запуски не перезаписуються. Повторно прочитано всі run items і executionStatus кожного кейсу: PASS. [Production readback](prod-write-off-ux-r4-runs-verified.md), [stage readback](stage-write-off-ux-r4-runs-verified.md).

Readback вимог/кейсів: [production](prod-sync-verified.md), [stage](stage-sync-verified.md).

Мутації лише для ізольованої підготовки. Фіча читання не змінює залишки,
спільні номери або резервування; конкурентний сценарій для цієї зміни
не потрібен. Наявні stock race tests не замінюються.

## Актуальність SUT

Обидва fetch виконано успішно після дозволеного виходу з filesystem sandbox.
Робочі дерева брудні; checkout/merge не виконувались; локальна develop
не має комітів поза отриманою Forgejo develop (left count 0).

| Репозиторій | URL | Робоча гілка / HEAD | Отриманий і прочитаний develop |
|---|---|---|---|
| backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 6a785ab31568c4b8fb0a4081110b111df5ad8d89 |
| frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 456b532d16f3f1fc05eed3bbdb7e75d87c83abec |

Код читається через git show/grep отриманого ref. Ревізія dev deployment
окремо не підтверджена. Сторонні зміни тестового репозиторію збережено.
