# TCM evidence

```json
{
  "id": 1849,
  "testId": "TC-EQU-SREQ-UI-004",
  "title": "UI попереджає про відмову й категорію без блокування",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#previousRejectionAndCategoryWarningsDoNotBlockResend",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Показано попередження попередньої відмови та категорії поза профілем; Save enabled; повторне надсилання створює новий NEW.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-004"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:19:19",
  "executionStatusComment": null,
  "acceptanceCriterionId": 792,
  "acId": "AC-03",
  "featureDbId": 160,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Служба раніше відхилила власну одиницю. UI повторний вибір має показати попередження відмови та категорії не з профілю нової служби, без блокування. Реальне надсилання й GET нового запиту. Категорія fixture не належить жодному профілю новоствореної служби.",
      "expectedText": "Показано попередження попередньої відмови та категорії поза профілем; Save enabled; повторне надсилання створює новий NEW."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:14:54.272809",
  "updatedAt": "2026-12-16T13:31:32.635304"
}
```
