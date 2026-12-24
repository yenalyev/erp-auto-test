# CPMA-6635 evidence

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 793,
    "matched": 13,
    "created": 13,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 793,
    "name": "AUTO Equipment service requests / contract-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 127,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-18T09:25:21.25626",
    "completedAt": "2026-12-18T09:25:21.957329",
    "createdAt": "2026-12-18T09:25:21.256355",
    "items": [
      {
        "id": 22923,
        "testId": "TC-EQU-SREQ-API-001",
        "title": "Окремий запит для кожної одиниці масового вибору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-001",
        "executedAt": "2026-12-18T10:57:21"
      },
      {
        "id": 22924,
        "testId": "TC-EQU-SREQ-API-010",
        "title": "Локаційний редактор та інша служба не списують вільне або позначене майно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-010",
        "executedAt": "2026-12-18T10:56:31"
      },
      {
        "id": 22925,
        "testId": "TC-EQU-SREQ-API-014",
        "title": "Інша служба закриває запит як SUPERSEDED з назвою служби у причині",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-014",
        "executedAt": "2026-12-18T10:57:00"
      },
      {
        "id": 22926,
        "testId": "TC-EQU-SREQ-UI-001",
        "title": "UI масового вибору створює незалежні запити без переходу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-001",
        "executedAt": "2026-12-18T10:59:05"
      },
      {
        "id": 22927,
        "testId": "TC-EQU-SREQ-UI-002",
        "title": "UI виключає непридатне майно та зберігає інші зміни",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-002",
        "executedAt": "2026-12-18T11:00:47"
      },
      {
        "id": 22928,
        "testId": "TC-EQU-SREQ-UI-004",
        "title": "Попередня відмова попереджає, але не блокує повторне надсилання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-004",
        "executedAt": "2026-12-18T11:01:39"
      },
      {
        "id": 22929,
        "testId": "TC-EQU-SREQ-UI-005",
        "title": "Скасований запит показує Скасовано без доступних рішень",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-005",
        "executedAt": "2026-12-18T10:59:37"
      },
      {
        "id": 22930,
        "testId": "TC-EQU-SREQ-UI-006",
        "title": "Порожня причина блокує відхилення; заповнена зберігається і видима локації",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-006",
        "executedAt": "2026-12-18T11:02:07"
      },
      {
        "id": 22931,
        "testId": "TC-EQU-SREQ-UI-007",
        "title": "Позначене майно з ISSUED показує Видано без зміни фізичних даних",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-007",
        "executedAt": "2026-12-18T11:01:15"
      },
      {
        "id": 22932,
        "testId": "TC-EQU-SREQ-UI-010",
        "title": "Вкладки запитів і масові рішення зберігають незалежні статуси",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-010",
        "executedAt": "2026-12-18T11:03:58"
      },
      {
        "id": 22933,
        "testId": "TC-EQU-SREQ-UI-013",
        "title": "Агрегований блок нових запитів відкриває список служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-013",
        "executedAt": "2026-12-18T11:00:10"
      },
      {
        "id": 22934,
        "testId": "TC-EQU-SREQ-UI-015",
        "title": "Закріплення і власна категорія служби не блокуються загальною категорією майна",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-015",
        "executedAt": "2026-12-18T10:58:22"
      },
      {
        "id": 22935,
        "testId": "TC-EQU-SREQ-UI-016",
        "title": "UI-призначення категорії служби віддаленому майну без прав редагування фізичної локації",
        "status": "FAIL",
        "actualResult": "[Посилання на 2 одиниці без категорії має давати службi A віддалене майно для UI-категоризації без equipment.update фізичної локації] \r\nExpecting value to be true but was false",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-016",
        "executedAt": "2026-12-18T11:03:07"
      }
    ]
  },
  "readbackVerified": true
}
```
