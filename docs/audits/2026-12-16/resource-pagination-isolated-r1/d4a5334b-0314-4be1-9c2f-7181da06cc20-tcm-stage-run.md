# Verified actual run

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 317,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 317,
    "name": "AUTO CPMA-6646 resource pagination — local-isolated-dev-copy ADMIN 2026-12-16",
    "status": "COMPLETED",
    "environment": "local-isolated-dev-copy",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 58,
    "testPlanName": "AUTO TP REQ-RES-EXPORT-ID",
    "startedAt": "2026-12-16T07:35:51.353848",
    "completedAt": "2026-12-16T07:35:51.512254",
    "createdAt": "2026-12-16T07:35:51.354265",
    "items": [
      {
        "id": 18043,
        "testId": "TC-RES-XLS-ID-API-001",
        "title": "Ідентифікатор — перша колонка, старі заголовки збережено",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RES-XLS-ID-API-001",
        "executedAt": "2026-12-16T09:32:07"
      },
      {
        "id": 18044,
        "testId": "TC-RES-XLS-ID-API-002",
        "title": "ID відповідають ресурсам без зміщення метаданих",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RES-XLS-ID-API-002",
        "executedAt": "2026-12-16T09:32:22"
      },
      {
        "id": 18045,
        "testId": "TC-RES-XLS-ID-API-003",
        "title": "Неавторизований користувач не завантажує ID",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RES-XLS-ID-API-003",
        "executedAt": "2026-12-16T09:32:07"
      },
      {
        "id": 18046,
        "testId": "TC-RES-XLS-ID-UI-001",
        "title": "Реальний Excel ресурсів з UI містить Ідентифікатор першою колонкою",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RES-XLS-ID-UI-001",
        "executedAt": "2026-12-16T09:33:15"
      }
    ]
  },
  "cases": [
    {
      "id": 1685,
      "testId": "TC-RES-XLS-ID-API-002",
      "title": "ID відповідають ресурсам без зміщення метаданих",
      "description": "ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata\nСтворити активний ресурс з п’ятьма властивостями й архівований без властивостей; експортувати як ADMIN; повторити GET обох.\n\n### Діагностика дублювання 15.12.2026\n\nУ двох збережених XLSX dev-прогону 15.12.2026 звірено 471 повторений ID і 471 пропущений ID проти чистого контрольного XLSX; повторені рядки ідентичні. Усі ID та позиції повторів і набір пропущених ID збігаються з контрольованим read-only REPEATABLE READ SQL-дослідом 14.12.2026. Із 34 повних порцій по 500 збігаються 33; порція 6 відрізняється. Порції 0–8 невпорядковані, з 9 — за ID. Причина: OFFSET без ORDER BY і перехід custom Seq Scan → generic Index Scan; ORDER BY id усуває повтори й пропуски в контрольованому досліді. У свіжому Forgejo develop 874ef25b1c9163257a930993ecf9f32ff581ad02 цикл без Sort досі присутній.\nДоказ: docs/audits/2026-12-15/resource-excel-duplicates-followup-r1/report.md; машинна звірка workbook-comparison.md; початковий SQL-дослід docs/audits/2026-12-14/resource-excel-duplicates-root-cause-r1/.\nЦе діагностична примітка, не нове виконання: попередні прогони та executionStatus не переписуються. Останній API-002 PASS отриманий на іншому чистому файлі, UI-001 FAIL — на проблемному; нестабільність пояснює обидва результати.\n\n### Ретест CPMA-6646 — 15.12.2026\n\nAC-02/04/05: API-002 та UI-001 перевіряють повний набір ID проти незмінних контрольних API-вибірок до/після download; старі перевірки метаданих та унікальності збережені. API-001 — заголовки, API-003 — anonymous 401/403. AC-03: додатковий виконуваний Java SQL probe scripts/ResourceExportPaginationProbe.java --plan-transition на одному read-only REPEATABLE READ snapshot; перевірка обох типів плану, EXPLAIN, точний набір ID та негативний unordered контроль. SQL-контроль стратегії не підмінює HTTP-виклик у тій самій транзакції. Збережений UI XLSX окремо порівнюється з повним DB baseline; різночасовість прямо позначена.\nКод: ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata; ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn; ResourceExportAssertions#assertCompleteIds. Suite resource-excel-export, regression; framework XlsxColumnContractTest перевіряє виявлення дубля/пропуску на межі 500 при правильному count.\nНестабільний контроль (зміна totalElements/ID, дублі в контрольному API читанні або недоступність) блокує доказ повноти: SKIP дозволений лише після успіху оригінальних жорстких assert download, унікальності та метаданих. Повтори в самому XLSX залишають FAIL. API-контроль читається до 2000 рядків/сторінку; snapshot не імітується.\nЗвіт: docs/audits/2026-12-15/resource-pagination-20261215-r1/report.md. Фактичні результати публікуються окремим новим прогоном після виконання; історичні результати не переписуються.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
      "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
      "expectedResult": "Усі ID позитивні, непорожні та унікальні; два власні рядки точно відповідають реальним ID, назвам, одиницям, категоріям, властивостям/порожнім клітинкам і статусам. Обидва ресурси незмінні.\nCPMA-6646: Повний набір ID збігається з контрольним каталогом до/після завантаження; жодних повторів, пропусків або зайвих ID. Точні метадані активного та архівованого ресурсів збережені.",
      "tags": "resources,excel,id,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-XLS-ID-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T09:32:22",
      "executionStatusComment": null,
      "acceptanceCriterionId": 724,
      "acId": "AC-01",
      "featureDbId": 152,
      "featureId": "REQ-RES-EXPORT-ID",
      "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити активний ресурс з п’ятьма властивостями й архівований без властивостей; експортувати як ADMIN; повторити GET обох.",
          "expectedText": "Усі ID позитивні, непорожні та унікальні; два власні рядки точно відповідають реальним ID, назвам, одиницям, категоріям, властивостям/порожнім клітинкам і статусам. Обидва ресурси незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:07:32.343785",
      "updatedAt": "2026-12-16T07:35:51.454172"
    },
    {
      "id": 1684,
      "testId": "TC-RES-XLS-ID-API-001",
      "title": "Ідентифікатор — перша колонка, старі заголовки збережено",
      "description": "ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved\nВикликати GET /api/v1/export-analytics/export-resource без query/body як ADMIN.\n\n### Ретест CPMA-6646 — 15.12.2026\n\nAC-02/04/05: API-002 та UI-001 перевіряють повний набір ID проти незмінних контрольних API-вибірок до/після download; старі перевірки метаданих та унікальності збережені. API-001 — заголовки, API-003 — anonymous 401/403. AC-03: додатковий виконуваний Java SQL probe scripts/ResourceExportPaginationProbe.java --plan-transition на одному read-only REPEATABLE READ snapshot; перевірка обох типів плану, EXPLAIN, точний набір ID та негативний unordered контроль. SQL-контроль стратегії не підмінює HTTP-виклик у тій самій транзакції. Збережений UI XLSX окремо порівнюється з повним DB baseline; різночасовість прямо позначена.\nКод: ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata; ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn; ResourceExportAssertions#assertCompleteIds. Suite resource-excel-export, regression; framework XlsxColumnContractTest перевіряє виявлення дубля/пропуску на межі 500 при правильному count.\nНестабільний контроль (зміна totalElements/ID, дублі в контрольному API читанні або недоступність) блокує доказ повноти: SKIP дозволений лише після успіху оригінальних жорстких assert download, унікальності та метаданих. Повтори в самому XLSX залишають FAIL. API-контроль читається до 2000 рядків/сторінку; snapshot не імітується.\nЗвіт: docs/audits/2026-12-15/resource-pagination-20261215-r1/report.md. Фактичні результати публікуються окремим новим прогоном після виконання; історичні результати не переписуються.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
      "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
      "expectedResult": "HTTP 200, XLSX, аркуш Словник ресурсів; заголовки Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус.",
      "tags": "resources,excel,id,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-XLS-ID-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T09:32:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 724,
      "acId": "AC-01",
      "featureDbId": 152,
      "featureId": "REQ-RES-EXPORT-ID",
      "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Викликати GET /api/v1/export-analytics/export-resource без query/body як ADMIN.",
          "expectedText": "HTTP 200, XLSX, аркуш Словник ресурсів; заголовки Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус."
        }
      ],
      "createdAt": "2026-12-11T13:07:28.134677",
      "updatedAt": "2026-12-16T07:35:51.421004"
    },
    {
      "id": 1687,
      "testId": "TC-RES-XLS-ID-UI-001",
      "title": "Реальний Excel ресурсів з UI містить Ідентифікатор першою колонкою",
      "description": "ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn\nADMIN: Експорт даних → Ресурси (Довідник) → Експорт в Excel; дочекатися download, прочитати XLSX; повторний GET власних ресурсів.\n\n### Діагностика дублювання 15.12.2026\n\nУ двох збережених XLSX dev-прогону 15.12.2026 звірено 471 повторений ID і 471 пропущений ID проти чистого контрольного XLSX; повторені рядки ідентичні. Усі ID та позиції повторів і набір пропущених ID збігаються з контрольованим read-only REPEATABLE READ SQL-дослідом 14.12.2026. Із 34 повних порцій по 500 збігаються 33; порція 6 відрізняється. Порції 0–8 невпорядковані, з 9 — за ID. Причина: OFFSET без ORDER BY і перехід custom Seq Scan → generic Index Scan; ORDER BY id усуває повтори й пропуски в контрольованому досліді. У свіжому Forgejo develop 874ef25b1c9163257a930993ecf9f32ff581ad02 цикл без Sort досі присутній.\nДоказ: docs/audits/2026-12-15/resource-excel-duplicates-followup-r1/report.md; машинна звірка workbook-comparison.md; початковий SQL-дослід docs/audits/2026-12-14/resource-excel-duplicates-root-cause-r1/.\nЦе діагностична примітка, не нове виконання: попередні прогони та executionStatus не переписуються. Останній API-002 PASS отриманий на іншому чистому файлі, UI-001 FAIL — на проблемному; нестабільність пояснює обидва результати.\n\n### Ретест CPMA-6646 — 15.12.2026\n\nAC-02/04/05: API-002 та UI-001 перевіряють повний набір ID проти незмінних контрольних API-вибірок до/після download; старі перевірки метаданих та унікальності збережені. API-001 — заголовки, API-003 — anonymous 401/403. AC-03: додатковий виконуваний Java SQL probe scripts/ResourceExportPaginationProbe.java --plan-transition на одному read-only REPEATABLE READ snapshot; перевірка обох типів плану, EXPLAIN, точний набір ID та негативний unordered контроль. SQL-контроль стратегії не підмінює HTTP-виклик у тій самій транзакції. Збережений UI XLSX окремо порівнюється з повним DB baseline; різночасовість прямо позначена.\nКод: ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata; ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn; ResourceExportAssertions#assertCompleteIds. Suite resource-excel-export, regression; framework XlsxColumnContractTest перевіряє виявлення дубля/пропуску на межі 500 при правильному count.\nНестабільний контроль (зміна totalElements/ID, дублі в контрольному API читанні або недоступність) блокує доказ повноти: SKIP дозволений лише після успіху оригінальних жорстких assert download, унікальності та метаданих. Повтори в самому XLSX залишають FAIL. API-контроль читається до 2000 рядків/сторінку; snapshot не імітується.\nЗвіт: docs/audits/2026-12-15/resource-pagination-20261215-r1/report.md. Фактичні результати публікуються окремим новим прогоном після виконання; історичні результати не переписуються.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
      "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
      "expectedResult": "GET без query/body, HTTP 200, XLSX; A1=Ідентифікатор, старі колонки зсунуті вправо без втрат; точні ID/метадані активного й архівованого ресурсів, унікальні непорожні ID; ресурси незмінні.\nCPMA-6646: Повний набір ID збігається з контрольним каталогом до/після завантаження; жодних повторів, пропусків або зайвих ID. Точні метадані активного та архівованого ресурсів збережені.",
      "tags": "resources,excel,id,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RES-XLS-ID-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T09:33:15",
      "executionStatusComment": null,
      "acceptanceCriterionId": 724,
      "acId": "AC-01",
      "featureDbId": 152,
      "featureId": "REQ-RES-EXPORT-ID",
      "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN: Експорт даних → Ресурси (Довідник) → Експорт в Excel; дочекатися download, прочитати XLSX; повторний GET власних ресурсів.",
          "expectedText": "GET без query/body, HTTP 200, XLSX; A1=Ідентифікатор, старі колонки зсунуті вправо без втрат; точні ID/метадані активного й архівованого ресурсів, унікальні непорожні ID; ресурси незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:07:40.743525",
      "updatedAt": "2026-12-16T07:35:51.517184"
    },
    {
      "id": 1686,
      "testId": "TC-RES-XLS-ID-API-003",
      "title": "Неавторизований користувач не завантажує ID",
      "description": "ResourceExcelExportApiTest#anonymousCannotDownloadResourceIds\nGET /api/v1/export-analytics/export-resource без автентифікації; повторний GET власних ресурсів як ADMIN.\n\n### Ретест CPMA-6646 — 15.12.2026\n\nAC-02/04/05: API-002 та UI-001 перевіряють повний набір ID проти незмінних контрольних API-вибірок до/після download; старі перевірки метаданих та унікальності збережені. API-001 — заголовки, API-003 — anonymous 401/403. AC-03: додатковий виконуваний Java SQL probe scripts/ResourceExportPaginationProbe.java --plan-transition на одному read-only REPEATABLE READ snapshot; перевірка обох типів плану, EXPLAIN, точний набір ID та негативний unordered контроль. SQL-контроль стратегії не підмінює HTTP-виклик у тій самій транзакції. Збережений UI XLSX окремо порівнюється з повним DB baseline; різночасовість прямо позначена.\nКод: ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata; ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn; ResourceExportAssertions#assertCompleteIds. Suite resource-excel-export, regression; framework XlsxColumnContractTest перевіряє виявлення дубля/пропуску на межі 500 при правильному count.\nНестабільний контроль (зміна totalElements/ID, дублі в контрольному API читанні або недоступність) блокує доказ повноти: SKIP дозволений лише після успіху оригінальних жорстких assert download, унікальності та метаданих. Повтори в самому XLSX залишають FAIL. API-контроль читається до 2000 рядків/сторінку; snapshot не імітується.\nЗвіт: docs/audits/2026-12-15/resource-pagination-20261215-r1/report.md. Фактичні результати публікуються окремим новим прогоном після виконання; історичні результати не переписуються.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
      "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
      "expectedResult": "HTTP 401/403, без Content-Disposition; контрольні ресурси незмінні.",
      "tags": "resources,excel,id,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-XLS-ID-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T09:32:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 724,
      "acId": "AC-01",
      "featureDbId": 152,
      "featureId": "REQ-RES-EXPORT-ID",
      "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "GET /api/v1/export-analytics/export-resource без автентифікації; повторний GET власних ресурсів як ADMIN.",
          "expectedText": "HTTP 401/403, без Content-Disposition; контрольні ресурси незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:07:36.517969",
      "updatedAt": "2026-12-16T07:35:51.483907"
    }
  ],
  "readbackVerified": true
}
```
