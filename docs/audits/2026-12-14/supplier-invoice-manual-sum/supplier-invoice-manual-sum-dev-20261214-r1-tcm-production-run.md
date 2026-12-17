# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 586,
    "matched": 14,
    "created": 14,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 586,
    "name": "AUTO supplier-invoice-manual-sum-dev-20261214-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 116,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-14T15:45:13.56379",
    "completedAt": "2026-12-14T15:45:14.278948",
    "createdAt": "2026-12-14T15:45:13.563972",
    "items": [
      {
        "id": 21706,
        "testId": "TC-SIF-API-016",
        "title": "Код, одиниця документа, сорт та десяткова ціна зберігаються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-016",
        "executedAt": "2026-12-14T17:32:13"
      },
      {
        "id": 21707,
        "testId": "TC-SIF-API-017",
        "title": "Ручна сума має пріоритет над ціною",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-017",
        "executedAt": "2026-12-14T17:32:53"
      },
      {
        "id": 21708,
        "testId": "TC-SIF-API-018",
        "title": "Редагування документарних полів зберігає зв’язки й сусідню накладну",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-018",
        "executedAt": "2026-12-14T17:32:30"
      },
      {
        "id": 21709,
        "testId": "TC-SIF-API-019",
        "title": "Необов’язкові поля та нульова ціна підтримуються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-019",
        "executedAt": "2026-12-14T17:33:34"
      },
      {
        "id": 21710,
        "testId": "TC-SIF-API-020",
        "title": "Конкурентні правки реквізитів не втрачають дані",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-020",
        "executedAt": "2026-12-14T17:31:21"
      },
      {
        "id": 21711,
        "testId": "TC-SIF-API-021",
        "title": "Ручна сума без ціни зберігається при створенні та редагуванні",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-021",
        "executedAt": "2026-12-14T17:33:11"
      },
      {
        "id": 21712,
        "testId": "TC-SIF-API-022",
        "title": "Автоматична сума оновлюється до ручного введення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-022",
        "executedAt": "2026-12-14T17:30:59"
      },
      {
        "id": 21713,
        "testId": "TC-SIF-API-023",
        "title": "Редагування суми перевідкритої позиції без ціни зберігає зіставлення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-023",
        "executedAt": "2026-12-14T17:33:51"
      },
      {
        "id": 21714,
        "testId": "TC-SIF-UI-009",
        "title": "Ручна сума замінює автоматичну та переживає зміни й повторне відкриття",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-009",
        "executedAt": "2026-12-14T17:35:22"
      },
      {
        "id": 21715,
        "testId": "TC-SIF-UI-010",
        "title": "Картка та UI-редагування документарних реквізитів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-010",
        "executedAt": "2026-12-14T17:34:54"
      },
      {
        "id": 21716,
        "testId": "TC-SIF-UI-011",
        "title": "UI зберігає накладну з порожніми необов’язковими реквізитами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-011",
        "executedAt": "2026-12-14T17:34:32"
      },
      {
        "id": 21717,
        "testId": "TC-SIF-UI-012",
        "title": "Створення й редагування ручної суми без ціни",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-012",
        "executedAt": "2026-12-14T17:35:44"
      },
      {
        "id": 21718,
        "testId": "TC-SIF-UI-013",
        "title": "UI автоматично перераховує суму до ручного введення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-013",
        "executedAt": "2026-12-14T17:34:08"
      },
      {
        "id": 21719,
        "testId": "TC-SIF-UI-014",
        "title": "Редактор позицій дозволяє ввести суму без ціни",
        "status": "FAIL",
        "actualResult": "TEST ERROR: fixture omitted the mandatory reopen before EDIT_LINES; corrected source and r2 retest. Actual failure: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-edit-lines\\\"]\")\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-014",
        "executedAt": "2026-12-14T17:36:09"
      }
    ]
  },
  "cases": [
    {
      "id": 2780,
      "testId": "TC-SIF-UI-013",
      "title": "UI автоматично перераховує суму до ручного введення",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2748,
      "testId": "TC-SIF-API-017",
      "title": "Ручна сума має пріоритет над ціною",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2781,
      "testId": "TC-SIF-UI-014",
      "title": "Редактор позицій дозволяє ввести суму без ціни",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-10",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2776,
      "testId": "TC-SIF-API-021",
      "title": "Ручна сума без ціни зберігається при створенні та редагуванні",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2752,
      "testId": "TC-SIF-API-020",
      "title": "Конкурентні правки реквізитів не втрачають дані",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2750,
      "testId": "TC-SIF-API-019",
      "title": "Необов’язкові поля та нульова ціна підтримуються",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2753,
      "testId": "TC-SIF-UI-010",
      "title": "Картка та UI-редагування документарних реквізитів",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2751,
      "testId": "TC-SIF-UI-009",
      "title": "Ручна сума замінює автоматичну та переживає зміни й повторне відкриття",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2779,
      "testId": "TC-SIF-UI-012",
      "title": "Створення й редагування ручної суми без ціни",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2778,
      "testId": "TC-SIF-API-023",
      "title": "Редагування суми перевідкритої позиції без ціни зберігає зіставлення",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2747,
      "testId": "TC-SIF-API-016",
      "title": "Код, одиниця документа, сорт та десяткова ціна зберігаються",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2749,
      "testId": "TC-SIF-API-018",
      "title": "Редагування документарних полів зберігає зв’язки й сусідню накладну",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2754,
      "testId": "TC-SIF-UI-011",
      "title": "UI зберігає накладну з порожніми необов’язковими реквізитами",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2777,
      "testId": "TC-SIF-API-022",
      "title": "Автоматична сума оновлюється до ручного введення",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    }
  ],
  "readbackVerified": true
}
```
