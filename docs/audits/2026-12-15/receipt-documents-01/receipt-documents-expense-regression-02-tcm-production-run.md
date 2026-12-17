# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 631,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 631,
    "name": "AUTO receipt-documents-expense-regression-02",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 125,
    "testPlanName": "AUTO TP REQ-WMS-EXPENSE",
    "startedAt": "2026-12-15T15:37:02.071381",
    "completedAt": "2026-12-15T15:37:02.134605",
    "createdAt": "2026-12-15T15:37:02.071478",
    "items": [
      {
        "id": 21992,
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
      "id": 2876,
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
      "acceptanceCriterionId": 1248,
      "acId": "AC-08",
      "featureDbId": 229,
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
      "createdAt": "2026-12-15T15:33:49.007553",
      "updatedAt": "2026-12-15T15:37:02.14101"
    }
  ],
  "readbackVerified": true
}
```
