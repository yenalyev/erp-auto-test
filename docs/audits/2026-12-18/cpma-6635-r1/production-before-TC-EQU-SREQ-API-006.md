# CPMA-6635 evidence

```json
{
  "id": 2906,
  "testId": "TC-EQU-SREQ-API-006",
  "title": "Ізоляція прав локації, служби та неавторизованого читання",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#scopedRolesCannotCrossLocationOrService\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#scopedRolesCannotCrossLocationOrService. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Creator створює лише для власної локації та не приймає; змішаний вибір відхиляється атомарно. Decider A приймає A, не змінює B; anonymous не читає. GET підтверджує ізоляцію.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-006"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T16:42:27",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1267,
  "acId": "AC-13",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Два власні актори: creator тільки на target і decider тільки на A. Creator не створює запит із control та не приймає його; decider приймає A, не B. Anonymous не читає деталі. GET усіх сусідів та request після відмов.",
      "expectedText": "Creator створює лише для власної локації та не приймає; змішаний вибір відхиляється атомарно. Decider A приймає A, не змінює B; anonymous не читає. GET підтверджує ізоляцію."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:06:36.968265",
  "updatedAt": "2026-12-18T08:54:34.026064"
}
```
