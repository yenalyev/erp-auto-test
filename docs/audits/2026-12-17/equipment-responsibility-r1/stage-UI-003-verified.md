# TCM evidence

```json
{
  "id": 1916,
  "testId": "TC-EQU-RESP-UI-003",
  "title": "Окремі колонки та незалежні UI-фільтри включно з Не призначено",
  "description": "REQ-EQU-RESP/AC-04; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#columnsAndIndependentUiFilters. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Окремі колонки та незалежні UI-фільтри включно з Не призначено",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-RESP-UI-003"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:38:14.667598",
  "executionStatusComment": null,
  "acceptanceCriterionId": 829,
  "acId": "AC-04",
  "featureDbId": 166,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати columnsAndIndependentUiFilters",
      "expectedText": "Окремі колонки та незалежні UI-фільтри включно з Не призначено"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:19:56.506867",
  "updatedAt": "2026-12-17T11:38:14.731451"
}
```
