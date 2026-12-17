# TCM evidence

```json
{
  "id": 1907,
  "testId": "TC-EQU-RESP-API-002",
  "title": "Поставити, замінити та зняти відповідального без зміни тимчасового використання",
  "description": "REQ-EQU-RESP/AC-01; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#responsibleLifecyclePreservesTemporaryUse. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Поставити, замінити та зняти відповідального без зміни тимчасового використання",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-RESP-API-002"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:38:14.285328",
  "executionStatusComment": null,
  "acceptanceCriterionId": 826,
  "acId": "AC-01",
  "featureDbId": 166,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати responsibleLifecyclePreservesTemporaryUse",
      "expectedText": "Поставити, замінити та зняти відповідального без зміни тимчасового використання"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:18:59.763728",
  "updatedAt": "2026-12-17T11:38:14.339418"
}
```
