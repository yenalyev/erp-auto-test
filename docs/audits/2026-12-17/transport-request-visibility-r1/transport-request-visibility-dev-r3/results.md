# transport-request-visibility-dev-r3

```json
{
  "run": "transport-request-visibility-dev-r3",
  "counts": {
    "PASS": 1,
    "FAIL": 2,
    "SKIP": 0
  },
  "configurationFailures": [],
  "results": [
    {
      "testId": "TC-TR-VIS-API-007",
      "ac": "AC-19, AC-20",
      "method": "selectorReadsDoNotChangeRequestsOrInventory",
      "status": "PASS",
      "message": ""
    },
    {
      "testId": "TC-TR-VIS-UI-003",
      "ac": "AC-20",
      "method": "cargoPickerHidesOutsideRegionResource",
      "status": "FAIL",
      "message": "Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-testid^='logistics-cargo-'][data-testid$='-option-18729']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\""
    },
    {
      "testId": "TC-TR-VIS-UI-004",
      "ac": "AC-20",
      "method": "cargoPickerRefreshesAfterResourceRevocation",
      "status": "FAIL",
      "message": "[Revoked resource must disappear from cargo suggestions] \nExpecting value to be true but was false"
    }
  ],
  "excludedPrototypeResults": [],
  "manifests": [
    {
      "regions": [],
      "marker": "tr-vis-b52005a0",
      "resources": [],
      "locations": [
        18649
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b52005a0",
      "resources": [],
      "locations": [
        18649,
        18650
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b52005a0",
      "resources": [],
      "locations": [
        18649,
        18650,
        18651
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b52005a0",
      "resources": [],
      "locations": [
        18649,
        18650,
        18651,
        18652
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b52005a0",
      "resources": [],
      "locations": [
        18649,
        18650,
        18651,
        18652,
        18653
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b52005a0",
      "resources": [],
      "locations": [
        18649,
        18650,
        18651,
        18652,
        18653,
        18654
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b52005a0",
      "resources": [
        18727
      ],
      "locations": [
        18649,
        18650,
        18651,
        18652,
        18653,
        18654
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b52005a0",
      "resources": [
        18727,
        18728
      ],
      "locations": [
        18649,
        18650,
        18651,
        18652,
        18653,
        18654
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b52005a0",
      "resources": [
        18727,
        18728,
        18729
      ],
      "locations": [
        18649,
        18650,
        18651,
        18652,
        18653,
        18654
      ],
      "actors": []
    },
    {
      "regions": [
        763
      ],
      "marker": "tr-vis-b52005a0",
      "resources": [
        18727,
        18728,
        18729
      ],
      "locations": [
        18649,
        18650,
        18651,
        18652,
        18653,
        18654
      ],
      "actors": []
    },
    {
      "regions": [
        763,
        764
      ],
      "marker": "tr-vis-b52005a0",
      "resources": [
        18727,
        18728,
        18729
      ],
      "locations": [
        18649,
        18650,
        18651,
        18652,
        18653,
        18654
      ],
      "actors": []
    },
    {
      "regions": [
        763,
        764
      ],
      "marker": "tr-vis-b52005a0",
      "resources": [
        18727,
        18728,
        18729
      ],
      "locations": [
        18649,
        18650,
        18651,
        18652,
        18653,
        18654
      ],
      "actors": [
        "039abdee-d7e9-46c8-b9ee-9698aee8e584"
      ]
    },
    {
      "regions": [
        763,
        764
      ],
      "marker": "tr-vis-b52005a0",
      "resources": [
        18727,
        18728,
        18729
      ],
      "locations": [
        18649,
        18650,
        18651,
        18652,
        18653,
        18654
      ],
      "actors": [
        "039abdee-d7e9-46c8-b9ee-9698aee8e584",
        "5ccc60fb-d4d4-41c1-b5f3-964b4f97163f"
      ]
    },
    {
      "regions": [
        763,
        764
      ],
      "marker": "tr-vis-b52005a0",
      "resources": [
        18727,
        18728,
        18729
      ],
      "locations": [
        18649,
        18650,
        18651,
        18652,
        18653,
        18654
      ],
      "actors": [
        "039abdee-d7e9-46c8-b9ee-9698aee8e584",
        "5ccc60fb-d4d4-41c1-b5f3-964b4f97163f"
      ]
    },
    {
      "regions": [],
      "marker": "tr-vis-b3652256",
      "resources": [],
      "locations": [
        18643
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b3652256",
      "resources": [],
      "locations": [
        18643,
        18644
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b3652256",
      "resources": [],
      "locations": [
        18643,
        18644,
        18645
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b3652256",
      "resources": [],
      "locations": [
        18643,
        18644,
        18645,
        18646
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b3652256",
      "resources": [],
      "locations": [
        18643,
        18644,
        18645,
        18646,
        18647
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b3652256",
      "resources": [],
      "locations": [
        18643,
        18644,
        18645,
        18646,
        18647,
        18648
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b3652256",
      "resources": [
        18724
      ],
      "locations": [
        18643,
        18644,
        18645,
        18646,
        18647,
        18648
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b3652256",
      "resources": [
        18724,
        18725
      ],
      "locations": [
        18643,
        18644,
        18645,
        18646,
        18647,
        18648
      ],
      "actors": []
    },
    {
      "regions": [],
      "marker": "tr-vis-b3652256",
      "resources": [
        18724,
        18725,
        18726
      ],
      "locations": [
        18643,
        18644,
        18645,
        18646,
        18647,
        18648
      ],
      "actors": []
    },
    {
      "regions": [
        761
      ],
      "marker": "tr-vis-b3652256",
      "resources": [
        18724,
        18725,
        18726
      ],
      "locations": [
        18643,
        18644,
        18645,
        18646,
        18647,
        18648
      ],
      "actors": []
    },
    {
      "regions": [
        761,
        762
      ],
      "marker": "tr-vis-b3652256",
      "resources": [
        18724,
        18725,
        18726
      ],
      "locations": [
        18643,
        18644,
        18645,
        18646,
        18647,
        18648
      ],
      "actors": []
    },
    {
      "regions": [
        761,
        762
      ],
      "marker": "tr-vis-b3652256",
      "resources": [
        18724,
        18725,
        18726
      ],
      "locations": [
        18643,
        18644,
        18645,
        18646,
        18647,
        18648
      ],
      "actors": [
        "ba8a6a99-5684-4e32-a74e-35f766381a1b"
      ]
    },
    {
      "regions": [
        761,
        762
      ],
      "marker": "tr-vis-b3652256",
      "resources": [
        18724,
        18725,
        18726
      ],
      "locations": [
        18643,
        18644,
        18645,
        18646,
        18647,
        18648
      ],
      "actors": [
        "ba8a6a99-5684-4e32-a74e-35f766381a1b",
        "51078376-5f4d-46ef-8ea6-16eb483deaaf"
      ]
    },
    {
      "regions": [
        761,
        762
      ],
      "marker": "tr-vis-b3652256",
      "resources": [
        18724,
        18725,
        18726
      ],
      "locations": [
        18643,
        18644,
        18645,
        18646,
        18647,
        18648
      ],
      "actors": [
        "ba8a6a99-5684-4e32-a74e-35f766381a1b",
        "51078376-5f4d-46ef-8ea6-16eb483deaaf"
      ]
    }
  ],
  "cleanup": [
    {
      "marker": "tr-vis-b52005a0",
      "regions": [
        763,
        764
      ],
      "locations": [
        18649,
        18650,
        18651,
        18652,
        18653,
        18654
      ],
      "actors": [
        "039abdee-d7e9-46c8-b9ee-9698aee8e584",
        "5ccc60fb-d4d4-41c1-b5f3-964b4f97163f"
      ],
      "resources": [
        18727,
        18728,
        18729
      ],
      "errors": []
    },
    {
      "marker": "tr-vis-b3652256",
      "regions": [
        761,
        762
      ],
      "locations": [
        18643,
        18644,
        18645,
        18646,
        18647,
        18648
      ],
      "actors": [
        "ba8a6a99-5684-4e32-a74e-35f766381a1b",
        "51078376-5f4d-46ef-8ea6-16eb483deaaf"
      ],
      "resources": [
        18724,
        18725,
        18726
      ],
      "errors": []
    }
  ],
  "apiProof": [
    {
      "test": "[TC-TR-VIS-API-007] selectorReadsDoNotChangeRequestsOrInventory",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 18648,
          "name": "tr-vis-b3652256-external-loc_1797515934362_T1",
          "relation": "EXTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 18645,
          "name": "tr-vis-b3652256-full-loc_1797515933109_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 18647,
          "name": "tr-vis-b3652256-hidden-loc_1797515933958_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 18644,
          "name": "tr-vis-b3652256-home-loc_1797515932646_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 18643,
          "name": "tr-vis-b3652256-parent-loc_1797515920780_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 18646,
          "name": "tr-vis-b3652256-visible-loc_1797515933538_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-007] selectorReadsDoNotChangeRequestsOrInventory",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 18724,
          "name": "tr-vis-b3652256-allowed_1797515935741_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": 9.0
        },
        {
          "resourceId": 18726,
          "name": "tr-vis-b3652256-hidden_1797515936571_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        },
        {
          "resourceId": 18725,
          "name": "tr-vis-b3652256-revocable_1797515936198_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-007] selectorReadsDoNotChangeRequestsOrInventory",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 18648,
          "name": "tr-vis-b3652256-external-loc_1797515934362_T1",
          "relation": "EXTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 18645,
          "name": "tr-vis-b3652256-full-loc_1797515933109_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 18647,
          "name": "tr-vis-b3652256-hidden-loc_1797515933958_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 18644,
          "name": "tr-vis-b3652256-home-loc_1797515932646_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 18643,
          "name": "tr-vis-b3652256-parent-loc_1797515920780_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 18646,
          "name": "tr-vis-b3652256-visible-loc_1797515933538_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-007] selectorReadsDoNotChangeRequestsOrInventory",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 18724,
          "name": "tr-vis-b3652256-allowed_1797515935741_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": 9.0
        },
        {
          "resourceId": 18726,
          "name": "tr-vis-b3652256-hidden_1797515936571_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        },
        {
          "resourceId": 18725,
          "name": "tr-vis-b3652256-revocable_1797515936198_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    }
  ],
  "screenshots": [
    {
      "name": "TC-TR-VIS-UI-003 — hidden resource search after allowed selection",
      "file": "5ef1ff0a-8e9d-4872-95fd-dc945a129772-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-003 - failure",
      "file": "762017e6-7fa7-4efc-951d-55dd9f0fd5cb-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-004 — resource initially allowed",
      "file": "95836abb-27e8-45de-b298-c4b5452f62ee-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-004 — same search after resource revocation",
      "file": "efbcc339-cc23-456c-aa35-eb2c2a1fa9ae-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-004 - failure",
      "file": "687b7e14-6088-41f3-a9cb-dda8638a32fa-attachment.png"
    }
  ]
}
```
