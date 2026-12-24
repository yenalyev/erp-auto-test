# CPMA-6635 evidence

```json
{
  "id": 2914,
  "testId": "TC-EQU-SREQ-API-011",
  "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
  "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
  "executionStatusAt": "2026-12-18T11:08:22",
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
  "updatedAt": "2026-12-18T09:11:43.366404"
}
```
