# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 680,
    "matched": 6,
    "created": 6,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 680,
    "name": "AUTO Особисте при отриманні — personal-provider-dev-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 128,
    "testPlanName": "AUTO TP REQ-EQU-PERSONAL",
    "startedAt": "2026-12-16T13:29:09.173705",
    "completedAt": "2026-12-16T13:29:09.471455",
    "createdAt": "2026-12-16T13:29:09.173849",
    "items": [
      {
        "id": 22297,
        "testId": "TC-EQU-PERSONAL-API-001",
        "title": "Особисте та МОУ зберігаються незалежно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-001",
        "executedAt": "2026-12-16T15:25:52"
      },
      {
        "id": 22298,
        "testId": "TC-EQU-PERSONAL-API-002",
        "title": "Порожнє й невідоме джерело відхиляються атомарно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-002",
        "executedAt": "2026-12-16T15:25:07"
      },
      {
        "id": 22299,
        "testId": "TC-EQU-PERSONAL-API-003",
        "title": "Особисте не обходить права локації",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-003",
        "executedAt": "2026-12-16T15:26:20"
      },
      {
        "id": 22300,
        "testId": "TC-EQU-PERSONAL-API-004",
        "title": "Конкурентні отримання Особисте зберігають унікальні номери",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-004",
        "executedAt": "2026-12-16T15:24:14"
      },
      {
        "id": 22301,
        "testId": "TC-EQU-PERSONAL-UI-001",
        "title": "Кнопка Особисте, незалежні позиції та збереження після reload",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-UI-001",
        "executedAt": "2026-12-16T15:27:35"
      },
      {
        "id": 22302,
        "testId": "TC-EQU-PERSONAL-UI-002",
        "title": "Особисте зберігається у комплекті та складових",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-UI-002",
        "executedAt": "2026-12-16T15:26:56"
      }
    ]
  },
  "cases": [
    {
      "id": 2920,
      "testId": "TC-EQU-PERSONAL-API-003",
      "title": "Особисте не обходить права локації",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#personalDoesNotBypassLocationPermissions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "403/404; жодного майна на supplier; recipient і контроль незмінні.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:26:20",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1272,
      "acId": "AC-04",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий scoped owner recipient пробує отримання PERSONAL у чужу supplier локацію.",
          "expectedText": "403/404; жодного майна на supplier; recipient і контроль незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:16:03.033784",
      "updatedAt": "2026-12-16T13:29:09.342287"
    },
    {
      "id": 2919,
      "testId": "TC-EQU-PERSONAL-API-002",
      "title": "Порожнє й невідоме джерело відхиляються атомарно",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#missingOrUnknownSourceRejectsWholeReceipt",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "400; жодної нової одиниці; контрольний snapshot та локація незмінні.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:25:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1272,
      "acId": "AC-04",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два data rows: null, UNKNOWN_PERSONAL; сусідня валідна PERSONAL позиція.",
          "expectedText": "400; жодної нової одиниці; контрольний snapshot та локація незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:16:02.843804",
      "updatedAt": "2026-12-16T13:29:09.289077"
    },
    {
      "id": 2918,
      "testId": "TC-EQU-PERSONAL-API-001",
      "title": "Особисте та МОУ зберігаються незалежно",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#personalAndExistingSourcePersistIndependently",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "Три одиниці з точними джерелами й локацією; унікальні номери; контроль незмінний.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:25:52",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1270,
      "acId": "AC-02",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart: PERSONAL count=2 і GOVERNMENT count=1; GET кожної одиниці.",
          "expectedText": "Три одиниці з точними джерелами й локацією; унікальні номери; контроль незмінний."
        }
      ],
      "createdAt": "2026-12-16T13:16:02.610327",
      "updatedAt": "2026-12-16T13:29:09.241222"
    },
    {
      "id": 2923,
      "testId": "TC-EQU-PERSONAL-UI-002",
      "title": "Особисте зберігається у комплекті та складових",
      "description": "src/test/java/com/erp/tests/ui/PersonalProviderUiTest.java#receivesPersonalKitAndAllParts",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "201; комплект і три складові мають PERSONAL, правильні kitId/location та унікальні номери; контроль незмінний.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-PERSONAL-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:26:56",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1271,
      "acId": "AC-03",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Обрати шаблон з трьома одиницями; Особисте; реальний UI submit; GET kit і всіх parts.",
          "expectedText": "201; комплект і три складові мають PERSONAL, правильні kitId/location та унікальні номери; контроль незмінний."
        }
      ],
      "createdAt": "2026-12-16T13:16:03.633547",
      "updatedAt": "2026-12-16T13:29:09.478102"
    },
    {
      "id": 2922,
      "testId": "TC-EQU-PERSONAL-UI-001",
      "title": "Кнопка Особисте, незалежні позиції та збереження після reload",
      "description": "src/test/java/com/erp/tests/ui/PersonalProviderUiTest.java#selectsPersonalIndependentlyAndPersistsAfterReload",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "Чинні кнопки видимі; один активний вибір; позиції незалежні; GET PERSONAL/GOVERNMENT; картка показує Особисте після reload. Також покриває AC-02.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-PERSONAL-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:27:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1269,
      "acId": "AC-01",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Форма отримання: без джерела save disabled; Особисте → МОУ → Особисте; друга позиція МОУ; UI submit; reload та картка.",
          "expectedText": "Чинні кнопки видимі; один активний вибір; позиції незалежні; GET PERSONAL/GOVERNMENT; картка показує Особисте після reload. Також покриває AC-02."
        }
      ],
      "createdAt": "2026-12-16T13:16:03.451951",
      "updatedAt": "2026-12-16T13:29:09.427558"
    },
    {
      "id": 2921,
      "testId": "TC-EQU-PERSONAL-API-004",
      "title": "Конкурентні отримання Особисте зберігають унікальні номери",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#concurrentPersonalReceiptsKeepUniqueNumbers",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "HTTP overlap>0; 2 сумісні успіхи, 1 конфліктний успіх та 400/409; точні кількості й джерела після GET, без дублів.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:24:14",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1273,
      "acId": "AC-05",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти й barrier: авто номери, потім спільний ручний номер.",
          "expectedText": "HTTP overlap>0; 2 сумісні успіхи, 1 конфліктний успіх та 400/409; точні кількості й джерела після GET, без дублів."
        }
      ],
      "createdAt": "2026-12-16T13:16:03.21918",
      "updatedAt": "2026-12-16T13:29:09.38518"
    }
  ],
  "readbackVerified": true
}
```
