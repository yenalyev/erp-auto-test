# transport-custom-dev-r2-actual-results

```json
{
  "payload": {
    "remoteRunId": "transport-custom-dev-r2",
    "environment": "dev",
    "suite": "transport-request-visibility",
    "runName": "Видимість логістичних селекторів — transport-custom-dev-r2",
    "results": [
      {
        "testCaseId": "TC-TR-UI-001",
        "status": "FAIL",
        "durationMs": 9151,
        "executedAt": "2026-12-19T12:31:23",
        "errorMessage": "\n              Locator expected to have attribute 'aria-invalid': true\nReceived: null\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-form-date\\\"]\")\n    9 × locator resolved to <button type=\"button\" data-slot=\"button\" data-size=\"default\" data-state=\"closed\" aria-expanded=\"false\" data-variant=\"outline\" aria-haspopup=\"dialog\" aria-controls=\"radix-_r_1d_\" data-testid=\"logistics-form-date\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border bg-clip-padding text-sm focus-visible:ring-[3px] aria-i…>…</button>\n      - unexpected value \"null\"\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-003",
        "status": "FAIL",
        "durationMs": 4945,
        "executedAt": "2026-12-19T12:29:13",
        "errorMessage": "\n              \nMultiple Failures (3 failures)\n-- failure 1 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:39)\n-- failure 2 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:42)\n-- failure 3 --\nExpecting empty but was: [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:43)\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-004",
        "status": "FAIL",
        "durationMs": 343,
        "executedAt": "2026-12-19T12:29:18",
        "errorMessage": "\n              \nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\n\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-009",
        "status": "PASS",
        "durationMs": 24052,
        "executedAt": "2026-12-19T12:29:18",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-VIS-API-010",
        "status": "FAIL",
        "durationMs": 5670,
        "executedAt": "2026-12-19T12:29:42",
        "errorMessage": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\n[missing loadingDate] \nexpected: 400\n but was: 200\nat TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)\n-- failure 2 --\n[missing loadingTime] \nexpected: 400\n but was: 200\nat TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-008",
        "status": "FAIL",
        "durationMs": 754,
        "executedAt": "2026-12-19T12:29:48",
        "errorMessage": "\n              \nExpecting ArrayList:\n  [20281L]\nto contain:\n  [20280L, 20282L, 20283L, 20284L]\nbut could not find the following element(s):\n  [20280L, 20282L, 20283L, 20284L]\n\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-005",
        "status": "FAIL",
        "durationMs": 365,
        "executedAt": "2026-12-19T12:29:48",
        "errorMessage": "\n              \nExpecting\n  [19099L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\n\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-012",
        "status": "FAIL",
        "durationMs": 2801,
        "executedAt": "2026-12-19T12:29:49",
        "errorMessage": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [20284L, 20281L, 20283L, 20280L, 20279L, 20282L]\nnot to contain\n  [20283L, 20284L]\nbut found\n  [20283L, 20284L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:141)\n-- failure 2 --\nExpecting UnmodifiableList:\n  []\nto contain:\n  [20282L]\nbut could not find the following element(s):\n  [20282L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:142)\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-002",
        "status": "FAIL",
        "durationMs": 1005,
        "executedAt": "2026-12-19T12:29:52",
        "errorMessage": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [20284L, 20281L, 20283L, 20280L, 20279L, 20282L]\nnot to contain\n  [20283L, 20284L]\nbut found\n  [20283L, 20284L]\nat TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:30)\n-- failure 2 --\nExpecting empty but was: [20283L]\nat TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:32)\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-001",
        "status": "PASS",
        "durationMs": 772,
        "executedAt": "2026-12-19T12:29:53",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-VIS-API-011",
        "status": "FAIL",
        "durationMs": 3330,
        "executedAt": "2026-12-19T12:29:53",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --\nExpecting empty but was: [20282L]\nat TransportRequestVisibilityApiTest.revokedLocationDisappearsButCustomTextStillSaves(TransportRequestVisibilityApiTest.java:127)\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-006",
        "status": "FAIL",
        "durationMs": 1899,
        "executedAt": "2026-12-19T12:29:57",
        "errorMessage": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting empty but was: [19098L]\nat TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:66)\n-- failure 2 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19098L, 19099L]\nbut found\n  [19098L, 19099L]\nat TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:67)\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-API-007",
        "status": "PASS",
        "durationMs": 8694,
        "executedAt": "2026-12-19T12:29:59",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-VIS-UI-003",
        "status": "FAIL",
        "durationMs": 9537,
        "executedAt": "2026-12-19T12:32:24",
        "errorMessage": "\n              Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-testid^='logistics-cargo-'][data-testid$='-option-19104']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\"\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-UI-004",
        "status": "FAIL",
        "durationMs": 7931,
        "executedAt": "2026-12-19T12:32:34",
        "errorMessage": "\n              [Revoked resource must disappear from cargo suggestions] \nExpecting value to be true but was false\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-UI-007",
        "status": "FAIL",
        "durationMs": 5413,
        "executedAt": "2026-12-19T12:32:43",
        "errorMessage": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [19102L, 19104L, 19103L]\nnot to contain\n  [19104L]\nbut found\n  [19104L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)\n-- failure 2 --\nExpecting\n  [19102L, 19104L, 19103L]\nnot to contain\n  [19104L]\nbut found\n  [19104L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:113)\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-UI-006",
        "status": "PASS",
        "durationMs": 35105,
        "executedAt": "2026-12-19T12:32:49",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-VIS-UI-001",
        "status": "PASS",
        "durationMs": 2979,
        "executedAt": "2026-12-19T12:33:26",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-VIS-UI-005",
        "status": "PASS",
        "durationMs": 29259,
        "executedAt": "2026-12-19T12:33:29",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-VIS-UI-008",
        "status": "PASS",
        "durationMs": 4998,
        "executedAt": "2026-12-19T12:34:01",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-VIS-UI-002",
        "status": "PASS",
        "durationMs": 2873,
        "executedAt": "2026-12-19T12:34:08",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-API-009",
        "status": "PASS",
        "durationMs": 7486,
        "executedAt": "2026-12-19T12:30:52",
        "errorMessage": null
      }
    ]
  },
  "configurationFailures": []
}
```
