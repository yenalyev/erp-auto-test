# TCM evidence

```json
{
  "id": 2981,
  "testId": "TC-EQU-RESP-UI-002",
  "title": "Керівник у bulk читає відповідального та видає непозначене майно",
  "description": "REQ-EQU-RESP/AC-03; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#ownerBulkShowsReadOnlyResponsibleAndTemporaryUse. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Керівник у bulk читає відповідального та видає непозначене майно",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-RESP-UI-002"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:38:08.024402",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1293,
  "acId": "AC-03",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати ownerBulkShowsReadOnlyResponsibleAndTemporaryUse",
      "expectedText": "Керівник у bulk читає відповідального та видає непозначене майно"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:18:13.939867",
  "updatedAt": "2026-12-17T11:38:08.063377"
}
```
