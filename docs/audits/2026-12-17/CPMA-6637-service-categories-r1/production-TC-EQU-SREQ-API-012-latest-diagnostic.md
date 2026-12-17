# CPMA-6637 TCM evidence

```json
{
  "case": {
    "id": 2924,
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
    "executionStatusAt": "2026-12-17T16:59:57",
    "executionStatusComment": null,
    "acceptanceCriterionId": 1264,
    "acId": "AC-10",
    "featureDbId": 230,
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
    "createdAt": "2026-12-16T13:24:33.930612",
    "updatedAt": "2026-12-17T15:08:04.16206"
  },
  "history": {
    "testId": "TC-EQU-SREQ-API-012",
    "currentExecutionStatus": "PASS",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 751,
        "runName": "AUTO CPMA-6637 cpma-6637-supplement-r1-regression",
        "itemId": 22645,
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "executedAt": "2026-12-17T16:59:57"
      },
      {
        "runId": 682,
        "runName": "AUTO Service dashboard after full standard compilation",
        "itemId": 22304,
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "executedAt": "2026-12-16T15:41:08"
      },
      {
        "runId": 678,
        "runName": "AUTO Equipment service requests / r5",
        "itemId": 22290,
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "executedAt": "2026-12-16T15:25:11"
      },
      {
        "runId": 676,
        "runName": "AUTO Equipment service requests / r3",
        "itemId": 22286,
        "status": "FAIL",
        "actualResult": "Помилка тесту: query search у assets підтримує інвентарний/серійний номер; прибрано зайвий пошук за назвою в сценарії location filter. Повтор — r5.\n\r\nExpecting actual:\r\n  []\r\nto contain exactly (and in same order):\r\n  [3924L]\r\nbut could not find the following elements:\r\n  [3924L]\r\n",
        "comment": null,
        "executedAt": "2026-12-16T15:20:17"
      }
    ],
    "manualResults": []
  }
}
```
