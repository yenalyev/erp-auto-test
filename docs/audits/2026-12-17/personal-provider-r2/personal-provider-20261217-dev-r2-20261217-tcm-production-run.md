# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 715,
    "matched": 9,
    "created": 9,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 715,
    "name": "AUTO Особисте при отриманні — personal-provider-20261217-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 128,
    "testPlanName": "AUTO TP REQ-EQU-PERSONAL",
    "startedAt": "2026-12-17T11:03:41.346019",
    "completedAt": "2026-12-17T11:03:41.786824",
    "createdAt": "2026-12-17T11:03:41.346104",
    "items": [
      {
        "id": 22445,
        "testId": "TC-EQU-PERSONAL-API-001",
        "title": "Особисте та МОУ зберігаються незалежно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-001",
        "executedAt": "2026-12-17T12:59:38"
      },
      {
        "id": 22446,
        "testId": "TC-EQU-PERSONAL-API-002",
        "title": "Порожнє й невідоме джерело відхиляються атомарно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-002",
        "executedAt": "2026-12-17T12:59:17"
      },
      {
        "id": 22447,
        "testId": "TC-EQU-PERSONAL-API-003",
        "title": "Особисте не обходить права локації",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-003",
        "executedAt": "2026-12-17T13:00:09"
      },
      {
        "id": 22448,
        "testId": "TC-EQU-PERSONAL-API-004",
        "title": "Конфлікт ручного інвентарного номера має зрозумілу відмову",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-004",
        "executedAt": "2026-12-17T12:58:18"
      },
      {
        "id": 22449,
        "testId": "TC-EQU-PERSONAL-API-005",
        "title": "Відхилений конкурентний запит відкочується повністю",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-005",
        "executedAt": "2026-12-17T13:00:52"
      },
      {
        "id": 22450,
        "testId": "TC-EQU-PERSONAL-API-006",
        "title": "Різні вільні ручні номери зберігаються незалежно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-006",
        "executedAt": "2026-12-17T12:57:38"
      },
      {
        "id": 22451,
        "testId": "TC-EQU-PERSONAL-API-007",
        "title": "Конкурентна генерація автоматичних номерів без дублів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-007",
        "executedAt": "2026-12-17T12:56:48"
      },
      {
        "id": 22452,
        "testId": "TC-EQU-PERSONAL-UI-001",
        "title": "Кнопка Особисте, незалежні позиції та збереження після reload",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-UI-001",
        "executedAt": "2026-12-17T13:02:15"
      },
      {
        "id": 22453,
        "testId": "TC-EQU-PERSONAL-UI-002",
        "title": "Особисте зберігається у комплекті та складових",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-UI-002",
        "executedAt": "2026-12-17T13:01:36"
      }
    ]
  },
  "cases": [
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
      "executionStatusAt": "2026-12-17T13:02:15",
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
      "updatedAt": "2026-12-17T11:03:41.749598"
    },
    {
      "id": 2963,
      "testId": "TC-EQU-PERSONAL-API-006",
      "title": "Різні вільні ручні номери зберігаються незалежно",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#concurrentDistinctManualNumbersPersistIndependently",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "HTTP overlap>0; 201 + 201; GET двох одиниць і двох отримань з точними власними даними; унікальні номери; контроль і сусідні залишки незмінні.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:57:38",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1290,
      "acId": "AC-07",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті користувачі й barrier: різні вільні ручні inventoryNumber, name, serialNumber, description; PERSONAL.",
          "expectedText": "HTTP overlap>0; 201 + 201; GET двох одиниць і двох отримань з точними власними даними; унікальні номери; контроль і сусідні залишки незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:25:00.67883",
      "updatedAt": "2026-12-17T11:03:41.668642"
    },
    {
      "id": 2964,
      "testId": "TC-EQU-PERSONAL-API-007",
      "title": "Конкурентна генерація автоматичних номерів без дублів",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#concurrentAutomaticNumbersRemainUnique",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "HTTP overlap>0; 201 + 201; два різні непорожні номери; GET двох одиниць і отримань з власними даними; контроль і сусідні залишки незмінні.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:56:48",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1290,
      "acId": "AC-07",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті користувачі й barrier: порожні inventoryNumber, різні name, serialNumber, description; PERSONAL.",
          "expectedText": "HTTP overlap>0; 201 + 201; два різні непорожні номери; GET двох одиниць і отримань з власними даними; контроль і сусідні залишки незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:25:00.87519",
      "updatedAt": "2026-12-17T11:03:41.707699"
    },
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
      "executionStatusAt": "2026-12-17T13:00:09",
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
      "updatedAt": "2026-12-17T11:03:41.531635"
    },
    {
      "id": 2921,
      "testId": "TC-EQU-PERSONAL-API-004",
      "title": "Конфлікт ручного інвентарного номера має зрозумілу відмову",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#concurrentPersonalReceiptsKeepUniqueNumbers",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "HTTP overlap>0; рівно 201 + 400/409 із поясненням зайнятого інвентарного номера; без 500. GET: одна нова одиниця й одне отримання з власними даними; контроль незмінний. Також AC-06.",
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
      "executionStatusAt": "2026-12-17T12:58:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1273,
      "acId": "AC-05",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN і створений scoped owner: прогріті сесії, barrier; два multipart PERSONAL count=1 з одним вільним ручним номером і різними назвами/серійними номерами.",
          "expectedText": "HTTP overlap>0; рівно 201 + 400/409 із поясненням зайнятого інвентарного номера; без 500. GET: одна нова одиниця й одне отримання з власними даними; контроль незмінний. Також AC-06."
        }
      ],
      "createdAt": "2026-12-16T13:16:03.21918",
      "updatedAt": "2026-12-17T11:03:41.577131"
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
      "executionStatusAt": "2026-12-17T12:59:17",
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
      "updatedAt": "2026-12-17T11:03:41.482647"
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
      "executionStatusAt": "2026-12-17T13:01:36",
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
      "updatedAt": "2026-12-17T11:03:41.794275"
    },
    {
      "id": 2962,
      "testId": "TC-EQU-PERSONAL-API-005",
      "title": "Відхилений конкурентний запит відкочується повністю",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#rejectedConcurrentReceiptRollsBackAllPositions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "201 + 400/409 з поясненням; рівно одне отримання і дві його одиниці, жодної позиції чи моделі від відхиленого запиту. Точні inventory/serial/name/description, контроль і сусідні залишки незмінні.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:00:52",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1289,
      "acId": "AC-06",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два користувачі й barrier: у кожному multipart спочатку незалежна вільна позиція, потім позиція зі спільним ручним номером. Повторний GET реєстру майна, отримань, моделей та залишків.",
          "expectedText": "201 + 400/409 з поясненням; рівно одне отримання і дві його одиниці, жодної позиції чи моделі від відхиленого запиту. Точні inventory/serial/name/description, контроль і сусідні залишки незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:25:00.438394",
      "updatedAt": "2026-12-17T11:03:41.621649"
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
      "executionStatusAt": "2026-12-17T12:59:38",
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
      "updatedAt": "2026-12-17T11:03:41.432351"
    }
  ],
  "readbackVerified": true
}
```
