# TCM evidence

```json
{
  "id": 2916,
  "testId": "TC-EQU-SREQ-UI-005",
  "title": "UI скасованого запиту пояснює причину й дозволяє лише читання",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#cancelledRequestIsReadOnlyWithExplanation",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "UI скасовує NEW; GET=CANCELLED і майно без служби. Картка служби без кнопок рішень і містить «Локація скасувала цей запит.».",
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
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T15:26:01",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1259,
  "acId": "AC-05",
  "featureDbId": 230,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Локація скасовує Новий через badge і confirmation; GET CANCELLED, майно без служби. Служба відкриває той самий request: readonly без рішень із точним текстом про скасування. API використано лише для arrange і readback.",
      "expectedText": "UI скасовує NEW; GET=CANCELLED і майно без служби. Картка служби без кнопок рішень і містить «Локація скасувала цей запит.»."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:12:35.357369",
  "updatedAt": "2026-12-16T13:27:46.982028"
}
```
