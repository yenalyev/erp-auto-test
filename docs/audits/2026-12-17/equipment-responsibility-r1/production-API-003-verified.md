# TCM evidence

```json
{
  "id": 2974,
  "testId": "TC-EQU-RESP-API-003",
  "title": "Служба отримує 403 на видачу й повернення тимчасового використання",
  "description": "REQ-EQU-RESP/AC-02; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#serviceCannotAssignOrReturnTemporaryUse. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Служба отримує 403 на видачу й повернення тимчасового використання",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-RESP-API-003"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:38:07.837031",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1292,
  "acId": "AC-02",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати serviceCannotAssignOrReturnTemporaryUse",
      "expectedText": "Служба отримує 403 на видачу й повернення тимчасового використання"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:18:11.716628",
  "updatedAt": "2026-12-17T11:38:07.877437"
}
```
