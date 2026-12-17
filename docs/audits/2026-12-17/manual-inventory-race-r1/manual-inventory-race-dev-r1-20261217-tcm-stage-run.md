# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 381,
    "matched": 9,
    "created": 9,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 381,
    "name": "AUTO Особисте при отриманні — manual-inventory-race-dev-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 67,
    "testPlanName": "AUTO TP REQ-EQU-PERSONAL",
    "startedAt": "2026-12-17T10:36:48.453746",
    "completedAt": "2026-12-17T10:36:49.386017",
    "createdAt": "2026-12-17T10:36:48.453931",
    "items": [
      {
        "id": 18422,
        "testId": "TC-EQU-PERSONAL-API-001",
        "title": "Особисте та МОУ зберігаються незалежно",
        "status": "FAIL",
        "actualResult": "Cannot invoke \"java.lang.Long.longValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-001",
        "executedAt": "2026-12-17T12:32:45"
      },
      {
        "id": 18423,
        "testId": "TC-EQU-PERSONAL-API-002",
        "title": "Порожнє й невідоме джерело відхиляються атомарно",
        "status": "FAIL",
        "actualResult": "Cannot invoke \"java.lang.Long.longValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null\nCannot invoke \"java.lang.Long.longValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-002",
        "executedAt": "2026-12-17T12:32:24"
      },
      {
        "id": 18424,
        "testId": "TC-EQU-PERSONAL-API-003",
        "title": "Особисте не обходить права локації",
        "status": "FAIL",
        "actualResult": "Cannot invoke \"java.lang.Long.longValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-003",
        "executedAt": "2026-12-17T12:33:08"
      },
      {
        "id": 18425,
        "testId": "TC-EQU-PERSONAL-API-004",
        "title": "Конфлікт ручного інвентарного номера має зрозумілу відмову",
        "status": "FAIL",
        "actualResult": "Cannot invoke \"java.lang.Long.longValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-004",
        "executedAt": "2026-12-17T12:31:25"
      },
      {
        "id": 18426,
        "testId": "TC-EQU-PERSONAL-API-005",
        "title": "Відхилений конкурентний запит відкочується повністю",
        "status": "FAIL",
        "actualResult": "Cannot invoke \"java.lang.Long.longValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-005",
        "executedAt": "2026-12-17T12:33:40"
      },
      {
        "id": 18427,
        "testId": "TC-EQU-PERSONAL-API-006",
        "title": "Різні вільні ручні номери зберігаються незалежно",
        "status": "FAIL",
        "actualResult": "Cannot invoke \"java.lang.Long.longValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-006",
        "executedAt": "2026-12-17T12:30:49"
      },
      {
        "id": 18428,
        "testId": "TC-EQU-PERSONAL-API-007",
        "title": "Конкурентна генерація автоматичних номерів без дублів",
        "status": "FAIL",
        "actualResult": "Cannot invoke \"java.lang.Long.longValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-007",
        "executedAt": "2026-12-17T12:30:07"
      },
      {
        "id": 18429,
        "testId": "TC-EQU-PERSONAL-UI-001",
        "title": "Кнопка Особисте, незалежні позиції та збереження після reload",
        "status": "FAIL",
        "actualResult": "Cannot invoke \"java.lang.Long.longValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-UI-001",
        "executedAt": "2026-12-17T12:35:12"
      },
      {
        "id": 18430,
        "testId": "TC-EQU-PERSONAL-UI-002",
        "title": "Особисте зберігається у комплекті та складових",
        "status": "FAIL",
        "actualResult": "Cannot invoke \"java.lang.Long.longValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-UI-002",
        "executedAt": "2026-12-17T12:34:20"
      }
    ]
  },
  "cases": [
    {
      "id": 1853,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:32:24",
      "executionStatusComment": null,
      "acceptanceCriterionId": 807,
      "acId": "AC-04",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два data rows: null, UNKNOWN_PERSONAL; сусідня валідна PERSONAL позиція.",
          "expectedText": "400; жодної нової одиниці; контрольний snapshot та локація незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:16:40.96237",
      "updatedAt": "2026-12-17T10:36:48.748625"
    },
    {
      "id": 1857,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:34:20",
      "executionStatusComment": null,
      "acceptanceCriterionId": 806,
      "acId": "AC-03",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Обрати шаблон з трьома одиницями; Особисте; реальний UI submit; GET kit і всіх parts.",
          "expectedText": "201; комплект і три складові мають PERSONAL, правильні kitId/location та унікальні номери; контроль незмінний."
        }
      ],
      "createdAt": "2026-12-16T13:16:58.619908",
      "updatedAt": "2026-12-17T10:36:49.403095"
    },
    {
      "id": 1852,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:32:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 805,
      "acId": "AC-02",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart: PERSONAL count=2 і GOVERNMENT count=1; GET кожної одиниці.",
          "expectedText": "Три одиниці з точними джерелами й локацією; унікальні номери; контроль незмінний."
        }
      ],
      "createdAt": "2026-12-16T13:16:36.74146",
      "updatedAt": "2026-12-17T10:36:48.635732"
    },
    {
      "id": 1900,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:33:40",
      "executionStatusComment": null,
      "acceptanceCriterionId": 824,
      "acId": "AC-06",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два користувачі й barrier: у кожному multipart спочатку незалежна вільна позиція, потім позиція зі спільним ручним номером. Повторний GET реєстру майна, отримань, моделей та залишків.",
          "expectedText": "201 + 400/409 з поясненням; рівно одне отримання і дві його одиниці, жодної позиції чи моделі від відхиленого запиту. Точні inventory/serial/name/description, контроль і сусідні залишки незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:26:31.152052",
      "updatedAt": "2026-12-17T10:36:49.042387"
    },
    {
      "id": 1854,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:33:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 807,
      "acId": "AC-04",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий scoped owner recipient пробує отримання PERSONAL у чужу supplier локацію.",
          "expectedText": "403/404; жодного майна на supplier; recipient і контроль незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:16:45.284436",
      "updatedAt": "2026-12-17T10:36:48.872569"
    },
    {
      "id": 1902,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:30:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 825,
      "acId": "AC-07",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті користувачі й barrier: порожні inventoryNumber, різні name, serialNumber, description; PERSONAL.",
          "expectedText": "HTTP overlap>0; 201 + 201; два різні непорожні номери; GET двох одиниць і отримань з власними даними; контроль і сусідні залишки незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:26:40.049514",
      "updatedAt": "2026-12-17T10:36:49.221638"
    },
    {
      "id": 1901,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:30:49",
      "executionStatusComment": null,
      "acceptanceCriterionId": 825,
      "acId": "AC-07",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті користувачі й barrier: різні вільні ручні inventoryNumber, name, serialNumber, description; PERSONAL.",
          "expectedText": "HTTP overlap>0; 201 + 201; GET двох одиниць і двох отримань з точними власними даними; унікальні номери; контроль і сусідні залишки незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:26:35.593771",
      "updatedAt": "2026-12-17T10:36:49.123414"
    },
    {
      "id": 1855,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:31:25",
      "executionStatusComment": null,
      "acceptanceCriterionId": 808,
      "acId": "AC-05",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN і створений scoped owner: прогріті сесії, barrier; два multipart PERSONAL count=1 з одним вільним ручним номером і різними назвами/серійними номерами.",
          "expectedText": "HTTP overlap>0; рівно 201 + 400/409 із поясненням зайнятого інвентарного номера; без 500. GET: одна нова одиниця й одне отримання з власними даними; контроль незмінний. Також AC-06."
        }
      ],
      "createdAt": "2026-12-16T13:16:49.664477",
      "updatedAt": "2026-12-17T10:36:48.954563"
    },
    {
      "id": 1856,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:35:12",
      "executionStatusComment": null,
      "acceptanceCriterionId": 804,
      "acId": "AC-01",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Форма отримання: без джерела save disabled; Особисте → МОУ → Особисте; друга позиція МОУ; UI submit; reload та картка.",
          "expectedText": "Чинні кнопки видимі; один активний вибір; позиції незалежні; GET PERSONAL/GOVERNMENT; картка показує Особисте після reload. Також покриває AC-02."
        }
      ],
      "createdAt": "2026-12-16T13:16:54.118125",
      "updatedAt": "2026-12-17T10:36:49.305511"
    }
  ],
  "readbackVerified": true
}
```
