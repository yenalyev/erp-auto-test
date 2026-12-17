# TCM evidence

```json
{
  "id": 2576,
  "testId": "TC-EQ-AH-API-002",
  "title": "Два перекриті повернення створюють одну подію повернення",
  "description": "CPMA-1235. EquipmentAssignmentHistoryApiTest#concurrentReturnCreatesOneHistoryEvent\n\nAutomation source: src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#concurrentReturnCreatesOneHistoryEvent",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev. ADMIN. Динамічно створені тестові локації й обладнання.",
  "testData": null,
  "expectedResult": "Одиниця доступна. В обох історіях є рівно один новий запис «Повернено» з приміткою успішного запиту. Контрольні дані збережені.",
  "tags": "equipment,history,assignment,CPMA-1235",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQ-AH-API-002"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T10:51:16",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1080,
  "acId": "AC-06",
  "featureDbId": 106,
  "featureId": "REQ-EQU-004",
  "featureTitle": "Історія одиниці обладнання",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Зберегти стан закріпленої одиниці. Надіслати два перекриті запити повернення з різними примітками.",
      "expectedText": "Щонайменше один запит успішний, інший успішний або отримує контрольовану відмову."
    },
    {
      "stepOrder": 2,
      "actionText": "Перечитати одиницю, обидві історії та контрольну одиницю.",
      "expectedText": "Одиниця доступна. В обох історіях є рівно один новий запис «Повернено» з приміткою успішного запиту. Контрольні дані збережені."
    }
  ],
  "createdAt": "2026-11-30T15:40:11.294693",
  "updatedAt": "2026-12-16T09:06:35.032587"
}
```
