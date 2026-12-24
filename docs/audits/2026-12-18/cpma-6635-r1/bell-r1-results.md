# Execution evidence

```json
{
  "label": "bell-r1",
  "source": "target\\cpma-6635-dev-20261218-bell-r1",
  "totals": {
    "ignored": "0",
    "total": "1",
    "passed": "0",
    "failed": "1",
    "skipped": "0"
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "globalTeardown",
      "status": "PASS",
      "message": ""
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-UI-014",
      "status": "FAIL",
      "durationMs": 90095,
      "executedAt": "2026-12-18T11:21:34",
      "errorMessage": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Реальна доставка потрібна для перевірки переходу] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:427)\r\n-- failure 2 --\r\n[Колега має початкове сповіщення для інвалідації] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:428)",
      "name": "[TC-EQU-SREQ-UI-014] realBellNavigationAndColleagueInvalidationRequireActualDeliveries",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-014 — actual notification inbox before decisions",
          "path": "screenshots/bell-r1/0688e5fd-f7a9-4825-b4a8-ae38c3e5c44b-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-014 — colleague inbox after decisions",
          "path": "screenshots/bell-r1/bfd115b7-0b4c-4d5b-a6aa-6c1929d97199-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-014 - failure",
          "path": "screenshots/bell-r1/ef6f74c0-24d1-4e17-b6f9-0419e8aadfb1-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Bell polling evidence",
          "content": "{\"subscribedToNotifications\":false,\"firstRequest\":133,\"waitMs\":45000,\"pollResponses\":[],\"secondRequest\":134}"
        },
        {
          "name": "Bell delivery diagnostic after UI timeout",
          "content": "[{\"id\":9051,\"title\":\"🆕 Новий запит №133: eqqty-8cd6b116-bell-navigation\",\"description\":\"eqqty-8cd6b116-target-loc_1797585601428_T1 просить закріпити майно за службою eqqty-8cd6b116-service-A-loc_1797585603319_T1\",\"link\":\"/equipment/service/requests?request=133&storageId=19979\",\"params\":{\"storage_name\":\"eqqty-8cd6b116-target-loc_1797585601428_T1\",\"request_id\":\"133\",\"template_code\":\"equipment_service_request_created\"},\"createdAt\":\"2026-12-18T09:20:37.843843Z\"},{\"id\":9053,\"title\":\"🆕 Новий запит №134: eqqty-8cd6b116-bell-navigation\",\"description\":\"eqqty-8cd6b116-target-loc_1797585601428_T1 просить закріпити майно за службою eqqty-8cd6b116-service-A-loc_1797585603319_T1\",\"link\":\"/equipment/service/requests?request=134&storageId=19979\",\"params\":{\"storage_name\":\"eqqty-8cd6b116-target-loc_1797585601428_T1\",\"request_id\":\"134\",\"template_code\":\"equipment_service_request_created\"},\"createdAt\":\"2026-12-18T09:20:38.530826Z\"}]"
        },
        {
          "name": "Bell dependency evidence",
          "content": "firstDelivered=false, secondDelivered=false, decisions persisted=ACCEPTED; missing delivery blocks real navigation/invalidation checks"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":133,\"equipment\":{\"id\":4626,\"name\":\"eqqty-8cd6b116-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2910\",\"kind\":\"UNIT\",\"category\":{\"id\":924,\"name\":\"eqqty-8cd6b116\"}},\"storage\":{\"id\":19976,\"name\":\"eqqty-8cd6b116-target-loc_1797585601428_T1\"},\"service\":{\"id\":19979,\"name\":\"eqqty-8cd6b116-service-A-loc_1797585603319_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-8cd6b116\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:20:37.811784131Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":134,\"equipment\":{\"id\":4627,\"name\":\"eqqty-8cd6b116-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2911\",\"kind\":\"UNIT\",\"category\":{\"id\":924,\"name\":\"eqqty-8cd6b116\"}},\"storage\":{\"id\":19976,\"name\":\"eqqty-8cd6b116-target-loc_1797585601428_T1\"},\"service\":{\"id\":19979,\"name\":\"eqqty-8cd6b116-service-A-loc_1797585603319_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-8cd6b116\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:20:38.493606109Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":133,\"equipment\":{\"id\":4626,\"name\":\"eqqty-8cd6b116-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2910\",\"kind\":\"UNIT\",\"category\":{\"id\":924,\"name\":\"eqqty-8cd6b116\"}},\"storage\":{\"id\":19976,\"name\":\"eqqty-8cd6b116-target-loc_1797585601428_T1\"},\"service\":{\"id\":19979,\"name\":\"eqqty-8cd6b116-service-A-loc_1797585603319_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-8cd6b116\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:20:37.811784Z\",\"decidedBy\":\"autotest-permission-c3bb7473bca0\",\"decidedAt\":\"2026-12-18T09:21:31.170461363Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false},{\"id\":134,\"equipment\":{\"id\":4627,\"name\":\"eqqty-8cd6b116-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2911\",\"kind\":\"UNIT\",\"category\":{\"id\":924,\"name\":\"eqqty-8cd6b116\"}},\"storage\":{\"id\":19976,\"name\":\"eqqty-8cd6b116-target-loc_1797585601428_T1\"},\"service\":{\"id\":19979,\"name\":\"eqqty-8cd6b116-service-A-loc_1797585603319_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-8cd6b116\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:20:38.493606Z\",\"decidedBy\":\"autotest-permission-c3bb7473bca0\",\"decidedAt\":\"2026-12-18T09:21:31.189077336Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[133, 134], services=[19979, 19980], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-8cd6b116, locations=[19975, 19976, 19977, 19978], deleted equipment=[4626, 4627], retained retired history=[], errors=0"
    }
  ]
}
```
