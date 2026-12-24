# CPMA-6635 evidence

```json
{
  "id": 2916,
  "testId": "TC-EQU-SREQ-UI-005",
  "title": "Скасований запит показує Скасовано без доступних рішень",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#cancelledRequestShowsCancelledStatusAndNoDecisions\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#cancelledRequestShowsCancelledStatusAndNoDecisions. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Скасовано/CANCELLED і недоступні рішення достатні; окреме пояснення не обов’язкове. Фізичні поля, майно й контроль незмінні; навігація не змінює скасований запит.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-005"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T10:39:31",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1259,
  "acId": "AC-05",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Уточнення користувача 17.12.2026: реальні badge cancel і confirmation. GET CANCELLED, canDecide=false/canCancel=false, майно без служби. У просторі служби відкрити той самий request: статус Скасовано видимий, Прийняти/Відхилити приховані або disabled. Пояснювальний текст не перевіряється. Screenshot, повторні GET request/equipment та контроль незмінні.",
      "expectedText": "Скасовано/CANCELLED і недоступні рішення достатні; окреме пояснення не обов’язкове. Фізичні поля, майно й контроль незмінні; навігація не змінює скасований запит."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:12:35.357369",
  "updatedAt": "2026-12-18T09:08:33.373049"
}
```
