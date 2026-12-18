# Actual results — ext-r1

```json
{
  "testng": {
    "ignored": "0",
    "total": "15",
    "passed": "12",
    "failed": "3",
    "skipped": "0"
  },
  "configurationFailures": [],
  "cleanup": [
    [
      "cleanupDisassembly",
      "PASS"
    ],
    [
      "cleanupDisassembly",
      "PASS"
    ]
  ],
  "results": [
    {
      "testCaseId": "TC-RVW-DIS-UI-003",
      "status": "FAIL",
      "durationMs": 18113,
      "executedAt": "2026-12-18T12:17:02",
      "errorMessage": "Locator expected to contain text: ≈ 1,5\nReceived: ДатаВідправникОтримувачГотова продукціяСкладові (Сировина)НакладнаСтатус18.12.2026rvw-dis-fba82d41-production-loc_1797588972034_T1rvw-dis-fba82d41-recipient-loc_1797588972530_T1rvw-dis-fba82d41-nested-leaf_1797588993373_T122,5 штrvw-dis-fba82d41-nested-whole_1797588992438_T1≈ 2 штЗ розбору↳ rvw-dis-fba82d41-nested-middle_1797588992878_T1≈ 5 шт↳ rvw-dis-fba82d41-nested-leaf_1797588993373_T122,5 шт№200146В дорозі\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"table\")\n    9 × locator resolved to <table class=\"w-full text-sm\">…</table>\n      - unexpected value \"ДатаВідправникОтримувачГотова продукціяСкладові (Сировина)НакладнаСтатус18.12.2026rvw-dis-fba82d41-production-loc_1797588972034_T1rvw-dis-fba82d41-recipient-loc_1797588972530_T1rvw-dis-fba82d41-nested-leaf_1797588993373_T122,5 штrvw-dis-fba82d41-nested-whole_1797588992438_T1≈ 2 штЗ розбору↳ rvw-dis-fba82d41-nested-middle_1797588992878_T1≈ 5 шт↳ rvw-dis-fba82d41-nested-leaf_1797588993373_T122,5 шт№200146В дорозі\""
    },
    {
      "testCaseId": "TC-RVW-DIS-UI-004",
      "status": "PASS",
      "durationMs": 11080,
      "executedAt": "2026-12-18T12:17:22",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-UI-001",
      "status": "PASS",
      "durationMs": 9264,
      "executedAt": "2026-12-18T12:17:35",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-UI-002",
      "status": "PASS",
      "durationMs": 10457,
      "executedAt": "2026-12-18T12:17:45",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-API-007",
      "status": "PASS",
      "durationMs": 4759,
      "executedAt": "2026-12-18T12:15:01",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-API-004",
      "status": "PASS",
      "durationMs": 3333,
      "executedAt": "2026-12-18T12:15:06",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-API-003",
      "status": "PASS",
      "durationMs": 5578,
      "executedAt": "2026-12-18T12:15:09",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-API-011",
      "status": "FAIL",
      "durationMs": 1710,
      "executedAt": "2026-12-18T12:15:15",
      "errorMessage": "Expecting actual:\n  0.06667\nto be close to:\n  0.06666666666666667\nby less than 1E-12 but difference was 0.00000333333333333.\n(a difference of exactly 1E-12 being considered valid)"
    },
    {
      "testCaseId": "TC-RVW-DIS-API-010",
      "status": "PASS",
      "durationMs": 4944,
      "executedAt": "2026-12-18T12:15:16",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-API-009",
      "status": "PASS",
      "durationMs": 5461,
      "executedAt": "2026-12-18T12:15:21",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-API-006",
      "status": "PASS",
      "durationMs": 4208,
      "executedAt": "2026-12-18T12:15:27",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-API-005",
      "status": "PASS",
      "durationMs": 4535,
      "executedAt": "2026-12-18T12:15:31",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-API-001",
      "status": "PASS",
      "durationMs": 3977,
      "executedAt": "2026-12-18T12:15:36",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-API-008",
      "status": "FAIL",
      "durationMs": 2255,
      "executedAt": "2026-12-18T12:15:40",
      "errorMessage": "Expected size: 1 but was: 0 in:\n[]"
    },
    {
      "testCaseId": "TC-RVW-DIS-API-002",
      "status": "PASS",
      "durationMs": 3356,
      "executedAt": "2026-12-18T12:15:42",
      "errorMessage": null
    }
  ]
}
```
