# Dashboard TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 354,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 354,
    "name": "AUTO Service dashboard after full standard compilation",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T13:43:43.701633",
    "completedAt": "2026-12-16T13:43:43.739839",
    "createdAt": "2026-12-16T13:43:43.701931",
    "items": [
      {
        "id": 18317,
        "testId": "TC-EQU-SREQ-API-012",
        "title": "Позначене майно входить у лічильники й фільтри служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-012",
        "executedAt": "2026-12-16T15:41:08"
      }
    ]
  },
  "cases": [
    {
      "id": 1858,
      "testId": "TC-EQU-SREQ-API-012",
      "title": "Позначене майно входить у лічильники й фільтри служби",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Дві позначені одиниці на різних локаціях дають total.assets=2, по 1 у кожній локації та точні ID у storage filter. B має 0; непозначений контроль незмінний.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-012"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:41:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Позначити майно двох власних локацій службою A. GET service dashboard overview: total=2, кожна локація count=1; assets і storage filter повертають тільки відповідні ID. Служба B має 0; непозначений контроль незмінний. Перевіряє включення позначеного майна в counters/де майно/фільтри; власне майно на службі окремо не створюється.",
          "expectedText": "Дві позначені одиниці на різних локаціях дають total.assets=2, по 1 у кожній локації та точні ID у storage filter. B має 0; непозначений контроль незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:26:33.059193",
      "updatedAt": "2026-12-16T13:43:43.743462"
    }
  ],
  "readbackVerified": true,
  "caseBefore": {
    "id": 1858,
    "testId": "TC-EQU-SREQ-API-012",
    "title": "Позначене майно входить у лічильники й фільтри служби",
    "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#markedEquipmentCountsInServiceDashboardAndLocationFilters",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "FUNCTIONAL",
    "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
    "testData": null,
    "expectedResult": "Дві позначені одиниці на різних локаціях дають total.assets=2, по 1 у кожній локації та точні ID у storage filter. B має 0; непозначений контроль незмінний.",
    "tags": "equipment,service-request,automated",
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [
      "TC-EQU-SREQ-API-012"
    ],
    "uiAutomationIds": [],
    "parameterized": false,
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-16T15:25:11",
    "executionStatusComment": null,
    "acceptanceCriterionId": 799,
    "acId": "AC-10",
    "featureDbId": 160,
    "featureId": "REQ-EQU-SREQ",
    "featureTitle": "Запит до служби на закріплення майна",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Позначити майно двох власних локацій службою A. GET service dashboard overview: total=2, кожна локація count=1; assets і storage filter повертають тільки відповідні ID. Служба B має 0; непозначений контроль незмінний. Перевіряє включення позначеного майна в counters/де майно/фільтри; власне майно на службі окремо не створюється.",
        "expectedText": "Дві позначені одиниці на різних локаціях дають total.assets=2, по 1 у кожній локації та точні ID у storage filter. B має 0; непозначений контроль незмінний."
      },
      {
        "stepOrder": 2,
        "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
        "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
      }
    ],
    "createdAt": "2026-12-16T13:26:33.059193",
    "updatedAt": "2026-12-16T13:32:16.88745"
  }
}
```
