# final-coverage

```json
{
  "uniqueCases": 14,
  "counts": {
    "PASS": 11,
    "FAIL": 3
  },
  "results": [
    {
      "testId": "TC-BIR-API-001",
      "ac": "AC-01",
      "method": "creationPermissionIsScoped",
      "status": "PASS",
      "evidence": "api-final-results.md",
      "startedAt": "2026-11-25T09:36:21 EET",
      "durationMs": 20104
    },
    {
      "testId": "TC-BIR-API-002",
      "ac": "AC-02",
      "method": "suppliersAndSourcesStayInBattalion",
      "status": "PASS",
      "evidence": "api-final-results.md",
      "startedAt": "2026-11-25T09:38:19 EET",
      "durationMs": 4375
    },
    {
      "testId": "TC-BIR-API-003",
      "ac": "AC-04",
      "method": "stockIsVisibleWithoutSupplierInventoryGrant",
      "status": "PASS",
      "evidence": "api-final-results.md",
      "startedAt": "2026-11-25T09:38:02 EET",
      "durationMs": 17213
    },
    {
      "testId": "TC-BIR-API-004",
      "ac": "AC-06, AC-07",
      "method": "commentsAndListsPersist",
      "status": "PASS",
      "evidence": "api-final-results.md",
      "startedAt": "2026-11-25T09:35:24 EET",
      "durationMs": 6122
    },
    {
      "testId": "TC-BIR-API-005",
      "ac": "AC-05",
      "method": "invalidAndStaleAmountsAreAtomic",
      "status": "FAIL",
      "evidence": "api-final-results.md",
      "startedAt": "2026-11-25T09:37:07 EET",
      "durationMs": 32464
    },
    {
      "testId": "TC-BIR-API-006",
      "ac": "AC-07",
      "method": "declineNeedsReasonAndResponderPermission",
      "status": "PASS",
      "evidence": "api-final-results.md",
      "startedAt": "2026-11-25T09:36:42 EET",
      "durationMs": 23378
    },
    {
      "testId": "TC-BIR-API-007",
      "ac": "AC-07",
      "method": "shipAndReceiveChangeOnlyParticipantStock",
      "status": "PASS",
      "evidence": "api-final-results.md",
      "startedAt": "2026-11-25T09:37:42 EET",
      "durationMs": 19285
    },
    {
      "testId": "TC-BIR-API-008",
      "ac": "AC-08",
      "method": "concurrentCompatibleRequestsKeepDistinctIds",
      "status": "PASS",
      "evidence": "api-final-results.md",
      "startedAt": "2026-11-25T09:35:35 EET",
      "durationMs": 19528
    },
    {
      "testId": "TC-BIR-API-009",
      "ac": "AC-08",
      "method": "concurrentShipmentsCannotOverspendStock",
      "status": "PASS",
      "evidence": "api-final-results.md",
      "startedAt": "2026-11-25T09:35:57 EET",
      "durationMs": 19700
    },
    {
      "testId": "TC-BIR-UI-001",
      "ac": "AC-03, AC-01, AC-02, AC-04, AC-06",
      "method": "createFiltersStockAndComment",
      "status": "PASS",
      "evidence": "ui-create-final-results.md",
      "startedAt": "2026-11-25T09:51:36 EET",
      "durationMs": 25353
    },
    {
      "testId": "TC-BIR-UI-002",
      "ac": "AC-05",
      "method": "formRejectsAmountAboveSupplierStock",
      "status": "FAIL",
      "evidence": "ui-base-results.md",
      "startedAt": "2026-11-25T09:39:57 EET",
      "durationMs": 18508
    },
    {
      "testId": "TC-BIR-UI-003",
      "ac": "AC-07",
      "method": "incomingRequestCanBeDeclinedWithReason",
      "status": "PASS",
      "evidence": "ui-base-results.md",
      "startedAt": "2026-11-25T09:40:19 EET",
      "durationMs": 20080
    },
    {
      "testId": "TC-BIR-UI-004",
      "ac": "AC-07",
      "method": "incomingRequestOpensShipmentWithSavedLines",
      "status": "PASS",
      "evidence": "ui-retest-results.md",
      "startedAt": "2026-11-25T09:46:51 EET",
      "durationMs": 22615
    },
    {
      "testId": "TC-BIR-UI-005",
      "ac": "AC-01, AC-07",
      "method": "requestOnlyPermissionsOpenRequestsTab",
      "status": "FAIL",
      "evidence": "ui-base-results.md",
      "startedAt": "2026-11-25T09:41:07 EET",
      "durationMs": 40719
    }
  ]
}
```
