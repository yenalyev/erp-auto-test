# recipient-only-dev-r1-prod-run-verified

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 377,
    "name": "AUTO Регіони та архівування локацій — dev — recipient-only-dev-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 85,
    "testPlanName": "AUTO TP REQ-LOC-REGION-ARCHIVE",
    "startedAt": "2026-11-25T14:03:30.83996",
    "completedAt": "2026-11-25T14:03:31.646852",
    "createdAt": "2026-11-25T14:03:30.840157",
    "items": [
      {
        "id": 20421,
        "testId": "TC-LRA-API-001",
        "title": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-001",
        "executedAt": "2026-11-25T15:53:56"
      },
      {
        "id": 20422,
        "testId": "TC-LRA-API-002",
        "title": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-002",
        "executedAt": "2026-11-25T15:56:55"
      },
      {
        "id": 20423,
        "testId": "TC-LRA-API-003",
        "title": "KEEP_ALL і legacy без query",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-003",
        "executedAt": "2026-11-25T15:54:30"
      },
      {
        "id": 20424,
        "testId": "TC-LRA-API-004",
        "title": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-004",
        "executedAt": "2026-11-25T15:53:08"
      },
      {
        "id": 20425,
        "testId": "TC-LRA-API-005",
        "title": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-005",
        "executedAt": "2026-11-25T15:56:29"
      },
      {
        "id": 20426,
        "testId": "TC-LRA-API-006",
        "title": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-006",
        "executedAt": "2026-11-25T15:54:58"
      },
      {
        "id": 20427,
        "testId": "TC-LRA-API-007",
        "title": "порожня динамічна локація архівується без нового query-параметра.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-007",
        "executedAt": "2026-11-25T15:54:55"
      },
      {
        "id": 20428,
        "testId": "TC-LRA-API-008",
        "title": "дві локації спільного регіону архівуються конкурентно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-008",
        "executedAt": "2026-11-25T15:54:14"
      },
      {
        "id": 20429,
        "testId": "TC-LRA-API-009",
        "title": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-009",
        "executedAt": "2026-11-25T15:55:46"
      },
      {
        "id": 20430,
        "testId": "TC-LRA-UI-001",
        "title": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-001",
        "executedAt": "2026-11-25T15:58:26"
      },
      {
        "id": 20431,
        "testId": "TC-LRA-UI-002",
        "title": "точний порожній стан",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-002",
        "executedAt": "2026-11-25T15:58:48"
      },
      {
        "id": 20432,
        "testId": "TC-LRA-UI-003",
        "title": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-003",
        "executedAt": "2026-11-25T15:59:05"
      },
      {
        "id": 20433,
        "testId": "TC-LRA-UI-004",
        "title": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-004",
        "executedAt": "2026-11-25T15:57:37"
      },
      {
        "id": 20434,
        "testId": "TC-LRA-UI-005",
        "title": "погоджений користувачем поточний заголовок, опис, радіовибір KEEP_ALL/UNENROLL_ALL, KEEP_ALL за замовчуванням, єдина кнопка «Архівувати», Cancel та незмінні GET snapshots до підтвердження",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-005",
        "executedAt": "2026-11-25T15:57:16"
      },
      {
        "id": 20435,
        "testId": "TC-LRA-UI-006",
        "title": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-006",
        "executedAt": "2026-11-25T16:00:34"
      },
      {
        "id": 20436,
        "testId": "TC-LRA-UI-007",
        "title": "одна реальна картка одержувача без інших ролей показує обидва регіони FULL_ACCESS/REGIONS: точна назва-посилання, режим, тільки «Одержувач», без стороннього регіону",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-007",
        "executedAt": "2026-11-25T16:01:09"
      }
    ]
  },
  "importResponse": {
    "runId": 377,
    "matched": 16,
    "created": 16,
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
      "executionStatus": "PASS"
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
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-UI-002",
      "executionStatus": "PASS"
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
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-UI-006",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-API-009",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-UI-007",
      "executionStatus": "PASS"
    }
  ]
}
```
