# TCM actual run readback

```json
[
  {
    "endpoint": "http://tcm.local",
    "feature": "REQ-RES-SERVICE",
    "imported": {
      "runId": 580,
      "matched": 9,
      "created": 9,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "run": {
      "id": 580,
      "name": "AUTO CPMA-1298 ресурси та суміжні сценарії dev",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 119,
      "testPlanName": "AUTO TP REQ-RES-SERVICE",
      "startedAt": "2026-12-14T11:29:18.502588",
      "completedAt": "2026-12-14T11:29:18.928026",
      "createdAt": "2026-12-14T11:29:18.50273",
      "items": [
        {
          "id": 21671,
          "testId": "TC-RES-SERVICE-API-001",
          "title": "Створення, default та autocomplete служби",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-001",
          "executedAt": "2026-12-14T13:20:13"
        },
        {
          "id": 21672,
          "testId": "TC-RES-SERVICE-API-002",
          "title": "Оновлення та сумісність legacy потоків",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-002",
          "executedAt": "2026-12-14T13:20:53"
        },
        {
          "id": 21673,
          "testId": "TC-RES-SERVICE-API-003",
          "title": "Невалідна служба не змінює ресурс",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-003",
          "executedAt": "2026-12-14T13:20:32"
        },
        {
          "id": 21674,
          "testId": "TC-RES-SERVICE-API-004",
          "title": "Reader і anonymous не редагують службу",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-004",
          "executedAt": "2026-12-14T13:20:36"
        },
        {
          "id": 21675,
          "testId": "TC-RES-SERVICE-API-005",
          "title": "Фільтр служби, видимість та пагінація",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-005",
          "executedAt": "2026-12-14T13:20:48"
        },
        {
          "id": 21676,
          "testId": "TC-RES-SERVICE-API-006",
          "title": "Конкурентні PUT зберігають атомарний snapshot",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-006",
          "executedAt": "2026-12-14T13:20:11"
        },
        {
          "id": 21677,
          "testId": "TC-RES-SERVICE-API-007",
          "title": "Служба в Excel без зміщення старих колонок",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-007",
          "executedAt": "2026-12-14T13:20:16"
        },
        {
          "id": 21678,
          "testId": "TC-RES-SERVICE-UI-001",
          "title": "ADMIN редагує й очищає службу після reload",
          "status": "FAIL",
          "actualResult": "Timeout 30000ms exceeded",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-UI-001",
          "executedAt": "2026-12-14T13:21:16"
        },
        {
          "id": 21679,
          "testId": "TC-RES-SERVICE-UI-002",
          "title": "UI фільтр, reload і видимість служби",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-UI-002",
          "executedAt": "2026-12-14T13:21:48"
        }
      ]
    },
    "cases": [
      {
        "id": 2773,
        "testId": "TC-RES-SERVICE-UI-001",
        "title": "ADMIN редагує й очищає службу після reload",
        "description": "src/test/java/com/erp/tests/ui/ResourceResponsibleUnitUiTest.java#adminEditsAndClearsServiceWithReload",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
        "testData": "Cleanup лише власних ID, архівація і повторний GET.",
        "expectedResult": "Значення збережено та відновлено; ключові PNG; сусід незмінний.",
        "tags": "resources,responsible-unit,automated,CPMA-1298",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-RES-SERVICE-UI-001"
        ],
        "parameterized": false,
        "executionStatus": "FAIL",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:21:16",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1188,
        "acId": "AC-02",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Справжня форма: NONE→SZU, Зберегти, GET, reopen/reload; SZU→NONE.",
            "expectedText": "Значення збережено та відновлено; ключові PNG; сусід незмінний."
          }
        ],
        "createdAt": "2026-12-14T11:26:08.134542",
        "updatedAt": "2026-12-14T11:29:18.898809"
      },
      {
        "id": 2774,
        "testId": "TC-RES-SERVICE-UI-002",
        "title": "UI фільтр, reload і видимість служби",
        "description": "src/test/java/com/erp/tests/ui/ResourceResponsibleUnitUiTest.java#dictionaryFilterAndReloadPreserveServiceAndVisibility",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
        "testData": "Cleanup лише власних ID, архівація і повторний GET.",
        "expectedResult": "Точні видимі рядки, колонка СЗУ; hidden не з’являється; PNG та незмінний сусід.",
        "tags": "resources,responsible-unit,automated,CPMA-1298",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-RES-SERVICE-UI-002"
        ],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:21:48",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1190,
        "acId": "AC-04",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Фільтр SZU→reload→NONE→усі, пошук у власній restricted локації.",
            "expectedText": "Точні видимі рядки, колонка СЗУ; hidden не з’являється; PNG та незмінний сусід."
          }
        ],
        "createdAt": "2026-12-14T11:26:35.890277",
        "updatedAt": "2026-12-14T11:29:18.93472"
      },
      {
        "id": 2770,
        "testId": "TC-RES-SERVICE-API-006",
        "title": "Конкурентні PUT зберігають атомарний snapshot",
        "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#concurrentEditsPersistWholePayload",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "FUNCTIONAL",
        "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
        "testData": "Cleanup лише власних ID, архівація і повторний GET.",
        "expectedResult": "Клієнтські інтервали перекриваються; GET має цілий payload одного переможця, без змішування; сусід незмінний.",
        "tags": "resources,responsible-unit,automated,CPMA-1298",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [
          "TC-RES-SERVICE-API-006"
        ],
        "uiAutomationIds": [],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:20:11",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1191,
        "acId": "AC-05",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Два прогріті PUT через barrier зі спільного snapshot, різні service/notes.",
            "expectedText": "Клієнтські інтервали перекриваються; GET має цілий payload одного переможця, без змішування; сусід незмінний."
          }
        ],
        "createdAt": "2026-12-14T11:24:44.83435",
        "updatedAt": "2026-12-14T11:29:18.816332"
      },
      {
        "id": 2765,
        "testId": "TC-RES-SERVICE-API-001",
        "title": "Створення, default та autocomplete служби",
        "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#createDefaultAndExplicitService",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "FUNCTIONAL",
        "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
        "testData": "Cleanup лише власних ID, архівація і повторний GET.",
        "expectedResult": "NONE без служби; SZU збережено; сусід незмінний.",
        "tags": "resources,responsible-unit,automated,CPMA-1298",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [
          "TC-RES-SERVICE-API-001"
        ],
        "uiAutomationIds": [],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:20:13",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1187,
        "acId": "AC-01",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Legacy POST і POST із SZU; повторний GET та autocomplete.",
            "expectedText": "NONE без служби; SZU збережено; сусід незмінний."
          }
        ],
        "createdAt": "2026-12-14T11:22:25.935739",
        "updatedAt": "2026-12-14T11:29:18.584581"
      },
      {
        "id": 2771,
        "testId": "TC-RES-SERVICE-API-007",
        "title": "Служба в Excel без зміщення старих колонок",
        "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#excelContainsServiceWithoutShiftingLegacyColumns",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "FUNCTIONAL",
        "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
        "testData": "Cleanup лише власних ID, архівація і повторний GET.",
        "expectedResult": "11 колонок; СЗУ для SZU, порожньо для NONE; GET незмінний.",
        "tags": "resources,responsible-unit,automated,CPMA-1298",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [
          "TC-RES-SERVICE-API-007"
        ],
        "uiAutomationIds": [],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:20:16",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1192,
        "acId": "AC-06",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Завантажити Excel; прочитати POI headers, ID, name/status/service власного та контрольного ресурсів.",
            "expectedText": "11 колонок; СЗУ для SZU, порожньо для NONE; GET незмінний."
          }
        ],
        "createdAt": "2026-12-14T11:25:12.62549",
        "updatedAt": "2026-12-14T11:29:18.860553"
      },
      {
        "id": 2767,
        "testId": "TC-RES-SERVICE-API-003",
        "title": "Невалідна служба не змінює ресурс",
        "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#invalidServiceCannotMutateResource",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "FUNCTIONAL",
        "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
        "testData": "Cleanup лише власних ID, архівація і повторний GET.",
        "expectedResult": "400; повторний GET ресурсу та сусіда незмінний.",
        "tags": "resources,responsible-unit,automated,CPMA-1298",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [
          "TC-RES-SERVICE-API-003"
        ],
        "uiAutomationIds": [],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:20:32",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1189,
        "acId": "AC-03",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "PUT unknown, szu та порожній рядок.",
            "expectedText": "400; повторний GET ресурсу та сусіда незмінний."
          }
        ],
        "createdAt": "2026-12-14T11:23:21.466285",
        "updatedAt": "2026-12-14T11:29:18.67437"
      },
      {
        "id": 2768,
        "testId": "TC-RES-SERVICE-API-004",
        "title": "Reader і anonymous не редагують службу",
        "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#readerAndAnonymousCannotEditService",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "FUNCTIONAL",
        "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
        "testData": "Cleanup лише власних ID, архівація і повторний GET.",
        "expectedResult": "401/403; ресурс і сусід незмінні.",
        "tags": "resources,responsible-unit,automated,CPMA-1298",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [
          "TC-RES-SERVICE-API-004"
        ],
        "uiAutomationIds": [],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:20:36",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1189,
        "acId": "AC-03",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Власний scoped reader без resource.manage та anonymous надсилають PUT SZU.",
            "expectedText": "401/403; ресурс і сусід незмінні."
          }
        ],
        "createdAt": "2026-12-14T11:23:49.278472",
        "updatedAt": "2026-12-14T11:29:18.726491"
      },
      {
        "id": 2769,
        "testId": "TC-RES-SERVICE-API-005",
        "title": "Фільтр служби, видимість та пагінація",
        "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#serviceFilterPreservesVisibilityAndPagination",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "FUNCTIONAL",
        "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
        "testData": "Cleanup лише власних ID, архівація і повторний GET.",
        "expectedResult": "Точні ID і count; жодного витоку hidden; сусід незмінний.",
        "tags": "resources,responsible-unit,automated,CPMA-1298",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [
          "TC-RES-SERVICE-API-005"
        ],
        "uiAutomationIds": [],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:20:48",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1190,
        "acId": "AC-04",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "SZU/NONE, name/isActive, global/restricted/control, size=1 page=0/1.",
            "expectedText": "Точні ID і count; жодного витоку hidden; сусід незмінний."
          }
        ],
        "createdAt": "2026-12-14T11:24:17.063201",
        "updatedAt": "2026-12-14T11:29:18.779268"
      },
      {
        "id": 2766,
        "testId": "TC-RES-SERVICE-API-002",
        "title": "Оновлення та сумісність legacy потоків",
        "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#updatePreservesMetadataAndLegacyFlows",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "FUNCTIONAL",
        "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
        "testData": "Cleanup лише власних ID, архівація і повторний GET.",
        "expectedResult": "Служба збережена до явного NONE, метадані й сусід незмінні.",
        "tags": "resources,responsible-unit,automated,CPMA-1298",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [
          "TC-RES-SERVICE-API-002"
        ],
        "uiAutomationIds": [],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:20:53",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1191,
        "acId": "AC-05",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "SZU, PUT без поля/null, PATCH notes, archive/unarchive, NONE.",
            "expectedText": "Служба збережена до явного NONE, метадані й сусід незмінні."
          }
        ],
        "createdAt": "2026-12-14T11:22:53.670668",
        "updatedAt": "2026-12-14T11:29:18.631161"
      }
    ],
    "readbackVerified": true
  },
  {
    "endpoint": "http://tcm.local",
    "feature": "REQ-RES-EXPORT-ID",
    "imported": {
      "runId": 581,
      "matched": 3,
      "created": 3,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "run": {
      "id": 581,
      "name": "AUTO CPMA-1298 ресурси та суміжні сценарії dev",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 61,
      "testPlanName": "AUTO TP REQ-RES-EXPORT-ID",
      "startedAt": "2026-12-14T11:29:19.816472",
      "completedAt": "2026-12-14T11:29:19.991739",
      "createdAt": "2026-12-14T11:29:19.816562",
      "items": [
        {
          "id": 21680,
          "testId": "TC-RES-XLS-ID-API-001",
          "title": "Ідентифікатор — перша колонка, старі заголовки збережено",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-XLS-ID-API-001",
          "executedAt": "2026-12-14T13:22:09"
        },
        {
          "id": 21681,
          "testId": "TC-RES-XLS-ID-API-002",
          "title": "ID відповідають ресурсам без зміщення метаданих",
          "status": "FAIL",
          "actualResult": "[No duplicated resource ID 6346] \nExpecting value to be true but was false",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-XLS-ID-API-002",
          "executedAt": "2026-12-14T13:22:21"
        },
        {
          "id": 21682,
          "testId": "TC-RES-XLS-ID-API-003",
          "title": "Неавторизований користувач не завантажує ID",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-XLS-ID-API-003",
          "executedAt": "2026-12-14T13:22:08"
        }
      ]
    },
    "cases": [
      {
        "id": 2252,
        "testId": "TC-RES-XLS-ID-API-003",
        "title": "Неавторизований користувач не завантажує ID",
        "description": "ResourceExcelExportApiTest#anonymousCannotDownloadResourceIds\nGET /api/v1/export-analytics/export-resource без автентифікації; повторний GET власних ресурсів як ADMIN.",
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
        "executionStatusAt": "2026-12-14T13:22:08",
        "executionStatusComment": null,
        "acceptanceCriterionId": 928,
        "acId": "AC-01",
        "featureDbId": 187,
        "featureId": "REQ-RES-EXPORT-ID",
        "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "GET /api/v1/export-analytics/export-resource без автентифікації; повторний GET власних ресурсів як ADMIN.",
            "expectedText": "HTTP 401/403, без Content-Disposition; контрольні ресурси незмінні."
          }
        ],
        "createdAt": "2026-10-28T09:39:33.945725",
        "updatedAt": "2026-12-14T11:29:19.999286"
      },
      {
        "id": 2250,
        "testId": "TC-RES-XLS-ID-API-001",
        "title": "Ідентифікатор — перша колонка, старі заголовки збережено",
        "description": "ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved\nВикликати GET /api/v1/export-analytics/export-resource без query/body як ADMIN.",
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
        "executionStatusAt": "2026-12-14T13:22:09",
        "executionStatusComment": null,
        "acceptanceCriterionId": 928,
        "acId": "AC-01",
        "featureDbId": 187,
        "featureId": "REQ-RES-EXPORT-ID",
        "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Викликати GET /api/v1/export-analytics/export-resource без query/body як ADMIN.",
            "expectedText": "HTTP 200, XLSX, аркуш Словник ресурсів; заголовки Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус."
          }
        ],
        "createdAt": "2026-10-28T09:39:29.420356",
        "updatedAt": "2026-12-14T11:29:19.908877"
      },
      {
        "id": 2251,
        "testId": "TC-RES-XLS-ID-API-002",
        "title": "ID відповідають ресурсам без зміщення метаданих",
        "description": "ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata\nСтворити активний ресурс з п’ятьма властивостями й архівований без властивостей; експортувати як ADMIN; повторити GET обох.",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "FUNCTIONAL",
        "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
        "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
        "expectedResult": "Усі ID позитивні, непорожні та унікальні; два власні рядки точно відповідають реальним ID, назвам, одиницям, категоріям, властивостям/порожнім клітинкам і статусам. Обидва ресурси незмінні.",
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
        "executionStatus": "FAIL",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:22:21",
        "executionStatusComment": null,
        "acceptanceCriterionId": 928,
        "acId": "AC-01",
        "featureDbId": 187,
        "featureId": "REQ-RES-EXPORT-ID",
        "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Створити активний ресурс з п’ятьма властивостями й архівований без властивостей; експортувати як ADMIN; повторити GET обох.",
            "expectedText": "Усі ID позитивні, непорожні та унікальні; два власні рядки точно відповідають реальним ID, назвам, одиницям, категоріям, властивостям/порожнім клітинкам і статусам. Обидва ресурси незмінні."
          }
        ],
        "createdAt": "2026-10-28T09:39:31.498153",
        "updatedAt": "2026-12-14T11:29:19.951863"
      }
    ],
    "readbackVerified": true
  }
]
```
