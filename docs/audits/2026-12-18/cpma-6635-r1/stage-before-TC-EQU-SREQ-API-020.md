# CPMA-6635 evidence

```json
{
  "id": 1866,
  "testId": "TC-EQU-SREQ-API-020",
  "title": "Адміністратор і відповідна служба списують дозволене майно",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; суміжна позитивна регресія.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-11 → TC-EQU-SREQ-API-020 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN готує власні parent/target/control, службу A, free та marked A майно. Scoped A має equipment.service.write-off на A (повторний GET effective=true), equipment.update/read на target, але не equipment.write-off на target. Окреме право списання не замінюється decide/update. Cleanup власних одиниць із GET.",
  "testData": null,
  "expectedResult": "ADMIN free і авторизована A marked повертають 200; GET=RETIRED, позначка A й фізичні поля збережені, контроль незмінний. Перед cleanup власні одиниці AVAILABLE. Негативний обхід списання локаційним редактором окремо API-010.",
  "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-020"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T16:39:52",
  "executionStatusComment": null,
  "acceptanceCriterionId": 800,
  "acId": "AC-11",
  "featureDbId": 160,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Користувач A має decide A та equipment.update/read на фізичній target; effective права прочитані. ADMIN списує free, A списує marked A: PUT RETIRED/comment. GET обох одиниць і контролю: змінюються лише status/похідний state; позначка, локація, відповідальний та інші поля незмінні. ADMIN відновлює лише власні одиниці AVAILABLE перед cleanup з GET. Старий 403 при grant update лише на A — помилка передумови.",
      "expectedText": "ADMIN free і авторизована A marked повертають 200; GET=RETIRED, позначка A й фізичні поля збережені, контроль незмінний. Перед cleanup власні одиниці AVAILABLE. Негативний обхід списання локаційним редактором окремо API-010."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:51:12.875342",
  "updatedAt": "2026-12-18T08:59:15.974221"
}
```
