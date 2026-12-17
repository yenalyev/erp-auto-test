# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "runId": 348,
  "before": {
    "id": 348,
    "name": "AUTO Equipment service requests / r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T13:31:32.433075",
    "completedAt": "2026-12-17T08:21:43.589077",
    "createdAt": "2026-12-16T13:31:32.43335",
    "items": [
      {
        "id": 18297,
        "testId": "TC-EQU-SREQ-API-006",
        "title": "Ізоляція прав локації, служби та неавторизованого читання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-006",
        "executedAt": "2026-12-16T15:17:22"
      },
      {
        "id": 18298,
        "testId": "TC-EQU-SREQ-API-009",
        "title": "Новий запит сповіщає всіх користувачів простору служби",
        "status": "FAIL",
        "actualResult": "[Новий запит сповіщає першого користувача служби] \r\nExpected size: 1 but was: 0 in:\r\n[]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-009",
        "executedAt": "2026-12-16T15:15:42"
      },
      {
        "id": 18299,
        "testId": "TC-EQU-SREQ-API-010",
        "title": "Локаційний редактор не списує вільне та позначене майно",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[Локація не списує marked=false] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:199)\r\n-- failure 2 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3895, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2243\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2057, \"modelName\"=\"eqqty-de21cdc5-free-retire\", \"name\"=\"eqqty-de21cdc5-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3895, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2243\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2057, \"modelName\"=\"eqqty-de21cdc5-free-retire\", \"name\"=\"eqqty-de21cdc5-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:200)\r\n-- failure 3 --\r\n[Локація не списує marked=true] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:199)\r\n-- failure 4 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3896, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2244\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2058, \"modelName\"=\"eqqty-de21cdc5-marked-retire\", \"name\"=\"eqqty-de21cdc5-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17626, \"name\"=\"eqqty-de21cdc5-service-A-loc_1797426855876_T1\"}, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3896, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2244\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2058, \"modelName\"=\"eqqty-de21cdc5-marked-retire\", \"name\"=\"eqqty-de21cdc5-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17626, \"name\"=\"eqqty-de21cdc5-service-A-loc_1797426855876_T1\"}, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:200)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-010",
        "executedAt": "2026-12-16T15:14:46"
      },
      {
        "id": 18300,
        "testId": "TC-EQU-SREQ-API-011",
        "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
        "status": "FAIL",
        "actualResult": "Історична ПОМИЛКА ПЕРЕДУМОВИ ТЕСТУ: A не мала equipment.service.manage на фізичній локації. Цей 400 не доводить продуктовий дефект. Виправлений окремий ретест: equipment-service-requests-dev-20261216-role-r1.\n\nПервісна фактична помилка:\n[{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Недостатньо прав для зміни служби майна\"]}]}] \r\nexpected: 200\r\n but was: 400",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-011",
        "executedAt": "2026-12-16T15:16:33"
      },
      {
        "id": 18301,
        "testId": "TC-EQU-SREQ-UI-003",
        "title": "UI пошуку, «Не моє», повернення й «Моє»",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-003",
        "executedAt": "2026-12-16T15:18:53"
      },
      {
        "id": 18302,
        "testId": "TC-EQU-SREQ-UI-004",
        "title": "Попередня відмова попереджає, але не блокує повторне надсилання",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (1 failure)\r\n-- failure 1 --\r\n[Категорія поза профілем дає попередження] \r\nExpecting actual:\r\n  \"Редагування виділеного майна\n\nЗміни застосуються до 1 одиницю майна.\n\n1 позиція · 1 од.\n\neqqty-00255188-warnings\n1 од.\nДжерело постачання\nМОУ\n1 од.\nМАРІКЕЙТ\nБГВ\nАРСЕНАЛ\nІнше (волонтери, тощо)\nОсобисте\n\nЗараз у всіх: МОУ\n\nСлужба\neqqty-00255188-service-A-loc_1797427149685_T1\n\neqqty-00255188-service-A-loc_1797427149685_T1 раніше відмовилась від цього майна (1 од.). Запит можна надіслати повторно.\n\nСлужбі «eqqty-00255188-service-A-loc_1797427149685_T1» буде надіслано запит на 1 од. Служба з’явиться в майні після її підтвердження.\n\nКоментар для служби\nСкасувати\nЗберегти\nClose\"\r\nto contain:\r\n  \"не з профілю служби\" \r\nat EquipmentServiceRequestUiTest.previousRejectionAndCategoryWarningsDoNotBlockResend(EquipmentServiceRequestUiTest.java:96)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-004",
        "executedAt": "2026-12-16T15:19:19"
      },
      {
        "id": 18303,
        "testId": "TC-EQU-SREQ-UI-005",
        "title": "Скасований запит показує Скасовано без доступних рішень",
        "status": "FAIL",
        "actualResult": "Помилка тестового confirmation selector; виправлено, повтор — r5.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"service-request-cancel-confirm\\\"]\")\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-005",
        "executedAt": "2026-12-16T15:18:21"
      },
      {
        "id": 18304,
        "testId": "TC-EQU-SREQ-UI-006",
        "title": "Порожня причина блокує відхилення; заповнена зберігається і видима локації",
        "status": "FAIL",
        "actualResult": "ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв disabled кнопку для порожньої причини без обов’язкового тексту валідації. Відсутність цього тексту більше не є дефектом. Вимога змістовної причини лишається; новий UI/API-ретест: equipment-service-requests-dev-20261217-rejection-r1.\n\nПервісна фактична помилка:\n[Порожня причина показує Вкажіть причину відхилення] \r\nExpecting value to be true but was false",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-006",
        "executedAt": "2026-12-16T15:19:43"
      }
    ]
  },
  "after": {
    "id": 348,
    "name": "AUTO Equipment service requests / r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T13:31:32.433075",
    "completedAt": "2026-12-17T09:58:45.077388",
    "createdAt": "2026-12-16T13:31:32.43335",
    "items": [
      {
        "id": 18297,
        "testId": "TC-EQU-SREQ-API-006",
        "title": "Ізоляція прав локації, служби та неавторизованого читання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-006",
        "executedAt": "2026-12-16T15:17:22"
      },
      {
        "id": 18298,
        "testId": "TC-EQU-SREQ-API-009",
        "title": "Новий запит сповіщає всіх користувачів простору служби",
        "status": "FAIL",
        "actualResult": "[Новий запит сповіщає першого користувача служби] \r\nExpected size: 1 but was: 0 in:\r\n[]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-009",
        "executedAt": "2026-12-16T15:15:42"
      },
      {
        "id": 18299,
        "testId": "TC-EQU-SREQ-API-010",
        "title": "Локаційний редактор не списує вільне та позначене майно",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[Локація не списує marked=false] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:199)\r\n-- failure 2 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3895, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2243\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2057, \"modelName\"=\"eqqty-de21cdc5-free-retire\", \"name\"=\"eqqty-de21cdc5-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3895, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2243\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2057, \"modelName\"=\"eqqty-de21cdc5-free-retire\", \"name\"=\"eqqty-de21cdc5-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:200)\r\n-- failure 3 --\r\n[Локація не списує marked=true] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:199)\r\n-- failure 4 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3896, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2244\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2058, \"modelName\"=\"eqqty-de21cdc5-marked-retire\", \"name\"=\"eqqty-de21cdc5-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17626, \"name\"=\"eqqty-de21cdc5-service-A-loc_1797426855876_T1\"}, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3896, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2244\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2058, \"modelName\"=\"eqqty-de21cdc5-marked-retire\", \"name\"=\"eqqty-de21cdc5-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17626, \"name\"=\"eqqty-de21cdc5-service-A-loc_1797426855876_T1\"}, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:200)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-010",
        "executedAt": "2026-12-16T15:14:46"
      },
      {
        "id": 18300,
        "testId": "TC-EQU-SREQ-API-011",
        "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
        "status": "FAIL",
        "actualResult": "Історична ПОМИЛКА ПЕРЕДУМОВИ ТЕСТУ: A не мала equipment.service.manage на фізичній локації. Цей 400 не доводить продуктовий дефект. Виправлений окремий ретест: equipment-service-requests-dev-20261216-role-r1.\n\nПервісна фактична помилка:\n[{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Недостатньо прав для зміни служби майна\"]}]}] \r\nexpected: 200\r\n but was: 400",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-011",
        "executedAt": "2026-12-16T15:16:33"
      },
      {
        "id": 18301,
        "testId": "TC-EQU-SREQ-UI-003",
        "title": "UI пошуку, «Не моє», повернення й «Моє»",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-003",
        "executedAt": "2026-12-16T15:18:53"
      },
      {
        "id": 18302,
        "testId": "TC-EQU-SREQ-UI-004",
        "title": "Попередня відмова попереджає, але не блокує повторне надсилання",
        "status": "FAIL",
        "actualResult": "ІСТОРИЧНИЙ FAIL ЗА СКАСОВАНИМ КАТЕГОРІЙНИМ ОЧІКУВАННЯМ. 17.12.2026 користувач уточнив: категорії не порівнюються, служба ставить свої. Відсутність профільного попередження не є дефектом. Попередня відмова лишається окремим попередженням; актуальний ретест equipment-service-requests-dev-20261217-marking-r1.\n\nПервісна фактична помилка:\n\r\nMultiple Failures (1 failure)\r\n-- failure 1 --\r\n[Категорія поза профілем дає попередження] \r\nExpecting actual:\r\n  \"Редагування виділеного майна\n\nЗміни застосуються до 1 одиницю майна.\n\n1 позиція · 1 од.\n\neqqty-00255188-warnings\n1 од.\nДжерело постачання\nМОУ\n1 од.\nМАРІКЕЙТ\nБГВ\nАРСЕНАЛ\nІнше (волонтери, тощо)\nОсобисте\n\nЗараз у всіх: МОУ\n\nСлужба\neqqty-00255188-service-A-loc_1797427149685_T1\n\neqqty-00255188-service-A-loc_1797427149685_T1 раніше відмовилась від цього майна (1 од.). Запит можна надіслати повторно.\n\nСлужбі «eqqty-00255188-service-A-loc_1797427149685_T1» буде надіслано запит на 1 од. Служба з’явиться в майні після її підтвердження.\n\nКоментар для служби\nСкасувати\nЗберегти\nClose\"\r\nto contain:\r\n  \"не з профілю служби\" \r\nat EquipmentServiceRequestUiTest.previousRejectionAndCategoryWarningsDoNotBlockResend(EquipmentServiceRequestUiTest.java:96)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-004",
        "executedAt": "2026-12-16T15:19:19"
      },
      {
        "id": 18303,
        "testId": "TC-EQU-SREQ-UI-005",
        "title": "Скасований запит показує Скасовано без доступних рішень",
        "status": "FAIL",
        "actualResult": "Помилка тестового confirmation selector; виправлено, повтор — r5.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"service-request-cancel-confirm\\\"]\")\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-005",
        "executedAt": "2026-12-16T15:18:21"
      },
      {
        "id": 18304,
        "testId": "TC-EQU-SREQ-UI-006",
        "title": "Порожня причина блокує відхилення; заповнена зберігається і видима локації",
        "status": "FAIL",
        "actualResult": "ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв disabled кнопку для порожньої причини без обов’язкового тексту валідації. Відсутність цього тексту більше не є дефектом. Вимога змістовної причини лишається; новий UI/API-ретест: equipment-service-requests-dev-20261217-rejection-r1.\n\nПервісна фактична помилка:\n[Порожня причина показує Вкажіть причину відхилення] \r\nExpecting value to be true but was false",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-006",
        "executedAt": "2026-12-16T15:19:43"
      }
    ]
  },
  "readbackVerified": true
}
```
