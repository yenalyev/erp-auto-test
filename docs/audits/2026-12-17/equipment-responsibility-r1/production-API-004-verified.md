# TCM evidence

```json
{
  "id": 2975,
  "testId": "TC-EQU-RESP-API-004",
  "title": "Керівник видає непозначене майно тільки своєї локації і не змінює відповідального",
  "description": "REQ-EQU-RESP/AC-03; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#locationOwnerCanUseUnmarkedButCannotChangeResponsible. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Керівник видає непозначене майно тільки своєї локації і не змінює відповідального",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-RESP-API-004"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:38:07.884798",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1293,
  "acId": "AC-03",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати locationOwnerCanUseUnmarkedButCannotChangeResponsible",
      "expectedText": "Керівник видає непозначене майно тільки своєї локації і не змінює відповідального"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:18:12.034274",
  "updatedAt": "2026-12-17T11:38:07.924066"
}
```
