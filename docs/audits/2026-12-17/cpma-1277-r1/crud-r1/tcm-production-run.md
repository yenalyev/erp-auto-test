# TCM run readback — http://tcm.local

```json
{
  "endpoint": "http://tcm.local",
  "verified": true,
  "run": {
    "id": 764,
    "name": "AUTO CPMA-1277 adjacent CRUD dev r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 23,
    "testPlanName": "AUTO TP REQ-MFG-DIS",
    "startedAt": "2026-12-17T16:01:12.799318",
    "completedAt": "2026-12-17T16:01:13.159939",
    "createdAt": "2026-12-17T16:01:12.799414",
    "items": [
      {
        "id": 22688,
        "testId": "TC-DIS-001",
        "title": "Створення розбору зменшує запас предмета розбору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-001",
        "executedAt": "2026-12-17T17:54:39"
      },
      {
        "id": 22689,
        "testId": "TC-DIS-002",
        "title": "Видалення розбору повертає запас предмета розбору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-002",
        "executedAt": "2026-12-17T17:54:44"
      },
      {
        "id": 22690,
        "testId": "TC-DIS-003",
        "title": "Збільшення кількості розбору не збільшує запас його предмета",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-003",
        "executedAt": "2026-12-17T17:54:42"
      },
      {
        "id": 22691,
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
        "id": 22692,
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
        "id": 22693,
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
        "id": 22694,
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
      "title": "Створення розбору зменшує запас предмета розбору",
      "description": "Перевірка створення запису розбору та зменшення запасу розібраного ресурсу.",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Адміністратор має доступ до локації; є техкарта розбору та запас предмета розбору.",
      "testData": null,
      "expectedResult": "Запис розбору створено й доступний для перегляду; запас предмета розбору зменшився.",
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
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Зафіксувати запас предмета розбору та створити запис на 2 одиниці.",
          "expectedText": "Запис створено."
        },
        {
          "stepOrder": 2,
          "actionText": "Відкрити запис і порівняти запас до та після розбору.",
          "expectedText": "Запис доступний; запас предмета розбору менший."
        }
      ],
      "createdAt": "2026-08-25T09:54:36.65678",
      "updatedAt": "2026-12-17T16:01:12.886061"
    },
    {
      "id": 1044,
      "testId": "TC-DIS-003",
      "title": "Збільшення кількості розбору не збільшує запас його предмета",
      "description": "Перевірка зміни кількості в збереженому записі розбору.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Є створений запис розбору на локації; запас предмета достатній.",
      "testData": null,
      "expectedResult": "Зміну кількості прийнято; запас предмета розбору після збільшення кількості не вищий, ніж перед ним.",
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
          "actionText": "Створити запис розбору на 1 одиницю та зафіксувати запас предмета.",
          "expectedText": "Запис і запас доступні."
        },
        {
          "stepOrder": 2,
          "actionText": "Збільшити кількість розбору до 2 одиниць і порівняти запас.",
          "expectedText": "Зміну прийнято; запас предмета не збільшився."
        }
      ],
      "createdAt": "2026-08-25T10:04:47.49132",
      "updatedAt": "2026-12-17T16:01:12.978115"
    },
    {
      "id": 1028,
      "testId": "TC-DIS-002",
      "title": "Видалення розбору повертає запас предмета розбору",
      "description": "Перевірка скасування запису розбору й відновлення запасу розібраного ресурсу.",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Є створений запис розбору на локації.",
      "testData": null,
      "expectedResult": "Запис видалено; запас предмета розбору після видалення не менший, ніж перед ним.",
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
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити запис розбору й зафіксувати запас предмета розбору.",
          "expectedText": "Запис і початкове значення запасу доступні."
        },
        {
          "stepOrder": 2,
          "actionText": "Видалити запис і знову перевірити запас.",
          "expectedText": "Видалення підтверджено; запас не менший, ніж перед видаленням."
        }
      ],
      "createdAt": "2026-08-25T09:54:11.392411",
      "updatedAt": "2026-12-17T16:01:12.932666"
    },
    {
      "id": 1577,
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
      "createdAt": "2026-10-10T09:57:04.903984",
      "updatedAt": "2026-12-17T16:01:13.023072"
    },
    {
      "id": 1578,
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
      "createdAt": "2026-10-10T09:57:08.065932",
      "updatedAt": "2026-12-17T16:01:13.068157"
    },
    {
      "id": 1579,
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
      "createdAt": "2026-10-10T09:57:11.665451",
      "updatedAt": "2026-12-17T16:01:13.113691"
    },
    {
      "id": 1580,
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
      "createdAt": "2026-10-10T09:57:15.05464",
      "updatedAt": "2026-12-17T16:01:13.167935"
    }
  ]
}
```
