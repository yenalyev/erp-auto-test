# Фактичне виконання inventory-revert-20261124-compatible

ERP dev: `https://dev.cukerochka.sbs/server`.

TestNG: {'FAIL': 2}. Configuration failures/skips: 0.

- TC-INV-REVERT-API-008 → concurrentIssueAndRevertPreserveBothDeltas → **FAIL**, 8521 мс.
  Причина: Delete relocation failed: 400 {"errors":[{"field":"state","messages":["Це переміщення вже не можна редагувати чи видалити"]}]}
- TC-INV-REVERT-API-007 → usedSurplusRejectsEntireRollback → **FAIL**, 11040 мс.
  Причина: Delete relocation failed: 400 {"errors":[{"field":"state","messages":["Це переміщення вже не можна редагувати чи видалити"]}]}

## Конфігураційні результати

- Помилок немає.

## UI-докази

