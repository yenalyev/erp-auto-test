# CPMA-6635 evidence

```json
{
  "id": 2933,
  "testId": "TC-EQU-SREQ-API-021",
  "title": "Конфліктні масові позначки атомарно відхиляються",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#mixedBulkClaimAndHideRejectAtomicallyWithoutSideEffects\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#mixedBulkClaimAndHideRejectAtomicallyWithoutSideEffects. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Claim/hide зі змішаним free та marked-by-B повертають контрольовану відмову, не змінюють жодної одиниці, списків вільного/прихованого A і позначки B.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-021"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:58:57",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1268,
  "acId": "AC-14",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Bulk mark snapshot [free, owned-by-B] від A: claim/hide повинні атомарно відхилятися без часткового запису. Повторні GET обох одиниць, приватні списки A/B і контроль; happy bulk дії окремо покриває реальний UI.",
      "expectedText": "Claim/hide зі змішаним free та marked-by-B повертають контрольовану відмову, не змінюють жодної одиниці, списків вільного/прихованого A і позначки B."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:50:09.023816",
  "updatedAt": "2026-12-18T09:05:00.535196"
}
```
