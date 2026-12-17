# TCM evidence

```json
{
  "id": 2902,
  "testId": "TC-EQU-SREQ-API-002",
  "title": "Надсилання запиту всім службам без вибору конкретної",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#unknownServiceBroadcastsToAllServices",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Без конкретної служби запит успішно адресується всім службам; обидві fixture-служби бачать його; позначка майна ще відсутня.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SREQ-API-002"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:11:39",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1258,
  "acId": "AC-04",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Той самий клієнтський POST з serviceId=null для Не знаю яка служба. Очікується успіх і видимість запиту в обох власних служб. Код develop вимагає serviceId; null перевіряє відсутній варіант, не вигаданий endpoint.",
      "expectedText": "Без конкретної служби запит успішно адресується всім службам; обидві fixture-служби бачать його; позначка майна ще відсутня."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:06:35.87096",
  "updatedAt": "2026-12-16T13:27:42.092207"
}
```
