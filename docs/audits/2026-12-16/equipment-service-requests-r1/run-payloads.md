# Execution evidence

```json
[
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-r1",
    "runName": "Equipment service requests / r1",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-003",
        "status": "PASS",
        "durationMs": 12214,
        "executedAt": "2026-12-16T15:08:49",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-008",
        "status": "PASS",
        "durationMs": 7180,
        "executedAt": "2026-12-16T15:09:12",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-007",
        "status": "PASS",
        "durationMs": 6940,
        "executedAt": "2026-12-16T15:09:33",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-004",
        "status": "PASS",
        "durationMs": 7766,
        "executedAt": "2026-12-16T15:09:58",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-006",
        "status": "FAIL",
        "durationMs": 8698,
        "executedAt": "2026-12-16T15:10:22",
        "errorMessage": "Помилка тестового canonical permission key; виправлено, повтор — r2.\nUnknown canonical permission keys: [equipment-service-request.create]"
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-005",
        "status": "PASS",
        "durationMs": 8942,
        "executedAt": "2026-12-16T15:10:52",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-001",
        "status": "FAIL",
        "durationMs": 8970,
        "executedAt": "2026-12-16T15:11:20",
        "errorMessage": "Історичний FAIL за попереднім контрактом одного запиту на N одиниць. Користувач явно змінив вимогу на окремий запит для кожної одиниці; це не поточний дефект. Повтор — r4.\n[Один запит на три позиції] \r\nExpected size: 1 but was: 3 in:\r\n[8L, 9L, 10L]"
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-002",
        "status": "FAIL",
        "durationMs": 2313,
        "executedAt": "2026-12-16T15:11:39",
        "errorMessage": "[{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Оберіть службу\"]}]}] \r\nexpected: 200\r\n but was: 400"
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-001",
        "status": "FAIL",
        "durationMs": 12136,
        "executedAt": "2026-12-16T15:12:05",
        "errorMessage": "Історичний FAIL за попереднім контрактом одного запиту на N одиниць. Користувач явно змінив вимогу на окремий запит для кожної одиниці; це не поточний дефект. Повтор — r4.\n[Один запит на три одиниці] \r\nExpected size: 1 but was: 3 in:\r\n[{\"canCancel\"=true, \"canDecide\"=true, \"comment\"=\"eqqty-3de4c4c5\", \"createdAt\"=\"2026-12-16T13:12:02.882208Z\", \"createdBy\"=\"vector\", \"decidedAt\"=null, \"decidedBy\"=null, \"equipment\"={\"category\"={\"id\"=573, \"name\"=\"eqqty-3de4c4c5\"}, \"id\"=3888, \"inventoryNumber\"=\"EQ-2026-2236\", \"kind\"=\"UNIT\", \"name\"=\"eqqty-3de4c4c5-three\"}, \"id\"=13, \"reason\"=null, \"service\"={\"id\"=17608, \"name\"=\"eqqty-3de4c4c5-service-A-loc_1797426712530_T1\"}, \"status\"=\"NEW\", \"storage\"={\"id\"=17605, \"name\"=\"eqqty-3de4c4c5-target-loc_1797426711153_T1\"}, \"version\"=0},\r\n    {\"canCancel\"=true, \"canDecide\"=true, \"comment\"=\"eqqty-3de4c4c5\", \"createdAt\"=\"2026-12-16T13:12:02.879843Z\", \"createdBy\"=\"vector\", \"decidedAt\"=null, \"decidedBy\"=null, \"equipment\"={\"category\"={\"id\"=573, \"name\"=\"eqqty-3de4c4c5\"}, \"id\"=3887, \"inventoryNumber\"=\"EQ-2026-2235\", \"kind\"=\"UNIT\", \"name\"=\"eqqty-3de4c4c5-three\"}, \"id\"=12, \"reason\"=null, \"service\"={\"id\"=17608, \"name\"=\"eqqty-3de4c4c5-service-A-loc_1797426712530_T1\"}, \"status\"=\"NEW\", \"storage\"={\"id\"=17605, \"name\"=\"eqqty-3de4c4c5-target-loc_1797426711153_T1\"}, \"version\"=0},\r\n    {\"canCancel\"=true, \"canDecide\"=true, \"comment\"=\"eqqty-3de4c4c5\", \"createdAt\"=\"2026-12-16T13:12:02.876642Z\", \"createdBy\"=\"vector\", \"decidedAt\"=null, \"decidedBy\"=null, \"equipment\"={\"category\"={\"id\"=573, \"name\"=\"eqqty-3de4c4c5\"}, \"id\"=3886, \"inventoryNumber\"=\"EQ-2026-2234\", \"kind\"=\"UNIT\", \"name\"=\"eqqty-3de4c4c5-three\"}, \"id\"=11, \"reason\"=null, \"service\"={\"id\"=17608, \"name\"=\"eqqty-3de4c4c5-service-A-loc_1797426712530_T1\"}, \"status\"=\"NEW\", \"storage\"={\"id\"=17605, \"name\"=\"eqqty-3de4c4c5-target-loc_1797426711153_T1\"}, \"version\"=0}]"
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-002",
        "status": "PASS",
        "durationMs": 22757,
        "executedAt": "2026-12-16T15:12:45",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-003",
        "status": "FAIL",
        "durationMs": 8514,
        "executedAt": "2026-12-16T15:13:16",
        "errorMessage": "Помилка тестового canonical permission key; виправлено, повтор — r2.\nUnknown canonical permission keys: [equipment-service-request.decide]"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-r2",
    "runName": "Equipment service requests / r2",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-010",
        "status": "FAIL",
        "durationMs": 29172,
        "executedAt": "2026-12-16T15:14:46",
        "errorMessage": "\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[Локація не списує marked=false] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:199)\r\n-- failure 2 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3895, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2243\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2057, \"modelName\"=\"eqqty-de21cdc5-free-retire\", \"name\"=\"eqqty-de21cdc5-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3895, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2243\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2057, \"modelName\"=\"eqqty-de21cdc5-free-retire\", \"name\"=\"eqqty-de21cdc5-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:200)\r\n-- failure 3 --\r\n[Локація не списує marked=true] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:199)\r\n-- failure 4 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3896, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2244\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2058, \"modelName\"=\"eqqty-de21cdc5-marked-retire\", \"name\"=\"eqqty-de21cdc5-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17626, \"name\"=\"eqqty-de21cdc5-service-A-loc_1797426855876_T1\"}, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3896, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2244\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2058, \"modelName\"=\"eqqty-de21cdc5-marked-retire\", \"name\"=\"eqqty-de21cdc5-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17626, \"name\"=\"eqqty-de21cdc5-service-A-loc_1797426855876_T1\"}, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:200)"
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-009",
        "status": "FAIL",
        "durationMs": 38299,
        "executedAt": "2026-12-16T15:15:42",
        "errorMessage": "[Новий запит сповіщає першого користувача служби] \r\nExpected size: 1 but was: 0 in:\r\n[]"
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-011",
        "status": "FAIL",
        "durationMs": 29605,
        "executedAt": "2026-12-16T15:16:33",
        "errorMessage": "[{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Недостатньо прав для зміни служби майна\"]}]}] \r\nexpected: 200\r\n but was: 400"
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-006",
        "status": "PASS",
        "durationMs": 28750,
        "executedAt": "2026-12-16T15:17:22",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-005",
        "status": "FAIL",
        "durationMs": 36708,
        "executedAt": "2026-12-16T15:18:21",
        "errorMessage": "Помилка тестового confirmation selector; виправлено, повтор — r5.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"service-request-cancel-confirm\\\"]\")\n"
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-003",
        "status": "PASS",
        "durationMs": 18145,
        "executedAt": "2026-12-16T15:18:53",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-004",
        "status": "FAIL",
        "durationMs": 9288,
        "executedAt": "2026-12-16T15:19:19",
        "errorMessage": "\r\nMultiple Failures (1 failure)\r\n-- failure 1 --\r\n[Категорія поза профілем дає попередження] \r\nExpecting actual:\r\n  \"Редагування виділеного майна\n\nЗміни застосуються до 1 одиницю майна.\n\n1 позиція · 1 од.\n\neqqty-00255188-warnings\n1 од.\nДжерело постачання\nМОУ\n1 од.\nМАРІКЕЙТ\nБГВ\nАРСЕНАЛ\nІнше (волонтери, тощо)\nОсобисте\n\nЗараз у всіх: МОУ\n\nСлужба\neqqty-00255188-service-A-loc_1797427149685_T1\n\neqqty-00255188-service-A-loc_1797427149685_T1 раніше відмовилась від цього майна (1 од.). Запит можна надіслати повторно.\n\nСлужбі «eqqty-00255188-service-A-loc_1797427149685_T1» буде надіслано запит на 1 од. Служба з’явиться в майні після її підтвердження.\n\nКоментар для служби\nСкасувати\nЗберегти\nClose\"\r\nto contain:\r\n  \"не з профілю служби\" \r\nat EquipmentServiceRequestUiTest.previousRejectionAndCategoryWarningsDoNotBlockResend(EquipmentServiceRequestUiTest.java:96)"
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-006",
        "status": "FAIL",
        "durationMs": 9455,
        "executedAt": "2026-12-16T15:19:43",
        "errorMessage": "[Порожня причина показує Вкажіть причину відхилення] \r\nExpecting value to be true but was false"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-r3",
    "runName": "Equipment service requests / r3",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-013",
        "status": "PASS",
        "durationMs": 8818,
        "executedAt": "2026-12-16T15:19:53",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-012",
        "status": "FAIL",
        "durationMs": 5692,
        "executedAt": "2026-12-16T15:20:17",
        "errorMessage": "Помилка тесту: query search у assets підтримує інвентарний/серійний номер; прибрано зайвий пошук за назвою в сценарії location filter. Повтор — r5.\n\r\nExpecting actual:\r\n  []\r\nto contain exactly (and in same order):\r\n  [3924L]\r\nbut could not find the following elements:\r\n  [3924L]\r\n"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-r4",
    "runName": "Equipment service requests / r4",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-001",
        "status": "PASS",
        "durationMs": 11192,
        "executedAt": "2026-12-16T15:22:48",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-001",
        "status": "PASS",
        "durationMs": 17901,
        "executedAt": "2026-12-16T15:23:29",
        "errorMessage": null
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-r5",
    "runName": "Equipment service requests / r5",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-012",
        "status": "PASS",
        "durationMs": 9698,
        "executedAt": "2026-12-16T15:25:11",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-014",
        "status": "FAIL",
        "durationMs": 5241,
        "executedAt": "2026-12-16T15:25:33",
        "errorMessage": "\r\nexpected: \"REJECTED\"\r\n but was: \"SUPERSEDED\""
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-005",
        "status": "FAIL",
        "durationMs": 13896,
        "executedAt": "2026-12-16T15:26:01",
        "errorMessage": "Locator expected to contain text: Локація скасувала цей запит.\nReceived: Запит №32СкасованоЗапит на закріплення майна за службоюМайноeqqty-95fdc727-cancel-ui · EQ-2026-2293Категоріяeqqty-95fdc727Локаціяeqqty-95fdc727-target-loc_1797427545481_T1Службаeqqty-95fdc727-service-A-loc_1797427546844_T1Надісланоvector, 16.12.2026 15:25:49Коментарeqqty-95fdc727Закритоvector, 16.12.2026 15:25:53ОбговоренняКоментарів ще немає.НадіслатиClose\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-request-dialog\\\"]\")\n    9 × locator resolved to <div role=\"dialog\" tabindex=\"-1\" id=\"radix-_r_1l_\" data-state=\"open\" aria-labelledby=\"radix-_r_1m_\" aria-describedby=\"radix-_r_1n_\" data-testid=\"service-request-dialog\" class=\"fixed left-[50%] top-[50%] z-50 grid w-full translate-x-[-50%] translate-y-[-50%] gap-4 border bg-background p-6 shadow-lg duration-200 data-[state=open]:animate-in data-[state=closed]:animate-out data-[state=closed]:fade-out-0 data-[state=open]:fade-in-0 data-[state=closed]:zoom-out-95 data-[state=open]:zoom-in-95 data-[stat…>…</div>\n      - unexpected value \"Запит №32СкасованоЗапит на закріплення майна за службоюМайноeqqty-95fdc727-cancel-ui · EQ-2026-2293Категоріяeqqty-95fdc727Локаціяeqqty-95fdc727-target-loc_1797427545481_T1Службаeqqty-95fdc727-service-A-loc_1797427546844_T1Надісланоvector, 16.12.2026 15:25:49Коментарeqqty-95fdc727Закритоvector, 16.12.2026 15:25:53ОбговоренняКоментарів ще немає.НадіслатиClose\""
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-r6",
    "runName": "Equipment service requests / r6",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-UI-007",
        "status": "FAIL",
        "durationMs": 16736,
        "executedAt": "2026-12-16T15:31:29",
        "errorMessage": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(\"eqqty-5cb0703a-location-status\")).first().getByText(\"На локації\", new Locator.GetByTextOptions().setExact(true))"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-BULK-EDIT",
    "remoteRunId": "equipment-service-requests-dev-20261216-adjacent-r1",
    "runName": "Equipment service requests / adjacent-r1",
    "environment": "dev",
    "suite": "equipment-bulk-edit-adjacent",
    "results": [
      {
        "testCaseId": "TC-EQU-BULK-API-001",
        "status": "PASS",
        "durationMs": 27028,
        "executedAt": "2026-12-16T15:15:48",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-BULK-API-004",
        "status": "PASS",
        "durationMs": 9172,
        "executedAt": "2026-12-16T15:16:12",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-BULK-API-002",
        "status": "PASS",
        "durationMs": 7331,
        "executedAt": "2026-12-16T15:16:32",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-BULK-API-003",
        "status": "PASS",
        "durationMs": 38283,
        "executedAt": "2026-12-16T15:17:23",
        "errorMessage": null
      }
    ]
  }
]
```
