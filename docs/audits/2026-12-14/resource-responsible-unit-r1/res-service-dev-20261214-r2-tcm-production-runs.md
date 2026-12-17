# TCM actual run readback

```json
[
  {
    "endpoint": "http://tcm.local",
    "feature": "REQ-RES-SERVICE",
    "imported": {
      "runId": 582,
      "matched": 11,
      "created": 11,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "run": {
      "id": 582,
      "name": "AUTO CPMA-1298 ресурси та суміжні сценарії dev",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 119,
      "testPlanName": "AUTO TP REQ-RES-SERVICE",
      "startedAt": "2026-12-14T11:29:58.816265",
      "completedAt": "2026-12-14T11:29:59.356469",
      "createdAt": "2026-12-14T11:29:58.816366",
      "items": [
        {
          "id": 21683,
          "testId": "TC-RES-SERVICE-API-001",
          "title": "Створення, default та autocomplete служби",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-001",
          "executedAt": "2026-12-14T13:26:04"
        },
        {
          "id": 21684,
          "testId": "TC-RES-SERVICE-API-002",
          "title": "Оновлення та сумісність legacy потоків",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-002",
          "executedAt": "2026-12-14T13:27:18"
        },
        {
          "id": 21685,
          "testId": "TC-RES-SERVICE-API-003",
          "title": "Невалідна служба не змінює ресурс",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-003",
          "executedAt": "2026-12-14T13:26:26"
        },
        {
          "id": 21686,
          "testId": "TC-RES-SERVICE-API-004",
          "title": "Reader і anonymous не редагують службу",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-004",
          "executedAt": "2026-12-14T13:26:33"
        },
        {
          "id": 21687,
          "testId": "TC-RES-SERVICE-API-005",
          "title": "Фільтр служби, видимість та пагінація",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-005",
          "executedAt": "2026-12-14T13:27:13"
        },
        {
          "id": 21688,
          "testId": "TC-RES-SERVICE-API-006",
          "title": "Конкурентні PUT зберігають атомарний snapshot",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-006",
          "executedAt": "2026-12-14T13:26:02"
        },
        {
          "id": 21689,
          "testId": "TC-RES-SERVICE-API-007",
          "title": "Служба в Excel без зміщення старих колонок",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-007",
          "executedAt": "2026-12-14T13:26:09"
        },
        {
          "id": 21690,
          "testId": "TC-RES-SERVICE-API-008",
          "title": "Snapshot, diff, apply та reject заявки",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-008",
          "executedAt": "2026-12-14T13:25:45"
        },
        {
          "id": 21691,
          "testId": "TC-RES-SERVICE-API-009",
          "title": "Зміна служби не ламає stock, recipe, plan і production",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-API-009",
          "executedAt": "2026-12-14T13:26:47"
        },
        {
          "id": 21692,
          "testId": "TC-RES-SERVICE-UI-001",
          "title": "ADMIN редагує й очищає службу після reload",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-UI-001",
          "executedAt": "2026-12-14T13:27:37"
        },
        {
          "id": 21693,
          "testId": "TC-RES-SERVICE-UI-002",
          "title": "UI фільтр, reload і видимість служби",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-SERVICE-UI-002",
          "executedAt": "2026-12-14T13:27:45"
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
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:27:37",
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
        "updatedAt": "2026-12-14T11:29:59.311197"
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
        "executionStatusAt": "2026-12-14T13:27:45",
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
        "updatedAt": "2026-12-14T11:29:59.363479"
      },
      {
        "id": 2772,
        "testId": "TC-RES-SERVICE-API-008",
        "title": "Snapshot, diff, apply та reject заявки",
        "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#changeRequestSnapshotsApplyAndRejectService",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "FUNCTIONAL",
        "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
        "testData": "Cleanup лише власних ID, архівація і повторний GET.",
        "expectedResult": "base NONE, proposed SZU, diff responsibleUnit, applied SZU, replay 409, reject зберігає SZU; сусід незмінний.",
        "tags": "resources,responsible-unit,automated,CPMA-1298",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [
          "TC-RES-SERVICE-API-008"
        ],
        "uiAutomationIds": [],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:25:45",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1193,
        "acId": "AC-07",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "UPDATE proposal SZU: pending/apply/replay; потім NONE reject.",
            "expectedText": "base NONE, proposed SZU, diff responsibleUnit, applied SZU, replay 409, reject зберігає SZU; сусід незмінний."
          }
        ],
        "createdAt": "2026-12-14T11:25:40.386427",
        "updatedAt": "2026-12-14T11:29:59.223207"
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
        "executionStatusAt": "2026-12-14T13:26:02",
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
        "updatedAt": "2026-12-14T11:29:59.131621"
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
        "executionStatusAt": "2026-12-14T13:26:04",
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
        "updatedAt": "2026-12-14T11:29:58.893115"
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
        "executionStatusAt": "2026-12-14T13:26:09",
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
        "updatedAt": "2026-12-14T11:29:59.170946"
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
        "executionStatusAt": "2026-12-14T13:26:26",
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
        "updatedAt": "2026-12-14T11:29:58.988421"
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
        "executionStatusAt": "2026-12-14T13:26:33",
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
        "updatedAt": "2026-12-14T11:29:59.03524"
      },
      {
        "id": 2775,
        "testId": "TC-RES-SERVICE-API-009",
        "title": "Зміна служби не ламає stock, recipe, plan і production",
        "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#serviceChangePreservesStockRecipePlanAndProduction",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "FUNCTIONAL",
        "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
        "testData": "Cleanup лише власних ID, архівація і повторний GET.",
        "expectedResult": "Stock до зміни незмінний; після виготовлення 27/6/9; після rollback як до; рецепт, ціни та control незмінні; SZU збережено.",
        "tags": "resources,responsible-unit,automated,CPMA-1298",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [
          "TC-RES-SERVICE-API-009"
        ],
        "uiAutomationIds": [],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:26:47",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1194,
        "acId": "AC-08",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Отримати 30 сировини; змінити службу; створити план 6/6 і 3 виготовлення; rollback.",
            "expectedText": "Stock до зміни незмінний; після виготовлення 27/6/9; після rollback як до; рецепт, ціни та control незмінні; SZU збережено."
          }
        ],
        "createdAt": "2026-12-14T11:28:11.001003",
        "updatedAt": "2026-12-14T11:29:59.265098"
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
        "executionStatusAt": "2026-12-14T13:27:13",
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
        "updatedAt": "2026-12-14T11:29:59.082708"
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
        "executionStatusAt": "2026-12-14T13:27:18",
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
        "updatedAt": "2026-12-14T11:29:58.933429"
      }
    ],
    "readbackVerified": true
  },
  {
    "endpoint": "http://tcm.local",
    "feature": "REQ-RES-EXPORT-ID",
    "imported": {
      "runId": 583,
      "matched": 3,
      "created": 3,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "run": {
      "id": 583,
      "name": "AUTO CPMA-1298 ресурси та суміжні сценарії dev",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 61,
      "testPlanName": "AUTO TP REQ-RES-EXPORT-ID",
      "startedAt": "2026-12-14T11:30:00.217738",
      "completedAt": "2026-12-14T11:30:00.361845",
      "createdAt": "2026-12-14T11:30:00.217838",
      "items": [
        {
          "id": 21694,
          "testId": "TC-RES-XLS-ID-API-001",
          "title": "Ідентифікатор — перша колонка, старі заголовки збережено",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-XLS-ID-API-001",
          "executedAt": "2026-12-14T13:28:02"
        },
        {
          "id": 21695,
          "testId": "TC-RES-XLS-ID-API-002",
          "title": "ID відповідають ресурсам без зміщення метаданих",
          "status": "FAIL",
          "actualResult": "[No duplicated resource ID 6346] \nExpecting value to be true but was false",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-XLS-ID-API-002",
          "executedAt": "2026-12-14T13:28:15"
        },
        {
          "id": 21696,
          "testId": "TC-RES-XLS-ID-API-003",
          "title": "Неавторизований користувач не завантажує ID",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-XLS-ID-API-003",
          "executedAt": "2026-12-14T13:28:01"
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
        "executionStatusAt": "2026-12-14T13:28:01",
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
        "updatedAt": "2026-12-14T11:30:00.368159"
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
        "executionStatusAt": "2026-12-14T13:28:02",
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
        "updatedAt": "2026-12-14T11:30:00.283323"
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
        "executionStatusAt": "2026-12-14T13:28:15",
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
        "updatedAt": "2026-12-14T11:30:00.323416"
      }
    ],
    "readbackVerified": true
  }
]
```
