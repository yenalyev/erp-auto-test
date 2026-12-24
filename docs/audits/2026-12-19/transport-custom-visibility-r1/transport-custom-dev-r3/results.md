# transport-custom-dev-r3

```json
{
  "run": "transport-custom-dev-r3",
  "counts": {
    "PASS": 0,
    "FAIL": 4,
    "SKIP": 0
  },
  "configurationFailures": [],
  "results": [
    {
      "testId": "TC-TR-VIS-API-004",
      "ac": "AC-20",
      "method": "cargoWithoutDepartureHonorsActorScope",
      "status": "FAIL",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [19105L, 19107L, 19106L]\nnot to contain\n  [19107L]\nbut found\n  [19107L]\nat TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:51)\n-- failure 2 --\n[Before departure, current home stock is 9] \nExpecting actual not to be null\nat TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:54)"
    },
    {
      "testId": "TC-TR-VIS-API-008",
      "ac": "AC-19, AC-20",
      "method": "fullAccessAndAdminRetainEligibleOptions",
      "status": "FAIL",
      "message": "Multiple Failures (1 failure)\n-- failure 1 --\n[Logistics tree DYNAMIC_GLOBAL_ACTOR] \nExpecting ArrayList:\n  [20302L]\nto contain:\n  [20301L, 20303L, 20304L, 20305L]\nbut could not find the following element(s):\n  [20301L, 20303L, 20304L, 20305L]\nat TransportRequestVisibilityApiTest.fullAccessAndAdminRetainEligibleOptions(TransportRequestVisibilityApiTest.java:93)"
    },
    {
      "testId": "TC-TR-VIS-API-012",
      "ac": "AC-19",
      "method": "locationPaginationAndAliasesHonorRegions",
      "status": "FAIL",
      "message": "Multiple Failures (5 failures)\n-- failure 1 --\nExpecting\n  [20305L, 20302L, 20304L, 20301L, 20300L, 20303L]\nnot to contain\n  [20304L, 20305L]\nbut found\n  [20304L, 20305L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:152)\n-- failure 2 --\nExpecting UnmodifiableList:\n  []\nto contain:\n  [20303L]\nbut could not find the following element(s):\n  [20303L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:153)\n-- failure 3 --\nExpecting actual:\n  \"[{\"code\":\"CUKRARNIA\",\"name\":\"Цукрарня\",\"locations\":[]},{\"code\":\"ПМ 414\",\"name\":\"ПМ 414\",\"locations\":[]},{\"code\":\"СБС без ПМ 414\",\"name\":\"СБС без ПМ 414\",\"locations\":[]},{\"code\":\"EXTERNAL\",\"name\":\"Зовнішні\",\"locations\":[{\"id\":20306,\"name\":\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20301,\"name\":\"tr-vis-b97bf9ad-home-loc_1797676646853_T1\",\"relation\":\"INTERNAL\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20303,\"name\":\"tr-vis-b97bf9ad-visible-loc_1797676647753_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]}]}]\"\nto contain:\n  [\"tr-vis-b97bf9ad-visible-alias\",\n    \"tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1\"]\nbut could not find:\n  [\"tr-vis-b97bf9ad-visible-alias\",\n    \"tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1\"]\n \nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)\n-- failure 4 --\nExpecting actual:\n  \"[{\"code\":\"CUKRARNIA\",\"name\":\"Цукрарня\",\"locations\":[]},{\"code\":\"ПМ 414\",\"name\":\"ПМ 414\",\"locations\":[]},{\"code\":\"СБС без ПМ 414\",\"name\":\"СБС без ПМ 414\",\"locations\":[]},{\"code\":\"EXTERNAL\",\"name\":\"Зовнішні\",\"locations\":[{\"id\":20306,\"name\":\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20301,\"name\":\"tr-vis-b97bf9ad-home-loc_1797676646853_T1\",\"relation\":\"INTERNAL\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20303,\"name\":\"tr-vis-b97bf9ad-visible-loc_1797676647753_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]}]}]\"\nnot to contain:\n  [\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\n    \"tr-vis-b97bf9ad-alias-inside-private-loc_1797676704211_T1\"]\nbut found:\n  [\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\"]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)\n-- failure 5 --\nExpecting UnmodifiableList:\n  []\nto contain:\n  [20306L]\nbut could not find the following element(s):\n  [20306L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:158)"
    },
    {
      "testId": "TC-TR-VIS-UI-007",
      "ac": "AC-20",
      "method": "cargoUsesWorkspaceThenSelectedDeparture",
      "status": "FAIL",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  [19108L, 19110L, 19109L]\nto contain exactly in any order:\n  [19108L, 19109L]\nbut the following elements were unexpected:\n  [19110L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)\n-- failure 2 --\nExpecting\n  [19108L, 19110L, 19109L]\nnot to contain\n  [19110L]\nbut found\n  [19110L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)"
    }
  ],
  "excludedPrototypeResults": [],
  "manifests": [
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [],
      "locations": [
        20300
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [],
      "locations": [
        20300,
        20301
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [],
      "locations": [
        20300,
        20301,
        20302
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [],
      "locations": [
        20300,
        20301,
        20302,
        20303
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19105
      ]
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19105,
        19106
      ]
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19105,
        19106,
        19107
      ]
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [
        769
      ],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19105,
        19106,
        19107
      ]
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [
        769,
        770
      ],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19105,
        19106,
        19107
      ]
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [
        769,
        770
      ],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305
      ],
      "actors": [
        "998083e0-35fc-4e69-beb9-1de37878fa63"
      ],
      "requests": [],
      "resources": [
        19105,
        19106,
        19107
      ]
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [
        769,
        770
      ],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305
      ],
      "actors": [
        "998083e0-35fc-4e69-beb9-1de37878fa63",
        "09af08d0-2ade-4c72-b4c5-36b2e314bdec"
      ],
      "requests": [],
      "resources": [
        19105,
        19106,
        19107
      ]
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [
        769,
        770
      ],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305
      ],
      "actors": [
        "998083e0-35fc-4e69-beb9-1de37878fa63",
        "09af08d0-2ade-4c72-b4c5-36b2e314bdec"
      ],
      "requests": [],
      "resources": [
        19105,
        19106,
        19107
      ]
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [
        769,
        770
      ],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305,
        20306
      ],
      "actors": [
        "998083e0-35fc-4e69-beb9-1de37878fa63",
        "09af08d0-2ade-4c72-b4c5-36b2e314bdec"
      ],
      "requests": [],
      "resources": [
        19105,
        19106,
        19107
      ]
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [
        769,
        770
      ],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305,
        20306,
        20307
      ],
      "actors": [
        "998083e0-35fc-4e69-beb9-1de37878fa63",
        "09af08d0-2ade-4c72-b4c5-36b2e314bdec"
      ],
      "requests": [],
      "resources": [
        19105,
        19106,
        19107
      ]
    },
    {
      "marker": "tr-vis-b97bf9ad",
      "regions": [
        769,
        770,
        771
      ],
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305,
        20306,
        20307
      ],
      "actors": [
        "998083e0-35fc-4e69-beb9-1de37878fa63",
        "09af08d0-2ade-4c72-b4c5-36b2e314bdec"
      ],
      "requests": [],
      "resources": [
        19105,
        19106,
        19107
      ]
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [],
      "locations": [
        20308
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [],
      "locations": [
        20308,
        20309
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [],
      "locations": [
        20308,
        20309,
        20310
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [],
      "locations": [
        20308,
        20309,
        20310,
        20311
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [],
      "locations": [
        20308,
        20309,
        20310,
        20311,
        20312
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [],
      "locations": [
        20308,
        20309,
        20310,
        20311,
        20312,
        20313
      ],
      "actors": [],
      "requests": [],
      "resources": []
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [],
      "locations": [
        20308,
        20309,
        20310,
        20311,
        20312,
        20313
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19108
      ]
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [],
      "locations": [
        20308,
        20309,
        20310,
        20311,
        20312,
        20313
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19108,
        19109
      ]
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [],
      "locations": [
        20308,
        20309,
        20310,
        20311,
        20312,
        20313
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19108,
        19109,
        19110
      ]
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [
        772
      ],
      "locations": [
        20308,
        20309,
        20310,
        20311,
        20312,
        20313
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19108,
        19109,
        19110
      ]
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [
        772,
        773
      ],
      "locations": [
        20308,
        20309,
        20310,
        20311,
        20312,
        20313
      ],
      "actors": [],
      "requests": [],
      "resources": [
        19108,
        19109,
        19110
      ]
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [
        772,
        773
      ],
      "locations": [
        20308,
        20309,
        20310,
        20311,
        20312,
        20313
      ],
      "actors": [
        "56b9ece5-0be9-4dfd-a752-49d1a748bd6c"
      ],
      "requests": [],
      "resources": [
        19108,
        19109,
        19110
      ]
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [
        772,
        773
      ],
      "locations": [
        20308,
        20309,
        20310,
        20311,
        20312,
        20313
      ],
      "actors": [
        "56b9ece5-0be9-4dfd-a752-49d1a748bd6c",
        "3ccf6d44-5af4-44fb-89b1-b7485f0f9cd1"
      ],
      "requests": [],
      "resources": [
        19108,
        19109,
        19110
      ]
    },
    {
      "marker": "tr-vis-6ccee622",
      "regions": [
        772,
        773
      ],
      "locations": [
        20308,
        20309,
        20310,
        20311,
        20312,
        20313
      ],
      "actors": [
        "56b9ece5-0be9-4dfd-a752-49d1a748bd6c",
        "3ccf6d44-5af4-44fb-89b1-b7485f0f9cd1"
      ],
      "requests": [],
      "resources": [
        19108,
        19109,
        19110
      ]
    }
  ],
  "cleanup": [
    {
      "regions": [
        769,
        770,
        771
      ],
      "actors": [
        "998083e0-35fc-4e69-beb9-1de37878fa63",
        "09af08d0-2ade-4c72-b4c5-36b2e314bdec"
      ],
      "resources": [
        19105,
        19106,
        19107
      ],
      "requests": [],
      "errors": [],
      "marker": "tr-vis-b97bf9ad",
      "locations": [
        20300,
        20301,
        20302,
        20303,
        20304,
        20305,
        20306,
        20307
      ]
    },
    {
      "regions": [
        772,
        773
      ],
      "actors": [
        "56b9ece5-0be9-4dfd-a752-49d1a748bd6c",
        "3ccf6d44-5af4-44fb-89b1-b7485f0f9cd1"
      ],
      "resources": [
        19108,
        19109,
        19110
      ],
      "requests": [],
      "errors": [],
      "marker": "tr-vis-6ccee622",
      "locations": [
        20308,
        20309,
        20310,
        20311,
        20312,
        20313
      ]
    }
  ],
  "apiProof": [
    {
      "test": "[TC-TR-VIS-API-004] cargoWithoutDepartureHonorsActorScope",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19105,
          "name": "tr-vis-b97bf9ad-allowed_1797676649832_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        },
        {
          "resourceId": 19107,
          "name": "tr-vis-b97bf9ad-hidden-weight_1797676650993_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        },
        {
          "resourceId": 19106,
          "name": "tr-vis-b97bf9ad-revocable_1797676650273_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-012] locationPaginationAndAliasesHonorRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20305,
          "name": "tr-vis-b97bf9ad-external-loc_1797676648515_T1",
          "relation": "EXTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": [
            {
              "id": 14,
              "storageId": 20305,
              "address": "tr-vis-b97bf9ad secret address"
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
          "id": 20302,
          "name": "tr-vis-b97bf9ad-full-loc_1797676647351_T1",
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
          "id": 20304,
          "name": "tr-vis-b97bf9ad-hidden-loc_1797676648137_T1",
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
          "id": 20301,
          "name": "tr-vis-b97bf9ad-home-loc_1797676646853_T1",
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
          "id": 20300,
          "name": "tr-vis-b97bf9ad-parent-loc_1797676636197_T1",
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
          "id": 20303,
          "name": "tr-vis-b97bf9ad-visible-loc_1797676647753_T1",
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
      "test": "[TC-TR-VIS-API-012] locationPaginationAndAliasesHonorRegions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": []
    },
    {
      "test": "[TC-TR-VIS-API-008] fullAccessAndAdminRetainEligibleOptions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20305,
          "name": "tr-vis-b97bf9ad-external-loc_1797676648515_T1",
          "relation": "EXTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": [
            {
              "id": 14,
              "storageId": 20305,
              "address": "tr-vis-b97bf9ad secret address"
            }
          ]
        },
        {
          "id": 20302,
          "name": "tr-vis-b97bf9ad-full-loc_1797676647351_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20304,
          "name": "tr-vis-b97bf9ad-hidden-loc_1797676648137_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20301,
          "name": "tr-vis-b97bf9ad-home-loc_1797676646853_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20300,
          "name": "tr-vis-b97bf9ad-parent-loc_1797676636197_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20303,
          "name": "tr-vis-b97bf9ad-visible-loc_1797676647753_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-008] fullAccessAndAdminRetainEligibleOptions",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19105,
          "name": "tr-vis-b97bf9ad-allowed_1797676649832_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        },
        {
          "resourceId": 19107,
          "name": "tr-vis-b97bf9ad-hidden-weight_1797676650993_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        },
        {
          "resourceId": 19106,
          "name": "tr-vis-b97bf9ad-revocable_1797676650273_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-008] fullAccessAndAdminRetainEligibleOptions",
      "attachment": "LOGISTICS_LOCATIONS HTTP 200",
      "body": [
        {
          "id": 20305,
          "name": "tr-vis-b97bf9ad-external-loc_1797676648515_T1",
          "relation": "EXTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": [
            {
              "id": 14,
              "storageId": 20305,
              "address": "tr-vis-b97bf9ad secret address"
            }
          ]
        },
        {
          "id": 20302,
          "name": "tr-vis-b97bf9ad-full-loc_1797676647351_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20304,
          "name": "tr-vis-b97bf9ad-hidden-loc_1797676648137_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20301,
          "name": "tr-vis-b97bf9ad-home-loc_1797676646853_T1",
          "relation": "INTERNAL",
          "features": [
            "EQUIPMENT",
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20300,
          "name": "tr-vis-b97bf9ad-parent-loc_1797676636197_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        },
        {
          "id": 20303,
          "name": "tr-vis-b97bf9ad-visible-loc_1797676647753_T1",
          "relation": "INTERNAL",
          "features": [
            "RELOCATIONS"
          ],
          "addresses": []
        }
      ]
    },
    {
      "test": "[TC-TR-VIS-API-008] fullAccessAndAdminRetainEligibleOptions",
      "attachment": "LOGISTICS_CARGO_OPTIONS HTTP 200",
      "body": [
        {
          "resourceId": 19105,
          "name": "tr-vis-b97bf9ad-allowed_1797676649832_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        },
        {
          "resourceId": 19107,
          "name": "tr-vis-b97bf9ad-hidden-weight_1797676650993_T1",
          "unit": "шт",
          "unitWeightKg": 0.777,
          "stockAmount": null
        },
        {
          "resourceId": 19106,
          "name": "tr-vis-b97bf9ad-revocable_1797676650273_T1",
          "unit": "шт",
          "unitWeightKg": null,
          "stockAmount": null
        }
      ]
    }
  ],
  "screenshots": [
    {
      "name": "TC-TR-VIS-UI-007 — workspace cargo before departure",
      "file": "e6cc7e50-cd0e-4f31-9c10-cc37764971fd-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-007 — selected departure context",
      "file": "396da5fc-5378-4b16-af57-958ebcebe188-attachment.png"
    },
    {
      "name": "TC-TR-VIS-UI-007 - failure",
      "file": "8f7ec142-63be-43fb-acac-a8640446c06f-attachment.png"
    }
  ]
}
```
