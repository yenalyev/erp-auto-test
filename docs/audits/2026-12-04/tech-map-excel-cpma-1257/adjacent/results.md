# TestNG і Allure — adjacent

total=4, passed=2, failed=2, skipped=0

- `anonymousCannotDownloadResourceIds` — **PASS** (1512 мс).
- `idIsFirstColumnAndLegacyHeadersArePreserved` — **PASS** (19793 мс).
- `idsMatchResourcesAndDoNotShiftMetadata` — **FAIL** (12906 мс).
- `resourcesDownloadHasIdAsFirstColumn` — **FAIL** (24211 мс).

У завантаженому через UI XLSX на аркуші `Словник ресурсів` ID `6346` записано в клітинках `A3817` та `A5760`. Перевірка унікальності впала й у прямому API-експорті.

## TC-RES-XLS-ID-UI-001 — FAILED

```text
[No duplicated resource ID 6346] 
Expecting value to be true but was false
```


## TC-RES-XLS-ID-API-001 — PASSED


## TC-RES-XLS-ID-API-002 — FAILED

```text
[No duplicated resource ID 6346] 
Expecting value to be true but was false
```


## TC-RES-XLS-ID-API-003 — PASSED

