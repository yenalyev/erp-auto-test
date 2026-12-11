# Отримання: крапка, кома та копіпаст — 2026-11-25, r1

## Контракт і фактичне покриття

Джерело: запит користувача 25.11.2026. Поле «Сума» форми отримання приймає крапку й кому при посимвольному введенні та вставленні. Значення має зберігатися без зміни числової суми. Сума є повною вартістю рядка, а не ціною одиниці. Наявна вимога: REQ-EDIT_REL-008. Чинний TC-REL-ACC-020 залишається кейсом локалізації; нові кейси перевіряють конкретні способи введення та збереження.

Середовище: ERP dev, frontend https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server. Production ERP не тестується. ADMIN; власні root/sender/recipient/control/external supplier і два ресурси через ReceivedDateFixture. Не використовуються фіксовані локації чи OWNER_1. Сторонні дані лише читаються для shared unit/category.

- AC-08 → TC-REL-AMOUNT-UI-001 → `RelocationAmountSeparatorsUiTest#typeDot`: **PASS**; 1234.56, 0.01, 0.00; UI → POST → повторний GET документа/партії, точний приріст кількості 3, ізоляція.
- AC-08 → TC-REL-AMOUNT-UI-002 → `#typeComma`: **PASS**; ті самі значення з комою та повний flow.
- AC-09 → TC-REL-AMOUNT-UI-003 → `#pasteDot`: **PASS**; справжній Ctrl+C/Ctrl+V, три значення та повний flow.
- AC-09 → TC-REL-AMOUNT-UI-004 → `#pasteComma`: **PASS**; справжній Ctrl+C/Ctrl+V, три значення та повний flow.
- AC-10 → TC-REL-AMOUNT-UI-005 → `#mixedSeparatorsRecalculateAndClearTotal`: **PASS**; 1200,10 + 300.20 = 1500.30, різні ресурси/кількості, очищення та прихований порожній підсумок.
- AC-09 → TC-REL-AMOUNT-UI-006 → `#pasteReplacesSelectionAndAppendsFraction`: **PASS**; заміну виділеної суми й вставлення дробової частини в кінець.
- AC-10 → TC-REL-AMOUNT-UI-007 → `#invalidPastePreservesValidAmount`: **PASS**; нечислову вставку без пошкодження валідного значення.

Невалідна вставка — суміжна регресія збереження валідного стану, не нова бізнес-вимога. Права не змінювалися: перевіряється ADMIN на створених локаціях; повна RBAC-матриця поза scope. Ризик race condition у зміні роздільника відсутній: це локальна нормалізація поля, без зміни алгоритму складського обліку чи генерації номерів. Збереження перевіряє штатний послідовний flow; окремий конкурентний прогін не потрібен для цієї фічі.

## Актуальність коду

- Backend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-backend.git; fetch `forgejo` успішний, `forgejo/develop` = `0763440acbf03bcb6bc988c830c1de65ef1b353d`. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево має локальні зміни. Локальна develop відстає на 239 комітів, локальних комітів поза remote develop немає. Checkout не оновлювався через dirty tree. Прочитано саме отриманий `forgejo/develop` через git grep/show: DTO paidAmount та RelocationService.
- Frontend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-frontend.git; fetch `forgejo` успішний, `forgejo/develop` = `0a53af8abe5a5807d4ff64e7fdc0a3ab3526a6bd`. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево має локальні зміни. Локальна develop відстає на 332 коміти, локальних комітів поза remote develop немає. Checkout не оновлювався через dirty tree. Прочитано саме отриманий `forgejo/develop`: MoneyInput, lib/money.ts, RelocationItemRow та useRelocationCreateInput.

Код підтримує нормалізацію обох роздільників; paste handler читає clipboardData, а payload надсилає числові paidAmount документа і партії. Код допускає до шести дробових знаків, тоді як чинний AC-03 описує два: це окрема суперечність реалізації, у цьому scope перевіряються погоджені суми з двома знаками. Локальний код не є доказом розгортання dev.

## Виконання

Заплановано: maintained suite `relocation-amount-separators`; framework suite із RegressionSuiteCompletenessTest. Загальний sweep сторонніх історичних артефактів вимкнено (`suite.artifact.sweep=false`), tracked cleanup власних даних увімкнений. Фактичні результати й відновлення cleanup наведені нижче.


## Перевірки тестового коду

Framework: **159 PASS / 0 FAIL / 0 SKIP**, configuration failures=0. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [Фактичний TestNG XML](framework-testng-results.xml).

Початкова компіляція зупинилася через помилковий виклик `Response.json()` у новому Java UI-тесті; виправлено на читання `response.text()` через JsonPath. Наступна компіляція та framework suite успішні. Це помилка тесту, не дефект продукту.

Команди: `mvn test -Denv=dev -Dsuite=framework` із окремими reportsDirectory та allure.results.directory; після успішної компіляції `mvn surefire:test -Denv=dev -Dsuite=relocation-amount-separators -Dtcm.enabled=false -Dsuite.artifact.sweep=false` із окремими каталогами доказів. TCM listener вимкнений для контрольованого імпорту одного виконання в обидва TCM; suite listeners завантажуються штатно. Dev frontend HTTP 200 підтверджено поза sandbox; у sandbox DNS недоступний.


## Введення суми

AC-08: **6 PASS** — `typeDot` і `typeComma`, кожний із трьома значеннями (1234.56/1234,56; 0.01/0,01; 0.00/0,00). Повний UI flow, збереження, повторний GET paidAmount документа і партії, кількість 3 та ізоляція контрольних залишків підтверджені.

## Копіпаст суми

AC-09: **7 PASS** — `pasteDot` і `pasteComma`, кожний із трьома значеннями та збереженням/повторним GET; додатково `pasteReplacesSelectionAndAppendsFraction`. Використано справжні Ctrl+C/Ctrl+V із браузерного textarea-джерела, без підміни paste handler або payload.

## Суміжна регресія

AC-10: **2 PASS** — змішаний підсумок 1200,10 + 300.20 = 1500.30, очищення сум; нечислова вставка abc не пошкоджує валідну суму. Повна RBAC-матриця, precision >2, нові формати з роздільниками тисяч та решта історичних AC-01…AC-07 цієї великої фічі не заявляються як перевірені цим прогоном. Зачеплена регресія підсумку, нульової й порожньої суми та ізоляції виконана.

## Фактичний результат прогону й інфраструктура

- UI-сценарії TestNG: **15 PASS / 0 FAIL / 0 SKIP**. Усі 15 Allure test results мають passed. [Покрокові докази та 42 скріншоти](evidence/index.md), [TestNG XML](evidence/ui-testng-results.xml), 12 збережених DTO у `evidence/*-saved-receipt.md`.
- Окремо **2 configuration failures**: `cleanupAmounts` та `globalTeardown` — NoClassDefFoundError: com/erp/fixtures/TestArtifactCleanup. Maven завершився BUILD FAILURE; це не зелений suite. Під час виконання загальний `target/classes/com/erp/fixtures` спорожнів. Паралельні Maven-процеси спостерігалися, але конкретний процес, який видалив файли, не встановлено. Продуктові UI-assert залишилися PASS. Історію збою збережено.
- Відновлення: окрема компіляція `mvn test-compile -Denv=dev -Dtest.output.directory=.tmp/receipt-amount-build-r2` — BUILD SUCCESS. `VerifyReceiptAmountCleanup.java` виконав незалежний recovery з цього каталогу без зміни бізнес-assert та без нового UI-прогону. Перша спроба recovery не містила test-resources і була зупинена endpoint assert до будь-яких API-мутацій; повтор із правильним classpath успішний.
- [Cleanup recovery і повторні GET](cleanup-recovery.md): усі 12 UI-отримань видалено, 5/5 локацій active=false, 2/2 ресурсів active=false, обидва власні залишки на кожній локації=0. Перед змінами кожний ID звірено з маркером receipt-0f5c1fee. Історичні записи підготовки та інвентаризації збережені в аудиті ERP на архівних власних сутностях. Сторонні дані не змінювалися.

Для повторення в спільному workspace слід використовувати власний build-каталог (`-Dtest.output.directory=out/receipt-amount`) і окремі reportsDirectory/allure.results.directory, щоб інші збірки не видаляли класи активного JVM. Незмінний інфраструктурний збій не повторювався заради зеленого результату.

## Статус роботи

Погоджений продуктовий scope — AC-08, AC-09, AC-10 — виконано, усі 15 сценаріїв PASS, дефектів у ньому не виявлено. Cleanup відновлено й підтверджено. Повна ERP-регресія не запускалася: зміна стосується нормалізації поля, суміжна регресія та framework виконані. Первинний UI-suite має 2 інфраструктурні configuration failures; це окремо від оцінки поведінки продукту.


## Синхронізація TCM

Використано явні endpoint production `http://tcm.local` і stage `http://localhost:18100`, project 1, AI API; налаштований production MCP указував на застарілий `http://tcm.lab`, тому він не використовувався.

### production

- [Вимога REQ-EDIT_REL-008 та AC-08…AC-10](http://tcm.local/projects/1?feature=122). Чинні AC-01…AC-07 збережено.
- Кейси: [TC-REL-AMOUNT-UI-001](http://tcm.local/test-cases/2543), [TC-REL-AMOUNT-UI-002](http://tcm.local/test-cases/2544), [TC-REL-AMOUNT-UI-003](http://tcm.local/test-cases/2545), [TC-REL-AMOUNT-UI-004](http://tcm.local/test-cases/2546), [TC-REL-AMOUNT-UI-005](http://tcm.local/test-cases/2547), [TC-REL-AMOUNT-UI-006](http://tcm.local/test-cases/2548), [TC-REL-AMOUNT-UI-007](http://tcm.local/test-cases/2549).
- [Прогін 384](http://tcm.local/test-runs/384): 7/7 кейсів PASS, що агрегують 15/15 UI-виконань. Повторно прочитано прогін, environment=dev, усі статуси й executionStatus кейсів; unmatched/out-of-scope=0. [Readback](receipt-amount-20261125-r1-tcm-production-run.json).

### stage

- [Вимога REQ-EDIT_REL-008 та AC-08…AC-10](http://localhost:18100/projects/1?feature=122). Чинні AC-01…AC-07 збережено.
- Кейси: [TC-REL-AMOUNT-UI-001](http://localhost:18100/test-cases/2473), [TC-REL-AMOUNT-UI-002](http://localhost:18100/test-cases/2474), [TC-REL-AMOUNT-UI-003](http://localhost:18100/test-cases/2475), [TC-REL-AMOUNT-UI-004](http://localhost:18100/test-cases/2476), [TC-REL-AMOUNT-UI-005](http://localhost:18100/test-cases/2477), [TC-REL-AMOUNT-UI-006](http://localhost:18100/test-cases/2478), [TC-REL-AMOUNT-UI-007](http://localhost:18100/test-cases/2479).
- [Прогін 477](http://localhost:18100/test-runs/477): 7/7 кейсів PASS, що агрегують 15/15 UI-виконань. Повторно прочитано прогін, environment=dev, усі статуси й executionStatus кейсів; unmatched/out-of-scope=0. [Readback](receipt-amount-20261125-r1-tcm-stage-run.json).

Stage: початковий AI import повернув HTTP 405, autotest fallback — HTTP 500. Логи stage контейнера на 18100 підтвердили `TestPlan not found: 109`: plan створювався в ще не закоміченій транзакції. Після підготовки feature suite через штатний GET `/api/autotest/suites/features/122` повторно імпортовано той самий remoteRunId без дубля; прогін 477 успішний. Продуктовий код ERP/TCM не змінювався.

**Статус роботи агента: завершено.** Погоджений scope виконано, докази збережено, cleanup підтверджено, вимоги/кейси/результати синхронізовано й повторно прочитано в обох TCM. Оцінка продукту: PASS для заявлених AC-08…AC-10; вихідний suite має окремі інфраструктурні configuration failures, описані вище.
