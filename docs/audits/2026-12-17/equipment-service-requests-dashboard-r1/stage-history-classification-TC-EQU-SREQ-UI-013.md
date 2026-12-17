# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "runId": 356,
  "before": {
    "id": 356,
    "name": "AUTO Equipment service requests / completion-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T14:19:06.847181",
    "completedAt": "2026-12-16T14:39:14.221196",
    "createdAt": "2026-12-16T14:19:06.847388",
    "items": [
      {
        "id": 18324,
        "testId": "TC-EQU-SREQ-API-015",
        "title": "Створення й скасування сповіщають усіх користувачів адресованої служби",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[request=37, role=DYNAMIC_GLOBAL_ACTOR, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=37, role=DYNAMIC_GLOBAL_ACTOR, event=скасувала запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 3 --\r\n[request=37, role=ORDER_SOURCE_KEEPER, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 4 --\r\n[request=37, role=ORDER_SOURCE_KEEPER, event=скасувала запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-015",
        "executedAt": "2026-12-16T15:55:59"
      },
      {
        "id": 18325,
        "testId": "TC-EQU-SREQ-API-016",
        "title": "Рішення прийняття й відмови сповіщають керівника локації",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[request=34, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=35, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-016",
        "executedAt": "2026-12-16T15:53:48"
      },
      {
        "id": 18326,
        "testId": "TC-EQU-SREQ-API-017",
        "title": "Дії без запиту й зняття позначки не створюють сповіщень",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-017",
        "executedAt": "2026-12-16T15:58:26"
      },
      {
        "id": 18327,
        "testId": "TC-EQU-SREQ-API-018",
        "title": "Моє з активного запиту окремо сповіщає керівника локації",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (1 failure)\r\n-- failure 1 --\r\n[request=38, role=DYNAMIC_LOCATION_OWNER, event=прийняла] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-018",
        "executedAt": "2026-12-16T15:57:08"
      },
      {
        "id": 18328,
        "testId": "TC-EQU-SREQ-API-020",
        "title": "Адміністратор і відповідна служба списують дозволене майно",
        "status": "FAIL",
        "actualResult": "Історична ПОМИЛКА ПЕРЕДУМОВИ ТЕСТУ: equipment.update видано на службу A замість фізичної локації майна. Цей 403 не доводить продуктовий дефект. Виправлений окремий ретест: equipment-service-requests-dev-20261216-role-r1.\n\nПервісна фактична помилка:\n[Немає доступу до цього майна] \r\nexpected: 200\r\n but was: 403",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-020",
        "executedAt": "2026-12-16T15:54:27"
      },
      {
        "id": 18329,
        "testId": "TC-EQU-SREQ-API-021",
        "title": "Конфліктні масові позначки атомарно відхиляються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-021",
        "executedAt": "2026-12-16T15:58:57"
      },
      {
        "id": 18330,
        "testId": "TC-EQU-SREQ-UI-008",
        "title": "Фільтри вільного майна комбінуються й скидаються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-008",
        "executedAt": "2026-12-16T16:00:30"
      },
      {
        "id": 18331,
        "testId": "TC-EQU-SREQ-UI-009",
        "title": "Масові Не моє, повернення та Моє ізольовані між службами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-009",
        "executedAt": "2026-12-16T15:59:31"
      },
      {
        "id": 18332,
        "testId": "TC-EQU-SREQ-UI-010",
        "title": "Вкладки запитів і масові рішення зберігають незалежні статуси",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-010",
        "executedAt": "2026-12-16T16:02:34"
      },
      {
        "id": 18333,
        "testId": "TC-EQU-SREQ-UI-011",
        "title": "Відхилити в запиті відкриває правильну картку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-011",
        "executedAt": "2026-12-16T16:01:58"
      },
      {
        "id": 18334,
        "testId": "TC-EQU-SREQ-UI-012",
        "title": "Власне й позначене майно входять у всі основні фільтри служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-012",
        "executedAt": "2026-12-16T16:03:09"
      },
      {
        "id": 18335,
        "testId": "TC-EQU-SREQ-UI-013",
        "title": "Агрегований блок нових запитів відкриває список служби",
        "status": "FAIL",
        "actualResult": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByText(\"Запит на позначку №40\")",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-013",
        "executedAt": "2026-12-16T15:59:59"
      },
      {
        "id": 18336,
        "testId": "TC-EQU-SREQ-UI-014",
        "title": "Дзвіночок забезпечує перехід, прочитання й неактуальність у колеги",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Реальна доставка потрібна для перевірки переходу] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:293)\r\n-- failure 2 --\r\n[Колега має початкове сповіщення для інвалідації] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:294)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-014",
        "executedAt": "2026-12-16T16:01:29"
      }
    ]
  },
  "after": {
    "id": 356,
    "name": "AUTO Equipment service requests / completion-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T14:19:06.847181",
    "completedAt": "2026-12-17T08:12:22.505702",
    "createdAt": "2026-12-16T14:19:06.847388",
    "items": [
      {
        "id": 18324,
        "testId": "TC-EQU-SREQ-API-015",
        "title": "Створення й скасування сповіщають усіх користувачів адресованої служби",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[request=37, role=DYNAMIC_GLOBAL_ACTOR, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=37, role=DYNAMIC_GLOBAL_ACTOR, event=скасувала запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 3 --\r\n[request=37, role=ORDER_SOURCE_KEEPER, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 4 --\r\n[request=37, role=ORDER_SOURCE_KEEPER, event=скасувала запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-015",
        "executedAt": "2026-12-16T15:55:59"
      },
      {
        "id": 18325,
        "testId": "TC-EQU-SREQ-API-016",
        "title": "Рішення прийняття й відмови сповіщають керівника локації",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[request=34, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=35, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-016",
        "executedAt": "2026-12-16T15:53:48"
      },
      {
        "id": 18326,
        "testId": "TC-EQU-SREQ-API-017",
        "title": "Дії без запиту й зняття позначки не створюють сповіщень",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-017",
        "executedAt": "2026-12-16T15:58:26"
      },
      {
        "id": 18327,
        "testId": "TC-EQU-SREQ-API-018",
        "title": "Моє з активного запиту окремо сповіщає керівника локації",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (1 failure)\r\n-- failure 1 --\r\n[request=38, role=DYNAMIC_LOCATION_OWNER, event=прийняла] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-018",
        "executedAt": "2026-12-16T15:57:08"
      },
      {
        "id": 18328,
        "testId": "TC-EQU-SREQ-API-020",
        "title": "Адміністратор і відповідна служба списують дозволене майно",
        "status": "FAIL",
        "actualResult": "Історична ПОМИЛКА ПЕРЕДУМОВИ ТЕСТУ: equipment.update видано на службу A замість фізичної локації майна. Цей 403 не доводить продуктовий дефект. Виправлений окремий ретест: equipment-service-requests-dev-20261216-role-r1.\n\nПервісна фактична помилка:\n[Немає доступу до цього майна] \r\nexpected: 200\r\n but was: 403",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-020",
        "executedAt": "2026-12-16T15:54:27"
      },
      {
        "id": 18329,
        "testId": "TC-EQU-SREQ-API-021",
        "title": "Конфліктні масові позначки атомарно відхиляються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-021",
        "executedAt": "2026-12-16T15:58:57"
      },
      {
        "id": 18330,
        "testId": "TC-EQU-SREQ-UI-008",
        "title": "Фільтри вільного майна комбінуються й скидаються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-008",
        "executedAt": "2026-12-16T16:00:30"
      },
      {
        "id": 18331,
        "testId": "TC-EQU-SREQ-UI-009",
        "title": "Масові Не моє, повернення та Моє ізольовані між службами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-009",
        "executedAt": "2026-12-16T15:59:31"
      },
      {
        "id": 18332,
        "testId": "TC-EQU-SREQ-UI-010",
        "title": "Вкладки запитів і масові рішення зберігають незалежні статуси",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-010",
        "executedAt": "2026-12-16T16:02:34"
      },
      {
        "id": 18333,
        "testId": "TC-EQU-SREQ-UI-011",
        "title": "Відхилити в запиті відкриває правильну картку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-011",
        "executedAt": "2026-12-16T16:01:58"
      },
      {
        "id": 18334,
        "testId": "TC-EQU-SREQ-UI-012",
        "title": "Власне й позначене майно входять у всі основні фільтри служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-012",
        "executedAt": "2026-12-16T16:03:09"
      },
      {
        "id": 18335,
        "testId": "TC-EQU-SREQ-UI-013",
        "title": "Агрегований блок нових запитів відкриває список служби",
        "status": "FAIL",
        "actualResult": "ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв агрегований блок «Нові запити на майно: N» з переходом до списку. Окремі картки більше не потрібні; їх відсутність не є дефектом або блокуванням. Новий реальний UI-ретест: equipment-service-requests-dev-20261217-dashboard-r1.\n\nПервісна фактична помилка:\nLocator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByText(\"Запит на позначку №40\")",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-013",
        "executedAt": "2026-12-16T15:59:59"
      },
      {
        "id": 18336,
        "testId": "TC-EQU-SREQ-UI-014",
        "title": "Дзвіночок забезпечує перехід, прочитання й неактуальність у колеги",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Реальна доставка потрібна для перевірки переходу] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:293)\r\n-- failure 2 --\r\n[Колега має початкове сповіщення для інвалідації] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:294)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-014",
        "executedAt": "2026-12-16T16:01:29"
      }
    ]
  },
  "readbackVerified": true
}
```
