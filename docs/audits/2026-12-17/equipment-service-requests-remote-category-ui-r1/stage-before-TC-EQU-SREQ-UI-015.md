# TCM evidence

```json
{
  "id": 1893,
  "testId": "TC-EQU-SREQ-UI-015",
  "title": "Закріплення і власна категорія служби не блокуються загальною категорією майна",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Усі дії успішні без профільного порівняння: request ACCEPTED, прямий claim має A, UI створює/ставить категорію на власне майно A, endpoint дозволяє A класифікувати позначене віддалене майно. Загальні категорії, фізичні поля, контроль і сусідня B незмінні; categories equipmentCount=3. Cleanup видаляє лише own categories і owned data.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-015"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T12:04:28",
  "executionStatusComment": null,
  "acceptanceCriterionId": 799,
  "acId": "AC-10",
  "featureDbId": 160,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити дві віддалені одиниці різних загальних категорій, власну одиницю на A й контроль. Scoped A має decide/read/update на A, не має update на фізичних target/control. Через реальний UI прийняти запит і виконати Моє без запиту. У bulk UI на власній одиниці A створити та призначити свою категорію; тим самим actor через PUT categories/equipment призначити її двом віддаленим позначеним одиницям. GET serviceCategory/count=3, загальні категорії/фізичні поля й контроль незмінні; B не бачить категорії A. UI-призначення категорії віддаленим одиницям не покривається.",
      "expectedText": "Усі дії успішні без профільного порівняння: request ACCEPTED, прямий claim має A, UI створює/ставить категорію на власне майно A, endpoint дозволяє A класифікувати позначене віддалене майно. Загальні категорії, фізичні поля, контроль і сусідня B незмінні; categories equipmentCount=3. Cleanup видаляє лише own categories і owned data."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-17T09:56:44.373363",
  "updatedAt": "2026-12-17T10:06:47.96181"
}
```
