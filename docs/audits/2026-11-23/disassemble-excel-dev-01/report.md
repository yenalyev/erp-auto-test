# Виробництво → Розбір → Excel — dev, 23.11.2026

## Контракт та scope

Джерело: вимога користувача «На сторінці Виробництво, тип робіт Розбір додати експорт в Excel».
REQ-MFG-DIS / AC-03: у цьому типі робіт доступний експорт даних журналу в Excel.
Користувач уточнив 23.11.2026: поточного набору колонок достатньо — дата, локація, продукт,
категорія продукту, об’єм, примітки. Номер партії й техкарта не потрібні.
Назва аркуша, точний порядок колонок, порожній результат і окремі права експорту не задані.
Тести діють як ADMIN на власних локаціях; перевірки ролей потребують доступного контракту API експорту.

## Покриття AC та фактичні докази

- AC-03 → TC-DIS-XLSX-UI-001 → `DisassembleExcelExportUiTest.exportIsAvailableForDisassemble`:
  реальний перехід на /production, вибір Розбору, пошук власної партії, активна кнопка Excel. **PASS**.
  Доказ: [скріншот](attempt-02/f8128c1a-4f95-4fbb-a983-48736f08c737-attachment.png).
- AC-03 → TC-DIS-XLSX-UI-002 → `DisassembleExcelExportUiTest.downloadedWorkbookContainsDisassembleRecords`:
  browser download, валідний XLSX, погоджені шість колонок, точні два записи 2.5 та 4, інша локація виключена,
  повторний GET записів і залишків обох локацій. **PASS**.
  Докази: [стан журналу](attempt-02/b0ecab11-c4f5-4043-9452-c9e630cbf41d-attachment.png),
  [завантажений XLSX](attempt-02/d44640f9-7efc-4b86-aa65-9928e83cf68d-attachment.xlsx),
  [TestNG](attempt-02/testng-results.xml); у Allure result збережено успішний assertion exact rows та знімків до/після.
- Зачеплена регресія: відкриття журналу, тип робіт і пошук є передумовами обох сценаріїв;
  UI-кроки не підмінені прямими API-запитами.
- Перегони: експорт є читанням, не змінює залишків, резервів або унікальних номерів;
  конкурентний сценарій не потрібний. Створення записів використовується лише для arrange.
- Пагінація, дата/категорія, порожній результат, RBAC експорту — не перевірені цим мінімальним scope;
  це межі цього прогону з ADMIN, двома записами обраної локації та одним контрольним записом іншої локації.
  Вони не оголошуються PASS. Перевірка пошуку засвідчує позитивний запит за ресурсом,
  але не перевіряє виключення іншого ресурсу в тій самій локації.

## Середовище та ревізії

- ERP frontend: https://dev.cukerochka.sbs — HTTP 200.
- Backend: https://dev.cukerochka.sbs/server; GET /api/v1/users/me без сесії → 401.
- tk: гілка `codex/planerka`, прочитаний HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`;
  кешований origin/develop `e135111830cb2f6f9d4a34700df91d83942a075a`.
  Робоче дерево зі змінами. Fetch не завершився й був зупинений; checkout/merge не виконувались.
  Свіжість коду не підтверджена. Локальна develop відстає від кешованої remote на 58 комітів, локальних поза нею немає.
- tk-ui: гілка `codex/planerka`, прочитаний HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`;
  origin/develop після успішного fetch `077c4e3e165461cf0c68d9b82929bbb4653daa46`.
  Робоче дерево зі змінами; checkout/merge заборонений процедурою. Локальна develop відстає на 87 комітів.
- Прочитаний frontend: ProductionListPage.tsx рендерить кнопку тільки за productionType === production;
  useProductionListPage.ts викликає лише exportProductionList (/export-analytics/production).
  Це доказ реалізації локальної ревізії; розгортання встановлює лише фактичний UI-прогін.

## TCM

Local: http://localhost:18100, project 1. [REQ-MFG-DIS / AC-03](http://localhost:18100/projects/1?feature=99)
(feature 99, AC 961), два runnable кейси;
збережені поля, зв'язки та automation=true перевірені повторним GET у `local-tcm-readback.json`.
`tcm-ai` налаштований на :8100, тому для local використано AI API явно на :18100.
Production: http://tcm.lab, project 1, MCP tcm-ai-prod двічі повернув fetch failed;
окремий запит з хоста — DNS No such host is known. Синхронізація production заблокована.
Поточні production-записи не прочитані, зміни не виконувались.
Невиконано: перенесення уточненого контракту AC-03, двох кейсів та обох прогонів у production TCM.
Умова продовження: доступний DNS/HTTP endpoint http://tcm.lab для tcm-ai-prod.

Local readback підтвердив зв'язки й статуси обох прогонів:

- [TC-DIS-XLSX-UI-001](http://localhost:18100/test-cases/by-test-id/TC-DIS-XLSX-UI-001),
  [TC-DIS-XLSX-UI-002](http://localhost:18100/test-cases/by-test-id/TC-DIS-XLSX-UI-002): ACTIVE, automation=true.
- [Прогін 421](http://localhost:18100/test-runs/421) — перша спроба: 1 PASS / 1 FAIL / 0 SKIP;
  причина первинного FAIL пояснює подальше уточнення контракту.
- [Прогін 422](http://localhost:18100/test-runs/422) — фінальний: 2 PASS / 0 FAIL / 0 SKIP,
  середовище **ERP dev**, suite disassemble-excel-export.
  Після імпорту кейси повторно прочитані: поточний executionStatus обох — PASS.
- Збережені дані: `attempt-01-tcm-readback.json`, `attempt-02-tcm-readback.json`,
  payload обох спроб містить стабільні remoteRunId для повторного імпорту без дублів.
  Автоматичну публікацію suite listener вимкнено, бо dev-конфіг спрямована на недоступний production TCM;
  фактичні результати імпортовано через підтримуваний local API з перевіркою GET.

## Історія першої спроби

attempt-01, 14:26–14:27 Europe/Kyiv: 1 PASS, 1 FAIL, 0 SKIP, 0 configuration failures.
Кнопка доступна, файл «Розбирання.xlsx» завантажено. FAIL був через зайвий assert на номер партії,
який відсутній у файлі. Після явного уточнення користувача цей assert виправлено;
це не підтверджений продуктовий дефект. Історію та первинні докази збережено в `attempt-01/`.
Локальний frontend не відповідає поведінці dev: деплой підтверджує експорт Розбору.
Cleanup: видалені власні записи 16269–16271, деактивовані техкарти та ресурси 7098/7099;
GET підтвердив active=false для всіх чотирьох локацій 7199–7202. Configuration cleanup PASS.

## Результати

Фінальна спроба attempt-02, 14:32–14:33 Europe/Kyiv: **2 PASS / 0 FAIL / 0 SKIP**,
configuration failures **0**. Продуктових дефектів у виконаному scope не підтверджено.
Перевірено реальний UI download валідного XLSX, шість погоджених колонок, повний точний склад двох
очікуваних рядків (включно з числовими 2.5 та 4), відсутність контрольного рядка іншої локації,
незмінність трьох записів та залишків input/output обох локацій після експорту.
Примітки перевірено в порожньому стані; непорожній/багаторядковий коментар у ERP цим прогоном не перевірений.

Тестові активи:

- `src/test/java/com/erp/tests/ui/DisassembleExcelExportUiTest.java` — 2 сценарії з @TestCaseId та скріншотами;
- `src/main/java/com/erp/fixtures/DisassembleExcelExportFixture.java` — власні parent/source/production-локації,
  ресурсні дані, snapshot і cleanup; без OWNER_1, конфігураційних ID або resolveParentUnit;
- `src/main/java/com/erp/pages/DisassembleExcelExportPage.java` — справжні UI-дії й browser download;
- `src/main/java/com/erp/utils/assertions/DisassembleExportAssertions.java` — перевірка XLSX через POI;
- класи зареєстровані в maintained disassemble-excel-export, production, ui та regression suites;
- `DisassembleExportContractTest`: 11 framework перевірок oracle відкидають хибні дати, чужі локації/ресурси,
  категорії, об'єми, текстові числа, невірні примітки, дублікати, порожні дані та відсутню колонку.

Команди (усі ERP-запуски з -Denv=dev; use.database=false):

```powershell
mvn -o test-compile -DskipTests
mvn -o test -Denv=dev -Dsuite=disassemble-excel-export -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Duse.database=false
mvn -o test -Denv=dev -Dsuite=framework
```

Фінальний framework suite: **156 PASS / 0 FAIL / 0 SKIP**, у тому числі
`RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.
[TestNG framework](framework-final/testng-results.xml), `framework-results.json` та Allure result-файли
в `framework-final/` підтверджують виконання. `git diff --check` для змінених suite-файлів — без помилок.
Повну ERP-регресію не запускали: зміни стосуються лише нового покриття експорту.

Cleanup фінальної спроби: `cleanupExcelData` і suite teardown PASS; всі чотири власні локації
7203–7206 архівовані, active=false підтверджено повторним GET. Власні записи Розбору видалені,
техкарти деактивовані (HTTP status перевірено), ресурси 7100/7101 передані на деактивацію.
Cleanup обмежений створеними цим JVM ID, чужі дані не видалялись.
Доказ: `attempt-02/cleanup.json` з Allure-кроками та GET архівації локацій.
Історичні записи надходження/інвентаризації лишаються історією на архівованих тестових локаціях;
це не активні складські залишки.

## Висновок

Продукт: погоджений основний сценарій AC-03 на dev пройшов; це не висновок про всі ролі й граничні умови.
Статус роботи агента: **частково виконано**, оскільки production TCM недоступний.
Автотести, dev-прогони, framework, докази, cleanup локацій та local TCM завершені.
Баг-тікет не оформлюється: первинний FAIL усунуто після уточнення контракту, продуктовий дефект не доведений.
