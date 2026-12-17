# Execution evidence

```json
{
  "label": "r5",
  "source": "target\\equipment-service-requests-r5",
  "totals": {
    "ignored": "0",
    "total": "3",
    "passed": "1",
    "failed": "2",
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
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "globalTeardown",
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
      "testCaseId": "TC-EQU-SREQ-API-012",
      "status": "PASS",
      "durationMs": 9698,
      "executedAt": "2026-12-16T15:25:11",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-012] markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Service overview",
          "content": "{\"service\":{\"id\":17721,\"name\":\"eqqty-6ac219b1-service-A-loc_1797427500952_T1\"},\"categories\":[\"eqqty-6ac219b1\"],\"total\":{\"assets\":2,\"kits\":0,\"units\":2},\"inStock\":0,\"inRepair\":0,\"issued\":{\"count\":2,\"locations\":2,\"responsibles\":0},\"incompleteKits\":0,\"needsAttention\":0,\"locations\":[{\"storage\":{\"id\":17719,\"name\":\"eqqty-6ac219b1-control-loc_1797427499590_T1\"},\"count\":1},{\"storage\":{\"id\":17718,\"name\":\"eqqty-6ac219b1-target-loc_1797427499028_T1\"},\"count\":1}]}"
        },
        {
          "name": "Service assets by location",
          "content": "{\"content\":[{\"id\":3939,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2286\",\"serialNumber\":null,\"name\":\"eqqty-6ac219b1-dashboard-a\",\"category\":{\"id\":593,\"name\":\"eqqty-6ac219b1\"},\"storage\":{\"id\":17718,\"name\":\"eqqty-6ac219b1-target-loc_1797427499028_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
        },
        {
          "name": "Service assets by location",
          "content": "{\"content\":[{\"id\":3940,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2287\",\"serialNumber\":null,\"name\":\"eqqty-6ac219b1-dashboard-b\",\"category\":{\"id\":593,\"name\":\"eqqty-6ac219b1\"},\"storage\":{\"id\":17719,\"name\":\"eqqty-6ac219b1-control-loc_1797427499590_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-014",
      "status": "FAIL",
      "durationMs": 5241,
      "executedAt": "2026-12-16T15:25:33",
      "errorMessage": "\r\nexpected: \"REJECTED\"\r\n but was: \"SUPERSEDED\"",
      "name": "[TC-EQU-SREQ-API-014] otherServiceClaimRejectsPendingRequestWithoutServiceReason",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Request after another service claim",
          "content": "{id=30, equipment={id=3943, name=eqqty-9d657ab8-taken-by-other, inventoryNumber=EQ-2026-2290, kind=UNIT, category={id=595, name=eqqty-9d657ab8}}, storage={id=17728, name=eqqty-9d657ab8-target-loc_1797427526194_T1}, service={id=17731, name=eqqty-9d657ab8-service-A-loc_1797427527354_T1}, status=SUPERSEDED, comment=eqqty-9d657ab8, reason=null, createdBy=vector, createdAt=2026-12-16T13:25:29.901795Z, decidedBy=vector, decidedAt=2026-12-16T13:25:31.852670Z, version=1, canCancel=false, canDecide=false}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":30,\"equipment\":{\"id\":3943,\"name\":\"eqqty-9d657ab8-taken-by-other\",\"inventoryNumber\":\"EQ-2026-2290\",\"kind\":\"UNIT\",\"category\":{\"id\":595,\"name\":\"eqqty-9d657ab8\"}},\"storage\":{\"id\":17728,\"name\":\"eqqty-9d657ab8-target-loc_1797427526194_T1\"},\"service\":{\"id\":17731,\"name\":\"eqqty-9d657ab8-service-A-loc_1797427527354_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-9d657ab8\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:25:29.901795471Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":31,\"equipment\":{\"id\":3944,\"name\":\"eqqty-9d657ab8-taken-by-other\",\"inventoryNumber\":\"EQ-2026-2291\",\"kind\":\"UNIT\",\"category\":{\"id\":595,\"name\":\"eqqty-9d657ab8\"}},\"storage\":{\"id\":17728,\"name\":\"eqqty-9d657ab8-target-loc_1797427526194_T1\"},\"service\":{\"id\":17731,\"name\":\"eqqty-9d657ab8-service-A-loc_1797427527354_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-9d657ab8\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:25:30.380572242Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":\"items\",\"messages\":[\"Майно «eqqty-9d657ab8-taken-by-other (EQ-2026-2290)» вже позначене іншою службою.\"]}]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-005",
      "status": "FAIL",
      "durationMs": 13896,
      "executedAt": "2026-12-16T15:26:01",
      "errorMessage": "Locator expected to contain text: Локація скасувала цей запит.\nReceived: Запит №32СкасованоЗапит на закріплення майна за службоюМайноeqqty-95fdc727-cancel-ui · EQ-2026-2293Категоріяeqqty-95fdc727Локаціяeqqty-95fdc727-target-loc_1797427545481_T1Службаeqqty-95fdc727-service-A-loc_1797427546844_T1Надісланоvector, 16.12.2026 15:25:49Коментарeqqty-95fdc727Закритоvector, 16.12.2026 15:25:53ОбговоренняКоментарів ще немає.НадіслатиClose\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-request-dialog\\\"]\")\n    9 × locator resolved to <div role=\"dialog\" tabindex=\"-1\" id=\"radix-_r_1l_\" data-state=\"open\" aria-labelledby=\"radix-_r_1m_\" aria-describedby=\"radix-_r_1n_\" data-testid=\"service-request-dialog\" class=\"fixed left-[50%] top-[50%] z-50 grid w-full translate-x-[-50%] translate-y-[-50%] gap-4 border bg-background p-6 shadow-lg duration-200 data-[state=open]:animate-in data-[state=closed]:animate-out data-[state=closed]:fade-out-0 data-[state=open]:fade-in-0 data-[state=closed]:zoom-out-95 data-[state=open]:zoom-in-95 data-[stat…>…</div>\n      - unexpected value \"Запит №32СкасованоЗапит на закріплення майна за службоюМайноeqqty-95fdc727-cancel-ui · EQ-2026-2293Категоріяeqqty-95fdc727Локаціяeqqty-95fdc727-target-loc_1797427545481_T1Службаeqqty-95fdc727-service-A-loc_1797427546844_T1Надісланоvector, 16.12.2026 15:25:49Коментарeqqty-95fdc727Закритоvector, 16.12.2026 15:25:53ОбговоренняКоментарів ще немає.НадіслатиClose\"",
      "name": "[TC-EQU-SREQ-UI-005] cancelledRequestIsReadOnlyWithExplanation",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-005 — cancelled request read only",
          "path": "screenshots/r5/f6c3474c-e858-4afe-8de0-6e350455bfbf-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-005 - failure",
          "path": "screenshots/r5/18e0df77-19c3-47d5-862f-2c02d81894dd-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":32,\"equipment\":{\"id\":3946,\"name\":\"eqqty-95fdc727-cancel-ui\",\"inventoryNumber\":\"EQ-2026-2293\",\"kind\":\"UNIT\",\"category\":{\"id\":597,\"name\":\"eqqty-95fdc727\"}},\"storage\":{\"id\":17738,\"name\":\"eqqty-95fdc727-target-loc_1797427545481_T1\"},\"service\":{\"id\":17741,\"name\":\"eqqty-95fdc727-service-A-loc_1797427546844_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-95fdc727\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:25:49.791892795Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[32], services=[17741, 17742], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-95fdc727, locations=[17736, 17738, 17739, 17740], deleted equipment=[3946], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[30, 31], services=[17731, 17732], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-9d657ab8, locations=[17727, 17728, 17729, 17730], deleted equipment=[3943, 3944], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17721, 17722], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-6ac219b1, locations=[17714, 17718, 17719, 17720], deleted equipment=[3939, 3941, 3940], errors=0"
    }
  ]
}
```
