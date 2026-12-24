# CPMA-6637 TCM evidence

```json
{
  "id": 3061,
  "testId": "TC-EQU-SCAT-API-010",
  "title": "Уточнення: служба категоризує лише своєю категорією позначене нею майно без update фізичної локації",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-07; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev. Два окремі користувачі зі штатною роллю Керівник локації лише на службі A або B, без ручних permission keys та без equipment.update на фізичній target. ADMIN готує й повторно читає власне динамічне майно; role/grants/effective збережені.",
  "testData": null,
  "expectedResult": "Уточнення: служба категоризує лише своєю категорією позначене нею майно без update фізичної локації",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SCAT-API-010"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-18T11:09:42",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1334,
  "acId": "AC-07",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate",
      "expectedText": "Уточнення: служба категоризує лише своєю категорією позначене нею майно без update фізичної локації"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T15:18:28.912016",
  "updatedAt": "2026-12-18T09:11:42.616258"
}
```
