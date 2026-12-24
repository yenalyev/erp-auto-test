# Latest real execution per case; this is not a synthetic run

```json
{
  "TC-TR-UI-001": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-UI-001",
    "ac": "AC-01",
    "method": "missingFieldsAreHighlightedWithoutSubmitting",
    "status": "FAIL",
    "message": "Locator expected to have attribute 'aria-invalid': true\nReceived: null\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-form-date\\\"]\")\n    9 × locator resolved to <button type=\"button\" data-slot=\"button\" data-size=\"default\" data-state=\"closed\" aria-expanded=\"false\" data-variant=\"outline\" aria-haspopup=\"dialog\" aria-controls=\"radix-_r_1d_\" data-testid=\"logistics-form-date\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border bg-clip-padding text-sm focus-visible:ring-[3px] aria-i…>…</button>\n      - unexpected value \"null\""
  },
  "TC-TR-VIS-API-003": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-API-003",
    "ac": "AC-20",
    "method": "cargoSearchAndPaginationHonorResourceRegions",
    "status": "FAIL",
    "message": "Multiple Failures (3 failures)\n-- failure 1 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:39)\n-- failure 2 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:42)\n-- failure 3 --\nExpecting empty but was: [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:43)"
  },
  "TC-TR-VIS-API-004": {
    "run": "transport-custom-dev-r3",
    "testId": "TC-TR-VIS-API-004",
    "ac": "AC-20",
    "method": "cargoWithoutDepartureHonorsActorScope",
    "status": "FAIL",
    "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [19105L, 19107L, 19106L]\nnot to contain\n  [19107L]\nbut found\n  [19107L]\nat TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:51)\n-- failure 2 --\n[Before departure, current home stock is 9] \nExpecting actual not to be null\nat TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:54)"
  },
  "TC-TR-VIS-API-009": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-API-009",
    "ac": "AC-04, AC-24, AC-14",
    "method": "customHiddenNamesAndMixedRequestsPersistWithoutBinding",
    "status": "PASS",
    "message": ""
  },
  "TC-TR-VIS-API-010": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-API-010",
    "ac": "AC-01, AC-24",
    "method": "customPayloadRetainsValidation",
    "status": "FAIL",
    "message": "Multiple Failures (2 failures)\n-- failure 1 --\n[missing loadingDate] \nexpected: 400\n but was: 200\nat TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)\n-- failure 2 --\n[missing loadingTime] \nexpected: 400\n but was: 200\nat TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)"
  },
  "TC-TR-VIS-API-008": {
    "run": "transport-custom-dev-r3",
    "testId": "TC-TR-VIS-API-008",
    "ac": "AC-19, AC-20",
    "method": "fullAccessAndAdminRetainEligibleOptions",
    "status": "FAIL",
    "message": "Multiple Failures (1 failure)\n-- failure 1 --\n[Logistics tree DYNAMIC_GLOBAL_ACTOR] \nExpecting ArrayList:\n  [20302L]\nto contain:\n  [20301L, 20303L, 20304L, 20305L]\nbut could not find the following element(s):\n  [20301L, 20303L, 20304L, 20305L]\nat TransportRequestVisibilityApiTest.fullAccessAndAdminRetainEligibleOptions(TransportRequestVisibilityApiTest.java:93)"
  },
  "TC-TR-VIS-API-005": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-API-005",
    "ac": "AC-20",
    "method": "hiddenLocationStockCannotBeReadThroughCargoOptions",
    "status": "FAIL",
    "message": "Expecting\n  [19099L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]"
  },
  "TC-TR-VIS-API-012": {
    "run": "transport-custom-dev-r3",
    "testId": "TC-TR-VIS-API-012",
    "ac": "AC-19",
    "method": "locationPaginationAndAliasesHonorRegions",
    "status": "FAIL",
    "message": "Multiple Failures (5 failures)\n-- failure 1 --\nExpecting\n  [20305L, 20302L, 20304L, 20301L, 20300L, 20303L]\nnot to contain\n  [20304L, 20305L]\nbut found\n  [20304L, 20305L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:152)\n-- failure 2 --\nExpecting UnmodifiableList:\n  []\nto contain:\n  [20303L]\nbut could not find the following element(s):\n  [20303L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:153)\n-- failure 3 --\nExpecting actual:\n  \"[{\"code\":\"CUKRARNIA\",\"name\":\"Цукрарня\",\"locations\":[]},{\"code\":\"ПМ 414\",\"name\":\"ПМ 414\",\"locations\":[]},{\"code\":\"СБС без ПМ 414\",\"name\":\"СБС без ПМ 414\",\"locations\":[]},{\"code\":\"EXTERNAL\",\"name\":\"Зовнішні\",\"locations\":[{\"id\":20306,\"name\":\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20301,\"name\":\"tr-vis-b97bf9ad-home-loc_1797676646853_T1\",\"relation\":\"INTERNAL\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20303,\"name\":\"tr-vis-b97bf9ad-visible-loc_1797676647753_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]}]}]\"\nto contain:\n  [\"tr-vis-b97bf9ad-visible-alias\",\n    \"tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1\"]\nbut could not find:\n  [\"tr-vis-b97bf9ad-visible-alias\",\n    \"tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1\"]\n \nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)\n-- failure 4 --\nExpecting actual:\n  \"[{\"code\":\"CUKRARNIA\",\"name\":\"Цукрарня\",\"locations\":[]},{\"code\":\"ПМ 414\",\"name\":\"ПМ 414\",\"locations\":[]},{\"code\":\"СБС без ПМ 414\",\"name\":\"СБС без ПМ 414\",\"locations\":[]},{\"code\":\"EXTERNAL\",\"name\":\"Зовнішні\",\"locations\":[{\"id\":20306,\"name\":\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20301,\"name\":\"tr-vis-b97bf9ad-home-loc_1797676646853_T1\",\"relation\":\"INTERNAL\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"addresses\":[],\"children\":[]},{\"id\":20303,\"name\":\"tr-vis-b97bf9ad-visible-loc_1797676647753_T1\",\"relation\":\"INTERNAL\",\"features\":[\"RELOCATIONS\"],\"addresses\":[],\"children\":[]}]}]\"\nnot to contain:\n  [\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\",\n    \"tr-vis-b97bf9ad-alias-inside-private-loc_1797676704211_T1\"]\nbut found:\n  [\"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1\"]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)\n-- failure 5 --\nExpecting UnmodifiableList:\n  []\nto contain:\n  [20306L]\nbut could not find the following element(s):\n  [20306L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:158)"
  },
  "TC-TR-VIS-API-002": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-API-002",
    "ac": "AC-19",
    "method": "locationSearchHonorsRegions",
    "status": "FAIL",
    "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [20284L, 20281L, 20283L, 20280L, 20279L, 20282L]\nnot to contain\n  [20283L, 20284L]\nbut found\n  [20283L, 20284L]\nat TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:30)\n-- failure 2 --\nExpecting empty but was: [20283L]\nat TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:32)"
  },
  "TC-TR-VIS-API-001": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-API-001",
    "ac": "AC-19",
    "method": "locationTreeHonorsRegions",
    "status": "PASS",
    "message": ""
  },
  "TC-TR-VIS-API-011": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-API-011",
    "ac": "AC-19, AC-24",
    "method": "revokedLocationDisappearsButCustomTextStillSaves",
    "status": "FAIL",
    "message": "Multiple Failures (1 failure)\n-- failure 1 --\nExpecting empty but was: [20282L]\nat TransportRequestVisibilityApiTest.revokedLocationDisappearsButCustomTextStillSaves(TransportRequestVisibilityApiTest.java:127)"
  },
  "TC-TR-VIS-API-006": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-API-006",
    "ac": "AC-20",
    "method": "revokedResourceDisappearsOnRepeatedSearch",
    "status": "FAIL",
    "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting empty but was: [19098L]\nat TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:66)\n-- failure 2 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19098L, 19099L]\nbut found\n  [19098L, 19099L]\nat TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:67)"
  },
  "TC-TR-VIS-API-007": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-API-007",
    "ac": "AC-19, AC-20",
    "method": "selectorReadsDoNotChangeRequestsOrInventory",
    "status": "PASS",
    "message": ""
  },
  "TC-TR-VIS-UI-003": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-UI-003",
    "ac": "AC-20",
    "method": "cargoPickerHidesOutsideRegionResource",
    "status": "FAIL",
    "message": "Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-testid^='logistics-cargo-'][data-testid$='-option-19104']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\""
  },
  "TC-TR-VIS-UI-004": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-UI-004",
    "ac": "AC-20",
    "method": "cargoPickerRefreshesAfterResourceRevocation",
    "status": "FAIL",
    "message": "[Revoked resource must disappear from cargo suggestions] \nExpecting value to be true but was false"
  },
  "TC-TR-VIS-UI-007": {
    "run": "transport-custom-dev-r3",
    "testId": "TC-TR-VIS-UI-007",
    "ac": "AC-20",
    "method": "cargoUsesWorkspaceThenSelectedDeparture",
    "status": "FAIL",
    "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  [19108L, 19110L, 19109L]\nto contain exactly in any order:\n  [19108L, 19109L]\nbut the following elements were unexpected:\n  [19110L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)\n-- failure 2 --\nExpecting\n  [19108L, 19110L, 19109L]\nnot to contain\n  [19110L]\nbut found\n  [19110L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)"
  },
  "TC-TR-VIS-UI-006": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-UI-006",
    "ac": "AC-04, AC-07, AC-14",
    "method": "dictionaryAndMixedFieldsSubmitAndReopen",
    "status": "PASS",
    "message": ""
  },
  "TC-TR-VIS-UI-001": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-UI-001",
    "ac": "AC-19",
    "method": "fromPickerHidesOutsideRegionLocation",
    "status": "PASS",
    "message": ""
  },
  "TC-TR-VIS-UI-005": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-UI-005",
    "ac": "AC-04, AC-24, AC-14",
    "method": "hiddenNamesCanBeTypedWithoutBindingAndReopened",
    "status": "PASS",
    "message": ""
  },
  "TC-TR-VIS-UI-008": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-UI-008",
    "ac": "AC-19, AC-24",
    "method": "locationRevocationKeepsCustomInputAvailable",
    "status": "PASS",
    "message": ""
  },
  "TC-TR-VIS-UI-002": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-VIS-UI-002",
    "ac": "AC-19",
    "method": "toPickerHidesOutsideRegionLocation",
    "status": "PASS",
    "message": ""
  },
  "TC-TR-API-009": {
    "run": "transport-custom-dev-r2",
    "testId": "TC-TR-API-009",
    "ac": "AC-14",
    "method": "concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
    "status": "PASS",
    "message": ""
  }
}
```
