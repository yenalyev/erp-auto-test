# stage-transport-custom-dev-r3-run-readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 503,
    "name": "AUTO Видимість логістичних селекторів — transport-custom-dev-r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 73,
    "testPlanName": "AUTO TP REQ-LOG-TR",
    "startedAt": "2026-12-19T10:42:04.180354",
    "completedAt": "2026-12-19T10:42:04.344648",
    "createdAt": "2026-12-19T10:42:04.180707",
    "items": [
      {
        "id": 19099,
        "testId": "TC-TR-VIS-API-004",
        "title": "без storageId немає переходу до глобального довідника прихованих ресурсів.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [19105L, 19107L, 19106L]\nnot to contain\n  [19107L]\nbut found\n  [19107L]\nat TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:51)\n-- failure 2 --\n[Before departure, current home stock is 9] \nExpecting actual not to be null\nat TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:54)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-004",
        "executedAt": "2026-12-19T12:38:06"
      },
      {
        "id": 19100,
        "testId": "TC-TR-VIS-API-008",
        "title": "власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --\n[Logistics tree DYNAMIC_GLOBAL_ACTOR] \nExpecting ArrayList:\n  [20302L]\nto contain:\n  [20301L, 20303L, 20304L, 20305L]\nbut could not find the following element(s):\n  [20301L, 20303L, 20304L, 20305L]\nat TransportRequestVisibilityApiTest.fullAccessAndAdminRetainEligibleOptions(TransportRequestVisibilityApiTest.java:93)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-008",
        "executedAt": "2026-12-19T12:38:09"
      },
      {
        "id": 19101,
        "testId": "TC-TR-VIS-API-012",
        "title": "keyset q/after/size=1 та доступні/приховані аліаси.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (5 failures)\n-- failure 1 --\nExpecting\n  [20305L, 20302L, 20304L, 20301L, 20300L, 20303L]\nnot to contain\n  [20304L, 20305L]\nbut found\n  [20304L, 20305L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:152)\n-- failure 2 --\nExpecting UnmodifiableList:\n  []\nto contain:\n  [20303L]\nbut could not find the following element(s):\n  [20303L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:153)\n-- failure 3 --\nExpecting actual:\n  \"[{\"code\":\"CUKRARNIA\",\"name\":\"Цукрарня\",\"locations\":[]},{\"code\":\"ПМ 414\",\"name\":\"ПМ 414\",\"locations\":[]},{\"code\":\"СБС без ПМ 414\",\"name\":\"СБС без ПМ 414\",\"locations\":[]},{\"code\":\"EXTERNAL\",\"name\":\"Зовнішні\",\"locations\":[{\"id\":20306,\"name\":\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20301,\"name\":\"tr-vis-b97bf9ad-home-loc_1797676646853_T1\",\"relation\":\"INTERNAL\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20303,\"name\":\"tr-vis-b97bf9ad-visible-loc_1797676647753_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]}]}]\"\nto contain:\n  [\"tr-vis-b97bf9ad-visible-alias\",\n    \"tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1\"]\nbut could not find:\n  [\"tr-vis-b97bf9ad-visible-alias\",\n    \"tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1\"]\n \nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)\n-- failure 4 --\nExpecting actual:\n  \"[{\"code\":\"CUKRARNIA\",\"name\":\"Цукрарня\",\"locations\":[]},{\"code\":\"ПМ 414\",\"name\":\"ПМ 414\",\"locations\":[]},{\"code\":\"СБС без ПМ 414\",\"name\":\"СБС без ПМ 414\",\"locations\":[]},{\"code\":\"EXTERNAL\",\"name\":\"Зовнішні\",\"locations\":[{\"id\":20306,\"name\":\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20301,\"name\":\"tr-vis-b97bf9ad-home-loc_1797676646853_T1\",\"relation\":\"INTERNAL\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20303,\"name\":\"tr-vis-b97bf9ad-visible-loc_1797676647753_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]}]}]\"\nnot to contain:\n  [\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\n    \"tr-vis-b97bf9ad-alias-inside-private-loc_1797676704211_T1\"]\nbut found:\n  [\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\"]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)\n-- failure 5 --\nExpecting UnmodifiableList:\n  []\nto contain:\n  [20306L]\nbut could not find the following element(s):\n  [20306L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:158)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-012",
        "executedAt": "2026-12-19T12:38:21"
      },
      {
        "id": 19102,
        "testId": "TC-TR-VIS-UI-007",
        "title": "autocomplete до вибору from і після зміни відправника.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  [19108L, 19110L, 19109L]\nto contain exactly in any order:\n  [19108L, 19109L]\nbut the following elements were unexpected:\n  [19110L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)\n-- failure 2 --\nExpecting\n  [19108L, 19110L, 19109L]\nnot to contain\n  [19110L]\nbut found\n  [19110L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-007",
        "executedAt": "2026-12-19T12:39:36"
      }
    ]
  },
  "importResponse": {
    "runId": 503,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-TR-VIS-API-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-008",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-012",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-UI-007",
      "executionStatus": "FAIL"
    }
  ],
  "verified": true
}
```
