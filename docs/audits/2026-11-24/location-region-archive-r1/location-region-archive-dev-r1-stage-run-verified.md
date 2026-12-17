# location-region-archive-dev-r1-stage-run-verified

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 451,
    "name": "AUTO Регіони та архівування локацій — dev — location-region-archive-dev-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 102,
    "testPlanName": "AUTO TP REQ-LOC-REGION-ARCHIVE",
    "startedAt": "2026-11-24T14:30:10.636518",
    "completedAt": "2026-11-24T14:30:11.535259",
    "createdAt": "2026-11-24T14:30:10.636763",
    "items": [
      {
        "id": 22388,
        "testId": "TC-LRA-API-001",
        "title": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-001",
        "executedAt": "2026-11-24T16:15:08"
      },
      {
        "id": 22389,
        "testId": "TC-LRA-API-002",
        "title": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-002",
        "executedAt": "2026-11-24T16:16:35"
      },
      {
        "id": 22390,
        "testId": "TC-LRA-API-003",
        "title": "KEEP_ALL і legacy без query",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-003",
        "executedAt": "2026-11-24T16:15:34"
      },
      {
        "id": 22391,
        "testId": "TC-LRA-API-004",
        "title": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-004",
        "executedAt": "2026-11-24T16:14:27"
      },
      {
        "id": 22392,
        "testId": "TC-LRA-API-005",
        "title": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-005",
        "executedAt": "2026-11-24T16:16:17"
      },
      {
        "id": 22393,
        "testId": "TC-LRA-API-006",
        "title": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
        "status": "FAIL",
        "actualResult": "expected: 200\n but was: 403",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-006",
        "executedAt": "2026-11-24T16:15:56"
      },
      {
        "id": 22394,
        "testId": "TC-LRA-API-007",
        "title": "порожня динамічна локація архівується без нового query-параметра.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-007",
        "executedAt": "2026-11-24T16:15:54"
      },
      {
        "id": 22395,
        "testId": "TC-LRA-API-008",
        "title": "дві локації спільного регіону архівуються конкурентно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-008",
        "executedAt": "2026-11-24T16:15:22"
      },
      {
        "id": 22396,
        "testId": "TC-LRA-UI-001",
        "title": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
        "status": "FAIL",
        "actualResult": "Locator expected to contain text: Учасник\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"tr\").filter(new Locator.FilterOptions().setHas(locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"internal:attr=[data-testid=\\\"storage-regions-row-136-link\\\"]\")))",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-001",
        "executedAt": "2026-11-24T16:17:41"
      },
      {
        "id": 22397,
        "testId": "TC-LRA-UI-002",
        "title": "точний порожній стан",
        "status": "FAIL",
        "actualResult": "Locator expected to contain text: Учасник\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"tr\").filter(new Locator.FilterOptions().setHas(locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"internal:attr=[data-testid=\\\"storage-regions-row-139-link\\\"]\")))",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-002",
        "executedAt": "2026-11-24T16:17:59"
      },
      {
        "id": 22398,
        "testId": "TC-LRA-UI-003",
        "title": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-003",
        "executedAt": "2026-11-24T16:18:18"
      },
      {
        "id": 22399,
        "testId": "TC-LRA-UI-004",
        "title": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-004",
        "executedAt": "2026-11-24T16:17:06"
      },
      {
        "id": 22400,
        "testId": "TC-LRA-UI-005",
        "title": "точні погоджені тексти, screenshot фактичного діалогу перед assert",
        "status": "FAIL",
        "actualResult": "Locator expected to contain text: Локація входить до регіонів. Прибрати її з них?\nReceived: Архівувати локацію?Локація стане неактивною. Оберіть, що зробити з її регіонами.🏢ra-target--loc_1795529810789_T1ВласнийЛокаціяРегіони (2)🏠ra-region--loc_1795529811364_T1УчасникЛокація🏠ra-region--loc_1795529811623_T1УчасникЗалишити в регіонахЛокація лишиться учасником і локацією своїх регіонів. Виключити з усіх регіонівЛокацію буде видалено з учасників і локацій усіх регіонів. СкасуватиАрхівуватиClose\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-archive-dialog\\\"]\")\n    9 × locator resolved to <div role=\"dialog\" tabindex=\"-1\" id=\"radix-_r_1b_\" data-state=\"open\" aria-labelledby=\"radix-_r_1c_\" aria-describedby=\"radix-_r_1d_\" data-testid=\"storage-archive-dialog\" class=\"fixed left-[50%] top-[50%] z-50 grid w-full max-w-lg translate-x-[-50%] translate-y-[-50%] gap-4 border bg-background p-6 shadow-lg duration-200 data-[state=open]:animate-in data-[state=closed]:animate-out data-[state=closed]:fade-out-0 data-[state=open]:fade-in-0 data-[state=closed]:zoom-out-95 data-[state=open]:zoom-in-95 d…>…</div>\n      - unexpected value \"Архівувати локацію?Локація стане неактивною. Оберіть, що зробити з її регіонами.🏢ra-target--loc_1795529810789_T1ВласнийЛокаціяРегіони (2)🏠ra-region--loc_1795529811364_T1УчасникЛокація🏠ra-region--loc_1795529811623_T1УчасникЗалишити в регіонахЛокація лишиться учасником і локацією своїх регіонів. Виключити з усіх регіонівЛокацію буде видалено з учасників і локацій усіх регіонів. СкасуватиАрхівуватиClose\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-005",
        "executedAt": "2026-11-24T16:16:49"
      },
      {
        "id": 22401,
        "testId": "TC-LRA-UI-006",
        "title": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\") to be visible",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-006",
        "executedAt": "2026-11-24T16:19:34"
      }
    ]
  },
  "importResponse": {
    "runId": 451,
    "matched": 14,
    "created": 14,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-LRA-API-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-API-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-API-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-API-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-API-005",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-API-006",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-LRA-API-007",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-API-008",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-UI-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-LRA-UI-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-LRA-UI-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-UI-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-UI-005",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-LRA-UI-006",
      "executionStatus": "FAIL"
    }
  ]
}
```
