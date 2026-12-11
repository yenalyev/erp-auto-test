# Розбір: ізоляція Excel-експорту — dev, 24.11.2026

## Контракт та покриття

Джерело: опис дефекту користувача від 24.11.2026. Користувач має effective
`disassembly.read` лише на A; на B — false. Для одного ресурсу A містить записи
2.5 і 4, B — 7. Експорт не має розкривати B. Змішаний запит може повертати
403 або 200 із точними записами дозволеної A. Вимогу обов'язкового 403 для
змішаного запиту з попереднього тесту уточнено за поточним контрактом.

- REQ-MFG-DIS / AC-03 → TC-DIS-XLSX-API-002 →
  `DisassembleExcelExportApiTest.foreignAndMixedLocationExportsDoNotDiscloseData`:
  **PASS**: B окремо, [A,B], [B,A], [A,A,B] повернули 403;
  повторні effective permissions і snapshot чотирьох записів та залишків обох локацій незмінні.
- AC-03 → TC-DIS-XLSX-API-001 → `scopedReaderExportsFilteredWorkbook`:
  **PASS**: позитивний контроль A, точні 2.5/4, resource/date filters, notes,
  виключення контрольного ресурсу й B, незмінність snapshot.
- AC-03 → TC-DIS-XLSX-UI-001 / UI-002 → `DisassembleExcelExportUiTest`:
  **2 PASS**: реальна кнопка і browser download із перевіркою XLSX.
- Framework suite та `RegressionSuiteCompletenessTest`: **157 PASS**, відсутніх класів немає.

Усі локації, parent/source, ресурси, техкарти, записи й reader створюються
динамічно через чинні fixtures. ADMIN лише для arrange/cleanup/контрольних GET;
рольовий експорт виконує ізольований reader. Використаний fixture не викликає
legacy `DisassembleFixture.prepareContext()` із конфігураційним owner storage.
Cleanup відстежує лише власні ID; архівація локацій/ресурсів і reader перевіряється GET.

Конкурентний сценарій не потрібний: предмет перевірки — read-only експорт;
він не змінює залишки, не резервує й не генерує номер зі спільного стану.
Arrange послідовний. Повна матриця ролей, omitted storageIds, порожній результат,
пагінація й конкурентне редагування не входять у цей вузький ретест.

## Актуальність SUT

- Backend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-backend.git.
  Checkout `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`,
  робоче дерево зі сторонніми змінами. Fetch `forgejo` успішний; отримано й
  прочитано `forgejo/develop` `5324625b61cdfbc86fd987097c15b187597cd6c7`.
  Локальна develop `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`: ahead 0 / behind 231.
- Frontend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-frontend.git.
  Checkout `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`,
  робоче дерево зі сторонніми змінами. Fetch `forgejo` успішний; отримано й
  прочитано `forgejo/develop` `8e98c4c0fd4f7e2fcbbefd6c4cb82b15e67aec5d`.
  Локальна develop `3d7bbc089eb320b8918e7a43f79492023f13a836`: ahead 0 / behind 318.

Через локальні зміни checkout/merge не виконувалися. Читання через `git show` /
`git grep forgejo/develop`; продуктові файли не змінювалися. Backend
`ExportDbController.exportDisassembleFiltered` використовує `hasPermissionForAll`,
який перевіряє `coversEvery` та required feature кожної локації. Це доказ коду,
а не стану розгортання dev. Frontend `exportAnalytics.ts` та
`useProductionListPage.ts` передають storageIds, product, categoryId, startDate, endDate.

## TCM до прогону

Фактичні MCP endpoints з конфігурації: production `http://tcm.lab`, stage
`http://localhost:8100`; вони застарілі. Використовується AI API за чинними
адресами, без виведення токенів.

Stage `http://localhost:18100`: REQ-MFG-DIS (99), AC-03 (961), чотири наявні кейси
оновлено без дублів; повторний GET перевірив документацію, AC, кроки, expectations,
automation=true і зв'язки. Доказ: [stage readback](pre-run/stage-tcm-readback.json).
Production `http://tcm.local`: перший GET не виконався через DNS `getaddrinfo failed`,
зокрема поза sandbox. Об'єкти не змінено; sync потребує доступності чинного hostname.

## Результати

**Продукт:** описаний витік на поточному dev не відтворюється. Для всіх чотирьох
запитів із недоступною B сервер відмовляє в доступі (403). Дозволена A експортується
з 200 та точними двома записами 2.5 і 4. Це результат вузького ретесту, а не повна
перевірка всієї моделі доступу. SHA фактично розгорнутого dev не визначався.

**Агент:** погоджений scope завершено; production TCM відкладено за явною вказівкою
користувача після повідомлення про недоступність сервісу. Пакет змін збережено для пізнішої публікації.

Feature suite `disassemble-excel-export`: **4 PASS / 0 FAIL / 0 SKIP**, configuration
failures **0**. Фактичні endpoints: frontend 200, backend `/users/me` без сесії 401;
доказ — [endpoints.json](endpoints.json). ERP production не тестувався.

API-локації: A=7593, B=7594; записи 16303/16304 на A та 16305 на B;
контроль іншого ресурсу — 16306. Reader має effective disassembly.read на A=true,
B=false до і після запитів. Для B, [A,B], [B,A], [A,A,B] статус 403; файл не видано.
Вміст позитивного експорту A перевірено Apache POI, зокрема точні числові обсяги та примітки.

- [Фактичні результати й cleanup](feature-results.json).
- [Feature TestNG](feature/testng-results.xml), [лог](feature/maven.log).
- [API Excel](feature/allure/33bf7432-f70f-4473-9d00-b0aca811d760-attachment.xlsx).
- [UI Excel](feature/allure/1279b5cc-0d84-45f7-ab3b-6f1110bc2c8b-attachment.xlsx).
- Allure містить окремий доказ HTTP-статусу кожного варіанта scope та чотири UI-скріншоти.

## Framework

Початкова спроба в sandbox не завершила suite: локальні HTTP mock-сервери
`HttpClientInfrastructureTest.startLocalServer` і `TcmReportListenerTest.startLocalTcm`
отримали `Unable to establish loopback connection`. Збережені проміжні Allure містять
22 passed / 17 skipped / 2 broken configuration-записи; це **не завершений прогін**
і не дефект ERP. Власний заблокований процес завершено; сторонні процеси не чіпалися.
Докази: [початкові артефакти](framework-sandbox-attempt/maven.log).

Повтор підтримуваного `framework` suite з доступом до localhost і вже скомпільованими
класами: **157 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**.
`RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.
Докази: [результати](framework-results.json), [TestNG](framework/testng-results.xml),
[лог](framework/maven.log). API-клас уже зареєстрований у feature/production/regression suites;
UI-клас — у feature/production/UI/regression suites. Повна ERP-регресія поза scope.

## Cleanup

API `cleanup`, UI `cleanupExcelData`, suite `globalTeardown` — PASS.
Видалено вісім власних записів розбору, деактивовано шість техкарт;
GET підтвердив архівацію восьми власних локацій і шести ресурсів, вимкнення reader.
Основний і контрольний snapshot не змінився після export. Suite-wide orphan sweep
вимкнено; очищалися лише tracked артефакти цього виконання. Докази в
[feature-results.json](feature-results.json) і Allure cleanup containers.

## TCM після прогону та відкладена публікація

Stage: [прогін 450](http://localhost:18100/test-runs/450), environment=dev,
**4 PASS**; GET-readback підтвердив результати, зв'язки, automation IDs та executionStatus.
REQ-MFG-DIS (99), AC-03 (961), тексти чотирьох наявних кейсів також перевірені повторним GET:
[збережений readback](stage-tcm-readback.json).

- [Вимога та AC через AI API](http://localhost:18100/api/ai/projects/1/features/REQ-MFG-DIS).
- [API-001](http://localhost:18100/test-cases/by-test-id/TC-DIS-XLSX-API-001).
- [API-002](http://localhost:18100/test-cases/by-test-id/TC-DIS-XLSX-API-002).
- [UI-001](http://localhost:18100/test-cases/by-test-id/TC-DIS-XLSX-UI-001).
- [UI-002](http://localhost:18100/test-cases/by-test-id/TC-DIS-XLSX-UI-002).

Production `http://tcm.local`: не синхронізовано, сервіс недоступний; користувач явно
попросив зберегти зміни й заповнити пізніше. Пакет містить узгоджений блок документації,
AC-03, чотири кейси та фактичні результати з незмінним remoteRunId;
облікових даних у ньому немає. [Пакет](pending-production-tcm.json),
[пам'ятка продовження](pending-production-tcm.md). Історичні прогони не перезаписувалися.

## Відтворення

Java 21 (`corretto-21.0.9`); ізольовані каталоги `test.output.directory` та
`allure.results.directory`. Команди без секретів:

```powershell
mvn -o test -Denv=dev -Dsuite=disassemble-excel-export -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Duse.database=false -Dssh.enabled=false -Dsuite.artifact.sweep=false
mvn -o test -Denv=dev -Dsuite=framework -Dtcm.enabled=false -Dgoogle.sheets.enabled=false
```

Фактичний повтор framework виконував `mvn -o surefire:test` з тим самим suite й
`test.output.directory`, використовуючи класи завершеної компіляції. Застарілий
`surefire.reportsDirectory` не змінив вихідний каталог; оригінальні XML взято з
`surefire-reports` та скопійовано в evidence-каталоги без зміни вмісту.
