# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 559,
    "matched": 21,
    "created": 21,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 559,
    "name": "AUTO Редагування накладних — dev — ui4",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 108,
    "testPlanName": "AUTO TP REQ-REL-MANUAL-INVOICE",
    "startedAt": "2026-12-11T14:23:10.538123",
    "completedAt": "2026-12-11T14:23:11.560599",
    "createdAt": "2026-12-11T14:23:10.538265",
    "items": [
      {
        "id": 21526,
        "testId": "TC-MAN-INV-API-001",
        "title": "Опційні поля приймають текст і очищаються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-001",
        "executedAt": "2026-12-11T16:18:06"
      },
      {
        "id": 21527,
        "testId": "TC-MAN-INV-API-002",
        "title": "Пошук чернетки за датою, ресурсом та видавцем",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-002",
        "executedAt": "2026-12-11T16:19:27"
      },
      {
        "id": 21528,
        "testId": "TC-MAN-INV-API-003",
        "title": "Права й ізоляція накладних за локацією",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-003",
        "executedAt": "2026-12-11T16:19:09"
      },
      {
        "id": 21529,
        "testId": "TC-MAN-INV-API-004",
        "title": "Генерація після виправлення перевищення запасу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-004",
        "executedAt": "2026-12-11T16:18:41"
      },
      {
        "id": 21530,
        "testId": "TC-MAN-INV-API-005",
        "title": "Догенерація і перевірка обох A4",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-005",
        "executedAt": "2026-12-11T16:19:23"
      },
      {
        "id": 21531,
        "testId": "TC-MAN-INV-API-006",
        "title": "Унікальні номери при одночасних запитах",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-006",
        "executedAt": "2026-12-11T16:17:58"
      },
      {
        "id": 21532,
        "testId": "TC-MAN-INV-API-007",
        "title": "Редагування згенерованої накладної оновлює обидва PDF",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-007",
        "executedAt": "2026-12-11T16:18:30"
      },
      {
        "id": 21533,
        "testId": "TC-MAN-INV-API-008",
        "title": "Редагування вимикає та повторно додає зворотню накладну",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-008",
        "executedAt": "2026-12-11T16:18:36"
      },
      {
        "id": 21534,
        "testId": "TC-MAN-INV-API-009",
        "title": "Невалідне редагування не змінює дані чи документи",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-009",
        "executedAt": "2026-12-11T16:18:46"
      },
      {
        "id": 21535,
        "testId": "TC-MAN-INV-API-010",
        "title": "Редагування ізольовано правами локації",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-010",
        "executedAt": "2026-12-11T16:18:12"
      },
      {
        "id": 21536,
        "testId": "TC-MAN-INV-API-011",
        "title": "Конкурентні редагування зберігають цілісний snapshot і PDF",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-011",
        "executedAt": "2026-12-11T16:17:47"
      },
      {
        "id": 21537,
        "testId": "TC-MAN-INV-UI-001",
        "title": "Довільний текст і порожні поля у формі",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-001",
        "executedAt": "2026-12-11T16:20:58"
      },
      {
        "id": 21538,
        "testId": "TC-MAN-INV-UI-002",
        "title": "Перевищення блокує генерацію й дозволяє чернетку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-002",
        "executedAt": "2026-12-11T16:21:38"
      },
      {
        "id": 21539,
        "testId": "TC-MAN-INV-UI-003",
        "title": "Копіювання відкриває форму і створює чернетку після збереження",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-003",
        "executedAt": "2026-12-11T16:20:26"
      },
      {
        "id": 21540,
        "testId": "TC-MAN-INV-UI-004",
        "title": "Догенерація із журналу з порожнім відповідальним",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-004",
        "executedAt": "2026-12-11T16:21:05"
      },
      {
        "id": 21541,
        "testId": "TC-MAN-INV-UI-005",
        "title": "Пошук, сортування і розгортання ресурсів у журналі",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-005",
        "executedAt": "2026-12-11T16:21:28"
      },
      {
        "id": 21542,
        "testId": "TC-MAN-INV-UI-006",
        "title": "Редагування GENERATED із журналу, скасування й повторне відкриття",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-006",
        "executedAt": "2026-12-11T16:21:15"
      },
      {
        "id": 21543,
        "testId": "TC-MAN-INV-UI-007",
        "title": "Редагування DRAFT замінює й додає рядки без дубля",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-007",
        "executedAt": "2026-12-11T16:20:47"
      },
      {
        "id": 21544,
        "testId": "TC-MAN-INV-UI-008",
        "title": "Видалення рядка з чернетки й згенерованої накладної",
        "status": "FAIL",
        "actualResult": "TEST DEFECT: старий regex контейнера рядка також вибирав дочірні поля (12 замість 3); helper виправлено точним ^...$ селектором. Заплановано окремий ретест.\nLocator expected to have count: 3\nReceived: 12\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=/relocation-invoice-form-row-\\\\d+/]\")\n    3 × locator resolved to 0 elements\n      - unexpected value \"0\"\n    5 × locator resolved to 12 elements\n      - unexpected value \"12\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-008",
        "executedAt": "2026-12-11T16:20:38"
      },
      {
        "id": 21545,
        "testId": "TC-MAN-INV-UI-009",
        "title": "Скасування редагування чернетки відкидає всі незбережені зміни",
        "status": "FAIL",
        "actualResult": "TEST DEFECT: старий regex контейнера рядка також вибирав дочірні поля (12 замість 3); helper виправлено точним ^...$ селектором. Заплановано окремий ретест.\nLocator expected to have count: 3\nReceived: 12\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=/relocation-invoice-form-row-\\\\d+/]\")\n    3 × locator resolved to 0 elements\n      - unexpected value \"0\"\n    6 × locator resolved to 12 elements\n      - unexpected value \"12\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-009",
        "executedAt": "2026-12-11T16:20:17"
      },
      {
        "id": 21546,
        "testId": "TC-MAN-INV-UI-010",
        "title": "Календар зберігає дати видачі й повернення при редагуванні",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-010",
        "executedAt": "2026-12-11T16:19:52"
      }
    ]
  },
  "readbackVerified": true
}
```
