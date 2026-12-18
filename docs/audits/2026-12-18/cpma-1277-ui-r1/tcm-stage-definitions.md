# Verified UI definitions

```json
{
  "endpoint": "http://localhost:18100",
  "verified": true,
  "featureId": 99,
  "acId": 890,
  "case": {
    "id": 2013,
    "testId": "TC-DIS-COMP-UI-001",
    "title": "UI: кожна складова розбору отримує окрему збережену партію",
    "description": "src/test/java/com/erp/tests/ui/DisassembleComponentBatchUiTest.java#uiCreatesAndReopensSeparateComponentBatches; API prepare, real UI POST, journal, editor, reload, GET UUID/stock.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "UI",
    "preconditions": "ERP dev, ADMIN; власні parent/source/main/control, 2 складові 0.5/1.5 та зміна. Cleanup і GET архівації навіть при FAIL.",
    "testData": null,
    "expectedResult": "Форма автоматично показує два різні номери для складових. Зберегти всі виконує реальний POST. Журнал, редактор і reload зберігають обидва номери та 1.25/3.75 для 2.5 од. розбору. GET партій має різні UUID, точні залишки та незмінну контрольну локацію. Cleanup підтверджений.",
    "tags": "disassemble,component-batches,ui,automated",
    "author": "ai-mcp",
    "jiraIssueKey": "CPMA-1277",
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [],
    "uiAutomationIds": [
      "TC-DIS-COMP-UI-001"
    ],
    "parameterized": false,
    "executionStatus": "FAIL",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-18T09:31:10",
    "executionStatusComment": null,
    "acceptanceCriterionId": 890,
    "acId": "AC-04",
    "featureDbId": 99,
    "featureId": "REQ-MFG-DIS",
    "featureTitle": "Розбір",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Підготувати власні локації, ресурси, техкарту й зміну через API; увійти ADMIN на main.",
        "expectedText": "Ізольовані дані, вихідні залишки збережені."
      },
      {
        "stepOrder": 2,
        "actionText": "UI журнал → Розбір → продукт → техкарта. Дочекатися рендеру двох outputs, потім ввести кількість 2.5. Не заповнювати номери вручну.",
        "expectedText": "Кожен із двох outputs має власний непорожній відмінний номер; кількості 1.25/3.75. Скріншот."
      },
      {
        "stepOrder": 3,
        "actionText": "Натиснути Зберегти всі; перевірити фактичний browser POST і GET створеного запису та партій.",
        "expectedText": "200, один розбір, два номери й різні UUID; input -2.5, outputs +1.25/+3.75; контроль незмінний."
      },
      {
        "stepOrder": 4,
        "actionText": "У журналі знайти запис, перевірити обидва номери; натиснути Редагувати. Перезавантажити сторінку.",
        "expectedText": "Журнал, редактор та reload показують обидві збережені партії й кількості. Скріншоти."
      },
      {
        "stepOrder": 5,
        "actionText": "Cleanup власних записів, зміни, техкарт, локацій і ресурсів.",
        "expectedText": "Видалення/архівація підтверджені повторними GET; єдина остання зміна зберігається лише на архівній власній локації за правилом ERP."
      }
    ],
    "createdAt": "2026-12-18T07:27:44.466056",
    "updatedAt": "2026-12-18T07:36:53.585883"
  }
}
```
