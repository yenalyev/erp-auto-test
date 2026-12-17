# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "cases": [
    {
      "id": 1895,
      "testId": "TC-EQU-SREQ-UI-016",
      "title": "UI-призначення категорії служби віддаленому майну без прав редагування фізичної локації",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Remote доступне для UI-категоризації службою A без права редагувати фізичну локацію; після UI save serviceCategory дорівнює категорії A, service=A, усі фізичні й загальні поля незмінні; own/control та B незмінні. Відсутній UI-шлях є FAIL із доказами, не підмінюється API-обходом.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-016"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:16:21",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN створює власні A/B/target/control, marked remote на target, marked own на A та untouched control. Scoped A має read/update на A, read на target, явно не update на target/control. Через UI створити категорію служби, перевірити remote/own у Майно служби, відкрити деталі remote. У довіднику категорій натиснути реальне посилання на 2 одиниці без категорії; обрати remote, Редагувати вибране, категорія служби, Зберегти. Жодного API assign. Повторні GET категорії/майна й control, screenshots, cleanup.",
          "expectedText": "Remote доступне для UI-категоризації службою A без права редагувати фізичну локацію; після UI save serviceCategory дорівнює категорії A, service=A, усі фізичні й загальні поля незмінні; own/control та B незмінні. Відсутній UI-шлях є FAIL із доказами, не підмінюється API-обходом."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:14:47.875816",
      "updatedAt": "2026-12-17T10:17:18.489636"
    }
  ],
  "readbackVerified": true
}
```
