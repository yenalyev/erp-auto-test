# UI execution — cpma-1277-ui-dev-r1

TestNG: `{'passed': '0', 'failed': '1', 'skipped': '0'}`.

Configuration: `[('globalSetup', 'PASS'), ('baseTestClassSetup', 'PASS'), ('arrange', 'PASS'), ('testSetup', 'PASS'), ('uiTestTeardown', 'PASS'), ('testTeardown', 'PASS'), ('cleanup', 'FAIL'), ('classTeardown', 'PASS'), ('globalTeardown', 'PASS')]`.

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-9770770841251106055\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-9770770841251106055\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-9770770841251106055\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-9770770841251106055\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-9770770841251106055\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Розбір").setExact(true))
```

[Screenshots and evidence](evidence.md)

Причина: помилки автотесту, не встановлений дефект продукту. CTA має роль LINK. Остання зміна не видаляється за чинним правилом ERP; власні локації й ресурси архівовані й перевірені GET. Зміну збережено лише на архівній власній локації. Обидва припущення виправлено для r2.
