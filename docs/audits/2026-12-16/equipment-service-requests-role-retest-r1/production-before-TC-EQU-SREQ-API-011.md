# TCM evidence

```json
{
  "id": 2914,
  "testId": "TC-EQU-SREQ-API-011",
  "title": "Позначку знімає лише служба, яка її поставила",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "B не знімає позначку A; A успішно знімає власну позначку. Бізнес-поля одиниці й контроль незмінні, майно знову вільне.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-011"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:16:33",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1264,
  "acId": "AC-10",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Прямий реальний multipart edit зі збереженого snapshot, serviceId=null. Служба B не може зняти позначку A; сама A може. Обом акторам надано однакове equipment.update на створеній локації; відрізняється лише право роботи служби A/B. Повторний GET усіх бізнес-полів і контролю.",
      "expectedText": "B не знімає позначку A; A успішно знімає власну позначку. Бізнес-поля одиниці й контроль незмінні, майно знову вільне."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:12:33.772915",
  "updatedAt": "2026-12-16T13:27:44.048808"
}
```
