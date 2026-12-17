# TCM evidence

```json
{
  "id": 3010,
  "testId": "TC-EQU-RESP-UI-007",
  "title": "Оброблено з коментарем сповіщає службу і прибирає очікування; особу можна призначити",
  "description": "Запланована Java автоматизація: processedPersonRequestNotifiesService. Залежить від UI-006, реалізації workflow й відомого cleanup-контракту. План Java: EquipmentResponsibilityUiTest; не вважається виконуваною автоматизацією.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "DRAFT",
  "testType": "UI",
  "preconditions": "Ізольовані динамічні локації, служба, особи й майно; відомий контракт cleanup.",
  "testData": null,
  "expectedResult": "Коментар доставлений службі, очікування зникає; особу можна призначити. Статус Відхилено відсутній.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": "Залежить від UI-006, реалізації workflow й відомого cleanup-контракту. План Java: EquipmentResponsibilityUiTest; не вважається виконуваною автоматизацією.",
  "automation": false,
  "apiAutomationIds": [],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 1299,
  "acId": "AC-09",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати відкритий власний запит; керівник створює особу, пише коментар і натискає Оброблено. Служба читає сповіщення, Потребує уваги, призначає особу. Повторити обробку без створення з причиною у коментарі.",
      "expectedText": "Коментар доставлений службі, очікування зникає; особу можна призначити. Статус Відхилено відсутній."
    }
  ],
  "createdAt": "2026-12-17T11:35:09.723555",
  "updatedAt": "2026-12-17T11:35:09.748723"
}
```
