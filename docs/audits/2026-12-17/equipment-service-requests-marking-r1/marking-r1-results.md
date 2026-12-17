# Execution evidence

```json
{
  "label": "marking-r1",
  "source": "target\\equipment-service-requests-marking-r1",
  "totals": {
    "ignored": "0",
    "total": "3",
    "passed": "2",
    "failed": "1",
    "skipped": "0"
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "name": "globalTeardown",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-UI-015",
      "status": "FAIL",
      "durationMs": 61470,
      "executedAt": "2026-12-17T11:58:09",
      "errorMessage": "ПОМИЛКА ТЕСТОВОГО HELPER, не продуктовий блокер: EquipmentListPage чекав співробітників у combobox nth(1), але на просторі служби це категорія служби. Майно було завантажене. Helper виправлено; повтор — marking-r2.\nTimeout 30000ms exceeded",
      "name": "[TC-EQU-SREQ-UI-015] acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker",
      "allureStatus": "broken",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-015 - failure",
          "path": "screenshots/marking-r1/df07fe5e-190d-4ffb-aa6b-7d80bc58e9e2-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Edit service",
          "content": "{\"id\":4086,\"name\":\"eqqty-a052e05b-own-category\",\"modelId\":2214,\"modelName\":\"eqqty-a052e05b-own-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2415\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":655,\"name\":\"eqqty-a052e05b\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18076,\"name\":\"eqqty-a052e05b-service-A-loc_1797501426778_T1\"},\"route\":null,\"service\":{\"id\":18076,\"name\":\"eqqty-a052e05b-service-A-loc_1797501426778_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a052e05b description\",\"assignments\":[]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":69,\"equipment\":{\"id\":4084,\"name\":\"eqqty-a052e05b-mark-request\",\"inventoryNumber\":\"EQ-2026-2413\",\"kind\":\"UNIT\",\"category\":{\"id\":655,\"name\":\"eqqty-a052e05b\"}},\"storage\":{\"id\":18073,\"name\":\"eqqty-a052e05b-target-loc_1797501425301_T1\"},\"service\":{\"id\":18076,\"name\":\"eqqty-a052e05b-service-A-loc_1797501426778_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-a052e05b\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T09:57:15.171641521Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":true,\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"actorId\":\"f9691118-b6f1-4133-8ef3-d3befe1c99f4\",\"locationId\":18076}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":false,\"effective\":{\"equipment.update\":false},\"actorId\":\"f9691118-b6f1-4133-8ef3-d3befe1c99f4\",\"locationId\":18073}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":false,\"effective\":{\"equipment.update\":false},\"actorId\":\"f9691118-b6f1-4133-8ef3-d3befe1c99f4\",\"locationId\":18074}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-003",
      "status": "PASS",
      "durationMs": 21807,
      "executedAt": "2026-12-17T11:58:55",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-003] freeEquipmentHideRestoreAndClaimThroughUi",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-003 — private not mine",
          "path": "screenshots/marking-r1/1899d763-8753-40b5-8c35-28ea7bf3c094-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-003 — claim confirmation",
          "path": "screenshots/marking-r1/cdf4282a-3dbb-46c9-9a3c-77c50de45c30-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-003 - final state",
          "path": "screenshots/marking-r1/3df35ea7-bf01-4cf4-91a9-70b7119f4367-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-004",
      "status": "PASS",
      "durationMs": 9241,
      "executedAt": "2026-12-17T11:59:22",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-004] previousRejectionWarningDoesNotBlockResend",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-004 — previous rejection warning permits resend",
          "path": "screenshots/marking-r1/fcce9f18-a1a5-4162-b9e4-c642ea2e202d-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-004 - final state",
          "path": "screenshots/marking-r1/2fec3a3a-6875-45a1-9940-1a75d784b874-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":70,\"equipment\":{\"id\":4090,\"name\":\"eqqty-e454a38c-warnings\",\"inventoryNumber\":\"EQ-2026-2419\",\"kind\":\"UNIT\",\"category\":{\"id\":658,\"name\":\"eqqty-e454a38c\"}},\"storage\":{\"id\":18085,\"name\":\"eqqty-e454a38c-target-loc_1797501550911_T1\"},\"service\":{\"id\":18088,\"name\":\"eqqty-e454a38c-service-A-loc_1797501552352_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-e454a38c\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T09:59:14.333754717Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":70,\"equipment\":{\"id\":4090,\"name\":\"eqqty-e454a38c-warnings\",\"inventoryNumber\":\"EQ-2026-2419\",\"kind\":\"UNIT\",\"category\":{\"id\":658,\"name\":\"eqqty-e454a38c\"}},\"storage\":{\"id\":18085,\"name\":\"eqqty-e454a38c-target-loc_1797501550911_T1\"},\"service\":{\"id\":18088,\"name\":\"eqqty-e454a38c-service-A-loc_1797501552352_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-e454a38c\",\"reason\":\"not our responsibility\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T09:59:14.333755Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-17T09:59:15.002899809Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18082, 18083], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-8247775d, locations=[18078, 18079, 18080, 18081], deleted equipment=[4088, 4089], retained retired history=[], errors=0"
    },
    {
      "name": "Service category cleanup",
      "content": "service=18076, own categories deleted=0, readback empty=true"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[69], services=[18076, 18077], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-a052e05b, locations=[18072, 18073, 18074, 18075], deleted equipment=[4087, 4084, 4085], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[70, 71], services=[18088, 18089], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-e454a38c, locations=[18084, 18085, 18086, 18087], deleted equipment=[4090], retained retired history=[], errors=0"
    }
  ]
}
```
