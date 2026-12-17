# TCM evidence

```json
{
  "id": 2939,
  "testId": "TC-EQU-SREQ-UI-013",
  "title": "Нові запити є в лічильнику та Потребує уваги",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#dashboardNewRequestCounterNavigationAndAttentionCards",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Лічильник=2, кнопка Запити відкриває обидва; dashboard має картку нового запиту з Розглянути, яка відкриває його картку.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-013"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:59:59",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1266,
  "acId": "AC-12",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Dashboard служби: два NEW мають лічильник Запити=2, навігація відкриває обидва. Потребує уваги має картку нового запиту та Розглянути; реальні кліки й API snapshot. За відсутньої картки зберігається FAIL, навігація кнопкою все одно перевірена.",
      "expectedText": "Лічильник=2, кнопка Запити відкриває обидва; dashboard має картку нового запиту з Розглянути, яка відкриває його картку."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:50:10.657703",
  "updatedAt": "2026-12-16T14:19:17.324546"
}
```
