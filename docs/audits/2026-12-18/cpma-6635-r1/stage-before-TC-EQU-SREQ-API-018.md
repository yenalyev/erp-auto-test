# CPMA-6635 evidence

```json
{
  "id": 1865,
  "testId": "TC-EQU-SREQ-API-018",
  "title": "Моє з активного запиту окремо сповіщає керівника локації",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#claimFromRequestNotifiesLocationWithoutAffectingSibling\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-12 → TC-EQU-SREQ-API-018 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#claimFromRequestNotifiesLocationWithoutAffectingSibling. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Claim приймає лише свій request, creator отримує подію прийняття конкретного майна із запиту; A та B не отримують. Сусідній NEW і майно незмінні.",
  "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-018"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:57:08",
  "executionStatusComment": null,
  "acceptanceCriterionId": 801,
  "acId": "AC-12",
  "featureDbId": 160,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Моє з активного запиту: A claim реального equipmentIds snapshot приймає тільки власний request. Creator отримує спеціальне сповіщення про прийняття назви із запиту; A/B не отримують. Контрольний request NEW і майно незмінні. New-request не є передумовою перевірки цієї події.",
      "expectedText": "Claim приймає лише свій request, creator отримує подію прийняття конкретного майна із запиту; A та B не отримують. Сусідній NEW і майно незмінні."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:51:06.624852",
  "updatedAt": "2026-12-18T08:59:02.45716"
}
```
