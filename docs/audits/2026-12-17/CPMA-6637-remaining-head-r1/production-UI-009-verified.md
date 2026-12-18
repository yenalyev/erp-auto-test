# CPMA-6637 TCM evidence

```json
{
  "id": 3050,
  "testId": "TC-EQU-SCAT-UI-009",
  "title": "Колонка та фільтри категорії: керівник служби, історична перевірка ADMIN збережена",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-14; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#serviceAssetsColumnAndCombinedCategoryFilters. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий. Чинний рольовий ретест перевіряє AC-11; первинний зв’язок AC-14 збережений для історичного ADMIN доказу. Поточний прогін не є повторною перевіркою ADMIN.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на службі A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
  "testData": null,
  "expectedResult": "Колонка та фільтри категорії: керівник служби, історична перевірка ADMIN збережена",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-009"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T17:02:36",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1341,
  "acId": "AC-14",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати serviceAssetsColumnAndCombinedCategoryFilters",
      "expectedText": "Колонка та фільтри категорії: керівник служби, історична перевірка ADMIN збережена"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:50:01.922817",
  "updatedAt": "2026-12-17T16:03:52.628337"
}
```
