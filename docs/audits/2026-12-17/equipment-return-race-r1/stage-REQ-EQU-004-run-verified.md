# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 374,
    "matched": 4,
    "created": 0,
    "updated": 4,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 374,
    "name": "AUTO equipment-return-race-dev-20261217-r1 / REQ-EQU-004",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 10,
    "testPlanName": "AUTO TP REQ-EQU-004",
    "startedAt": "2026-12-17T09:44:37.478684",
    "completedAt": "2026-12-17T09:54:07.275406",
    "createdAt": "2026-12-17T09:44:37.47897",
    "items": [
      {
        "id": 18395,
        "testId": "TC-EQ-AH-API-001",
        "title": "Закріплення і повернення утворюють спільну історію обладнання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-API-001",
        "executedAt": "2026-12-17T11:41:33"
      },
      {
        "id": 18396,
        "testId": "TC-EQ-AH-API-002",
        "title": "Два перекриті повернення створюють одну подію повернення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-API-002",
        "executedAt": "2026-12-17T11:42:49"
      },
      {
        "id": 18397,
        "testId": "TC-EQ-AH-API-004",
        "title": "Одночасні повернення різних одиниць ізольовані",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-API-004",
        "executedAt": "2026-12-17T11:43:37"
      },
      {
        "id": 18398,
        "testId": "TC-EQ-AH-API-005",
        "title": "Повтор повернення не змінює збережений аудит",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-API-005",
        "executedAt": "2026-12-17T11:44:04"
      }
    ]
  },
  "cases": [
    {
      "id": 1322,
      "testId": "TC-EQ-AH-API-001",
      "title": "Закріплення і повернення утворюють спільну історію обладнання",
      "description": "CPMA-1235. EquipmentAssignmentHistoryApiTest#assignmentAndReturnShareOneHistory\n\nAutomation source: src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#assignmentAndReturnShareOneHistory",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN. Динамічно створені тестові локації й обладнання.",
      "testData": null,
      "expectedResult": "Кожна дія додає рівно один однаковий запис із відповідним співробітником та приміткою. Попередні записи, сусідня одиниця і сусідня локація збережені.",
      "tags": "equipment,history,assignment,CPMA-1235",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T11:41:33",
      "executionStatusComment": null,
      "acceptanceCriterionId": 532,
      "acId": "AC-06",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити дві одиниці, локації та співробітника. Зберегти початкову історію.",
          "expectedText": "Є початковий запис «Додано»."
        },
        {
          "stepOrder": 2,
          "actionText": "Закріпити і повернути одиницю з різними примітками. Після кожної дії перечитати обидві історії.",
          "expectedText": "Кожна дія додає рівно один однаковий запис із відповідним співробітником та приміткою. Попередні записи, сусідня одиниця і сусідня локація збережені."
        }
      ],
      "createdAt": "2026-11-30T15:42:15.238548",
      "updatedAt": "2026-12-17T09:44:37.525618"
    },
    {
      "id": 1323,
      "testId": "TC-EQ-AH-API-002",
      "title": "Два перекриті повернення створюють одну подію повернення",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#concurrentReturnCreatesOneHistoryEvent. До трьох свіжих snapshot; зупинка на першому порушенні. Клієнтське перекриття не доводить перекриття транзакцій БД.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN. Динамічно створені тестові локації й обладнання.",
      "testData": null,
      "expectedResult": "Одиниця доступна. В обох історіях є рівно один новий запис «Повернено» з приміткою успішного запиту. Контрольні дані збережені.",
      "tags": "equipment,history,assignment,CPMA-1235",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T11:42:49",
      "executionStatusComment": null,
      "acceptanceCriterionId": 532,
      "acId": "AC-06",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN створює власні локації, співробітника, обладнання і контрольну одиницю. Закріпити ціль; зберегти ASSIGNED detail та обидві історії; прогріти авторизацію.",
          "expectedText": "Ціль має ADDED/ASSIGNED, активне закріплення; контрольні snapshot збережені."
        },
        {
          "stepOrder": 2,
          "actionText": "Через barrier одночасно PUT return з {note:A} і {note:B}. Зберегти HTTP відповіді та UTC/monotonic інтервали.",
          "expectedText": "Клієнтські інтервали перекриваються. Щонайменше один HTTP 200, інший 200 або контрольована 400/409."
        },
        {
          "stepOrder": 3,
          "actionText": "Повторно GET detail, історії одиниці й локації та контрольних даних. За успіху повторити до трьох разів на нових одиницях.",
          "expectedText": "Рівно один новий RETURNED в обох історіях; попередні події незмінні, примітка успішного запиту, AVAILABLE, currentAssignee=null, returnedAt задано; контрольні дані незмінні."
        }
      ],
      "createdAt": "2026-11-30T15:42:21.53016",
      "updatedAt": "2026-12-17T09:52:15.365881"
    },
    {
      "id": 1891,
      "testId": "TC-EQ-AH-API-004",
      "title": "Одночасні повернення різних одиниць ізольовані",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#concurrentReturnsOfDifferentUnitsRemainIsolated",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN; fixture створює всі локації/співробітника/обладнання. Cleanup завжди: власні receipts/одиниці видалено, моделі archived, співробітник і категорія видалені, локації inactive з GET перевіркою.",
      "testData": null,
      "expectedResult": "Обидва HTTP 200 з клієнтським перекриттям. Кожна одиниця отримує один RETURNED зі своєю приміткою A/B, історія локації +2, попередні події незмінні. Обидва закріплення закриті, AVAILABLE; контрольна одиниця й інша локація незмінні.",
      "tags": "equipment,history,assignment,concurrency,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T11:43:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 532,
      "acId": "AC-06",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити власні локації та три одиниці; дві закріпити за співробітником, зберегти snapshot.",
          "expectedText": "Дві ASSIGNED, третя контрольна."
        },
        {
          "stepOrder": 2,
          "actionText": "Через barrier повернути різні одиниці з A/B; записати інтервали; повторно прочитати detail і всі історії.",
          "expectedText": "Рівно одна подія кожній одиниці без змішування приміток; контрольні дані незмінні."
        }
      ],
      "createdAt": "2026-12-17T09:41:45.933042",
      "updatedAt": "2026-12-17T09:52:21.650926"
    },
    {
      "id": 1892,
      "testId": "TC-EQ-AH-API-005",
      "title": "Повтор повернення не змінює збережений аудит",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#repeatedReturnDoesNotChangeSavedHistory",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN; fixture створює всі локації/співробітника/обладнання. Cleanup завжди: власні receipts/одиниці видалено, моделі archived, співробітник і категорія видалені, локації inactive з GET перевіркою.",
      "testData": null,
      "expectedResult": "Перше повернення додає один RETURNED з A, закриває закріплення і встановлює AVAILABLE. Повтор B повертає 200 або контрольовану 400/409 та не змінює повний detail, історію одиниці, історію локації й іншу локацію.",
      "tags": "equipment,history,assignment,concurrency,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T11:44:04",
      "executionStatusComment": null,
      "acceptanceCriterionId": 532,
      "acId": "AC-06",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити і закріпити власну одиницю, повернути її з {note:A}; зберегти detail і обидві історії.",
          "expectedText": "Одна подія RETURNED, AVAILABLE, currentAssignee=null, returnedAt задано."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторити PUT return зі старого стану з {note:B}; повторно прочитати detail та історії.",
          "expectedText": "Точна незмінність snapshot; A не перезаписано, дубля немає."
        }
      ],
      "createdAt": "2026-12-17T09:41:52.19394",
      "updatedAt": "2026-12-17T09:52:27.911541"
    }
  ]
}
```
