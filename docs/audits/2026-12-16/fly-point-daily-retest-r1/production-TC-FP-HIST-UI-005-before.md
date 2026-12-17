# production TC-FP-HIST-UI-005-before

```json
{
  "id": 2897,
  "testId": "TC-FP-HIST-UI-005",
  "title": "Найраніший день без знімка: деталі, денні кінці й UI-фільтри",
  "description": "FlyPointsUiTest#earliestBackdatedDetailsMatchDailyEndsAndStayCorrectUnderUiFilters. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": null,
  "testData": null,
  "expectedResult": "До 300 секунд API та UI мають 3/13/18. Денний кінець та єдина розгорнута операція кожного дня узгоджені. Відбір контрагента залишає 3, періоду D — 18. Скріншоти збережені, запас 18, cleanup підтверджений GET.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-FP-HIST-UI-005"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T12:02:14",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1253,
  "acId": "AC-08",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "На власній точці провести +10 D−1, +3 D−2 від іншого контрагента, +5 D. Підтвердити відсутність знімків. Відкрити картку через список, Історію операцій і розгорнути всі дні. Вибрати контрагента D−2, скинути й вибрати період 1 день. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
      "expectedText": "До 300 секунд API та UI мають 3/13/18. Денний кінець та єдина розгорнута операція кожного дня узгоджені. Відбір контрагента залишає 3, періоду D — 18. Скріншоти збережені, запас 18, cleanup підтверджений GET."
    }
  ],
  "createdAt": "2026-12-16T09:54:28.77591",
  "updatedAt": "2026-12-16T10:06:49.253567"
}
```
