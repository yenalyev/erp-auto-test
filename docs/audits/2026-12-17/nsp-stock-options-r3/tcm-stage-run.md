# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 373,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 373,
    "name": "AUTO NSP edit stock contract r3 — locator fix; TC-NSP-STOCK-UI-005 retest",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 70,
    "testPlanName": "AUTO TP REQ-NSP-STOCK-OPTIONS",
    "startedAt": "2026-12-17T09:21:39.047762",
    "completedAt": "2026-12-17T09:21:39.083637",
    "createdAt": "2026-12-17T09:21:39.047894",
    "items": [
      {
        "id": 18394,
        "testId": "TC-NSP-STOCK-UI-005",
        "title": "Редагування: додавання лише з додатного залишку поточної локації",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-005",
        "executedAt": "2026-12-17T11:18:56"
      }
    ]
  },
  "cases": [
    {
      "id": 1889,
      "testId": "TC-NSP-STOCK-UI-005",
      "title": "Редагування: додавання лише з додатного залишку поточної локації",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage\nSuite: non-series-stock-options; regression.\nСтворити виріб із двома ресурсами, один повністю витрачений. Третій ресурс має 0.5. Редагування → Додати: перевірити точний список і пошук, вибрати третій ресурс із витратою 0.25; зберегти й повторити GET.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Редагування: витрати 3+0.125 або 3+0.25. UI-005: третій ресурс 0.5, додається 0.25. Cleanup: видалення власного виробу, відновлення власного zero до 0, видалення складських рядків; архівація ресурсів/локацій із GET active=false.",
      "expectedResult": "Для додавання лише два ресурси з поточними додатними залишками 0.125 і 0.5. Раніше витрачений до 0 ресурс, чужої локації й лише каталогу відсутні. Збережено всі три рядки; списано лише нові 0.25, інші запаси незмінні.",
      "tags": "non-series-production,stock-options,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-NSP-STOCK-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T11:18:56",
      "executionStatusComment": null,
      "acceptanceCriterionId": 818,
      "acId": "AC-05",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити виріб із двома ресурсами, один повністю витрачений. Третій ресурс має 0.5. Редагування → Додати: перевірити точний список і пошук, вибрати третій ресурс із витратою 0.25; зберегти й повторити GET.",
          "expectedText": "Для додавання лише два ресурси з поточними додатними залишками 0.125 і 0.5. Раніше витрачений до 0 ресурс, чужої локації й лише каталогу відсутні. Збережено всі три рядки; списано лише нові 0.25, інші запаси незмінні."
        }
      ],
      "createdAt": "2026-12-17T09:14:01.710389",
      "updatedAt": "2026-12-17T09:21:39.087308"
    }
  ],
  "readbackVerified": true
}
```
