# TCM evidence

```json
{
  "id": 2927,
  "testId": "TC-EQU-SREQ-UI-007",
  "title": "Позначене майно зберігає напис статусу «На локації»",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#markedEquipmentKeepsOnLocationStatusLabel",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Після прийняття запиту рядок майна показує службу A і статус «На локації»; локація, відповідальний, стан і статус API незмінні.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-007"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:31:29",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1264,
  "acId": "AC-10",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Позначена одиниця лишається на власній локації. UI колонка Статус повинна показувати На локації, а Служба — A. Arrange request/accept через API; реальні навігація й пошук у таблиці. GET: локація, відповідальний, стан і статус не змінені. Чинне очікування точного напису з початкового опису користувач не скасовував.",
      "expectedText": "Після прийняття запиту рядок майна показує службу A і статус «На локації»; локація, відповідальний, стан і статус API незмінні."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:33:03.147724",
  "updatedAt": "2026-12-16T13:33:06.495456"
}
```
