# CPMA-6635 evidence

```json
{
  "id": 2938,
  "testId": "TC-EQU-SREQ-UI-012",
  "title": "Власне й позначене майно входять у всі основні фільтри служби",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#serviceAssetsFiltersCombineOwnAndMarkedAcrossLocations\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#serviceAssetsFiltersCombineOwnAndMarkedAcrossLocations. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Три одиниці видно разом; stock/issued/repair, location, дві категорії, model, inventory і reset повертають точні ID. Непозначений контроль відсутній, бізнес-поля незмінні.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-012"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T16:03:09",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1264,
  "acId": "AC-10",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Майно служби: власна одиниця на A разом з двома позначеними на target/control. UI вкладки all/stock/issued/repair, location/category/model/search/reset, точні DOM ID, власне+позначене=3. Непозначений контроль не з'являється, бізнес-поля незмінні.",
      "expectedText": "Три одиниці видно разом; stock/issued/repair, location, дві категорії, model, inventory і reset повертають точні ID. Непозначений контроль відсутній, бізнес-поля незмінні."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:50:10.406263",
  "updatedAt": "2026-12-18T09:13:29.858278"
}
```
