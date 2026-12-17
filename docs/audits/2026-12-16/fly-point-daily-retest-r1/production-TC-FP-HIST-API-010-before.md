# production TC-FP-HIST-API-010-before

```json
{
  "id": 2733,
  "testId": "TC-FP-HIST-API-010",
  "title": "Проведене списання Файти відображається в історії точки",
  "description": "FlyPointOperationHistoryApiTest#completedFlightWriteOffAppearsExactlyOnceInPointHistory. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Запис COMPLETED, запас точки 7, один REMOVED OUT із джерелом WRITE_OFF на 3 та залишком 7. Повторне проведення не змінює запас або історію. Контрольна точка незмінна. Перевірка починається після імпорту джерела, без виклику глобальної синхронізації Файти.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-010"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T11:55:03",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1137,
  "acId": "AC-02",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "На власних точках прийняти 10 і 7. Підготувати власний PENDING FLIGHT запис на 3 у storage_item_write_off через JDBC, провести через write-off/complete та перечитати журнал й історію. Повторити complete.",
      "expectedText": "Запис COMPLETED, запас точки 7, один REMOVED OUT із джерелом WRITE_OFF на 3 та залишком 7. Повторне проведення не змінює запас або історію. Контрольна точка незмінна. Перевірка починається після імпорту джерела, без виклику глобальної синхронізації Файти."
    }
  ],
  "createdAt": "2026-12-09T07:26:19.439006",
  "updatedAt": "2026-12-16T10:06:48.907992"
}
```
