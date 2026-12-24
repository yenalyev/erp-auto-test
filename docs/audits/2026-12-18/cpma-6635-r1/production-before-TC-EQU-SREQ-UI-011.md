# CPMA-6635 evidence

```json
{
  "id": 2937,
  "testId": "TC-EQU-SREQ-UI-011",
  "title": "Відхилити в запиті відкриває правильну картку",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectInRequestOpensCorrectRequestAndPersistsReason\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectInRequestOpensCorrectRequestAndPersistsReason. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Замість Не моє є Відхилити в запиті; клік відкриває саме цей request. Причина, REJECTED та особисте приховування збережені; сусіднє майно незмінне.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-011"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T16:01:58",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1262,
  "acId": "AC-08",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "У вільному майні свого запиту немає Не моє, натомість Відхилити в запиті реально відкриває саме його картку. Причина введена й збережена через UI; GET=REJECTED, особисте приховування й сусідня вільна одиниця незмінна.",
      "expectedText": "Замість Не моє є Відхилити в запиті; клік відкриває саме цей request. Причина, REJECTED та особисте приховування збережені; сусіднє майно незмінне."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:50:10.153663",
  "updatedAt": "2026-12-18T09:12:47.771558"
}
```
