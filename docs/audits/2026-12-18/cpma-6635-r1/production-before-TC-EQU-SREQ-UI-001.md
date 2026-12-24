# CPMA-6635 evidence

```json
{
  "id": 2909,
  "testId": "TC-EQU-SREQ-UI-001",
  "title": "UI масового вибору створює незалежні запити без переходу",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkEditCreatesIndependentRequestsWithoutNavigation\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkEditCreatesIndependentRequestsWithoutNavigation. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Реальне UI надсилання 3 одиниць створює 3 незалежні NEW із коментарем і власним badge; URL не змінюється; бізнес-поля й контроль незмінні.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-001"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:23:29",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1255,
  "acId": "AC-01",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Оновлена користувачем вимога: реальні UI вибір 3 одиниць→Редагувати вибране→служба+коментар→Зберегти без переходу. Очікуються 3 незалежні запити, кожна одиниця має власний badge з номером та службою. GET усіх request, незмінність бізнес-полів і контролю.",
      "expectedText": "Реальне UI надсилання 3 одиниць створює 3 незалежні NEW із коментарем і власним badge; URL не змінюється; бізнес-поля й контроль незмінні."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:06:38.008247",
  "updatedAt": "2026-12-18T09:05:43.035382"
}
```
