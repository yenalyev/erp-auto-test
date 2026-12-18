# UI execution — cpma-1277-ui-dev-r2

TestNG: `{'passed': '0', 'failed': '1', 'skipped': '0'}`.

Configuration: `[('globalSetup', 'PASS'), ('baseTestClassSetup', 'PASS'), ('arrange', 'PASS'), ('testSetup', 'PASS'), ('uiTestTeardown', 'PASS'), ('testTeardown', 'PASS'), ('cleanup', 'PASS'), ('classTeardown', 'PASS'), ('globalTeardown', 'PASS')]`.

```text
Locator expected to have value: 1.25
Received: 0.5

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"resource-usage-row-18796-total\"]")
    9 × locator resolved to <input step="any" required="" value="0.5" min="0.00001" type="number" data-slot="input" data-testid="resource-usage-row-18796-total" class="min-w-0 h-8 px-2.5 py-1 outline-none rounded-[4px] border border-input bg-transparent md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 aria-invalid:ring-[3px] aria-invalid:border-destructive dark:bg-input/30 dark:aria-invalid:ring-destructive/40 dark:aria-invalid:border-destructive/50 dark:disabled…/>
      - unexpected value "0.5"
```

[Screenshots and evidence](evidence.md)

Форма змінила amount до завершення завантаження outputs техкарти: amount=2.5, totals=0.5/1.5. Окремі автоматичні номери видимі; save не виконаний. r3 очікує повного рендеру outputs перед мутацією. Cleanup PASS. Збережено як збій синхронізації сценарію; швидке введення до завершення завантаження карти окремим стабільним продуктовим тестом не оцінювалось.
