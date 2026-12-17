# transport-requests-dev-r6 — фактичні результати

```json
{
  "run": "transport-requests-dev-r6",
  "summary": {
    "ignored": "0",
    "total": "2",
    "passed": "1",
    "failed": "1",
    "skipped": "0"
  },
  "tests": [
    {
      "method": "declineReasonVisibleAndCancellationRequiresConfirmation",
      "status": "PASS",
      "durationMs": 20684,
      "error": ""
    },
    {
      "method": "concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
      "status": "FAIL",
      "durationMs": 6363,
      "error": "[Both independent valid submissions must succeed and reuse one address] \nExpecting actual:\n  [500, 200]\nto contain exactly (and in same order):\n  [200, 200]\nbut some elements were not found:\n  [200]\nand others were not expected:\n  [500]"
    }
  ],
  "configuration": [
    {
      "method": "arrangeTransportUi",
      "status": "PASS",
      "durationMs": 9424,
      "error": ""
    },
    {
      "method": "cleanupTransportUi",
      "status": "PASS",
      "durationMs": 11846,
      "error": ""
    },
    {
      "method": "arrangeTransport",
      "status": "PASS",
      "durationMs": 28267,
      "error": ""
    },
    {
      "method": "cleanupTransport",
      "status": "PASS",
      "durationMs": 14482,
      "error": ""
    }
  ],
  "allure": [
    {
      "case": "TC-TR-UI-007",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-API-009",
      "status": "failed",
      "message": "[Both independent valid submissions must succeed and reuse one address] \r\nExpecting actual:\r\n  [500, 200]\r\nto contain exactly (and in same order):\r\n  [200, 200]\r\nbut some elements were not found:\r\n  [200]\r\nand others were not expected:\r\n  [500]\r\n"
    }
  ],
  "fixtures": [
    {
      "name": "Fixture identifiers",
      "content": "{marker=transport-5821dff8-b, resource=18717, locations=[18597, 18598, 18599, 18600]}"
    },
    {
      "name": "Fixture identifiers",
      "content": "{marker=transport-498ed6f1-5, resource=18716, locations=[18592, 18593, 18594, 18595]}"
    }
  ],
  "businessEvidence": [
    {
      "case": "TC-TR-UI-007",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":51,\"number\":\"ТР-0051\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18597,\"from\":{\"name\":\"000-transport-5821dff8-b-from-loc_1797508008973_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18598,\"to\":{\"name\":\"000-transport-5821dff8-b-to-loc_1797508009487_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":60,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-5821dff8-b_1797508011771_T1\",\"resourceId\":18717,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-5821dff8-b\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:46:57.516028421Z\"}"
    },
    {
      "case": "TC-TR-UI-007",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":52,\"number\":\"ТР-0052\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18597,\"from\":{\"name\":\"000-transport-5821dff8-b-from-loc_1797508008973_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18598,\"to\":{\"name\":\"000-transport-5821dff8-b-to-loc_1797508009487_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":61,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-5821dff8-b_1797508011771_T1\",\"resourceId\":18717,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-5821dff8-b\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:47:04.676542796Z\"}"
    },
    {
      "case": "TC-TR-UI-007",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":53,\"number\":\"ТР-0053\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18597,\"from\":{\"name\":\"000-transport-5821dff8-b-from-loc_1797508008973_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18598,\"to\":{\"name\":\"000-transport-5821dff8-b-to-loc_1797508009487_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":62,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-5821dff8-b_1797508011771_T1\",\"resourceId\":18717,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-5821dff8-b\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:47:09.569941430Z\"}"
    },
    {
      "case": "TC-TR-API-009",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":50,\"number\":\"ТР-0050\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18596,\"from\":{\"name\":\"transport-498ed6f1-5-race-address-loc_1797507989041_T1\",\"address\":\"transport-498ed6f1-5 shared race address\",\"addressId\":10},\"toStorageId\":18593,\"to\":{\"name\":\"000-transport-498ed6f1-5-to-loc_1797507976451_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":59,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-498ed6f1-5_1797507979080_T1\",\"resourceId\":18716,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-498ed6f1-5\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:46:29.293138303Z\"}"
    },
    {
      "case": "TC-TR-API-009",
      "name": "LOGISTICS_CREATE HTTP 500",
      "content": "Something went wrong"
    },
    {
      "case": "TC-TR-API-009",
      "name": "Compatible create HTTP intervals and outcomes",
      "content": "[{body=Something went wrong, status=500, end=476171565319700, start=476171146906600}, {body={\"id\":50,\"number\":\"ТР-0050\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18596,\"from\":{\"name\":\"transport-498ed6f1-5-race-address-loc_1797507989041_T1\",\"address\":\"transport-498ed6f1-5 shared race address\",\"addressId\":10},\"toStorageId\":18593,\"to\":{\"name\":\"000-transport-498ed6f1-5-to-loc_1797507976451_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":59,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-498ed6f1-5_1797507979080_T1\",\"resourceId\":18716,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-498ed6f1-5\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:46:29.293138303Z\"}, status=200, end=476171559033500, start=476171146872500}]"
    },
    {
      "case": "TC-TR-API-009",
      "name": "Concurrent create persisted state",
      "content": "[{id=50, number=ТР-0050, status=NEW, version=0, fromStorageId=18596, from={name=transport-498ed6f1-5-race-address-loc_1797507989041_T1, address=transport-498ed6f1-5 shared race address, addressId=10}, toStorageId=18593, to={name=000-transport-498ed6f1-5-to-loc_1797507976451_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=59, position=1, cargoType=PALLET, name=transport-498ed6f1-5_1797507979080_T1, resourceId=18716, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-498ed6f1-5, declineReason=null, decidedBy=null, decidedAt=null, createdBy=vector, createdAt=2026-12-17T11:46:29.293138Z}]"
    }
  ],
  "cleanupReadback": [
    {
      "name": "Cleanup request 51",
      "content": "{id=51, number=ТР-0051, status=DECLINED, version=1, fromStorageId=18597, from={name=000-transport-5821dff8-b-from-loc_1797508008973_T1, address=null, addressId=null}, toStorageId=18598, to={name=000-transport-5821dff8-b-to-loc_1797508009487_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=60, position=1, cargoType=PALLET, name=transport-5821dff8-b_1797508011771_T1, resourceId=18717, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-5821dff8-b, declineReason=transport-5821dff8-b declined reason, decidedBy=vector, decidedAt=2026-12-17T11:47:02.241441Z, createdBy=vector, createdAt=2026-12-17T11:46:57.516028Z}"
    },
    {
      "name": "Cleanup request 52",
      "content": "{id=52, number=ТР-0052, status=CANCELLED, version=1, fromStorageId=18597, from={name=000-transport-5821dff8-b-from-loc_1797508008973_T1, address=null, addressId=null}, toStorageId=18598, to={name=000-transport-5821dff8-b-to-loc_1797508009487_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=61, position=1, cargoType=PALLET, name=transport-5821dff8-b_1797508011771_T1, resourceId=18717, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-5821dff8-b, declineReason=null, decidedBy=null, decidedAt=null, createdBy=vector, createdAt=2026-12-17T11:47:04.676543Z}"
    },
    {
      "name": "Cleanup request 53",
      "content": "{id=53, number=ТР-0053, status=CANCELLED, version=2, fromStorageId=18597, from={name=000-transport-5821dff8-b-from-loc_1797508008973_T1, address=null, addressId=null}, toStorageId=18598, to={name=000-transport-5821dff8-b-to-loc_1797508009487_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=62, position=1, cargoType=PALLET, name=transport-5821dff8-b_1797508011771_T1, resourceId=18717, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-5821dff8-b, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:47:19.559497Z, createdBy=vector, createdAt=2026-12-17T11:47:09.569941Z}"
    },
    {
      "name": "Cleanup resource 18717",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18597",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18598",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18599",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18600",
      "content": "active=false"
    },
    {
      "name": "Cleanup request 50",
      "content": "{id=50, number=ТР-0050, status=CANCELLED, version=2, fromStorageId=18596, from={name=transport-498ed6f1-5-race-address-loc_1797507989041_T1, address=transport-498ed6f1-5 shared race address, addressId=10}, toStorageId=18593, to={name=000-transport-498ed6f1-5-to-loc_1797507976451_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=59, position=1, cargoType=PALLET, name=transport-498ed6f1-5_1797507979080_T1, resourceId=18716, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-498ed6f1-5, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:46:34.093156Z, createdBy=vector, createdAt=2026-12-17T11:46:29.293138Z}"
    },
    {
      "name": "Cleanup resource 18716",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18592",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18593",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18594",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18595",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18596",
      "content": "active=false"
    }
  ],
  "screenshots": [
    {
      "case": "TC-TR-UI-007",
      "label": "TC-TR-UI-007 — keeper sees decline reason",
      "path": "transport-requests-dev-r6/8d4b3d9f-e924-441e-b03e-4c15354b80f5-attachment.png"
    },
    {
      "case": "TC-TR-UI-007",
      "label": "TC-TR-UI-007 — cancellation confirmation",
      "path": "transport-requests-dev-r6/dc63f9d9-78eb-4de1-97d8-e6db504c6729-attachment.png"
    },
    {
      "case": "TC-TR-UI-007",
      "label": "TC-TR-UI-007 — non-new edit route blocked",
      "path": "transport-requests-dev-r6/5e9a2db3-104e-4115-91ef-191843d2ee6d-attachment.png"
    },
    {
      "case": "TC-TR-UI-007",
      "label": "TC-TR-UI-007 - final state",
      "path": "transport-requests-dev-r6/50750e6c-26a8-4e1a-809d-678ee01e1500-attachment.png"
    }
  ]
}
```

## Скриншоти

- TC-TR-UI-007 — [TC-TR-UI-007 — keeper sees decline reason](transport-requests-dev-r6/8d4b3d9f-e924-441e-b03e-4c15354b80f5-attachment.png)
- TC-TR-UI-007 — [TC-TR-UI-007 — cancellation confirmation](transport-requests-dev-r6/dc63f9d9-78eb-4de1-97d8-e6db504c6729-attachment.png)
- TC-TR-UI-007 — [TC-TR-UI-007 — non-new edit route blocked](transport-requests-dev-r6/5e9a2db3-104e-4115-91ef-191843d2ee6d-attachment.png)
- TC-TR-UI-007 — [TC-TR-UI-007 - final state](transport-requests-dev-r6/50750e6c-26a8-4e1a-809d-678ee01e1500-attachment.png)
