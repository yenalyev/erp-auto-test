# TCM evidence

```json
{
  "id": 2917,
  "testId": "TC-EQU-SREQ-UI-006",
  "title": "UI вимагає причину відхилення й показує її локації",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectionRequiresReasonAndLocationShowsIt",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Порожня причина вимикає збереження й показує «Вкажіть причину відхилення». Введена причина зберігається; GET=REJECTED, особисте Не моє та точна причина у таблиці локації.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-006"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:19:43",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1260,
  "acId": "AC-06",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "UI незалежного рішення однієї одиниці: Відхилити→порожня причина disabled та помилка→заповнити→зберегти; повторний GET REJECTED/reason/особистий Не моє, UI таблиця локації містить причину. Спільне збереження рішень не вимагається згідно з уточненням користувача.",
      "expectedText": "Порожня причина вимикає збереження й показує «Вкажіть причину відхилення». Введена причина зберігається; GET=REJECTED, особисте Не моє та точна причина у таблиці локації."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:12:35.656242",
  "updatedAt": "2026-12-16T13:27:44.277638"
}
```
