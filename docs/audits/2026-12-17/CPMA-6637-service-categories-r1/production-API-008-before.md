# CPMA-6637 TCM evidence

```json
{
  "id": 3038,
  "testId": "TC-EQU-SCAT-API-008",
  "title": "Конкурентна унікальність назв і збереження сумісних створень",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-02; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#concurrentUniqueNamesStayUniqueAndDistinctNamesPersist. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Конкурентна унікальність назв і збереження сумісних створень",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SCAT-API-008"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T16:52:41",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1329,
  "acId": "AC-02",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати concurrentUniqueNamesStayUniqueAndDistinctNamesPersist",
      "expectedText": "Конкурентна унікальність назв і збереження сумісних створень"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:49:59.911978",
  "updatedAt": "2026-12-17T15:05:10.491113"
}
```
