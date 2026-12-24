# CPMA-6635 evidence

```json
{
  "id": 2927,
  "testId": "TC-EQU-SREQ-UI-007",
  "title": "Позначене майно з ISSUED показує Видано без зміни фізичних даних",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#markedEquipmentKeepsPhysicalFieldsAndShowsIssuedLabel\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#markedEquipmentKeepsPhysicalFieldsAndShowsIssuedLabel. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "У колонці служби A; для state=ISSUED коректний напис Видано. Фізичні поля, AVAILABLE та ISSUED незмінні. Очікування напису На локації скасоване користувачем.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-007"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T09:50:45",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1264,
  "acId": "AC-10",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Уточнення користувача 17.12.2026: одиниця на L має AVAILABLE/ISSUED. Створити й прийняти запит A; відкрити реальну таблицю локації та знайти одиницю. UI: служба A й точний напис Видано. GET: локація, відповідальний, status, state та інші перевірені поля незмінні; screenshot.",
      "expectedText": "У колонці служби A; для state=ISSUED коректний напис Видано. Фізичні поля, AVAILABLE та ISSUED незмінні. Очікування напису На локації скасоване користувачем."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:33:03.147724",
  "updatedAt": "2026-12-18T09:09:58.097569"
}
```
