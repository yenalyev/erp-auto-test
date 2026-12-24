# CPMA-6635 evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 463,
    "matched": 24,
    "created": 24,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 463,
    "name": "AUTO Equipment service requests / independent-r1 / DNS setup blocked: 24 SKIP, 48 configuration failures",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-18T09:26:24.602294",
    "completedAt": "2026-12-18T09:26:25.25414",
    "createdAt": "2026-12-18T09:26:24.602379",
    "items": [
      {
        "id": 18888,
        "testId": "TC-EQU-SREQ-API-003",
        "title": "Скасування, відмова з причиною та повторне надсилання",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-003",
        "executedAt": "2026-12-18T10:48:16"
      },
      {
        "id": 18889,
        "testId": "TC-EQU-SREQ-API-004",
        "title": "Особисте «Не моє», повернення та позначка без зміни майна",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-004",
        "executedAt": "2026-12-18T10:48:23"
      },
      {
        "id": 18890,
        "testId": "TC-EQU-SREQ-API-005",
        "title": "Застарілі preview і рішення не дають часткового запису",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-005",
        "executedAt": "2026-12-18T10:48:24"
      },
      {
        "id": 18891,
        "testId": "TC-EQU-SREQ-API-006",
        "title": "Ізоляція прав локації, служби та неавторизованого читання",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-006",
        "executedAt": "2026-12-18T10:48:24"
      },
      {
        "id": 18892,
        "testId": "TC-EQU-SREQ-API-007",
        "title": "Конкурентні запити й позначки мають одного переможця",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-007",
        "executedAt": "2026-12-18T10:48:19"
      },
      {
        "id": 18893,
        "testId": "TC-EQU-SREQ-API-008",
        "title": "«Моє» приймає власний запит, «Не моє» не обходить причину",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-008",
        "executedAt": "2026-12-18T10:48:17"
      },
      {
        "id": 18894,
        "testId": "TC-EQU-SREQ-API-009",
        "title": "Новий запит сповіщає всіх користувачів простору служби",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-009",
        "executedAt": "2026-12-18T10:48:22"
      },
      {
        "id": 18895,
        "testId": "TC-EQU-SREQ-API-010",
        "title": "Локаційний редактор та інша служба не списують вільне або позначене майно",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-010",
        "executedAt": "2026-12-18T10:48:20"
      },
      {
        "id": 18896,
        "testId": "TC-EQU-SREQ-API-011",
        "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-011",
        "executedAt": "2026-12-18T10:48:23"
      },
      {
        "id": 18897,
        "testId": "TC-EQU-SREQ-API-012",
        "title": "Позначене майно входить у лічильники й фільтри служби",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-012",
        "executedAt": "2026-12-18T10:48:21"
      },
      {
        "id": 18898,
        "testId": "TC-EQU-SREQ-API-013",
        "title": "Сумісні конкурентні запити мають різні номери й свої одиниці",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-013",
        "executedAt": "2026-12-18T10:48:18"
      },
      {
        "id": 18899,
        "testId": "TC-EQU-SREQ-API-015",
        "title": "Створення й скасування сповіщають усіх користувачів адресованої служби",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-015",
        "executedAt": "2026-12-18T10:48:17"
      },
      {
        "id": 18900,
        "testId": "TC-EQU-SREQ-API-016",
        "title": "Рішення прийняття й відмови сповіщають керівника локації",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-016",
        "executedAt": "2026-12-18T10:48:15"
      },
      {
        "id": 18901,
        "testId": "TC-EQU-SREQ-API-017",
        "title": "Дії без запиту й зняття позначки не створюють сповіщень",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-017",
        "executedAt": "2026-12-18T10:48:20"
      },
      {
        "id": 18902,
        "testId": "TC-EQU-SREQ-API-018",
        "title": "Моє з активного запиту окремо сповіщає керівника локації",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-018",
        "executedAt": "2026-12-18T10:48:18"
      },
      {
        "id": 18903,
        "testId": "TC-EQU-SREQ-API-019",
        "title": "Зміна відповідальної служби A → B без переміщення та після переміщення",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-019",
        "executedAt": "2026-12-18T10:48:25"
      },
      {
        "id": 18904,
        "testId": "TC-EQU-SREQ-API-020",
        "title": "Адміністратор і відповідна служба списують дозволене майно",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-020",
        "executedAt": "2026-12-18T10:48:15"
      },
      {
        "id": 18905,
        "testId": "TC-EQU-SREQ-API-021",
        "title": "Конфліктні масові позначки атомарно відхиляються",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-021",
        "executedAt": "2026-12-18T10:48:22"
      },
      {
        "id": 18906,
        "testId": "TC-EQU-SREQ-UI-003",
        "title": "UI пошуку, «Не моє», повернення й «Моє»",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-003",
        "executedAt": "2026-12-18T10:48:28"
      },
      {
        "id": 18907,
        "testId": "TC-EQU-SREQ-UI-008",
        "title": "Фільтри вільного майна комбінуються й скидаються",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-008",
        "executedAt": "2026-12-18T10:48:30"
      },
      {
        "id": 18908,
        "testId": "TC-EQU-SREQ-UI-009",
        "title": "Масові Не моє, повернення та Моє ізольовані між службами",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-009",
        "executedAt": "2026-12-18T10:48:26"
      },
      {
        "id": 18909,
        "testId": "TC-EQU-SREQ-UI-011",
        "title": "Відхилити в запиті відкриває правильну картку",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-011",
        "executedAt": "2026-12-18T10:48:33"
      },
      {
        "id": 18910,
        "testId": "TC-EQU-SREQ-UI-012",
        "title": "Власне й позначене майно входять у всі основні фільтри служби",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-012",
        "executedAt": "2026-12-18T10:48:34"
      },
      {
        "id": 18911,
        "testId": "TC-EQU-SREQ-UI-014",
        "title": "Дзвіночок забезпечує перехід, прочитання й неактуальність у колеги",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-014",
        "executedAt": "2026-12-18T10:48:31"
      }
    ]
  },
  "readbackVerified": true
}
```
