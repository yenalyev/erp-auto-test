# TCM run readback — http://localhost:18100

```json
{
  "endpoint": "http://localhost:18100",
  "verified": true,
  "run": {
    "id": 436,
    "name": "AUTO CPMA-1277 adjacent CRUD dev r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 29,
    "testPlanName": "AUTO TP REQ-MFG-DIS",
    "startedAt": "2026-12-17T16:03:08.786388",
    "completedAt": "2026-12-17T16:03:09.424136",
    "createdAt": "2026-12-17T16:03:08.786679",
    "items": [
      {
        "id": 18701,
        "testId": "TC-DIS-001",
        "title": "Create disassemble adjusts stock",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-001",
        "executedAt": "2026-12-17T17:54:39"
      },
      {
        "id": 18702,
        "testId": "TC-DIS-002",
        "title": "Delete disassemble restores input",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-002",
        "executedAt": "2026-12-17T17:54:44"
      },
      {
        "id": 18703,
        "testId": "TC-DIS-003",
        "title": "Update disassemble adjusts stock",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-003",
        "executedAt": "2026-12-17T17:54:42"
      },
      {
        "id": 18704,
        "testId": "TC-DIS-004",
        "title": "Створення розбору додає отримані компоненти",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-004",
        "executedAt": "2026-12-17T17:54:47"
      },
      {
        "id": 18705,
        "testId": "TC-DIS-005",
        "title": "Зміна кількості розбору точно перераховує обидва запаси",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-005",
        "executedAt": "2026-12-17T17:54:48"
      },
      {
        "id": 18706,
        "testId": "TC-DIS-006",
        "title": "Видалення розбору скасовує надходження компонентів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-006",
        "executedAt": "2026-12-17T17:54:51"
      },
      {
        "id": 18707,
        "testId": "TC-DIS-007",
        "title": "Розбір однієї локації не змінює запаси іншої",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-007",
        "executedAt": "2026-12-17T17:54:53"
      }
    ]
  },
  "cases": [
    {
      "id": 1031,
      "testId": "TC-DIS-001",
      "title": "Create disassemble adjusts stock",
      "description": null,
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:54:39",
      "executionStatusComment": null,
      "acceptanceCriterionId": 402,
      "acId": "AC-01",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [],
      "createdAt": "2026-08-25T09:54:36.65678",
      "updatedAt": "2026-12-17T16:03:08.966431"
    },
    {
      "id": 1044,
      "testId": "TC-DIS-003",
      "title": "Update disassemble adjusts stock",
      "description": null,
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "PUT 2xx; input stock не збільшується",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:54:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 402,
      "acId": "AC-01",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити розбір на 1 од.",
          "expectedText": "HTTP 200"
        },
        {
          "stepOrder": 2,
          "actionText": "PUT збільшити amount до 2",
          "expectedText": "HTTP 2xx; input зменшився або не зріс"
        }
      ],
      "createdAt": "2026-08-25T10:04:47.49132",
      "updatedAt": "2026-12-17T16:03:09.095611"
    },
    {
      "id": 1028,
      "testId": "TC-DIS-002",
      "title": "Delete disassemble restores input",
      "description": null,
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:54:44",
      "executionStatusComment": null,
      "acceptanceCriterionId": 402,
      "acId": "AC-01",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [],
      "createdAt": "2026-08-25T09:54:11.392411",
      "updatedAt": "2026-12-17T16:03:09.027032"
    },
    {
      "id": 2008,
      "testId": "TC-DIS-004",
      "title": "Створення розбору додає отримані компоненти",
      "description": "Під час створення розбору фактично отримана кількість компонента надходить на обрану локацію.",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Є доступ до двох локацій, техкарта розбору та достатні запаси.",
      "testData": null,
      "expectedResult": "Запас отриманого компонента збільшився на 2 одиниці — фактично зазначену кількість.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:54:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 402,
      "acId": "AC-01",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Зафіксувати запас компонента на локації, створити розбір із фактичним виходом 2 одиниці та повторно перевірити запас.",
          "expectedText": "Запас компонента збільшився на 2 одиниці."
        }
      ],
      "createdAt": "2026-12-17T16:00:02.150968",
      "updatedAt": "2026-12-17T16:03:09.16875"
    },
    {
      "id": 2009,
      "testId": "TC-DIS-005",
      "title": "Зміна кількості розбору точно перераховує обидва запаси",
      "description": "Зміна запису розбору з 1 до 2 одиниць перераховує запас предмета й фактично отриманого компонента.",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Є доступ до двох локацій, техкарта розбору та достатні запаси.",
      "testData": null,
      "expectedResult": "Запас предмета зменшився ще на 1 одиницю, а запас отриманого компонента збільшився ще на 1 одиницю.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:54:48",
      "executionStatusComment": null,
      "acceptanceCriterionId": 402,
      "acId": "AC-01",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити розбір на 1 одиницю з фактичним виходом 1 одиниця, потім змінити обидві кількості на 2 та порівняти запаси.",
          "expectedText": "Предмета стало на 1 одиницю менше, компонента — на 1 одиницю більше."
        }
      ],
      "createdAt": "2026-12-17T16:00:06.390509",
      "updatedAt": "2026-12-17T16:03:09.252882"
    },
    {
      "id": 2010,
      "testId": "TC-DIS-006",
      "title": "Видалення розбору скасовує надходження компонентів",
      "description": "Видалення запису розбору відновлює запас предмета й скасовує надходження фактично отриманого компонента.",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Є доступ до двох локацій, техкарта розбору та достатні запаси.",
      "testData": null,
      "expectedResult": "Після видалення запису запас предмета збільшився на 1 одиницю, а запас компонента зменшився на 1 одиницю.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:54:51",
      "executionStatusComment": null,
      "acceptanceCriterionId": 402,
      "acId": "AC-01",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити розбір на 1 одиницю з фактичним виходом 1 одиниця, зафіксувати запаси, видалити запис і перевірити їх знову.",
          "expectedText": "Предмета стало на 1 одиницю більше, компонента — на 1 одиницю менше."
        }
      ],
      "createdAt": "2026-12-17T16:00:10.771085",
      "updatedAt": "2026-12-17T16:03:09.340475"
    },
    {
      "id": 2011,
      "testId": "TC-DIS-007",
      "title": "Розбір однієї локації не змінює запаси іншої",
      "description": "Розбір предмета на одній локації не впливає на запаси цього предмета й отриманого компонента на іншій локації.",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Є доступ до двох локацій, техкарта розбору та достатні запаси.",
      "testData": null,
      "expectedResult": "Запаси предмета та компонента на другій локації не змінилися.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:54:53",
      "executionStatusComment": null,
      "acceptanceCriterionId": 402,
      "acId": "AC-01",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Зафіксувати запаси предмета й компонента на другій локації, створити розбір на першій і повторити перевірку другої.",
          "expectedText": "Обидва запаси другої локації залишилися незмінними."
        }
      ],
      "createdAt": "2026-12-17T16:00:15.009376",
      "updatedAt": "2026-12-17T16:03:09.434903"
    }
  ]
}
```
