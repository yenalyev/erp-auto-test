# CPMA-6637 TCM evidence

```json
{
  "id": 3036,
  "testId": "TC-EQU-SCAT-API-006",
  "title": "Керівник служби Б не читає й не змінює категорії А",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#foreignServiceCannotReadOrMutateCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на службі B без прав на службу A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
  "testData": null,
  "expectedResult": "Керівник служби Б не читає й не змінює категорії А",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SCAT-API-006"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T16:53:00",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1340,
  "acId": "AC-13",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати foreignServiceCannotReadOrMutateCategory",
      "expectedText": "Керівник служби Б не читає й не змінює категорії А"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:49:59.643326",
  "updatedAt": "2026-12-17T16:03:52.627175"
}
```
