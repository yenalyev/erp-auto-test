# TCM evidence

```json
{
  "id": 1940,
  "testId": "TC-EQU-RESP-API-009",
  "title": "Лише керівник власної локації та адмін створюють осіб",
  "description": "REQ-EQU-RESP/AC-10; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#onlyOwnerAndAdminCreatePeople. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Лише керівник власної локації та адмін створюють осіб",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-RESP-API-009"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:38:57.557131",
  "executionStatusComment": null,
  "acceptanceCriterionId": 835,
  "acId": "AC-10",
  "featureDbId": 166,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати onlyOwnerAndAdminCreatePeople",
      "expectedText": "Лише керівник власної локації та адмін створюють осіб"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:33:00.277943",
  "updatedAt": "2026-12-17T11:38:57.582919"
}
```
