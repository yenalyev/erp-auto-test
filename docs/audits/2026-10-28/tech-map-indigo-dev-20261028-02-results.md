# Фактичні результати suite графа техкарт

Execution: tech-map-indigo-dev-20261028-02; ERP dev.

Результати: {'FAIL': 1}. Configuration failures/skips: 0.

Cleanup hooks: ['PASS'].

[TestNG XML](tech-map-indigo-dev-20261028-02/testng-results.xml)

## TC-TM-GRAPH-UI-004 — FAIL

Метод: `defaultAlternativeGraphExpandsNestedRecipe`; час 2026-10-28T16:52:36 Europe/Kyiv; 12858 мс.

```text
Locator expected to have count: 6
Received: 4

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"tech-map-graph-dialog\"]").locator(".react-flow__node")
    8 × locator resolved to 4 elements
      - unexpected value "4"
```

![TC-TM-GRAPH-UI-004 — граф default альтернативи](tech-map-indigo-dev-20261028-02/TC-TM-GRAPH-UI-004-1.png)

![TC-TM-GRAPH-UI-004 - failure](tech-map-indigo-dev-20261028-02/TC-TM-GRAPH-UI-004-2.png)
