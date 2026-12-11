# Фактичні результати suite графа техкарт

Execution: tech-map-alternative-20261029-01; ERP dev.

Результати: {'PASS': 6, 'FAIL': 3}. Configuration failures/skips: 0.

Cleanup hooks: ['PASS', 'PASS'].

[TestNG XML](tech-map-alternative-20261029-01/testng-results.xml)

## TC-TM-GRAPH-API-003 — PASS

Метод: `actorWithoutReadPermissionIsForbidden`; час 2026-10-29T11:37:08 Europe/Kyiv; 28818 мс.

## TC-TM-GRAPH-API-002 — FAIL

Метод: `defaultAlternativeExpandsItsRecipe`; час 2026-10-29T11:37:37 Europe/Kyiv; 7663 мс.

```text
Expecting actual:
  [2933L]
to contain exactly in any order:
  [2933L, 2930L, 2929L]
but could not find the following elements:
  [2930L, 2929L]
```

## TC-TM-GRAPH-API-001 — PASS

Метод: `recursiveChainExcludesUnrelatedMaps`; час 2026-10-29T11:37:45 Europe/Kyiv; 5011 мс.

## TC-TM-GRAPH-API-004 — PASS

Метод: `scopedReaderCannotReadForeignRecipe`; час 2026-10-29T11:37:50 Europe/Kyiv; 27692 мс.

## TC-TM-GRAPH-UI-005 — FAIL

Метод: `alternativeGroupElementsHaveIndigoBorder`; час 2026-10-29T11:38:52 Europe/Kyiv; 11381 мс.

```text
Locator expected to have text: tm-graph-1e7eac86-B_1793266723402_T1
Received: tm-graph-1e7eac86-B_1793266723402_T1*

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"tech-map-graph-dialog\"]").locator(".react-flow__node[data-id='6683/6679']")
    8 × locator resolved to <div tabindex="0" role="group" data-id="6683/6679" aria-roledescription="node" data-testid="rf__node-6683/6679" aria-describedby="react-flow__node-desc-1" class="react-flow__node react-flow__node-resource selectable">…</div>
      - unexpected value "tm-graph-1e7eac86-B_1793266723402_T1*"
```

![TC-TM-GRAPH-UI-005 — default і non-default альтернативи](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-005-1.png)

![TC-TM-GRAPH-UI-005 - failure](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-005-2.png)

## TC-TM-GRAPH-UI-004 — FAIL

Метод: `defaultAlternativeGraphExpandsNestedRecipe`; час 2026-10-29T11:39:05 Europe/Kyiv; 15841 мс.

```text
Locator expected to have count: 6
Received: 4

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"tech-map-graph-dialog\"]").locator(".react-flow__node")
    8 × locator resolved to 4 elements
      - unexpected value "4"
```

![TC-TM-GRAPH-UI-004 — карта у списку](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-004-1.png)

![TC-TM-GRAPH-UI-004 — історія версій](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-004-2.png)

![TC-TM-GRAPH-UI-004 — граф default альтернативи](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-004-3.png)

![TC-TM-GRAPH-UI-004 - failure](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-004-4.png)

## TC-TM-GRAPH-UI-001 — PASS

Метод: `everyListedMapHasGraphAction`; час 2026-10-29T11:39:22 Europe/Kyiv; 15818 мс.

![TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-1e7eac86-A](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-001-1.png)

![TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-1e7eac86-A](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-001-2.png)

![TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-1e7eac86-B](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-001-3.png)

![TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-1e7eac86-B](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-001-4.png)

![TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-1e7eac86-sibling](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-001-5.png)

![TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-1e7eac86-sibling](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-001-6.png)

![TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-1e7eac86-grouped](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-001-7.png)

![TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-1e7eac86-grouped](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-001-8.png)

![TC-TM-GRAPH-UI-001 - final state](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-001-9.png)

## TC-TM-GRAPH-UI-003 — PASS

Метод: `terminalResourceAndDifferentRootStayIsolated`; час 2026-10-29T11:39:39 Europe/Kyiv; 10123 мс.

![TC-TM-GRAPH-UI-003 — сировина без техкарти](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-003-1.png)

![TC-TM-GRAPH-UI-003 — інша вибрана карта](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-003-2.png)

![TC-TM-GRAPH-UI-003 - final state](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-003-3.png)

## TC-TM-GRAPH-UI-002 — PASS

Метод: `versionsGraphShowsRecursiveNodesAndEdges`; час 2026-10-29T11:39:51 Europe/Kyiv; 9485 мс.

![TC-TM-GRAPH-UI-002 — вкладений граф](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-002-1.png)

![TC-TM-GRAPH-UI-002 - final state](tech-map-alternative-20261029-01/TC-TM-GRAPH-UI-002-2.png)
