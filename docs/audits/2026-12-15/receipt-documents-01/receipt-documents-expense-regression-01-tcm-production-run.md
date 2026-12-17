# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 630,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 630,
    "name": "AUTO receipt-documents-expense-regression-01",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 125,
    "testPlanName": "AUTO TP REQ-WMS-EXPENSE",
    "startedAt": "2026-12-15T15:35:11.059884",
    "completedAt": "2026-12-15T15:35:11.139558",
    "createdAt": "2026-12-15T15:35:11.060016",
    "items": [
      {
        "id": 21991,
        "testId": "TC-EXP-UI-003",
        "title": "Створення, перегляд, редагування, видалення й вкладення",
        "status": "FAIL",
        "actualResult": "TEST ERROR: застарілий locator expense-write-off-row-{id}-file-{fileId} шукав попереднє відкриття вкладки. Спільна скрепка {id}-files уже працює за новим контрактом одного download; тест виправлено, повторний прогін окремо.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1846620234733538529\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1846620234733538529\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1846620234733538529\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1846620234733538529\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1846620234733538529\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"expense-write-off-row-34-file-6\\\"]\")\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EXP-UI-003",
        "executedAt": "2026-12-15T17:28:21"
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:28:21",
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
      "updatedAt": "2026-12-15T15:35:11.147159"
    }
  ],
  "readbackVerified": true
}
```
