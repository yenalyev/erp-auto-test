# CPMA-6635 evidence

```json
{
  "id": 1847,
  "testId": "TC-EQU-SREQ-API-010",
  "title": "Локаційний редактор та інша служба не списують вільне або позначене майно",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#locationEditorCannotWriteOffFreeOrMarkedEquipment\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-11 → TC-EQU-SREQ-API-010 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#locationEditorCannotWriteOffFreeOrMarkedEquipment. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN створює власні target/control, служби A/B та майно. Керівник локації (чинна бізнес-роль) і служба B мають equipment.update/read на target. B має equipment.service.write-off лише на B; обидва не мають decide A та service.manage target. B не має equipment.write-off на target. Effective права перевірені GET.",
  "testData": null,
  "expectedResult": "Усі чотири PUT RETIRED (editor/B × free/marked A) повертають контрольовану відмову 400/403. Повторні GET майна і контролю не змінюються. Cleanup власних даних підтверджено GET.",
  "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-010"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T16:59:05",
  "executionStatusComment": null,
  "acceptanceCriterionId": 800,
  "acId": "AC-11",
  "featureDbId": 160,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Перевірити effective права обох акторів. Кожним виконати PUT /status {status:RETIRED,comment} для власних free та marked A одиниць.",
      "expectedText": "Усі чотири запити відхилено; однаковий payload для обох ролей."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторити GET кожної одиниці й контрольного майна. При неочікуваному RETIRED відновити ADMIN перед tracked cleanup.",
      "expectedText": "Відмови зберігають бізнес-дані; контроль незмінний; cleanup підтверджений."
    }
  ],
  "createdAt": "2026-12-16T13:14:21.818506",
  "updatedAt": "2026-12-18T08:58:08.979027"
}
```
