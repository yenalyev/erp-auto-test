# Інвентаризація для адміна — dev, 27.10.2026

Результат: 0 PASS / 0 FAIL / 8 SKIP.
Configuration/cleanup failures: 1. Скріншотів: 8.

Набір `inventory-admin`: 2 API + 6 UI, дві окремі ролі з глобальним scope ALL.
Команда: `powershell -ExecutionPolicy Bypass -File scripts/run_inventory_admin_dev.ps1`.
Каталог виконання: `target/inventory-admin-dev-20261027`.

## Фактичні результати

- TC-INV-ADMIN-API-001: **SKIPPED** (207 ms).

```text
Error {
  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
  name='Error
  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
    at FrameSession._navigate (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\chromium\crPage.js:496:35)
    at async Frame._gotoAction (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\frames.js:539:28)
}
Call log:
-   - navigating to "https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs", waiting until "domcontentloaded"

```

- TC-INV-ADMIN-API-002: **SKIPPED** (140 ms).

```text
Error {
  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
  name='Error
  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
    at FrameSession._navigate (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\chromium\crPage.js:496:35)
    at async Frame._gotoAction (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\frames.js:539:28)
}
Call log:
-   - navigating to "https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs", waiting until "domcontentloaded"

```

- TC-INV-ADMIN-UI-001: **SKIPPED** (128 ms).

```text
Error {
  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
  name='Error
  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
    at FrameSession._navigate (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\chromium\crPage.js:496:35)
    at async Frame._gotoAction (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\frames.js:539:28)
}
Call log:
-   - navigating to "https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs", waiting until "domcontentloaded"

```

- TC-INV-ADMIN-UI-002: **SKIPPED** (160 ms).

```text
Error {
  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
  name='Error
  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
    at FrameSession._navigate (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\chromium\crPage.js:496:35)
    at async Frame._gotoAction (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\frames.js:539:28)
}
Call log:
-   - navigating to "https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs", waiting until "domcontentloaded"

```

- TC-INV-ADMIN-UI-003: **SKIPPED** (147 ms).

```text
Error {
  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
  name='Error
  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
    at FrameSession._navigate (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\chromium\crPage.js:496:35)
    at async Frame._gotoAction (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\frames.js:539:28)
}
Call log:
-   - navigating to "https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs", waiting until "domcontentloaded"

```

- TC-INV-ADMIN-UI-004: **SKIPPED** (124 ms).

```text
Error {
  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
  name='Error
  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
    at FrameSession._navigate (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\chromium\crPage.js:496:35)
    at async Frame._gotoAction (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\frames.js:539:28)
}
Call log:
-   - navigating to "https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs", waiting until "domcontentloaded"

```

- TC-INV-ADMIN-UI-005: **SKIPPED** (143 ms).

```text
Error {
  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
  name='Error
  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
    at FrameSession._navigate (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\chromium\crPage.js:496:35)
    at async Frame._gotoAction (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\frames.js:539:28)
}
Call log:
-   - navigating to "https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs", waiting until "domcontentloaded"

```

- TC-INV-ADMIN-UI-006: **SKIPPED** (132 ms).

```text
Error {
  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
  name='Error
  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
    at FrameSession._navigate (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\chromium\crPage.js:496:35)
    at async Frame._gotoAction (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\frames.js:539:28)
}
Call log:
-   - navigating to "https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs", waiting until "domcontentloaded"

```


## Помилки конфігурації або cleanup

- baseTestClassSetup: FAIL

```text
Error {
  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
  name='Error
  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs
    at FrameSession._navigate (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\chromium\crPage.js:496:35)
    at async Frame._gotoAction (C:\Users\gigam\AppData\Local\Packages\sandbox.{8850c6fa-357c-490e-9fda-de221d4f7f31}\AC\Temp\playwright-java-6324055379060400308\package\lib\server\frames.js:539:28)
}
Call log:
-   - navigating to "https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs", waiting until "domcontentloaded"
```

## Артефакти

- [Вимоги, 3 AC та 8 кейсів](../../REQ-INV-ADMIN.md).
- [Машинні результати](inventory-admin-dev-results.json).
- [TestNG](inventory-admin-evidence/testng-results.xml).
- Скріншоти — `inventory-admin-evidence/`; повні HTTP attachments — Allure каталогу виконання.
