# TCM evidence

```json
{
  "id": 3011,
  "testId": "TC-EQU-RESP-API-011",
  "title": "Комплект з тимчасово виданим компонентом не переміщується",
  "description": "Запланована Java автоматизація: kitWithTemporarilyUsedPartCannotMove. Публічні API забороняють assign окремого компонента в комплекті та додавання вже виданого компонента. Потрібен погоджений відтворюваний arrange цього legacy-стану; прямі зміни ERP БД не використовуються. План Java: EquipmentResponsibilityApiTest.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "DRAFT",
  "testType": "FUNCTIONAL",
  "preconditions": "Ізольовані динамічні локації, служба, особи й майно; відомий контракт cleanup.",
  "testData": null,
  "expectedResult": "Відмова без relocation і без змін комплекту, його компонентів та контролю.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": "Публічні API забороняють assign окремого компонента в комплекті та додавання вже виданого компонента. Потрібен погоджений відтворюваний arrange цього legacy-стану; прямі зміни ERP БД не використовуються. План Java: EquipmentResponsibilityApiTest.",
  "automation": false,
  "apiAutomationIds": [],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 1295,
  "acId": "AC-05",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити власний комплект і стан з одним виданим компонентом; зберегти kit/parts/control snapshot; виконати реальний send комплекту.",
      "expectedText": "Відмова без relocation і без змін комплекту, його компонентів та контролю."
    }
  ],
  "createdAt": "2026-12-17T11:35:10.076005",
  "updatedAt": "2026-12-17T11:35:10.100453"
}
```
