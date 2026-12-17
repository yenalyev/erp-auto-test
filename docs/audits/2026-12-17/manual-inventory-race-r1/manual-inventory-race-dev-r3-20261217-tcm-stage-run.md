# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 385,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 385,
    "name": "AUTO Особисте при отриманні — manual-inventory-race-dev-r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 67,
    "testPlanName": "AUTO TP REQ-EQU-PERSONAL",
    "startedAt": "2026-12-17T10:46:34.345136",
    "completedAt": "2026-12-17T10:46:34.409722",
    "createdAt": "2026-12-17T10:46:34.345555",
    "items": [
      {
        "id": 18448,
        "testId": "TC-EQU-PERSONAL-API-005",
        "title": "Відхилений конкурентний запит відкочується повністю",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-PERSONAL-API-005",
        "executedAt": "2026-12-17T12:45:15"
      }
    ]
  },
  "cases": [
    {
      "id": 1900,
      "testId": "TC-EQU-PERSONAL-API-005",
      "title": "Відхилений конкурентний запит відкочується повністю",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#rejectedConcurrentReceiptRollsBackAllPositions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "201 + 400/409 з поясненням; рівно одне отримання і дві його одиниці, жодної позиції чи моделі від відхиленого запиту. Точні inventory/serial/name/description, контроль і сусідні залишки незмінні.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:45:15",
      "executionStatusComment": null,
      "acceptanceCriterionId": 824,
      "acId": "AC-06",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два користувачі й barrier: у кожному multipart спочатку незалежна вільна позиція, потім позиція зі спільним ручним номером. Повторний GET реєстру майна, отримань, моделей та залишків.",
          "expectedText": "201 + 400/409 з поясненням; рівно одне отримання і дві його одиниці, жодної позиції чи моделі від відхиленого запиту. Точні inventory/serial/name/description, контроль і сусідні залишки незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:26:31.152052",
      "updatedAt": "2026-12-17T10:46:34.41478"
    }
  ],
  "readbackVerified": true
}
```
