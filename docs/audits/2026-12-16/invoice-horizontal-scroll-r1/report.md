# Форма накладної без горизонтального скролу — 2026-12-16

Статус роботи: **виконано в погодженому scope**. Стан продукту: **на поточному dev горизонтальний скрол не відтворився**. Фінальний UI-прогін: 2 PASS / 0 FAIL / 0 SKIP; суміжна регресія: 5 PASS; framework: 193 PASS. Продуктовий код не змінювався. ERP: dev, `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Production ERP не використовується.

## Контракт та фактичне покриття

Джерело очікувань: запит користувача «Прибрати скрол» зі скріншотом форми «Внести накладну» з надходження. Горизонтальний скрол і обрізана кнопка є предметом перевірки. Вертикальна прокрутка довгої форми дозволена. Продуктовий код не редагується за `test-feature`.

| AC | TC → метод у SupplierInvoiceFlowUiTest | Перевірка | Результат |
|---|---|---|---|
| AC-12 | TC-SIF-UI-019 → receiptInvoiceDialogFitsWithoutHorizontalScroll | Контроль → власне надходження з довгою назвою ресурсу → Внести накладну; 1083×834, 768×900, 1366×900; повні межі полів/кнопок і футера; скасування та GET ізоляції | PASS у r4; [геометрія та скріншоти](r4-evidence.md) |
| AC-12 | TC-SIF-UI-020 → longNamesAndMultiplePositionsFitInvoiceDialog | Реєстр → довга назва майна → додавання/видалення позиції; ті самі ширини; скасування без створення моделі/документа | PASS у r4; [геометрія та скріншоти](r4-evidence.md) |
| AC-03, суміжна регресія | TC-SIF-UI-001 → draftCreatedThroughUiReopensFromRegistry | UI save draft → реєстр → картка, GET збереженого | PASS у r2; [докази](r2-evidence.md) |

Додаткова суміжна регресія з підтримуваної групи `supplier-invoice-adjacent`: `TC-SIF-API-001` (AC-01, накладна й товар разом), `TC-SIF-API-003` (AC-03, часткові надходження в різні дні), `TC-SIF-API-007` (AC-07, видалення рядка/звільнення покриття), `TC-SIF-API-008` (AC-08, anonymous і роль на власній локації). Усі 4 PASS у r2; [GET, cleanup та результати](r2-evidence.md). Це зачеплена регресія, а не повторне повне покриття AC-01…11.

Тестові ролі: ADMIN; локації, служба, постачальник та ресурси створюються динамічно через чинні fixtures. Нових прав/локаційної видимості фіча не додає; повний RBAC поза scope. Перегони не потрібні: вимога стосується геометрії форми; нових конкурентних записів/унікальних номерів у цих перевірках немає. Експорт/Excel не змінюється й поза scope.

## Джерела коду SUT

Fetch спочатку блокувався sandbox (`FETCH_HEAD: Permission denied`), потім успішно виконаний з дозволеним доступом до Forgejo. Обидва дерева мають незбережені зміни; checkout/merge не виконувались. Локальна `develop` не має комітів поза отриманим Forgejo `develop` (0 для обох).

| SUT | Forgejo URL | Гілка / HEAD робочого дерева | Отриманий і прочитаний develop SHA |
|---|---|---|---|
| backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | dd1fde9b06ea061702203c17b24dfb4f9b55c15e (отримано; backend код для UI-геометрії не потрібен) |
| frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 48cdefc5cf18ba4169a9e788c31791e441c1862e, прочитано через git show/grep |

Реалізаційні джерела: `SupplierInvoiceFormDialog.tsx:335` (`max-w-4xl overflow-y-auto`), `InvoiceLineFields.tsx:43` (grid із фіксованими колонками та `1fr`). Це можливі причини переповнення; розгорнутий dev SHA невідомий, код не доводить результат прогону.

## Виконання, cleanup та TCM

Підтримуваний suite `supplier-invoices`, groups `supplier-invoice-layout,supplier-invoice-adjacent` у r1/r2 та `supplier-invoice-layout` у r3/r4. Вимкнені автоматична публікація та sweep; tracked cleanup чинного fixture активний. Фактичні результати всіх чотирьох виконань імпортовані окремими записами в обидва TCM з environment=dev; readback підтверджений, unmatched/outOfScope немає.

| Прогін | PASS / FAIL / SKIP | Configuration failures | Висновок |
|---|---|---|---|
| [r1](r1-evidence.md) | 0 / 0 / 7 | 12 | Sandbox не мав DNS/доступного Chromium; UI й API arrange не почались. Cleanup hooks помилкові після невдалого setup, успішних записів ERP не було. |
| [r2](r2-evidence.md) | 7 / 0 / 0 | 0 | 4 API + 3 UI; ресурс у формі з надходження мав коротку назву. Усі tracked cleanup `errors=0`. |
| [r3](r3-evidence.md) | 1 / 1 / 0 | 0 | TC-SIF-UI-019 PASS уже з довгою назвою ресурсу зі скріншота. TC-SIF-UI-020 перервався до вимірювань: на failure screenshot сторінка Keycloak login. Це збій сесії, не доказ дефекту скролу. Cleanup обох кейсів `errors=0`. |
| [r4 — фінальний](r4-evidence.md) | 2 / 0 / 0 | 0 | Обидва UI-кейси PASS, включно з довгими назвами ресурсу/майна. На кожній ширині нуль проблем геометрії до й після прокрутки до футера. Cleanup обох `errors=0`. |

Фактична геометрія форми з довгою назвою ресурсу в r3: при 1083 px `894/894`, при 768 px `766/766`, при 1366 px `894/894` (`scrollWidth/clientWidth`). Усі поля й кнопки в горизонтальних межах; вкладених горизонтальних скролів немає. Візуально перевірено [поточну форму dev, футер, 1083 px](current-dev-1083-footer.png), порівняно з [наданим скріншотом](user-reported.png). Поточний dev не відтворює горизонтальне переповнення. Вертикальна прокрутка потрібна для довгої форми та не вважалась дефектом.

Після зміни fixture для довгої назви повторено `framework`: **193 PASS / 0 FAIL / 0 SKIP**, configuration failures=0. `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [Фактичний TestNG XML](framework-final-testng-results.xml). Початковий framework-прогін також мав 193 PASS; його історію збережено окремо.

Нові автотести додані до чинного [SupplierInvoiceFlowUiTest](../../../../src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java); геометрія та докази — у [SupplierInvoiceFlowPage](../../../../src/main/java/com/erp/pages/SupplierInvoiceFlowPage.java). Для точного тригера дозволено викликати чинне створення ресурсу [InvoiceImportFixture](../../../../src/main/java/com/erp/fixtures/InvoiceImportFixture.java): усі додаткові ресурси автоматично додаються до snapshots і cleanup.

У фінальному cleanup контрольна чернетка 251 видалена з GET 404; надходження видалене до архівації локацій; ресурси/локації/служби архівовані й повторно перевірені GET `active=false`. Жодна накладна або модель від скасованих форм не залишилась. Скасовані внесені накладні суміжних API-сценаріїв залишені як штатна історія. Чужі записи не змінювались. [Поіменні cleanup-докази](r4-evidence.md).

Повтор цільової перевірки:

```powershell
$env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD='1'
mvn test '-Denv=dev' '-Dsuite=supplier-invoices' '-Dgroups=supplier-invoice-layout' '-Dframework.browser.channel=chrome' '-Duse.database=false' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dsuite.artifact.sweep=false'
```

Результати й журнали кожного виконання збережені окремо; console evidence — Markdown із прихованими частинами session IDs. [Фінальний UI console](dev-r4-console.md), [framework console](framework-r2-console.md). Синтаксис обох нових Python-скриптів перевірено через `py_compile`; збережені TCM-поля й результати перевірені фактичним повторним читанням.

Потрібні перевірки тестового коду: suite `framework` та `RegressionSuiteCompletenessTest`. Чинний UI-клас уже включений у `supplier-invoices.xml`, `ui.xml`, `regression.xml`.

Фактичні endpoint конекторів застарілі: `tcm-ai-prod=http://tcm.lab`, `tcm-ai=http://localhost:8100`. Для читання/синхронізації використовуються погоджені AI API `http://tcm.local` та `http://localhost:18100`, project 1, з відповідними токенами без їх виведення.

Вимоги й кейси збережені та перечитані; AC-01…11 не змінені. Докази: [production readback](tcm-production-definitions.md), [stage readback](tcm-stage-definitions.md).

| TCM | Вимога / AC | Кейси |
|---|---|---|
| production | [REQ-SUPPLIER-INVOICE-FLOW](http://tcm.local/features/219), AC-12 DB 1254 | [TC-SIF-UI-019](http://tcm.local/test-cases/2899), [TC-SIF-UI-020](http://tcm.local/test-cases/2900) |
| stage | [REQ-SUPPLIER-INVOICE-FLOW](http://localhost:18100/features/149), AC-12 DB 789 | [TC-SIF-UI-019](http://localhost:18100/test-cases/1833), [TC-SIF-UI-020](http://localhost:18100/test-cases/1834) |

| Виконання ERP dev | Production TCM | Stage TCM |
|---|---|---|
| r1 — 7 SKIP, sandbox | [663](http://tcm.local/test-runs/663), [readback](invoice-horizontal-scroll-dev-20261216-r1-tcm-production-run.md) | [340](http://localhost:18100/test-runs/340), [readback](invoice-horizontal-scroll-dev-20261216-r1-tcm-stage-run.md) |
| r2 — 7 PASS | [664](http://tcm.local/test-runs/664), [readback](invoice-horizontal-scroll-dev-20261216-r2-tcm-production-run.md) | [341](http://localhost:18100/test-runs/341), [readback](invoice-horizontal-scroll-dev-20261216-r2-tcm-stage-run.md) |
| r3 — 1 PASS, 1 FAIL авторизації | [668](http://tcm.local/test-runs/668), [readback](invoice-horizontal-scroll-dev-20261216-r3-tcm-production-run.md) | [342](http://localhost:18100/test-runs/342), [readback](invoice-horizontal-scroll-dev-20261216-r3-tcm-stage-run.md) |
| r4 — 2 PASS, фінальний | [669](http://tcm.local/test-runs/669), [readback](invoice-horizontal-scroll-dev-20261216-r4-tcm-production-run.md) | [343](http://localhost:18100/test-runs/343), [readback](invoice-horizontal-scroll-dev-20261216-r4-tcm-stage-run.md) |

Повна ERP-регресія, інші браузери, мобільний viewport <768 px і зміна продуктового CSS не входили у scope. Продуктові дефекти скролу на поточному dev не підтверджені; розгорнутий SHA невідомий.
