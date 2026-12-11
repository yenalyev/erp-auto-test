# Фактичне виконання inventory-revert-20261126-r1

ERP dev: `https://dev.cukerochka.sbs/server`.

TestNG: {'PASS': 12, 'FAIL': 2}. Configuration failures/skips: 0.

- TC-INV-REVERT-UI-002 → confirmMovesRecordToRequestedAndPersistsAudit → **PASS**, 27628 мс.
- TC-INV-REVERT-UI-001 → confirmationCanBeDismissedWithoutMutation → **PASS**, 19690 мс.
- TC-INV-REVERT-UI-003 → previousRecordHasNoRevertAction → **PASS**, 12968 мс.
- TC-INV-REVERT-API-008 → concurrentIssueAndRevertPreserveBothDeltas → **FAIL**, 5293 мс.
  Причина: expected: 200 but was: 409
- TC-INV-REVERT-API-006 → concurrentRevertAppliesExactlyOnce → **FAIL**, 6722 мс.
  Причина: expected: {13062L=10.0, 13063L=5.0, 13064L=7.0} but was: {13062L=10.0, 13063L=8.0, 13064L=7.0}
- TC-INV-REVERT-API-004 → rejectsPreviousAndMismatchedLocation → **PASS**, 14180 мс.
- TC-INV-REVERT-API-003 → rejectsUncountedStates → **PASS**, 6781 мс.
- TC-INV-REVERT-API-003 → rejectsUncountedStates → **PASS**, 6682 мс.
- TC-INV-REVERT-API-003 → rejectsUncountedStates → **PASS**, 6270 мс.
- TC-INV-REVERT-API-003 → rejectsUncountedStates → **PASS**, 7891 мс.
- TC-INV-REVERT-API-005 → requiresAdjustOnExactLocation → **PASS**, 26120 мс.
- TC-INV-REVERT-API-001 → restoresStockBatchesAndOnlyItsHistory → **PASS**, 8918 мс.
- TC-INV-REVERT-API-002 → sameRequestCanBeCountedAndRevertedAgain → **PASS**, 22482 мс.
- TC-INV-REVERT-API-007 → usedSurplusRejectsEntireRollback → **PASS**, 12247 мс.

## Конфігураційні результати

- Помилок немає.

## UI-докази

- [TC-INV-REVERT-UI-003 — previous record unavailable](7607e006-6192-4fd9-a2bd-c50a5af2d9a6-attachment.png)
- [TC-INV-REVERT-UI-003 - final state](b3d2ee9f-f2ba-4b10-8a41-a436378ba07c-attachment.png)
- [TC-INV-REVERT-UI-002 — before submit](bdf054a7-abf7-4f3c-879c-588f82ee44ba-attachment.png)
- [TC-INV-REVERT-UI-002 — requested with audit](0539b8b9-95ac-4432-bfc5-b1ccb0689ef4-attachment.png)
- [TC-INV-REVERT-UI-002 - final state](f15b9fdc-9f4f-47e1-9e42-c492164e3fd3-attachment.png)
- [TC-INV-REVERT-UI-001 — confirmation before dismiss](7cc0eb2d-5316-407e-8b4f-cc5b17fca7ba-attachment.png)
- [TC-INV-REVERT-UI-001 - final state](44fed130-acbc-4882-8731-a7aaa19611bf-attachment.png)
