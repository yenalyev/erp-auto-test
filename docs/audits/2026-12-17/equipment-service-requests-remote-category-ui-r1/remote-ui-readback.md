# Verification evidence

```json
{
  "serviceId": 18120,
  "categoryId": 3,
  "categoryList": {
    "categories": [
      {
        "id": 3,
        "name": "eqqty-d41dc6e5-remote-ui-classification",
        "equipmentCount": 0,
        "createdAt": "2026-12-17T10:16:09.824250Z"
      }
    ],
    "withoutCategory": 2
  },
  "before": {
    "4098": {
      "id": 4098,
      "name": "eqqty-d41dc6e5-remote-ui-category",
      "modelId": 2226,
      "modelName": "eqqty-d41dc6e5-remote-ui-category",
      "kind": "UNIT",
      "inventoryNumber": "EQ-2026-2427",
      "serialNumber": null,
      "imagePath": null,
      "category": {
        "id": 663,
        "name": "eqqty-d41dc6e5"
      },
      "status": "AVAILABLE",
      "state": "ISSUED",
      "provider": "GOVERNMENT",
      "storage": {
        "id": 18117,
        "name": "eqqty-d41dc6e5-target-loc_1797502536317_T1"
      },
      "route": null,
      "service": {
        "id": 18120,
        "name": "eqqty-d41dc6e5-service-A-loc_1797502538001_T1"
      },
      "serviceCategory": null,
      "currentAssignee": null,
      "responsiblePerson": null,
      "nonSeries": false,
      "kitId": null,
      "kit": null,
      "hasKitDebt": false,
      "kitDebtId": null,
      "parameters": {},
      "description": "eqqty-d41dc6e5 description",
      "assignments": []
    },
    "4099": {
      "id": 4099,
      "name": "eqqty-d41dc6e5-own-ui-category",
      "modelId": 2227,
      "modelName": "eqqty-d41dc6e5-own-ui-category",
      "kind": "UNIT",
      "inventoryNumber": "EQ-2026-2428",
      "serialNumber": null,
      "imagePath": null,
      "category": {
        "id": 663,
        "name": "eqqty-d41dc6e5"
      },
      "status": "AVAILABLE",
      "state": "IN_STOCK",
      "provider": "GOVERNMENT",
      "storage": {
        "id": 18120,
        "name": "eqqty-d41dc6e5-service-A-loc_1797502538001_T1"
      },
      "route": null,
      "service": {
        "id": 18120,
        "name": "eqqty-d41dc6e5-service-A-loc_1797502538001_T1"
      },
      "serviceCategory": null,
      "currentAssignee": null,
      "responsiblePerson": null,
      "nonSeries": false,
      "kitId": null,
      "kit": null,
      "hasKitDebt": false,
      "kitDebtId": null,
      "parameters": {},
      "description": "eqqty-d41dc6e5 description",
      "assignments": []
    }
  },
  "ui": {
    "remoteVisible": false,
    "ownVisible": true,
    "linkedListUrl": "https://dev.cukerochka.sbs/equipment?serviceCategory=none",
    "remoteDetailEditVisible": false
  },
  "remoteId": 4098,
  "ownId": 4099,
  "physicalLocationId": 18117,
  "uiRequests": [
    {
      "url": "https://dev.cukerochka.sbs/server/api/v1/equipment/grouped?page=0&size=100&name=&states=IN_STOCK&states=ISSUED&states=ASSIGNED&states=IN_REPAIR&states=IN_MODIFICATION&storageIds=18120&nonSeries=false&serviceId=18120&serviceCategoryNotSet=true&sort=name%2CASC%2Cignorecase",
      "body": "",
      "method": "GET"
    }
  ],
  "afterBeforeAssignment": {
    "4098": {
      "id": 4098,
      "name": "eqqty-d41dc6e5-remote-ui-category",
      "modelId": 2226,
      "modelName": "eqqty-d41dc6e5-remote-ui-category",
      "kind": "UNIT",
      "inventoryNumber": "EQ-2026-2427",
      "serialNumber": null,
      "imagePath": null,
      "category": {
        "id": 663,
        "name": "eqqty-d41dc6e5"
      },
      "status": "AVAILABLE",
      "state": "ISSUED",
      "provider": "GOVERNMENT",
      "storage": {
        "id": 18117,
        "name": "eqqty-d41dc6e5-target-loc_1797502536317_T1"
      },
      "route": null,
      "service": {
        "id": 18120,
        "name": "eqqty-d41dc6e5-service-A-loc_1797502538001_T1"
      },
      "serviceCategory": null,
      "currentAssignee": null,
      "responsiblePerson": null,
      "nonSeries": false,
      "kitId": null,
      "kit": null,
      "hasKitDebt": false,
      "kitDebtId": null,
      "parameters": {},
      "description": "eqqty-d41dc6e5 description",
      "assignments": []
    },
    "4099": {
      "id": 4099,
      "name": "eqqty-d41dc6e5-own-ui-category",
      "modelId": 2227,
      "modelName": "eqqty-d41dc6e5-own-ui-category",
      "kind": "UNIT",
      "inventoryNumber": "EQ-2026-2428",
      "serialNumber": null,
      "imagePath": null,
      "category": {
        "id": 663,
        "name": "eqqty-d41dc6e5"
      },
      "status": "AVAILABLE",
      "state": "IN_STOCK",
      "provider": "GOVERNMENT",
      "storage": {
        "id": 18120,
        "name": "eqqty-d41dc6e5-service-A-loc_1797502538001_T1"
      },
      "route": null,
      "service": {
        "id": 18120,
        "name": "eqqty-d41dc6e5-service-A-loc_1797502538001_T1"
      },
      "serviceCategory": null,
      "currentAssignee": null,
      "responsiblePerson": null,
      "nonSeries": false,
      "kitId": null,
      "kit": null,
      "hasKitDebt": false,
      "kitDebtId": null,
      "parameters": {},
      "description": "eqqty-d41dc6e5 description",
      "assignments": []
    }
  }
}
```
