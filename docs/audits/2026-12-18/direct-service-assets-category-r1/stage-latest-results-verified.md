# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "cases": [
    {
      "id": 2055,
      "testId": "TC-EQU-SREQ-UI-017",
      "title": "Керівник служби: категорія віддаленого майна безпосередньо через Майно служби",
      "description": "ADMIN створює динамічні A/B/L1/L2; дві позначені A віддалені одиниці, контроль B/unmarked; stock A=[]. Керівник служби через UI створює категорію у довіднику, напряму відкриває Майно служби, обирає remote → меню картки → Редагувати → Категорія служби → обирає категорію A → Зберегти. Повторний GET і відкриття форми; без переходу з Не вказано та без API assign. Бізнес-роль: керівник служби A. Технічне представлення — штатна роль «Керівник локації» з областю лише служба A, без ручних permission grants. Перевірити effective equipment.read/update на A та відсутність equipment.update на фізичних L1/L2. Попередні scoped permission actors не є доказом перевірки цієї штатної ролі. Код: EquipmentServiceRequestUiTest#serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; Бізнес-роль: керівник служби A. Технічне представлення — штатна роль «Керівник локації» з областю лише служба A, без ручних permission grants. Перевірити effective equipment.read/update на A та відсутність equipment.update на фізичних L1/L2. Попередні scoped permission actors не є доказом перевірки цієї штатної ролі.",
      "testData": null,
      "expectedResult": "Категорія збережена; повторний GET/reopen підтверджують її. Інші поля remote, друга remote, майно B та без служби незмінні. Якщо потрібна UI-дія відсутня/disabled — FAIL, не API-обхід.",
      "tags": "equipment,service-request,direct-assets,service-head",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-017"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T14:53:03",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN створює динамічні A/B/L1/L2; дві позначені A віддалені одиниці, контроль B/unmarked; stock A=[]. Керівник служби через UI створює категорію у довіднику, напряму відкриває Майно служби, обирає remote → меню картки → Редагувати → Категорія служби → обирає категорію A → Зберегти. Повторний GET і відкриття форми; без переходу з Не вказано та без API assign.",
          "expectedText": "Категорія збережена; повторний GET/reopen підтверджують її. Інші поля remote, друга remote, майно B та без служби незмінні. Якщо потрібна UI-дія відсутня/disabled — FAIL, не API-обхід."
        },
        {
          "stepOrder": 2,
          "actionText": "Fixture cleanup власних даних; повторні GET.",
          "expectedText": "Cleanup PASS; сторонні дані незмінні."
        }
      ],
      "createdAt": "2026-12-18T12:51:46.87943",
      "updatedAt": "2026-12-18T12:53:54.485176"
    }
  ],
  "readbackVerified": true
}
```
