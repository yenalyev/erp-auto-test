# production TC-FP-HIST-API-004-before

```json
{
  "id": 2669,
  "testId": "TC-FP-HIST-API-004",
  "title": "Паралельні отримання зі спільним ресурсом і різними датами",
  "description": "FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Є три окремі записи, залишки 3, 13, 18 за датами, денні кінці 3/13/18 узгоджені з деталями, підсумковий запас 18, історія контрольної точки без змін. Також AC-08.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-004"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T12:06:50",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1140,
  "acId": "AC-05",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "До +10 у D−1 одночасно додати +3 у D−2 та +5 у D. JDBC підтвердити відсутність знімків. Підтвердити перекриття клієнтських викликів, зберегти стан поправок; перевірити також денні кінці. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
      "expectedText": "Є три окремі записи, залишки 3, 13, 18 за датами, денні кінці 3/13/18 узгоджені з деталями, підсумковий запас 18, історія контрольної точки без змін. Також AC-08."
    }
  ],
  "createdAt": "2026-12-07T07:52:02.403652",
  "updatedAt": "2026-12-16T10:14:52.461659"
}
```
