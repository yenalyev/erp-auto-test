# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "cases": [
    {
      "id": 2959,
      "testId": "TC-EQU-SREQ-UI-015",
      "title": "Закріплення і власна категорія служби не блокуються загальною категорією майна",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Усі дії успішні без профільного порівняння: request ACCEPTED, прямий claim має A, UI створює/ставить категорію на власне майно A, endpoint дозволяє A класифікувати позначене віддалене майно. Загальні категорії, фізичні поля, контроль і сусідня B незмінні; categories equipmentCount=3. Cleanup видаляє лише own categories і owned data.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-015"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:04:28",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1264,
      "acId": "AC-10",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити дві віддалені одиниці різних загальних категорій, власну одиницю на A й контроль. Scoped A має decide/read/update на A, не має update на фізичних target/control. Через реальний UI прийняти запит і виконати Моє без запиту. У bulk UI на власній одиниці A створити та призначити свою категорію; тим самим actor через PUT categories/equipment призначити її двом віддаленим позначеним одиницям. GET serviceCategory/count=3, загальні категорії/фізичні поля й контроль незмінні; B не бачить категорії A. UI-призначення категорії віддаленим одиницям не покривається.",
          "expectedText": "Усі дії успішні без профільного порівняння: request ACCEPTED, прямий claim має A, UI створює/ставить категорію на власне майно A, endpoint дозволяє A класифікувати позначене віддалене майно. Загальні категорії, фізичні поля, контроль і сусідня B незмінні; categories equipmentCount=3. Cleanup видаляє лише own categories і owned data."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-17T09:55:32.349431",
      "updatedAt": "2026-12-17T10:06:42.218629"
    },
    {
      "id": 2911,
      "testId": "TC-EQU-SREQ-UI-003",
      "title": "UI пошуку, «Не моє», повернення й «Моє»",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeEquipmentHideRestoreAndClaimThroughUi",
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
      "updatedAt": "2026-12-17T10:06:42.096667"
    },
    {
      "id": 2915,
      "testId": "TC-EQU-SREQ-UI-004",
      "title": "Попередня відмова попереджає, але не блокує повторне надсилання",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#previousRejectionWarningDoesNotBlockResend",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Попередження про відмову й можливість повторного надсилання видимі; створено новий NEW, попередній REJECTED збережений. Відсутність категорійного попередження не є дефектом.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:05:38",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1257,
      "acId": "AC-03",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Попередній REJECTED із причиною not our responsibility; вибрати цю одиницю й службу у реальному bulk UI. Попередження попередньої відмови показане, submit enabled; після збереження новий незалежний NEW persisted. Категорії не порівнюються, профільна перевірка не вимагається.",
          "expectedText": "Попередження про відмову й можливість повторного надсилання видимі; створено новий NEW, попередній REJECTED збережений. Відсутність категорійного попередження не є дефектом."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:35.047661",
      "updatedAt": "2026-12-17T10:06:42.149827"
    }
  ],
  "readbackVerified": true
}
```
