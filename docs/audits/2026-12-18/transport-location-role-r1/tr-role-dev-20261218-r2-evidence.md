# tr-role-dev-20261218-r2-evidence

```json
{
  "payload": {
    "remoteRunId": "tr-role-dev-20261218-r2",
    "suite": "transport-location-role",
    "environment": "dev",
    "runName": "Окрема роль Замовлення транспорту — tr-role-dev-20261218-r2",
    "results": [
      {
        "testCaseId": "TC-TR-ROLE-UI-001",
        "status": "FAIL",
        "durationMs": 12754,
        "executedAt": "2026-12-18T09:56:08",
        "errorMessage": "\n              Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName(\"Замовлення транспорту\").setExact(true))\n            "
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-002",
        "status": "FAIL",
        "durationMs": 9856,
        "executedAt": "2026-12-18T09:56:23",
        "errorMessage": "\n              Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-sidebar='sidebar'] a[href='/logistics/my-requests']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\"\n            "
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-003",
        "status": "PASS",
        "durationMs": 6631,
        "executedAt": "2026-12-18T09:56:34",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-004",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-12-18T09:56:42",
        "errorMessage": "\n              Method com.erp.tests.ui.TransportLocationRoleUiTest.transportAloneShowsAndOpensMyRequests() on instance com.erp.tests.ui.TransportLocationRoleUiTest@4293e066 depends on not successfully finished methods \n[com.erp.tests.ui.TransportLocationRoleUiTest.independentTransportRolePersists() on instance com.erp.tests.ui.TransportLocationRoleUiTest@4293e066]\n            "
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-005",
        "status": "SKIPPED",
        "durationMs": 1,
        "executedAt": "2026-12-18T09:56:42",
        "errorMessage": "\n              Method com.erp.tests.ui.TransportLocationRoleUiTest.bothRolesShowIndependentMenus() on instance com.erp.tests.ui.TransportLocationRoleUiTest@4293e066 depends on not successfully finished methods \n[com.erp.tests.ui.TransportLocationRoleUiTest.independentTransportRolePersists() on instance com.erp.tests.ui.TransportLocationRoleUiTest@4293e066]\n            "
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-006",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-12-18T09:56:42",
        "errorMessage": "\n              Method com.erp.tests.ui.TransportLocationRoleUiTest.workspaceSwitchAndRevocationRemainIsolated() on instance com.erp.tests.ui.TransportLocationRoleUiTest@4293e066 depends on not successfully finished methods \n[com.erp.tests.ui.TransportLocationRoleUiTest.independentTransportRolePersists() on instance com.erp.tests.ui.TransportLocationRoleUiTest@4293e066]\n            "
      }
    ]
  },
  "configuration": [
    {
      "method": "globalSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "baseTestClassSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "arrangeRoles",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "rolePage",
      "status": "PASS",
      "error": null
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "rolePage",
      "status": "PASS",
      "error": null
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "rolePage",
      "status": "PASS",
      "error": null
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "cleanupRoles",
      "status": "PASS",
      "error": null
    },
    {
      "method": "classTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "globalTeardown",
      "status": "PASS",
      "error": null
    }
  ],
  "attachments": [
    {
      "name": "Transport role owned manifest",
      "content": "{\"locations\":[19327],\"actor\":\"pending\"}"
    },
    {
      "name": "Transport role owned manifest",
      "content": "{\"locations\":[19327,19328],\"actor\":\"pending\"}"
    },
    {
      "name": "Transport role owned manifest",
      "content": "{\"locations\":[19327,19328,19329],\"actor\":\"pending\"}"
    },
    {
      "name": "Transport role owned manifest",
      "content": "{\"locations\":[19327,19328,19329],\"actor\":\"b1f7fcb1-ced0-4288-956a-eed7cc030e57\"}"
    },
    {
      "name": "Transport role cleanup verified",
      "content": "{\"errors\":[],\"locations\":[19327,19328,19329]}"
    },
    {
      "name": "Transport role location 19329",
      "content": "{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"EQUIPMENT\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":false,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:56:45.665746Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "Transport role location 19328",
      "content": "{\"id\":19328,\"name\":\"tr-role-ef2515fb-home-loc_1797580549115_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19328,\"name\":\"tr-role-ef2515fb-home-loc_1797580549115_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":false,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:56:46.389561Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "Transport role location 19327",
      "content": "{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\",\"alias\":null,\"items\":[],\"parent\":null,\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":false,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:56:48.079332Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "TC-TR-ROLE-UI-001 — independent transport role option",
      "path": "tr-role-dev-20261218-r2/b6b07c05-d952-4bb5-9b4d-382ec951124b-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-001 - failure",
      "path": "tr-role-dev-20261218-r2/607e60d1-0042-416e-9af3-10ba1ef4b8d2-attachment.png"
    },
    {
      "name": "Transport role location 19329",
      "content": "{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"EQUIPMENT\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":true,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:55:49.691170Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "Transport role location 19328",
      "content": "{\"id\":19328,\"name\":\"tr-role-ef2515fb-home-loc_1797580549115_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19328,\"name\":\"tr-role-ef2515fb-home-loc_1797580549115_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":true,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:56:09.447471Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "Transport role location 19329",
      "content": "{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"EQUIPMENT\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":true,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:55:49.691170Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "Transport role location 19329",
      "content": "{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"EQUIPMENT\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":true,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:55:49.691170Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "TC-TR-ROLE-UI-003 — selected location sidebar",
      "path": "tr-role-dev-20261218-r2/416ac014-ec09-4225-be97-deeff79fb7db-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-003 reload — selected location sidebar",
      "path": "tr-role-dev-20261218-r2/a41a2ba3-95e2-49f9-9749-d19bf6329f68-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-003 - final state",
      "path": "tr-role-dev-20261218-r2/50bf5461-0c84-44c6-97ce-3021ea4b7b45-attachment.png"
    },
    {
      "name": "Transport role location 19329",
      "content": "{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"EQUIPMENT\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":true,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:55:49.691170Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "Transport role location 19328",
      "content": "{\"id\":19328,\"name\":\"tr-role-ef2515fb-home-loc_1797580549115_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19328,\"name\":\"tr-role-ef2515fb-home-loc_1797580549115_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":true,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:56:35.496399Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "Transport role location 19329",
      "content": "{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"EQUIPMENT\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":true,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:55:49.691170Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "TC-TR-ROLE-UI-002 — selected location sidebar",
      "path": "tr-role-dev-20261218-r2/9427f820-4814-44f9-ac96-5c701e457baa-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-002 - failure",
      "path": "tr-role-dev-20261218-r2/38840f51-468b-4938-a9e4-7d30c94294e0-attachment.png"
    },
    {
      "name": "Transport role location 19329",
      "content": "{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"EQUIPMENT\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":true,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:55:49.691170Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "Transport role location 19328",
      "content": "{\"id\":19328,\"name\":\"tr-role-ef2515fb-home-loc_1797580549115_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19328,\"name\":\"tr-role-ef2515fb-home-loc_1797580549115_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":true,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:56:24.158245Z\",\"updatedBy\":\"vector\"}"
    },
    {
      "name": "Transport role location 19329",
      "content": "{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":19327,\"name\":\"tr-role-ef2515fb-parent-loc_1797580534992_T1\"},\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"EQUIPMENT\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":19329,\"name\":\"tr-role-ef2515fb-control-loc_1797580549666_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":true,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-18T07:55:49.691170Z\",\"updatedBy\":\"vector\"}"
    }
  ]
}
```
