# Фактичне виконання inventory-revert-20261124-dev

ERP dev: `https://dev.cukerochka.sbs/server`.

TestNG: {'PASS': 12, 'FAIL': 1}. Configuration failures/skips: 1.

- TC-INV-REVERT-UI-002 → confirmMovesRecordToRequestedAndPersistsAudit → **PASS**, 18711 мс.
- TC-INV-REVERT-UI-001 → confirmationCanBeDismissedWithoutMutation → **PASS**, 16180 мс.
- TC-INV-REVERT-UI-003 → previousRecordHasNoRevertAction → **PASS**, 8919 мс.
- TC-INV-REVERT-API-006 → concurrentRevertAppliesExactlyOnce → **PASS**, 8208 мс.
- TC-INV-REVERT-API-004 → rejectsPreviousAndMismatchedLocation → **PASS**, 11321 мс.
- TC-INV-REVERT-API-003 → rejectsUncountedStates → **PASS**, 4702 мс.
- TC-INV-REVERT-API-003 → rejectsUncountedStates → **PASS**, 5768 мс.
- TC-INV-REVERT-API-003 → rejectsUncountedStates → **PASS**, 4951 мс.
- TC-INV-REVERT-API-003 → rejectsUncountedStates → **PASS**, 5834 мс.
- TC-INV-REVERT-API-005 → requiresAdjustOnExactLocation → **PASS**, 24510 мс.
- TC-INV-REVERT-API-001 → restoresStockBatchesAndOnlyItsHistory → **PASS**, 7193 мс.
- TC-INV-REVERT-API-002 → sameRequestCanBeCountedAndRevertedAgain → **PASS**, 19834 мс.
- TC-INV-REVERT-API-007 → usedSurplusRejectsEntireRollback → **FAIL**, 13941 мс.
  Причина: Delete relocation failed: 400 {"errors":[{"field":"state","messages":["Це переміщення вже не можна редагувати чи видалити"]},{"field":"items[0].amount","messages":["Недостатньо залишку ресурсу 'inv-revert-8a1a5ed7-surplus_1795509392525_T1' у отримувача для скасування переміщення"]}]}

## Конфігураційні результати

- cleanupOwnedScenario: FAIL; Inventory revert cleanup failed

## UI-докази

- [TC-INV-REVERT-UI-002 — before submit](011acb3f-2d16-4d43-bb4d-5a7fd3fc70f7-attachment.png)
- [TC-INV-REVERT-UI-002 — requested with audit](94796d46-6ca5-4309-ade5-1ef143fd4b3e-attachment.png)
- [TC-INV-REVERT-UI-002 - final state](db964e49-27e7-44d3-bfe4-3385bca016f9-attachment.png)
- [TC-INV-REVERT-UI-003 — previous record unavailable](c9cdaa5c-3e2f-49cc-83dd-4e47eb61b73d-attachment.png)
- [TC-INV-REVERT-UI-003 - final state](1994abb9-f3b7-4eff-948e-b9beaadb7a18-attachment.png)
- [TC-INV-REVERT-UI-001 — confirmation before dismiss](4d6ff01d-d757-4852-8083-188dc832eadc-attachment.png)
- [TC-INV-REVERT-UI-001 - final state](52d3aede-655c-4038-9afc-232ff32d51b7-attachment.png)
