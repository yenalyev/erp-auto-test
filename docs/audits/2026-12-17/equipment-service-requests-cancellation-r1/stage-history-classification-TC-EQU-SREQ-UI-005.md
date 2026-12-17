# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "runId": 351,
  "before": {
    "id": 351,
    "name": "AUTO Equipment service requests / r5",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T13:32:16.844188",
    "completedAt": "2026-12-17T07:48:21.647748",
    "createdAt": "2026-12-16T13:32:16.844307",
    "items": [
      {
        "id": 18309,
        "testId": "TC-EQU-SREQ-API-012",
        "title": "Позначене майно входить у лічильники й фільтри служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-012",
        "executedAt": "2026-12-16T15:25:11"
      },
      {
        "id": 18310,
        "testId": "TC-EQU-SREQ-API-014",
        "title": "Інша служба закриває запит як SUPERSEDED з назвою служби у причині",
        "status": "FAIL",
        "actualResult": "ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв SUPERSEDED замість REJECTED, але вимагає reason «Прийнято службою <назва служби>». Статус SUPERSEDED більше не є дефектом; актуальна reason перевіряється окремо у equipment-service-requests-dev-20261217-contract-r1.\n\nПервісна фактична помилка:\n\r\nexpected: \"REJECTED\"\r\n but was: \"SUPERSEDED\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-014",
        "executedAt": "2026-12-16T15:25:33"
      },
      {
        "id": 18311,
        "testId": "TC-EQU-SREQ-UI-005",
        "title": "Скасований запит показує Скасовано без доступних рішень",
        "status": "FAIL",
        "actualResult": "Locator expected to contain text: Локація скасувала цей запит.\nReceived: Запит №32СкасованоЗапит на закріплення майна за службоюМайноeqqty-95fdc727-cancel-ui · EQ-2026-2293Категоріяeqqty-95fdc727Локаціяeqqty-95fdc727-target-loc_1797427545481_T1Службаeqqty-95fdc727-service-A-loc_1797427546844_T1Надісланоvector, 16.12.2026 15:25:49Коментарeqqty-95fdc727Закритоvector, 16.12.2026 15:25:53ОбговоренняКоментарів ще немає.НадіслатиClose\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-request-dialog\\\"]\")\n    9 × locator resolved to <div role=\"dialog\" tabindex=\"-1\" id=\"radix-_r_1l_\" data-state=\"open\" aria-labelledby=\"radix-_r_1m_\" aria-describedby=\"radix-_r_1n_\" data-testid=\"service-request-dialog\" class=\"fixed left-[50%] top-[50%] z-50 grid w-full translate-x-[-50%] translate-y-[-50%] gap-4 border bg-background p-6 shadow-lg duration-200 data-[state=open]:animate-in data-[state=closed]:animate-out data-[state=closed]:fade-out-0 data-[state=open]:fade-in-0 data-[state=closed]:zoom-out-95 data-[state=open]:zoom-in-95 data-[stat…>…</div>\n      - unexpected value \"Запит №32СкасованоЗапит на закріплення майна за службоюМайноeqqty-95fdc727-cancel-ui · EQ-2026-2293Категоріяeqqty-95fdc727Локаціяeqqty-95fdc727-target-loc_1797427545481_T1Службаeqqty-95fdc727-service-A-loc_1797427546844_T1Надісланоvector, 16.12.2026 15:25:49Коментарeqqty-95fdc727Закритоvector, 16.12.2026 15:25:53ОбговоренняКоментарів ще немає.НадіслатиClose\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-005",
        "executedAt": "2026-12-16T15:26:01"
      }
    ]
  },
  "after": {
    "id": 351,
    "name": "AUTO Equipment service requests / r5",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T13:32:16.844188",
    "completedAt": "2026-12-17T08:37:45.096885",
    "createdAt": "2026-12-16T13:32:16.844307",
    "items": [
      {
        "id": 18309,
        "testId": "TC-EQU-SREQ-API-012",
        "title": "Позначене майно входить у лічильники й фільтри служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-012",
        "executedAt": "2026-12-16T15:25:11"
      },
      {
        "id": 18310,
        "testId": "TC-EQU-SREQ-API-014",
        "title": "Інша служба закриває запит як SUPERSEDED з назвою служби у причині",
        "status": "FAIL",
        "actualResult": "ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв SUPERSEDED замість REJECTED, але вимагає reason «Прийнято службою <назва служби>». Статус SUPERSEDED більше не є дефектом; актуальна reason перевіряється окремо у equipment-service-requests-dev-20261217-contract-r1.\n\nПервісна фактична помилка:\n\r\nexpected: \"REJECTED\"\r\n but was: \"SUPERSEDED\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-014",
        "executedAt": "2026-12-16T15:25:33"
      },
      {
        "id": 18311,
        "testId": "TC-EQU-SREQ-UI-005",
        "title": "Скасований запит показує Скасовано без доступних рішень",
        "status": "FAIL",
        "actualResult": "ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв статус «Скасовано» та недоступні рішення без окремого пояснення. Відсутність пояснювального тексту більше не є дефектом. Новий реальний UI/API-ретест: equipment-service-requests-dev-20261217-cancellation-r1.\n\nПервісна фактична помилка:\nLocator expected to contain text: Локація скасувала цей запит.\nReceived: Запит №32СкасованоЗапит на закріплення майна за службоюМайноeqqty-95fdc727-cancel-ui · EQ-2026-2293Категоріяeqqty-95fdc727Локаціяeqqty-95fdc727-target-loc_1797427545481_T1Службаeqqty-95fdc727-service-A-loc_1797427546844_T1Надісланоvector, 16.12.2026 15:25:49Коментарeqqty-95fdc727Закритоvector, 16.12.2026 15:25:53ОбговоренняКоментарів ще немає.НадіслатиClose\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-request-dialog\\\"]\")\n    9 × locator resolved to <div role=\"dialog\" tabindex=\"-1\" id=\"radix-_r_1l_\" data-state=\"open\" aria-labelledby=\"radix-_r_1m_\" aria-describedby=\"radix-_r_1n_\" data-testid=\"service-request-dialog\" class=\"fixed left-[50%] top-[50%] z-50 grid w-full translate-x-[-50%] translate-y-[-50%] gap-4 border bg-background p-6 shadow-lg duration-200 data-[state=open]:animate-in data-[state=closed]:animate-out data-[state=closed]:fade-out-0 data-[state=open]:fade-in-0 data-[state=closed]:zoom-out-95 data-[state=open]:zoom-in-95 data-[stat…>…</div>\n      - unexpected value \"Запит №32СкасованоЗапит на закріплення майна за службоюМайноeqqty-95fdc727-cancel-ui · EQ-2026-2293Категоріяeqqty-95fdc727Локаціяeqqty-95fdc727-target-loc_1797427545481_T1Службаeqqty-95fdc727-service-A-loc_1797427546844_T1Надісланоvector, 16.12.2026 15:25:49Коментарeqqty-95fdc727Закритоvector, 16.12.2026 15:25:53ОбговоренняКоментарів ще немає.НадіслатиClose\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-005",
        "executedAt": "2026-12-16T15:26:01"
      }
    ]
  },
  "readbackVerified": true
}
```
