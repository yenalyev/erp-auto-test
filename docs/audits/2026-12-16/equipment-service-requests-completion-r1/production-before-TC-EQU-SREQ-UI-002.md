# TCM evidence

```json
{
  "id": 2910,
  "testId": "TC-EQU-SREQ-UI-002",
  "title": "UI виключає непридатне майно та зберігає інші зміни",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#eligibilityAndNoChangePreserveExistingRequests",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "У запит входить лише free; marked/pending виключені з підписами. При всіх непридатних служба disabled з поясненням; provider зберігається без нових запитів.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-002"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:12:45",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1256,
  "acId": "AC-02",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Змішаний UI вибір: free + already marked + active request. Preview виключає зайві; після відправлення новий запит лише на free. Усі неeligible: служба disabled. Default Не змінювати зберігає provider без створення запитів.",
      "expectedText": "У запит входить лише free; marked/pending виключені з підписами. При всіх непридатних служба disabled з поясненням; provider зберігається без нових запитів."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:06:38.516386",
  "updatedAt": "2026-12-16T13:27:42.435866"
}
```
