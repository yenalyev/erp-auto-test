# TCM evidence

```json
{
  "id": 2977,
  "testId": "TC-EQU-RESP-API-006",
  "title": "Повернення дозволяє переміщення зі збереженням відповідального",
  "description": "REQ-EQU-RESP/AC-06; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#returnAllowsRelocationAndKeepsResponsible. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Повернення дозволяє переміщення зі збереженням відповідального",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-RESP-API-006"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:29:51.297256",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1296,
  "acId": "AC-06",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати returnAllowsRelocationAndKeepsResponsible",
      "expectedText": "Повернення дозволяє переміщення зі збереженням відповідального"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:18:12.664146",
  "updatedAt": "2026-12-17T11:35:05.779489"
}
```
