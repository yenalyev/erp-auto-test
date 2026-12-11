# ui-create-final-results

```json
{
  "testngSummary": {
    "ignored": "0",
    "total": "1",
    "passed": "1",
    "failed": "0",
    "skipped": "0"
  },
  "testsByStatus": {
    "PASS": 1
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 4572,
      "startedAt": "2026-11-25T09:52:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 31115,
      "startedAt": "2026-11-25T09:52:06 EET",
      "error": null
    }
  ],
  "methods": [
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "createFiltersStockAndComment",
      "status": "PASS",
      "durationMs": 25353,
      "startedAt": "2026-11-25T09:51:36 EET",
      "error": null
    }
  ],
  "allureResults": [
    {
      "name": "[TC-BIR-UI-001] createFiltersStockAndComment",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.createFiltersStockAndComment",
      "status": "passed",
      "details": null
    }
  ],
  "screenshots": [
    {
      "name": "TC-BIR-UI-001 — відбір за категорією",
      "file": "ui-create-final\\screenshots\\c1fbaf2e-f2fc-4ad6-a09e-e5397a6fd9cd-attachment.png"
    },
    {
      "name": "TC-BIR-UI-001 — залишки, постачальник і коментар",
      "file": "ui-create-final\\screenshots\\228c216e-3542-417f-8e16-9b6c143be14c-attachment.png"
    },
    {
      "name": "TC-BIR-UI-001 - final state",
      "file": "ui-create-final\\screenshots\\f7d3d2d2-677c-4cf2-8e3e-ebe6d1626136-attachment.png"
    }
  ],
  "concurrencyEvidence": [],
  "featureHttpEvidence": [
    {
      "test": "[TC-BIR-UI-001] createFiltersStockAndComment",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/35",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":35,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7822,\"name\":\"bir-9fe0dfbb-requester-loc_1795593039843_T3\"},\"supplierStorage\":{\"id\":7825,\"name\":\"bir-9fe0dfbb-supplier-loc_1795593040232_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-6a2be1d0b137\",\"createdAt\":\"2026-11-25T07:51:59.961163Z\",\"updatedAt\":\"2026-11-25T07:51:59.961163Z\",\"lines\":[{\"id\":36,\"resource\":{\"id\":7485,\"name\":\"bir-9fe0dfbb-resource_1795593043552_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":null}],\"comments\":[{\"id\":73,\"authorName\":\"Autotest PDF\",\"text\":\"bir-9fe0dfbb-ui-comment\",\"createdAt\":\"2026-11-25T07:51:59.963187Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/35",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":35,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7822,\"name\":\"bir-9fe0dfbb-requester-loc_1795593039843_T3\"},\"supplierStorage\":{\"id\":7825,\"name\":\"bir-9fe0dfbb-supplier-loc_1795593040232_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-6a2be1d0b137\",\"createdAt\":\"2026-11-25T07:51:59.961163Z\",\"updatedAt\":\"2026-11-25T07:51:59.961163Z\",\"lines\":[{\"id\":36,\"resource\":{\"id\":7485,\"name\":\"bir-9fe0dfbb-resource_1795593043552_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":null}],\"comments\":[{\"id\":73,\"authorName\":\"Autotest PDF\",\"text\":\"bir-9fe0dfbb-ui-comment\",\"createdAt\":\"2026-11-25T07:51:59.963187Z\",\"unread\":true}],\"commentsCount\":1,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/35/cancel?storageId=7822",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":35,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7822,\"name\":\"bir-9fe0dfbb-requester-loc_1795593039843_T3\"},\"supplierStorage\":{\"id\":7825,\"name\":\"bir-9fe0dfbb-supplier-loc_1795593040232_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-6a2be1d0b137\",\"createdAt\":\"2026-11-25T07:51:59.961163Z\",\"updatedAt\":\"2026-11-25T07:52:03.605482726Z\",\"lines\":[{\"id\":36,\"resource\":{\"id\":7485,\"name\":\"bir-9fe0dfbb-resource_1795593043552_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":null}],\"comments\":[{\"id\":74,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:52:03.603418215Z\",\"unread\":false},{\"id\":73,\"authorName\":\"Autotest PDF\",\"text\":\"bir-9fe0dfbb-ui-comment\",\"createdAt\":\"2026-11-25T07:51:59.963187Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/35",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":35,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7822,\"name\":\"bir-9fe0dfbb-requester-loc_1795593039843_T3\"},\"supplierStorage\":{\"id\":7825,\"name\":\"bir-9fe0dfbb-supplier-loc_1795593040232_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-6a2be1d0b137\",\"createdAt\":\"2026-11-25T07:51:59.961163Z\",\"updatedAt\":\"2026-11-25T07:52:03.605483Z\",\"lines\":[{\"id\":36,\"resource\":{\"id\":7485,\"name\":\"bir-9fe0dfbb-resource_1795593043552_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":null}],\"comments\":[{\"id\":74,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:52:03.603418Z\",\"unread\":false},{\"id\":73,\"authorName\":\"Autotest PDF\",\"text\":\"bir-9fe0dfbb-ui-comment\",\"createdAt\":\"2026-11-25T07:51:59.963187Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    }
  ],
  "archivedOwnedEntities": [
    {
      "id": 7829,
      "name": "bir-9fe0dfbb-foreign-loc_1795593041075_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7829"
    },
    {
      "id": 7827,
      "name": "bir-9fe0dfbb-other-battalion-loc_1795593040635_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7827"
    },
    {
      "id": 7825,
      "name": "bir-9fe0dfbb-supplier-loc_1795593040232_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7825"
    },
    {
      "id": 7822,
      "name": "bir-9fe0dfbb-requester-loc_1795593039843_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7822"
    },
    {
      "id": 7821,
      "name": "bir-9fe0dfbb-battalion-loc_1795593038743_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7821"
    },
    {
      "id": 7820,
      "name": "bir-9fe0dfbb-parent-loc_1795593026639_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7820"
    },
    {
      "id": 7485,
      "name": "bir-9fe0dfbb-resource_1795593043552_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7485"
    },
    {
      "id": 7486,
      "name": "bir-9fe0dfbb-control_1795593043922_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7486"
    }
  ]
}
```
