# TCM evidence

```json
{
  "id": 2929,
  "testId": "TC-EQU-SREQ-API-016",
  "title": "Рішення прийняття й відмови сповіщають керівника локації",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#acceptAndRejectNotifyLocationAndPreserveSiblingRequests",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Після кожного рішення creator має відповідне сповіщення з номером запиту; ініціатор A та B не отримують. ACCEPTED/REJECTED/reason збережені; сусідній NEW і майно незмінні.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-016"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:53:48",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1266,
  "acId": "AC-12",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "A окремо приймає один запит і відхиляє інший з причиною; третій NEW незмінний. Події рішення повинні надійти creator локації, не ініціатору A та не B. Кожне вікно destructive pulls зберігається, відсутність new-request не блокує рішення. GET позначки/reason/контролю.",
      "expectedText": "Після кожного рішення creator має відповідне сповіщення з номером запиту; ініціатор A та B не отримують. ACCEPTED/REJECTED/reason збережені; сусідній NEW і майно незмінні."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:50:07.922277",
  "updatedAt": "2026-12-16T14:19:16.826775"
}
```
