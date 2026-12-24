# Contract clarification evidence

```json
{
  "id": 1862,
  "testId": "TC-EQU-SREQ-API-015",
  "title": "Створення й скасування сповіщають усіх користувачів адресованої служби",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-12 → TC-EQU-SREQ-API-015 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; власні динамічні target/control та A/B. Адресат локації має чинну бізнес-роль Керівник локації (location-head), один LOCATION grant на target. Scoped користувачі служб мають decide/read на своїх службах. Сесії прогріті. Destructive browser pulls накопичуються; assert доставки за request_id відокремлений від перевірки погодженого тексту. Cleanup лише власних даних із GET.",
  "testData": null,
  "expectedResult": "New і cancelled доставляються обом користувачам A; creator та ізольований B не отримують. Request=CANCELLED, майно без позначки й без зміни бізнес-полів.",
  "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-015"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-18T11:13:55",
  "executionStatusComment": null,
  "acceptanceCriterionId": 801,
  "acId": "AC-12",
  "featureDbId": 160,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Новий запит і скасування: creator target, два користувачі A та ізольований B. Обидві події реально створюються незалежно від наявності попереднього сповіщення. Destructive browser pulls накопичуються 15 с; позитив обом A, відсутність ініціатору/B; GET CANCELLED та незмінність майна.",
      "expectedText": "New і cancelled доставляються обом користувачам A; creator та ізольований B не отримують. Request=CANCELLED, майно без позначки й без зміни бізнес-полів."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:50:47.88784",
  "updatedAt": "2026-12-18T09:26:52.445319"
}
```
