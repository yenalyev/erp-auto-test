# TCM evidence

```json
{
  "id": 1914,
  "testId": "TC-EQU-RESP-UI-001",
  "title": "Bulk служби має відповідального і приховує тимчасове використання",
  "description": "REQ-EQU-RESP/AC-01; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#serviceBulkHasResponsibleAndMixedWarning. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Bulk служби має відповідального і приховує тимчасове використання",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-RESP-UI-001"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T13:38:16",
  "executionStatusComment": null,
  "acceptanceCriterionId": 826,
  "acId": "AC-01",
  "featureDbId": 166,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати serviceBulkHasResponsibleAndMixedWarning",
      "expectedText": "Bulk служби має відповідального і приховує тимчасове використання"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:19:43.938561",
  "updatedAt": "2026-12-17T11:42:25.440099"
}
```
