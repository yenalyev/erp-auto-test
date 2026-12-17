# TCM evidence

```json
{
  "id": 1947,
  "testId": "TC-EQU-RESP-UI-009",
  "title": "Керівник через bulk видає та знімає тимчасове використання непозначеного майна",
  "description": "REQ-EQU-RESP/AC-03; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#ownerBulkAssignsAndClearsTemporaryUse. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Керівник через bulk видає та знімає тимчасове використання непозначеного майна",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-RESP-UI-009"
  ],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 828,
  "acId": "AC-03",
  "featureDbId": 166,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати ownerBulkAssignsAndClearsTemporaryUse",
      "expectedText": "Керівник через bulk видає та знімає тимчасове використання непозначеного майна"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T12:35:44.931172",
  "updatedAt": "2026-12-17T12:35:44.951924"
}
```
