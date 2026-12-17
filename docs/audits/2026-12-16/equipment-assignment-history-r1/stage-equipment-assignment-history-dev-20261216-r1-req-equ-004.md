# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 322,
    "matched": 3,
    "created": 3,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 322,
    "name": "AUTO equipment-assignment-history-dev-20261216-r1 / REQ-EQU-004",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 10,
    "testPlanName": "AUTO TP REQ-EQU-004",
    "startedAt": "2026-12-16T09:06:24.020167",
    "completedAt": "2026-12-16T09:06:24.297207",
    "createdAt": "2026-12-16T09:06:24.020499",
    "items": [
      {
        "id": 18074,
        "testId": "TC-EQ-AH-API-001",
        "title": "Закріплення і повернення утворюють спільну історію обладнання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-API-001",
        "executedAt": "2026-12-16T10:50:55"
      },
      {
        "id": 18075,
        "testId": "TC-EQ-AH-API-002",
        "title": "Два перекриті повернення створюють одну подію повернення",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (3 failures)\r\n-- failure 1 --\r\nExpected size: 1 but was: 2 in:\r\n[\"eqcomment-e0b638b2 A\", \"eqcomment-e0b638b2 B\"]\r\nat EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:105)\r\n-- failure 2 --\r\nExpected size: 3 but was: 4 in:\r\n[EquipmentHistoryResponse(dateTime=2026-12-16T08:51:19.676Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=RETURNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 повернуто від eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 A),\r\n    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:19.674Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=RETURNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 повернуто від eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 B),\r\n    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:18.740Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=ASSIGNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 закріплено за eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 видано),\r\n    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:16.958Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=ADDED, message=Додано основний засіб eqcomment-e0b638b2 concurrent-return, інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4, invoiceNumber=null, invoiceDownloadUrl=null, comment=null)]\r\nat EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:106)\r\n-- failure 3 --\r\nExpecting actual:\r\n  [\"RETURNED\", \"RETURNED\"]\r\nto contain exactly (and in same order):\r\n  [\"RETURNED\"]\r\nbut some elements were not expected:\r\n  [\"RETURNED\"]\r\nat EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:107)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-API-002",
        "executedAt": "2026-12-16T10:51:16"
      },
      {
        "id": 18076,
        "testId": "TC-EQ-AH-UI-001",
        "title": "Картка показує додавання, закріплення і повернення в одній таблиці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-UI-001",
        "executedAt": "2026-12-16T10:51:51"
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
      "executionStatusAt": "2026-12-16T10:50:55",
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
      "updatedAt": "2026-12-16T09:06:24.249009"
    },
    {
      "id": 1323,
      "testId": "TC-EQ-AH-API-002",
      "title": "Два перекриті повернення створюють одну подію повернення",
      "description": "CPMA-1235. EquipmentAssignmentHistoryApiTest#concurrentReturnCreatesOneHistoryEvent\n\nAutomation source: src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#concurrentReturnCreatesOneHistoryEvent",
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T10:51:16",
      "executionStatusComment": null,
      "acceptanceCriterionId": 532,
      "acId": "AC-06",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Зберегти стан закріпленої одиниці. Надіслати два перекриті запити повернення з різними примітками.",
          "expectedText": "Щонайменше один запит успішний, інший успішний або отримує контрольовану відмову."
        },
        {
          "stepOrder": 2,
          "actionText": "Перечитати одиницю, обидві історії та контрольну одиницю.",
          "expectedText": "Одиниця доступна. В обох історіях є рівно один новий запис «Повернено» з приміткою успішного запиту. Контрольні дані збережені."
        }
      ],
      "createdAt": "2026-11-30T15:42:21.53016",
      "updatedAt": "2026-12-16T09:06:24.275397"
    },
    {
      "id": 1324,
      "testId": "TC-EQ-AH-UI-001",
      "title": "Картка показує додавання, закріплення і повернення в одній таблиці",
      "description": "CPMA-1235. EquipmentAssignmentHistoryUiTest#unitDialogShowsOneHistoryTable\n\nAutomation source: src/test/java/com/erp/tests/ui/EquipmentAssignmentHistoryUiTest.java#unitDialogShowsOneHistoryTable",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN. Динамічно створені тестові локації й обладнання.",
      "testData": null,
      "expectedResult": "Одна таблиця містить «Додано», «Закріплено» та «Повернено» з відповідальним. Окремої секції закріплень немає.",
      "tags": "equipment,history,assignment,CPMA-1235",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQ-AH-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T10:51:51",
      "executionStatusComment": null,
      "acceptanceCriterionId": 420,
      "acId": "AC-02",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У картці одиниці закріпити обладнання за співробітником і повернути його з приміткою.",
          "expectedText": "Дії збережено."
        },
        {
          "stepOrder": 2,
          "actionText": "Перезавантажити картку і звірити таблицю «Історія».",
          "expectedText": "Одна таблиця містить «Додано», «Закріплено» та «Повернено» з відповідальним. Окремої секції закріплень немає."
        }
      ],
      "createdAt": "2026-11-30T15:42:27.781114",
      "updatedAt": "2026-12-16T09:06:24.301731"
    }
  ],
  "readbackVerified": true
}
```
