# CPMA-6637 TCM evidence

```json
{
  "case": {
    "id": 2914,
    "testId": "TC-EQU-SREQ-API-011",
    "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
    "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "FUNCTIONAL",
    "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
    "testData": null,
    "expectedResult": "B без manage не знімає A. A з належними правами на фізичну локацію успішно знімає власну позначку; одиниця вільна для A/B, інші бізнес-поля й контроль незмінні. Це сценарій ролей, не повна перевірка заборони делегованому адміністратору B.",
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
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-17T17:00:22",
    "executionStatusComment": null,
    "acceptanceCriterionId": 1264,
    "acId": "AC-10",
    "featureDbId": 230,
    "featureId": "REQ-EQU-SREQ",
    "featureTitle": "Запит до служби на закріплення майна",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Позначити одиницю A на фізичній target. B має decide B і update/read на target, але effective equipment.service.manage=false: multipart edit serviceId=null відхилено, GET незмінний. A має decide A та update/read/service.manage на target, effective права підтверджені API: той самий multipart edit успішний. GET лише service=null, фізичні поля й контроль незмінні, free A/B містять одиницю. Старий 400 A без manage — помилка передумови. Не перевіряє B з делегованим адміністративним manage.",
        "expectedText": "B без manage не знімає A. A з належними правами на фізичну локацію успішно знімає власну позначку; одиниця вільна для A/B, інші бізнес-поля й контроль незмінні. Це сценарій ролей, не повна перевірка заборони делегованому адміністратору B."
      },
      {
        "stepOrder": 2,
        "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
        "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
      }
    ],
    "createdAt": "2026-12-16T13:12:33.772915",
    "updatedAt": "2026-12-17T15:08:04.101965"
  },
  "history": {
    "testId": "TC-EQU-SREQ-API-011",
    "currentExecutionStatus": "PASS",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 751,
        "runName": "AUTO CPMA-6637 cpma-6637-supplement-r1-regression",
        "itemId": 22644,
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "executedAt": "2026-12-17T17:00:22"
      },
      {
        "runId": 691,
        "runName": "AUTO Equipment service requests / role-r1",
        "itemId": 22336,
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "executedAt": "2026-12-16T16:41:44"
      },
      {
        "runId": 675,
        "runName": "AUTO Equipment service requests / r2",
        "itemId": 22281,
        "status": "FAIL",
        "actualResult": "Історична ПОМИЛКА ПЕРЕДУМОВИ ТЕСТУ: A не мала equipment.service.manage на фізичній локації. Цей 400 не доводить продуктовий дефект. Виправлений окремий ретест: equipment-service-requests-dev-20261216-role-r1.\n\nПервісна фактична помилка:\n[{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Недостатньо прав для зміни служби майна\"]}]}] \r\nexpected: 200\r\n but was: 400",
        "comment": null,
        "executedAt": "2026-12-16T15:16:33"
      }
    ],
    "manualResults": []
  }
}
```
