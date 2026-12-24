# CPMA-6637 TCM evidence

```json
{
  "id": 3036,
  "testId": "TC-EQU-SCAT-API-006",
  "title": "Керівник служби Б читає категорії А, але не змінює їх",
  "description": "Погодження користувача 18.12.2026: читання чужого довідника керівником служби або іншої локації через API з 200 не є багом. Попередні FAIL належать старому очікуванню 403/404 і не є актуальними дефектами. Історія збережена. Код: src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#foreignServiceHeadCanReadButCannotMutateCategory",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; штатний Керівник локації лише на власній фізичній локації або службі B, без grant на A та без ручних permission keys. ADMIN готує власні динамічні дані.",
  "testData": null,
  "expectedResult": "GET чужого довідника повертає 200 та точні категорії A; категорії й обладнання незмінні. Чужі create/rename/delete/assign та підміна ID відхиляються 403/404.",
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
      "actionText": "Прочитати категорії A від керівника іншої локації/служби й порівняти точний readback.",
      "expectedText": "200 та категорії A; це погоджена поведінка."
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити незмінність A; для API-006 спробувати чужі create/rename/delete/assign та підміну ID.",
      "expectedText": "GET чужого довідника повертає 200 та точні категорії A; категорії й обладнання незмінні. Чужі create/rename/delete/assign та підміна ID відхиляються 403/404."
    }
  ],
  "createdAt": "2026-12-17T14:49:59.643326",
  "updatedAt": "2026-12-18T09:19:43.218228"
}
```
