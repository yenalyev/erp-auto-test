# production TC-FP-HIST-API-007-before

```json
{
  "id": 2730,
  "testId": "TC-FP-HIST-API-007",
  "title": "Списання малоцінного ресурсу та скасування в історії точки",
  "description": "FlyPointOperationHistoryApiTest#lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Рівно один LOW_VALUE_WRITE_OFF OUT на 3 із залишком 7; після скасування запас 10 та лише початкове надходження. Контрольна точка незмінна.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-007"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-08T17:25:40",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1137,
  "acId": "AC-02",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ресурс LOW_VALUE_ITEM; прийняти 10 на точку та 7 на контрольну; списати 3, перечитати історію, скасувати власне списання й повторити GET.",
      "expectedText": "Рівно один LOW_VALUE_WRITE_OFF OUT на 3 із залишком 7; після скасування запас 10 та лише початкове надходження. Контрольна точка незмінна."
    }
  ],
  "createdAt": "2026-12-08T15:14:10.919688",
  "updatedAt": "2026-12-08T15:33:40.051713"
}
```
