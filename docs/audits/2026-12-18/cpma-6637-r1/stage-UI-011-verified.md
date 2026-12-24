# CPMA-6637 TCM evidence

```json
{
  "id": 1982,
  "testId": "TC-EQU-SCAT-UI-011",
  "title": "Excel вітрини містить категорію та правильне значення",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-15; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#downloadedExcelContainsServiceCategoryAndValue. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на службі A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
  "testData": null,
  "expectedResult": "Excel вітрини містить категорію та правильне значення",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-011"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-18T11:08:20",
  "executionStatusComment": null,
  "acceptanceCriterionId": 877,
  "acId": "AC-15",
  "featureDbId": 169,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати downloadedExcelContainsServiceCategoryAndValue",
      "expectedText": "Excel вітрини містить категорію та правильне значення"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:51:00.193872",
  "updatedAt": "2026-12-18T09:20:33.689999"
}
```
