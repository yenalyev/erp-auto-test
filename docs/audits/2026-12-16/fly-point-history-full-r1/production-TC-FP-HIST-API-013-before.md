# production TC-FP-HIST-API-013-before

```json
{
  "id": 2895,
  "testId": "TC-FP-HIST-API-013",
  "title": "Кілька рухів найранішого дня без знімка та приховані фільтром сусіди",
  "description": "FlyPointOperationHistoryApiTest#multipleEarliestDayMovementsKeepFullBalancesUnderCounterpartyAndPeriodFilters. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "До 300 секунд залишки 3/5/15/20. Кінець D−2=5, D−1=15, D=20. Прихований наступний або попередній рух не спотворює відповідно 3 або 5. Лише D показує 20, запас 20, контрольна точка незмінна; cleanup підтверджений GET.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-013"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T12:27:41",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1253,
  "acId": "AC-08",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Провести +10 D−1, підтвердити відсутність знімків; +3 і +2 D−2 від різних постачальників, +5 D. Застосувати період D−2 та окремо кожного контрагента; також лише D. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
      "expectedText": "До 300 секунд залишки 3/5/15/20. Кінець D−2=5, D−1=15, D=20. Прихований наступний або попередній рух не спотворює відповідно 3 або 5. Лише D показує 20, запас 20, контрольна точка незмінна; cleanup підтверджений GET."
    }
  ],
  "createdAt": "2026-12-16T09:53:05.617707",
  "updatedAt": "2026-12-16T10:39:01.654975"
}
```
