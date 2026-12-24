# CPMA-6635 evidence

```json
{
  "id": 1860,
  "testId": "TC-EQU-SREQ-API-014",
  "title": "Інша служба закриває запит як SUPERSEDED з назвою служби у причині",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#otherServiceClaimSupersedesRequestWithTakingServiceReason\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-14 → TC-EQU-SREQ-API-014 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#otherServiceClaimSupersedesRequestWithTakingServiceReason. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Статус SUPERSEDED прийнятний; reason точно Прийнято службою <динамічна назва B>. Replay не змінює closure/reason, B та контроль. Старі REJECTED/null більше не є очікуванням.",
  "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-014"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T09:49:47",
  "executionStatusComment": null,
  "acceptanceCriterionId": 803,
  "acId": "AC-14",
  "featureDbId": 160,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Уточнення користувача 17.12.2026: зберегти NEW snapshot A, B виконує Моє. GET A: SUPERSEDED і точна причина Прийнято службою <назва B>. Replay застарілого ACCEPTED відхиляється без переписування B/причини; фізичні поля, сусідній NEW і контроль незмінні.",
      "expectedText": "Статус SUPERSEDED прийнятний; reason точно Прийнято службою <динамічна назва B>. Replay не змінює closure/reason, B та контроль. Старі REJECTED/null більше не є очікуванням."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:26:45.728982",
  "updatedAt": "2026-12-18T08:58:35.686928"
}
```
