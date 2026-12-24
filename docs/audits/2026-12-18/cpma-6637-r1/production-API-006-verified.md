# CPMA-6637 TCM evidence

```json
{
  "id": 3036,
  "testId": "TC-EQU-SCAT-API-006",
  "title": "Керівник служби Б читає категорії А, але не змінює їх",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#foreignServiceHeadCanReadButCannotMutateCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий. Останнє явне рішення користувача 18.12.2026: GET чужого довідника керівником локації або служби з 200 не є багом. Очікування читання змінено за погодженим контрактом; історичні FAIL з очікуванням 403/404 не є актуальними дефектами. Заборона чужих мутацій збережена.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на службі B без прав на службу A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
  "testData": null,
  "expectedResult": "Читання довідника A повертає 200 та точні категорії A; дані не змінюються. Створення/перейменування/видалення/призначення чужих категорій та підміна ID відхиляються 403/404; категорії й обладнання незмінні.",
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
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-18T11:16:20",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1340,
  "acId": "AC-13",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати foreignServiceHeadCanReadButCannotMutateCategory",
      "expectedText": "Керівник служби Б читає категорії А, але не змінює їх"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:49:59.643326",
  "updatedAt": "2026-12-18T09:19:47.350262"
}
```
