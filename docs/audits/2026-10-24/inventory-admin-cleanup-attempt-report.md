# Інвентаризація для адміна — dev, 24.10.2026

Результат: 2 PASS / 6 FAIL / 0 SKIP.
Configuration/cleanup failures: 1. Скріншотів: 10.

Набір `inventory-admin`: 2 API + 6 UI, дві окремі ролі з глобальним scope ALL.
Команда: `powershell -ExecutionPolicy Bypass -File scripts/run_inventory_admin_dev.ps1`.
Каталог виконання: `target/inventory-admin-dev-final-20261024`.

## Фактичні результати

- TC-INV-ADMIN-API-001: **PASS** (8161 ms).
- TC-INV-ADMIN-API-002: **PASS** (8097 ms).
- TC-INV-ADMIN-UI-001: **FAIL** (3620 ms).

```text


Expecting value to be true but was false
```

- TC-INV-ADMIN-UI-002: **FAIL** (2484 ms).

```text


Expecting value to be true but was false
```

- TC-INV-ADMIN-UI-003: **FAIL** (33855 ms).

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"inventory-processes-tab-requested\"]") to be visible

```

- TC-INV-ADMIN-UI-004: **FAIL** (32799 ms).

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"inventory-processes-tab-requested\"]") to be visible

```

- TC-INV-ADMIN-UI-005: **FAIL** (33139 ms).

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"inventory-processes-tab-requested\"]") to be visible

```

- TC-INV-ADMIN-UI-006: **FAIL** (31860 ms).

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-9802129763961421019\package\lib\server\dispatchers\dispatcher.js:361:39)
    at runNextTicks (node:internal/process/task_queues:65:5)
    at process.processImmediate (node:internal/timers:459:9)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"inventory-processes-tab-requested\"]") to be visible

```


## Помилки конфігурації або cleanup

- cleanup: FAIL

```text
Inventory admin fixture cleanup failed
```

## Артефакти

- [Вимоги, 3 AC та 8 кейсів](../../REQ-INV-ADMIN.md).
- [Машинні результати](inventory-admin-cleanup-attempt-results.json).
- [TestNG](inventory-admin-cleanup-attempt-evidence/testng-results.xml).
- Скріншоти — `inventory-admin-cleanup-attempt-evidence/`; повні HTTP attachments — Allure каталогу виконання.
