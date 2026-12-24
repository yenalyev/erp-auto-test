# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "cases": [
    {
      "id": 1983,
      "testId": "TC-EQU-SCAT-UI-010",
      "title": "Керівник служби: лічильник конкретної категорії відкриває точний список віддаленого майна",
      "description": "ADMIN створює динамічні A/B/L1/L2, категорії C/D; C містить дві позначені A remote на різних L1/L2. Контроль: D, без категорії A, B, без служби. Stock A=[]. Керівник служби — штатна Керівник локації лише на A, без ручних grants; effective read/update A=true, update L1/L2=false. UI Категорії майна → лічильник 2 у C → реальний click. Метод ServiceCategoryUiTest#countLinkOpensServiceAssetsFilteredByCategory. Докази: docs/audits/2026-12-18/service-head-named-category-count-r1/.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; штатний керівник служби A; лише позначене віддалене майно; динамічні локації й cleanup з GET.",
      "testData": null,
      "expectedResult": "Відкривається Майно служби з serviceCategory=C. Рівно дві remote C, кількість узгоджена з довідником; D/uncategorized/B/free виключені. GET всіх одиниць до/після незмінний. Це окремо від переходу Не вказано (UI-016).",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-010"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T15:29:33",
      "executionStatusComment": null,
      "acceptanceCriterionId": 873,
      "acId": "AC-11",
      "featureDbId": 169,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN створює динамічні A/B/L1/L2, категорії C/D; C містить дві позначені A remote на різних L1/L2. Контроль: D, без категорії A, B, без служби. Stock A=[]. Керівник служби — штатна Керівник локації лише на A, без ручних grants; effective read/update A=true, update L1/L2=false. UI Категорії майна → лічильник 2 у C → реальний click.",
          "expectedText": "Відкривається Майно служби з serviceCategory=C. Рівно дві remote C, кількість узгоджена з довідником; D/uncategorized/B/free виключені. GET всіх одиниць до/після незмінний. Це окремо від переходу Не вказано (UI-016)."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup власних артефактів; повторні GET видалення/архівації.",
          "expectedText": "Cleanup PASS, сторонні дані незмінні."
        }
      ],
      "createdAt": "2026-12-17T14:51:00.20577",
      "updatedAt": "2026-12-18T13:31:04.129834"
    }
  ],
  "readbackVerified": true
}
```
