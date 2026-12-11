# Фактичні результати suite графа техкарт

Execution: tech-map-graph-dev-20261028-02; ERP dev.

Результати: {'FAIL': 1}. Configuration failures/skips: 0.

Cleanup hooks: ['PASS'].

[TestNG XML](tech-map-graph-dev-20261028-02/testng-results.xml)

## TC-TM-GRAPH-UI-001 — FAIL

Метод: `everyListedMapHasGraphAction`; час 2026-10-28T13:24:20 Europe/Kyiv; 8316 мс.

```text
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("table tbody tr").filter(new Locator.FilterOptions().setHas(getByText("tm-graph-afc39e00-A", new Page.GetByTextOptions().setExact(true)))).getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(Pattern.compile("[Гг]раф|[Дд]ерев")))
```

![TC-TM-GRAPH-UI-001 — кнопки у рядках списку](tech-map-graph-dev-20261028-02/TC-TM-GRAPH-UI-001-1.png)

![TC-TM-GRAPH-UI-001 - failure](tech-map-graph-dev-20261028-02/TC-TM-GRAPH-UI-001-2.png)
