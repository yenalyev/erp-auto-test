# production TC-FP-HIST-API-011-before

```json
{
  "id": 2782,
  "testId": "TC-FP-HIST-API-011",
  "title": "Денні залишки: формула 15+20−7=28 і перенесення на наступний день",
  "description": "FlyPointOperationHistoryApiTest#dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "D−2: початок 15, надходження 20, видача 7, кінець 28; деталі мають 35 і 28. D−1: початок 28, видача 3, кінець 25. Поточний запас 25; контрольна точка незмінна. Нічний cron і production міграції цим сценарієм не перевіряються.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-011"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T11:55:14",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1195,
  "acId": "AC-07",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Прийняти 15 у D−3 та 20 у D−2, видати 7 у D−2 та 3 у D−1. Дочекатися доступності асинхронних поправок. Перечитати історію з відбором періоду та без; звірити контрольну точку. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
      "expectedText": "D−2: початок 15, надходження 20, видача 7, кінець 28; деталі мають 35 і 28. D−1: початок 28, видача 3, кінець 25. Поточний запас 25; контрольна точка незмінна. Нічний cron і production міграції цим сценарієм не перевіряються."
    }
  ],
  "createdAt": "2026-12-15T08:36:07.956299",
  "updatedAt": "2026-12-16T10:06:48.945144"
}
```
