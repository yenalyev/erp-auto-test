# TCM evidence

```json
{
  "id": 1906,
  "testId": "TC-EQU-RESP-API-001",
  "title": "Відфільтрований bulk payload змінює лише позначене службою майно",
  "description": "REQ-EQU-RESP/AC-01; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#filteredSelectionUpdatesOnlyMarkedAsset. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC. Уточнення користувача 17.12.2026: UI відсіює сторонні ID до запиту; API може відхилити змішаний список. Кейс перевіряє збереження відфільтрованого payload, не саму UI-фільтрацію. Історичний FAIL 404 належить попередньому непогодженому API-очікуванню, не є дефектом продукту.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Відфільтрований bulk payload змінює лише позначене службою майно",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-RESP-API-001"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:38:14.220045",
  "executionStatusComment": null,
  "acceptanceCriterionId": 826,
  "acId": "AC-01",
  "featureDbId": 166,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати filteredSelectionUpdatesOnlyMarkedAsset",
      "expectedText": "Відфільтрований bulk payload змінює лише позначене службою майно"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:18:53.467975",
  "updatedAt": "2026-12-17T11:45:36.115546"
}
```
