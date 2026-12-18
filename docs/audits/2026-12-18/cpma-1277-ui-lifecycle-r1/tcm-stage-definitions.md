# Lifecycle definitions verified

```json
{
  "endpoint": "http://localhost:18100",
  "verified": true,
  "featureId": 99,
  "acId": 890,
  "cases": [
    {
      "id": 2027,
      "testId": "TC-DIS-COMP-UI-002",
      "title": "UI: редагування розбору зберігає партії та точно перераховує залишки",
      "description": "src/test/java/com/erp/tests/ui/DisassembleComponentBatchUiTest.java#uiEditKeepsComponentBatchesAndRecalculatesStock",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "dev; ADMIN, власні динамічні parent/source/main/control, input 100, control resource 7, outputs 0; техкарта 0.5/1.5, власна зміна. Мутації розбору тільки UI.",
      "testData": null,
      "expectedResult": "Обидва номери й UUID стабільні та відмінні між номенклатурами; номери read-only. Stock UI/API: input 97.5→96.5→99; outputs 1.25/3.75→1.75/5.25→0.5/1.5. Сторонній ресурс 7 і контрольна локація незмінні.",
      "tags": "disassemble,component-batches,ui,lifecycle,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1277",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-DIS-COMP-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 890,
      "acId": "AC-04",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Через UI створити 2.5 од., відкрити Редагувати, збільшити до 3.5, Зберегти, відкрити й reload; потім зменшити до 1, зберегти й reload. Переглянути Залишки після кожної зміни.",
          "expectedText": "Обидва номери й UUID стабільні та відмінні між номенклатурами; номери read-only. Stock UI/API: input 97.5→96.5→99; outputs 1.25/3.75→1.75/5.25→0.5/1.5. Сторонній ресурс 7 і контрольна локація незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Звірити GET запису/партій і залишки обох локацій; зберегти скріншоти редактора, журналу й Залишків.",
          "expectedText": "Обидва номери й UUID стабільні та відмінні між номенклатурами; номери read-only. Stock UI/API: input 97.5→96.5→99; outputs 1.25/3.75→1.75/5.25→0.5/1.5. Сторонній ресурс 7 і контрольна локація незмінні."
        },
        {
          "stepOrder": 3,
          "actionText": "Прибрати власні записи після методу; після класу архівувати техкарти/ресурси/локації, перевірити GET.",
          "expectedText": "Cleanup PASS; єдина остання зміна лишається лише на власній архівній локації за правилом ERP."
        }
      ],
      "createdAt": "2026-12-18T08:07:06.66378",
      "updatedAt": "2026-12-18T08:07:06.708757"
    },
    {
      "id": 2028,
      "testId": "TC-DIS-COMP-UI-003",
      "title": "UI: видалення відредагованого розбору відновлює залишки; cancel не змінює партії",
      "description": "src/test/java/com/erp/tests/ui/DisassembleComponentBatchUiTest.java#uiDeleteEditedDisassemblyRestoresStockAndCancelChangesNothing",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "dev; ADMIN, власні динамічні parent/source/main/control, input 100, control resource 7, outputs 0; техкарта 0.5/1.5, власна зміна. Мутації розбору тільки UI.",
      "testData": null,
      "expectedResult": "Cancel лишає запис, UUID партій і всі залишки незмінними. Confirm виконує DELETE, запис зникає з UI/journal після reload, GET 404. Input 100, outputs 0/0 UI/API; залишок кожної партії 0; контроль незмінний. Відкат актуального обсягу 3.5, а не початкового 2.5.",
      "tags": "disassemble,component-batches,ui,lifecycle,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1277",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-DIS-COMP-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 890,
      "acId": "AC-04",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "UI create 2.5 → UI edit 3.5 → журнал → Видалити → скасувати native confirm; звірити snapshot. Повторно Видалити → підтвердити native confirm; reload журналу; переглянути Залишки.",
          "expectedText": "Cancel лишає запис, UUID партій і всі залишки незмінними. Confirm виконує DELETE, запис зникає з UI/journal після reload, GET 404. Input 100, outputs 0/0 UI/API; залишок кожної партії 0; контроль незмінний. Відкат актуального обсягу 3.5, а не початкового 2.5."
        },
        {
          "stepOrder": 2,
          "actionText": "Звірити GET запису/партій і залишки обох локацій; зберегти скріншоти редактора, журналу й Залишків.",
          "expectedText": "Cancel лишає запис, UUID партій і всі залишки незмінними. Confirm виконує DELETE, запис зникає з UI/journal після reload, GET 404. Input 100, outputs 0/0 UI/API; залишок кожної партії 0; контроль незмінний. Відкат актуального обсягу 3.5, а не початкового 2.5."
        },
        {
          "stepOrder": 3,
          "actionText": "Прибрати власні записи після методу; після класу архівувати техкарти/ресурси/локації, перевірити GET.",
          "expectedText": "Cleanup PASS; єдина остання зміна лишається лише на власній архівній локації за правилом ERP."
        }
      ],
      "createdAt": "2026-12-18T08:07:10.940065",
      "updatedAt": "2026-12-18T08:07:10.982473"
    }
  ]
}
```
