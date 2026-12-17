> Історичний стан до останнього уточнення користувача 17.12.2026. Актуальні вимоги, виключені кейси та результати: [r2](../equipment-responsibility-contract-r2/final-results.md).

# Підсумок фактичних виконань

Останній результат кожного TC: **10 PASS, 6 FAIL, 0 SKIP**; 1 PASS — локальна міграція, ERP dev — 9 PASS / 6 FAIL. API-001 повторено після уточнення користувача: форма відсіює сторонні ID; збереження відфільтрованого payload PASS. Історичний FAIL 404 не є дефектом продукту.

| TC | AC | Метод | Результат | Доказ |
|---|---|---|---|---|
| TC-EQU-RESP-API-001 | AC-01 | `filteredSelectionUpdatesOnlyMarkedAsset` | PASS | [equipment-responsibility-filtered-r8](equipment-responsibility-filtered-r8/evidence.md) |
| TC-EQU-RESP-API-002 | AC-01 | `responsibleLifecyclePreservesTemporaryUse` | PASS | [equipment-responsibility-role-r4](equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-API-003 | AC-02 | `serviceCannotAssignOrReturnTemporaryUse` | PASS | [equipment-responsibility-role-r4](equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-API-004 | AC-03 | `locationOwnerCanUseUnmarkedButCannotChangeResponsible` | PASS | [equipment-responsibility-role-r4](equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-API-005 | AC-07 | `removingServiceClearsOnlyResponsible` | FAIL | [equipment-responsibility-dev-r3](equipment-responsibility-dev-r3/evidence.md) |
| TC-EQU-RESP-API-006 | AC-06 | `returnAllowsRelocationAndKeepsResponsible` | PASS | [equipment-responsibility-dev-r3](equipment-responsibility-dev-r3/evidence.md) |
| TC-EQU-RESP-API-007 | AC-10 | `candidatesAndIndependentFilters` | PASS | [equipment-responsibility-role-r4](equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-API-008 | AC-11 | `concurrentIndependentFieldsDoNotLoseUpdates` | PASS | [equipment-responsibility-dev-r3](equipment-responsibility-dev-r3/evidence.md) |
| TC-EQU-RESP-UI-001 | AC-01 | `serviceBulkHasResponsibleAndMixedWarning` | FAIL | [equipment-responsibility-bulk-r7](equipment-responsibility-bulk-r7/evidence.md) |
| TC-EQU-RESP-UI-002 | AC-03 | `ownerBulkShowsReadOnlyResponsibleAndTemporaryUse` | FAIL | [equipment-responsibility-role-r4](equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-UI-003 | AC-04 | `columnsAndIndependentUiFilters` | FAIL | [equipment-responsibility-role-r4](equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-UI-004 | AC-04 | `downloadedExcelContainsBothPeopleInTheirColumns` | FAIL | [equipment-responsibility-role-r4](equipment-responsibility-role-r4/evidence.md) |
| TC-EQU-RESP-UI-005 | AC-08 | `serviceCanOpenNewPersonRequestForm` | FAIL | [equipment-responsibility-ui-r6](equipment-responsibility-ui-r6/evidence.md) |
| TC-EQU-RESP-MIG-001 | AC-12 | `responsibleMigrationPreservesLegacyTemporaryUse` | PASS | [equipment-responsibility-migration-r1](equipment-responsibility-migration-r1/evidence.md) |
| TC-EQU-RESP-API-009 | AC-10 | `onlyOwnerAndAdminCreatePeople` | PASS | [equipment-responsibility-person-r5](equipment-responsibility-person-r5/evidence.md) |
| TC-EQU-RESP-API-010 | AC-01 | `serviceCannotSetResponsibleOnUnmarkedAsset` | PASS | [equipment-responsibility-person-r5](equipment-responsibility-person-r5/evidence.md) |

42/42 конфігурацій cleanup завершились PASS; manifest errors=0. Міграційний контейнер видалено автоматично.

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
      "method": "ownerBulkShowsReadOnlyResponsibleAndTemporaryUse",
      "status": "FAIL",
      "run": "equipment-responsibility-role-r4",
      "startedAt": "2026-12-17T13:30:02 EET",
      "evidence": "equipment-responsibility-role-r4/evidence.md"
    },
    "TC-EQU-RESP-UI-001": {
      "id": "TC-EQU-RESP-UI-001",
      "method": "serviceBulkHasResponsibleAndMixedWarning",
      "status": "FAIL",
      "run": "equipment-responsibility-bulk-r7",
      "startedAt": "2026-12-17T13:38:16 EET",
      "evidence": "equipment-responsibility-bulk-r7/evidence.md"
    },
    "TC-EQU-RESP-UI-005": {
      "id": "TC-EQU-RESP-UI-005",
      "method": "serviceCanOpenNewPersonRequestForm",
      "status": "FAIL",
      "run": "equipment-responsibility-ui-r6",
      "startedAt": "2026-12-17T13:37:08 EET",
      "evidence": "equipment-responsibility-ui-r6/evidence.md"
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
      "method": "removingServiceClearsOnlyResponsible",
      "status": "FAIL",
      "run": "equipment-responsibility-dev-r3",
      "startedAt": "2026-12-17T13:24:28 EET",
      "evidence": "equipment-responsibility-dev-r3/evidence.md"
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
    }
  },
  "counts": {
    "FAIL": 6,
    "PASS": 10
  },
  "history": [
    {
      "run": "equipment-responsibility-dev-r2",
      "ignored": "0",
      "total": "13",
      "passed": "0",
      "failed": "5",
      "skipped": "8"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "ignored": "0",
      "total": "13",
      "passed": "2",
      "failed": "11",
      "skipped": "0"
    },
    {
      "run": "equipment-responsibility-migration-r1",
      "ignored": "0",
      "total": "1",
      "passed": "1",
      "failed": "0",
      "skipped": "0"
    },
    {
      "run": "equipment-responsibility-role-r4",
      "ignored": "0",
      "total": "10",
      "passed": "4",
      "failed": "6",
      "skipped": "0"
    },
    {
      "run": "equipment-responsibility-person-r5",
      "ignored": "0",
      "total": "2",
      "passed": "2",
      "failed": "0",
      "skipped": "0"
    },
    {
      "run": "equipment-responsibility-ui-r6",
      "ignored": "0",
      "total": "2",
      "passed": "0",
      "failed": "2",
      "skipped": "0"
    },
    {
      "run": "equipment-responsibility-bulk-r7",
      "ignored": "0",
      "total": "1",
      "passed": "0",
      "failed": "1",
      "skipped": "0"
    },
    {
      "run": "equipment-responsibility-filtered-r8",
      "ignored": "0",
      "total": "1",
      "passed": "1",
      "failed": "0",
      "skipped": "0"
    }
  ],
  "cleanupConfigurations": [
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r2",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-dev-r3",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-role-r4",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-role-r4",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-role-r4",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-role-r4",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-role-r4",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-role-r4",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-role-r4",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-role-r4",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-role-r4",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-role-r4",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-person-r5",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-person-r5",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-ui-r6",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-ui-r6",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-bulk-r7",
      "status": "PASS"
    },
    {
      "run": "equipment-responsibility-filtered-r8",
      "status": "PASS"
    }
  ]
}
```
