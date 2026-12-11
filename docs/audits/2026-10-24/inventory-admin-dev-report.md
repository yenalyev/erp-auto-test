# Інвентаризація для адміна — dev, 24.10.2026

Результат: 2 PASS / 6 FAIL / 0 SKIP.
Configuration/cleanup failures: 0. Скріншотів: 10.

Набір `inventory-admin`: 2 API + 6 UI, дві окремі ролі з глобальним scope ALL.
Команда: `powershell -ExecutionPolicy Bypass -File scripts/run_inventory_admin_dev.ps1`.
Каталог виконання: `target/inventory-admin-dev-verified-20261024`.

## Фактичні результати

- TC-INV-ADMIN-API-001: **PASS** (7694 ms).
- TC-INV-ADMIN-API-002: **PASS** (7754 ms).
- TC-INV-ADMIN-UI-001: **FAIL** (2997 ms).

```text


Expecting value to be true but was false
```

- TC-INV-ADMIN-UI-002: **FAIL** (2934 ms).

```text


Expecting value to be true but was false
```

- TC-INV-ADMIN-UI-003: **FAIL** (33503 ms).

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"inventory-processes-tab-requested\"]") to be visible

```

- TC-INV-ADMIN-UI-004: **FAIL** (32940 ms).

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"inventory-processes-tab-requested\"]") to be visible

```

- TC-INV-ADMIN-UI-005: **FAIL** (33638 ms).

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"inventory-processes-tab-requested\"]") to be visible

```

- TC-INV-ADMIN-UI-006: **FAIL** (32153 ms).

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-11368951626201578049\package\lib\server\dispatchers\dispatcher.js:361:39)
    at runNextTicks (node:internal/process/task_queues:65:5)
    at process.processImmediate (node:internal/timers:459:9)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"inventory-processes-tab-requested\"]") to be visible

```


## Артефакти

- [Вимоги, 3 AC та 8 кейсів](../../REQ-INV-ADMIN.md).
- [Машинні результати](inventory-admin-dev-results.json).
- [TestNG](inventory-admin-evidence/testng-results.xml).
- Скріншоти — `inventory-admin-evidence/`; повні HTTP attachments — Allure каталогу виконання.

## Висновок

API обох ролей: PASS. UI: у просторі «Всі локації» пункт «Інвентаризація» відсутній для адміністратора та адміністратора перегляду. Прямий перехід не відкриває вкладку запитів. Кейси UI-001/002 падають на видимості; UI-003…006 — на початковій навігації, тому їхні подальші дії на поточному dev не підтверджено.

У вихідному коді навігація перевіряє inventory-status::update та scope локацій. Це технічна підказка для розслідування; продукт у цьому завданні не змінювався.

Власні п'ять локацій архівовано, два користувачі деактивовані; active=false й enabled=false перевірені повторним GET. Попередні 10 локацій також перевірені як архівовані: [recovery verification](inventory-admin-recovery-manifest.json.verified.json). Помилка попереднього cleanup та її докази збережені окремо: [попередня спроба](inventory-admin-cleanup-attempt-report.md).

Локальний framework: **100 PASS / 0 FAIL / 0 SKIP**, включно з RegressionSuiteCompletenessTest: [результат](inventory-admin-framework-results.json), [TestNG](inventory-admin-framework-testng-results.xml).

Результати dev збережені та перевірені в [TCM prod, run 167](http://tcm.lab/test-runs/167) і [TCM stage, run 228](http://localhost:18100/test-runs/228). В обох імпортовано 8/8 automation IDs; unmatched/outOfScope порожні. Збережені відповіді: [prod](inventory-admin-tcm-prod-run.json), [stage](inventory-admin-tcm-stage-run.json).

Скріншоти глобального сайдбара: [адміністратор](inventory-admin-evidence/TC-INV-ADMIN-UI-001-0.png), [адміністратор перегляд](inventory-admin-evidence/TC-INV-ADMIN-UI-002-0.png).
