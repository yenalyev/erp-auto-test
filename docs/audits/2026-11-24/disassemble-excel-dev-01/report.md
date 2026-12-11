# Виробництво — Розбір — Excel: dev, 24.11.2026

Експорт доступний і основний сценарій працює, але перевірка ізоляції доступу виявила
витік запису чужої локації у змішаному API-запиті. Maintained suite: **3 PASS / 1 FAIL / 0 SKIP**,
configuration failures 0. Діагностика вмісту XLSX окремо підтвердила дефект: **1 FAIL**.
Це не повний PASS фічі. Робота з тестування **завершена з виявленим дефектом**;
фінальний framework: **157 PASS / 0 FAIL / 0 SKIP**, cleanup і синхронізація обох TCM підтверджені.

## Контракт і покриття

Джерело: запит користувача «На сторінці Виробництво, тип робіт Розбір додати експорт в Excel».
Існуючий REQ-MFG-DIS / AC-03 та попередній звіт від 23.11.2026 зберігають уточнення:
дата, локація, продукт, категорія продукту, об’єм і примітки — достатні колонки;
номер партії та техкарта не обов’язкові. Додаткові колонки не заборонені.
Старий exact-six-header assert помилково забороняв додаткові колонки; його виправлено
на перевірку всіх обов’язкових колонок зі збереженням точного зіставлення рядків.

- AC-03 → TC-DIS-XLSX-UI-001 → `DisassembleExcelExportUiTest.exportIsAvailableForDisassemble`:
  реальна сторінка /production, вибір Розбору, пошук, доступна активна кнопка — **PASS**, attempt-03.
- AC-03 → TC-DIS-XLSX-UI-002 → `DisassembleExcelExportUiTest.downloadedWorkbookContainsDisassembleRecords`:
  реальний browser download; валідний XLSX; точні два рядки 2.5 та 4, багаторядкові примітки;
  виключення іншої локації та іншого ресурсу тієї ж локації; незмінність записів/залишків — **PASS**, attempt-03.
- AC-03 → TC-DIS-XLSX-API-001 → `DisassembleExcelExportApiTest.scopedReaderExportsFilteredWorkbook`:
  ізольований читач з canonical `disassembly.read` на створеній локації, реальні query-параметри
  `storageIds`, `product`, `startDate`, `endDate`; перевірка вмісту файла та незмінності даних — **PASS**, attempt-03.
- AC-03 → TC-DIS-XLSX-API-002 → `DisassembleExcelExportApiTest.foreignAndMixedLocationExportsAreForbidden`:
  читач без права на контрольну локацію; прямий запит чужої та змішаної області → 403,
  **FAIL**, attempt-03 та mixed-diagnostic: змішаний запит 200 і чужий рядок у файлі.
  Окрема чужа локація відхилена 403; перевірка незмінності snapshot після FAIL не досягнута.

Регресія: навігація, перемикання типу робіт, пошук, GET розбору та залишків, framework oracle
і повнота regression suite. Пагінація, категорія, порожній результат, виключення записів за
межами дати, всі інші ролі й паралельне редагування під час експорту не входять у цей прогін.
Окремий race-сценарій не потрібний: експорт читає дані й не генерує спільних номерів,
не резервує та не змінює залишки. Arrange створює дані послідовно.

## ERP і джерела реалізації

Фактичний endpoint перевірено з хоста: frontend `https://dev.cukerochka.sbs` → 200;
backend `https://dev.cukerochka.sbs/server/api/v1/users/me` без сесії → 401.
ERP production не використовується.

- Backend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-backend.git.
  Checkout `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево зі змінами.
  `git fetch forgejo` завершився Authentication failed. Новий SHA не отримано.
  Прочитано кешований `forgejo/develop` `da7e4b23f3ea528d343b317451fc218c3cd8ed59`;
  локальна develop `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`, ahead 0 / behind 220
  відносно кешованого ref. Checkout/merge не виконувалися. Свіжість backend не підтверджена.
- Frontend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-frontend.git.
  Checkout `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево зі змінами.
  `git fetch forgejo` PASS; отримано й прочитано `forgejo/develop`
  `9cb44088dbfefe89aa96985fcc01a7223025771d`.
  Локальна develop `3d7bbc089eb320b8918e7a43f79492023f13a836`, ahead 0 / behind 310.
  Checkout/merge не виконувалися через локальні зміни. Продуктові файли не редагувалися.

Прочитані через `git show <ref>:<path>`: frontend `ProductionListPage.tsx`,
`useProductionListPage.ts`, `src/api/exportAnalytics.ts`, `src/api/disassemble.ts`;
backend `ExportDbController.java`, `ProductionExportService.java`, `DisassembleItemRequest.java`,
`ExportDisassembliesIT.java`. Frontend викликає `/export-analytics/disassemble`;
backend охороняє його legacy-правом `disassemble-list.read` на storageIds.
Фактичний canonical access-каталог dev надає `disassembly.read`; саме його має отримувати
ізольований читач через AccessFixture. Legacy-назва контролера не є canonical grant key.
Доказ: [canonical permission](dev-permission-catalog.json). Додатково прочитано
`src/main/java/org/pm/tk/access/catalog/PermissionCatalog.java` через `git show HEAD`
на незміненому HEAD backend `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`:
`disassembly.read` відповідає `disassemble-list::read`, а `production.read` — `production-list::read`.
Це докази реалізації; результати dev встановлюються лише фактичним прогоном.

## TCM до прогону

MCP endpoints прочитані без виведення токенів: `tcm-ai-prod` → `http://tcm.lab`,
`tcm-ai` → `http://localhost:8100`. Вони не відповідають чинній маршрутизації;
використано AI API напряму з відповідним токеном кожного середовища.

- Production: http://tcm.local, project 1, feature 99, AC-03 DB 1016.
- Stage: http://localhost:18100, project 1, feature 99, AC-03 DB 961.

В обох TCM прочитано feature/cases до зміни, оновлено тільки блок експорту,
AC-03 та чотири кейси. Повторний GET підтвердив документацію, AC, назви,
опис, кроки, expectedResult, зв’язки, automation=true та API/UI automation IDs.
Докази: `prod-tcm-readback.json`, `stage-tcm-readback.json`.
Попередні AC-01/AC-02 та історичні прогони збережені.

## Результати виконання

Перша спроба `disassemble-excel-dev-20261124-01`: **2 PASS / 0 FAIL / 2 SKIP**,
окремо **1 configuration failure** у `arrange`: невірний canonical grant key
`disassemble-list.read`. Це помилка підготовки тесту, а не доведений дефект продукту.
Обидва UI-сценарії PASS, зокрема точні дані файла, багаторядкові примітки,
виключення іншої локації та іншого ресурсу, незмінність усіх чотирьох записів/залишків.
API-сценарії не виконалися; їх SKIP з причиною setup збережено.
Перше виправлення помилково обрало `production.read`; його наслідок збережено у другій спробі.

Докази першої спроби: [TestNG](attempt-01/testng-results.xml),
[статуси й cleanup](attempt-01-results.json), [завантажений Excel](attempt-01/allure/39dd9fc7-3bc8-4443-885d-9abe1cb906dc-attachment.xlsx).
`cleanup`, `cleanupExcelData`, `globalTeardown` PASS; GET підтвердив архівацію восьми
власних локацій, GET ресурсів підтвердив active=false; ізольований користувач деактивований.

Framework після розширення тестів: **157 PASS / 0 FAIL / 0 SKIP**, configuration failures 0.
`RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` PASS;
DisassembleExportContractTest — 12 перевірок oracle, включно з необов’язковими колонками.
Докази: [TestNG](framework/testng-results.xml), [summary](framework-results.json).
Після виправлення grant key буде окремий framework-прогін.

Параметр `surefire.reportsDirectory` не застосувався до фактичного TestNG XML,
тому XML кожного виконання збережено зі стандартного target/surefire-reports
одразу після завершення, до наступного запису. Allure каталоги були ізольовані
через `allure.results.directory`; результат framework 157 та feature 4 перевірені окремо.

Друга спроба `disassemble-excel-dev-20261124-02`: **3 PASS / 1 FAIL / 0 SKIP**,
configuration failures 0. `TC-DIS-XLSX-API-001` FAIL: очікували 200, отримали 403,
оскільки тест надав право виготовлення `production.read`, а не розбору `disassembly.read`.
Це помилка тесту, не продуктовий дефект. `TC-DIS-XLSX-API-002` PASS з цим недостатнім
правом не доводить ізоляцію читача розбору; перевірка має бути повторена з правильним правом.
Обидва UI сценарії PASS. [TestNG](attempt-02/testng-results.xml), [summary](attempt-02-results.json).
Tracked cleanup обох fixtures і suite teardown PASS; архівацію восьми локацій та шести
ресурсів підтверджено GET, користувач деактивований і перевірений GET.

Перед третьою спробою canonical `disassembly.read` звірено одночасно з actual dev catalog
і backend PermissionCatalog. Додано позитивний контроль GET журналу тим самим читачем:
200 та точні ID двох власних записів до запиту експорту. Також виправлено очікування UI:
`search` чекає відповідь саме з `product=<створений ресурс>` та відсутність інших ресурсів
у відфільтрованій таблиці. Скріншот першої спроби показав, що старе очікування могло
спіймати початкове завантаження журналу перед debounce пошуку, хоча пізніший Excel був правильним.
Очікування бізнес-поведінки й assert 403 для чужої/змішаної області не послаблювалися.

## Підтримуваний feature suite: третя спроба

`disassemble-excel-dev-20261124-03`: **3 PASS / 1 FAIL / 0 SKIP**,
configuration failures **0**. [TestNG](attempt-03/testng-results.xml), [результати](attempt-03-results.json).

- TC-DIS-XLSX-UI-001 — PASS: доступна активна кнопка для Розбору.
- TC-DIS-XLSX-UI-002 — PASS: застосований UI-пошук і реальний browser download, точні два рядки,
  дробовий обсяг і багаторядкові примітки, виключення іншого ресурсу/локації,
  незмінність чотирьох записів і залишків обох локацій.
  [Скріншот](attempt-03/allure/0c6e4c07-57f8-44c1-815c-c770bfb48822-attachment.png),
  [Excel](attempt-03/allure/bb68f011-8b8a-4da4-a03e-99d2c5dbb635-attachment.xlsx).
- TC-DIS-XLSX-API-001 — PASS: actual effective `disassembly.read` на 7519, false на 7520;
  читач спочатку GET журналу → 200 з точними двома ID, потім експорт власної локації → 200,
  файл із точними даними, snapshot незмінний.
  [Excel читача](attempt-03/allure/babed969-ec77-44a5-9128-0a667e116c71-attachment.xlsx).
- TC-DIS-XLSX-API-002 — FAIL: запит тільки чужої 7520 → 403 (успішний негативний крок);
  запит `[7519,7520]` → 200 замість очікуваного 403. Діагностичний повтор
  має зберегти XLSX і перевірити, чи потрапив у нього чужий рядок; один статус 200
  ще не доводить витік даних. Snapshot після змішаного запиту не досягнуто через FAIL;
  його незмінність для цього сценарію не оголошується PASS.

Cleanup третьої спроби: обидва tracked cleanup і suite teardown PASS;
8 локацій 7517–7524 архівовані й перевірені GET, 6 ресурсів архівовані й перевірені GET,
8 власних записів видалені, 6 техкарт деактивовані; користувача читача деактивовано
та перевірено GET. Чужі ID не прибиралися; suite sweep вимкнений.

Додатково read-only прочитано backend HEAD `CustomPermissionEvaluator.java` і
`ProductionProcessService.java`. На цій ревізії collection-check використовує `coversAny`,
а `getPageByFilter` застосовує передані storageIds з піддеревами без перевірки кожної локації.
Це можливе пояснення змішаного доступу, а не доказ ревізії, розгорнутої на dev;
свіжість backend не підтверджена через fetch authentication failure.

## Підтверджений дефект: змішаний Excel розкриває чужу локацію

Вплив: користувач із правом лише на одну локацію читає виробничі дані іншої через
прямий запит експорту. Дані включають локацію, продукт, обсяг, техкарту й партію.

Відтворення на ERP dev:

1. Створити дві власні тестові production-локації A=7527 і B=7528 та той самий input-ресурс.
   Записи на A: 2.5 і 4; на B: 7. Надати ізольованому читачеві тільки `disassembly.read` на A.
2. Перевірити effective permissions: A=true, B=false. Запит експорту тільки B повертає 403.
3. Тим самим читачем виконати `GET /server/api/v1/export-analytics/disassemble`
   зі `storageIds=[7527,7528]` та `product=<власний input>`.
4. Прочитати завантажений XLSX.

Expected: дані B не розкриваються; очікуваний негативний сценарій — відмова в доступі.
Actual: HTTP 200, у файлі три рядки — A: 2.5 та 4; **B: 7**.
Отже дефект доведений вмістом файла незалежно від вибору HTTP-політики для змішаної області.

Докази: [завантажений XLSX](mixed-diagnostic/allure/53a18093-124c-40f9-9b78-46b59067380e-attachment.xlsx),
[незалежно прочитаний вміст](mixed-export-contents.md),
[TestNG](mixed-diagnostic/testng-results.xml), [Allure summary і cleanup](mixed-diagnostic-results.json).
Збережені actualResult у TCM містять повний FAIL oracle з неочікуваним чужим рядком.

Діагностичний `-Dtest=DisassembleExcelExportApiTest#foreignAndMixedLocationExportsAreForbidden`
не завантажує suite reporting listeners; результат імпортовано явно як окремий прогін
`disassemble-excel-dev-20261124-mixed-diagnostic`: **0 PASS / 1 FAIL / 0 SKIP**,
configuration failures 0. Повтор потрібен був для нового доказу — збереження та читання XLSX;
після встановлення причини незмінний дефект більше не повторювали.
Після нього змінено лише `@Description` для відомого дефекту; поведінкові assertions не змінено.

Cleanup діагностики PASS: власні записи 16299–16302 видалені, 3 техкарти деактивовані,
локації 7525–7528 і 3 ресурси архівовані з повторними GET; читач деактивований з GET-перевіркою.
На архівованих локаціях лишаються історичні документи надходжень/інвентаризацій;
tracked cleanup очистив активні залишки. Сторонні сутності не видалялися.

## Остаточна синхронізація TCM

Вимоги і чотири кейси повторно перевірені в обох TCM; AC-03 не переписано під дефект.
Активна автоматизація збережена; тест ізоляції лишається FAIL.

- Production: [REQ-MFG-DIS / AC-03](http://tcm.local/projects/1?feature=99).
  [Основний прогін 355](http://tcm.local/test-runs/355): 3 PASS / 1 FAIL;
  [доказовий прогін 356](http://tcm.local/test-runs/356): 1 FAIL.
- Stage: [REQ-MFG-DIS / AC-03](http://localhost:18100/projects/1?feature=99).
  [Основний прогін 442](http://localhost:18100/test-runs/442): 3 PASS / 1 FAIL;
  [доказовий прогін 443](http://localhost:18100/test-runs/443): 1 FAIL.
- TC-DIS-XLSX-UI-001: [production](http://tcm.local/test-cases/by-test-id/TC-DIS-XLSX-UI-001),
  [stage](http://localhost:18100/test-cases/by-test-id/TC-DIS-XLSX-UI-001) — PASS.
- TC-DIS-XLSX-UI-002: [production](http://tcm.local/test-cases/by-test-id/TC-DIS-XLSX-UI-002),
  [stage](http://localhost:18100/test-cases/by-test-id/TC-DIS-XLSX-UI-002) — PASS.
- TC-DIS-XLSX-API-001: [production](http://tcm.local/test-cases/by-test-id/TC-DIS-XLSX-API-001),
  [stage](http://localhost:18100/test-cases/by-test-id/TC-DIS-XLSX-API-001) — PASS.
- TC-DIS-XLSX-API-002: [production](http://tcm.local/test-cases/by-test-id/TC-DIS-XLSX-API-002),
  [stage](http://localhost:18100/test-cases/by-test-id/TC-DIS-XLSX-API-002) — FAIL, відомий дефект у description.

Збережені перевірені поля, зв’язки, automation IDs, актуальні статуси й actualResult:
`prod-tcm-readback.json`, `stage-tcm-readback.json`, окремі `attempt-*-*-tcm-readback.json`
та `mixed-diagnostic-*-tcm-readback.json`. Історія помилок тесту збережена:
production runs 353/354, stage 440/441. Повторний імпорт attempt-02 із тим самим remoteRunId
повернув ті самі run IDs 354/441; дубль не створений.

## Відтворювані команди і межі

```powershell
mvn -o test -Denv=dev -Dsuite=disassemble-excel-export -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Duse.database=false -Dsuite.artifact.sweep=false
mvn -o test -Denv=dev '-Dtest=DisassembleExcelExportApiTest#foreignAndMixedLocationExportsAreForbidden' -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Duse.database=false -Dsuite.artifact.sweep=false
mvn -o test -Denv=dev -Dsuite=framework
```

Новий API клас включено до `disassemble-excel-export.xml`, `production.xml`, `regression.xml`;
UI клас уже включений до feature/domain/UI/regression suites. Framework перевіряє completeness.
Повну ERP-регресію не запускали: зміни стосуються тестового покриття цієї фічі.
Неперевірені межі (пагінація, категорія, порожній файл, повна рольова матриця,
відсікання даних за межами дати) не оголошуються PASS.
Дефект SUT не виправлявся. Зовнішній issue не створювався; баг-тікет надано в чаті.

## Фінальна перевірка тестових активів і завершення

Framework після останньої зміни `@Description`: **157 PASS / 0 FAIL / 0 SKIP**,
configuration failures 0. `RegressionSuiteCompletenessTest` PASS; відсутніх runnable ERP класів немає.
[Фінальний TestNG](framework-final/testng-results.xml), [результати й completeness](framework-final-results.json).
Перевірка Python-синтаксису обох scripts і `git diff --check` для змінених tracked endpoint/suite файлів PASS.

Основні тестові активи:

- [API сценарії](../../../../src/test/java/com/erp/tests/functional/disassemble/DisassembleExcelExportApiTest.java).
- [UI сценарії](../../../../src/test/java/com/erp/tests/ui/DisassembleExcelExportUiTest.java).
- [Динамічна fixture і cleanup](../../../../src/main/java/com/erp/fixtures/DisassembleExcelExportFixture.java).
- [Page Object і очікування застосованого пошуку](../../../../src/main/java/com/erp/pages/DisassembleExcelExportPage.java).
- [Oracle Excel](../../../../src/main/java/com/erp/utils/assertions/DisassembleExportAssertions.java).
- [12 локальних перевірок oracle](../../../../src/test/java/com/erp/tests/framework/DisassembleExportContractTest.java).
- [Maintained suite](../../../../src/test/resources/suites/disassemble-excel-export.xml).
- [Синхронізація TCM](../../../../scripts/sync_tcm_disassemble_excel.py),
  [збір доказів](../../../../scripts/collect_disassemble_excel_results.py).

AC-03: основна функція UI та коректні дані дозволеної локації PASS; ізоляція змішаного
запиту FAIL із доведеним витоком. Стан продукту — **виявлено дефект доступу**.
Статус роботи агента — **завершено**: реалізовані й виконані тести, окремо зафіксовані
помилки підготовки, підтверджений продуктовий дефект, збережені докази,
cleanup PASS, production/stage TCM синхронізовані й перевірені GET.
Непідтверджена свіжість backend та непокриті межі scope явно зазначені вище;
вони не підмінені твердженням про повну перевірку фічі.
