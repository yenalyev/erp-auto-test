# TCM evidence

```json
{
  "id": 1995,
  "testId": "TC-EQRH-API-001",
  "title": "Збереження повернення без коментаря та з коментарем",
  "description": "Автотест: EquipmentRestoreHistoryApiTest#restorePersistsInBothHistories. Списати власну одиницю; зберегти обидві історії; повернути з comment=null та Unicode; повторити GET. src/test/java/com/erp/tests/functional/equipment/EquipmentRestoreHistoryApiTest.java",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "dev ERP; ADMIN; власні динамічні локації та обладнання; cleanup з GET.",
  "testData": null,
  "expectedResult": "Один новий запис у кожній історії, статус AVAILABLE, попереднє списання та контроль незмінні.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQRH-API-001"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 883,
  "acId": "AC-01",
  "featureDbId": 171,
  "featureId": "REQ-EQU-RESTORE-HISTORY",
  "featureTitle": "Повернення обладнання зі списання — історія операцій",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Списати власну одиницю; зберегти обидві історії; повернути з comment=null та Unicode; повторити GET.",
      "expectedText": "Один новий запис у кожній історії, статус AVAILABLE, попереднє списання та контроль незмінні."
    }
  ],
  "createdAt": "2026-12-17T15:10:02.576932",
  "updatedAt": "2026-12-17T15:10:02.602232"
}
```
