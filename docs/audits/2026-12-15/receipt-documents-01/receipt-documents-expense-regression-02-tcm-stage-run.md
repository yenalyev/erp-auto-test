# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 309,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 309,
    "name": "AUTO receipt-documents-expense-regression-02",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 46,
    "testPlanName": "AUTO TP REQ-WMS-EXPENSE",
    "startedAt": "2026-12-15T15:37:05.2577",
    "completedAt": "2026-12-15T15:37:05.32407",
    "createdAt": "2026-12-15T15:37:05.258085",
    "items": [
      {
        "id": 18005,
        "testId": "TC-EXP-UI-003",
        "title": "Створення, перегляд, редагування, видалення й вкладення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EXP-UI-003",
        "executedAt": "2026-12-15T17:35:42"
      }
    ]
  },
  "cases": [
    {
      "id": 1564,
      "testId": "TC-EXP-UI-003",
      "title": "Створення, перегляд, редагування, видалення й вкладення",
      "description": "ExpenseWriteOffUiTest#createEditDeleteAndAttachment; suite expense-write-off. docs/REQ-WMS-EXPENSE.md.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Власні локації A/B, постачальник і ресурси; ADMIN для підготовки. Cleanup лише власних ID.",
      "testData": null,
      "expectedResult": "UI create/edit/delete зберігає дані й точні залишки; одна спільна скрепка одразу завантажує PNG з оригінальною назвою та точними байтами; контрольна локація незмінна, delete відновлює baseline.",
      "tags": "expense-write-off,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EXP-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:35:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 662,
      "acId": "AC-08",
      "featureDbId": 141,
      "featureId": "REQ-WMS-EXPENSE",
      "featureTitle": "Списання витрат",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Через UI створити 2 raw, 2 людей × 0,5 години з PNG-вкладенням.",
          "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "Переглянути запис і повторно GET дані; звірити склад і байти файла.",
          "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
        },
        {
          "stepOrder": 3,
          "actionText": "З журналу натиснути скрепку одного файла; звірити tooltip, назву й точні завантажені байти; відредагувати кількість до 10 й опис через UI.",
          "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
        },
        {
          "stepOrder": 4,
          "actionText": "Видалити з журналу, підтвердити 404 та відновлення baseline.",
          "expectedText": "UI create/edit/delete зберігає дані й точні залишки; одна спільна скрепка одразу завантажує PNG з оригінальною назвою та точними байтами; контрольна локація незмінна, delete відновлює baseline."
        }
      ],
      "createdAt": "2026-12-07T10:39:19.443462",
      "updatedAt": "2026-12-15T15:37:05.329368"
    }
  ],
  "readbackVerified": true
}
```
