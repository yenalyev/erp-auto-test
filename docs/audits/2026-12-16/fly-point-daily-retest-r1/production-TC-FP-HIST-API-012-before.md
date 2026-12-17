# production TC-FP-HIST-API-012-before

```json
{
  "id": 2894,
  "testId": "TC-FP-HIST-API-012",
  "title": "Найраніше надходження заднім числом без знімка: послідовний контроль",
  "description": "FlyPointOperationHistoryApiTest#sequentialEarliestBackdatedReceiptMatchesDailyEndWithoutSnapshot. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "До 300 секунд залишки 3/13/18, кінці повних днів 3/13/18 та останні операції узгоджені. Відбори зберігають залишки. Запас 18, контрольні 40 незмінні; cleanup архівує власні сутності з GET.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-012"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T11:58:04",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1253,
  "acId": "AC-08",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити власні точку, ресурс і постачальників. Провести +10 у D−1, JDBC підтвердити відсутність знімків; послідовно провести +3 у D−2 та +5 у D. Перечитати історію без фільтрів, за періодом та контрагентом, контрольну точку й запас. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
      "expectedText": "До 300 секунд залишки 3/13/18, кінці повних днів 3/13/18 та останні операції узгоджені. Відбори зберігають залишки. Запас 18, контрольні 40 незмінні; cleanup архівує власні сутності з GET."
    }
  ],
  "createdAt": "2026-12-16T09:52:23.973444",
  "updatedAt": "2026-12-16T10:06:48.982271"
}
```
