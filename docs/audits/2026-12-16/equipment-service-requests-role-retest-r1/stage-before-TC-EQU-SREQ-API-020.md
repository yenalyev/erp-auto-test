# TCM evidence

```json
{
  "id": 1866,
  "testId": "TC-EQU-SREQ-API-020",
  "title": "Адміністратор і відповідна служба списують дозволене майно",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "ADMIN списує free, A з правом equipment.update на A списує позначене A майно. GET=RETIRED, контроль незмінний; перед cleanup власні одиниці відновлені ADMIN.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-020"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:54:27",
  "executionStatusComment": null,
  "acceptanceCriterionId": 800,
  "acId": "AC-11",
  "featureDbId": 160,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Позитив ADMIN списує вільне майно, а користувач служби A з equipment.update на A — позначене A майно на target. Реальний PUT RETIRED/comment; GET і незмінність контролю. Перед cleanup ADMIN відновлює тільки власні одиниці. Відмова відповідній службі дає FAIL.",
      "expectedText": "ADMIN списує free, A з правом equipment.update на A списує позначене A майно. GET=RETIRED, контроль незмінний; перед cleanup власні одиниці відновлені ADMIN."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:51:12.875342",
  "updatedAt": "2026-12-16T14:19:07.014011"
}
```
