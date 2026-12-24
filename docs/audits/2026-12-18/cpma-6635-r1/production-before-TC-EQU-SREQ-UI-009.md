# CPMA-6635 evidence

```json
{
  "id": 2935,
  "testId": "TC-EQU-SREQ-UI-009",
  "title": "Масові Не моє, повернення та Моє ізольовані між службами",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkHideRestoreClaimPreservesUnselectedItemsAndOtherService\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkHideRestoreClaimPreservesUnselectedItemsAndOtherService. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Дві вибрані одиниці приховані лише A, counter+2, приховані рядки напівпрозорі; bulk restore відновлює; bulk claim позначає лише вибрані, B та невибраний контроль ізольовані.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-009"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:59:31",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1263,
  "acId": "AC-09",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "UI масові Не моє→повернути→Моє на target/control. Збільшення особистого лічильника на 2, напівпрозорість прихованих рядків, незмінність B і невибраного контролю. Вибір через checkbox; реальні POST без підміни, GET точних ID та бізнес-полів.",
      "expectedText": "Дві вибрані одиниці приховані лише A, counter+2, приховані рядки напівпрозорі; bulk restore відновлює; bulk claim позначає лише вибрані, B та невибраний контроль ізольовані."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:50:09.580698",
  "updatedAt": "2026-12-18T09:11:23.214901"
}
```
