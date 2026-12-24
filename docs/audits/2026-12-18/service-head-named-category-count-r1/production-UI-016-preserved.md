# Verification evidence

```json
{
  "blocker": {
    "id": 2961,
    "testId": "TC-EQU-SREQ-UI-016",
    "title": "Керівник служби: перехід з лічильника Не вказано до віддаленого майна",
    "description": "ERP dev. ADMIN створює A/B/L1/L2, дві позначені A віддалені одиниці без категорії та контроль B/unmarked; stock A=[]. Керівник служби A: штатна роль «Керівник локації» scoped лише на A, рівно один role grant, без ручних permission keys; effective equipment.read/update A=true та equipment.update L1/L2=false. У просторі A через UI створити категорію, перевірити обидві remote в Майні служби, повернутись до Категорій майна та натиснути Не вказано: 2 одиниці. Код: EquipmentServiceRequestUiTest#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate. Докази: docs/audits/2026-12-18/service-head-category-routes-r1/.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "UI",
    "preconditions": "Керівник служби A: штатна роль «Керівник локації» scoped лише на A, рівно один role grant, без ручних permission keys; effective equipment.read/update A=true та equipment.update L1/L2=false. Лише позначене віддалене майно; stock A порожній; динамічні локації.",
    "testData": null,
    "expectedResult": "Перехід відкриває список обох позначених A віддалених одиниць без категорії; кількість відповідає лічильнику. B/unmarked виключені, дані незмінні. Пряме призначення через Майно служби перевіряє UI-017; його PASS не закриває дефект цього переходу.",
    "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-remote-category",
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [],
    "uiAutomationIds": [
      "TC-EQU-SREQ-UI-016"
    ],
    "parameterized": false,
    "executionStatus": "FAIL",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-18T15:00:14",
    "executionStatusComment": null,
    "acceptanceCriterionId": 1264,
    "acId": "AC-10",
    "featureDbId": 230,
    "featureId": "REQ-EQU-SREQ",
    "featureTitle": "Запит до служби на закріплення майна",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "ERP dev. ADMIN створює A/B/L1/L2, дві позначені A віддалені одиниці без категорії та контроль B/unmarked; stock A=[]. Керівник служби A: штатна роль «Керівник локації» scoped лише на A, рівно один role grant, без ручних permission keys; effective equipment.read/update A=true та equipment.update L1/L2=false. У просторі A через UI створити категорію, перевірити обидві remote в Майні служби, повернутись до Категорій майна та натиснути Не вказано: 2 одиниці.",
        "expectedText": "Перехід відкриває список обох позначених A віддалених одиниць без категорії; кількість відповідає лічильнику. B/unmarked виключені, дані незмінні. Пряме призначення через Майно служби перевіряє UI-017; його PASS не закриває дефект цього переходу."
      },
      {
        "stepOrder": 2,
        "actionText": "Fixture cleanup та повторний GET архівації/видалення власних даних.",
        "expectedText": "Cleanup PASS; сторонні дані незмінні."
      }
    ],
    "createdAt": "2026-12-17T10:13:34.575282",
    "updatedAt": "2026-12-18T13:06:54.863984"
  },
  "unchanged": true
}
```
