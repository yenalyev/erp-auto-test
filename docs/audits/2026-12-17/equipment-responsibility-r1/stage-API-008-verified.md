# TCM evidence

```json
{
  "id": 1913,
  "testId": "TC-EQU-RESP-API-008",
  "title": "Конкурентні зміни двох полів не втрачають дані",
  "description": "REQ-EQU-RESP/AC-11; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#concurrentIndependentFieldsDoNotLoseUpdates. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Конкурентні зміни двох полів не втрачають дані",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-RESP-API-008"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:29:57.777924",
  "executionStatusComment": null,
  "acceptanceCriterionId": 836,
  "acId": "AC-11",
  "featureDbId": 166,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати concurrentIndependentFieldsDoNotLoseUpdates",
      "expectedText": "Конкурентні зміни двох полів не втрачають дані"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:19:37.590021",
  "updatedAt": "2026-12-17T11:36:35.049962"
}
```
