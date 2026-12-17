# production TC-FP-HIST-API-014-before

```json
{
  "id": 2896,
  "testId": "TC-FP-HIST-API-014",
  "title": "Початковий знімок і кілька рухів найранішого дня з фільтрами",
  "description": "FlyPointOperationHistoryApiTest#openingSnapshotKeepsMultipleBackdatedMovementsAndFilteredBalancesConsistent. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "До 300 секунд залишки 3/5/15/20 і денні кінці узгоджені; кожен відбір контрагента зберігає повний баланс. Власний знімок видалений у finally з readback, локації та ресурс архівовані. Нічний cron не перевіряється.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-014"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T11:57:05",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1253,
  "acId": "AC-08",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Повторити багаторуховий сценарій API-013 із достовірним нульовим початковим знімком D−2 до першого руху. JDBC seam лише для власної пари точка/ресурс; stock_balance_at підтверджує 0. Глобальні jobs не викликати. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
      "expectedText": "До 300 секунд залишки 3/5/15/20 і денні кінці узгоджені; кожен відбір контрагента зберігає повний баланс. Власний знімок видалений у finally з readback, локації та ресурс архівовані. Нічний cron не перевіряється."
    }
  ],
  "createdAt": "2026-12-16T09:53:47.160877",
  "updatedAt": "2026-12-16T10:06:49.066706"
}
```
