# TCM evidence

```json
{
  "id": 2983,
  "testId": "TC-EQU-RESP-UI-004",
  "title": "Завантажений Excel містить дві колонки з правильними людьми",
  "description": "REQ-EQU-RESP/AC-04; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#downloadedExcelContainsBothPeopleInTheirColumns. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Завантажений Excel містить дві колонки з правильними людьми",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-RESP-UI-004"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:38:08.114487",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1294,
  "acId": "AC-04",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати downloadedExcelContainsBothPeopleInTheirColumns",
      "expectedText": "Завантажений Excel містить дві колонки з правильними людьми"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:18:14.545908",
  "updatedAt": "2026-12-17T11:38:08.152976"
}
```
