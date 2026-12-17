# TCM evidence

```json
{
  "id": 2940,
  "testId": "TC-EQU-SREQ-UI-014",
  "title": "Дзвіночок забезпечує перехід, прочитання й неактуальність у колеги",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#realBellNavigationAndColleagueInvalidationRequireActualDeliveries",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Реальні new-request доставлені A2; Перейти відкриває свій request і позначає прочитаним. Після рішення A1 інший запит стає неактуальним у A2. Без реальної доставки залежні перевірки заблоковані й тест FAIL.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-014"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T16:01:29",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1266,
  "acId": "AC-12",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Реальні сповіщення колеги A2 у дзвіночку: new-request має вести до своєї картки й прибиратись після переходу. Друге new-request після рішення A1 повинно стати неактуальним у A2. Жодних mock/ін'єкцій сповіщень; якщо new-request не доставлено, рішення все одно зберігаються, а залежні переходи позначаються недосяжними у доказі й тест FAIL.",
      "expectedText": "Реальні new-request доставлені A2; Перейти відкриває свій request і позначає прочитаним. Після рішення A1 інший запит стає неактуальним у A2. Без реальної доставки залежні перевірки заблоковані й тест FAIL."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:50:10.918857",
  "updatedAt": "2026-12-16T14:19:17.378421"
}
```
