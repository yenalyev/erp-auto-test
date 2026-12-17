# Фактичні результати suite графа техкарт

Execution: tech-map-graph-dev-20261028-01; ERP dev.

Результати: {'PASS': 5, 'FAIL': 3}. Configuration failures/skips: 0.

Cleanup hooks: ['PASS', 'PASS'].

[TestNG XML](tech-map-graph-dev-20261028-01/testng-results.xml)

## TC-TM-GRAPH-API-003 — PASS

Метод: `actorWithoutReadPermissionIsForbidden`; час 2026-10-28T13:19:50 Europe/Kyiv; 22004 мс.

## TC-TM-GRAPH-API-002 — FAIL

Метод: `defaultAlternativeExpandsItsRecipe`; час 2026-10-28T13:20:12 Europe/Kyiv; 531 мс.

```text
Expecting ArrayList:
  [2869L]
to contain:
  [2866L, 2865L]
but could not find the following element(s):
  [2866L, 2865L]
```

## TC-TM-GRAPH-API-001 — PASS

Метод: `recursiveChainExcludesUnrelatedMaps`; час 2026-10-28T13:20:12 Europe/Kyiv; 5499 мс.

## TC-TM-GRAPH-API-004 — PASS

Метод: `scopedReaderCannotReadForeignRecipe`; час 2026-10-28T13:20:18 Europe/Kyiv; 20234 мс.

## TC-TM-GRAPH-UI-004 — FAIL

Метод: `defaultAlternativeGraphExpandsNestedRecipe`; час 2026-10-28T13:21:03 Europe/Kyiv; 8456 мс.

```text
Locator expected to have count: 5
Received: 3

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"tech-map-graph-dialog\"]").locator(".react-flow__node")
    9 × locator resolved to 3 elements
      - unexpected value "3"
```

![TC-TM-GRAPH-UI-004 — граф default альтернативи](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-004-1.png)

![TC-TM-GRAPH-UI-004 - failure](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-004-2.png)

## TC-TM-GRAPH-UI-001 — FAIL

Метод: `everyListedMapHasGraphAction`; час 2026-10-28T13:21:12 Europe/Kyiv; 2405 мс.

```text
Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.
```

![TC-TM-GRAPH-UI-001 — кнопки у рядках списку](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-001-1.png)

![TC-TM-GRAPH-UI-001 - failure](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-001-2.png)

## TC-TM-GRAPH-UI-003 — PASS

Метод: `terminalResourceAndDifferentRootStayIsolated`; час 2026-10-28T13:21:15 Europe/Kyiv; 8406 мс.

![TC-TM-GRAPH-UI-003 — сировина без техкарти](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-003-1.png)

![TC-TM-GRAPH-UI-003 — інша вибрана карта](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-003-2.png)

![TC-TM-GRAPH-UI-003 - final state](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-003-3.png)

## TC-TM-GRAPH-UI-002 — PASS

Метод: `versionsGraphShowsRecursiveNodesAndEdges`; час 2026-10-28T13:21:24 Europe/Kyiv; 6824 мс.

![TC-TM-GRAPH-UI-002 — вкладений граф](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-002-1.png)

![TC-TM-GRAPH-UI-002 - final state](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-002-2.png)
