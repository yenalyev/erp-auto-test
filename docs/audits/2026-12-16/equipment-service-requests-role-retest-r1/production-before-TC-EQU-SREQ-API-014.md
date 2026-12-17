# TCM evidence

```json
{
  "id": 2926,
  "testId": "TC-EQU-SREQ-API-014",
  "title": "Позначка іншої служби закриває запит як відхилений",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#otherServiceClaimRejectsPendingRequestWithoutServiceReason",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Після Моє від B запит A має REJECTED без причини від служби; stale accept A відхиляється, позначка B зберігається, сусідні запит і майно незмінні.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-014"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:25:33",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1268,
  "acId": "AC-14",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Локація надіслала запит A, збережено snapshot. B позначає одиницю як Моє. За чинним описом запит A закривається як Відхилено без причини від A. Replay рішення A не переписує B. Сусідній NEW та майно незмінні. Код develop має окремий SUPERSEDED — очікування не змінюється під нього.",
      "expectedText": "Після Моє від B запит A має REJECTED без причини від служби; stale accept A відхиляється, позначка B зберігається, сусідні запит і майно незмінні."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:24:34.493746",
  "updatedAt": "2026-12-16T13:27:46.931154"
}
```
