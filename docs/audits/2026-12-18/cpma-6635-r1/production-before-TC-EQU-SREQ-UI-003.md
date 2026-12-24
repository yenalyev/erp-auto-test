# CPMA-6635 evidence

```json
{
  "id": 2911,
  "testId": "TC-EQU-SREQ-UI-003",
  "title": "UI пошуку, «Не моє», повернення й «Моє»",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeEquipmentHideRestoreAndClaimThroughUi\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeEquipmentHideRestoreAndClaimThroughUi. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Реальні UI дії приховують, відновлюють і позначають одиницю A; B до позначки бачить її вільною. GET підтверджує незмінність бізнес-полів і контролю.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-003"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T12:05:13",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1262,
  "acId": "AC-08",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Служба A: UI пошук→Не моє→приховані→Повернути в список→Моє+підтвердження. GET підтверджує особисту ізоляцію A/B і незмінність локації/відповідального/стану/контролю. API лише arrange та readback.",
      "expectedText": "Реальні UI дії приховують, відновлюють і позначають одиницю A; B до позначки бачить її вільною. GET підтверджує незмінність бізнес-полів і контролю."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:06:39.028937",
  "updatedAt": "2026-12-18T09:07:08.278991"
}
```
