# TCM evidence

```json
{
  "id": 2976,
  "testId": "TC-EQU-RESP-API-005",
  "title": "Зняття позначки служби очищає лише відповідального",
  "description": "REQ-EQU-RESP/AC-07; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#removingServiceClearsOnlyResponsible. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Зняття позначки служби очищає лише відповідального",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-RESP-API-005"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:29:51.246759",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1297,
  "acId": "AC-07",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати removingServiceClearsOnlyResponsible",
      "expectedText": "Зняття позначки служби очищає лише відповідального"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:18:12.366969",
  "updatedAt": "2026-12-17T11:35:05.427426"
}
```
