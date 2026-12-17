# TCM evidence

```json
{
  "id": 2981,
  "testId": "TC-EQU-RESP-UI-002",
  "title": "Bulk керівника не показує відповідального і не змінює збережене призначення",
  "description": "REQ-EQU-RESP/AC-03; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#ownerBulkOmitsResponsibleAndPreservesIt. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC. Уточнення користувача 17.12.2026 замінює попереднє очікування. Попередній FAIL збережений в історії та не вважається актуальним дефектом.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "Bulk керівника не показує відповідального і не змінює збережене призначення",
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
  "executionStatusAt": "2026-12-17T13:30:02",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1293,
  "acId": "AC-03",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати ownerBulkOmitsResponsibleAndPreservesIt",
      "expectedText": "Bulk керівника не показує відповідального і не змінює збережене призначення"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:18:13.939867",
  "updatedAt": "2026-12-17T12:33:06.260299"
}
```
