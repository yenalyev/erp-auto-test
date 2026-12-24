# transport-custom-dev-r3-actual-results

```json
{
  "payload": {
    "remoteRunId": "transport-custom-dev-r3",
    "environment": "dev",
    "suite": "transport-request-visibility",
    "runName": "Видимість логістичних селекторів — transport-custom-dev-r3",
    "results": [
      {
        "testCaseId": "TC-TR-VIS-API-004",
        "status": "FAIL",
        "durationMs": 2632,
        "executedAt": "2026-12-19T12:38:06",
        "errorMessage": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [19105L, 19107L, 19106L]\nnot to contain\n  [19107L]\nbut found\n  [19107L]\nat TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:51)\n-- failure 2 --\n[Before departure, current home stock is 9] \nExpecting actual not to be null\nat TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:54)\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-008",
        "status": "FAIL",
        "durationMs": 11522,
        "executedAt": "2026-12-19T12:38:09",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --\n[Logistics tree DYNAMIC_GLOBAL_ACTOR] \nExpecting ArrayList:\n  [20302L]\nto contain:\n  [20301L, 20303L, 20304L, 20305L]\nbut could not find the following element(s):\n  [20301L, 20303L, 20304L, 20305L]\nat TransportRequestVisibilityApiTest.fullAccessAndAdminRetainEligibleOptions(TransportRequestVisibilityApiTest.java:93)\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-012",
        "status": "FAIL",
        "durationMs": 6088,
        "executedAt": "2026-12-19T12:38:21",
        "errorMessage": "\n              \nMultiple Failures (5 failures)\n-- failure 1 --\nExpecting\n  [20305L, 20302L, 20304L, 20301L, 20300L, 20303L]\nnot to contain\n  [20304L, 20305L]\nbut found\n  [20304L, 20305L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:152)\n-- failure 2 --\nExpecting UnmodifiableList:\n  []\nto contain:\n  [20303L]\nbut could not find the following element(s):\n  [20303L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:153)\n-- failure 3 --\nExpecting actual:\n  \"[{\"code\":\"CUKRARNIA\",\"name\":\"Цукрарня\",\"locations\":[]},{\"code\":\"ПМ 414\",\"name\":\"ПМ 414\",\"locations\":[]},{\"code\":\"СБС без ПМ 414\",\"name\":\"СБС без ПМ 414\",\"locations\":[]},{\"code\":\"EXTERNAL\",\"name\":\"Зовнішні\",\"locations\":[{\"id\":20306,\"name\":\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20301,\"name\":\"tr-vis-b97bf9ad-home-loc_1797676646853_T1\",\"relation\":\"INTERNAL\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20303,\"name\":\"tr-vis-b97bf9ad-visible-loc_1797676647753_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]}]}]\"\nto contain:\n  [\"tr-vis-b97bf9ad-visible-alias\",\n    \"tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1\"]\nbut could not find:\n  [\"tr-vis-b97bf9ad-visible-alias\",\n    \"tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1\"]\n \nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)\n-- failure 4 --\nExpecting actual:\n  \"[{\"code\":\"CUKRARNIA\",\"name\":\"Цукрарня\",\"locations\":[]},{\"code\":\"ПМ 414\",\"name\":\"ПМ 414\",\"locations\":[]},{\"code\":\"СБС без ПМ 414\",\"name\":\"СБС без ПМ 414\",\"locations\":[]},{\"code\":\"EXTERNAL\",\"name\":\"Зовнішні\",\"locations\":[{\"id\":20306,\"name\":\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20301,\"name\":\"tr-vis-b97bf9ad-home-loc_1797676646853_T1\",\"relation\":\"INTERNAL\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20303,\"name\":\"tr-vis-b97bf9ad-visible-loc_1797676647753_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]}]}]\"\nnot to contain:\n  [\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\n    \"tr-vis-b97bf9ad-alias-inside-private-loc_1797676704211_T1\"]\nbut found:\n  [\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\"]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)\n-- failure 5 --\nExpecting UnmodifiableList:\n  []\nto contain:\n  [20306L]\nbut could not find the following element(s):\n  [20306L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:158)\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-UI-007",
        "status": "FAIL",
        "durationMs": 6286,
        "executedAt": "2026-12-19T12:39:36",
        "errorMessage": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  [19108L, 19110L, 19109L]\nto contain exactly in any order:\n  [19108L, 19109L]\nbut the following elements were unexpected:\n  [19110L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)\n-- failure 2 --\nExpecting\n  [19108L, 19110L, 19109L]\nnot to contain\n  [19110L]\nbut found\n  [19110L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)\n            "
      }
    ]
  },
  "configurationFailures": []
}
```
