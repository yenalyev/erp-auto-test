# CPMA-6635 evidence

```json
{
  "id": 2934,
  "testId": "TC-EQU-SREQ-UI-008",
  "title": "Фільтри вільного майна комбінуються й скидаються",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeFiltersSearchLocationCategoryAndResetShowExactIds\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeFiltersSearchLocationCategoryAndResetShowExactIds. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "UI пошук за назвою/інвентарним/SN, location/category, порожній перетин і reset показують точні очікувані ID; snapshots усіх одиниць незмінні.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-008"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T16:00:30",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1262,
  "acId": "AC-08",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Реальні free-equipment фільтри: пошук назви, інвентарного та S/N; власні target/control і дві категорії. Комбінації location+category, порожній перетин, reset. Перевіряються точні DOM ID, а не лише count; жодні дані не мутують.",
      "expectedText": "UI пошук за назвою/інвентарним/SN, location/category, порожній перетин і reset показують точні очікувані ID; snapshots усіх одиниць незмінні."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:50:09.3047",
  "updatedAt": "2026-12-18T09:10:40.849599"
}
```
