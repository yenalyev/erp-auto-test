# TCM evidence

```json
{
  "id": 2984,
  "testId": "TC-EQU-RESP-UI-005",
  "title": "Служба відкриває форму запиту особи з трьома полями",
  "description": "REQ-EQU-RESP/AC-08; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#serviceCanOpenNewPersonRequestForm. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Служба відкриває форму запиту особи з трьома полями",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-RESP-UI-005"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T13:37:08",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1298,
  "acId": "AC-08",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати serviceCanOpenNewPersonRequestForm",
      "expectedText": "Служба відкриває форму запиту особи з трьома полями"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:18:14.819573",
  "updatedAt": "2026-12-17T11:41:54.900996"
}
```
