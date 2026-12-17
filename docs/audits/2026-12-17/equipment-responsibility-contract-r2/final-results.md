# Актуальні результати після уточнення контракту

Цільовий ретест: **2 PASS / 1 FAIL / 0 SKIP**, cleanup 3/3 PASS, configuration failures=0.

Разом із чинними попередніми доказами: **12 PASS / 4 FAIL / 0 SKIP** для 16 активних кейсів; з них 1 PASS — локальна міграція. Це не новий повний прогін усіх 16 кейсів. Окремо 2 DRAFT та 3 DEPRECATED; виключені кейси не зараховані в PASS.

| TC | AC | Метод | Статус | Доказ |
|---|---|---|---|---|
| TC-EQU-RESP-API-001 | AC-01 | `filteredSelectionUpdatesOnlyMarkedAsset` | PASS | [доказ](../equipment-responsibility-r1/equipment-responsibility-filtered-r8/evidence.md) |
| TC-EQU-RESP-API-002 | AC-01 | `responsibleLifecyclePreservesTemporaryUse` | PASS | [доказ](../equipment-responsibility-r1/equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-API-003 | AC-02 | `serviceCannotAssignOrReturnTemporaryUse` | PASS | [доказ](../equipment-responsibility-r1/equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-API-004 | AC-03 | `locationOwnerCanUseUnmarkedButCannotChangeResponsible` | PASS | [доказ](../equipment-responsibility-r1/equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-API-005 | AC-07 | `removingServicePreservesBothPeople` | PASS | [доказ](equipment-responsibility-contract-dev-r9/evidence.md) |
| TC-EQU-RESP-API-006 | AC-06 | `returnAllowsRelocationAndKeepsResponsible` | PASS | [доказ](../equipment-responsibility-r1/equipment-responsibility-dev-r3/evidence.md) |
| TC-EQU-RESP-API-007 | AC-10 | `candidatesAndIndependentFilters` | PASS | [доказ](../equipment-responsibility-r1/equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-API-008 | AC-11 | `concurrentIndependentFieldsDoNotLoseUpdates` | PASS | [доказ](../equipment-responsibility-r1/equipment-responsibility-dev-r3/evidence.md) |
| TC-EQU-RESP-UI-001 | AC-01 | `serviceBulkHasResponsibleAndMixedWarning` | FAIL | [доказ](../equipment-responsibility-r1/equipment-responsibility-bulk-r7/evidence.md) |
| TC-EQU-RESP-UI-002 | AC-03 | `ownerBulkOmitsResponsibleAndPreservesIt` | PASS | [доказ](equipment-responsibility-contract-dev-r9/evidence.md) |
| TC-EQU-RESP-UI-003 | AC-04 | `columnsAndIndependentUiFilters` | FAIL | [доказ](../equipment-responsibility-r1/equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-UI-004 | AC-04 | `downloadedExcelContainsBothPeopleInTheirColumns` | FAIL | [доказ](../equipment-responsibility-r1/equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-UI-009 | AC-03 | `ownerBulkAssignsAndClearsTemporaryUse` | FAIL | [доказ](equipment-responsibility-contract-dev-r9/evidence.md) |
| TC-EQU-RESP-MIG-001 | AC-12 | `responsibleMigrationPreservesLegacyTemporaryUse` | PASS | [доказ](../equipment-responsibility-r1/equipment-responsibility-migration-r1/evidence.md) |
| TC-EQU-RESP-API-009 | AC-10 | `onlyOwnerAndAdminCreatePeople` | PASS | [доказ](../equipment-responsibility-r1/equipment-responsibility-person-r5/evidence.md) |
| TC-EQU-RESP-API-010 | AC-01 | `serviceCannotSetResponsibleOnUnmarkedAsset` | PASS | [доказ](../equipment-responsibility-r1/equipment-responsibility-person-r5/evidence.md) |

```json
{
  "latest": {
    "TC-EQU-RESP-UI-003": {
      "id": "TC-EQU-RESP-UI-003",
      "method": "columnsAndIndependentUiFilters",
      "status": "FAIL",
      "run": "equipment-responsibility-role-r4",
      "startedAt": "2026-12-17T13:29:10 EET",
      "evidence": "equipment-responsibility-role-r4/evidence.md"
    },
    "TC-EQU-RESP-UI-004": {
      "id": "TC-EQU-RESP-UI-004",
      "method": "downloadedExcelContainsBothPeopleInTheirColumns",
      "status": "FAIL",
      "run": "equipment-responsibility-role-r4",
      "startedAt": "2026-12-17T13:29:40 EET",
      "evidence": "equipment-responsibility-role-r4/evidence.md"
    },
    "TC-EQU-RESP-UI-002": {
      "id": "TC-EQU-RESP-UI-002",
      "method": "ownerBulkOmitsResponsibleAndPreservesIt",
      "status": "PASS",
      "run": "equipment-responsibility-contract-dev-r9",
      "startedAt": "2026-12-17T14:38:36 EET",
      "evidence": "equipment-responsibility-contract-dev-r9/evidence.md"
    },
    "TC-EQU-RESP-UI-001": {
      "id": "TC-EQU-RESP-UI-001",
      "method": "serviceBulkHasResponsibleAndMixedWarning",
      "status": "FAIL",
      "run": "equipment-responsibility-bulk-r7",
      "startedAt": "2026-12-17T13:38:16 EET",
      "evidence": "equipment-responsibility-bulk-r7/evidence.md"
    },
    "TC-EQU-RESP-API-007": {
      "id": "TC-EQU-RESP-API-007",
      "method": "candidatesAndIndependentFilters",
      "status": "PASS",
      "run": "equipment-responsibility-role-r4",
      "startedAt": "2026-12-17T13:25:52 EET",
      "evidence": "equipment-responsibility-role-r4/evidence.md"
    },
    "TC-EQU-RESP-API-008": {
      "id": "TC-EQU-RESP-API-008",
      "method": "concurrentIndependentFieldsDoNotLoseUpdates",
      "status": "PASS",
      "run": "equipment-responsibility-dev-r3",
      "startedAt": "2026-12-17T13:22:58 EET",
      "evidence": "equipment-responsibility-dev-r3/evidence.md"
    },
    "TC-EQU-RESP-API-004": {
      "id": "TC-EQU-RESP-API-004",
      "method": "locationOwnerCanUseUnmarkedButCannotChangeResponsible",
      "status": "PASS",
      "run": "equipment-responsibility-role-r4",
      "startedAt": "2026-12-17T13:26:40 EET",
      "evidence": "equipment-responsibility-role-r4/evidence.md"
    },
    "TC-EQU-RESP-API-001": {
      "id": "TC-EQU-RESP-API-001",
      "method": "filteredSelectionUpdatesOnlyMarkedAsset",
      "status": "PASS",
      "run": "equipment-responsibility-filtered-r8",
      "startedAt": "2026-12-17T13:45:04 EET",
      "evidence": "equipment-responsibility-filtered-r8/evidence.md"
    },
    "TC-EQU-RESP-API-005": {
      "id": "TC-EQU-RESP-API-005",
      "method": "removingServicePreservesBothPeople",
      "status": "PASS",
      "run": "equipment-responsibility-contract-dev-r9",
      "startedAt": "2026-12-17T14:37:17 EET",
      "evidence": "equipment-responsibility-contract-dev-r9/evidence.md"
    },
    "TC-EQU-RESP-API-002": {
      "id": "TC-EQU-RESP-API-002",
      "method": "responsibleLifecyclePreservesTemporaryUse",
      "status": "PASS",
      "run": "equipment-responsibility-role-r4",
      "startedAt": "2026-12-17T13:28:00 EET",
      "evidence": "equipment-responsibility-role-r4/evidence.md"
    },
    "TC-EQU-RESP-API-006": {
      "id": "TC-EQU-RESP-API-006",
      "method": "returnAllowsRelocationAndKeepsResponsible",
      "status": "PASS",
      "run": "equipment-responsibility-dev-r3",
      "startedAt": "2026-12-17T13:25:22 EET",
      "evidence": "equipment-responsibility-dev-r3/evidence.md"
    },
    "TC-EQU-RESP-API-003": {
      "id": "TC-EQU-RESP-API-003",
      "method": "serviceCannotAssignOrReturnTemporaryUse",
      "status": "PASS",
      "run": "equipment-responsibility-role-r4",
      "startedAt": "2026-12-17T13:28:37 EET",
      "evidence": "equipment-responsibility-role-r4/evidence.md"
    },
    "TC-EQU-RESP-MIG-001": {
      "id": "TC-EQU-RESP-MIG-001",
      "method": "responsibleMigrationPreservesLegacyTemporaryUse",
      "status": "PASS",
      "run": "equipment-responsibility-migration-r1",
      "startedAt": "2026-12-17T13:23:16 EET",
      "evidence": "equipment-responsibility-migration-r1/evidence.md"
    },
    "TC-EQU-RESP-API-009": {
      "id": "TC-EQU-RESP-API-009",
      "method": "onlyOwnerAndAdminCreatePeople",
      "status": "PASS",
      "run": "equipment-responsibility-person-r5",
      "startedAt": "2026-12-17T13:30:56 EET",
      "evidence": "equipment-responsibility-person-r5/evidence.md"
    },
    "TC-EQU-RESP-API-010": {
      "id": "TC-EQU-RESP-API-010",
      "method": "serviceCannotSetResponsibleOnUnmarkedAsset",
      "status": "PASS",
      "run": "equipment-responsibility-person-r5",
      "startedAt": "2026-12-17T13:31:47 EET",
      "evidence": "equipment-responsibility-person-r5/evidence.md"
    },
    "TC-EQU-RESP-UI-009": {
      "id": "TC-EQU-RESP-UI-009",
      "method": "ownerBulkAssignsAndClearsTemporaryUse",
      "status": "FAIL",
      "run": "equipment-responsibility-contract-dev-r9",
      "startedAt": "2026-12-17T14:37:42 EET",
      "evidence": "equipment-responsibility-contract-dev-r9/evidence.md"
    }
  },
  "counts": {
    "FAIL": 4,
    "PASS": 12
  },
  "retired": [
    "TC-EQU-RESP-UI-005",
    "TC-EQU-RESP-UI-006",
    "TC-EQU-RESP-UI-007"
  ],
  "newRunSummary": {
    "ignored": "0",
    "total": "3",
    "passed": "2",
    "failed": "1",
    "skipped": "0"
  }
}
```
