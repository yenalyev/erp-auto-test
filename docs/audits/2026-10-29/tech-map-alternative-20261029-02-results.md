# Фактичні результати suite графа техкарт

Execution: tech-map-alternative-20261029-02; ERP dev.

Результати: {'FAIL': 1}. Configuration failures/skips: 0.

Cleanup hooks: ['PASS'].

[TestNG XML](tech-map-alternative-20261029-02/testng-results.xml)

## TC-TM-GRAPH-UI-005 — FAIL

Метод: `alternativeGroupElementsHaveIndigoBorder`; час 2026-10-29T12:25:28 Europe/Kyiv; 9783 мс.

```text
Locator expected to have text matching regex: ^\Qtm-graph-c1758639-B_1793269519319_T1\E\s*\*?$
Received: tm-graph-c1758639-B_1793269519319_T1*

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"tech-map-graph-dialog\"]").locator(".react-flow__node[data-id='6743/6739']")
    9 × locator resolved to <div tabindex="0" role="group" data-id="6743/6739" aria-roledescription="node" data-testid="rf__node-6743/6739" aria-describedby="react-flow__node-desc-1" class="react-flow__node react-flow__node-resource selectable">…</div>
      - unexpected value "tm-graph-c1758639-B_1793269519319_T1*"
```

![TC-TM-GRAPH-UI-005 — default і non-default альтернативи](tech-map-alternative-20261029-02/TC-TM-GRAPH-UI-005-1.png)

![TC-TM-GRAPH-UI-005 - failure](tech-map-alternative-20261029-02/TC-TM-GRAPH-UI-005-2.png)
