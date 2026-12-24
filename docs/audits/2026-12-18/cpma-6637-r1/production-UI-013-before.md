# CPMA-6637 TCM evidence

```json
{
  "id": 3059,
  "testId": "TC-EQU-SCAT-UI-013",
  "title": "Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-10; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#inlineCategoryValidatesBlankDuplicateAndCancel. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. Штатний Керівник локації лише на власній динамічній службі A, без ручних permission keys. ADMIN готує дані та читає persisted контроль; усі перевірювані UI дії виконує керівник служби. Role/grants/effective збережені.",
  "testData": null,
  "expectedResult": "Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-013"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-18T11:09:30",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1337,
  "acId": "AC-10",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати inlineCategoryValidatesBlankDuplicateAndCancel",
      "expectedText": "Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:55:23.822592",
  "updatedAt": "2026-12-18T09:14:12.698414"
}
```
