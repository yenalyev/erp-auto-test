# TCM evidence

```json
{
  "id": 2978,
  "testId": "TC-EQU-RESP-API-007",
  "title": "Усі локації у довіднику та незалежні фільтри двох полів",
  "description": "REQ-EQU-RESP/AC-10; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#candidatesAndIndependentFilters. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Усі локації у довіднику та незалежні фільтри двох полів",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-RESP-API-007"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:38:07.931215",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1300,
  "acId": "AC-10",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати candidatesAndIndependentFilters",
      "expectedText": "Усі локації у довіднику та незалежні фільтри двох полів"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:18:12.992537",
  "updatedAt": "2026-12-17T11:38:07.970126"
}
```
