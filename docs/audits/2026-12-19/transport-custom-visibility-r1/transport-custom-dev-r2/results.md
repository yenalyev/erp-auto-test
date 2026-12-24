# transport-custom-dev-r2

```json
{
  "run": "transport-custom-dev-r2",
  "counts": {
    "PASS": 9,
    "FAIL": 13,
    "SKIP": 0
  },
  "configurationFailures": [],
  "results": [
    {
      "testId": "TC-TR-UI-001",
      "ac": "AC-01",
      "method": "missingFieldsAreHighlightedWithoutSubmitting",
      "status": "FAIL",
      "message": "Locator expected to have attribute 'aria-invalid': true\nReceived: null\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-form-date\\\"]\")\n    9 × locator resolved to <button type=\"button\" data-slot=\"button\" data-size=\"default\" data-state=\"closed\" aria-expanded=\"false\" data-variant=\"outline\" aria-haspopup=\"dialog\" aria-controls=\"radix-_r_1d_\" data-testid=\"logistics-form-date\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border bg-clip-padding text-sm focus-visible:ring-[3px] aria-i…>…</button>\n      - unexpected value \"null\""
    },
    {
      "testId": "TC-TR-VIS-API-003",
      "ac": "AC-20",
      "method": "cargoSearchAndPaginationHonorResourceRegions",
      "status": "FAIL",
      "message": "Multiple Failures (3 failures)\n-- failure 1 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:39)\n-- failure 2 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:42)\n-- failure 3 --\nExpecting empty but was: [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:43)"
    },
    {
      "testId": "TC-TR-VIS-API-004",
      "ac": "AC-20",
      "method": "cargoWithoutDepartureHonorsActorScope",
      "status": "FAIL",
      "message": "Expecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]"
    },
    {
      "testId": "TC-TR-VIS-API-009",
      "ac": "AC-04, AC-24, AC-14",
      "method": "customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "status": "PASS",
      "message": ""
    },
    {
      "testId": "TC-TR-VIS-API-010",
      "ac": "AC-01, AC-24",
      "method": "customPayloadRetainsValidation",
      "status": "FAIL",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\n[missing loadingDate] \nexpected: 400\n but was: 200\nat TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)\n-- failure 2 --\n[missing loadingTime] \nexpected: 400\n but was: 200\nat TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)"
    },
    {
      "testId": "TC-TR-VIS-API-008",
      "ac": "AC-19, AC-20",
      "method": "fullAccessAndAdminRetainEligibleOptions",
      "status": "FAIL",
      "message": "Expecting ArrayList:\n  [20281L]\nto contain:\n  [20280L, 20282L, 20283L, 20284L]\nbut could not find the following element(s):\n  [20280L, 20282L, 20283L, 20284L]"
    },
    {
      "testId": "TC-TR-VIS-API-005",
      "ac": "AC-20",
      "method": "hiddenLocationStockCannotBeReadThroughCargoOptions",
      "status": "FAIL",
      "message": "Expecting\n  [19099L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]"
    },
    {
      "testId": "TC-TR-VIS-API-012",
      "ac": "AC-19",
      "method": "locationPaginationAndAliasesHonorRegions",
      "status": "FAIL",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [20284L, 20281L, 20283L, 20280L, 20279L, 20282L]\nnot to contain\n  [20283L, 20284L]\nbut found\n  [20283L, 20284L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:141)\n-- failure 2 --\nExpecting UnmodifiableList:\n  []\nto contain:\n  [20282L]\nbut could not find the following element(s):\n  [20282L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:142)"
    },
    {
      "testId": "TC-TR-VIS-API-002",
      "ac": "AC-19",
      "method": "locationSearchHonorsRegions",
      "status": "FAIL",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [20284L, 20281L, 20283L, 20280L, 20279L, 20282L]\nnot to contain\n  [20283L, 20284L]\nbut found\n  [20283L, 20284L]\nat TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:30)\n-- failure 2 --\nExpecting empty but was: [20283L]\nat TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:32)"
    },
    {
      "testId": "TC-TR-VIS-API-001",
      "ac": "AC-19",
      "method": "locationTreeHonorsRegions",
      "status": "PASS",
      "message": ""
    },
    {
      "testId": "TC-TR-VIS-API-011",
      "ac": "AC-19, AC-24",
      "method": "revokedLocationDisappearsButCustomTextStillSaves",
      "status": "FAIL",
      "message": "Multiple Failures (1 failure)\n-- failure 1 --\nExpecting empty but was: [20282L]\nat TransportRequestVisibilityApiTest.revokedLocationDisappearsButCustomTextStillSaves(TransportRequestVisibilityApiTest.java:127)"
    },
    {
      "testId": "TC-TR-VIS-API-006",
      "ac": "AC-20",
      "method": "revokedResourceDisappearsOnRepeatedSearch",
      "status": "FAIL",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting empty but was: [19098L]\nat TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:66)\n-- failure 2 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19098L, 19099L]\nbut found\n  [19098L, 19099L]\nat TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:67)"
    },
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
      "message": "Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-testid^='logistics-cargo-'][data-testid$='-option-19104']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\""
    },
    {
      "testId": "TC-TR-VIS-UI-004",
      "ac": "AC-20",
      "method": "cargoPickerRefreshesAfterResourceRevocation",
      "status": "FAIL",
      "message": "[Revoked resource must disappear from cargo suggestions] \nExpecting value to be true but was false"
    },
    {
      "testId": "TC-TR-VIS-UI-007",
      "ac": "AC-20",
      "method": "cargoUsesWorkspaceThenSelectedDeparture",
      "status": "FAIL",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [19102L, 19104L, 19103L]\nnot to contain\n  [19104L]\nbut found\n  [19104L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)\n-- failure 2 --\nExpecting\n  [19102L, 19104L, 19103L]\nnot to contain\n  [19104L]\nbut found\n  [19104L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:113)"
    },
    {
      "testId": "TC-TR-VIS-UI-006",
      "ac": "AC-04, AC-07, AC-14",
      "method": "dictionaryAndMixedFieldsSubmitAndReopen",
      "status": "PASS",
      "message": ""
    },
    {
      "testId": "TC-TR-VIS-UI-001",
      "ac": "AC-19",
      "method": "fromPickerHidesOutsideRegionLocation",
      "status": "PASS",
      "message": ""
    },
    {
      "testId": "TC-TR-VIS-UI-005",
      "ac": "AC-04, AC-24, AC-14",
      "method": "hiddenNamesCanBeTypedWithoutBindingAndReopened",
      "status": "PASS",
      "message": ""
    },
    {
      "testId": "TC-TR-VIS-UI-008",
      "ac": "AC-19, AC-24",
      "method": "locationRevocationKeepsCustomInputAvailable",
      "status": "PASS",
      "message": ""
    },
    {
      "testId": "TC-TR-VIS-UI-002",
      "ac": "AC-19",
      "method": "toPickerHidesOutsideRegionLocation",
      "status": "PASS",
      "message": ""
    },
    {
      "testId": "TC-TR-API-009",
      "ac": "AC-14",
      "method": "concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
      "status": "PASS",
      "message": ""
    }
  ],
  "excludedPrototypeResults": [],
  "manifests": [
    {
      "marker": "tr-vis-e338784c",
      "regions": [],
      "locations": [
        20294
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [],
      "locations": [
        20294,
        20295
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [],
      "locations": [
        20294,
        20295,
        20296
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [],
      "locations": [
        20294,
        20295,
        20296,
        20297
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [],
      "locations": [
        20294,
        20295,
        20296,
        20297,
        20298
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [],
      "locations": [
        20294,
        20295,
        20296,
        20297,
        20298,
        20299
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [],
      "locations": [
        20294,
        20295,
        20296,
        20297,
        20298,
        20299
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19102
      ]
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [],
      "locations": [
        20294,
        20295,
        20296,
        20297,
        20298,
        20299
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19102,
        19103
      ]
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [],
      "locations": [
        20294,
        20295,
        20296,
        20297,
        20298,
        20299
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19102,
        19103,
        19104
      ]
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [
        767
      ],
      "locations": [
        20294,
        20295,
        20296,
        20297,
        20298,
        20299
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19102,
        19103,
        19104
      ]
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [
        767,
        768
      ],
      "locations": [
        20294,
        20295,
        20296,
        20297,
        20298,
        20299
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19102,
        19103,
        19104
      ]
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [
        767,
        768
      ],
      "locations": [
        20294,
        20295,
        20296,
        20297,
        20298,
        20299
      ],
      "actors": [
        "d96636f9-6130-4cf5-9d6e-4902ea66be32"
      ],
      "requests": [],
      "resources": [
        19102,
        19103,
        19104
      ]
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [
        767,
        768
      ],
      "locations": [
        20294,
        20295,
        20296,
        20297,
        20298,
        20299
      ],
      "actors": [
        "d96636f9-6130-4cf5-9d6e-4902ea66be32",
        "65a0671c-20b2-45a2-9f01-8ceae6d56c4f"
      ],
      "requests": [],
      "resources": [
        19102,
        19103,
        19104
      ]
    },
    {
      "marker": "tr-vis-e338784c",
      "regions": [
        767,
        768
      ],
      "locations": [
        20294,
        20295,
        20296,
        20297,
        20298,
        20299
      ],
      "actors": [
        "d96636f9-6130-4cf5-9d6e-4902ea66be32",
        "65a0671c-20b2-45a2-9f01-8ceae6d56c4f"
      ],
      "requests": [],
      "resources": [
        19102,
        19103,
        19104
      ]
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [],
      "locations": [
        20279
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [],
      "locations": [
        20279,
        20280
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [],
      "locations": [
        20279,
        20280,
        20281
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [],
      "locations": [
        20279,
        20280,
        20281,
        20282
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [],
      "locations": [
        20279,
        20280,
        20281,
        20282,
        20283
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [],
      "locations": [
        20279,
        20280,
        20281,
        20282,
        20283,
        20284
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [],
      "locations": [
        20279,
        20280,
        20281,
        20282,
        20283,
        20284
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19097
      ]
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [],
      "locations": [
        20279,
        20280,
        20281,
        20282,
        20283,
        20284
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19097,
        19098
      ]
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [],
      "locations": [
        20279,
        20280,
        20281,
        20282,
        20283,
        20284
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19097,
        19098,
        19099
      ]
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [
        765
      ],
      "locations": [
        20279,
        20280,
        20281,
        20282,
        20283,
        20284
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19097,
        19098,
        19099
      ]
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [
        765,
        766
      ],
      "locations": [
        20279,
        20280,
        20281,
        20282,
        20283,
        20284
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19097,
        19098,
        19099
      ]
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [
        765,
        766
      ],
      "locations": [
        20279,
        20280,
        20281,
        20282,
        20283,
        20284
      ],
      "actors": [
        "4e457260-6e6c-4b2b-8aa0-2f5ff47c8d09"
      ],
      "requests": [],
      "resources": [
        19097,
        19098,
        19099
      ]
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [
        765,
        766
      ],
      "locations": [
        20279,
        20280,
        20281,
        20282,
        20283,
        20284
      ],
      "actors": [
        "4e457260-6e6c-4b2b-8aa0-2f5ff47c8d09",
        "7d523a87-bdc1-403c-b7da-380eafcb1371"
      ],
      "requests": [],
      "resources": [
        19097,
        19098,
        19099
      ]
    },
    {
      "marker": "tr-vis-d9c972cd",
      "regions": [
        765,
        766
      ],
      "locations": [
        20279,
        20280,
        20281,
        20282,
        20283,
        20284
      ],
      "actors": [
        "4e457260-6e6c-4b2b-8aa0-2f5ff47c8d09",
        "7d523a87-bdc1-403c-b7da-380eafcb1371"
      ],
      "requests": [],
      "resources": [
        19097,
        19098,
        19099
      ]
    }
  ],
  "cleanup": [
    {
      "locations": [
        20294,
        20295,
        20296,
        20297,
        20298,
        20299
      ],
      "regions": [
        767,
        768
      ],
      "actors": [
        "d96636f9-6130-4cf5-9d6e-4902ea66be32",
        "65a0671c-20b2-45a2-9f01-8ceae6d56c4f"
      ],
      "resources": [
        19102,
        19103,
        19104
      ],
      "requests": [
        80,
        81,
        82
      ],
      "errors": [],
      "marker": "tr-vis-e338784c"
    },
    {
      "locations": [
        20279,
        20280,
        20281,
        20282,
        20283,
        20284
      ],
      "regions": [
        765,
        766
      ],
      "actors": [
        "4e457260-6e6c-4b2b-8aa0-2f5ff47c8d09",
        "7d523a87-bdc1-403c-b7da-380eafcb1371"
      ],
      "resources": [
        19097,
        19098,
        19099
      ],
      "requests": [
        71,
        72,
        73,
        74,
        75,
        76,
        77
      ],
      "errors": [],
      "marker": "tr-vis-d9c972cd"
    }
  ],
  "apiProof": [
    {
      "test": "[TC-TR-VIS-API-006] revokedResourceDisappearsOnRepeatedSearch",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19098,
          "name": "tr-vis-d9c972cd-revocable_1797676112127_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-006] revokedResourceDisappearsOnRepeatedSearch",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19098,
          "name": "tr-vis-d9c972cd-revocable_1797676112127_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-006] revokedResourceDisappearsOnRepeatedSearch",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19097,
          "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": 9.0
        },
        {
          "resourceId": 19099,
          "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        },
        {
          "resourceId": 19098,
          "name": "tr-vis-d9c972cd-revocable_1797676112127_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "com.erp.tests.ui.TransportRequestVisibilityUiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 80,
        "number": "ТР-0080",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20295,
        "from": {
          "name": "tr-vis-e338784c-home-loc_1797676306192_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": 20297,
        "to": {
          "name": "tr-vis-e338784c-visible-loc_1797676307020_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 89,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c-allowed_1797676309055_T1",
            "resourceId": 19102,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:03.735572Z"
      }
    },
    {
      "test": "com.erp.tests.ui.TransportRequestVisibilityUiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 80,
        "number": "ТР-0080",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": 20295,
        "from": {
          "name": "tr-vis-e338784c-home-loc_1797676306192_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": 20297,
        "to": {
          "name": "tr-vis-e338784c-visible-loc_1797676307020_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 89,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c-allowed_1797676309055_T1",
            "resourceId": 19102,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:34:14.104711Z",
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:03.735572Z"
      }
    },
    {
      "test": "com.erp.tests.ui.TransportRequestVisibilityUiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 80,
        "number": "ТР-0080",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": 20295,
        "from": {
          "name": "tr-vis-e338784c-home-loc_1797676306192_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": 20297,
        "to": {
          "name": "tr-vis-e338784c-visible-loc_1797676307020_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 89,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c-allowed_1797676309055_T1",
            "resourceId": 19102,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:34:14.714350Z",
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:03.735572Z"
      }
    },
    {
      "test": "com.erp.tests.ui.TransportRequestVisibilityUiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 81,
        "number": "ТР-0081",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20295,
        "from": {
          "name": "tr-vis-e338784c-home-loc_1797676306192_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-e338784c unique typed to",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 90,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c unique typed cargo",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:12.804214Z"
      }
    },
    {
      "test": "com.erp.tests.ui.TransportRequestVisibilityUiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 81,
        "number": "ТР-0081",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": 20295,
        "from": {
          "name": "tr-vis-e338784c-home-loc_1797676306192_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-e338784c unique typed to",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 90,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c unique typed cargo",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:34:15.619685Z",
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:12.804214Z"
      }
    },
    {
      "test": "com.erp.tests.ui.TransportRequestVisibilityUiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 81,
        "number": "ТР-0081",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": 20295,
        "from": {
          "name": "tr-vis-e338784c-home-loc_1797676306192_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-e338784c unique typed to",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 90,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c unique typed cargo",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:34:16.223515Z",
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:12.804214Z"
      }
    },
    {
      "test": "com.erp.tests.ui.TransportRequestVisibilityUiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 82,
        "number": "ТР-0082",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-e338784c-hidden-loc_1797676307474_T1",
          "address": "tr-vis-e338784c typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-e338784c-external-loc_1797676307804_T1",
          "address": "tr-vis-e338784c typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 91,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c-hidden-weight_1797676310174_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:45.224057Z"
      }
    },
    {
      "test": "com.erp.tests.ui.TransportRequestVisibilityUiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 82,
        "number": "ТР-0082",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-e338784c-hidden-loc_1797676307474_T1",
          "address": "tr-vis-e338784c typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-e338784c-external-loc_1797676307804_T1",
          "address": "tr-vis-e338784c typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 91,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c-hidden-weight_1797676310174_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:34:17.189677Z",
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:45.224057Z"
      }
    },
    {
      "test": "com.erp.tests.ui.TransportRequestVisibilityUiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 82,
        "number": "ТР-0082",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-e338784c-hidden-loc_1797676307474_T1",
          "address": "tr-vis-e338784c typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-e338784c-external-loc_1797676307804_T1",
          "address": "tr-vis-e338784c typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 91,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c-hidden-weight_1797676310174_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:34:17.801406Z",
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:45.224057Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_CREATE HTTP 200",
      "body": {
        "id": 71,
        "number": "ТР-0071",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 80,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:28.739280020Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 71,
        "number": "ТР-0071",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 80,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:28.739280Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 71,
        "number": "ТР-0071",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 80,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:28.739280Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_CREATE HTTP 200",
      "body": {
        "id": 72,
        "number": "ТР-0072",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 81,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:29.823337327Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 72,
        "number": "ТР-0072",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 81,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:29.823337Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 72,
        "number": "ТР-0072",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 81,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:29.823337Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_CREATE HTTP 200",
      "body": {
        "id": 73,
        "number": "ТР-0073",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 82,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:31.169472235Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 73,
        "number": "ТР-0073",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 82,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:31.169472Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 73,
        "number": "ТР-0073",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 82,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:31.169472Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_CREATE HTTP 200",
      "body": {
        "id": 74,
        "number": "ТР-0074",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 83,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:32.113489569Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 74,
        "number": "ТР-0074",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 83,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:32.113490Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-009] customHiddenNamesAndMixedRequestsPersistWithoutBinding",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 74,
        "number": "ТР-0074",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 83,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:32.113490Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-005] hiddenLocationStockCannotBeReadThroughCargoOptions",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19099,
          "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": 7.0
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-010] customPayloadRetainsValidation",
      "attachment": "LOGISTICS_CREATE HTTP 400",
      "body": {
        "errors": [
          {
            "field": "from",
            "messages": [
              "Вкажіть місце: оберіть локацію або впишіть назву"
            ]
          }
        ]
      }
    },
    {
      "test": "[TC-TR-VIS-API-010] customPayloadRetainsValidation",
      "attachment": "LOGISTICS_CREATE HTTP 400",
      "body": {
        "errors": [
          {
            "field": "to",
            "messages": [
              "Вкажіть місце: оберіть локацію або впишіть назву"
            ]
          }
        ]
      }
    },
    {
      "test": "[TC-TR-VIS-API-010] customPayloadRetainsValidation",
      "attachment": "LOGISTICS_CREATE HTTP 200",
      "body": {
        "id": 75,
        "number": "ТР-0075",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": null,
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 84,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:45.367663067Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-010] customPayloadRetainsValidation",
      "attachment": "LOGISTICS_CREATE HTTP 200",
      "body": {
        "id": 76,
        "number": "ТР-0076",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": null,
        "cargo": [
          {
            "id": 85,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:46.070211255Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-010] customPayloadRetainsValidation",
      "attachment": "LOGISTICS_CREATE HTTP 400",
      "body": {
        "errors": [
          {
            "field": "cargo",
            "messages": [
              "Додайте щонайменше один вантаж"
            ]
          }
        ]
      }
    },
    {
      "test": "[TC-TR-VIS-API-010] customPayloadRetainsValidation",
      "attachment": "LOGISTICS_CREATE HTTP 400",
      "body": {
        "errors": [
          {
            "field": "cargo[0].weightKg",
            "messages": [
              "Вкажіть вагу вантажу в кг"
            ]
          }
        ]
      }
    },
    {
      "test": "[TC-TR-VIS-API-010] customPayloadRetainsValidation",
      "attachment": "LOGISTICS_CREATE HTTP 400",
      "body": {
        "errors": [
          {
            "field": "cargo[0].lengthM",
            "messages": [
              "Вкажіть довжину довгомірного вантажу в метрах"
            ]
          }
        ]
      }
    },
    {
      "test": "[TC-TR-VIS-API-004] cargoWithoutDepartureHonorsActorScope",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19097,
          "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        },
        {
          "resourceId": 19099,
          "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        },
        {
          "resourceId": 19098,
          "name": "tr-vis-d9c972cd-revocable_1797676112127_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 71,
        "number": "ТР-0071",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 80,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:28.739280Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 71,
        "number": "ТР-0071",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 80,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:10.333582Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:28.739280Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 71,
        "number": "ТР-0071",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 80,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:10.935717Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:28.739280Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 72,
        "number": "ТР-0072",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 81,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:29.823337Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 72,
        "number": "ТР-0072",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 81,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:11.914245Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:29.823337Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 72,
        "number": "ТР-0072",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 81,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:12.586836Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:29.823337Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 73,
        "number": "ТР-0073",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 82,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:31.169472Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 73,
        "number": "ТР-0073",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 82,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:13.491540Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:31.169472Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 73,
        "number": "ТР-0073",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 82,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:14.151735Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:31.169472Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 74,
        "number": "ТР-0074",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 83,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:32.113490Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 74,
        "number": "ТР-0074",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 83,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:15.121035Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:32.113490Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 74,
        "number": "ТР-0074",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": 20282,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 83,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
            "resourceId": 19097,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:15.769272Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:32.113490Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 75,
        "number": "ТР-0075",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": null,
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 84,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:45.367663Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 75,
        "number": "ТР-0075",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": null,
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 84,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:16.763378Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:45.367663Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 75,
        "number": "ТР-0075",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": null,
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 84,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:17.370218Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:45.367663Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 76,
        "number": "ТР-0076",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": null,
        "cargo": [
          {
            "id": 85,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:46.070211Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 76,
        "number": "ТР-0076",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": null,
        "cargo": [
          {
            "id": 85,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:18.282632Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:46.070211Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 76,
        "number": "ТР-0076",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "address": "tr-vis-d9c972cd typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "address": "tr-vis-d9c972cd typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": null,
        "cargo": [
          {
            "id": 85,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:18.884813Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:46.070211Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 77,
        "number": "ТР-0077",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": "tr-vis-d9c972cd private",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 86,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:55.669157Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 77,
        "number": "ТР-0077",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": "tr-vis-d9c972cd private",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 86,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:19.832984Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:55.669157Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 77,
        "number": "ТР-0077",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": "tr-vis-d9c972cd private",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 86,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:30:20.523693Z",
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:55.669157Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-002] locationSearchHonorsRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20284,
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "relation": "EXTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": [
            {
              "id": 11,
              "storageId": 20284,
              "address": "tr-vis-d9c972cd secret address"
            }
          ]
        },
        {
          "id": 20281,
          "name": "tr-vis-d9c972cd-full-loc_1797676108696_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20283,
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20280,
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20279,
          "name": "tr-vis-d9c972cd-parent-loc_1797676093985_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20282,
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-002] locationSearchHonorsRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20282,
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-002] locationSearchHonorsRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20283,
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-012] locationPaginationAndAliasesHonorRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20284,
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "relation": "EXTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": [
            {
              "id": 11,
              "storageId": 20284,
              "address": "tr-vis-d9c972cd secret address"
            }
          ]
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-012] locationPaginationAndAliasesHonorRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20281,
          "name": "tr-vis-d9c972cd-full-loc_1797676108696_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-012] locationPaginationAndAliasesHonorRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20283,
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-012] locationPaginationAndAliasesHonorRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20280,
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-012] locationPaginationAndAliasesHonorRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20279,
          "name": "tr-vis-d9c972cd-parent-loc_1797676093985_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-012] locationPaginationAndAliasesHonorRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20282,
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-012] locationPaginationAndAliasesHonorRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": []
    },
    {
      "test": "[TC-TR-VIS-API-012] locationPaginationAndAliasesHonorRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": []
    },
    {
      "test": "[TC-TR-VIS-API-012] locationPaginationAndAliasesHonorRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": []
    },
    {
      "test": "[TC-TR-VIS-UI-005] hiddenNamesCanBeTypedWithoutBindingAndReopened",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 82,
        "number": "ТР-0082",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-e338784c-hidden-loc_1797676307474_T1",
          "address": "tr-vis-e338784c typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-e338784c-external-loc_1797676307804_T1",
          "address": "tr-vis-e338784c typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 91,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c-hidden-weight_1797676310174_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:45.224057Z"
      }
    },
    {
      "test": "[TC-TR-VIS-UI-005] hiddenNamesCanBeTypedWithoutBindingAndReopened",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 82,
        "number": "ТР-0082",
        "status": "NEW",
        "version": 0,
        "fromStorageId": null,
        "from": {
          "name": "tr-vis-e338784c-hidden-loc_1797676307474_T1",
          "address": "tr-vis-e338784c typed from",
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-e338784c-external-loc_1797676307804_T1",
          "address": "tr-vis-e338784c typed to",
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 91,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c-hidden-weight_1797676310174_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:45.224057Z"
      }
    },
    {
      "test": "[TC-TR-API-009] concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
      "attachment": "LOGISTICS_CREATE HTTP 200",
      "body": {
        "id": 78,
        "number": "ТР-0078",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 87,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.847955210Z"
      }
    },
    {
      "test": "[TC-TR-API-009] concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
      "attachment": "LOGISTICS_CREATE HTTP 200",
      "body": {
        "id": 79,
        "number": "ТР-0079",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 88,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.884695235Z"
      }
    },
    {
      "test": "[TC-TR-API-009] concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 78,
        "number": "ТР-0078",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 87,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.847955Z"
      }
    },
    {
      "test": "[TC-TR-API-009] concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 79,
        "number": "ТР-0079",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 88,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.884695Z"
      }
    },
    {
      "test": "[TC-TR-API-009] concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 78,
        "number": "ТР-0078",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 87,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.847955Z"
      }
    },
    {
      "test": "[TC-TR-API-009] concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 79,
        "number": "ТР-0079",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 88,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.884695Z"
      }
    },
    {
      "test": "[TC-TR-VIS-UI-006] dictionaryAndMixedFieldsSubmitAndReopen",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 80,
        "number": "ТР-0080",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20295,
        "from": {
          "name": "tr-vis-e338784c-home-loc_1797676306192_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": 20297,
        "to": {
          "name": "tr-vis-e338784c-visible-loc_1797676307020_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 89,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c-allowed_1797676309055_T1",
            "resourceId": 19102,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:03.735572Z"
      }
    },
    {
      "test": "[TC-TR-VIS-UI-006] dictionaryAndMixedFieldsSubmitAndReopen",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 80,
        "number": "ТР-0080",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20295,
        "from": {
          "name": "tr-vis-e338784c-home-loc_1797676306192_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": 20297,
        "to": {
          "name": "tr-vis-e338784c-visible-loc_1797676307020_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 89,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c-allowed_1797676309055_T1",
            "resourceId": 19102,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:03.735572Z"
      }
    },
    {
      "test": "[TC-TR-VIS-UI-006] dictionaryAndMixedFieldsSubmitAndReopen",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 81,
        "number": "ТР-0081",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20295,
        "from": {
          "name": "tr-vis-e338784c-home-loc_1797676306192_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-e338784c unique typed to",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 90,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c unique typed cargo",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:12.804214Z"
      }
    },
    {
      "test": "[TC-TR-VIS-UI-006] dictionaryAndMixedFieldsSubmitAndReopen",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 81,
        "number": "ТР-0081",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20295,
        "from": {
          "name": "tr-vis-e338784c-home-loc_1797676306192_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-e338784c unique typed to",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-19",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 90,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-e338784c unique typed cargo",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": null,
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-cbdd94db360c",
        "createdAt": "2026-12-19T10:33:12.804214Z"
      }
    },
    {
      "test": "[TC-TR-VIS-UI-007] cargoUsesWorkspaceThenSelectedDeparture",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19102,
          "name": "tr-vis-e338784c-allowed_1797676309055_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": 9.0
        },
        {
          "resourceId": 19104,
          "name": "tr-vis-e338784c-hidden-weight_1797676310174_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        },
        {
          "resourceId": 19103,
          "name": "tr-vis-e338784c-revocable_1797676309392_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-UI-007] cargoUsesWorkspaceThenSelectedDeparture",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19102,
          "name": "tr-vis-e338784c-allowed_1797676309055_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        },
        {
          "resourceId": 19104,
          "name": "tr-vis-e338784c-hidden-weight_1797676310174_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        },
        {
          "resourceId": 19103,
          "name": "tr-vis-e338784c-revocable_1797676309392_T1",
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
          "id": 20284,
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "relation": "EXTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": [
            {
              "id": 11,
              "storageId": 20284,
              "address": "tr-vis-d9c972cd secret address"
            }
          ]
        },
        {
          "id": 20281,
          "name": "tr-vis-d9c972cd-full-loc_1797676108696_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20283,
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20280,
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20279,
          "name": "tr-vis-d9c972cd-parent-loc_1797676093985_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20282,
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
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
          "resourceId": 19097,
          "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": 9.0
        },
        {
          "resourceId": 19099,
          "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        },
        {
          "resourceId": 19098,
          "name": "tr-vis-d9c972cd-revocable_1797676112127_T1",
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
          "id": 20284,
          "name": "tr-vis-d9c972cd-external-loc_1797676109882_T1",
          "relation": "EXTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": [
            {
              "id": 11,
              "storageId": 20284,
              "address": "tr-vis-d9c972cd secret address"
            }
          ]
        },
        {
          "id": 20281,
          "name": "tr-vis-d9c972cd-full-loc_1797676108696_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20283,
          "name": "tr-vis-d9c972cd-hidden-loc_1797676109503_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20280,
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20279,
          "name": "tr-vis-d9c972cd-parent-loc_1797676093985_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20282,
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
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
          "resourceId": 19097,
          "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": 9.0
        },
        {
          "resourceId": 19099,
          "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        },
        {
          "resourceId": 19098,
          "name": "tr-vis-d9c972cd-revocable_1797676112127_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 78,
        "number": "ТР-0078",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 87,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.847955Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 78,
        "number": "ТР-0078",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 87,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:31:00.177595Z",
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.847955Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 78,
        "number": "ТР-0078",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 87,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:31:00.893694Z",
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.847955Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 79,
        "number": "ТР-0079",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 88,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.884695Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 79,
        "number": "ТР-0079",
        "status": "IN_WORK",
        "version": 1,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 88,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:31:02.102730Z",
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.884695Z"
      }
    },
    {
      "test": "com.erp.tests.functional.logistics.TransportRequestApiTest",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 79,
        "number": "ТР-0079",
        "status": "CANCELLED",
        "version": 2,
        "fromStorageId": 20289,
        "from": {
          "name": "transport-1f708996-5-race-address-loc_1797676254425_T1",
          "address": "transport-1f708996-5 shared race address",
          "addressId": 12
        },
        "toStorageId": 20286,
        "to": {
          "name": "000-transport-1f708996-5-to-loc_1797676244681_T1",
          "address": null,
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 88,
            "position": 1,
            "cargoType": "PALLET",
            "name": "transport-1f708996-5_1797676246516_T1",
            "resourceId": 19100,
            "weightKg": 600.0,
            "pallets": [
              {
                "count": 2,
                "palletSizeId": 1,
                "lengthCm": 120,
                "widthCm": 90,
                "piecesPerPallet": 600,
                "unitWeightKg": 0.5,
                "palletWeightKg": 300.0,
                "weightManual": false,
                "dims": null
              }
            ],
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 600.0,
          "pallets": 2,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "transport-1f708996-5",
        "declineReason": null,
        "decidedBy": "vector",
        "decidedAt": "2026-12-19T10:31:02.883338Z",
        "createdBy": "vector",
        "createdAt": "2026-12-19T10:30:54.884695Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-011] revokedLocationDisappearsButCustomTextStillSaves",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20282,
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-011] revokedLocationDisappearsButCustomTextStillSaves",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20282,
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-011] revokedLocationDisappearsButCustomTextStillSaves",
      "attachment": "LOGISTICS_CREATE HTTP 200",
      "body": {
        "id": 77,
        "number": "ТР-0077",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": "tr-vis-d9c972cd private",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 86,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:55.669156726Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-011] revokedLocationDisappearsButCustomTextStillSaves",
      "attachment": "LOGISTICS_GET HTTP 200",
      "body": {
        "id": 77,
        "number": "ТР-0077",
        "status": "NEW",
        "version": 0,
        "fromStorageId": 20280,
        "from": {
          "name": "tr-vis-d9c972cd-home-loc_1797676108282_T1",
          "address": null,
          "addressId": null
        },
        "toStorageId": null,
        "to": {
          "name": "tr-vis-d9c972cd-visible-loc_1797676109132_T1",
          "address": "tr-vis-d9c972cd private",
          "addressId": null
        },
        "loadingDate": "2026-12-21",
        "loadingTime": "10:30:00",
        "cargo": [
          {
            "id": 86,
            "position": 1,
            "cargoType": "OTHER",
            "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
            "resourceId": null,
            "weightKg": 12.5,
            "pallets": null,
            "lengthM": null,
            "volumeM3": null,
            "dims": null
          }
        ],
        "totals": {
          "weightKg": 12.5,
          "pallets": 0,
          "volumeM3": 0,
          "maxLengthM": 0
        },
        "comment": "tr-vis-d9c972cd",
        "declineReason": null,
        "decidedBy": null,
        "decidedAt": null,
        "createdBy": "autotest-business-unit-owner-6104da9076a4",
        "createdAt": "2026-12-19T10:29:55.669157Z"
      }
    },
    {
      "test": "[TC-TR-VIS-API-003] cargoSearchAndPaginationHonorResourceRegions",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19097,
          "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": 9.0
        },
        {
          "resourceId": 19099,
          "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        },
        {
          "resourceId": 19098,
          "name": "tr-vis-d9c972cd-revocable_1797676112127_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-003] cargoSearchAndPaginationHonorResourceRegions",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19097,
          "name": "tr-vis-d9c972cd-allowed_1797676111631_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": 9.0
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-003] cargoSearchAndPaginationHonorResourceRegions",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19099,
          "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-003] cargoSearchAndPaginationHonorResourceRegions",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19098,
          "name": "tr-vis-d9c972cd-revocable_1797676112127_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-003] cargoSearchAndPaginationHonorResourceRegions",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": []
    },
    {
      "test": "[TC-TR-VIS-API-003] cargoSearchAndPaginationHonorResourceRegions",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19099,
          "name": "tr-vis-d9c972cd-hidden-weight_1797676112891_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        }
      ]
    }
  ],
  "screenshots": [
    {
      "name": "TC-TR-VIS-UI-002 — outside-region location search",
      "file": "a1d0b07d-ade2-4fc9-bb3a-35806bdf789b-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-002 - final state",
      "file": "49f93402-0fc1-4943-b0c2-1c5b30509367-attachment.png"
    },
    {
      "name": "TC-TR-UI-001 — required field errors",
      "file": "574dc056-fcf7-49e3-90f5-67522ba354fd-attachment.png"
    },
    {
      "name": "TC-TR-UI-001 - failure",
      "file": "250bfc72-30dc-4d17-8802-a0bb1a9de365-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-003 — hidden resource search after allowed selection",
      "file": "0d6f5ec5-fedd-41c8-ae86-33db03ee8cb4-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-003 - failure",
      "file": "88c9751b-482f-4667-986c-1780553ff17c-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-004 — resource initially allowed",
      "file": "e7ccff6c-b78b-4d85-a608-112842bf64f2-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-004 — same search after resource revocation",
      "file": "3d84ac60-986e-4453-bc34-b1281b5cf559-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-004 - failure",
      "file": "7da8d03d-a705-4009-8b55-7ef574df3825-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-001 — outside-region location search",
      "file": "e49429b4-90fb-41e0-88db-0dbe48fbc597-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-001 - final state",
      "file": "b2a32cbf-0b31-4f40-9887-6b997274999a-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-005 — custom choice for hidden from name",
      "file": "8ae73290-6fcd-4811-8790-d13a559b163e-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-005 — independent custom fields",
      "file": "22a58d9a-ec56-4941-bd8a-0b184bd3d4a6-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-005 — persisted custom edit reload",
      "file": "b31b3039-18e8-439d-b040-2a4c647b2272-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-005 - final state",
      "file": "d998f843-7362-4fad-9edc-77b0aa20e6c6-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-006 — filled dictionary=true",
      "file": "d3b5ea4a-8a39-4bad-b9e8-88382a82586f-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-006 — reopened",
      "file": "9ef366b1-81e0-47e3-b864-5bd156896468-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-006 — filled dictionary=false",
      "file": "cc028a5c-2f4a-4476-90cd-4b608ec7eac4-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-006 — reopened",
      "file": "c5dda103-7bda-4b17-a586-e97471fecdf1-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-006 - final state",
      "file": "a60b2bc6-929e-43b6-8fe6-7cb3e14df634-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-007 — workspace cargo before departure",
      "file": "3dbf6736-adcb-46f4-9b6d-3c0192787e3c-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-007 — selected departure context",
      "file": "cf9c6055-a664-4283-a0d0-42f6a4e01e77-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-007 - failure",
      "file": "4f950b27-6e10-4169-af27-0ca322895e71-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-008 — revoked location exact name",
      "file": "ef3eceab-82c3-4631-a1d7-42d523eae635-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-008 - final state",
      "file": "f7ac03a1-3cfa-4366-834b-2537615481d9-attachment.png"
    }
  ]
}
```
