# production TC-FP-HIST-API-008-before

```json
{
  "id": 2731,
  "testId": "TC-FP-HIST-API-008",
  "title": "Видача заднім числом перераховує наступні залишки",
  "description": "FlyPointOperationHistoryApiTest#backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Дати D−2/D−1/D мають залишки 10/6/13. Видатковий рядок REMOVED OUT має кількість 4, відбір D — залишок 13. Поточні запаси 13/4; контрольний ресурс незмінний.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-008"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T11:52:59",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1139,
  "acId": "AC-04",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Прийняти +10 у D−2 і +7 у D; зберегти історію контрольного ресурсу; видати 4 у D−1 на власну іншу точку й підтвердити доставку відправником. Перечитати історію за всі дати та лише D. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
      "expectedText": "Дати D−2/D−1/D мають залишки 10/6/13. Видатковий рядок REMOVED OUT має кількість 4, відбір D — залишок 13. Поточні запаси 13/4; контрольний ресурс незмінний."
    }
  ],
  "createdAt": "2026-12-09T07:22:31.738999",
  "updatedAt": "2026-12-16T10:06:48.831081"
}
```
