# Execution evidence — inventory-sorting-dev-20261215-r1

TestNG: total=4, passed=4, failed=0, skipped=0.

| Method | Configuration | Status | Duration ms |
|---|---|---|---|
| globalSetup | true | PASS | 8441 |
| baseTestClassSetup | true | PASS | 93 |
| prepareSorting | true | PASS | 40225 |
| testSetup | true | PASS | 221 |
| defaultResourceAscending | false | PASS | 10129 |
| uiTestTeardown | true | PASS | 21 |
| testTeardown | true | PASS | 8 |
| testSetup | true | PASS | 242 |
| firstTotalClickDescending | false | PASS | 14899 |
| uiTestTeardown | true | PASS | 10 |
| testTeardown | true | PASS | 3 |
| testSetup | true | PASS | 145 |
| resourceBothDirections | false | PASS | 12183 |
| uiTestTeardown | true | PASS | 13 |
| testTeardown | true | PASS | 2 |
| testSetup | true | PASS | 257 |
| totalBothDirectionsAndSearch | false | PASS | 18043 |
| uiTestTeardown | true | PASS | 14 |
| testTeardown | true | PASS | 6 |
| cleanupSorting | true | PASS | 33020 |
| classTeardown | true | PASS | 13 |
| globalTeardown | true | PASS | 643 |

## [TC-INV-SORT-UI-003] firstTotalClickDescending — passed


![TC-INV-SORT-UI-003 — first Total click](inventory-sorting-dev-20261215-r1/ade2e9fd-c060-4dd5-beec-c8d18929952e-attachment.png)


![TC-INV-SORT-UI-003 - final state](inventory-sorting-dev-20261215-r1/3f8617c6-c975-45eb-aac4-786165044569-attachment.png)


### Sort request and response

```json
{
  "url": "https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=16730&searchTerm=&page=0&size=100&sort=total%2Cdesc&showZeroStock=false",
  "status": 200,
  "body": {
    "content": [
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18134,
          "imagePath": null,
          "name": "M-sort-61a25434-_1797342608302_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 100.0,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18135,
          "imagePath": null,
          "name": "Z-sort-61a25434-_1797342609252_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 10.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18137,
          "imagePath": null,
          "name": "N-sort-61a25434-_1797342617284_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 4.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18133,
          "imagePath": null,
          "name": "A-sort-61a25434-_1797342606509_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 2.5,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18138,
          "imagePath": null,
          "name": "B-sort-61a25434-_1797342618801_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18136,
          "imagePath": null,
          "name": "Y-sort-61a25434-_1797342610906_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      }
    ],
    "page": {
      "size": 100,
      "number": 0,
      "totalElements": 6,
      "totalPages": 1
    }
  }
}
```


## [TC-INV-SORT-UI-002] resourceBothDirections — passed


![TC-INV-SORT-UI-002 — Resource ASC ignores alert priority](inventory-sorting-dev-20261215-r1/1c25e592-4499-4cb1-b4eb-69fb1e79195a-attachment.png)


![TC-INV-SORT-UI-002 — Resource DESC ignores alert priority](inventory-sorting-dev-20261215-r1/7828a508-240d-4317-b011-5f1b74c336a5-attachment.png)


![TC-INV-SORT-UI-002 - final state](inventory-sorting-dev-20261215-r1/33d09aaf-f92c-4c47-bdf6-bf44c7b56a68-attachment.png)


### Sort request and response

```json
{
  "url": "https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=16730&searchTerm=&page=0&size=100&sort=name%2Casc&showZeroStock=false",
  "status": 200,
  "body": {
    "content": [
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18133,
          "imagePath": null,
          "name": "A-sort-61a25434-_1797342606509_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 2.5,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18138,
          "imagePath": null,
          "name": "B-sort-61a25434-_1797342618801_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18134,
          "imagePath": null,
          "name": "M-sort-61a25434-_1797342608302_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 100.0,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18137,
          "imagePath": null,
          "name": "N-sort-61a25434-_1797342617284_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 4.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18136,
          "imagePath": null,
          "name": "Y-sort-61a25434-_1797342610906_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18135,
          "imagePath": null,
          "name": "Z-sort-61a25434-_1797342609252_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 10.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      }
    ],
    "page": {
      "size": 100,
      "number": 0,
      "totalElements": 6,
      "totalPages": 1
    }
  }
}
```


### Sort request and response

```json
{
  "url": "https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=16730&searchTerm=&page=0&size=100&sort=name%2Cdesc&showZeroStock=false",
  "status": 200,
  "body": {
    "content": [
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18135,
          "imagePath": null,
          "name": "Z-sort-61a25434-_1797342609252_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 10.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18136,
          "imagePath": null,
          "name": "Y-sort-61a25434-_1797342610906_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18137,
          "imagePath": null,
          "name": "N-sort-61a25434-_1797342617284_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 4.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18134,
          "imagePath": null,
          "name": "M-sort-61a25434-_1797342608302_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 100.0,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18138,
          "imagePath": null,
          "name": "B-sort-61a25434-_1797342618801_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18133,
          "imagePath": null,
          "name": "A-sort-61a25434-_1797342606509_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 2.5,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      }
    ],
    "page": {
      "size": 100,
      "number": 0,
      "totalElements": 6,
      "totalPages": 1
    }
  }
}
```


## [TC-INV-SORT-UI-001] defaultResourceAscending — passed


![TC-INV-SORT-UI-001 — default zero/low alerts and A-Z within groups](inventory-sorting-dev-20261215-r1/a3925124-68f1-4835-a845-52087e94c2da-attachment.png)


![TC-INV-SORT-UI-001 - final state](inventory-sorting-dev-20261215-r1/a1de8698-0088-4051-bcce-6ebc756fac40-attachment.png)


## [TC-INV-SORT-UI-004] totalBothDirectionsAndSearch — passed


![TC-INV-SORT-UI-004 — numeric ASC ignores alert priority](inventory-sorting-dev-20261215-r1/d1a60ef2-ea54-413b-af58-201fcb486a31-attachment.png)


![TC-INV-SORT-UI-004 — numeric DESC ignores alert priority](inventory-sorting-dev-20261215-r1/505f4a25-602a-4967-be3a-e55d89812eb7-attachment.png)


![TC-INV-SORT-UI-004 — search preserves matching resource](inventory-sorting-dev-20261215-r1/81b955c3-b445-43c2-8d15-8da90c155ade-attachment.png)


![TC-INV-SORT-UI-004 — clearing search preserves DESC](inventory-sorting-dev-20261215-r1/8efd7619-5193-4d2a-8ea2-69aca32a9ba0-attachment.png)


![TC-INV-SORT-UI-004 - final state](inventory-sorting-dev-20261215-r1/b2061d1a-c943-4008-979b-2fd9a6b7ec60-attachment.png)


### Sort request and response

```json
{
  "url": "https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=16730&searchTerm=&page=0&size=100&sort=total%2Cdesc&showZeroStock=false",
  "status": 200,
  "body": {
    "content": [
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18134,
          "imagePath": null,
          "name": "M-sort-61a25434-_1797342608302_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 100.0,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18135,
          "imagePath": null,
          "name": "Z-sort-61a25434-_1797342609252_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 10.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18137,
          "imagePath": null,
          "name": "N-sort-61a25434-_1797342617284_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 4.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18133,
          "imagePath": null,
          "name": "A-sort-61a25434-_1797342606509_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 2.5,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18138,
          "imagePath": null,
          "name": "B-sort-61a25434-_1797342618801_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18136,
          "imagePath": null,
          "name": "Y-sort-61a25434-_1797342610906_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      }
    ],
    "page": {
      "size": 100,
      "number": 0,
      "totalElements": 6,
      "totalPages": 1
    }
  }
}
```


### Sort request and response

```json
{
  "url": "https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=16730&searchTerm=&page=0&size=100&sort=total%2Casc&showZeroStock=false",
  "status": 200,
  "body": {
    "content": [
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18138,
          "imagePath": null,
          "name": "B-sort-61a25434-_1797342618801_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18136,
          "imagePath": null,
          "name": "Y-sort-61a25434-_1797342610906_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18133,
          "imagePath": null,
          "name": "A-sort-61a25434-_1797342606509_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 2.5,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18137,
          "imagePath": null,
          "name": "N-sort-61a25434-_1797342617284_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 4.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18135,
          "imagePath": null,
          "name": "Z-sort-61a25434-_1797342609252_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 10.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18134,
          "imagePath": null,
          "name": "M-sort-61a25434-_1797342608302_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 100.0,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      }
    ],
    "page": {
      "size": 100,
      "number": 0,
      "totalElements": 6,
      "totalPages": 1
    }
  }
}
```


### Sort request and response

```json
{
  "url": "https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=16730&searchTerm=&page=0&size=100&showZeroStock=false",
  "status": 200,
  "body": {
    "content": [
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18138,
          "imagePath": null,
          "name": "B-sort-61a25434-_1797342618801_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18136,
          "imagePath": null,
          "name": "Y-sort-61a25434-_1797342610906_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18137,
          "imagePath": null,
          "name": "N-sort-61a25434-_1797342617284_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 4.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18135,
          "imagePath": null,
          "name": "Z-sort-61a25434-_1797342609252_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 10.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18133,
          "imagePath": null,
          "name": "A-sort-61a25434-_1797342606509_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 2.5,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18134,
          "imagePath": null,
          "name": "M-sort-61a25434-_1797342608302_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 100.0,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      }
    ],
    "page": {
      "size": 100,
      "number": 0,
      "totalElements": 6,
      "totalPages": 1
    }
  }
}
```


### Sort request and response

```json
{
  "url": "https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=16730&searchTerm=&page=0&size=100&sort=total%2Cdesc&showZeroStock=false",
  "status": 200,
  "body": {
    "content": [
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18134,
          "imagePath": null,
          "name": "M-sort-61a25434-_1797342608302_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 100.0,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18135,
          "imagePath": null,
          "name": "Z-sort-61a25434-_1797342609252_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 10.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18137,
          "imagePath": null,
          "name": "N-sort-61a25434-_1797342617284_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 4.0,
            "bookedAmount": null,
            "weight": 60,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18133,
          "imagePath": null,
          "name": "A-sort-61a25434-_1797342606509_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 2.5,
            "bookedAmount": null,
            "weight": 0,
            "alertLimit": null
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18138,
          "imagePath": null,
          "name": "B-sort-61a25434-_1797342618801_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      },
      {
        "resource": {
          "accountingReconciliations": null,
          "active": true,
          "assetCategory": "REGULAR",
          "category": {
            "id": 1,
            "name": "Ресурс"
          },
          "id": 18136,
          "imagePath": null,
          "name": "Y-sort-61a25434-_1797342610906_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": null,
            "name": null,
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "locations": [
          {
            "storage": {
              "id": 16730,
              "name": "sort-target--loc_1797342603618_T1"
            },
            "storageType": "STORAGE",
            "amount": 0.0,
            "bookedAmount": null,
            "weight": 100,
            "alertLimit": 20.0
          }
        ]
      }
    ],
    "page": {
      "size": 100,
      "number": 0,
      "totalElements": 6,
      "totalPages": 1
    }
  }
}
```


## cleanupSorting — passed


- Sorting cleanup location 16729: active=false

- Sorting cleanup location 16730: active=false

- Sorting cleanup location 16731: active=false

- Sorting cleanup location 16732: active=false
