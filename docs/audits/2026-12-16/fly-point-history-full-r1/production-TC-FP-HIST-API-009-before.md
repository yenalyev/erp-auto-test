# production TC-FP-HIST-API-009-before

```json
{
  "id": 2732,
  "testId": "TC-FP-HIST-API-009",
  "title": "Надзвичайна подія безпосередньо на точці та скасування",
  "description": "FlyPointOperationHistoryApiTest#incidentAtPointDebitsStockOnceAndCancellationRestoresHistory. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Окремий видатковий рядок надзвичайної події на 3 із залишком 7, totalOut=3. Після скасування запас 10 та лише надходження; контрольна точка незмінна.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-009"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T12:27:17",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1137,
  "acId": "AC-02",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Прийняти 10 на точку та 7 на контрольну. Створити надзвичайну подію на точці на 3 через POST incidents/storages. Перечитати історію, потім скасувати подію.",
      "expectedText": "Окремий видатковий рядок надзвичайної події на 3 із залишком 7, totalOut=3. Після скасування запас 10 та лише надходження; контрольна точка незмінна."
    }
  ],
  "createdAt": "2026-12-09T07:26:19.149922",
  "updatedAt": "2026-12-16T10:39:01.487072"
}
```
