# Фактичні результати suite графа техкарт

Execution: tech-map-indigo-dev-20261028-01; ERP dev.

Результати: {'PASS': 7, 'FAIL': 2}. Configuration failures/skips: 0.

Cleanup hooks: ['PASS', 'PASS'].

[TestNG XML](tech-map-indigo-dev-20261028-01/testng-results.xml)

## TC-TM-GRAPH-API-003 — PASS

Метод: `actorWithoutReadPermissionIsForbidden`; час 2026-10-28T16:35:56 Europe/Kyiv; 28557 мс.

## TC-TM-GRAPH-API-002 — FAIL

Метод: `defaultAlternativeExpandsItsRecipe`; час 2026-10-28T16:36:25 Europe/Kyiv; 548 мс.

```text
Expecting ArrayList:
  [2910L]
to contain:
  [2907L, 2906L]
but could not find the following element(s):
  [2907L, 2906L]
```

## TC-TM-GRAPH-API-001 — PASS

Метод: `recursiveChainExcludesUnrelatedMaps`; час 2026-10-28T16:36:25 Europe/Kyiv; 5389 мс.

## TC-TM-GRAPH-API-004 — PASS

Метод: `scopedReaderCannotReadForeignRecipe`; час 2026-10-28T16:36:31 Europe/Kyiv; 27957 мс.

## TC-TM-GRAPH-UI-005 — PASS

Метод: `alternativeGroupElementsHaveIndigoBorder`; час 2026-10-28T16:37:27 Europe/Kyiv; 15328 мс.

![TC-TM-GRAPH-UI-005 — default і non-default альтернативи](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-005-1.png)

![TC-TM-GRAPH-UI-005 — звичайна незалежна карта](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-005-2.png)

![TC-TM-GRAPH-UI-005 — повторне відкриття](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-005-3.png)

![TC-TM-GRAPH-UI-005 - final state](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-005-4.png)

## TC-TM-GRAPH-UI-004 — FAIL

Метод: `defaultAlternativeGraphExpandsNestedRecipe`; час 2026-10-28T16:37:45 Europe/Kyiv; 9682 мс.

```text
Locator expected to have count: 5
Received: 4

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"tech-map-graph-dialog\"]").locator(".react-flow__node")
    9 × locator resolved to 4 elements
      - unexpected value "4"
```

![TC-TM-GRAPH-UI-004 — граф default альтернативи](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-004-1.png)

![TC-TM-GRAPH-UI-004 - failure](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-004-2.png)

## TC-TM-GRAPH-UI-001 — PASS

Метод: `everyListedMapHasGraphAction`; час 2026-10-28T16:37:56 Europe/Kyiv; 17465 мс.

![TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-344cecd7-A](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-001-1.png)

![TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-344cecd7-A](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-001-2.png)

![TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-344cecd7-B](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-001-3.png)

![TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-344cecd7-B](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-001-4.png)

![TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-344cecd7-sibling](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-001-5.png)

![TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-344cecd7-sibling](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-001-6.png)

![TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-344cecd7-grouped](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-001-7.png)

![TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-344cecd7-grouped](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-001-8.png)

![TC-TM-GRAPH-UI-001 - final state](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-001-9.png)

## TC-TM-GRAPH-UI-003 — PASS

Метод: `terminalResourceAndDifferentRootStayIsolated`; час 2026-10-28T16:38:15 Europe/Kyiv; 10674 мс.

![TC-TM-GRAPH-UI-003 — сировина без техкарти](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-003-1.png)

![TC-TM-GRAPH-UI-003 — інша вибрана карта](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-003-2.png)

![TC-TM-GRAPH-UI-003 - final state](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-003-3.png)

## TC-TM-GRAPH-UI-002 — PASS

Метод: `versionsGraphShowsRecursiveNodesAndEdges`; час 2026-10-28T16:38:27 Europe/Kyiv; 8379 мс.

![TC-TM-GRAPH-UI-002 — вкладений граф](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-002-1.png)

![TC-TM-GRAPH-UI-002 - final state](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-002-2.png)
