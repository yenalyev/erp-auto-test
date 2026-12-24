# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "cases": [
    {
      "id": 1893,
      "testId": "TC-EQU-SREQ-UI-015",
      "title": "Служба без власного майна: UI прийняття/Моє та категорія віддаленим через API",
      "description": "ADMIN створює лише віддалені requested/direct та непозначений контроль. Scoped A без update фізичних локацій через UI приймає запит та позначає Моє; stock A порожній. У довіднику UI створює категорію; через API тим самим actor призначає її requested/direct. GET categoryCount=2 та ізоляція контроль/B. Метод acceptClaimAndRemoteServiceCategoryHaveNoCategoryProfileBlocker. Докази: docs/audits/2026-12-18/remote-only-service-r1/. Погоджена модель: служба A не має фізично власного майна. Її майно — лише позначені A одиниці на інших фізичних локаціях L1/L2. Фільтр «без категорії» містить усі позначені A одиниці без службової категорії незалежно від локації, виключає B та майно без служби. Користувач із equipment.read/update на A має призначати категорію A через UI без equipment.update на L1/L2. Змінюється лише serviceCategory; повторний GET/reopen і лічильники відображають результат; інші одиниці та фізичні поля незмінні, помилки/пропуски не показуються повним успіхом. Історичні прогони з фізично власним майном збережені, але не доводять цю модель.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; динамічні A/B/L1/L2; ADMIN arrange; майно фізично лише на L1/L2; A stock=[]; scoped actor; cleanup з GET.",
      "testData": null,
      "expectedResult": "UI accept/claim та створення категорії успішні; API updated=2/skipped=[], GET serviceCategory двох віддалених одиниць і categoryCount=2; контроль/B/фізичні поля незмінні. Цей PASS не доводить remote UI assignment.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-remote-category",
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
      "executionStatusAt": "2026-12-18T14:18:26",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN створює лише віддалені requested/direct та непозначений контроль. Scoped A без update фізичних локацій через UI приймає запит та позначає Моє; stock A порожній. У довіднику UI створює категорію; через API тим самим actor призначає її requested/direct. GET categoryCount=2 та ізоляція контроль/B. Метод acceptClaimAndRemoteServiceCategoryHaveNoCategoryProfileBlocker.",
          "expectedText": "UI accept/claim та створення категорії успішні; API updated=2/skipped=[], GET serviceCategory двох віддалених одиниць і categoryCount=2; контроль/B/фізичні поля незмінні. Цей PASS не доводить remote UI assignment."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати fixture cleanup власних даних, повторні GET видалення/архівації.",
          "expectedText": "Cleanup PASS; сторонні дані незмінні."
        }
      ],
      "createdAt": "2026-12-17T09:56:44.373363",
      "updatedAt": "2026-12-18T12:20:37.288635"
    },
    {
      "id": 1895,
      "testId": "TC-EQU-SREQ-UI-016",
      "title": "Служба без власного майна: UI призначення категорії позначеному віддаленому майну",
      "description": "ADMIN створює remote на L1 та otherRemote на L2, обидві позначені A, майно B й без служби як контроль. Stock A порожній. Scoped A read/update на A, read без update L1/L2. UI створити категорію → assets з двома remote → count 2 без категорії → обрати remote → категорія A → save. GET та повторне відкриття; інші remote/B/unmarked і фізичні поля незмінні. API assign не використовується. Метод remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate. Докази: docs/audits/2026-12-18/remote-only-service-r1/. Погоджена модель: служба A не має фізично власного майна. Її майно — лише позначені A одиниці на інших фізичних локаціях L1/L2. Фільтр «без категорії» містить усі позначені A одиниці без службової категорії незалежно від локації, виключає B та майно без служби. Користувач із equipment.read/update на A має призначати категорію A через UI без equipment.update на L1/L2. Змінюється лише serviceCategory; повторний GET/reopen і лічильники відображають результат; інші одиниці та фізичні поля незмінні, помилки/пропуски не показуються повним успіхом. Історичні прогони з фізично власним майном збережені, але не доводять цю модель.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; динамічні A/B/L1/L2; ADMIN arrange; майно фізично лише на L1/L2; A stock=[]; scoped actor; cleanup з GET.",
      "testData": null,
      "expectedResult": "Погоджена модель: служба A не має фізично власного майна. Її майно — лише позначені A одиниці на інших фізичних локаціях L1/L2. Фільтр «без категорії» містить усі позначені A одиниці без службової категорії незалежно від локації, виключає B та майно без служби. Користувач із equipment.read/update на A має призначати категорію A через UI без equipment.update на L1/L2. Змінюється лише serviceCategory; повторний GET/reopen і лічильники відображають результат; інші одиниці та фізичні поля незмінні, помилки/пропуски не показуються повним успіхом. Історичні прогони з фізично власним майном збережені, але не доводять цю модель.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-remote-category",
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
      "executionStatusAt": "2026-12-18T14:19:36",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN створює remote на L1 та otherRemote на L2, обидві позначені A, майно B й без служби як контроль. Stock A порожній. Scoped A read/update на A, read без update L1/L2. UI створити категорію → assets з двома remote → count 2 без категорії → обрати remote → категорія A → save. GET та повторне відкриття; інші remote/B/unmarked і фізичні поля незмінні. API assign не використовується. Метод remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate.",
          "expectedText": "Погоджена модель: служба A не має фізично власного майна. Її майно — лише позначені A одиниці на інших фізичних локаціях L1/L2. Фільтр «без категорії» містить усі позначені A одиниці без службової категорії незалежно від локації, виключає B та майно без служби. Користувач із equipment.read/update на A має призначати категорію A через UI без equipment.update на L1/L2. Змінюється лише serviceCategory; повторний GET/reopen і лічильники відображають результат; інші одиниці та фізичні поля незмінні, помилки/пропуски не показуються повним успіхом. Історичні прогони з фізично власним майном збережені, але не доводять цю модель."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати fixture cleanup власних даних, повторні GET видалення/архівації.",
          "expectedText": "Cleanup PASS; сторонні дані незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:14:47.875816",
      "updatedAt": "2026-12-18T12:20:37.320595"
    }
  ],
  "readbackVerified": true
}
```
