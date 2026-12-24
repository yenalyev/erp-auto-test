# CPMA-6635 evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 464,
    "matched": 24,
    "created": 24,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 464,
    "name": "AUTO Equipment service requests / independent-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-18T09:26:31.775331",
    "completedAt": "2026-12-18T09:26:32.676399",
    "createdAt": "2026-12-18T09:26:31.775489",
    "items": [
      {
        "id": 18912,
        "testId": "TC-EQU-SREQ-API-003",
        "title": "Скасування, відмова з причиною та повторне надсилання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-003",
        "executedAt": "2026-12-18T10:53:55"
      },
      {
        "id": 18913,
        "testId": "TC-EQU-SREQ-API-004",
        "title": "Особисте «Не моє», повернення та позначка без зміни майна",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-004",
        "executedAt": "2026-12-18T11:01:51"
      },
      {
        "id": 18914,
        "testId": "TC-EQU-SREQ-API-005",
        "title": "Застарілі preview і рішення не дають часткового запису",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-005",
        "executedAt": "2026-12-18T11:04:06"
      },
      {
        "id": 18915,
        "testId": "TC-EQU-SREQ-API-006",
        "title": "Ізоляція прав локації, служби та неавторизованого читання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-006",
        "executedAt": "2026-12-18T11:03:38"
      },
      {
        "id": 18916,
        "testId": "TC-EQU-SREQ-API-007",
        "title": "Конкурентні запити й позначки мають одного переможця",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-007",
        "executedAt": "2026-12-18T10:57:41"
      },
      {
        "id": 18917,
        "testId": "TC-EQU-SREQ-API-008",
        "title": "«Моє» приймає власний запит, «Не моє» не обходить причину",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-008",
        "executedAt": "2026-12-18T10:55:49"
      },
      {
        "id": 18918,
        "testId": "TC-EQU-SREQ-API-009",
        "title": "Новий запит сповіщає всіх користувачів простору служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-009",
        "executedAt": "2026-12-18T11:01:24"
      },
      {
        "id": 18919,
        "testId": "TC-EQU-SREQ-API-010",
        "title": "Локаційний редактор та інша служба не списують вільне або позначене майно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-010",
        "executedAt": "2026-12-18T10:59:54"
      },
      {
        "id": 18920,
        "testId": "TC-EQU-SREQ-API-011",
        "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-011",
        "executedAt": "2026-12-18T11:02:44"
      },
      {
        "id": 18921,
        "testId": "TC-EQU-SREQ-API-012",
        "title": "Позначене майно входить у лічильники й фільтри служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-012",
        "executedAt": "2026-12-18T11:00:20"
      },
      {
        "id": 18922,
        "testId": "TC-EQU-SREQ-API-013",
        "title": "Сумісні конкурентні запити мають різні номери й свої одиниці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-013",
        "executedAt": "2026-12-18T10:57:20"
      },
      {
        "id": 18923,
        "testId": "TC-EQU-SREQ-API-015",
        "title": "Створення й скасування сповіщають усіх користувачів адресованої служби",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[request=83, role=DYNAMIC_GLOBAL_ACTOR, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=83, role=ORDER_SOURCE_KEEPER, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-015",
        "executedAt": "2026-12-18T10:55:19"
      },
      {
        "id": 18924,
        "testId": "TC-EQU-SREQ-API-016",
        "title": "Рішення прийняття й відмови сповіщають керівника локації",
        "status": "FAIL",
        "actualResult": "ПОМИЛКА ПЕРЕДУМОВИ: адресат мав лише пряме право create, а контракт адресує рішення бізнес-ролі Керівник локації. Виправлено actual location-head і розділено assert доставки/тексту; повтор notification-r1.\n\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[request=77, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=78, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-016",
        "executedAt": "2026-12-18T10:52:38"
      },
      {
        "id": 18925,
        "testId": "TC-EQU-SREQ-API-017",
        "title": "Дії без запиту й зняття позначки не створюють сповіщень",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-017",
        "executedAt": "2026-12-18T10:59:05"
      },
      {
        "id": 18926,
        "testId": "TC-EQU-SREQ-API-018",
        "title": "Моє з активного запиту окремо сповіщає керівника локації",
        "status": "FAIL",
        "actualResult": "ПОМИЛКА ПЕРЕДУМОВИ: адресат мав лише пряме право create замість бізнес-ролі Керівник локації. Виправлено actual location-head; повтор notification-r1. Початковий FAIL не доводить відсутності події для належного адресата.\n\r\nMultiple Failures (1 failure)\r\n-- failure 1 --\r\n[request=86, role=DYNAMIC_LOCATION_OWNER, event=прийняла] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-018",
        "executedAt": "2026-12-18T10:56:52"
      },
      {
        "id": 18927,
        "testId": "TC-EQU-SREQ-API-019",
        "title": "Зміна відповідальної служби A → B без переміщення та після переміщення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-019",
        "executedAt": "2026-12-18T11:04:55"
      },
      {
        "id": 18928,
        "testId": "TC-EQU-SREQ-API-020",
        "title": "Адміністратор і відповідна служба списують дозволене майно",
        "status": "FAIL",
        "actualResult": "ПОМИЛКА ПЕРЕДУМОВИ ТЕСТУ: не надано нове окреме equipment.service.write-off на A. Decide/update не дають цього права. 403 не доводить дефект; надано потрібне право, effective GET, повтор rbac-ui-r1.\n[Немає права списувати це майно] \r\nexpected: 200\r\n but was: 403",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-020",
        "executedAt": "2026-12-18T10:53:26"
      },
      {
        "id": 18929,
        "testId": "TC-EQU-SREQ-API-021",
        "title": "Конфліктні масові позначки атомарно відхиляються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-021",
        "executedAt": "2026-12-18T11:00:43"
      },
      {
        "id": 18930,
        "testId": "TC-EQU-SREQ-UI-003",
        "title": "UI пошуку, «Не моє», повернення й «Моє»",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-003",
        "executedAt": "2026-12-18T11:06:34"
      },
      {
        "id": 18931,
        "testId": "TC-EQU-SREQ-UI-008",
        "title": "Фільтри вільного майна комбінуються й скидаються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-008",
        "executedAt": "2026-12-18T11:07:14"
      },
      {
        "id": 18932,
        "testId": "TC-EQU-SREQ-UI-009",
        "title": "Масові Не моє, повернення та Моє ізольовані між службами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-009",
        "executedAt": "2026-12-18T11:05:44"
      },
      {
        "id": 18933,
        "testId": "TC-EQU-SREQ-UI-011",
        "title": "Відхилити в запиті відкриває правильну картку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-011",
        "executedAt": "2026-12-18T11:09:14"
      },
      {
        "id": 18934,
        "testId": "TC-EQU-SREQ-UI-012",
        "title": "Власне й позначене майно входять у всі основні фільтри служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-012",
        "executedAt": "2026-12-18T11:10:00"
      },
      {
        "id": 18935,
        "testId": "TC-EQU-SREQ-UI-014",
        "title": "Дзвіночок забезпечує перехід, прочитання й неактуальність у колеги",
        "status": "FAIL",
        "actualResult": "ПОЧАТКОВЕ UI-СПОСТЕРЕЖЕННЯ: порожній дзвіночок за 20 с. Для висновку вікно уточнено до 45 с (два UI poll по 15 с плюс асинхронна доставка), додано фактичний subscribedToNotifications, відповіді polling і діагностичний pull лише після невдалої UI-перевірки. Остаточний висновок — bell-r1.\n\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Реальна доставка потрібна для перевірки переходу] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:405)\r\n-- failure 2 --\r\n[Колега має початкове сповіщення для інвалідації] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:406)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-014",
        "executedAt": "2026-12-18T11:08:36"
      }
    ]
  },
  "readbackVerified": true
}
```
